package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.UserCheckinDO;
import com.cskaoyan.wordmemorize.dao.entity.UserCheckinStatisticsDO;
import com.cskaoyan.wordmemorize.dao.entity.UserRevLogDO;
import com.cskaoyan.wordmemorize.dao.entity.UserRevStatisticsDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocRevDO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.UserCheckinDTO;
import com.cskaoyan.wordmemorize.dto.app.UserCheckinStatisticsDTO;
import com.cskaoyan.wordmemorize.dto.app.UserRevLogDTO;
import com.cskaoyan.wordmemorize.dto.app.UserReviewStatisticsDTO;
import com.cskaoyan.wordmemorize.dto.app.UserVocRevDTO;
import com.cskaoyan.wordmemorize.request.UserCheckinCommand;
import com.cskaoyan.wordmemorize.request.UserRevLogCommand;
import com.cskaoyan.wordmemorize.request.UserReviewStatisticsCommand;
import com.cskaoyan.wordmemorize.request.UserVocRevCommand;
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
public class ReviewConverterImpl implements ReviewConverter {

    @Override
    public PageDTO<UserCheckinDTO> userCheckinPage2PageDTO(List<UserCheckinDO> userCheckinDOs, Long total) {
        if ( userCheckinDOs == null && total == null ) {
            return null;
        }

        PageDTO<UserCheckinDTO> pageDTO = new PageDTO<UserCheckinDTO>();

        pageDTO.setPageList( userCheckinDOListToUserCheckinDTOList( userCheckinDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public UserCheckinDTO userCheckinDO2DTO(UserCheckinDO userCheckinDO) {
        if ( userCheckinDO == null ) {
            return null;
        }

        UserCheckinDTO userCheckinDTO = new UserCheckinDTO();

        if ( userCheckinDO.getId() != null ) {
            userCheckinDTO.setId( String.valueOf( userCheckinDO.getId() ) );
        }
        if ( userCheckinDO.getUserId() != null ) {
            userCheckinDTO.setUserId( String.valueOf( userCheckinDO.getUserId() ) );
        }
        userCheckinDTO.setSignDate( userCheckinDO.getSignDate() );
        userCheckinDTO.setType( userCheckinDO.getType() );

        return userCheckinDTO;
    }

    @Override
    public List<UserCheckinDO> userCheckinCommands2UserCheckinDOs(List<UserCheckinCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<UserCheckinDO> list = new ArrayList<UserCheckinDO>( commands.size() );
        for ( UserCheckinCommand userCheckinCommand : commands ) {
            list.add( userCheckinCommand2DO( userCheckinCommand ) );
        }

        return list;
    }

    @Override
    public UserCheckinDO userCheckinCommand2DO(UserCheckinCommand command) {
        if ( command == null ) {
            return null;
        }

        UserCheckinDO userCheckinDO = new UserCheckinDO();

        if ( command.getId() != null ) {
            userCheckinDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            userCheckinDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        userCheckinDO.setSignDate( command.getSignDate() );
        userCheckinDO.setType( command.getType() );

        return userCheckinDO;
    }

    @Override
    public List<UserCheckinDO> userCheckinCommands2DOs(List<UserCheckinCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<UserCheckinDO> list = new ArrayList<UserCheckinDO>( commands.size() );
        for ( UserCheckinCommand userCheckinCommand : commands ) {
            list.add( userCheckinCommand2DO( userCheckinCommand ) );
        }

        return list;
    }

    @Override
    public UserCheckinStatisticsDTO userCheckinStatisticsDO2DTO(UserCheckinStatisticsDO userCheckinStatisticsDO) {
        if ( userCheckinStatisticsDO == null ) {
            return null;
        }

        UserCheckinStatisticsDTO userCheckinStatisticsDTO = new UserCheckinStatisticsDTO();

        if ( userCheckinStatisticsDO.getId() != null ) {
            userCheckinStatisticsDTO.setId( String.valueOf( userCheckinStatisticsDO.getId() ) );
        }
        if ( userCheckinStatisticsDO.getUserId() != null ) {
            userCheckinStatisticsDTO.setUserId( String.valueOf( userCheckinStatisticsDO.getUserId() ) );
        }
        userCheckinStatisticsDTO.setTotalDays( userCheckinStatisticsDO.getTotalDays() );
        userCheckinStatisticsDTO.setMaxContinuousDays( userCheckinStatisticsDO.getMaxContinuousDays() );
        userCheckinStatisticsDTO.setCurContinuousDays( userCheckinStatisticsDO.getCurContinuousDays() );
        userCheckinStatisticsDTO.setMaxContinuousStartDate( userCheckinStatisticsDO.getMaxContinuousStartDate() );
        userCheckinStatisticsDTO.setCurContinuousStartDate( userCheckinStatisticsDO.getCurContinuousStartDate() );
        if ( userCheckinStatisticsDO.getTotalTime() != null ) {
            userCheckinStatisticsDTO.setTotalTime( String.valueOf( userCheckinStatisticsDO.getTotalTime() ) );
        }

        return userCheckinStatisticsDTO;
    }

    @Override
    public UserRevLogDO userRevLogCommand2DO(UserRevLogCommand command) {
        if ( command == null ) {
            return null;
        }

        UserRevLogDO userRevLogDO = new UserRevLogDO();

        if ( command.getId() != null ) {
            userRevLogDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            userRevLogDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        if ( command.getVocId() != null ) {
            userRevLogDO.setVocId( Long.parseLong( command.getVocId() ) );
        }
        userRevLogDO.setVocContent( command.getVocContent() );
        userRevLogDO.setLastReviewInterval( command.getLastReviewInterval() );
        userRevLogDO.setReviewInterval( command.getReviewInterval() );
        userRevLogDO.setReviewType( command.getReviewType() );
        if ( command.getTime() != null ) {
            userRevLogDO.setTime( Long.parseLong( command.getTime() ) );
        }
        userRevLogDO.setReviewDate( command.getReviewDate() );
        userRevLogDO.setFactor( command.getFactor() );
        userRevLogDO.setLastFactor( command.getLastFactor() );

        return userRevLogDO;
    }

    @Override
    public List<UserRevLogDO> userRevLogsCommand2DOs(List<UserRevLogCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<UserRevLogDO> list = new ArrayList<UserRevLogDO>( commands.size() );
        for ( UserRevLogCommand userRevLogCommand : commands ) {
            list.add( userRevLogCommand2DO( userRevLogCommand ) );
        }

        return list;
    }

    @Override
    public PageDTO<UserReviewStatisticsDTO> userRevStatistcsPage2PageDTO(List<UserRevStatisticsDO> userRevStatisticsDos, Long total) {
        if ( userRevStatisticsDos == null && total == null ) {
            return null;
        }

        PageDTO<UserReviewStatisticsDTO> pageDTO = new PageDTO<UserReviewStatisticsDTO>();

        pageDTO.setPageList( userRevStatisticsDOListToUserReviewStatisticsDTOList( userRevStatisticsDos ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public UserRevStatisticsDO userRevStatisticsCommand2DO(UserReviewStatisticsCommand command) {
        if ( command == null ) {
            return null;
        }

        UserRevStatisticsDO userRevStatisticsDO = new UserRevStatisticsDO();

        if ( command.getId() != null ) {
            userRevStatisticsDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            userRevStatisticsDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        userRevStatisticsDO.setVocNewCount( command.getVocNewCount() );
        userRevStatisticsDO.setVocReviewCount( command.getVocReviewCount() );
        userRevStatisticsDO.setTotalCount( command.getTotalCount() );
        userRevStatisticsDO.setForgetCount( command.getForgetCount() );
        userRevStatisticsDO.setUncertainCount( command.getUncertainCount() );
        userRevStatisticsDO.setKnownCount( command.getKnownCount() );
        userRevStatisticsDO.setSimpleCount( command.getSimpleCount() );
        if ( command.getStudyTime() != null ) {
            userRevStatisticsDO.setStudyTime( Long.parseLong( command.getStudyTime() ) );
        }
        userRevStatisticsDO.setReviewDate( command.getReviewDate() );

        return userRevStatisticsDO;
    }

    @Override
    public List<UserRevStatisticsDO> userRevStatisticsCommands2DOs(List<UserReviewStatisticsCommand> commands) {
        if ( commands == null ) {
            return null;
        }

        List<UserRevStatisticsDO> list = new ArrayList<UserRevStatisticsDO>( commands.size() );
        for ( UserReviewStatisticsCommand userReviewStatisticsCommand : commands ) {
            list.add( userRevStatisticsCommand2DO( userReviewStatisticsCommand ) );
        }

        return list;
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
    public List<UserVocRevDO> userVocRevCommands2DOs(List<UserVocRevCommand> command) {
        if ( command == null ) {
            return null;
        }

        List<UserVocRevDO> list = new ArrayList<UserVocRevDO>( command.size() );
        for ( UserVocRevCommand userVocRevCommand : command ) {
            list.add( userVocRevCommand2DO( userVocRevCommand ) );
        }

        return list;
    }

    @Override
    public UserVocRevDTO userVocRevDO2DTO(UserVocRevDO userVocRevDO) {
        if ( userVocRevDO == null ) {
            return null;
        }

        UserVocRevDTO userVocRevDTO = new UserVocRevDTO();

        if ( userVocRevDO.getId() != null ) {
            userVocRevDTO.setId( String.valueOf( userVocRevDO.getId() ) );
        }
        if ( userVocRevDO.getVocId() != null ) {
            userVocRevDTO.setVocId( String.valueOf( userVocRevDO.getVocId() ) );
        }
        if ( userVocRevDO.getUserId() != null ) {
            userVocRevDTO.setUserId( String.valueOf( userVocRevDO.getUserId() ) );
        }
        userVocRevDTO.setFactor( userVocRevDO.getFactor() );
        userVocRevDTO.setReviewInterval( userVocRevDO.getReviewInterval() );
        userVocRevDTO.setNextReviewDate( userVocRevDO.getNextReviewDate() );
        userVocRevDTO.setType( userVocRevDO.getType() );
        userVocRevDTO.setFamiliarity( userVocRevDO.getFamiliarity() );
        userVocRevDTO.setConsecutiveFailCount( userVocRevDO.getConsecutiveFailCount() );
        userVocRevDTO.setTotalReview( userVocRevDO.getTotalReview() );

        return userVocRevDTO;
    }

    @Override
    public List<UserVocRevDTO> userVocRevDOs2DTOs(List<UserVocRevDO> userVocRevDO) {
        if ( userVocRevDO == null ) {
            return null;
        }

        List<UserVocRevDTO> list = new ArrayList<UserVocRevDTO>( userVocRevDO.size() );
        for ( UserVocRevDO userVocRevDO1 : userVocRevDO ) {
            list.add( userVocRevDO2DTO( userVocRevDO1 ) );
        }

        return list;
    }

    @Override
    public PageDTO<UserVocRevDTO> userVocRevPage2PageDTO(List<UserVocRevDO> userRevStatisticsDos, Long total) {
        if ( userRevStatisticsDos == null && total == null ) {
            return null;
        }

        PageDTO<UserVocRevDTO> pageDTO = new PageDTO<UserVocRevDTO>();

        pageDTO.setPageList( userVocRevDOs2DTOs( userRevStatisticsDos ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public PageDTO<UserRevLogDTO> userRevLogPage2PageDTO(List<UserRevLogDO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<UserRevLogDTO> pageDTO = new PageDTO<UserRevLogDTO>();

        pageDTO.setPageList( userRevLogDOListToUserRevLogDTOList( list ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    protected List<UserCheckinDTO> userCheckinDOListToUserCheckinDTOList(List<UserCheckinDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserCheckinDTO> list1 = new ArrayList<UserCheckinDTO>( list.size() );
        for ( UserCheckinDO userCheckinDO : list ) {
            list1.add( userCheckinDO2DTO( userCheckinDO ) );
        }

        return list1;
    }

    protected UserReviewStatisticsDTO userRevStatisticsDOToUserReviewStatisticsDTO(UserRevStatisticsDO userRevStatisticsDO) {
        if ( userRevStatisticsDO == null ) {
            return null;
        }

        UserReviewStatisticsDTO userReviewStatisticsDTO = new UserReviewStatisticsDTO();

        if ( userRevStatisticsDO.getId() != null ) {
            userReviewStatisticsDTO.setId( String.valueOf( userRevStatisticsDO.getId() ) );
        }
        if ( userRevStatisticsDO.getUserId() != null ) {
            userReviewStatisticsDTO.setUserId( String.valueOf( userRevStatisticsDO.getUserId() ) );
        }
        userReviewStatisticsDTO.setVocNewCount( userRevStatisticsDO.getVocNewCount() );
        userReviewStatisticsDTO.setVocReviewCount( userRevStatisticsDO.getVocReviewCount() );
        userReviewStatisticsDTO.setTotalCount( userRevStatisticsDO.getTotalCount() );
        userReviewStatisticsDTO.setForgetCount( userRevStatisticsDO.getForgetCount() );
        userReviewStatisticsDTO.setUncertainCount( userRevStatisticsDO.getUncertainCount() );
        userReviewStatisticsDTO.setSimpleCount( userRevStatisticsDO.getSimpleCount() );
        if ( userRevStatisticsDO.getStudyTime() != null ) {
            userReviewStatisticsDTO.setStudyTime( String.valueOf( userRevStatisticsDO.getStudyTime() ) );
        }
        userReviewStatisticsDTO.setReviewDate( userRevStatisticsDO.getReviewDate() );

        return userReviewStatisticsDTO;
    }

    protected List<UserReviewStatisticsDTO> userRevStatisticsDOListToUserReviewStatisticsDTOList(List<UserRevStatisticsDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserReviewStatisticsDTO> list1 = new ArrayList<UserReviewStatisticsDTO>( list.size() );
        for ( UserRevStatisticsDO userRevStatisticsDO : list ) {
            list1.add( userRevStatisticsDOToUserReviewStatisticsDTO( userRevStatisticsDO ) );
        }

        return list1;
    }

    protected UserRevLogDTO userRevLogDOToUserRevLogDTO(UserRevLogDO userRevLogDO) {
        if ( userRevLogDO == null ) {
            return null;
        }

        UserRevLogDTO userRevLogDTO = new UserRevLogDTO();

        if ( userRevLogDO.getId() != null ) {
            userRevLogDTO.setId( String.valueOf( userRevLogDO.getId() ) );
        }
        if ( userRevLogDO.getUserId() != null ) {
            userRevLogDTO.setUserId( String.valueOf( userRevLogDO.getUserId() ) );
        }
        if ( userRevLogDO.getVocId() != null ) {
            userRevLogDTO.setVocId( String.valueOf( userRevLogDO.getVocId() ) );
        }
        userRevLogDTO.setVocContent( userRevLogDO.getVocContent() );
        userRevLogDTO.setLastReviewInterval( userRevLogDO.getLastReviewInterval() );
        userRevLogDTO.setReviewInterval( userRevLogDO.getReviewInterval() );
        userRevLogDTO.setReviewType( userRevLogDO.getReviewType() );
        if ( userRevLogDO.getTime() != null ) {
            userRevLogDTO.setTime( String.valueOf( userRevLogDO.getTime() ) );
        }
        userRevLogDTO.setReviewDate( userRevLogDO.getReviewDate() );
        userRevLogDTO.setFactor( userRevLogDO.getFactor() );
        userRevLogDTO.setLastFactor( userRevLogDO.getLastFactor() );

        return userRevLogDTO;
    }

    protected List<UserRevLogDTO> userRevLogDOListToUserRevLogDTOList(List<UserRevLogDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserRevLogDTO> list1 = new ArrayList<UserRevLogDTO>( list.size() );
        for ( UserRevLogDO userRevLogDO : list ) {
            list1.add( userRevLogDOToUserRevLogDTO( userRevLogDO ) );
        }

        return list1;
    }
}
