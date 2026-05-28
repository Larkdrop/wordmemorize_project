package com.cskaoyan.wordmemorize.mapper;


import com.cskaoyan.wordmemorize.dao.entity.UserVocRevDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocRevMapper;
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
public class UserVocRevMapperTest {

    @Resource
    UserVocRevMapper userVocRevMapper;

    @Sql(scripts = {"/test/sql/mapper/UserVocRev/getUserVocRevWithBook.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Test
    @Transactional
    public void getUserVocRevWithBook() {

        {
            // 正常包含1条
            List<UserVocRevDO> userVocRevWithBook = userVocRevMapper.getUserVocRevWithBook(1L, 3L);
            UserVocRevDO first = new UserVocRevDO();
            first.setId(6L);
            first.setVocId(5L);
            first.setUserId(1L);
            first.setReviewInterval(8);
            first.setType(0);

            assertThat(userVocRevWithBook.size()).isEqualTo(1);
            assertThat(userVocRevWithBook.get(0)).isEqualTo(first);
        }

        {
            // 正常包含, 多天
            List<UserVocRevDO> userVocRevWithBook = userVocRevMapper.getUserVocRevWithBook(1L, 1L);

            UserVocRevDO first = new UserVocRevDO();
            first.setId(2L);
            first.setVocId(1L);
            first.setUserId(1L);
            first.setReviewInterval(8);
            first.setType(0);

            UserVocRevDO second = new UserVocRevDO();
            second.setId(3L);
            second.setVocId(2L);
            second.setUserId(1L);
            second.setReviewInterval(8);
            second.setType(0);

            assertThat(userVocRevWithBook.size()).isEqualTo(2);

            List<UserVocRevDO> list = Arrays.asList(first, second);
            assertThat(userVocRevWithBook).containsExactlyInAnyOrderElementsOf(list);

        }

        {
            // 不包含
            List<UserVocRevDO> userVocRevWithBook = userVocRevMapper.getUserVocRevWithBook(1L, 10L);
            assertThat(userVocRevWithBook).isNullOrEmpty();
        }

    }
}
