package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.OperateLogDO;
import com.cskaoyan.wordmemorize.dto.admin.OperateLogDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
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
public class AdminLogConverterImpl implements AdminLogConverter {

    @Override
    public PageDTO<OperateLogDTO> operationLogPage2PageDTO(List<OperateLogDO> operateLogList, Long total) {
        if ( operateLogList == null && total == null ) {
            return null;
        }

        PageDTO<OperateLogDTO> pageDTO = new PageDTO<OperateLogDTO>();

        pageDTO.setPageList( operateLogDOListToOperateLogDTOList( operateLogList ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public OperateLogDTO operateLogDO2DTO(OperateLogDO operateLogDO) {
        if ( operateLogDO == null ) {
            return null;
        }

        OperateLogDTO operateLogDTO = new OperateLogDTO();

        if ( operateLogDO.getId() != null ) {
            operateLogDTO.setId( String.valueOf( operateLogDO.getId() ) );
        }
        if ( operateLogDO.getEmployeeId() != null ) {
            operateLogDTO.setEmployeeId( String.valueOf( operateLogDO.getEmployeeId() ) );
        }
        operateLogDTO.setDataType( operateLogDO.getDataType() );
        operateLogDTO.setOperateType( operateLogDO.getOperateType() );
        operateLogDTO.setData( operateLogDO.getData() );
        operateLogDTO.setStatus( operateLogDO.getStatus() );
        operateLogDTO.setCreateTime( transferTimeStampToString( operateLogDO.getCreateTime() ) );

        return operateLogDTO;
    }

    protected List<OperateLogDTO> operateLogDOListToOperateLogDTOList(List<OperateLogDO> list) {
        if ( list == null ) {
            return null;
        }

        List<OperateLogDTO> list1 = new ArrayList<OperateLogDTO>( list.size() );
        for ( OperateLogDO operateLogDO : list ) {
            list1.add( operateLogDO2DTO( operateLogDO ) );
        }

        return list1;
    }
}
