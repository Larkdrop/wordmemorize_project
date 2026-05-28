package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.LevelDO;
import com.cskaoyan.wordmemorize.dao.entity.LevelPrivilegeDO;
import com.cskaoyan.wordmemorize.dao.entity.UserDO;
import com.cskaoyan.wordmemorize.dao.entity.UserRemindDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundLogDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocBoundStatisticsDO;
import com.cskaoyan.wordmemorize.dto.admin.LevelDTO;
import com.cskaoyan.wordmemorize.dto.admin.LevelPrivilegeDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.DisplayUserVocBoundLogDTO;
import com.cskaoyan.wordmemorize.dto.app.LevelPageDTO;
import com.cskaoyan.wordmemorize.dto.app.NextLevelDTO;
import com.cskaoyan.wordmemorize.dto.app.UserDTO;
import com.cskaoyan.wordmemorize.dto.app.UserRemindDTO;
import com.cskaoyan.wordmemorize.dto.app.UserVocBoundStatisticsDTO;
import com.cskaoyan.wordmemorize.request.UserRemindCommand;
import com.cskaoyan.wordmemorize.sms.SmsDelayMessage;
import java.time.format.DateTimeFormatter;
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
public class UserConverterImpl implements UserConverter {

    @Override
    public UserDTO userDO2DTO(UserDO userDO) {
        if ( userDO == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        if ( userDO.getId() != null ) {
            userDTO.setId( String.valueOf( userDO.getId() ) );
        }
        userDTO.setLevelName( userDO.getLevelName() );
        userDTO.setLevelValue( userDO.getLevelValue() );
        userDTO.setLevelDate( userDO.getLevelDate() );
        userDTO.setHeadImg( userDO.getHeadImg() );
        userDTO.setNickName( userDO.getNickName() );
        userDTO.setThirdPartyName( userDO.getThirdPartyName() );
        userDTO.setPhoneNumber( userDO.getPhoneNumber() );
        userDTO.setBirthday( userDO.getBirthday() );
        userDTO.setEmail( userDO.getEmail() );
        userDTO.setHasSignCard( userDO.getHasSignCard() );
        userDTO.setVocCountOfDay( userDO.getVocCountOfDay() );
        List<String> list = userDO.getPrivilegeCodes();
        if ( list != null ) {
            userDTO.setPrivilegeCodes( new ArrayList<String>( list ) );
        }

        return userDTO;
    }

    @Override
    public NextLevelDTO levelDO2NextLevelDTO(LevelDO levelDO) {
        if ( levelDO == null ) {
            return null;
        }

        NextLevelDTO nextLevelDTO = new NextLevelDTO();

        return nextLevelDTO;
    }

    @Override
    public UserRemindDO userRemindCommand2DO(UserRemindCommand command) {
        if ( command == null ) {
            return null;
        }

        UserRemindDO userRemindDO = new UserRemindDO();

        if ( command.getId() != null ) {
            userRemindDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            userRemindDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        userRemindDO.setRemindTime( timeStr2LocalTime( command.getRemindTime() ) );
        userRemindDO.setMessageStatus( command.getMessageStatus() );

        return userRemindDO;
    }

    @Override
    public UserRemindDTO userRemindDO2DTO(UserRemindDO userRemindDO, String messageRemindDescription) {
        if ( userRemindDO == null && messageRemindDescription == null ) {
            return null;
        }

        UserRemindDTO userRemindDTO = new UserRemindDTO();

        if ( userRemindDO != null ) {
            if ( userRemindDO.getId() != null ) {
                userRemindDTO.setId( String.valueOf( userRemindDO.getId() ) );
            }
            if ( userRemindDO.getUserId() != null ) {
                userRemindDTO.setUserId( String.valueOf( userRemindDO.getUserId() ) );
            }
            if ( userRemindDO.getRemindTime() != null ) {
                userRemindDTO.setRemindTime( DateTimeFormatter.ISO_LOCAL_TIME.format( userRemindDO.getRemindTime() ) );
            }
            userRemindDTO.setMessageStatus( userRemindDO.getMessageStatus() );
        }
        userRemindDTO.setMessageRemindDescription( messageRemindDescription );

        return userRemindDTO;
    }

    @Override
    public LevelDTO levelDO2LevelDTO(LevelDO levelDO) {
        if ( levelDO == null ) {
            return null;
        }

        LevelDTO levelDTO = new LevelDTO();

        if ( levelDO.getId() != null ) {
            levelDTO.setId( String.valueOf( levelDO.getId() ) );
        }
        levelDTO.setLevelName( levelDO.getLevelName() );
        levelDTO.setLevelValue( levelDO.getLevelValue() );
        levelDTO.setCheckInDays( levelDO.getCheckInDays() );
        levelDTO.setCheckInType( levelDO.getCheckInType() );
        levelDTO.setUnlockPrice( levelDO.getUnlockPrice() );
        levelDTO.setDescription( levelDO.getDescription() );

        return levelDTO;
    }

    @Override
    public LevelPageDTO levelDO2LevelPageDTO(LevelDO levelDO) {
        if ( levelDO == null ) {
            return null;
        }

        LevelPageDTO levelPageDTO = new LevelPageDTO();

        if ( levelDO.getId() != null ) {
            levelPageDTO.setId( String.valueOf( levelDO.getId() ) );
        }
        levelPageDTO.setLevelName( levelDO.getLevelName() );
        levelPageDTO.setLevelValue( levelDO.getLevelValue() );
        levelPageDTO.setCheckInDays( levelDO.getCheckInDays() );
        levelPageDTO.setCheckInType( levelDO.getCheckInType() );
        levelPageDTO.setUnlockPrice( levelDO.getUnlockPrice() );
        levelPageDTO.setDescription( levelDO.getDescription() );
        levelPageDTO.setLevelPrivileges( levelPrivilegeDOs2DTOs( levelDO.getLevelPrivileges() ) );

        return levelPageDTO;
    }

    @Override
    public List<LevelPageDTO> levelDOsLevelPageDTOs(List<LevelDO> levelDOs) {
        if ( levelDOs == null ) {
            return null;
        }

        List<LevelPageDTO> list = new ArrayList<LevelPageDTO>( levelDOs.size() );
        for ( LevelDO levelDO : levelDOs ) {
            list.add( levelDO2LevelPageDTO( levelDO ) );
        }

        return list;
    }

    @Override
    public List<LevelDTO> levelDOsLevelDTOs(List<LevelDO> levelDOs) {
        if ( levelDOs == null ) {
            return null;
        }

        List<LevelDTO> list = new ArrayList<LevelDTO>( levelDOs.size() );
        for ( LevelDO levelDO : levelDOs ) {
            list.add( levelDO2LevelDTO( levelDO ) );
        }

        return list;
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
    public List<LevelPrivilegeDTO> levelPrivilegeDOs2DTOs(List<LevelPrivilegeDO> levelPrivilegeDO) {
        if ( levelPrivilegeDO == null ) {
            return null;
        }

        List<LevelPrivilegeDTO> list = new ArrayList<LevelPrivilegeDTO>( levelPrivilegeDO.size() );
        for ( LevelPrivilegeDO levelPrivilegeDO1 : levelPrivilegeDO ) {
            list.add( levelPrivilegeDO2DTO( levelPrivilegeDO1 ) );
        }

        return list;
    }

    @Override
    public PageDTO<DisplayUserVocBoundLogDTO> userVocBoundLogPage2PageDTO(List<DisplayUserVocBoundLogDTO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<DisplayUserVocBoundLogDTO> pageDTO = new PageDTO<DisplayUserVocBoundLogDTO>();

        List<DisplayUserVocBoundLogDTO> list1 = list;
        if ( list1 != null ) {
            pageDTO.setPageList( new ArrayList<DisplayUserVocBoundLogDTO>( list1 ) );
        }
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public DisplayUserVocBoundLogDTO userVocBoundLogDTO2DisplayDTO(UserVocBoundLogDO userVocBoundLogDO) {
        if ( userVocBoundLogDO == null ) {
            return null;
        }

        DisplayUserVocBoundLogDTO displayUserVocBoundLogDTO = new DisplayUserVocBoundLogDTO();

        displayUserVocBoundLogDTO.setExchangeCount( userVocBoundLogDO.getCount() );
        if ( userVocBoundLogDO.getId() != null ) {
            displayUserVocBoundLogDTO.setId( String.valueOf( userVocBoundLogDO.getId() ) );
        }
        if ( userVocBoundLogDO.getUserId() != null ) {
            displayUserVocBoundLogDTO.setUserId( String.valueOf( userVocBoundLogDO.getUserId() ) );
        }
        displayUserVocBoundLogDTO.setType( userVocBoundLogDO.getType() );
        displayUserVocBoundLogDTO.setLogDate( userVocBoundLogDO.getLogDate() );
        displayUserVocBoundLogDTO.setDescription( userVocBoundLogDO.getDescription() );

        return displayUserVocBoundLogDTO;
    }

    @Override
    public List<DisplayUserVocBoundLogDTO> userVocBoundLogDTOs2DisplayDTOs(List<UserVocBoundLogDO> userVocBoundLogDO) {
        if ( userVocBoundLogDO == null ) {
            return null;
        }

        List<DisplayUserVocBoundLogDTO> list = new ArrayList<DisplayUserVocBoundLogDTO>( userVocBoundLogDO.size() );
        for ( UserVocBoundLogDO userVocBoundLogDO1 : userVocBoundLogDO ) {
            list.add( userVocBoundLogDTO2DisplayDTO( userVocBoundLogDO1 ) );
        }

        return list;
    }

    @Override
    public UserVocBoundStatisticsDTO userVocBoundStatisticsDO2DisplayDTO(UserVocBoundStatisticsDO userVocBoundLogStaticsDO) {
        if ( userVocBoundLogStaticsDO == null ) {
            return null;
        }

        UserVocBoundStatisticsDTO userVocBoundStatisticsDTO = new UserVocBoundStatisticsDTO();

        if ( userVocBoundLogStaticsDO.getUserId() != null ) {
            userVocBoundStatisticsDTO.setUserId( String.valueOf( userVocBoundLogStaticsDO.getUserId() ) );
        }
        userVocBoundStatisticsDTO.setPay( userVocBoundLogStaticsDO.getPay() );
        userVocBoundStatisticsDTO.setFree( userVocBoundLogStaticsDO.getFree() );
        userVocBoundStatisticsDTO.setExchange( userVocBoundLogStaticsDO.getExchange() );
        userVocBoundStatisticsDTO.setTotal( userVocBoundLogStaticsDO.getTotal() );
        userVocBoundStatisticsDTO.setOccupied( userVocBoundLogStaticsDO.getOccupied() );
        userVocBoundStatisticsDTO.setAvailable( userVocBoundLogStaticsDO.getAvailable() );

        return userVocBoundStatisticsDTO;
    }

    @Override
    public SmsDelayMessage userRemindDO2SmsDelayMessage(UserRemindDO userRemindDO, Integer vocCount) {
        if ( userRemindDO == null && vocCount == null ) {
            return null;
        }

        SmsDelayMessage smsDelayMessage = new SmsDelayMessage();

        if ( userRemindDO != null ) {
            smsDelayMessage.setUserId( userRemindDO.getUserId() );
            smsDelayMessage.setRemindTime( userRemindDO.getRemindTime() );
            smsDelayMessage.setUserName( userRemindDO.getUserName() );
            smsDelayMessage.setPhoneNumber( userRemindDO.getPhoneNumber() );
        }
        smsDelayMessage.setVocCount( vocCount );

        return smsDelayMessage;
    }
}
