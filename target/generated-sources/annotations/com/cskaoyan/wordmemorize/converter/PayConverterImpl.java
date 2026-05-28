package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.VocPaySaleDO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.app.PayOrderDTO;
import com.cskaoyan.wordmemorize.dto.app.VocPaySaleDTO;
import com.cskaoyan.wordmemorize.request.VocPaySaleCommand;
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
public class PayConverterImpl implements PayConverter {

    @Override
    public VocPaySaleDO vocPaySaleCommand2DO(VocPaySaleCommand command) {
        if ( command == null ) {
            return null;
        }

        VocPaySaleDO vocPaySaleDO = new VocPaySaleDO();

        if ( command.getId() != null ) {
            vocPaySaleDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getUserId() != null ) {
            vocPaySaleDO.setUserId( Long.parseLong( command.getUserId() ) );
        }
        if ( command.getItemId() != null ) {
            vocPaySaleDO.setItemId( Long.parseLong( command.getItemId() ) );
        }
        vocPaySaleDO.setItemName( command.getItemName() );
        vocPaySaleDO.setItemType( command.getItemType() );
        vocPaySaleDO.setPayPrice( command.getPayPrice() );
        vocPaySaleDO.setStatus( command.getStatus() );

        return vocPaySaleDO;
    }

    @Override
    public PayOrderDTO vocPaySaleDO2PayOrderDTO(VocPaySaleDO vocPaySaleDO) {
        if ( vocPaySaleDO == null ) {
            return null;
        }

        PayOrderDTO payOrderDTO = new PayOrderDTO();

        payOrderDTO.setSubject( vocPaySaleDO.getItemName() );
        payOrderDTO.setTotalAmount( vocPaySaleDO.getPayPrice() );
        if ( vocPaySaleDO.getId() != null ) {
            payOrderDTO.setId( String.valueOf( vocPaySaleDO.getId() ) );
        }

        return payOrderDTO;
    }

    @Override
    public VocPaySaleDTO vocPaySaleDO2DTO(VocPaySaleDO vocPaySaleDO) {
        if ( vocPaySaleDO == null ) {
            return null;
        }

        VocPaySaleDTO vocPaySaleDTO = new VocPaySaleDTO();

        vocPaySaleDTO.setSaleTime( vocPaySaleDO.getCreateTime() );
        if ( vocPaySaleDO.getId() != null ) {
            vocPaySaleDTO.setId( String.valueOf( vocPaySaleDO.getId() ) );
        }
        if ( vocPaySaleDO.getUserId() != null ) {
            vocPaySaleDTO.setUserId( String.valueOf( vocPaySaleDO.getUserId() ) );
        }
        vocPaySaleDTO.setItemName( vocPaySaleDO.getItemName() );
        vocPaySaleDTO.setItemType( vocPaySaleDO.getItemType() );
        vocPaySaleDTO.setPayPrice( vocPaySaleDO.getPayPrice() );

        return vocPaySaleDTO;
    }

    @Override
    public PageDTO<VocPaySaleDTO> vocPaySalePage2PageDTO(List<VocPaySaleDO> list, Long total) {
        if ( list == null && total == null ) {
            return null;
        }

        PageDTO<VocPaySaleDTO> pageDTO = new PageDTO<VocPaySaleDTO>();

        pageDTO.setPageList( vocPaySaleDOListToVocPaySaleDTOList( list ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    protected List<VocPaySaleDTO> vocPaySaleDOListToVocPaySaleDTOList(List<VocPaySaleDO> list) {
        if ( list == null ) {
            return null;
        }

        List<VocPaySaleDTO> list1 = new ArrayList<VocPaySaleDTO>( list.size() );
        for ( VocPaySaleDO vocPaySaleDO : list ) {
            list1.add( vocPaySaleDO2DTO( vocPaySaleDO ) );
        }

        return list1;
    }
}
