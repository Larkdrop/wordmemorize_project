package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.ExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.entity.UserBookStatisticsDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.entity.VocChapBookDO;
import com.cskaoyan.wordmemorize.dao.entity.VocChapterDO;
import com.cskaoyan.wordmemorize.dao.entity.VocDO;
import com.cskaoyan.wordmemorize.dao.entity.VocMeaningDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteInterpretationOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteVocExampleOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteVocOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteVocRelationOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.ExampleSentenceDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocChapBookDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocExcelDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocMeaningDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayBookVocDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayChapterDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayVocInterpretationDTO;
import com.cskaoyan.wordmemorize.dto.app.UserBookStatisticsDTO;
import com.cskaoyan.wordmemorize.dto.app.UserExampleSentenceDTO;
import com.cskaoyan.wordmemorize.request.ExampleSentenceCommand;
import com.cskaoyan.wordmemorize.request.VocChapBookCommand;
import com.cskaoyan.wordmemorize.request.VocCommand;
import com.cskaoyan.wordmemorize.request.VocMeaningCommand;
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
public class VocConverterImpl implements VocConverter {

    @Override
    public VocDTO vocDO2DTO(VocDO vocDO) {
        if ( vocDO == null ) {
            return null;
        }

        VocDTO vocDTO = new VocDTO();

        if ( vocDO.getId() != null ) {
            vocDTO.setId( String.valueOf( vocDO.getId() ) );
        }
        vocDTO.setContent( vocDO.getContent() );
        vocDTO.setUkPhonetic( vocDO.getUkPhonetic() );
        vocDTO.setUsPhonetic( vocDO.getUsPhonetic() );
        vocDTO.setUsPronounciation( vocDO.getUsPronounciation() );
        vocDTO.setUkPronounciation( vocDO.getUkPronounciation() );
        vocDTO.setReviewed( vocDO.getReviewed() );
        vocDTO.setNotRemember( vocDO.getNotRemember() );
        vocDTO.setFavorite( vocDO.getFavorite() );
        vocDTO.setInterpretations( vocMeaningDOListToVocMeaningDTOList( vocDO.getInterpretations() ) );
        vocDTO.setExamples( exampleSentenceDO2DTO( vocDO.getExamples() ) );
        vocDTO.setUserExamples( userVocExampleSentenceDOListToUserExampleSentenceDTOList( vocDO.getUserExamples() ) );

        return vocDTO;
    }

