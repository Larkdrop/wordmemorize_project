package com.cskaoyan.wordmemorize.mapper;

import com.cskaoyan.wordmemorize.dao.entity.UserFavoriteDO;
import com.cskaoyan.wordmemorize.dao.entity.VocMeaningDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserFavoriteMapper;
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

public class UserFavoriteMapperTest {


    @Resource
    UserFavoriteMapper userFavoriteMapper;

    @Test
    @Sql(scripts = {"/test/sql/service/privilege/userFavorite.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    public void getUserFavoritePage() {
        Long userId = 2L;

        List<UserFavoriteDO> userFavoritePage = userFavoriteMapper.getUserFavoritePage(userId, "%");
        assertThat(userFavoritePage.size()).isEqualTo(2);


        // 创建第一个 UserFavorite 对象
        UserFavoriteDO userFavorite1 = new UserFavoriteDO();
        userFavorite1.setId(4L);
        userFavorite1.setUserId(2L);
        userFavorite1.setVocId(4L);
        userFavorite1.setVocContent("voc4");
        userFavorite1.setSelected(0);


        VocMeaningDO vocMeaningDO41 = new VocMeaningDO();
        vocMeaningDO41.setId(2L);
        vocMeaningDO41.setVocId(4L);
        vocMeaningDO41.setType("n.");
        vocMeaningDO41.setInterContent("voc4 的名词释义1");

        VocMeaningDO vocMeaningDO42 = new VocMeaningDO();
        vocMeaningDO42.setId(3L);
        vocMeaningDO42.setVocId(4L);
        vocMeaningDO42.setType("v.");
        vocMeaningDO42.setInterContent("voc4 的动词释义1");

        userFavorite1.setInterpretations(Arrays.asList(vocMeaningDO41, vocMeaningDO42));

        // 创建第二个 UserFavorite 对象
        UserFavoriteDO userFavorite2 = new UserFavoriteDO();
        userFavorite2.setId(5L);
        userFavorite2.setUserId(2L);
        userFavorite2.setVocId(5L);
        userFavorite2.setVocContent("voc5");
        userFavorite2.setSelected(1);

        VocMeaningDO vocMeaningDO51 = new VocMeaningDO();
        vocMeaningDO51.setId(4L);
        vocMeaningDO51.setType("n.");
        vocMeaningDO51.setVocId(5L);
        vocMeaningDO51.setInterContent("voc5 的名词释义1");

        userFavorite2.setInterpretations(Arrays.asList(vocMeaningDO51));
        assertThat(userFavoritePage).containsExactlyInAnyOrderElementsOf(Arrays.asList(userFavorite1, userFavorite2));
        assertThat(userFavoritePage.get(0).getInterpretations())
                .containsExactlyInAnyOrderElementsOf(Arrays.asList(vocMeaningDO41, vocMeaningDO42));
        assertThat(userFavoritePage.get(1).getInterpretations())
               .containsExactlyInAnyOrderElementsOf(Arrays.asList(vocMeaningDO51));
    }
}
