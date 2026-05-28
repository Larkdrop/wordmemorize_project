package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.ReviewSubTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.ReviewTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.TopicOptionDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteSubTopicOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteTopicOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteTopicOptionOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.ReviewSubTopicDTO;
import com.cskaoyan.wordmemorize.dto.admin.ReviewTopicDTO;
import com.cskaoyan.wordmemorize.dto.admin.SingleTopicExcelDTO;
import com.cskaoyan.wordmemorize.dto.admin.TopicOptionDTO;
import com.cskaoyan.wordmemorize.dto.app.UserReviewSingleChoiceDTO;
import com.cskaoyan.wordmemorize.request.ReviewSubTopicCommand;
import com.cskaoyan.wordmemorize.request.TopicCommand;
import com.cskaoyan.wordmemorize.request.TopicOptionCommand;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-28T14:59:45+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.9 (Oracle Corporation)"
)
@Component
public class TopicConverterImpl implements TopicConverter {

    @Override
    public PageDTO<ReviewTopicDTO> topicDOPage2PageDTO(List<ReviewTopicDO> topicList, Long total) {
        if ( topicList == null && total == null ) {
            return null;
        }

        PageDTO<ReviewTopicDTO> pageDTO = new PageDTO<ReviewTopicDTO>();

        pageDTO.setPageList( reviewTopicDOs2DTOs( topicList ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public ReviewTopicDO command2TopicDO(TopicCommand command) {
        if ( command == null ) {
            return null;
        }

        ReviewTopicDO reviewTopicDO = new ReviewTopicDO();

        if ( command.getId() != null ) {
            reviewTopicDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getVocId() != null ) {
            reviewTopicDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        reviewTopicDO.setTopicType( command.getTopicType() );
        reviewTopicDO.setTopic( command.getTopic() );
        reviewTopicDO.setVocabulary( command.getVocabulary() );
        reviewTopicDO.setOptions( topicOptionCommandListToTopicOptionDOList( command.getOptions() ) );

        return reviewTopicDO;
    }

    @Override
    public ReviewSubTopicDO command2ReviewSubTopicDO(ReviewSubTopicCommand command) {
        if ( command == null ) {
            return null;
        }

        ReviewSubTopicDO reviewSubTopicDO = new ReviewSubTopicDO();

        if ( command.getId() != null ) {
            reviewSubTopicDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getTid() != null ) {
            reviewSubTopicDO.setTid( Long.parseLong( command.getTid() ) );
        }
        if ( command.getVocId() != null ) {
            reviewSubTopicDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        reviewSubTopicDO.setVocabulary( command.getVocabulary() );
        reviewSubTopicDO.setTopicItem( command.getTopicItem() );
        reviewSubTopicDO.setSubTopicNumber( command.getSubTopicNumber() );

        return reviewSubTopicDO;
    }

    @Override
    public List<TopicOptionDO> commands2TopicDOs(List<TopicCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<TopicOptionDO> list = new ArrayList<TopicOptionDO>( commands.size() );
        for ( TopicCommand topicCommand : commands ) {
            list.add( topicCommandToTopicOptionDO( topicCommand ) );
        }

        return list;
    }

    @Override
    public TopicOptionDO reviewSubTopicCommand2TopicDO(TopicOptionCommand command) {
        if ( command == null ) {
            return null;
        }

        TopicOptionDO topicOptionDO = new TopicOptionDO();

        if ( command.getId() != null ) {
            topicOptionDO.setId( Long.parseLong( command.getId() ) );
        }
        topicOptionDO.setTid( command.getTid() );
        topicOptionDO.setItem( command.getItem() );
        topicOptionDO.setIsAnswer( command.getIsAnswer() );
        topicOptionDO.setOptionNumber( command.getOptionNumber() );

        return topicOptionDO;
    }

    @Override
    public ReviewTopicDTO reviewTopicDO2DTO(ReviewTopicDO reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        ReviewTopicDTO reviewTopicDTO = new ReviewTopicDTO();

        if ( reviewTopicDO.getId() != null ) {
            reviewTopicDTO.setId( String.valueOf( reviewTopicDO.getId() ) );
        }
        if ( reviewTopicDO.getVocId() != null ) {
            reviewTopicDTO.setVocId( String.valueOf( reviewTopicDO.getVocId() ) );
        }
        reviewTopicDTO.setTopicType( reviewTopicDO.getTopicType() );
        reviewTopicDTO.setTopic( reviewTopicDO.getTopic() );
        reviewTopicDTO.setVocabulary( reviewTopicDO.getVocabulary() );
        reviewTopicDTO.setOptions( topicOptionDOs2DTOs( reviewTopicDO.getOptions() ) );

        return reviewTopicDTO;
    }

    @Override
    public List<ReviewTopicDTO> reviewTopicDOs2DTOs(List<ReviewTopicDO> reviewTopicDOs) {
        if ( reviewTopicDOs == null ) {
            return null;
        }

        List<ReviewTopicDTO> list = new ArrayList<ReviewTopicDTO>( reviewTopicDOs.size() );
        for ( ReviewTopicDO reviewTopicDO : reviewTopicDOs ) {
            list.add( reviewTopicDO2DTO( reviewTopicDO ) );
        }

        return list;
    }

    @Override
    public List<ReviewSubTopicDTO> reviewSubTopicDOs2DTOs(List<ReviewSubTopicDO> reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        List<ReviewSubTopicDTO> list = new ArrayList<ReviewSubTopicDTO>( reviewTopicDO.size() );
        for ( ReviewSubTopicDO reviewSubTopicDO : reviewTopicDO ) {
            list.add( reviewSubTopicDOToReviewSubTopicDTO( reviewSubTopicDO ) );
        }

        return list;
    }

    @Override
    public List<ReviewSubTopicDO> commands2ReviewSubTopicDOs(List<ReviewSubTopicCommand> reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        List<ReviewSubTopicDO> list = new ArrayList<ReviewSubTopicDO>( reviewTopicDO.size() );
        for ( ReviewSubTopicCommand reviewSubTopicCommand : reviewTopicDO ) {
            list.add( command2ReviewSubTopicDO( reviewSubTopicCommand ) );
        }

        return list;
    }

    @Override
    public TopicOptionDTO topicOptionDO2DTO(TopicOptionDO topicOptionDO) {
        if ( topicOptionDO == null ) {
            return null;
        }

        TopicOptionDTO topicOptionDTO = new TopicOptionDTO();

        if ( topicOptionDO.getId() != null ) {
            topicOptionDTO.setId( String.valueOf( topicOptionDO.getId() ) );
        }
        if ( topicOptionDO.getTid() != null ) {
            topicOptionDTO.setTid( String.valueOf( topicOptionDO.getTid() ) );
        }
        topicOptionDTO.setItem( topicOptionDO.getItem() );
        topicOptionDTO.setIsAnswer( topicOptionDO.getIsAnswer() );
        topicOptionDTO.setOptionNumber( topicOptionDO.getOptionNumber() );

        return topicOptionDTO;
    }

    @Override
    public List<TopicOptionDTO> topicOptionDOs2DTOs(List<TopicOptionDO> topicOptionDO) {
        if ( topicOptionDO == null ) {
            return null;
        }

        List<TopicOptionDTO> list = new ArrayList<TopicOptionDTO>( topicOptionDO.size() );
        for ( TopicOptionDO topicOptionDO1 : topicOptionDO ) {
            list.add( topicOptionDO2DTO( topicOptionDO1 ) );
        }

        return list;
    }

    @Override
    public UserReviewSingleChoiceDTO topicDO2UserReviewSingleChoiceDTO(ReviewTopicDO reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        UserReviewSingleChoiceDTO userReviewSingleChoiceDTO = new UserReviewSingleChoiceDTO();

        if ( reviewTopicDO.getId() != null ) {
            userReviewSingleChoiceDTO.setId( String.valueOf( reviewTopicDO.getId() ) );
        }
        if ( reviewTopicDO.getVocId() != null ) {
            userReviewSingleChoiceDTO.setVocId( String.valueOf( reviewTopicDO.getVocId() ) );
        }
        userReviewSingleChoiceDTO.setTopic( reviewTopicDO.getTopic() );
        userReviewSingleChoiceDTO.setVocabulary( reviewTopicDO.getVocabulary() );
        userReviewSingleChoiceDTO.setOptions( topicOptionDOs2DTOs( reviewTopicDO.getOptions() ) );

        return userReviewSingleChoiceDTO;
    }

    @Override
    public List<UserReviewSingleChoiceDTO> topicDOs2UserReviewSingleChoiceDTOs(List<ReviewTopicDO> reviewTopicDOs) {
        if ( reviewTopicDOs == null ) {
            return null;
        }

        List<UserReviewSingleChoiceDTO> list = new ArrayList<UserReviewSingleChoiceDTO>( reviewTopicDOs.size() );
        for ( ReviewTopicDO reviewTopicDO : reviewTopicDOs ) {
            list.add( topicDO2UserReviewSingleChoiceDTO( reviewTopicDO ) );
        }

        return list;
    }

    @Override
    public ReviewTopicDO singleTopicExcelDTO2DO(SingleTopicExcelDTO singleTopicExcelDTO, Long vocId) {
        if ( singleTopicExcelDTO == null && vocId == null ) {
            return null;
        }

        ReviewTopicDO reviewTopicDO = new ReviewTopicDO();

        if ( singleTopicExcelDTO != null ) {
            reviewTopicDO.setTopic( singleTopicExcelDTO.getTopic() );
        }
        reviewTopicDO.setVocId( vocId );
        reviewTopicDO.setTopicType( 1 );

        return reviewTopicDO;
    }

    @Override
    public DeleteTopicOperateDTO topicDO2DeleteTopicDTO(ReviewTopicDO reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        DeleteTopicOperateDTO deleteTopicOperateDTO = new DeleteTopicOperateDTO();

        deleteTopicOperateDTO.setId( reviewTopicDO.getId() );
        deleteTopicOperateDTO.setTopic( reviewTopicDO.getTopic() );
        deleteTopicOperateDTO.setVocabulary( reviewTopicDO.getVocabulary() );

        return deleteTopicOperateDTO;
    }

    @Override
    public DeleteSubTopicOperateDTO toDeleteSubTopicDTO(ReviewSubTopicDO reviewSubTopicDO) {
        if ( reviewSubTopicDO == null ) {
            return null;
        }

        DeleteSubTopicOperateDTO deleteSubTopicOperateDTO = new DeleteSubTopicOperateDTO();

        deleteSubTopicOperateDTO.setSubTopicId( reviewSubTopicDO.getId() );
        deleteSubTopicOperateDTO.setVocName( reviewSubTopicDO.getVocabulary() );
        deleteSubTopicOperateDTO.setSubTopic( reviewSubTopicDO.getTopicItem() );
        deleteSubTopicOperateDTO.setVocId( reviewSubTopicDO.getVocId() );

        return deleteSubTopicOperateDTO;
    }

    @Override
    public DeleteTopicOptionOperateDTO toDeleteTopicOptionDTO(TopicOptionDO topicOptionDO, String topic) {
        if ( topicOptionDO == null && topic == null ) {
            return null;
        }

        DeleteTopicOptionOperateDTO deleteTopicOptionOperateDTO = new DeleteTopicOptionOperateDTO();

        if ( topicOptionDO != null ) {
            deleteTopicOptionOperateDTO.setOptionId( topicOptionDO.getId() );
            deleteTopicOptionOperateDTO.setTid( topicOptionDO.getTid() );
            deleteTopicOptionOperateDTO.setOption( topicOptionDO.getItem() );
        }
        deleteTopicOptionOperateDTO.setTopic( topic );

        return deleteTopicOptionOperateDTO;
    }

    protected List<TopicOptionDO> topicOptionCommandListToTopicOptionDOList(List<TopicOptionCommand> list) {
        if ( list == null ) {
            return null;
        }

        List<TopicOptionDO> list1 = new ArrayList<TopicOptionDO>( list.size() );
        for ( TopicOptionCommand topicOptionCommand : list ) {
            list1.add( reviewSubTopicCommand2TopicDO( topicOptionCommand ) );
        }

        return list1;
    }

    protected TopicOptionDO topicCommandToTopicOptionDO(TopicCommand topicCommand) {
        if ( topicCommand == null ) {
            return null;
        }

        TopicOptionDO topicOptionDO = new TopicOptionDO();

        if ( topicCommand.getId() != null ) {
            topicOptionDO.setId( Long.parseLong( topicCommand.getId() ) );
        }

        return topicOptionDO;
    }

    protected ReviewSubTopicDTO reviewSubTopicDOToReviewSubTopicDTO(ReviewSubTopicDO reviewSubTopicDO) {
        if ( reviewSubTopicDO == null ) {
            return null;
        }

        ReviewSubTopicDTO reviewSubTopicDTO = new ReviewSubTopicDTO();

        if ( reviewSubTopicDO.getId() != null ) {
            reviewSubTopicDTO.setId( String.valueOf( reviewSubTopicDO.getId() ) );
        }
        if ( reviewSubTopicDO.getTid() != null ) {
            reviewSubTopicDTO.setTid( String.valueOf( reviewSubTopicDO.getTid() ) );
        }
        if ( reviewSubTopicDO.getVocId() != null ) {
            reviewSubTopicDTO.setVocId( String.valueOf( reviewSubTopicDO.getVocId() ) );
        }
        reviewSubTopicDTO.setVocabulary( reviewSubTopicDO.getVocabulary() );
        reviewSubTopicDTO.setTopicItem( reviewSubTopicDO.getTopicItem() );
        reviewSubTopicDTO.setSubTopicNumber( reviewSubTopicDO.getSubTopicNumber() );

        return reviewSubTopicDTO;
    }
}
