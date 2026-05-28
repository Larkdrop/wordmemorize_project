package com.cskaoyan.wordmemorize.service.normal.app.pay;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cskaoyan.wordmemorize.common.constant.CommonConstant;
import com.cskaoyan.wordmemorize.common.constant.ResultCodeEnum;
import com.cskaoyan.wordmemorize.common.exception.BusinessException;
import com.cskaoyan.wordmemorize.dao.entity.UserDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundLogDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundStatisticsDO;
import com.cskaoyan.wordmemorize.dao.entity.VocPaySaleDO;
import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundLogMapper;
import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundStatisticsMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocPaySaleMapper;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.PayOrderDTO;
import com.cskaoyan.wordmemorize.dto.app.VocPaySaleDTO;
import com.cskaoyan.wordmemorize.request.PageRequest;
import com.cskaoyan.wordmemorize.request.PaySuccessNotifyCommand;
import com.cskaoyan.wordmemorize.request.VocPaySaleCommand;
import com.cskaoyan.wordmemorize.service.UserPayService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@SpringBootTest
public class UserPayServiceTest {

    @Resource
    UserPayService userPayService;

    @Resource
    VocPaySaleMapper vocPaySaleMapper;

    @Resource
    UserVocBoundLogMapper userVocBoundLogMapper;

    @Resource
    UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;

    @Resource
    UserMapper userMapper;

