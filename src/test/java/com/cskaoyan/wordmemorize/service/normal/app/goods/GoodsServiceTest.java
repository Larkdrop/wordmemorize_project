package com.cskaoyan.wordmemorize.service.normal.app.goods;

import com.cskaoyan.wordmemorize.dto.admin.GoodsDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.request.GoodsPageRequest;
import com.cskaoyan.wordmemorize.request.PageRequest;
import com.cskaoyan.wordmemorize.service.GoodsService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
@SpringBootTest
public class GoodsServiceTest {

    @Resource
    GoodsService goodsService;

    @Sql(scripts = {"/test/sql/service/checkin/synchronizedUserCheckinData.sql", "/test/sql/mapper/levelprivilege/addLevel.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void  getGoodsPage() {
        GoodsPageRequest pageRequest = new GoodsPageRequest();
        pageRequest.setPageNum(2);
        pageRequest.setCount(5);
        PageDTO<GoodsDTO> goodsPage = goodsService.getGoodsPage(pageRequest);
        assertThat(goodsPage.getTotalCount()).isEqualTo(20);

        GoodsDTO first = new GoodsDTO();
        first.setName("LVL1");
        first.setPrice(new BigDecimal("1.00"));
        first.setValue(1);
        //first.setPriceType(2);
        first.setDesc("升到1级并拥有对应的等级1权限");

        GoodsDTO second = new GoodsDTO();
        second.setName("LVL2");
        second.setPrice(new BigDecimal("2.00"));
        second.setValue(2);
        //second.setPriceType(2);
        second.setDesc("升到2级并拥有对应的等级2权限");

        GoodsDTO third = new GoodsDTO();
        third.setName("LVL3");
        third.setPrice(new BigDecimal("3.00"));
        third.setValue(3);
        //third.setPriceType(2);
        third.setDesc("升到3级并拥有对应的等级3权限");

        GoodsDTO fourth = new GoodsDTO();
        fourth.setName("LVL4");
        fourth.setPrice(new BigDecimal("4.00"));
        fourth.setValue(4);
        //fourth.setPriceType(2);
        fourth.setDesc("升到4级并拥有对应的等级4权限");

        GoodsDTO fifth = new GoodsDTO();
        fifth.setName("LVL5");
        fifth.setPrice(new BigDecimal("5.00"));
        fifth.setValue(5);
        //fifth.setPriceType(2);
        fifth.setDesc("升到5级并拥有对应的等级5权限");

        List<GoodsDTO> list
                = Arrays.asList(first, second, third, fourth, fifth);

        assertThat(goodsPage.getPageList()).containsExactlyInAnyOrderElementsOf(list);

    }
}
