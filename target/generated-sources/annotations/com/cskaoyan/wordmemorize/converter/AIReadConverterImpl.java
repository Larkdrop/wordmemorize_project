package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationDO;
import com.cskaoyan.wordmemorize.dao.entity.UserVocAISituationOptionDO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.UserVocAISituationDTO;
import com.cskaoyan.wordmemorize.dto.admin.UserVocAISituationOptionDTO;
import com.cskaoyan.wordmemorize.request.UserVocAISituationCommand;
import com.cskaoyan.wordmemorize.request.UserVocAISituationOptionCommand;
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
public class AIReadConverterImpl implements AIReadConverter {

    @Override
    public UserVocAISituationDO userVocAISituationCommandToDO(UserVocAISituationCommand command) {
        if ( command == null ) {
            return null;
        }

        UserVocAISituationDO userVocAISituationDO = new UserVocAISituationDO();

        if ( command.getId() != null ) {
            userVocAISituationDO.setId( Long.parseLong( command.getId() ) );
        }
        userVocAISituationDO.setName( command.getName() );
        userVocAISituationDO.setStatus( command.getStatus() );
        userVocAISituationDO.setDescription( command.getDescription() );
        userVocAISituationDO.setOptions( userVocAISituationOptionCommandListToUserVocAISituationOptionDOList( command.getOptions() ) );

        return userVocAISituationDO;
    }

    @Override
    public UserVocAISituationOptionDO userVocAISituationOptionCommandToDO(UserVocAISituationOptionCommand command) {
        if ( command == null ) {
            return null;
        }

        UserVocAISituationOptionDO userVocAISituationOptionDO = new UserVocAISituationOptionDO();

        if ( command.getId() != null ) {
            userVocAISituationOptionDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getSituationId() != null ) {
            userVocAISituationOptionDO.setSituationId( Long.parseLong( command.getSituationId() ) );
        }
        userVocAISituationOptionDO.setName( command.getName() );
        userVocAISituationOptionDO.setDescription( command.getDescription() );

        return userVocAISituationOptionDO;
    }

    @Override
    public PageDTO<UserVocAISituationDTO> toUserVocAISituationPage(List<UserVocAISituationDO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<UserVocAISituationDTO> pageDTO = new PageDTO<UserVocAISituationDTO>();

        pageDTO.setPageList( userVocAISituationDOListToUserVocAISituationDTOList( list ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    protected List<UserVocAISituationOptionDO> userVocAISituationOptionCommandListToUserVocAISituationOptionDOList(List<UserVocAISituationOptionCommand> list) {
        if ( list == null ) {
            return null;
        }

        List<UserVocAISituationOptionDO> list1 = new ArrayList<UserVocAISituationOptionDO>( list.size() );
        for ( UserVocAISituationOptionCommand userVocAISituationOptionCommand : list ) {
            list1.add( userVocAISituationOptionCommandToDO( userVocAISituationOptionCommand ) );
        }

        return list1;
    }

    protected UserVocAISituationOptionDTO userVocAISituationOptionDOToUserVocAISituationOptionDTO(UserVocAISituationOptionDO userVocAISituationOptionDO) {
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

    protected List<UserVocAISituationOptionDTO> userVocAISituationOptionDOListToUserVocAISituationOptionDTOList(List<UserVocAISituationOptionDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserVocAISituationOptionDTO> list1 = new ArrayList<UserVocAISituationOptionDTO>( list.size() );
        for ( UserVocAISituationOptionDO userVocAISituationOptionDO : list ) {
            list1.add( userVocAISituationOptionDOToUserVocAISituationOptionDTO( userVocAISituationOptionDO ) );
        }

        return list1;
    }

    protected UserVocAISituationDTO userVocAISituationDOToUserVocAISituationDTO(UserVocAISituationDO userVocAISituationDO) {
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
        userVocAISituationDTO.setOptions( userVocAISituationOptionDOListToUserVocAISituationOptionDTOList( userVocAISituationDO.getOptions() ) );

        return userVocAISituationDTO;
    }

    protected List<UserVocAISituationDTO> userVocAISituationDOListToUserVocAISituationDTOList(List<UserVocAISituationDO> list) {
        if ( list == null ) {
            return null;
        }

        List<UserVocAISituationDTO> list1 = new ArrayList<UserVocAISituationDTO>( list.size() );
        for ( UserVocAISituationDO userVocAISituationDO : list ) {
            list1.add( userVocAISituationDOToUserVocAISituationDTO( userVocAISituationDO ) );
        }

        return list1;
    }
}
