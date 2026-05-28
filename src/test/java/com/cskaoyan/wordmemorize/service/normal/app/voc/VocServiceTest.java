package com.cskaoyan.wordmemorize.service.normal.app.voc;

import com.cskaoyan.wordmemorize.common.constant.ResultCodeEnum;
import com.cskaoyan.wordmemorize.common.exception.BusinessException;
import com.cskaoyan.wordmemorize.dto.admin.ExampleSentenceDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocMeaningDTO;
import com.cskaoyan.wordmemorize.dto.app.*;
import com.cskaoyan.wordmemorize.request.*;
import com.cskaoyan.wordmemorize.service.UserPrivilegeService;
import com.cskaoyan.wordmemorize.service.VocBookService;
import com.cskaoyan.wordmemorize.service.VocCategoryService;
import com.cskaoyan.wordmemorize.service.VocService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class VocServiceTest {

    @Resource
    VocService vocService;

    @Sql(scripts = {"/test/sql/service/voc/getDisplayBookChapterVocsInfoAll.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getDisplayBookChapterVocsInfoAll() {

        DisplayBookVocDTO voc1 = new DisplayBookVocDTO();
        voc1.setId(1L + "");
        voc1.setContent("voc1");
        voc1.setNotRemember(0);
        voc1.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc1.setId(1L + "");
        firstMeaningOfVoc1.setType("n");
        firstMeaningOfVoc1.setContent("voc1 n");
        DisplayVocInterpretationDTO secondMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc1.setId(2L + "");
        secondMeaningOfVoc1.setType("adj");
        secondMeaningOfVoc1.setContent("voc1 adj");
        voc1.setInterpretations(Arrays.asList(firstMeaningOfVoc1, secondMeaningOfVoc1));


        DisplayBookVocDTO voc2 = new DisplayBookVocDTO();
        DisplayVocInterpretationDTO firstMeaningOfVoc2 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc2.setId(3L + "");
        firstMeaningOfVoc2.setType("prop");
        firstMeaningOfVoc2.setContent("voc2 prop");
        voc2.setId(2L + "");
        voc2.setContent("voc2");
        voc2.setNotRemember(0);
        voc2.setReviewed(0);
        voc2.setInterpretations(Arrays.asList(firstMeaningOfVoc2));


        DisplayVocInterpretationDTO firstMeaningOfVoc3 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc3.setId(4L + "");
        firstMeaningOfVoc3.setType("adv");
        firstMeaningOfVoc3.setContent("voc3 adv");
        DisplayBookVocDTO voc3 = new DisplayBookVocDTO();
        voc3.setId(3L + "");
        voc3.setContent("voc3");
        voc3.setNotRemember(0);
        voc3.setReviewed(1);
        voc3.setInterpretations(Arrays.asList(firstMeaningOfVoc3));


        DisplayVocInterpretationDTO firstMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc4.setId(5L +"");
        firstMeaningOfVoc4.setType("adv");
        firstMeaningOfVoc4.setContent("voc4 adv");
        DisplayVocInterpretationDTO secondMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc4.setId(6L +"");
        secondMeaningOfVoc4.setType("v");
        secondMeaningOfVoc4.setContent("voc4 v");
        DisplayVocInterpretationDTO thirdMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc4.setId(7L +"");
        thirdMeaningOfVoc4.setType("n");
        thirdMeaningOfVoc4.setContent("voc4 n");



        DisplayBookVocDTO voc4 = new DisplayBookVocDTO();
        voc4.setId(4L + "");
        voc4.setContent("voc4");
        voc4.setNotRemember(0);
        voc4.setReviewed(1);
        voc4.setInterpretations(Arrays.asList(firstMeaningOfVoc4, secondMeaningOfVoc4, thirdMeaningOfVoc4));

        DisplayChapterDTO firstChapter = new DisplayChapterDTO();
        firstChapter.setId(1L + "");
        firstChapter.setChapterName("chapter1");
        firstChapter.setDisplayVocs(Arrays.asList(voc1, voc2, voc3, voc4));

        DisplayBookVocDTO voc5 = new DisplayBookVocDTO();
        voc5.setId(5L + "");
        voc5.setContent("voc5");
        voc5.setNotRemember(1);
        voc5.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc5 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc5.setId(8L + "");
        firstMeaningOfVoc5.setType("n");
        firstMeaningOfVoc5.setContent("voc5 n");
        voc5.setInterpretations(Arrays.asList(firstMeaningOfVoc5));

        DisplayBookVocDTO voc6 = new DisplayBookVocDTO();
        voc6.setId(6L + "");
        voc6.setContent("voc6");
        voc6.setNotRemember(1);
        voc6.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc6.setId(9L + "");
        firstMeaningOfVoc6.setType("adj");
        firstMeaningOfVoc6.setContent("voc6 adj");
        DisplayVocInterpretationDTO secondMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc6.setId(10L + "");
        secondMeaningOfVoc6.setType("prop");
        secondMeaningOfVoc6.setContent("voc6 prop");
        DisplayVocInterpretationDTO thirdMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc6.setId(11L + "");
        thirdMeaningOfVoc6.setType("adv");
        thirdMeaningOfVoc6.setContent("voc6 adv");
        voc6.setInterpretations(Arrays.asList(firstMeaningOfVoc6, secondMeaningOfVoc6, thirdMeaningOfVoc6));

        DisplayBookVocDTO voc7 = new DisplayBookVocDTO();
        voc7.setId(7L + "");
        voc7.setContent("voc7");
        voc7.setNotRemember(0);
        voc7.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc7 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc7.setId(12L +"");
        firstMeaningOfVoc7.setType("adv");
        firstMeaningOfVoc7.setContent("voc7 adv");
        voc7.setInterpretations(Arrays.asList(firstMeaningOfVoc7));

        DisplayBookVocDTO voc8 = new DisplayBookVocDTO();
        voc8.setId(8L +"");
        voc8.setContent("voc8");
        voc8.setNotRemember(0);
        voc8.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc8.setId(13L +"");
        firstMeaningOfVoc8.setType("v");
        firstMeaningOfVoc8.setContent("voc8 v");
        DisplayVocInterpretationDTO secondMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc8.setId(14L +"");
        secondMeaningOfVoc8.setType("n");
        secondMeaningOfVoc8.setContent("voc8 n");
        voc8.setInterpretations(Arrays.asList(firstMeaningOfVoc8, secondMeaningOfVoc8));

        DisplayChapterDTO secondChapter = new DisplayChapterDTO();
        secondChapter.setId(2L +"");
        secondChapter.setChapterName("chapter2");
        secondChapter.setDisplayVocs(Arrays.asList(voc5, voc6, voc7, voc8));

        PageDTO<DisplayChapterDTO> displayChapterDTOPageDTO = new PageDTO<>();
        displayChapterDTOPageDTO.setTotalCount(2L);
        displayChapterDTOPageDTO.setPageList(Arrays.asList(firstChapter, secondChapter));

        {
            // 查询所有
            AppVocPageRequest appVocPageRequest = new AppVocPageRequest();
            appVocPageRequest.setBookId(11L + "");
            appVocPageRequest.setPageNum(1);
            appVocPageRequest.setCount(3);
            appVocPageRequest.setUserId(1L + "");
            PageDTO<DisplayChapterDTO> displayBookChapterVocsInfo
                    = vocService.getDisplayBookChapterVocsInfo(appVocPageRequest);

            assertThat(displayBookChapterVocsInfo.getTotalCount()).isEqualTo(2L);
            DisplayChapterDTO firstActualChapter = displayBookChapterVocsInfo.getPageList().get(0);
            assertThat(firstActualChapter).isEqualTo(firstChapter);
            assertThat(firstActualChapter.getDisplayVocs()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs());

            Map<String, DisplayBookVocDTO> firstVocMap = firstChapter.getDisplayVocs()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(firstVocMap.get("voc1").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(0).getInterpretations());
            assertThat(firstVocMap.get("voc2").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(1).getInterpretations());
            assertThat(firstVocMap.get("voc3").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(2).getInterpretations());
            assertThat(firstVocMap.get("voc4").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(3).getInterpretations());


            DisplayChapterDTO actualSecondChapter = displayBookChapterVocsInfo.getPageList().get(1);
            assertThat(actualSecondChapter).isEqualTo(secondChapter);
            assertThat(actualSecondChapter.getDisplayVocs())
                    .containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs());
            Map<String, DisplayBookVocDTO> secondVocMap = secondChapter.getDisplayVocs()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(secondVocMap.get("voc5").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(0).getInterpretations());
            assertThat(secondVocMap.get("voc6").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(1).getInterpretations());
            assertThat(secondVocMap.get("voc7").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(2).getInterpretations());
            assertThat(secondVocMap.get("voc8").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(3).getInterpretations());

        }


    }
    @Sql(scripts = {"/test/sql/service/voc/getDisplayBookChapterVocsInfoPartial.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getDisplayBookVocsInfoPartial() {

        DisplayBookVocDTO voc1 = new DisplayBookVocDTO();
        voc1.setId(1L +"");
        voc1.setContent("voc1");
        voc1.setNotRemember(0);
        voc1.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc1.setId(1L +"");
        firstMeaningOfVoc1.setType("n");
        firstMeaningOfVoc1.setContent("voc1 n");
        DisplayVocInterpretationDTO secondMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc1.setId(2L +"");
        secondMeaningOfVoc1.setType("adj");
        secondMeaningOfVoc1.setContent("voc1 adj");
        voc1.setInterpretations(Arrays.asList(firstMeaningOfVoc1, secondMeaningOfVoc1));


        DisplayBookVocDTO voc2 = new DisplayBookVocDTO();
        DisplayVocInterpretationDTO firstMeaningOfVoc2 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc2.setId(3L + "");
        firstMeaningOfVoc2.setType("prop");
        firstMeaningOfVoc2.setContent("voc2 prop");
        voc2.setId(2L +"");
        voc2.setContent("voc2");
        voc2.setNotRemember(0);
        voc2.setReviewed(0);
        voc2.setInterpretations(Arrays.asList(firstMeaningOfVoc2));


        DisplayVocInterpretationDTO firstMeaningOfVoc3 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc3.setId(4L +"");
        firstMeaningOfVoc3.setType("adv");
        firstMeaningOfVoc3.setContent("voc3 adv");
        DisplayBookVocDTO voc3 = new DisplayBookVocDTO();
        voc3.setId(3L +"");
        voc3.setContent("voc3");
        voc3.setNotRemember(0);
        voc3.setReviewed(1);
        voc3.setInterpretations(Arrays.asList(firstMeaningOfVoc3));


        DisplayVocInterpretationDTO firstMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc4.setId(5L + "");
        firstMeaningOfVoc4.setType("adv");
        firstMeaningOfVoc4.setContent("voc4 adv");
        DisplayVocInterpretationDTO secondMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc4.setId(6L + "");
        secondMeaningOfVoc4.setType("v");
        secondMeaningOfVoc4.setContent("voc4 v");
        DisplayVocInterpretationDTO thirdMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc4.setId(7L + "");
        thirdMeaningOfVoc4.setType("n");
        thirdMeaningOfVoc4.setContent("voc4 n");



        DisplayBookVocDTO voc4 = new DisplayBookVocDTO();
        voc4.setId(4L + "");
        voc4.setContent("voc4");
        voc4.setNotRemember(0);
        voc4.setReviewed(1);
        voc4.setInterpretations(Arrays.asList(firstMeaningOfVoc4, secondMeaningOfVoc4, thirdMeaningOfVoc4));

        DisplayChapterDTO firstChapter = new DisplayChapterDTO();
        firstChapter.setId(1L + "");
        firstChapter.setChapterName("chapter1");
        firstChapter.setDisplayVocs(Arrays.asList(voc1, voc2, voc3, voc4));

        DisplayBookVocDTO voc5 = new DisplayBookVocDTO();
        voc5.setId(5L + "");
        voc5.setContent("voc5");
        voc5.setNotRemember(1);
        voc5.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc5 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc5.setId(8L + "");
        firstMeaningOfVoc5.setType("n");
        firstMeaningOfVoc5.setContent("voc5 n");
        voc5.setInterpretations(Arrays.asList(firstMeaningOfVoc5));

        DisplayBookVocDTO voc6 = new DisplayBookVocDTO();
        voc6.setId(6L + "");
        voc6.setContent("voc6");
        voc6.setNotRemember(1);
        voc6.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc6.setId(9L + "");
        firstMeaningOfVoc6.setType("adj");
        firstMeaningOfVoc6.setContent("voc6 adj");
        DisplayVocInterpretationDTO secondMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc6.setId(10L + "");
        secondMeaningOfVoc6.setType("prop");
        secondMeaningOfVoc6.setContent("voc6 prop");
        DisplayVocInterpretationDTO thirdMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc6.setId(11L + "");
        thirdMeaningOfVoc6.setType("adv");
        thirdMeaningOfVoc6.setContent("voc6 adv");
        voc6.setInterpretations(Arrays.asList(firstMeaningOfVoc6, secondMeaningOfVoc6, thirdMeaningOfVoc6));

        DisplayBookVocDTO voc7 = new DisplayBookVocDTO();
        voc7.setId(7L + "");
        voc7.setContent("voc7");
        voc7.setNotRemember(0);
        voc7.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc7 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc7.setId(12L + "");
        firstMeaningOfVoc7.setType("adv");
        firstMeaningOfVoc7.setContent("voc7 adv");
        voc7.setInterpretations(Arrays.asList(firstMeaningOfVoc7));

        DisplayBookVocDTO voc8 = new DisplayBookVocDTO();
        voc8.setId(8L + "");
        voc8.setContent("voc8");
        voc8.setNotRemember(1);
        voc8.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc8.setId(13L + "");
        firstMeaningOfVoc8.setType("v");
        firstMeaningOfVoc8.setContent("voc8 v");
        DisplayVocInterpretationDTO secondMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc8.setId(14L +"");
        secondMeaningOfVoc8.setType("n");
        secondMeaningOfVoc8.setContent("voc8 n");
        voc8.setInterpretations(Arrays.asList(firstMeaningOfVoc8, secondMeaningOfVoc8));

        DisplayChapterDTO secondChapter = new DisplayChapterDTO();
        secondChapter.setId(2L + "");
        secondChapter.setChapterName("chapter2");
        secondChapter.setDisplayVocs(Arrays.asList(voc5, voc6, voc7, voc8));

        PageDTO<DisplayChapterDTO> displayChapterDTOPageDTO = new PageDTO<>();
        displayChapterDTOPageDTO.setTotalCount(2L);
        displayChapterDTOPageDTO.setPageList(Arrays.asList(firstChapter, secondChapter));
        {
            // 前半
            AppVocPageRequest appVocPageRequest = new AppVocPageRequest();
            appVocPageRequest.setBookId(11L + "");
            appVocPageRequest.setPageNum(1);
            appVocPageRequest.setCount(1);
            appVocPageRequest.setUserId(1L + "");
            PageDTO<DisplayChapterDTO> displayBookChapterVocsInfo
                    = vocService.getDisplayBookChapterVocsInfo(appVocPageRequest);

            assertThat(displayBookChapterVocsInfo.getTotalCount()).isEqualTo(2L);
            DisplayChapterDTO firstActualChapter = displayBookChapterVocsInfo.getPageList().get(0);
            assertThat(firstActualChapter).isEqualTo(firstChapter);
            assertThat(firstActualChapter.getDisplayVocs()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs());

            Map<String, DisplayBookVocDTO> firstVocMap = firstChapter.getDisplayVocs()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(firstVocMap.get("voc1").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(0).getInterpretations());
            assertThat(firstVocMap.get("voc2").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(1).getInterpretations());
            assertThat(firstVocMap.get("voc3").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(2).getInterpretations());
            assertThat(firstVocMap.get("voc4").getInterpretations()).containsExactlyInAnyOrderElementsOf(firstChapter.getDisplayVocs().get(3).getInterpretations());

        }

        {
            // 后半
            AppVocPageRequest appVocPageRequest = new AppVocPageRequest();
            appVocPageRequest.setBookId(11L + "");
            appVocPageRequest.setPageNum(2);
            appVocPageRequest.setCount(1);
            appVocPageRequest.setUserId(1L + "");
            PageDTO<DisplayChapterDTO> displayBookChapterVocsInfo
                    = vocService.getDisplayBookChapterVocsInfo(appVocPageRequest);


            DisplayChapterDTO actualSecondChapter = displayBookChapterVocsInfo.getPageList().get(0);
            assertThat(actualSecondChapter).isEqualTo(secondChapter);
            assertThat(actualSecondChapter.getDisplayVocs())
                    .containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs());
            Map<String, DisplayBookVocDTO> secondVocMap = secondChapter.getDisplayVocs()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(secondVocMap.get("voc5").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(0).getInterpretations());
            assertThat(secondVocMap.get("voc6").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(1).getInterpretations());
            assertThat(secondVocMap.get("voc7").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(2).getInterpretations());
            assertThat(secondVocMap.get("voc8").getInterpretations()).containsExactlyInAnyOrderElementsOf(secondChapter.getDisplayVocs().get(3).getInterpretations());
        }
    }
    @Sql(scripts = {"/test/sql/service/voc/getDisplayBookVocsInfo.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getDisplayBookVocsInfo() {

        DisplayBookVocDTO voc1 = new DisplayBookVocDTO();
        voc1.setId(1L + "");
        voc1.setContent("voc1");
        voc1.setNotRemember(0);
        voc1.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc1.setId(1L + "");
        firstMeaningOfVoc1.setType("n");
        firstMeaningOfVoc1.setContent("voc1 n");
        DisplayVocInterpretationDTO secondMeaningOfVoc1 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc1.setId(2L + "");
        secondMeaningOfVoc1.setType("adj");
        secondMeaningOfVoc1.setContent("voc1 adj");
        voc1.setInterpretations(Arrays.asList(firstMeaningOfVoc1, secondMeaningOfVoc1));


        DisplayBookVocDTO voc2 = new DisplayBookVocDTO();
        DisplayVocInterpretationDTO firstMeaningOfVoc2 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc2.setId(3L + "");
        firstMeaningOfVoc2.setType("prop");
        firstMeaningOfVoc2.setContent("voc2 prop");
        voc2.setId(2L + "");
        voc2.setContent("voc2");
        voc2.setNotRemember(0);
        voc2.setReviewed(0);
        voc2.setInterpretations(Arrays.asList(firstMeaningOfVoc2));


        DisplayBookVocDTO voc3 = new DisplayBookVocDTO();
        DisplayVocInterpretationDTO firstMeaningOfVoc3 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc3.setId(4L + "");
        firstMeaningOfVoc3.setType("adv");
        firstMeaningOfVoc3.setContent("voc3 adv");
        voc3.setId(3L + "");
        voc3.setContent("voc3");
        voc3.setNotRemember(0);
        voc3.setReviewed(1);
        voc3.setInterpretations(Arrays.asList(firstMeaningOfVoc3));


        DisplayVocInterpretationDTO firstMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc4.setId(5L +"");
        firstMeaningOfVoc4.setType("adv");
        firstMeaningOfVoc4.setContent("voc4 adv");
        DisplayVocInterpretationDTO secondMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc4.setId(6L + "");
        secondMeaningOfVoc4.setType("v");
        secondMeaningOfVoc4.setContent("voc4 v");
        DisplayVocInterpretationDTO thirdMeaningOfVoc4 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc4.setId(7L + "");
        thirdMeaningOfVoc4.setType("n");
        thirdMeaningOfVoc4.setContent("voc4 n");



        DisplayBookVocDTO voc4 = new DisplayBookVocDTO();
        voc4.setId(4L + "");
        voc4.setContent("voc4");
        voc4.setNotRemember(0);
        voc4.setReviewed(1);
        voc4.setInterpretations(Arrays.asList(firstMeaningOfVoc4, secondMeaningOfVoc4, thirdMeaningOfVoc4));


        DisplayBookVocDTO voc5 = new DisplayBookVocDTO();
        voc5.setId(5L + "");
        voc5.setContent("voc5");
        voc5.setNotRemember(1);
        voc5.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc5 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc5.setId(8L + "");
        firstMeaningOfVoc5.setType("n");
        firstMeaningOfVoc5.setContent("voc5 n");
        voc5.setInterpretations(Arrays.asList(firstMeaningOfVoc5));

        DisplayBookVocDTO voc6 = new DisplayBookVocDTO();
        voc6.setId(6L + "");
        voc6.setContent("voc6");
        voc6.setNotRemember(1);
        voc6.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc6.setId(9L + "");
        firstMeaningOfVoc6.setType("adj");
        firstMeaningOfVoc6.setContent("voc6 adj");
        DisplayVocInterpretationDTO secondMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc6.setId(10L + "");
        secondMeaningOfVoc6.setType("prop");
        secondMeaningOfVoc6.setContent("voc6 prop");
        DisplayVocInterpretationDTO thirdMeaningOfVoc6 = new DisplayVocInterpretationDTO();
        thirdMeaningOfVoc6.setId(11L + "");
        thirdMeaningOfVoc6.setType("adv");
        thirdMeaningOfVoc6.setContent("voc6 adv");
        voc6.setInterpretations(Arrays.asList(firstMeaningOfVoc6, secondMeaningOfVoc6, thirdMeaningOfVoc6));

        DisplayBookVocDTO voc7 = new DisplayBookVocDTO();
        voc7.setId(7L + "");
        voc7.setContent("voc7");
        voc7.setNotRemember(0);
        voc7.setReviewed(1);

        DisplayVocInterpretationDTO firstMeaningOfVoc7 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc7.setId(12L + "");
        firstMeaningOfVoc7.setType("adv");
        firstMeaningOfVoc7.setContent("voc7 adv");
        voc7.setInterpretations(Arrays.asList(firstMeaningOfVoc7));

        DisplayBookVocDTO voc8 = new DisplayBookVocDTO();
        voc8.setId(8L + "");
        voc8.setContent("voc8");
        voc8.setNotRemember(0);
        voc8.setReviewed(1);
        DisplayVocInterpretationDTO firstMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        firstMeaningOfVoc8.setId(13L + "");
        firstMeaningOfVoc8.setType("v");
        firstMeaningOfVoc8.setContent("voc8 v");
        DisplayVocInterpretationDTO secondMeaningOfVoc8 = new DisplayVocInterpretationDTO();
        secondMeaningOfVoc8.setId(14L + "");
        secondMeaningOfVoc8.setType("n");
        secondMeaningOfVoc8.setContent("voc8 n");
        voc8.setInterpretations(Arrays.asList(firstMeaningOfVoc8, secondMeaningOfVoc8));

        {
            PageDTO<DisplayBookVocDTO> displayBookVocDTOPageDTO = new PageDTO<>();
            displayBookVocDTOPageDTO.setTotalCount(8L);
            List<DisplayBookVocDTO> list1 = Arrays.asList(voc1, voc2, voc3, voc4);
            displayBookVocDTOPageDTO.setPageList(list1);
            // 前半
            AppVocPageRequest appVocPageRequest = new AppVocPageRequest();
            appVocPageRequest.setBookId(11L + "");
            appVocPageRequest.setPageNum(1);
            appVocPageRequest.setCount(4);
            appVocPageRequest.setUserId(1L + "");

            PageDTO<DisplayBookVocDTO> displayBookVocsInfo = vocService.getDisplayBookVocsInfo(appVocPageRequest);

            assertThat(displayBookVocsInfo.getTotalCount()).isEqualTo(8L);
            assertThat(displayBookVocsInfo.getPageList()).containsExactlyInAnyOrderElementsOf(list1);

            Map<String, DisplayBookVocDTO> firstVocMap = displayBookVocsInfo.getPageList()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(firstVocMap.get("voc1").getInterpretations()).containsExactlyInAnyOrderElementsOf(list1.get(0).getInterpretations());
            assertThat(firstVocMap.get("voc2").getInterpretations()).containsExactlyInAnyOrderElementsOf(list1.get(1).getInterpretations());
            assertThat(firstVocMap.get("voc3").getInterpretations()).containsExactlyInAnyOrderElementsOf(list1.get(2).getInterpretations());
            assertThat(firstVocMap.get("voc4").getInterpretations()).containsExactlyInAnyOrderElementsOf(list1.get(3).getInterpretations());

        }

        {

            PageDTO<DisplayBookVocDTO> displayBookVocDTOPageDTO = new PageDTO<>();
            displayBookVocDTOPageDTO.setTotalCount(8L);
            List<DisplayBookVocDTO> list2 = Arrays.asList(voc5, voc6, voc7, voc8);
            displayBookVocDTOPageDTO.setPageList(list2);
            // 后半
            AppVocPageRequest appVocPageRequest = new AppVocPageRequest();
            appVocPageRequest.setBookId(11L + "");
            appVocPageRequest.setPageNum(2);
            appVocPageRequest.setCount(4);
            appVocPageRequest.setUserId(1L + "");

            PageDTO<DisplayBookVocDTO> displayBookVocsInfo = vocService.getDisplayBookVocsInfo(appVocPageRequest);

            assertThat(displayBookVocsInfo.getTotalCount()).isEqualTo(8L);
            assertThat(displayBookVocsInfo.getPageList()).containsExactlyInAnyOrderElementsOf(list2);

            Map<String, DisplayBookVocDTO> firstVocMap = displayBookVocsInfo.getPageList()
                    .stream().collect(Collectors.toMap(voc -> voc.getContent(), voc -> voc));
            assertThat(firstVocMap.get("voc5").getInterpretations()).containsExactlyInAnyOrderElementsOf(list2.get(0).getInterpretations());
            assertThat(firstVocMap.get("voc6").getInterpretations()).containsExactlyInAnyOrderElementsOf(list2.get(1).getInterpretations());
            assertThat(firstVocMap.get("voc7").getInterpretations()).containsExactlyInAnyOrderElementsOf(list2.get(2).getInterpretations());
            assertThat(firstVocMap.get("voc8").getInterpretations()).containsExactlyInAnyOrderElementsOf(list2.get(3).getInterpretations());

        }


    }



    @Sql(scripts = {"/test/sql/service/voc/getVocDetail.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getVocDetail() {

        {
            // reviewed

            Long userId = 1L;
            Long vocId = 11L;
            VocDTO vocDetail = vocService.getVocDetail(vocId, userId);

            VocDTO vocDTO = new VocDTO();
            vocDTO.setId(11L + "");
            vocDTO.setContent("voc1");
            vocDTO.setNotRemember(0);
            vocDTO.setReviewed(1);
            vocDTO.setUkPhonetic("[uk]");
            vocDTO.setUsPhonetic("[us]");
            vocDTO.setUkPronounciation("voc1-uk");
            vocDTO.setUsPronounciation("voc1-us");

            VocMeaningDTO firstVocMeaningDTO = new VocMeaningDTO();
            firstVocMeaningDTO.setId(11L + "");
            firstVocMeaningDTO.setVocId(11L + "");
            firstVocMeaningDTO.setType("n");
            firstVocMeaningDTO.setInterContent("voc1 n");

            VocMeaningDTO secondVocMeaningDTO = new VocMeaningDTO();
            secondVocMeaningDTO.setId(12L + "");
            secondVocMeaningDTO.setVocId(11L + "");
            secondVocMeaningDTO.setType("v");
            secondVocMeaningDTO.setInterContent("voc1 v");

            vocDTO.setInterpretations(Arrays.asList(firstVocMeaningDTO, secondVocMeaningDTO));

            ExampleSentenceDTO firstExampleSentenceDTO = new ExampleSentenceDTO();
            firstExampleSentenceDTO.setId(11L + "");
            firstExampleSentenceDTO.setVocId(11L + "");
            firstExampleSentenceDTO.setContent("voc1 sentence");
            firstExampleSentenceDTO.setMeaning("voc1 例句1");
            vocDTO.setExamples(Arrays.asList(firstExampleSentenceDTO));


            UserExampleSentenceDTO userExampleSentenceDTO = new UserExampleSentenceDTO();
            userExampleSentenceDTO.setId(11L + "");
            userExampleSentenceDTO.setUserId(1L + "");
            userExampleSentenceDTO.setVocId(11L + "");
            userExampleSentenceDTO.setSentence("user voc1 sentence");
            userExampleSentenceDTO.setMeaning("用户voc1的第一个例句");
            vocDTO.setUserExamples(Arrays.asList(userExampleSentenceDTO));

            assertThat(vocDetail).isEqualTo(vocDTO);
            assertThat(vocDetail.getInterpretations()).containsExactlyInAnyOrderElementsOf(vocDTO.getInterpretations());
            assertThat(vocDetail.getExamples()).containsExactlyInAnyOrderElementsOf(vocDTO.getExamples());
            assertThat(vocDetail.getUserExamples()).containsExactlyInAnyOrderElementsOf(vocDTO.getUserExamples());
        }

        {
            // reviewed

            Long userId = 1L;
            Long vocId = 12L;
            VocDTO vocDetail = vocService.getVocDetail(vocId, userId);

            VocDTO vocDTO = new VocDTO();
            vocDTO.setId(12L + "");
            vocDTO.setContent("voc2");
            vocDTO.setNotRemember(1);
            vocDTO.setReviewed(0);
            vocDTO.setUkPhonetic("[uk]");
            vocDTO.setUsPhonetic("[us]");
            vocDTO.setUkPronounciation("voc2-uk");
            vocDTO.setUsPronounciation("voc2-us");

            VocMeaningDTO firstVocMeaningDTO = new VocMeaningDTO();
            firstVocMeaningDTO.setId(13L + "");
            firstVocMeaningDTO.setVocId(12L + "");
            firstVocMeaningDTO.setType("adj");
            firstVocMeaningDTO.setInterContent("voc2 adj");

            VocMeaningDTO secondVocMeaningDTO = new VocMeaningDTO();
            secondVocMeaningDTO.setId(14L + "");
            secondVocMeaningDTO.setVocId(12L + "");
            secondVocMeaningDTO.setType("prep");
            secondVocMeaningDTO.setInterContent("voc2 prep");

            vocDTO.setInterpretations(Arrays.asList(firstVocMeaningDTO, secondVocMeaningDTO));

            ExampleSentenceDTO firstExampleSentenceDTO = new ExampleSentenceDTO();
            firstExampleSentenceDTO.setId(12L + "");
            firstExampleSentenceDTO.setVocId(12L + "");
            firstExampleSentenceDTO.setContent("voc2");
            firstExampleSentenceDTO.setMeaning("voc2 sentence");
            vocDTO.setExamples(Arrays.asList(firstExampleSentenceDTO));


            UserExampleSentenceDTO userExampleSentenceDTO = new UserExampleSentenceDTO();
            userExampleSentenceDTO.setId(12L + "");
            userExampleSentenceDTO.setUserId(1L + "");
            userExampleSentenceDTO.setVocId(12L + "");
            userExampleSentenceDTO.setSentence("user voc2 sentence");
            userExampleSentenceDTO.setMeaning("用户voc2的第一个例句");
            vocDTO.setUserExamples(Arrays.asList(userExampleSentenceDTO));

            assertThat(vocDetail).isEqualTo(vocDTO);
            assertThat(vocDetail.getInterpretations()).containsExactlyInAnyOrderElementsOf(vocDTO.getInterpretations());
            assertThat(vocDetail.getExamples()).containsExactlyInAnyOrderElementsOf(vocDTO.getExamples());
            assertThat(vocDetail.getUserExamples()).containsExactlyInAnyOrderElementsOf(vocDTO.getUserExamples());
        }

    }

    @Sql(scripts = {"/test/sql/service/voc/getVocDetail.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getVocDetailWhenVocNotExist() {
        assertThatThrownBy(() -> vocService.getVocDetail(13L, 1L))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining(ResultCodeEnum.VOC_NOT_EXIST.getMessage());
    }



    @Resource
    VocCategoryService vocCategoryService;

    @Resource
    VocBookService vocBookService;

    @Resource
    UserPrivilegeService userPrivilegeService;


    @Sql(scripts = {"/test/sql/service/voc/getUserChooseCountInBook.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getUserChooseCountInBook() {

        {
            // normal
            UserBookStatisticsDTO userChooseCountInBook = vocService.getUserChooseCountInBook(1L, 100L);
            assertThat(userChooseCountInBook.getSelected()).isEqualTo(3);
            assertThat(userChooseCountInBook.getTotal()).isEqualTo(4);
            assertThat(userChooseCountInBook.getUnSelected()).isEqualTo(1);
        }

        {
            // user not exist
            UserBookStatisticsDTO userChooseCountInBook = vocService.getUserChooseCountInBook(2L, 100L);
            assertThat(userChooseCountInBook.getSelected()).isEqualTo(0);
            assertThat(userChooseCountInBook.getTotal()).isEqualTo(4);
            assertThat(userChooseCountInBook.getUnSelected()).isEqualTo(4);
        }

        {
            // book not exist
            UserBookStatisticsDTO userChooseCountInBook = vocService.getUserChooseCountInBook(3L, 500L);
            assertThat(userChooseCountInBook.getSelected()).isEqualTo(0);
            assertThat(userChooseCountInBook.getTotal()).isEqualTo(0);
            assertThat(userChooseCountInBook.getUnSelected()).isEqualTo(0);
        }
    }

    @Sql(scripts = {"/test/sql/service/voc/getSelectedBookStatistics.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getSelectedBookStatistics() {
        UserVocBookStatisticsDTO selectedBookStatistics = userPrivilegeService.getSelectedBookStatistics(1L, 101L);
        assertThat(selectedBookStatistics.getFamiliar()).isEqualTo(2);
        assertThat(selectedBookStatistics.getNotStarted()).isEqualTo(0);
        assertThat(selectedBookStatistics.getUnFamiliar()).isEqualTo(2);
        assertThat(selectedBookStatistics.getGeneral()).isEqualTo(1);

    }
}
