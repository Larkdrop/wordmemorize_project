package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.PermissionDO;
import com.cskaoyan.wordmemorize.dao.entity.RoleDO;
import com.cskaoyan.wordmemorize.dao.entity.RolePermissionDO;
import com.cskaoyan.wordmemorize.dto.admin.DeletePermissionOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteRoleOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteRolePermissionOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.PermissionDTO;
import com.cskaoyan.wordmemorize.dto.admin.RoleDTO;
import com.cskaoyan.wordmemorize.request.PermissionCommand;
import com.cskaoyan.wordmemorize.request.RoleCommand;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-28T14:59:44+0800",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.9 (Oracle Corporation)"
)
@Component
public class RolePermissionConverterImpl implements RolePermissionConverter {

    @Override
    public List<PermissionDTO> employeePermissionDO2DTO(List<PermissionDO> permissionDO) {
        if ( permissionDO == null ) {
            return null;
        }

        List<PermissionDTO> list = new ArrayList<PermissionDTO>( permissionDO.size() );
        for ( PermissionDO permissionDO1 : permissionDO ) {
            list.add( permissionDOToPermissionDTO( permissionDO1 ) );
        }

        return list;
    }

    @Override
    public PermissionDO command2PermissionDO(PermissionCommand command) {
        if ( command == null ) {
            return null;
        }

        PermissionDO permissionDO = new PermissionDO();

        if ( command.getId() != null ) {
            permissionDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getParentPermission() != null ) {
            permissionDO.setParentPermission( Long.parseLong( command.getParentPermission() ) );
        }
        permissionDO.setName( command.getName() );
        permissionDO.setPermissionAlias( command.getPermissionAlias() );
        permissionDO.setPermissionType( command.getPermissionType() );
        permissionDO.setPermissionCode( command.getPermissionCode() );
        permissionDO.setDesc( command.getDesc() );
        permissionDO.setPath( command.getPath() );
        permissionDO.setAccessType( command.getAccessType() );

        return permissionDO;
    }

    @Override
    public PageDTO<RoleDTO> roleList2Page(List<RoleDO> vocBookDOs, Long total) {
        if ( vocBookDOs == null && total == null ) {
            return null;
        }

        PageDTO<RoleDTO> pageDTO = new PageDTO<RoleDTO>();

        pageDTO.setPageList( roleDOListToRoleDTOList( vocBookDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public RoleDO command2RoleDO(RoleCommand roleCommand) {
        if ( roleCommand == null ) {
            return null;
        }

        RoleDO roleDO = new RoleDO();

        if ( roleCommand.getId() != null ) {
            roleDO.setId( Long.parseLong( roleCommand.getId() ) );
        }
        roleDO.setName( roleCommand.getName() );
        roleDO.setDescription( roleCommand.getDescription() );

        return roleDO;
    }

    @Override
    public List<RolePermissionDO> command2RolePermissionDO(List<PermissionCommand> command) {
        if ( command == null ) {
            return null;
        }

        List<RolePermissionDO> list = new ArrayList<RolePermissionDO>( command.size() );
        for ( PermissionCommand permissionCommand : command ) {
            list.add( permissionCommandToRolePermissionDO( permissionCommand ) );
        }

        return list;
    }

    @Override
    public DeletePermissionOperateDTO toDeletePermissionOperateDTO(PermissionDO permissionDO) {
        if ( permissionDO == null ) {
            return null;
        }

        DeletePermissionOperateDTO deletePermissionOperateDTO = new DeletePermissionOperateDTO();

        deletePermissionOperateDTO.setId( permissionDO.getId() );
        deletePermissionOperateDTO.setName( permissionDO.getName() );
        if ( permissionDO.getPermissionType() != null ) {
            deletePermissionOperateDTO.setPermissionType( String.valueOf( permissionDO.getPermissionType() ) );
        }
        deletePermissionOperateDTO.setPermissionAlias( permissionDO.getPermissionAlias() );

        return deletePermissionOperateDTO;
    }

    @Override
    public DeleteRoleOperateDTO toDeleteRoleOperateDTO(RoleDO roleDO) {
        if ( roleDO == null ) {
            return null;
        }

        DeleteRoleOperateDTO deleteRoleOperateDTO = new DeleteRoleOperateDTO();

        deleteRoleOperateDTO.setId( roleDO.getId() );
        deleteRoleOperateDTO.setName( roleDO.getName() );

        return deleteRoleOperateDTO;
    }

    @Override
    public DeleteRolePermissionOperateDTO toDeleteRolePermissionOperateDTO(RoleDO roleDO, PermissionDO permissionDO) {
        if ( roleDO == null && permissionDO == null ) {
            return null;
        }

        DeleteRolePermissionOperateDTO deleteRolePermissionOperateDTO = new DeleteRolePermissionOperateDTO();

        if ( roleDO != null ) {
            deleteRolePermissionOperateDTO.setRoleId( roleDO.getId() );
            deleteRolePermissionOperateDTO.setRoleName( roleDO.getName() );
        }
        if ( permissionDO != null ) {
            deleteRolePermissionOperateDTO.setPermissionId( permissionDO.getId() );
            deleteRolePermissionOperateDTO.setPermissionAlias( permissionDO.getPermissionAlias() );
        }

        return deleteRolePermissionOperateDTO;
    }

    protected PermissionDTO permissionDOToPermissionDTO(PermissionDO permissionDO) {
        if ( permissionDO == null ) {
            return null;
        }

        PermissionDTO permissionDTO = new PermissionDTO();

        if ( permissionDO.getId() != null ) {
            permissionDTO.setId( String.valueOf( permissionDO.getId() ) );
        }
        if ( permissionDO.getParentPermission() != null ) {
            permissionDTO.setParentPermission( String.valueOf( permissionDO.getParentPermission() ) );
        }
        permissionDTO.setName( permissionDO.getName() );
        permissionDTO.setPermissionAlias( permissionDO.getPermissionAlias() );
        permissionDTO.setPermissionType( permissionDO.getPermissionType() );
        permissionDTO.setPermissionCode( permissionDO.getPermissionCode() );
        permissionDTO.setDesc( permissionDO.getDesc() );
        permissionDTO.setPath( permissionDO.getPath() );
        permissionDTO.setAccessType( permissionDO.getAccessType() );

        return permissionDTO;
    }

    protected RoleDTO roleDOToRoleDTO(RoleDO roleDO) {
        if ( roleDO == null ) {
            return null;
        }

        RoleDTO roleDTO = new RoleDTO();

        if ( roleDO.getId() != null ) {
            roleDTO.setId( String.valueOf( roleDO.getId() ) );
        }
        roleDTO.setName( roleDO.getName() );
        roleDTO.setDescription( roleDO.getDescription() );

        return roleDTO;
    }

    protected List<RoleDTO> roleDOListToRoleDTOList(List<RoleDO> list) {
        if ( list == null ) {
            return null;
        }

        List<RoleDTO> list1 = new ArrayList<RoleDTO>( list.size() );
        for ( RoleDO roleDO : list ) {
            list1.add( roleDOToRoleDTO( roleDO ) );
        }

        return list1;
    }

    protected RolePermissionDO permissionCommandToRolePermissionDO(PermissionCommand permissionCommand) {
        if ( permissionCommand == null ) {
            return null;
        }

        RolePermissionDO rolePermissionDO = new RolePermissionDO();

        if ( permissionCommand.getId() != null ) {
            rolePermissionDO.setId( Long.parseLong( permissionCommand.getId() ) );
        }

        return rolePermissionDO;
    }
}
