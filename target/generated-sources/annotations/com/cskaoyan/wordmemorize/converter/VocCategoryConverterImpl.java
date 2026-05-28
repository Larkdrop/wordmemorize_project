package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.VocCategoryDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteBookCategoryOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocCategoryDTO;
import com.cskaoyan.wordmemorize.request.VocCategoryCommand;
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
public class VocCategoryConverterImpl implements VocCategoryConverter {

    @Override
    public VocCategoryDO bookCategoryCommand2Entity(VocCategoryCommand command) {
        if ( command == null ) {
            return null;
        }

        VocCategoryDO vocCategoryDO = new VocCategoryDO();

        if ( command.getId() != null ) {
            vocCategoryDO.setId( Long.parseLong( command.getId() ) );
        }
        vocCategoryDO.setCategoryName( command.getCategoryName() );
        vocCategoryDO.setSortBy( command.getSortBy() );

        return vocCategoryDO;
    }

    @Override
    public VocCategoryDTO bookCategoryEntity2DTO(VocCategoryDO bookCategoryDO) {
        if ( bookCategoryDO == null ) {
            return null;
        }

        VocCategoryDTO vocCategoryDTO = new VocCategoryDTO();

        if ( bookCategoryDO.getId() != null ) {
            vocCategoryDTO.setId( String.valueOf( bookCategoryDO.getId() ) );
        }
        vocCategoryDTO.setCategoryName( bookCategoryDO.getCategoryName() );
        vocCategoryDTO.setSortBy( bookCategoryDO.getSortBy() );

        return vocCategoryDTO;
    }

    @Override
    public List<VocCategoryDTO> bookCategoryEntities2DTOs(List<VocCategoryDO> bookCategoryDOs) {
        if ( bookCategoryDOs == null ) {
            return null;
        }

        List<VocCategoryDTO> list = new ArrayList<VocCategoryDTO>( bookCategoryDOs.size() );
        for ( VocCategoryDO vocCategoryDO : bookCategoryDOs ) {
            list.add( bookCategoryEntity2DTO( vocCategoryDO ) );
        }

        return list;
    }

    @Override
    public PageDTO<VocCategoryDTO> bookCategoryList2Page(List<VocCategoryDO> bookCategoryDTOs, Long total) {
        if ( bookCategoryDTOs == null && total == null ) {
            return null;
        }

        PageDTO<VocCategoryDTO> pageDTO = new PageDTO<VocCategoryDTO>();

        pageDTO.setPageList( bookCategoryEntities2DTOs( bookCategoryDTOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public DeleteBookCategoryOperateDTO bookCategoryDOToDeleteCategoryDTO(VocCategoryDO bookCategoryDO) {
        if ( bookCategoryDO == null ) {
            return null;
        }

        DeleteBookCategoryOperateDTO deleteBookCategoryOperateDTO = new DeleteBookCategoryOperateDTO();

        deleteBookCategoryOperateDTO.setId( bookCategoryDO.getId() );
        deleteBookCategoryOperateDTO.setCategoryName( bookCategoryDO.getCategoryName() );

        return deleteBookCategoryOperateDTO;
    }

    @Override
    public List<DeleteBookCategoryOperateDTO> bookCategoryDOsToDeleteCategoryDTOs(List<VocCategoryDO> bookCategoryDO) {
        if ( bookCategoryDO == null ) {
            return null;
        }

        List<DeleteBookCategoryOperateDTO> list = new ArrayList<DeleteBookCategoryOperateDTO>( bookCategoryDO.size() );
        for ( VocCategoryDO vocCategoryDO : bookCategoryDO ) {
            list.add( bookCategoryDOToDeleteCategoryDTO( vocCategoryDO ) );
        }

        return list;
    }
}
