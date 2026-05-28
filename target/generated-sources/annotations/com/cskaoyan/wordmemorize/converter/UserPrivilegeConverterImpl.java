package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.LevelPrivilegeDO;
import com.cskaoyan.wordmemorize.dao.entity.ReviewSubTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.ReviewTopicDO;
import com.cskaoyan.wordmemorize.dao.entity.TopicOptionDO;
import com.cskaoyan.wordmemorize.dao.entity.UserFavoriteDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationOptionDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocExampleSentenceDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocRevDO;
import com.cskaoyan.wordmemorize.dao.entity.VocMeaningDO;
import com.cskaoyan.wordmemorize.dto.admin.LevelPrivilegeDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.ReviewSubTopicDTO;
import com.cskaoyan.wordmemorize.dto.admin.TopicOptionDTO;
import com.cskaoyan.wordmemorize.dto.admin.UserVocAISituationDTO;
import com.cskaoyan.wordmemorize.dto.admin.UserVocAISituationOptionDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocMeaningDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayUserVocSentenceDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayVocInterpretationDTO;
import com.cskaoyan.wordmemorize.dto.app.UserFavoriteDTO;
import com.cskaoyan.wordmemorize.dto.app.UserReviewSingleChoiceDTO;
import com.cskaoyan.wordmemorize.dto.app.UserVocSentenceDTO;
import com.cskaoyan.wordmemorize.request.UserFavoriteCommand;
import com.cskaoyan.wordmemorize.request.UserVocExampleSentenceCommand;
import com.cskaoyan.wordmemorize.request.UserVocRevCommand;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-28T14:59:44+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.9 (Oracle Corporation)"
)
@Component
public class UserPrivilegeConverterImpl implements UserPrivilegeConverter {

    @Autowired
    private VocConverter vocConverter;

