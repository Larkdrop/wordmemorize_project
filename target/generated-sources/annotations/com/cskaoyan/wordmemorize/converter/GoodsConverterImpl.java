package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.GoodsDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteGoodsOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.GoodsDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.request.GoodsCommand;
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
public class GoodsConverterImpl implements GoodsConverter {

    @Override
    public PageDTO<GoodsDTO> goodsPage2PageDTO(List<GoodsDO> goodsList, Long total) {
        if ( goodsList == null && total == null ) {
            return null;
        }

        PageDTO<GoodsDTO> pageDTO = new PageDTO<GoodsDTO>();

        pageDTO.setPageList( goodsDOListToGoodsDTOList( goodsList ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public GoodsDO command2GoodsDO(GoodsCommand command) {
        if ( command == null ) {
            return null;
        }

        GoodsDO goodsDO = new GoodsDO();

        if ( command.getId() != null ) {
            goodsDO.setId( Long.parseLong( command.getId() ) );
        }
        goodsDO.setName( command.getName() );
        goodsDO.setPrice( command.getPrice() );
        goodsDO.setDesc( command.getDesc() );
        goodsDO.setStatus( command.getStatus() );
        goodsDO.setValue( command.getValue() );
        goodsDO.setType( command.getType() );

        return goodsDO;
    }

    @Override
    public DeleteGoodsOperateDTO goodsDO2DeleteGoodsDTO(GoodsDO goodsDO) {
        if ( goodsDO == null ) {
            return null;
        }

        DeleteGoodsOperateDTO deleteGoodsOperateDTO = new DeleteGoodsOperateDTO();

        deleteGoodsOperateDTO.setId( goodsDO.getId() );
        deleteGoodsOperateDTO.setName( goodsDO.getName() );

        return deleteGoodsOperateDTO;
    }

    @Override
    public List<DeleteGoodsOperateDTO> goodsDOs2DeleteGoodsDTOs(List<GoodsDO> goodsDO) {
        if ( goodsDO == null ) {
            return null;
        }

        List<DeleteGoodsOperateDTO> list = new ArrayList<DeleteGoodsOperateDTO>( goodsDO.size() );
        for ( GoodsDO goodsDO1 : goodsDO ) {
            list.add( goodsDO2DeleteGoodsDTO( goodsDO1 ) );
        }

        return list;
    }

    protected GoodsDTO goodsDOToGoodsDTO(GoodsDO goodsDO) {
        if ( goodsDO == null ) {
            return null;
        }

        GoodsDTO goodsDTO = new GoodsDTO();

        if ( goodsDO.getId() != null ) {
            goodsDTO.setId( String.valueOf( goodsDO.getId() ) );
        }
        goodsDTO.setName( goodsDO.getName() );
        goodsDTO.setPrice( goodsDO.getPrice() );
        goodsDTO.setDesc( goodsDO.getDesc() );
        goodsDTO.setStatus( goodsDO.getStatus() );
        goodsDTO.setValue( goodsDO.getValue() );
        goodsDTO.setType( goodsDO.getType() );

        return goodsDTO;
    }

    protected List<GoodsDTO> goodsDOListToGoodsDTOList(List<GoodsDO> list) {
        if ( list == null ) {
            return null;
        }

        List<GoodsDTO> list1 = new ArrayList<GoodsDTO>( list.size() );
        for ( GoodsDO goodsDO : list ) {
            list1.add( goodsDOToGoodsDTO( goodsDO ) );
        }

        return list1;
    }
}