    @Sql(scripts = {"/test/sql/service/pay/prePay.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void prePayWithoutExceptionTest() {

        {
            // 单词上限
            Long userId = 1L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(1L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862778655203909633L + "");
            command.setItemName("增加500单词上限");
            command.setItemType(CommonConstant.PAY_TYPE_USER_VOC_BOUND);
            command.setItemType(1);
            command.setPayPrice(new BigDecimal("8"));
            command.setIsSignCard(false);

            PayOrderDTO payOrderDTO = userPayService.pay(command, userId);

            PayOrderDTO expected = new PayOrderDTO();
            expected.setId(1L + "");
            expected.setTotalAmount(new BigDecimal("8"));
            expected.setSubject("增加500单词上限");
            assertThat(payOrderDTO).isEqualTo(expected);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(1L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.NOT_PAY_SUCCESS);
            assertThat(vocPaySaleDO.getItemName()).isEqualTo("增加500单词上限");
        }

        {
            // 等级解锁
            // 单词上限
            Long userId = 1L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(2L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862841644862865410L + "");
            command.setItemName("LVL3");
            command.setItemType(CommonConstant.PAY_TYPE_USER_LEVEL);
            command.setPayPrice(new BigDecimal("3"));
            command.setIsSignCard(false);

            PayOrderDTO payOrderDTO = userPayService.pay(command, userId);

            PayOrderDTO expected = new PayOrderDTO();
            expected.setId(2L + "");
            expected.setTotalAmount(new BigDecimal("3"));
            expected.setSubject("LVL3");
            assertThat(payOrderDTO).isEqualTo(expected);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(2L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.NOT_PAY_SUCCESS);
            assertThat(vocPaySaleDO.getItemName()).isEqualTo("LVL3");

        }

        {
            // 等级解锁
            // 单词上限
            Long userId = 1L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(3L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862832354781495298L + "");
            command.setItemName("补签卡");
            command.setItemType(CommonConstant.PAY_TYPE_USER_RESIGN_CARD);
            command.setPayPrice(new BigDecimal("5"));
            command.setIsSignCard(Boolean.TRUE);

            PayOrderDTO payOrderDTO = userPayService.pay(command, userId);

            PayOrderDTO expected = new PayOrderDTO();
            expected.setId(3L + "");
            expected.setTotalAmount(new BigDecimal("5"));
            expected.setSubject("补签卡");
            assertThat(payOrderDTO).isEqualTo(expected);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(3L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.NOT_PAY_SUCCESS);
            assertThat(vocPaySaleDO.getItemName()).isEqualTo("补签卡");

        }

    }

    @Sql(scripts = {"/test/sql/service/pay/prePay.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void prePayExceptionTest() {

        {
            // 单词上限
            Long userId = 1L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(1L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862778655203909633L + "");
            command.setItemName("增加500单词上限");
            command.setItemType(CommonConstant.PAY_TYPE_USER_VOC_BOUND);
            command.setItemType(1);
            command.setPayPrice(new BigDecimal("7"));
            command.setIsSignCard(false);

            assertThatThrownBy(() -> userPayService.pay(command, userId))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining(ResultCodeEnum.PAY_PRICE_ERROR.getMessage());
        }

        {
            // 补签卡
            Long userId = 2L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(1L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862832354781495298L + "");
            command.setItemName("补签卡");
            command.setItemType(CommonConstant.PAY_TYPE_USER_RESIGN_CARD);
            command.setPayPrice(new BigDecimal("5"));
            command.setIsSignCard(true);

            assertThatThrownBy(() -> userPayService.pay(command, userId))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining(ResultCodeEnum.USER_ALREADY_OWN_RESIGN_CARD.getMessage());
        }


        {
            // 等级解锁
            Long userId = 2L;

            VocPaySaleCommand command = new VocPaySaleCommand();
            // 设置对象的属性
            command.setId(1L + "");
            command.setUserId(userId.toString());
            command.setItemId(1862845545695608833L + "");
            command.setItemName("LVL9");
            command.setItemType(CommonConstant.PAY_TYPE_USER_LEVEL);
            command.setPayPrice(new BigDecimal("9"));
            command.setIsSignCard(Boolean.FALSE);

            assertThatThrownBy(() -> userPayService.pay(command, userId))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining(ResultCodeEnum.LEVEL_UPGRADED.getMessage());

        }

    }

    @Sql(scripts = {"/test/sql/service/pay/paySuccess.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void paySuccessTest(){

        {
            // vocBound
            PaySuccessNotifyCommand paySuccessNotifyCommand
                    = new PaySuccessNotifyCommand();
            paySuccessNotifyCommand.setNotifyId(11111L);
            paySuccessNotifyCommand.setId(1L);
            paySuccessNotifyCommand.setTotalAmount(new BigDecimal("8"));
            paySuccessNotifyCommand.setTradeStatus("TRADE_SUCCESS");
            userPayService.paySuccess(paySuccessNotifyCommand, 1L);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(1L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.PAY_SUCCESS);

            // vocBoundLog
            LambdaQueryWrapper<UserVocBoundLogDO> userVocBoundLogWrapper = new LambdaQueryWrapper<>();
            userVocBoundLogWrapper.eq(UserVocBoundLogDO::getPaySaleId, 1L);
            UserVocBoundLogDO userVocBoundLogDO = userVocBoundLogMapper.selectOne(userVocBoundLogWrapper);
            assertThat(userVocBoundLogDO).isNotNull();
            assertThat(userVocBoundLogDO.getUserId()).isEqualTo(1L);
            assertThat(userVocBoundLogDO.getType()).isEqualTo(CommonConstant.USER_VOC_BOUND_CHANGE_TYPE_PAY);
            assertThat(userVocBoundLogDO.getCount()).isEqualTo(500);

            // vocBoundStatistics
            LambdaQueryWrapper<UserVocBoundStatisticsDO> userVocBoundStatisticsWrapper
                    = new LambdaQueryWrapper<>();
            userVocBoundStatisticsWrapper.eq(UserVocBoundStatisticsDO::getUserId, 1L);
            UserVocBoundStatisticsDO userVocBoundStatisticsDO
                    = userVocBoundStatisticsMapper.selectOne(userVocBoundStatisticsWrapper);
            assertThat(userVocBoundStatisticsDO.getPay()).isEqualTo(1000);
            assertThat(userVocBoundStatisticsDO.getTotal()).isEqualTo(1820);
            assertThat(userVocBoundStatisticsDO.getAvailable()).isEqualTo(1320);
        }

        // level
        {
            PaySuccessNotifyCommand paySuccessNotifyCommand
                    = new PaySuccessNotifyCommand();
            paySuccessNotifyCommand.setNotifyId(11111L);
            paySuccessNotifyCommand.setId(3L);
            paySuccessNotifyCommand.setTotalAmount(new BigDecimal("9"));
            paySuccessNotifyCommand.setTradeStatus("TRADE_SUCCESS");
            userPayService.paySuccess(paySuccessNotifyCommand, 2L);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(3L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.PAY_SUCCESS);

            // level
            UserDO userDO = userMapper.selectById(2L);
            assertThat(userDO.getLevelValue()).isEqualTo(9);
        }

        {
            // 补签卡
            PaySuccessNotifyCommand paySuccessNotifyCommand
                    = new PaySuccessNotifyCommand();
            paySuccessNotifyCommand.setNotifyId(11111L);
            paySuccessNotifyCommand.setId(2L);
            paySuccessNotifyCommand.setTotalAmount(new BigDecimal("5"));
            paySuccessNotifyCommand.setTradeStatus("TRADE_SUCCESS");
            userPayService.paySuccess(paySuccessNotifyCommand, 2L);

            VocPaySaleDO vocPaySaleDO = vocPaySaleMapper.selectById(2L);
            assertThat(vocPaySaleDO).isNotNull();
            assertThat(vocPaySaleDO.getStatus()).isEqualTo(CommonConstant.PAY_SUCCESS);

            // level
            UserDO userDO = userMapper.selectById(2L);
            assertThat(userDO.getHasSignCard()).isEqualTo(1);
        }
    }


    @Sql(scripts = {"/test/sql/service/pay/paySuccess.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void queryTradeStatusTest(){

        {
            // not success
            Integer i = userPayService.queryTradeStatus(3L);
            assertThat(i).isEqualTo(CommonConstant.NOT_PAY_SUCCESS);
        }

        {
            // success
            Integer i = userPayService.queryTradeStatus(4L);
            assertThat(i).isEqualTo(CommonConstant.PAY_SUCCESS);
        }
    }


    @Sql(scripts = {"/test/sql/service/pay/getPaySaleHistory.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
    @Transactional
    @Test
    public void getPaySaleHistory() {

        VocPaySaleDTO first = new VocPaySaleDTO();
        first.setId(1L + "");
        first.setUserId(1L + "");
        first.setItemName("解锁LVL5");
        first.setItemType(2);
        first.setPayPrice(new BigDecimal("8"));

        VocPaySaleDTO second = new VocPaySaleDTO();
        second.setId(2L + "");
        second.setUserId(1L + "");
        second.setItemName("增加1800个单词上限");
        second.setItemType(1);
        second.setPayPrice(new BigDecimal("25"));

        VocPaySaleDTO third = new VocPaySaleDTO();
        third.setId(3L + "");
        third.setItemName("补签卡");
        third.setItemType(3);
        third.setUserId(1L + "");
        third.setPayPrice(new BigDecimal("5"));

        {
            // 部分
            Long userId = 1L;
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPageNum(1);
            pageRequest.setCount(2);
            PageDTO<VocPaySaleDTO> paySaleHistory = userPayService.getPaySaleHistory(userId, pageRequest);

            assertThat(paySaleHistory.getTotalCount()).isEqualTo(3);

            List<VocPaySaleDTO> list1 = Arrays.asList(first, second);
            assertThat(paySaleHistory.getPageList()).containsExactlyInAnyOrderElementsOf(list1);
        }

        {
            // 部分
            Long userId = 1L;
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPageNum(1);
            pageRequest.setCount(3);
            PageDTO<VocPaySaleDTO> paySaleHistory = userPayService.getPaySaleHistory(userId, pageRequest);

            assertThat(paySaleHistory.getTotalCount()).isEqualTo(3);

            List<VocPaySaleDTO> list1 = Arrays.asList(first, second, third);
            assertThat(paySaleHistory.getPageList()).containsExactlyInAnyOrderElementsOf(list1);

        }

        {
            // none
            Long userId = 2L;
            PageRequest pageRequest = new PageRequest();
            pageRequest.setPageNum(1);
            pageRequest.setCount(3);
            PageDTO<VocPaySaleDTO> paySaleHistory = userPayService.getPaySaleHistory(userId, pageRequest);

            assertThat(paySaleHistory.getTotalCount()).isEqualTo(0);
        }

    }
}
