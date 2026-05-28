package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.EmployeeDO;
import com.cskaoyan.wordmemorize.dao.entity.RoleDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteEmployeeRoleOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.EmployeeDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.request.EmployeeCommand;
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
public class EmployeeConverterImpl implements EmployeeConverter {

    @Override
    public EmployeeDTO employeeDO2DTO(EmployeeDO employeeDO) {
        if ( employeeDO == null ) {
            return null;
        }

        EmployeeDTO employeeDTO = new EmployeeDTO();

        if ( employeeDO.getId() != null ) {
            employeeDTO.setId( String.valueOf( employeeDO.getId() ) );
        }
        employeeDTO.setName( employeeDO.getName() );
        employeeDTO.setNickName( employeeDO.getNickName() );
        employeeDTO.setPassword( employeeDO.getPassword() );
        employeeDTO.setPhoneNumber( employeeDO.getPhoneNumber() );
        employeeDTO.setAvatar( employeeDO.getAvatar() );
        employeeDTO.setLastLoginIp( employeeDO.getLastLoginIp() );
        employeeDTO.setLastLoginTime( employeeDO.getLastLoginTime() );
        employeeDTO.setRoleIds( longListToStringList( employeeDO.getRoleIds() ) );
        List<String> list1 = employeeDO.getPerms();
        if ( list1 != null ) {
            employeeDTO.setPerms( new ArrayList<String>( list1 ) );
        }

        return employeeDTO;
    }

    @Override
    public PageDTO<EmployeeDTO> emoloyeePage2PageDTO(List<EmployeeDO> employeeList, Long total) {
        if ( employeeList == null && total == null ) {
            return null;
        }

        PageDTO<EmployeeDTO> pageDTO = new PageDTO<EmployeeDTO>();

        pageDTO.setPageList( employeeDOListToEmployeeDTOList( employeeList ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public EmployeeDO command2EmployeeDO(EmployeeCommand command) {
        if ( command == null ) {
            return null;
        }

        EmployeeDO employeeDO = new EmployeeDO();

        if ( command.getId() != null ) {
            employeeDO.setId( Long.parseLong( command.getId() ) );
        }
        employeeDO.setName( command.getName() );
        employeeDO.setNickName( command.getNickName() );
        employeeDO.setPhoneNumber( command.getPhoneNumber() );
        employeeDO.setPassword( command.getPassword() );
        employeeDO.setAvatar( command.getAvatar() );
        employeeDO.setRoleIds( stringListToLongList( command.getRoleIds() ) );

        return employeeDO;
    }

    @Override
    public DeleteEmployeeRoleOperateDTO toDeleteEmployeeRoleOperateDTO(EmployeeDO employeeDO, RoleDO roleDO) {
        if ( employeeDO == null && roleDO == null ) {
            return null;
        }

        DeleteEmployeeRoleOperateDTO deleteEmployeeRoleOperateDTO = new DeleteEmployeeRoleOperateDTO();

        return deleteEmployeeRoleOperateDTO;
    }

    protected List<String> longListToStringList(List<Long> list) {
        if ( list == null ) {
            return null;
        }

        List<String> list1 = new ArrayList<String>( list.size() );
        for ( Long long1 : list ) {
            list1.add( String.valueOf( long1 ) );
        }

        return list1;
    }

    protected List<EmployeeDTO> employeeDOListToEmployeeDTOList(List<EmployeeDO> list) {
        if ( list == null ) {
            return null;
        }

        List<EmployeeDTO> list1 = new ArrayList<EmployeeDTO>( list.size() );
        for ( EmployeeDO employeeDO : list ) {
            list1.add( employeeDO2DTO( employeeDO ) );
        }

        return list1;
    }

    protected List<Long> stringListToLongList(List<String> list) {
        if ( list == null ) {
            return null;
        }

        List<Long> list1 = new ArrayList<Long>( list.size() );
        for ( String string : list ) {
            list1.add( Long.parseLong( string ) );
        }

        return list1;
    }
}
