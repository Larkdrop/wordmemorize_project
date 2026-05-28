package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.VocBookDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteBookOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocBookDTO;
import com.cskaoyan.wordmemorize.request.VocBookCommand;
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
public class VocBookConverterImpl implements VocBookConverter {

    @Override
    public VocBookDTO vocBookDO2DTO(VocBookDO vocBookDO) {
        if ( vocBookDO == null ) {
            return null;
        }

        VocBookDTO vocBookDTO = new VocBookDTO();

        if ( vocBookDO.getId() != null ) {
            vocBookDTO.setId( String.valueOf( vocBookDO.getId() ) );
        }
        if ( vocBookDO.getBcId() != null ) {
            vocBookDTO.setBcId( String.valueOf( vocBookDO.getBcId() ) );
        }
        vocBookDTO.setBcName( vocBookDO.getBcName() );
        vocBookDTO.setName( vocBookDO.getName() );
        vocBookDTO.setAuthor( vocBookDO.getAuthor() );
        vocBookDTO.setPublisher( vocBookDO.getPublisher() );
        vocBookDTO.setIsbn( vocBookDO.getIsbn() );
        vocBookDTO.setVocCount( vocBookDO.getVocCount() );
        vocBookDTO.setComment( vocBookDO.getComment() );
        vocBookDTO.setVersion( vocBookDO.getVersion() );
        vocBookDTO.setSortBy( vocBookDO.getSortBy() );
        vocBookDTO.setChapterCount( vocBookDO.getChapterCount() );

        return vocBookDTO;
    }

    @Override
    public PageDTO<VocBookDTO> vocBookList2Page(List<VocBookDO> vocBookDOs, Long total) {
        if ( vocBookDOs == null && total == null ) {
            return null;
        }

        PageDTO<VocBookDTO> pageDTO = new PageDTO<VocBookDTO>();

        pageDTO.setPageList( vocBookDOListToVocBookDTOList( vocBookDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public VocBookDO vocBookCommand2VocBookDO(VocBookCommand command) {
        if ( command == null ) {
            return null;
        }

        VocBookDO vocBookDO = new VocBookDO();

        if ( command.getBcId() != null ) {
            vocBookDO.setBcId( Long.parseLong( command.getBcId() ) );
        }
        vocBookDO.setName( command.getName() );
        vocBookDO.setBcName( command.getBcName() );
        vocBookDO.setAuthor( command.getAuthor() );
        vocBookDO.setPublisher( command.getPublisher() );
        vocBookDO.setIsbn( command.getIsbn() );
        vocBookDO.setVocCount( command.getVocCount() );
        vocBookDO.setComment( command.getComment() );
        vocBookDO.setVersion( command.getVersion() );
        vocBookDO.setSortBy( command.getSortBy() );

        return vocBookDO;
    }

    @Override
    public DeleteBookOperateDTO vocBookDO2DeleteBookDTO(VocBookDO vocBookDO) {
        if ( vocBookDO == null ) {
            return null;
        }

        DeleteBookOperateDTO deleteBookOperateDTO = new DeleteBookOperateDTO();

        deleteBookOperateDTO.setId( vocBookDO.getId() );
        deleteBookOperateDTO.setName( vocBookDO.getName() );
        deleteBookOperateDTO.setBcId( vocBookDO.getBcId() );
        deleteBookOperateDTO.setBcName( vocBookDO.getBcName() );

        return deleteBookOperateDTO;
    }

    @Override
    public List<DeleteBookOperateDTO> vocBookDOs2DeleteBookDTOs(List<VocBookDO> vocBookDO) {
        if ( vocBookDO == null ) {
            return null;
        }

        List<DeleteBookOperateDTO> list = new ArrayList<DeleteBookOperateDTO>( vocBookDO.size() );
        for ( VocBookDO vocBookDO1 : vocBookDO ) {
            list.add( vocBookDO2DeleteBookDTO( vocBookDO1 ) );
        }

        return list;
    }

    protected List<VocBookDTO> vocBookDOListToVocBookDTOList(List<VocBookDO> list) {
        if ( list == null ) {
            return null;
        }

        List<VocBookDTO> list1 = new ArrayList<VocBookDTO>( list.size() );
        for ( VocBookDO vocBookDO : list ) {
            list1.add( vocBookDO2DTO( vocBookDO ) );
        }

        return list1;
    }
}
