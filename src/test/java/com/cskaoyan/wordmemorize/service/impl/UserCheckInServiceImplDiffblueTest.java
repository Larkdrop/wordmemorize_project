//package com.cskaoyan.wordmemorize.service.impl;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNull;
//import static org.junit.jupiter.api.Assertions.assertSame;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.ArgumentMatchers.isA;
//import static org.mockito.ArgumentMatchers.isNull;
//import static org.mockito.Mockito.atLeast;
//import static org.mockito.Mockito.doNothing;
//import static org.mockito.Mockito.doThrow;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//import com.baomidou.mybatisplus.core.conditions.Wrapper;
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
//import com.baomidou.mybatisplus.core.metadata.IPage;
//import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.cskaoyan.wordmemorize.converter.ReviewConverter;
//import com.cskaoyan.wordmemorize.converter.ReviewConverterImpl;
//import com.cskaoyan.wordmemorize.dao.entity.*;
//import com.cskaoyan.wordmemorize.dao.mapper.LevelMapper;
//import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinMapper;
//import com.cskaoyan.wordmemorize.dao.mapper.UserCheckinStatisticsMapper;
//import com.cskaoyan.wordmemorize.dao.mapper.UserMapper;
//import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundLogMapper;
//import com.cskaoyan.wordmemorize.dao.mapper.UserVocBoundStatisticsMapper;
//import com.cskaoyan.wordmemorize.dto.PageDTO;
//import com.cskaoyan.wordmemorize.dto.UserCheckinDTO;
//import com.cskaoyan.wordmemorize.dto.UserCheckinStatisticsDTO;
//import com.cskaoyan.wordmemorize.request.PageRequest;
//import com.cskaoyan.wordmemorize.request.UserCheckinCommand;
//
//import java.io.Serializable;
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//import org.apache.ibatis.session.SqlSessionFactory;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.dao.DuplicateKeyException;
//import org.springframework.test.context.ContextConfiguration;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//
//import static org.assertj.core.api.Assertions.*;
//
//@ContextConfiguration(classes = {UserCheckInServiceImpl.class, ReviewConverterImpl.class})
//@ExtendWith(SpringExtension.class)
//class UserCheckInServiceImplDiffblueTest {
//    @MockBean
//    private LevelMapper levelMapper;
//
//    @Resource
//    private ReviewConverter reviewConverter;
//
//    @MockBean
//    private SqlSessionFactory sqlSessionFactory;
//
//    @Resource
//    private UserCheckInServiceImpl userCheckInServiceImpl;
//
//    @MockBean
//    private UserCheckinMapper userCheckinMapper;
//
//    @MockBean
//    private UserCheckinStatisticsMapper userCheckinStatisticsMapper;
//
//    @MockBean
//    private UserMapper userMapper;
//
//    @MockBean
//    private UserVocBoundLogMapper userVocBoundLogMapper;
//
//    @MockBean
//    private UserVocBoundStatisticsMapper userVocBoundStatisticsMapper;
//
//    /**
//     * Method under test: {@link UserCheckInServiceImpl#getCheckInData(PageRequest)}
//     */
//    @Test
//    void testGetCheckInDataWithData() {
//
//        // 有数据
//        {
//            // Arrange
//            UserCheckinDO first = new UserCheckinDO();
//            first.setId(1L);
//            first.setUserId(1L);
//            first.setType(1);
//            first.setStickNo(1L);
//            first.setSignDate(LocalDate.of(2025, 1, 1));
//
//            UserCheckinDO second = new UserCheckinDO();
//            second.setId(2L);
//            second.setUserId(1L);
//            second.setType(1);
//            second.setStickNo(1L);
//            second.setSignDate(LocalDate.of(2025, 1, 2));
//
//            List<UserCheckinDO> list = Arrays.asList(first, second);
//
//            Page<UserCheckinDO> userCheckinDOPage = new Page<>();
//            userCheckinDOPage.setRecords(list);
//            userCheckinDOPage.setTotal(2);
//
//            when(userCheckinMapper.selectPage(Mockito.<IPage<UserCheckinDO>>any(), Mockito.<Wrapper<UserCheckinDO>>any()))
//                    .thenReturn(userCheckinDOPage);
//
//            PageRequest pageRequest = new PageRequest();
//            pageRequest.setPageNum(1);
//            pageRequest.setCount(2);
//
//            UserCheckinDTO firstDTO = new UserCheckinDTO();
//            firstDTO.setId(1L);
//            firstDTO.setUserId(1L);
//            firstDTO.setType(1);
//            firstDTO.setSignDate(LocalDate.of(2025, 1, 1));
//
//            UserCheckinDTO secondDTO = new UserCheckinDTO();
//            secondDTO.setId(2L);
//            secondDTO.setUserId(1L);
//            secondDTO.setType(1);
//            secondDTO.setSignDate(LocalDate.of(2025, 1, 2));
//
//            PageDTO<UserCheckinDTO> pageDTO = new PageDTO<>();
//            pageDTO.setPageList(Arrays.asList(firstDTO, secondDTO));
//            pageDTO.setTotalCount(2L);
//
//            // Act
//            PageDTO<UserCheckinDTO> actualCheckInData = userCheckInServiceImpl.getCheckInData(pageRequest);
//
//            // Assert
//            verify(userCheckinMapper).selectPage(isA(IPage.class), isNull());
//            assertThat(actualCheckInData).isEqualTo(pageDTO);
//        }
//    }
//
//    /**
//     * Method under test: {@link UserCheckInServiceImpl#getCheckInData(PageRequest)}
//     */
//    @Test
//    void testGetCheckInDataWithoutData() {
//        // 没数据
//        {
//            // Arrange
//            List<UserCheckinDO> list = Arrays.asList();
//
//            Page<UserCheckinDO> userCheckinDOPage = new Page<>();
//            userCheckinDOPage.setRecords(list);
//            userCheckinDOPage.setTotal(0);
//
//            when(userCheckinMapper.selectPage(Mockito.<IPage<UserCheckinDO>>any(), Mockito.<Wrapper<UserCheckinDO>>any()))
//                    .thenReturn(userCheckinDOPage);
//
//            PageRequest pageRequest = new PageRequest();
//            pageRequest.setPageNum(1);
//            pageRequest.setCount(10);
//
//            PageDTO<UserCheckinDTO> pageDTO = new PageDTO<>();
//            pageDTO.setPageList(Arrays.asList());
//            pageDTO.setTotalCount(0L);
//
//            // Act
//            PageDTO<UserCheckinDTO> actualCheckInData = userCheckInServiceImpl.getCheckInData(pageRequest);
//
//            // Assert
//            verify(userCheckinMapper).selectPage(isA(IPage.class), isNull());
//            assertThat(actualCheckInData).isEqualTo(pageDTO);
//
//        }
//    }
//
//
//
//
//}
