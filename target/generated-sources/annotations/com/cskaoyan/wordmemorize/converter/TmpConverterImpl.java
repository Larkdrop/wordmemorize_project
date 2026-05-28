package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.ExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.entity.TmpDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.entity.VocDO;
import com.cskaoyan.wordmemorize.dao.entity.VocMeaningDO;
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
public class TmpConverterImpl implements TmpConverter {

    @Override
    public TmpDO test(VocDO vocDO) {
        if ( vocDO == null ) {
            return null;
        }

        TmpDO tmpDO = new TmpDO();

        tmpDO.setId( vocDO.getId() );
        tmpDO.setIsDeleted( vocDO.getIsDeleted() );
        tmpDO.setContent( vocDO.getContent() );
        tmpDO.setUkPhonetic( vocDO.getUkPhonetic() );
        tmpDO.setUsPhonetic( vocDO.getUsPhonetic() );
        tmpDO.setUsPronounciation( vocDO.getUsPronounciation() );
        tmpDO.setUkPronounciation( vocDO.getUkPronounciation() );
        tmpDO.setReviewed( vocDO.getReviewed() );
        tmpDO.setNotRemember( vocDO.getNotRemember() );
        List<VocMeaningDO> list = vocDO.getInterpretations();
        if ( list != null ) {
            tmpDO.setInterpretations( new ArrayList<VocMeaningDO>( list ) );
        }
        List<ExampleSentenceDO> list1 = vocDO.getExamples();
        if ( list1 != null ) {
            tmpDO.setExamples( new ArrayList<ExampleSentenceDO>( list1 ) );
        }
        List<UserVocExampleSentenceDO> list2 = vocDO.getUserExamples();
        if ( list2 != null ) {
            tmpDO.setUserExamples( new ArrayList<UserVocExampleSentenceDO>( list2 ) );
        }

        return tmpDO;
    }
}