    @Override
    public UserFavoriteDO userFavoriteCommand2DO(UserFavoriteCommand command) {
        if ( command == null ) {
            return null;
        }

        UserFavoriteDO userFavoriteDO = new UserFavoriteDO();

        if ( command.getUserId() != null ) {
            userFavoriteDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        if ( command.getVocId() != null ) {
            userFavoriteDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        userFavoriteDO.setVocContent( command.getVocContent() );
        userFavoriteDO.setSelected( command.getSelected() );

        return userFavoriteDO;
    }

    @Override
    public List<UserFavoriteDO> userFavoriteDOs2DTOs(List<UserFavoriteCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<UserFavoriteDO> list = new ArrayList<UserFavoriteDO>( commands.size() );
        for ( UserFavoriteCommand userFavoriteCommand : commands ) {
            list.add( userFavoriteCommand2DO( userFavoriteCommand ) );
        }

        return list;
    }

    @Override
    public PageDTO<UserFavoriteDTO> userFavoriteDOPage2PageDTO(List<UserFavoriteDO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<UserFavoriteDTO> pageDTO = new PageDTO<UserFavoriteDTO>();

        pageDTO.setPageList( userFavoriteDOListToUserFavoriteDTOList( list ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public UserVocRevDO userVocRevCommand2DO(UserVocRevCommand command) {
        if ( command == null ) {
            return null;
        }

        UserVocRevDO userVocRevDO = new UserVocRevDO();

        if ( command.getId() != null ) {
            userVocRevDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getVocId() != null ) {
            userVocRevDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        if ( command.getUserId() != null ) {
            userVocRevDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        userVocRevDO.setFactor( command.getFactor() );
        userVocRevDO.setReviewInterval( command.getReviewInterval() );
        userVocRevDO.setNextReviewDate( command.getNextReviewDate() );
        userVocRevDO.setType( command.getType() );
        userVocRevDO.setFamiliarity( command.getFamiliarity() );
        userVocRevDO.setConsecutiveFailCount( command.getConsecutiveFailCount() );

        return userVocRevDO;
    }

    @Override
    public LevelPrivilegeDTO levelPrivilegeDO2DTO(LevelPrivilegeDO levelPrivilegeDO) {
        if ( levelPrivilegeDO == null ) {
            return null;
        }

        LevelPrivilegeDTO levelPrivilegeDTO = new LevelPrivilegeDTO();

        if ( levelPrivilegeDO.getId() != null ) {
            levelPrivilegeDTO.setId( String.valueOf( levelPrivilegeDO.getId() ) );
        }
        levelPrivilegeDTO.setPrivilegeCode( levelPrivilegeDO.getPrivilegeCode() );
        levelPrivilegeDTO.setPrivilegeName( levelPrivilegeDO.getPrivilegeName() );
        levelPrivilegeDTO.setUseType( levelPrivilegeDO.getUseType() );
        levelPrivilegeDTO.setRequireVocBound( levelPrivilegeDO.getRequireVocBound() );
        levelPrivilegeDTO.setFreeCount( levelPrivilegeDO.getFreeCount() );
        levelPrivilegeDTO.setLevelValue( levelPrivilegeDO.getLevelValue() );
        levelPrivilegeDTO.setDescription( levelPrivilegeDO.getDescription() );

        return levelPrivilegeDTO;
    }

    @Override
    public UserVocExampleSentenceDO userVocExampleSentenceCommand2DO(UserVocExampleSentenceCommand command) {
        if ( command == null ) {
            return null;
        }

        UserVocExampleSentenceDO userVocExampleSentenceDO = new UserVocExampleSentenceDO();

        if ( command.getId() != null ) {
            userVocExampleSentenceDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            userVocExampleSentenceDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        if ( command.getVocId() != null ) {
            userVocExampleSentenceDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        userVocExampleSentenceDO.setSentence( command.getSentence() );
        userVocExampleSentenceDO.setMeaning( command.getMeaning() );
        userVocExampleSentenceDO.setVocContent( command.getVocContent() );

        return userVocExampleSentenceDO;
    }

    @Override
    public UserVocSentenceDTO userVocSentenceDO2DTO(UserVocExampleSentenceDO userVocExampleSentenceDO) {
        if ( userVocExampleSentenceDO == null ) {
            return null;
        }

        UserVocSentenceDTO userVocSentenceDTO = new UserVocSentenceDTO();

        if ( userVocExampleSentenceDO.getId() != null ) {
            userVocSentenceDTO.setId( String.valueOf( userVocExampleSentenceDO.getId() ) );
        }
        userVocSentenceDTO.setSentence( userVocExampleSentenceDO.getSentence() );
        userVocSentenceDTO.setMeaning( userVocExampleSentenceDO.getMeaning() );

        return userVocSentenceDTO;
    }

    @Override
    public List<UserVocSentenceDTO> userVocSentenceDOs2DTOs(List<UserVocExampleSentenceDO> userVocExampleSentenceDOs) {
        if ( userVocExampleSentenceDOs == null ) {
            return null;
        }

        List<UserVocSentenceDTO> list = new ArrayList<UserVocSentenceDTO>( userVocExampleSentenceDOs.size() );
        for ( UserVocExampleSentenceDO userVocExampleSentenceDO : userVocExampleSentenceDOs ) {
            list.add( userVocSentenceDO2DTO( userVocExampleSentenceDO ) );
        }

        return list;
    }

    @Override
    public PageDTO<DisplayUserVocSentenceDTO> displayUserVocSentenceDTOList2PageDTO(List<DisplayUserVocSentenceDTO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<DisplayUserVocSentenceDTO> pageDTO = new PageDTO<DisplayUserVocSentenceDTO>();

        List<DisplayUserVocSentenceDTO> list1 = list;
        if ( list1 != null ) {
            pageDTO.setPageList( new ArrayList<DisplayUserVocSentenceDTO>( list1 ) );
        }
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public VocMeaningDTO vocMeaningDO2DTO(VocMeaningDO vocMeaningDO) {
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

    @Override
    public List<VocMeaningDTO> vocMeaningDOs2DTOs(List<VocMeaningDO> vocMeaningDO) {
        if ( vocMeaningDO == null ) {
            return null;
        }

        List<VocMeaningDTO> list = new ArrayList<VocMeaningDTO>( vocMeaningDO.size() );
        for ( VocMeaningDO vocMeaningDO1 : vocMeaningDO ) {
            list.add( vocMeaningDO2DTO( vocMeaningDO1 ) );
        }

        return list;
    }

    @Override
    public ReviewSubTopicDTO reviewSubTopicDO2DTO(ReviewSubTopicDO reviewSubTopicDO) {
        if ( reviewSubTopicDO == null ) {
            return null;
        }

        ReviewSubTopicDTO reviewSubTopicDTO = new ReviewSubTopicDTO();

        if ( reviewSubTopicDO.getId() != null ) {
            reviewSubTopicDTO.setId( String.valueOf( reviewSubTopicDO.getId() ) );
        }
        if ( reviewSubTopicDO.getTid() != null ) {
            reviewSubTopicDTO.setTid( String.valueOf( reviewSubTopicDO.getTid() ) );
        }
        if ( reviewSubTopicDO.getVocId() != null ) {
            reviewSubTopicDTO.setVocId( String.valueOf( reviewSubTopicDO.getVocId() ) );
        }
        reviewSubTopicDTO.setVocabulary( reviewSubTopicDO.getVocabulary() );
        reviewSubTopicDTO.setTopicItem( reviewSubTopicDO.getTopicItem() );
        reviewSubTopicDTO.setSubTopicNumber( reviewSubTopicDO.getSubTopicNumber() );

        return reviewSubTopicDTO;
    }

    @Override
    public List<ReviewSubTopicDTO> reviewSubTopicDOs2DTOs(List<ReviewSubTopicDO> reviewSubTopicDO) {
        if ( reviewSubTopicDO == null ) {
            return null;
        }

        List<ReviewSubTopicDTO> list = new ArrayList<ReviewSubTopicDTO>( reviewSubTopicDO.size() );
        for ( ReviewSubTopicDO reviewSubTopicDO1 : reviewSubTopicDO ) {
            list.add( reviewSubTopicDO2DTO( reviewSubTopicDO1 ) );
        }

        return list;
    }

    @Override
    public UserReviewSingleChoiceDTO reviewTopicDO2DTO(ReviewTopicDO reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        UserReviewSingleChoiceDTO userReviewSingleChoiceDTO = new UserReviewSingleChoiceDTO();

        if ( reviewTopicDO.getId() != null ) {
            userReviewSingleChoiceDTO.setId( String.valueOf( reviewTopicDO.getId() ) );
        }
        if ( reviewTopicDO.getVocId() != null ) {
            userReviewSingleChoiceDTO.setVocId( String.valueOf( reviewTopicDO.getVocId() ) );
        }
        userReviewSingleChoiceDTO.setTopic( reviewTopicDO.getTopic() );
        userReviewSingleChoiceDTO.setVocabulary( reviewTopicDO.getVocabulary() );
        userReviewSingleChoiceDTO.setOptions( reviewTopicOptionDOs2DTOs( reviewTopicDO.getOptions() ) );

        return userReviewSingleChoiceDTO;
    }

    @Override
    public List<UserReviewSingleChoiceDTO> reviewTopicDOs2DTOs(List<ReviewTopicDO> reviewTopicDO) {
        if ( reviewTopicDO == null ) {
            return null;
        }

        List<UserReviewSingleChoiceDTO> list = new ArrayList<UserReviewSingleChoiceDTO>( reviewTopicDO.size() );
        for ( ReviewTopicDO reviewTopicDO1 : reviewTopicDO ) {
            list.add( reviewTopicDO2DTO( reviewTopicDO1 ) );
        }

        return list;
    }

    @Override
    public TopicOptionDTO reviewTopicOptionDO2DTO(TopicOptionDO reviewTopicOptionDO) {
        if ( reviewTopicOptionDO == null ) {
            return null;
        }

        TopicOptionDTO topicOptionDTO = new TopicOptionDTO();

        if ( reviewTopicOptionDO.getId() != null ) {
            topicOptionDTO.setId( String.valueOf( reviewTopicOptionDO.getId() ) );
        }
        if ( reviewTopicOptionDO.getTid() != null ) {
            topicOptionDTO.setTid( String.valueOf( reviewTopicOptionDO.getTid() ) );
        }
        topicOptionDTO.setItem( reviewTopicOptionDO.getItem() );
        topicOptionDTO.setIsAnswer( reviewTopicOptionDO.getIsAnswer() );
        topicOptionDTO.setOptionNumber( reviewTopicOptionDO.getOptionNumber() );

        return topicOptionDTO;
    }

    @Override
    public List<TopicOptionDTO> reviewTopicOptionDOs2DTOs(List<TopicOptionDO> reviewTopicOptionDO) {
        if ( reviewTopicOptionDO == null ) {
            return null;
        }

        List<TopicOptionDTO> list = new ArrayList<TopicOptionDTO>( reviewTopicOptionDO.size() );
        for ( TopicOptionDO topicOptionDO : reviewTopicOptionDO ) {
            list.add( reviewTopicOptionDO2DTO( topicOptionDO ) );
        }

        return list;
    }

    @Override
    public UserVocAISituationDTO userVocAISituationDO2DTO(UserVocAISituationDO userVocAISituationDO) {
        if ( userVocAISituationDO == null ) {
            return null;
        }

        UserVocAISituationDTO userVocAISituationDTO = new UserVocAISituationDTO();

        if ( userVocAISituationDO.getId() != null ) {
            userVocAISituationDTO.setId( String.valueOf( userVocAISituationDO.getId() ) );
        }
        userVocAISituationDTO.setName( userVocAISituationDO.getName() );
        userVocAISituationDTO.setStatus( userVocAISituationDO.getStatus() );
        userVocAISituationDTO.setDescription( userVocAISituationDO.getDescription() );
        userVocAISituationDTO.setOptions( userVocAISituationOptionDOs2DTOs( userVocAISituationDO.getOptions() ) );

        return userVocAISituationDTO;
    }

    @Override
    public List<UserVocAISituationDTO> userVocAISituationDOs2DTOs(List<UserVocAISituationDO> userVocAISituationDOs) {
        if ( userVocAISituationDOs == null ) {
            return null;
        }

        List<UserVocAISituationDTO> list = new ArrayList<UserVocAISituationDTO>( userVocAISituationDOs.size() );
        for ( UserVocAISituationDO userVocAISituationDO : userVocAISituationDOs ) {
            list.add( userVocAISituationDO2DTO( userVocAISituationDO ) );
        }

        return list;
    }

    @Override
    public UserVocAISituationOptionDTO userVocAISituationOptionDO2DTO(UserVocAISituationOptionDO userVocAISituationOptionDO) {
        if ( userVocAISituationOptionDO == null ) {
            return null;
        }

        UserVocAISituationOptionDTO userVocAISituationOptionDTO = new UserVocAISituationOptionDTO();

        if ( userVocAISituationOptionDO.getId() != null ) {
            userVocAISituationOptionDTO.setId( String.valueOf( userVocAISituationOptionDO.getId() ) );
        }
        if ( userVocAISituationOptionDO.getSituationId() != null ) {
            userVocAISituationOptionDTO.setSituationId( String.valueOf( userVocAISituationOptionDO.getSituationId() ) );
        }
        userVocAISituationOptionDTO.setName( userVocAISituationOptionDO.getName() );
        userVocAISituationOptionDTO.setDescription( userVocAISituationOptionDO.getDescription() );

        return userVocAISituationOptionDTO;
    }

    @Override
    public List<UserVocAISituationOptionDTO> userVocAISituationOptionDOs2DTOs(List<UserVocAISituationOptionDO> userVocAISituationOptionDO) {
        if ( userVocAISituationOptionDO == null ) {
            return null;
        }

        List<UserVocAISituationOptionDTO> list = new ArrayList<UserVocAISituationOptionDTO>( userVocAISituationOptionDO.size() );
        for ( UserVocAISituationOptionDO userVocAISituationOptionDO1 : userVocAISituationOptionDO ) {
            list.add( userVocAISituationOptionDO2DTO( userVocAISituationOptionDO1 ) );
        }

        return list;
    }

    protected List<DisplayVocInterpretationDTO> vocMeaningDOListToDisplayVocInterpretationDTOList(List<VocMeaningDO> list) {
        if ( list == null ) {
            return null;
        }

        List<DisplayVocInterpretationDTO> list1 = new ArrayList<DisplayVocInterpretationDTO>( list.size() );
        for ( VocMeaningDO vocMeaningDO : list ) {
            list1.add( vocConverter.vocMeaningDO2DisplayVocInterpretationDTO( vocMeaningDO ) );
        }

        return list1;
    }

    protected UserFavoriteDTO userFavoriteDOToUserFavoriteDTO(UserFavoriteDO userFavoriteDO) {
        if ( userFavoriteDO == null ) {
            return null;
        }

        UserFavoriteDTO userFavoriteDTO = new UserFavoriteDTO();

        if ( userFavoriteDO.getVocId() != null ) {
            userFavoriteDTO.setVocId( String.valueOf( userFavoriteDO.getVocId() ) );
        }
        userFavoriteDTO.setVocContent( userFavoriteDO.getVocContent() );
        userFavoriteDTO.setSelected( userFavoriteDO.getSelected() );
        userFavoriteDTO.setInterpretations( vocMeaningDOListToDisplayVocInterpretationDTOList( userFavoriteDO.getInterpretations() ) );

        return userFavoriteDTO;
    }

    protected List<UserFavoriteDTO> userFavoriteDOListToUserFavoriteDTOList(List<UserFavoriteDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserFavoriteDTO> list1 = new ArrayList<UserFavoriteDTO>( list.size() );
        for ( UserFavoriteDO userFavoriteDO : list ) {
            list1.add( userFavoriteDOToUserFavoriteDTO( userFavoriteDO ) );
        }

        return list1;
    }
}
