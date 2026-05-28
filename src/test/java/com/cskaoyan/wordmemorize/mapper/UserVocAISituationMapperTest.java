package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationOptionDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocAISituationMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
public class UserVocAISituationMapperTest {

    @Resource
    UserVocAISituationMapper userVocAISituationMapper;


    @Sql(scripts = {"/test/sql/mapper/aiSituation/getAIReadSituationInfo.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getAIReadSituationInfo() {

        List<UserVocAISituationDO> aiReadSituationInfo
                = userVocAISituationMapper.getAIReadSituationInfo();


        UserVocAISituationDO first = new UserVocAISituationDO();
        first.setId(1L);
        first.setName("小初高");
        first.setStatus(1);
        first.setDescription("适合小学，初中，高中学生");

        UserVocAISituationOptionDO firstOption1 = new UserVocAISituationOptionDO();
        firstOption1.setId(1L);
        firstOption1.setName("小学");
        firstOption1.setDescription("适合小学生，贴近小学教材");
        firstOption1.setSituationId(1L);

        UserVocAISituationOptionDO firstOption2 = new UserVocAISituationOptionDO();
        firstOption2.setId(2L);
        firstOption2.setName("初中");
        firstOption2.setDescription("适合初中生, 贴近初中教材");
        firstOption2.setSituationId(1L);

        UserVocAISituationOptionDO firstOption3 = new UserVocAISituationOptionDO();
        firstOption3.setId(3L);
        firstOption3.setName("高中");
        firstOption3.setDescription("适合高中生, 贴近高中教材");
        firstOption3.setSituationId(1L);

        first.setOptions(Arrays.asList(firstOption1,firstOption2, firstOption3));


        UserVocAISituationDO second = new UserVocAISituationDO();
        second.setId(2L);
        second.setName("故事");
        second.setStatus(1);
        second.setDescription("故事短文");

        UserVocAISituationOptionDO secondOption1 = new UserVocAISituationOptionDO();
        secondOption1.setId(4L);
        secondOption1.setName("传奇故事");
        secondOption1.setDescription("");
        secondOption1.setSituationId(2L);

        UserVocAISituationOptionDO secondOption2 = new UserVocAISituationOptionDO();
        secondOption2.setId(5L);
        secondOption2.setName("童话故事");
        secondOption2.setDescription("");
        secondOption2.setSituationId(2L);

        UserVocAISituationOptionDO secondOption3 = new UserVocAISituationOptionDO();
        secondOption3.setId(6L);
        secondOption3.setName("科幻故事");
        secondOption3.setDescription("");
        secondOption3.setSituationId(2L);

        UserVocAISituationOptionDO secondOption4 = new UserVocAISituationOptionDO();
        secondOption4.setId(7L);
        secondOption4.setName("历史故事");
        secondOption4.setDescription("");
        secondOption4.setSituationId(2L);

        UserVocAISituationOptionDO secondOption5 = new UserVocAISituationOptionDO();
        secondOption5.setId(8L);
        secondOption5.setName("爱情故事");
        secondOption5.setDescription("");
        secondOption5.setSituationId(2L);
        second.setOptions(Arrays.asList(secondOption1,secondOption2, secondOption3,secondOption4,secondOption5));


        UserVocAISituationDO third = new UserVocAISituationDO();
        third.setId(3L);
        third.setName("对话");
        third.setStatus(1);
        third.setDescription("短篇对话");

        UserVocAISituationOptionDO thirdOption1 = new UserVocAISituationOptionDO();
        thirdOption1.setId(9L);
        thirdOption1.setName("日常对话");
        thirdOption1.setDescription("");
        thirdOption1.setSituationId(3L);

        UserVocAISituationOptionDO thirdOption2 = new UserVocAISituationOptionDO();
        thirdOption2.setId(10L);
        thirdOption2.setName("旅游对话");
        thirdOption2.setDescription("");
        thirdOption2.setSituationId(3L);

        UserVocAISituationOptionDO thirdOption3 = new UserVocAISituationOptionDO();
        thirdOption3.setId(11L);
        thirdOption3.setName("学术对话");
        thirdOption3.setDescription("");
        thirdOption3.setSituationId(3L);
        third.setOptions(Arrays.asList(thirdOption1,thirdOption2, thirdOption3));

        for (int i = 0; i < 3; i++) {
            UserVocAISituationDO actual = aiReadSituationInfo.get(i);
            if (actual.getId() == 1) {
                assertThat(actual).isEqualTo(first);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(first.getOptions());
            } else if (actual.getId() == 2) {
                assertThat(actual).isEqualTo(second);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(second.getOptions());
            } else {
                assertThat(actual).isEqualTo(third);
                assertThat(actual.getOptions())
                        .containsExactlyInAnyOrderElementsOf(third.getOptions());
            }

        }


    }


}
