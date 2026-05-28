package com.cskaoyan.wordmemorize.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cskaoyan.wordmemorize.common.business.BulkUpdater;
import com.cskaoyan.wordmemorize.common.constant.ResultCodeEnum;
import com.cskaoyan.wordmemorize.common.constant.TopicConstant;
import com.cskaoyan.wordmemorize.common.exception.ExcelParseException;
import com.cskaoyan.wordmemorize.common.aspect.operate.OperateLog;
import com.cskaoyan.wordmemorize.converter.TopicConverter;
import com.cskaoyan.wordmemorize.converter.VocConverter;
import com.cskaoyan.wordmemorize.dao.entity.ReviewSubTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.ReviewTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.TopicOptionDO;
import com.cskaoyan.wordmemorize.dao.entity.VocDO;
import com.cskaoyan.wordmemorize.dao.mapper.ReviewSubTopicMapper;
import com.cskaoyan.wordmemorize.dao.mapper.ReviewTopicMapper;
import com.cskaoyan.wordmemorize.dao.mapper.TopicOptionsMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocMapper;
import com.cskaoyan.wordmemorize.dto.admin.*;
import com.cskaoyan.wordmemorize.request.TopicCommand;
import com.cskaoyan.wordmemorize.request.ReviewSubTopicCommand;
import com.cskaoyan.wordmemorize.request.TopicOptionCommand;
import com.cskaoyan.wordmemorize.request.VocPageRequest;
import com.cskaoyan.wordmemorize.service.TopicService;
import com.cskaoyan.wordmemorize.service.excel.*;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TopicServiceImpl implements TopicService {

    @Resource
    VocMapper vocMapper;
    @Resource
    VocConverter vocConverter;
    @Resource
    ReviewTopicMapper reviewTopicMapper;

    @Resource
    TopicConverter topicConverter;
    @Resource
    TopicOptionsMapper topicOptionsMapper;

    @Resource
    ReviewSubTopicMapper reviewSubTopicMapper;

    @Resource
    VocExcelValidator vocExcelValidator;

    @Value("${excel.template.topic.choice}")
    private String singleChoiceTemplatePath;

    @Value("${excel.template.topic.fill}")
    private String fillWordTemplatePath;

    @Resource
    SingleChoiceExcelValidator singleChoiceExcelValidator;

    @Resource
    FillWordExcelValidator fillWordExcelValidator;

    @Resource
    ResourceLoader resourceLoader;

    @Resource
    SingleChoiceExcelSaver singleChoiceExcelSaver;

    @Resource
    FillWordExcelSaver fillWordExcelSaver;


    @Override
    public VocDTO checkWord(String word) {
        LambdaQueryWrapper<VocDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(VocDO::getContent, word);

        VocDO vocDO = vocMapper.selectOne(queryWrapper);
        return vocConverter.vocDO2DTO(vocDO);
    }


    @Override
    public PageDTO<ReviewTopicDTO> getSingleChoicePage(VocPageRequest vocPageRequest) {
        List<ReviewTopicDO> topicPage;
        Integer limit = vocPageRequest.getCount();
        Integer offset = (vocPageRequest.getPageNum() - 1) * vocPageRequest.getCount();
        Integer total;
        String keyword = StringUtils.hasText(vocPageRequest.getKeyword()) ? vocPageRequest.getKeyword() + "%" : null;
        if (vocPageRequest.getBookId() == null) {
            topicPage = reviewTopicMapper.getSingleChoiceTopicPageWithoutBook(keyword, limit, offset);
            total = reviewTopicMapper.getSingleChoiceTopicPageWithoutBookCount(keyword);
        } else if (vocPageRequest.getChapterId() == null) {
            long bookId = Long.parseLong(vocPageRequest.getBookId());
            topicPage = reviewTopicMapper.getSingleChoiceTopicPageWithBook(limit, offset, keyword, bookId, null);
            total = reviewTopicMapper.getSingleChoiceTopicPageWithBookCount(keyword, bookId, null);
        } else {
            long bookId = Long.parseLong(vocPageRequest.getBookId());
            long chapterId = Long.parseLong(vocPageRequest.getChapterId());
            topicPage = reviewTopicMapper.getSingleChoiceTopicPageWithBook(limit, offset, keyword, bookId, chapterId);
            total = reviewTopicMapper.getSingleChoiceTopicPageWithBookCount(keyword, bookId, chapterId);
        }

        return topicConverter.topicDOPage2PageDTO(topicPage, total.longValue());
    }

    @Override
    public PageDTO<ReviewTopicDTO> getFillWordPage(VocPageRequest vocPageRequest) {
        List<Long> fillWordTopicIds;
        Integer limit = vocPageRequest.getCount();
        Integer offset = (vocPageRequest.getPageNum() - 1) * vocPageRequest.getCount();
        Integer total;
        String keyword = StringUtils.hasText(vocPageRequest.getKeyword()) ? vocPageRequest.getKeyword() + "%" : null;
        if (vocPageRequest.getBookId() == null) {
            fillWordTopicIds = reviewTopicMapper.getFillWordTopicPageWithoutBook(limit, offset, keyword);
            total = reviewTopicMapper.getFillWordTopicPageWithoutBookCount(keyword);
        } else if (vocPageRequest.getChapterId() == null) {
            long bookId = Long.parseLong(vocPageRequest.getBookId());
            fillWordTopicIds = reviewTopicMapper.getFillWordTopicPageWithBook(limit, offset, keyword, bookId, null);
            total = reviewTopicMapper.getFillWordTopicPageWithBookCount(keyword, bookId, null);
        } else {
            long bookId = Long.parseLong(vocPageRequest.getBookId());
            long chapterId = Long.parseLong(vocPageRequest.getChapterId());
            fillWordTopicIds = reviewTopicMapper.getFillWordTopicPageWithBook(limit, offset, keyword, bookId, chapterId);
            total = reviewTopicMapper.getFillWordTopicPageWithoutBookCount(keyword);
        }

        if (fillWordTopicIds.size() > 0) {
            // 查询题目
            List<ReviewTopicDO> reviewTopicDOs = reviewTopicMapper.selectBatchIds(fillWordTopicIds);
            // 查询小题
            LambdaQueryWrapper<ReviewSubTopicDO> reviewSubTopicQueryWrapper = new LambdaQueryWrapper<ReviewSubTopicDO>()
                    .in(ReviewSubTopicDO::getTid, fillWordTopicIds);
            List<ReviewSubTopicDO> reviewSubTopicDOs = reviewSubTopicMapper.selectList(reviewSubTopicQueryWrapper);

            Map<Long, List<ReviewSubTopicDO>> subTopicMap = reviewSubTopicDOs.stream()
                    .collect(Collectors.groupingBy(ReviewSubTopicDO::getTid));

            Map<Long, ReviewTopicDO> topicMap = reviewTopicDOs.stream().collect(Collectors.toMap(ReviewTopicDO::getId, reviewSubTopicDO -> reviewSubTopicDO));

            List<ReviewTopicDTO> reviewTopicDTOs = new ArrayList<>();
            for (Long tid : topicMap.keySet()) {
                ReviewTopicDO reviewTopicDO = topicMap.get(tid);
                ReviewTopicDTO reviewTopicDTO = topicConverter.reviewTopicDO2DTO(reviewTopicDO);
                List<ReviewSubTopicDO> reviewTopicDOS = subTopicMap.get(tid);
                List<ReviewSubTopicDTO> reviewSubTopicDTOs = topicConverter.reviewSubTopicDOs2DTOs(reviewTopicDOS);
                reviewTopicDTO.setSubTopics(reviewSubTopicDTOs);

                reviewTopicDTOs.add(reviewTopicDTO);
            }

            PageDTO<ReviewTopicDTO> reviewTopicDTOPageDTO = new PageDTO<>();
            reviewTopicDTOPageDTO.setTotalCount(total.longValue());
            reviewTopicDTOPageDTO.setPageList(reviewTopicDTOs);
            return reviewTopicDTOPageDTO;
        }

        PageDTO<ReviewTopicDTO> reviewTopicDTOPageDTO = new PageDTO<>();
        reviewTopicDTOPageDTO.setTotalCount(total.longValue());
        reviewTopicDTOPageDTO.setPageList(new ArrayList<>());
        return reviewTopicDTOPageDTO;

    }

    @Override
    @Transactional
    @OperateLog(dateType = "题目", operateType = 1)
    public void addTopic(TopicCommand command) {
        ReviewTopicDO reviewTopicDO = topicConverter.command2TopicDO(command);
        // 保存题目
        String subTopcString = "";
        if (reviewTopicDO.getTopicType() == TopicConstant.WORD_FILL) {
            List<String> subItems = command.getSubTopics().stream()
                    .sorted(Comparator.comparing(ReviewSubTopicCommand::getSubTopicNumber))
                    .map(reviewSubTopicCommand -> reviewSubTopicCommand.getTopicItem())
                    .collect(Collectors.toList());

            subTopcString = String.join("\n", subItems);
            reviewTopicDO.setTopic(subTopcString);
        }
        reviewTopicMapper.insert(reviewTopicDO);

        // 保存题目选项
        List<TopicOptionDO> options = reviewTopicDO.getOptions();
        if (!CollectionUtils.isEmpty(options)) {
            options.forEach(option -> {
                option.setTid(reviewTopicDO.getId());
                topicOptionsMapper.insert(option);
            });
        }


        // 保存子题目
        List<ReviewSubTopicCommand> subTopics = command.getSubTopics();
        if (CollectionUtils.isEmpty(subTopics)) {
            return;
        }

        List<ReviewSubTopicDO> reviewSubTopicDOs = topicConverter.commands2ReviewSubTopicDOs(subTopics);
        reviewSubTopicDOs.forEach(reviewSubTopicDO -> {
            reviewSubTopicDO.setTid(reviewTopicDO.getId());
            reviewSubTopicMapper.insert(reviewSubTopicDO);
        });
    }

    @Override
    public ReviewTopicDTO getTopic(Long topicId) {
        // 查询题目和选项信息
        ReviewTopicDO reviewTopicDO = reviewTopicMapper.selectById(topicId);

        // 查询选项信息
        LambdaQueryWrapper<TopicOptionDO> reviewTopicWrapper = new LambdaQueryWrapper<>();
        reviewTopicWrapper.eq(TopicOptionDO::getTid, topicId);
        List<TopicOptionDO> topicOptionDOs = topicOptionsMapper.selectList(reviewTopicWrapper);
        reviewTopicDO.setOptions(topicOptionDOs);

        ReviewTopicDTO reviewTopicDTO = topicConverter.reviewTopicDO2DTO(reviewTopicDO);

        // 如果是选词填空题，还需要查询小题
        if (reviewTopicDO.getTopicType() == TopicConstant.WORD_FILL) {
            LambdaQueryWrapper<ReviewSubTopicDO> reviewSubTopicWrapper = new LambdaQueryWrapper<>();
            reviewSubTopicWrapper.eq(ReviewSubTopicDO::getTid, topicId);

            List<ReviewSubTopicDO> reviewSubTopicDOs
                    = reviewSubTopicMapper.selectList(reviewSubTopicWrapper);
            List<ReviewSubTopicDTO> subTopics = topicConverter.reviewSubTopicDOs2DTOs(reviewSubTopicDOs);
            reviewTopicDTO.setSubTopics(subTopics);

        }


        return reviewTopicDTO;
    }

    @Override
    @Transactional
    @OperateLog(dateType = "题目", operateType = 4)
    public void updateTopic(TopicCommand command) {
        ReviewTopicDO reviewTopicDO = topicConverter.command2TopicDO(command);
        if (reviewTopicDO.getTopicType() == TopicConstant.WORD_FILL) {
            // 如果是选词填空题，则需要更新题目对应的单词
            List<ReviewSubTopicCommand> subTopics = command.getSubTopics();
            if (!CollectionUtils.isEmpty(subTopics)) {
                List<String> subItems = subTopics.stream()
                        .sorted(Comparator.comparing(ReviewSubTopicCommand::getSubTopicNumber))
                        .map(reviewSubTopicCommand -> reviewSubTopicCommand.getTopicItem())
                        .collect(Collectors.toList());

                String subTopcString = String.join("\n", subItems);
                reviewTopicDO.setTopic(subTopcString);
            }
        }
        if (reviewTopicDO.getTopicType() == TopicConstant.SINGLE_CHOICE) {
            List<TopicOptionCommand> options = command.getOptions();
            if (!CollectionUtils.isEmpty(options)) {
                Optional<TopicOptionCommand> first
                        = options.stream().filter(option -> option.getIsAnswer() == 1).findFirst();
                if (first.isPresent()) {
                    reviewTopicDO.setVocabulary(first.get().getItem());
                }
            }
        }
        // 更新题目
        reviewTopicMapper.updateById(reviewTopicDO);

        // 更新选项
        BulkUpdater<TopicOptionDO> topicOptionUpdater
                = new BulkUpdater<>(topicOptionsMapper, reviewTopicDO.getOptions());
        topicOptionUpdater.update(TopicOptionDO::getTid, reviewTopicDO.getId(), "tid");

        // 更新小题
        if (reviewTopicDO.getTopicType() == TopicConstant.WORD_FILL) {
            List<ReviewSubTopicDO> reviewSubTopicDOs = topicConverter.commands2ReviewSubTopicDOs(command.getSubTopics());
            BulkUpdater<ReviewSubTopicDO> reviewSubTopicUpdater
                    = new BulkUpdater<>(reviewSubTopicMapper, reviewSubTopicDOs);
            reviewSubTopicUpdater.update(ReviewSubTopicDO::getTid, reviewTopicDO.getId(), "tid");
        }
    }

    @Override
    @Transactional
    @OperateLog(dateType = "题目", operateType = 2)
    public DeleteTopicOperateDTO deleteTopic(Long topicId, Integer topicType) {

        ReviewTopicDO reviewTopicDO = reviewTopicMapper.selectById(topicId);
        DeleteTopicOperateDTO deleteTopicOperateDTO = topicConverter.topicDO2DeleteTopicDTO(reviewTopicDO);

        // 删除题目
        reviewTopicMapper.deleteById(topicId);

        // 删除选项
        LambdaQueryWrapper<TopicOptionDO> topicOptionWrapper = new LambdaQueryWrapper<>();
        topicOptionWrapper.eq(TopicOptionDO::getTid, topicId);
        topicOptionsMapper.delete(topicOptionWrapper);


        // 删除小题
        if (topicType == TopicConstant.WORD_FILL) {
            LambdaQueryWrapper<ReviewSubTopicDO> reviewSubTopicWrapper = new LambdaQueryWrapper<>();
            reviewSubTopicWrapper.eq(ReviewSubTopicDO::getTid, topicId);
            reviewSubTopicMapper.delete(reviewSubTopicWrapper);
        }

        return deleteTopicOperateDTO;

    }

    @Override
    public void topicExcelValidate(String type, MultipartFile file) throws IOException {
        // 文件基本检查
        if (file == null || file.isEmpty()) {
            throw new ExcelParseException(ResultCodeEnum.PARAM_ERROR, "Excel文件不能为空");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null ||
                !(originalFilename.endsWith(".xlsx") || originalFilename.endsWith(".xls"))) {
            throw new ExcelParseException(ResultCodeEnum.PARAM_ERROR, "请上传Excel文件(.xlsx或.xls)");
        }

        // 校验
        if ("single".equals(type)) {
            singleChoiceExcelValidator.validate(singleChoiceTemplatePath, file.getInputStream());
            return;
        }
        if ("fill".equals(type)) {
            fillWordExcelValidator.validate(fillWordTemplatePath, file.getInputStream());
        }

    }


    @Override
    @OperateLog(dateType = "题目", operateType = 6)
    public ExcelAddOperateDTO addSinleChoiceExcel(MultipartFile file, Long employeeId) throws IOException {

        Integer count = singleChoiceExcelSaver
                .upload(file, SingleTopicExcelDTO.class, singleTopicExcelDTO -> singleTopicExcelDTO);

        ExcelAddOperateDTO excelAddOperateDTO = new ExcelAddOperateDTO();
        excelAddOperateDTO.setTotalCount(count);
        excelAddOperateDTO.setFileName(file.getOriginalFilename());
        return excelAddOperateDTO;
    }

    @Override
    @OperateLog(dateType = "题目", operateType = 6)
    public ExcelAddOperateDTO addFillWordExcel(MultipartFile file, Long employeeId) throws IOException {

        Integer count = fillWordExcelSaver
                .upload(file, FillTopicExcelDTO.class, fillTopicExcelDTO -> fillTopicExcelDTO);

        ExcelAddOperateDTO excelAddOperateDTO = new ExcelAddOperateDTO();
        excelAddOperateDTO.setTotalCount(count);
        excelAddOperateDTO.setFileName(file.getOriginalFilename());
        return excelAddOperateDTO;
    }

    @Override
    @Transactional
    @OperateLog(dateType = "选词填空小题", operateType = 2)
    public DeleteSubTopicOperateDTO deleteSubTopic(Long id) {
        ReviewSubTopicDO reviewSubTopicDO = reviewSubTopicMapper.selectById(id);
        DeleteSubTopicOperateDTO deleteSubTopicOperateDTO = topicConverter.toDeleteSubTopicDTO(reviewSubTopicDO);
        reviewSubTopicMapper.deleteById(id);

        // 更新选词填空题的单词
        LambdaQueryWrapper<ReviewSubTopicDO> subTopicWrapper = new LambdaQueryWrapper<ReviewSubTopicDO>()
                .eq(ReviewSubTopicDO::getTid, reviewSubTopicDO.getTid());
        List<ReviewSubTopicDO> reviewSubTopicDOs = reviewSubTopicMapper.selectList(subTopicWrapper);

        String vocabulary = "";
        if (!CollectionUtils.isEmpty(reviewSubTopicDOs)) {
            vocabulary = reviewSubTopicDOs.stream().map(ReviewSubTopicDO::getVocabulary).reduce("", (voc1, voc2) -> {
                if (StringUtils.hasText(voc1)) {
                    if (StringUtils.hasText(voc2)) {
                        return voc1 + "," + voc2;
                    }
                    return voc1;
                }

                if (StringUtils.hasText(voc2)) {
                    return voc2;
                }
                // voc1，voc2都是空串
                return voc1;
            });
        }

        ReviewTopicDO reviewTopicDO = new ReviewTopicDO();
        reviewTopicDO.setId(reviewSubTopicDO.getTid());
        reviewTopicDO.setVocabulary(vocabulary);
        // 更新单词
        reviewTopicMapper.updateById(reviewTopicDO);

        return deleteSubTopicOperateDTO;
    }

    @Override
    @Transactional
    @OperateLog(dateType = "选词填空或单选题选项", operateType = 2)
    public DeleteTopicOptionOperateDTO deleteTopicOption(Long id) {
        TopicOptionDO topicOptionDO = topicOptionsMapper.selectById(id);
        ReviewTopicDO reviewTopicDO = reviewTopicMapper.selectById(topicOptionDO.getTid());

        if (topicOptionDO.getIsAnswer() == 1) {
            // 如果删除的是单选题的答案，则设置题目对应的单词为null
            LambdaUpdateWrapper<ReviewTopicDO> reviewTopicWrapper = new LambdaUpdateWrapper<>();
            reviewTopicWrapper.eq(ReviewTopicDO::getId, topicOptionDO.getTid())
                   .set(ReviewTopicDO::getVocabulary, null);
            reviewTopicMapper.update(reviewTopicWrapper);
        }

        topicOptionsMapper.deleteById(id);

        return topicConverter.toDeleteTopicOptionDTO(topicOptionDO, reviewTopicDO.getTopic());
    }

}
