package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.LevelDO;
import com.cskaoyan.wordmemorize.dao.entity.LevelPrivilegeDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteLevelOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteLevelPrivilegeOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.LevelDTO;
import com.cskaoyan.wordmemorize.dto.admin.LevelPrivilegeDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.request.LevelCommand;
import com.cskaoyan.wordmemorize.request.LevelPrivilegeCommand;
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
public class LevelConverterImpl implements LevelConverter {

    @Override
    public LevelDO levelCommandToLevelDO(LevelCommand command) {
        if ( command == null ) {
            return null;
        }

        LevelDO levelDO = new LevelDO();

        if ( command.getId() != null ) {
            levelDO.setId( Long.parseLong( command.getId() ) );
        }
        levelDO.setLevelName( command.getLevelName() );
        levelDO.setLevelValue( command.getLevelValue() );
        levelDO.setCheckInDays( command.getCheckInDays() );
        levelDO.setCheckInType( command.getCheckInType() );
        levelDO.setUnlockPrice( command.getUnlockPrice() );
        levelDO.setDescription( command.getDescription() );

        return levelDO;
    }

    @Override
    public LevelDTO levelDOToLevelDTO(LevelDO levelDO) {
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
    public DeleteLevelOperateDTO levelDOToDeleteLevelOperateDTO(LevelDO levelDO) {
        if ( levelDO == null ) {
            return null;
        }

        DeleteLevelOperateDTO deleteLevelOperateDTO = new DeleteLevelOperateDTO();

        deleteLevelOperateDTO.setId( levelDO.getId() );
        deleteLevelOperateDTO.setLevelName( levelDO.getLevelName() );

        return deleteLevelOperateDTO;
    }

    @Override
    public List<DeleteLevelOperateDTO> levelDOsToDeleteLevelOperateDTOs(List<LevelDO> levelDO) {
        if ( levelDO == null ) {
            return null;
        }

        List<DeleteLevelOperateDTO> list = new ArrayList<DeleteLevelOperateDTO>( levelDO.size() );
        for ( LevelDO levelDO1 : levelDO ) {
            list.add( levelDOToDeleteLevelOperateDTO( levelDO1 ) );
        }

        return list;
    }

    @Override
    public List<DeleteLevelPrivilegeOperateDTO> levelPrivilegeDOsToDeleteLevelPrivilegeOperateDTOs(List<LevelPrivilegeDO> levelPrivilegeDO) {
        if ( levelPrivilegeDO == null ) {
            return null;
        }

        List<DeleteLevelPrivilegeOperateDTO> list = new ArrayList<DeleteLevelPrivilegeOperateDTO>( levelPrivilegeDO.size() );
        for ( LevelPrivilegeDO levelPrivilegeDO1 : levelPrivilegeDO ) {
            list.add( levelPrivilegeDOToDeleteLevelPrivilegeOperateDTO( levelPrivilegeDO1 ) );
        }

        return list;
    }

    @Override
    public DeleteLevelPrivilegeOperateDTO levelPrivilegeDOToDeleteLevelPrivilegeOperateDTO(LevelPrivilegeDO levelPrivilegeDO) {
        if ( levelPrivilegeDO == null ) {
            return null;
        }

        DeleteLevelPrivilegeOperateDTO deleteLevelPrivilegeOperateDTO = new DeleteLevelPrivilegeOperateDTO();

        deleteLevelPrivilegeOperateDTO.setId( levelPrivilegeDO.getId() );
        deleteLevelPrivilegeOperateDTO.setPrivilegeName( levelPrivilegeDO.getPrivilegeName() );
        deleteLevelPrivilegeOperateDTO.setLevelId( levelPrivilegeDO.getLevelId() );
        if ( levelPrivilegeDO.getLevelValue() != null ) {
            deleteLevelPrivilegeOperateDTO.setLevelValue( String.valueOf( levelPrivilegeDO.getLevelValue() ) );
        }

        return deleteLevelPrivilegeOperateDTO;
    }

    @Override
    public PageDTO<LevelDTO> levelDOToPageDTO(List<LevelDO> levelDOs, Integer count) {
        if ( levelDOs == null && count == null ) {
            return null;
        }

        PageDTO<LevelDTO> pageDTO = new PageDTO<LevelDTO>();

        pageDTO.setPageList( levelDOListToLevelDTOList( levelDOs ) );
        if ( count != null ) {
            pageDTO.setTotalCount( count.longValue() );
        }

        return pageDTO;
    }

    @Override
    public LevelPrivilegeDO levelPrivilegeCommandToLevelPrivilegeDO(LevelPrivilegeCommand command) {
        if ( command == null ) {
            return null;
        }

        LevelPrivilegeDO levelPrivilegeDO = new LevelPrivilegeDO();

        if ( command.getId() != null ) {
            levelPrivilegeDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getLevelId() != null ) {
            levelPrivilegeDO.setLevelId( Long.parseLong( command.getLevelId() ) );
        }
        levelPrivilegeDO.setLevelValue( command.getLevelValue() );
        levelPrivilegeDO.setPrivilegeName( command.getPrivilegeName() );
        levelPrivilegeDO.setDescription( command.getDescription() );
        levelPrivilegeDO.setPrivilegeCode( command.getPrivilegeCode() );
        levelPrivilegeDO.setUseType( command.getUseType() );
        levelPrivilegeDO.setRequireVocBound( command.getRequireVocBound() );
        levelPrivilegeDO.setFreeCount( command.getFreeCount() );

        return levelPrivilegeDO;
    }

    @Override
    public LevelPrivilegeDTO levelPrivilegeDOToLevelPrivilegeDTO(LevelPrivilegeDO levelPrivilegeDO) {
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
    public PageDTO<LevelPrivilegeDTO> levelPrivilegeDOToPageDTO(List<LevelPrivilegeDO> levelPrivilegeDTOs, Integer count) {
        if ( levelPrivilegeDTOs == null && count == null ) {
            return null;
        }

        PageDTO<LevelPrivilegeDTO> pageDTO = new PageDTO<LevelPrivilegeDTO>();

        pageDTO.setPageList( levelPrivilegeDOListToLevelPrivilegeDTOList( levelPrivilegeDTOs ) );
        if ( count != null ) {
            pageDTO.setTotalCount( count.longValue() );
        }

        return pageDTO;
    }

    protected List<LevelDTO> levelDOListToLevelDTOList(List<LevelDO> list) {
        if ( list == null ) {
            return null;
        }

        List<LevelDTO> list1 = new ArrayList<LevelDTO>( list.size() );
        for ( LevelDO levelDO : list ) {
            list1.add( levelDOToLevelDTO( levelDO ) );
        }

        return list1;
    }

    protected List<LevelPrivilegeDTO> levelPrivilegeDOListToLevelPrivilegeDTOList(List<LevelPrivilegeDO> list) {
        if ( list == null ) {
            return null;
        }

        List<LevelPrivilegeDTO> list1 = new ArrayList<LevelPrivilegeDTO>( list.size() );
        for ( LevelPrivilegeDO levelPrivilegeDO : list ) {
            list1.add( levelPrivilegeDOToLevelPrivilegeDTO( levelPrivilegeDO ) );
        }

        return list1;
    }
}
