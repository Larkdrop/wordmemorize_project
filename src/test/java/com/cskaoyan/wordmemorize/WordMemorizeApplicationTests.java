package com.cskaoyan.wordmemorize;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cskaoyan.wordmemorize.dao.entity.EmployeeDO;
import com.cskaoyan.wordmemorize.dao.entity.ReviewTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.VocDO;
import com.cskaoyan.wordmemorize.dao.mapper.EmployeeMapper;
import com.cskaoyan.wordmemorize.dao.mapper.ReviewTopicMapper;
import com.cskaoyan.wordmemorize.dao.mapper.VocMapper;
import com.cskaoyan.wordmemorize.request.PageRequest;
import com.cskaoyan.wordmemorize.request.VocPageRequest;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class WordMemorizeApplicationTests {

    @Resource
    VocMapper vocMapper;

    @Test
    public void wordInfoSQLTest() {

        Page<VocDO> vocDOPage = new Page<VocDO>(1, 10);
        VocPageRequest vocPageRequest = new VocPageRequest();
        vocPageRequest.setBookId(1854094374856228865L + "");
        vocPageRequest.setChapterId(1854364361571360769L + "");
        Page<VocDO> vocabularyInfo = vocMapper.getVocabularyInfo(1854094374856228865L,1854364361571360769L, null,vocDOPage);
        System.out.println(vocabularyInfo);
    }


    @Resource
    EmployeeMapper employeeMapper;

    @Test
    public void testEmployee() {
        PageRequest pageRequest = new PageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(10);
//        List<EmployeeDO> employeeList = employeeMapper.getEmployeeList(pageRequest.getKeyword());
//        System.out.println(employeeList);
    }

    @Test
    public void testEmployeeInfo() {


        //EmployeeDO employeeInfo = employeeMapper.getEmployeeInfo(1858808996255420418L);
        //System.out.println(employeeInfo);
    }

    @Resource
    ReviewTopicMapper reviewTopicMapper;

    @Test
    public void testTopic() {
        VocPageRequest pageRequest = new VocPageRequest();
        pageRequest.setPageNum(1);
        pageRequest.setCount(10);
        pageRequest.setKeyword("a");
        pageRequest.setBookId("1");

        Page<ReviewTopicDO> reviewTopicDOPage = new Page<>(1, 10);
        //reviewTopicMapper.getTopicPage(pageRequest, reviewTopicDOPage);
    }

}