    @Override
    public PageDTO<VocDTO> vocList2Page(List<VocDO> vocDOs, Long total) {
        if ( vocDOs == null && total == null ) {
            return null;
        }

        PageDTO<VocDTO> pageDTO = new PageDTO<VocDTO>();

        pageDTO.setPageList( vocDOListToVocDTOList( vocDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public List<VocChapBookDTO> vocChapBookDOs2DTOs(List<VocChapBookDO> vocChapBookDOs) {
        if ( vocChapBookDOs == null ) {
            return null;
        }

        List<VocChapBookDTO> list = new ArrayList<VocChapBookDTO>( vocChapBookDOs.size() );
        for ( VocChapBookDO vocChapBookDO : vocChapBookDOs ) {
            list.add( vocChapBookDOToVocChapBookDTO( vocChapBookDO ) );
        }

        return list;
    }

    @Override
    public VocDO command2VocDO(VocCommand command) {
        if ( command == null ) {
            return null;
        }

        VocDO vocDO = new VocDO();

        if ( command.getId() != null ) {
            vocDO.setId( Long.parseLong( command.getId() ) );
        }
        vocDO.setContent( command.getContent() );
        vocDO.setUkPhonetic( command.getUkPhonetic() );
        vocDO.setUsPhonetic( command.getUsPhonetic() );
        vocDO.setUsPronounciation( command.getUsPronounciation() );
        vocDO.setUkPronounciation( command.getUkPronounciation() );
        vocDO.setInterpretations( commands2VocMeaningDOs( command.getInterpretations() ) );
        vocDO.setExamples( commands2ExampleSentenceDOs( command.getExamples() ) );

        return vocDO;
    }

    @Override
    public VocChapBookDO command2VocChapBookDO(VocCommand vocCommand) {
        if ( vocCommand == null ) {
            return null;
        }

        VocChapBookDO vocChapBookDO = new VocChapBookDO();

        if ( vocCommand.getId() != null ) {
            vocChapBookDO.setId( Long.parseLong( vocCommand.getId() ) );
        }

        return vocChapBookDO;
    }

    @Override
    public VocMeaningDO command2VocMeaningDO(VocMeaningCommand command) {
        if ( command == null ) {
            return null;
        }

        VocMeaningDO vocMeaningDO = new VocMeaningDO();

        if ( command.getId() != null ) {
            vocMeaningDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getVocId() != null ) {
            vocMeaningDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        vocMeaningDO.setType( command.getType() );
        vocMeaningDO.setInterContent( command.getInterContent() );

        return vocMeaningDO;
    }

    @Override
    public List<VocMeaningDO> commands2VocMeaningDOs(List<VocMeaningCommand> command) {
        if ( command == null ) {
            return null;
        }

        List<VocMeaningDO> list = new ArrayList<VocMeaningDO>( command.size() );
        for ( VocMeaningCommand vocMeaningCommand : command ) {
            list.add( command2VocMeaningDO( vocMeaningCommand ) );
        }

        return list;
    }

    @Override
    public List<ExampleSentenceDO> commands2ExampleSentenceDOs(List<ExampleSentenceCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<ExampleSentenceDO> list = new ArrayList<ExampleSentenceDO>( commands.size() );
        for ( ExampleSentenceCommand exampleSentenceCommand : commands ) {
            list.add( exampleSentenceCommandToExampleSentenceDO( exampleSentenceCommand ) );
        }

        return list;
    }

    @Override
    public List<ExampleSentenceDTO> exampleSentenceDO2DTO(List<ExampleSentenceDO> exampleSentenceDO) {
        if ( exampleSentenceDO == null ) {
            return null;
        }

        List<ExampleSentenceDTO> list = new ArrayList<ExampleSentenceDTO>( exampleSentenceDO.size() );
        for ( ExampleSentenceDO exampleSentenceDO1 : exampleSentenceDO ) {
            list.add( exampleSentenceDOToExampleSentenceDTO( exampleSentenceDO1 ) );
        }

        return list;
    }

    @Override
    public List<VocChapBookDO> commands2VocChapBookDOs(List<VocChapBookCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<VocChapBookDO> list = new ArrayList<VocChapBookDO>( commands.size() );
        for ( VocChapBookCommand vocChapBookCommand : commands ) {
            list.add( vocChapBookCommandToVocChapBookDO( vocChapBookCommand ) );
        }

        return list;
    }

    @Override
    public DisplayVocInterpretationDTO vocMeaningDO2DisplayVocInterpretationDTO(VocMeaningDO vocMeaningDO) {
        if ( vocMeaningDO == null ) {
            return null;
        }

        DisplayVocInterpretationDTO displayVocInterpretationDTO = new DisplayVocInterpretationDTO();

        displayVocInterpretationDTO.setContent( vocMeaningDO.getInterContent() );
        if ( vocMeaningDO.getId() != null ) {
            displayVocInterpretationDTO.setId( String.valueOf( vocMeaningDO.getId() ) );
        }
        displayVocInterpretationDTO.setType( vocMeaningDO.getType() );

        return displayVocInterpretationDTO;
    }

    @Override
    public DisplayBookVocDTO vocDo2DisplayChapterVocDTO(VocDO vocDO) {
        if ( vocDO == null ) {
            return null;
        }

        DisplayBookVocDTO displayBookVocDTO = new DisplayBookVocDTO();

        if ( vocDO.getId() != null ) {
            displayBookVocDTO.setId( String.valueOf( vocDO.getId() ) );
        }
        displayBookVocDTO.setContent( vocDO.getContent() );
        displayBookVocDTO.setInterpretations( vocMeaningDOListToDisplayVocInterpretationDTOList( vocDO.getInterpretations() ) );
        displayBookVocDTO.setReviewed( vocDO.getReviewed() );
        displayBookVocDTO.setNotRemember( vocDO.getNotRemember() );

        return displayBookVocDTO;
    }

    @Override
    public List<DisplayBookVocDTO> vocDos2DisplayChapterVocDTOs(List<VocDO> vocDOs) {
        if ( vocDOs == null ) {
            return null;
        }

        List<DisplayBookVocDTO> list = new ArrayList<DisplayBookVocDTO>( vocDOs.size() );
        for ( VocDO vocDO : vocDOs ) {
            list.add( vocDo2DisplayChapterVocDTO( vocDO ) );
        }

        return list;
    }

    @Override
    public PageDTO<DisplayBookVocDTO> displayBookVocList2Page(List<VocDO> vocDOs, Long total) {
        if ( vocDOs == null && total == null ) {
            return null;
        }

        PageDTO<DisplayBookVocDTO> pageDTO = new PageDTO<DisplayBookVocDTO>();

        pageDTO.setPageList( vocDos2DisplayChapterVocDTOs( vocDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public DisplayChapterDTO vocChapterDO2displayChapterDTO(VocChapterDO vocChapterDO) {
        if ( vocChapterDO == null ) {
            return null;
        }

        DisplayChapterDTO displayChapterDTO = new DisplayChapterDTO();

        displayChapterDTO.setDisplayVocs( vocDos2DisplayChapterVocDTOs( vocChapterDO.getVocs() ) );
        if ( vocChapterDO.getId() != null ) {
            displayChapterDTO.setId( String.valueOf( vocChapterDO.getId() ) );
        }
        displayChapterDTO.setChapterName( vocChapterDO.getChapterName() );

        return displayChapterDTO;
    }

    @Override
    public List<DisplayChapterDTO> vocChapterDOs2displayChapterDTOs(List<VocChapterDO> vocChapterDOs) {
        if ( vocChapterDOs == null ) {
            return null;
        }

        List<DisplayChapterDTO> list = new ArrayList<DisplayChapterDTO>( vocChapterDOs.size() );
        for ( VocChapterDO vocChapterDO : vocChapterDOs ) {
            list.add( vocChapterDO2displayChapterDTO( vocChapterDO ) );
        }

        return list;
    }

    @Override
    public PageDTO<DisplayChapterDTO> displayChapterVocList2Page(List<VocChapterDO> vocChapterDOs, Long total) {
        if ( vocChapterDOs == null && total == null ) {
            return null;
        }

        PageDTO<DisplayChapterDTO> pageDTO = new PageDTO<DisplayChapterDTO>();

        pageDTO.setPageList( vocChapterDOs2displayChapterDTOs( vocChapterDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public UserBookStatisticsDTO userBookStatisticsDO2DTO(UserBookStatisticsDO userBookStatisticsDO) {
        if ( userBookStatisticsDO == null ) {
            return null;
        }

        UserBookStatisticsDTO userBookStatisticsDTO = new UserBookStatisticsDTO();

        userBookStatisticsDTO.setTotal( userBookStatisticsDO.getTotal() );
        userBookStatisticsDTO.setSelected( userBookStatisticsDO.getSelected() );
        userBookStatisticsDTO.setUnSelected( userBookStatisticsDO.getUnSelected() );

        return userBookStatisticsDTO;
    }

    @Override
    public VocDO vocExcelDTO2VocDO(VocExcelDTO vocExcelDTO) {
        if ( vocExcelDTO == null ) {
            return null;
        }

        VocDO vocDO = new VocDO();

        vocDO.setContent( vocExcelDTO.getContent() );
        vocDO.setUkPhonetic( vocExcelDTO.getUkPhonetic() );
        vocDO.setUsPhonetic( vocExcelDTO.getUsPhonetic() );
        vocDO.setUsPronounciation( vocExcelDTO.getUsPronounciation() );
        vocDO.setUkPronounciation( vocExcelDTO.getUkPronounciation() );

        return vocDO;
    }

    @Override
    public DeleteVocRelationOperateDTO toDeleteVocRelationOperateDTO(VocChapBookDO vocChapBookDO) {
        if ( vocChapBookDO == null ) {
            return null;
        }

        DeleteVocRelationOperateDTO deleteVocRelationOperateDTO = new DeleteVocRelationOperateDTO();

        deleteVocRelationOperateDTO.setId( vocChapBookDO.getId() );
        deleteVocRelationOperateDTO.setVocId( vocChapBookDO.getVocId() );
        deleteVocRelationOperateDTO.setVocName( vocChapBookDO.getVocName() );
        deleteVocRelationOperateDTO.setBookId( vocChapBookDO.getBookId() );
        deleteVocRelationOperateDTO.setBookName( vocChapBookDO.getBookName() );
        deleteVocRelationOperateDTO.setChapterId( vocChapBookDO.getChapterId() );
        deleteVocRelationOperateDTO.setChapterName( vocChapBookDO.getChapterName() );

        return deleteVocRelationOperateDTO;
    }

    @Override
    public DeleteInterpretationOperateDTO toDeleteInterpretationOperateDTO(VocMeaningDO vocMeaningDO, String content) {
        if ( vocMeaningDO == null && content == null ) {
            return null;
        }

        DeleteInterpretationOperateDTO deleteInterpretationOperateDTO = new DeleteInterpretationOperateDTO();

        if ( vocMeaningDO != null ) {
            deleteInterpretationOperateDTO.setId( vocMeaningDO.getId() );
            deleteInterpretationOperateDTO.setType( vocMeaningDO.getType() );
            deleteInterpretationOperateDTO.setVocId( vocMeaningDO.getVocId() );
            deleteInterpretationOperateDTO.setInterContent( vocMeaningDO.getInterContent() );
        }
        deleteInterpretationOperateDTO.setVocName( content );

        return deleteInterpretationOperateDTO;
    }

    @Override
    public DeleteVocExampleOperateDTO toDeleteExampleOperateDTO(ExampleSentenceDO sentenceDO, String content) {
        if ( sentenceDO == null && content == null ) {
            return null;
        }

        DeleteVocExampleOperateDTO deleteVocExampleOperateDTO = new DeleteVocExampleOperateDTO();

        if ( sentenceDO != null ) {
            deleteVocExampleOperateDTO.setId( sentenceDO.getId() );
            deleteVocExampleOperateDTO.setSentence( sentenceDO.getContent() );
            deleteVocExampleOperateDTO.setVocId( sentenceDO.getVocId() );
        }
        deleteVocExampleOperateDTO.setVocName( content );

        return deleteVocExampleOperateDTO;
    }

    @Override
    public DeleteVocOperateDTO toDeleteVocOperateDTO(VocDO vocDO) {
        if ( vocDO == null ) {
            return null;
        }

        DeleteVocOperateDTO deleteVocOperateDTO = new DeleteVocOperateDTO();

        deleteVocOperateDTO.setId( vocDO.getId() );
        deleteVocOperateDTO.setContent( vocDO.getContent() );

        return deleteVocOperateDTO;
    }

    @Override
    public List<DeleteVocOperateDTO> toDeleteVocOperateDTOs(List<VocDO> vocDOs) {
        if ( vocDOs == null ) {
            return null;
        }

        List<DeleteVocOperateDTO> list = new ArrayList<DeleteVocOperateDTO>( vocDOs.size() );
        for ( VocDO vocDO : vocDOs ) {
            list.add( toDeleteVocOperateDTO( vocDO ) );
        }

        return list;
    }

    protected VocMeaningDTO vocMeaningDOToVocMeaningDTO(VocMeaningDO vocMeaningDO) {
        if ( vocMeaningDO == null ) {
            return null;
        }

        VocMeaningDTO vocMeaningDTO = new VocMeaningDTO();

        if ( vocMeaningDO.getId() != null ) {
            vocMeaningDTO.setId( String.valueOf( vocMeaningDO.getId() ) );
        }
        if ( vocMeaningDO.getVocId() != null ) {
            vocMeaningDTO.setVocId( String.valueOf( vocMeaningDO.getVocId() ) );
        }
        vocMeaningDTO.setType( vocMeaningDO.getType() );
        vocMeaningDTO.setInterContent( vocMeaningDO.getInterContent() );

        return vocMeaningDTO;
    }

    protected List<VocMeaningDTO> vocMeaningDOListToVocMeaningDTOList(List<VocMeaningDO> list) {
        if ( list == null ) {
            return null;
        }

        List<VocMeaningDTO> list1 = new ArrayList<VocMeaningDTO>( list.size() );
        for ( VocMeaningDO vocMeaningDO : list ) {
            list1.add( vocMeaningDOToVocMeaningDTO( vocMeaningDO ) );
        }

        return list1;
    }

    protected UserExampleSentenceDTO userVocExampleSentenceDOToUserExampleSentenceDTO(UserVocExampleSentenceDO userVocExampleSentenceDO) {
        if ( userVocExampleSentenceDO == null ) {
            return null;
        }

        UserExampleSentenceDTO userExampleSentenceDTO = new UserExampleSentenceDTO();

        if ( userVocExampleSentenceDO.getId() != null ) {
            userExampleSentenceDTO.setId( String.valueOf( userVocExampleSentenceDO.getId() ) );
        }
        if ( userVocExampleSentenceDO.getUserId() != null ) {
            userExampleSentenceDTO.setUserId( String.valueOf( userVocExampleSentenceDO.getUserId() ) );
        }
        if ( userVocExampleSentenceDO.getVocId() != null ) {
            userExampleSentenceDTO.setVocId( String.valueOf( userVocExampleSentenceDO.getVocId() ) );
        }
        userExampleSentenceDTO.setSentence( userVocExampleSentenceDO.getSentence() );
        userExampleSentenceDTO.setMeaning( userVocExampleSentenceDO.getMeaning() );
        userExampleSentenceDTO.setVocContent( userVocExampleSentenceDO.getVocContent() );

        return userExampleSentenceDTO;
    }

    protected List<UserExampleSentenceDTO> userVocExampleSentenceDOListToUserExampleSentenceDTOList(List<UserVocExampleSentenceDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserExampleSentenceDTO> list1 = new ArrayList<UserExampleSentenceDTO>( list.size() );
        for ( UserVocExampleSentenceDO userVocExampleSentenceDO : list ) {
            list1.add( userVocExampleSentenceDOToUserExampleSentenceDTO( userVocExampleSentenceDO ) );
        }

        return list1;
    }

    protected List<VocDTO> vocDOListToVocDTOList(List<VocDO> list) {
        if ( list == null ) {
            return null;
        }

        List<VocDTO> list1 = new ArrayList<VocDTO>( list.size() );
        for ( VocDO vocDO : list ) {
            list1.add( vocDO2DTO( vocDO ) );
        }

        return list1;
    }

    protected VocChapBookDTO vocChapBookDOToVocChapBookDTO(VocChapBookDO vocChapBookDO) {
        if ( vocChapBookDO == null ) {
            return null;
        }

        VocChapBookDTO vocChapBookDTO = new VocChapBookDTO();

        if ( vocChapBookDO.getId() != null ) {
            vocChapBookDTO.setId( String.valueOf( vocChapBookDO.getId() ) );
        }
        if ( vocChapBookDO.getCategoryId() != null ) {
            vocChapBookDTO.setCategoryId( String.valueOf( vocChapBookDO.getCategoryId() ) );
        }
        vocChapBookDTO.setCategoryName( vocChapBookDO.getCategoryName() );
        if ( vocChapBookDO.getVocId() != null ) {
            vocChapBookDTO.setVocId( String.valueOf( vocChapBookDO.getVocId() ) );
        }
        vocChapBookDTO.setVocName( vocChapBookDO.getVocName() );
        if ( vocChapBookDO.getChapterId() != null ) {
            vocChapBookDTO.setChapterId( String.valueOf( vocChapBookDO.getChapterId() ) );
        }
        vocChapBookDTO.setChapterName( vocChapBookDO.getChapterName() );
        if ( vocChapBookDO.getBookId() != null ) {
            vocChapBookDTO.setBookId( String.valueOf( vocChapBookDO.getBookId() ) );
        }
        vocChapBookDTO.setBookName( vocChapBookDO.getBookName() );

        return vocChapBookDTO;
    }

    protected ExampleSentenceDO exampleSentenceCommandToExampleSentenceDO(ExampleSentenceCommand exampleSentenceCommand) {
        if ( exampleSentenceCommand == null ) {
            return null;
        }

        ExampleSentenceDO exampleSentenceDO = new ExampleSentenceDO();

        if ( exampleSentenceCommand.getId() != null ) {
            exampleSentenceDO.setId( Long.parseLong( exampleSentenceCommand.getId() ) );
        }
        if ( exampleSentenceCommand.getVocId() != null ) {
            exampleSentenceDO.setVocId( Long.parseLong( exampleSentenceCommand.getVocId() ) );
        }
        exampleSentenceDO.setContent( exampleSentenceCommand.getContent() );
        exampleSentenceDO.setMeaning( exampleSentenceCommand.getMeaning() );

        return exampleSentenceDO;
    }

    protected ExampleSentenceDTO exampleSentenceDOToExampleSentenceDTO(ExampleSentenceDO exampleSentenceDO) {
        if ( exampleSentenceDO == null ) {
            return null;
        }

        ExampleSentenceDTO exampleSentenceDTO = new ExampleSentenceDTO();

        if ( exampleSentenceDO.getId() != null ) {
            exampleSentenceDTO.setId( String.valueOf( exampleSentenceDO.getId() ) );
        }
        if ( exampleSentenceDO.getVocId() != null ) {
            exampleSentenceDTO.setVocId( String.valueOf( exampleSentenceDO.getVocId() ) );
        }
        exampleSentenceDTO.setContent( exampleSentenceDO.getContent() );
        exampleSentenceDTO.setMeaning( exampleSentenceDO.getMeaning() );

        return exampleSentenceDTO;
    }

    protected VocChapBookDO vocChapBookCommandToVocChapBookDO(VocChapBookCommand vocChapBookCommand) {
        if ( vocChapBookCommand == null ) {
            return null;
        }

        VocChapBookDO vocChapBookDO = new VocChapBookDO();

        if ( vocChapBookCommand.getId() != null ) {
            vocChapBookDO.setId( Long.parseLong( vocChapBookCommand.getId() ) );
        }
        if ( vocChapBookCommand.getVocId() != null ) {
            vocChapBookDO.setVocId( Long.parseLong( vocChapBookCommand.getVocId() ) );
        }
        vocChapBookDO.setVocName( vocChapBookCommand.getVocName() );
        if ( vocChapBookCommand.getChapterId() != null ) {
            vocChapBookDO.setChapterId( Long.parseLong( vocChapBookCommand.getChapterId() ) );
        }
        vocChapBookDO.setChapterName( vocChapBookCommand.getChapterName() );
        if ( vocChapBookCommand.getBookId() != null ) {
            vocChapBookDO.setBookId( Long.parseLong( vocChapBookCommand.getBookId() ) );
        }
        vocChapBookDO.setBookName( vocChapBookCommand.getBookName() );

        return vocChapBookDO;
    }

    protected List<DisplayVocInterpretationDTO> vocMeaningDOListToDisplayVocInterpretationDTOList(List<VocMeaningDO> list) {
        if ( list == null ) {
            return null;
        }

        List<DisplayVocInterpretationDTO> list1 = new ArrayList<DisplayVocInterpretationDTO>( list.size() );
        for ( VocMeaningDO vocMeaningDO : list ) {
            list1.add( vocMeaningDO2DisplayVocInterpretationDTO( vocMeaningDO ) );
        }

        return list1;
    }
}
