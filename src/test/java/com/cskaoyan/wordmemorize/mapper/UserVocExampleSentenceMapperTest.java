package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserVocExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocExampleSentenceMapper;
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
public class UserVocExampleSentenceMapperTest {

    @Resource
    UserVocExampleSentenceMapper userVocExampleSentenceMapper;

    @Sql(scripts = {"/test/sql/mapper/UserVocExampleSentence/getUserVocSentencePage.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getUserVocSentencePage() {


        UserVocExampleSentenceDO first = new UserVocExampleSentenceDO();
        first.setId(1L);
        first.setUserId(2L);
        first.setVocId(2L);
        first.setVocContent("voc1");
        first.setMeaning("meaning 11");
        first.setSentence("sentence 11");

        UserVocExampleSentenceDO second = new UserVocExampleSentenceDO();
        second.setId(2L);
        second.setUserId(2L);
        second.setVocId(2L);
        second.setVocContent("voc1");
        second.setMeaning("meaning 12");
        second.setSentence("sentence 12");

        UserVocExampleSentenceDO third = new UserVocExampleSentenceDO();
        third.setId(3L);
        third.setUserId(2L);
        third.setVocId(3L);
        third.setVocContent("voc2");
        third.setMeaning("meaning 21");
        third.setSentence("sentence 21");

        UserVocExampleSentenceDO fourth = new UserVocExampleSentenceDO();
        fourth.setId(4L);
        fourth.setUserId(2L);
        fourth.setVocId(3L);
        fourth.setVocContent("voc2");
        fourth.setMeaning("meaning 22");
        fourth.setSentence("sentence 22");

        UserVocExampleSentenceDO fifth = new UserVocExampleSentenceDO();
        fifth.setId(5L);
        fifth.setUserId(2L);
        fifth.setVocId(3L);
        fifth.setVocContent("voc2");
        fifth.setMeaning("meaning 23");
        fifth.setSentence("sentence 23");

        UserVocExampleSentenceDO sixth = new UserVocExampleSentenceDO();
        sixth.setId(6L);
        sixth.setUserId(2L);
        sixth.setVocId(4L);
        sixth.setVocContent("voc3");
        sixth.setMeaning("meaning 31");
        sixth.setSentence("sentence 31");

        {
            List<UserVocExampleSentenceDO> userVocSentencePage
                    = userVocExampleSentenceMapper.getUserVocSentencePage(2L, 2, 1);
            assertThat(userVocSentencePage).containsExactlyInAnyOrderElementsOf(Arrays.asList(third, fourth, fifth, sixth));
        }

        {
            List<UserVocExampleSentenceDO> userVocSentencePage
                    = userVocExampleSentenceMapper.getUserVocSentencePage(2L, 2, 0);
            assertThat(userVocSentencePage).containsExactlyInAnyOrderElementsOf(Arrays.asList(first, second, third, fourth, fifth));

        }

        {
            List<UserVocExampleSentenceDO> userVocSentencePage
                    = userVocExampleSentenceMapper.getUserVocSentencePage(2L, 3, 0);
            assertThat(userVocSentencePage).containsExactlyInAnyOrderElementsOf(Arrays.asList(first, second, third, fourth, fifth, sixth));

        }

    }

    @Sql(scripts = {"/test/sql/mapper/UserVocExampleSentence/getUserVocSentencePage.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void  getUserVocSentenceCount() {

        Integer userVocSentenceCount = userVocExampleSentenceMapper.getUserVocSentenceCount(2L);
        assertThat(userVocSentenceCount).isEqualTo(3);
    }
}
