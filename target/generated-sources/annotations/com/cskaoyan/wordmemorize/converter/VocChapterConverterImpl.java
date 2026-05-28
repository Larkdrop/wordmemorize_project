package com.cskaoyan.wordmemorize.converter;

import com.cskaoyan.wordmemorize.dao.entity.VocChapterDO;
import com.cskaoyan.wordmemorize.dto.admin.DeleteChapterOperateDTO;
import com.cskaoyan.wordmemorize.dto.admin.PageDTO;
import com.cskaoyan.wordmemorize.dto.admin.VocChapterDTO;
import com.cskaoyan.wordmemorize.request.VocChapterCommand;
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
public class VocChapterConverterImpl implements VocChapterConverter {

    @Override
    public PageDTO<VocChapterDTO> vocChapterDOs2Page(List<VocChapterDO> chapterDOs, Long total) {
        if ( chapterDOs == null && total == null ) {
            return null;
        }

        PageDTO<VocChapterDTO> pageDTO = new PageDTO<VocChapterDTO>();

        pageDTO.setPageList( vocChapterDOListToVocChapterDTOList( chapterDOs ) );
        pageDTO.setTotalCount( total );

        return pageDTO;
    }

    @Override
    public VocChapterDO vocChapterCommand2DO(VocChapterCommand command) {
        if ( command == null ) {
            return null;
        }

        VocChapterDO vocChapterDO = new VocChapterDO();

        if ( command.getId() != null ) {
            vocChapterDO.setId( Long.parseLong( command.getId() ) );
        }
        if ( command.getBookId() != null ) {
            vocChapterDO.setBookId( Long.parseLong( command.getBookId() ) );
        }
        vocChapterDO.setBookName( command.getBookName() );
        vocChapterDO.setChapterName( command.getChapterName() );
        vocChapterDO.setVocCount( command.getVocCount() );
        vocChapterDO.setSortBy( command.getSortBy() );

        return vocChapterDO;
    }

    @Override
    public DeleteChapterOperateDTO vocChapterDO2DeleteDTO(VocChapterDO chapterDO) {
        if ( chapterDO == null ) {
            return null;
        }

        DeleteChapterOperateDTO deleteChapterOperateDTO = new DeleteChapterOperateDTO();

        deleteChapterOperateDTO.setId( chapterDO.getId() );
        deleteChapterOperateDTO.setChapterName( chapterDO.getChapterName() );
        deleteChapterOperateDTO.setBookId( chapterDO.getBookId() );
        deleteChapterOperateDTO.setBookName( chapterDO.getBookName() );

        return deleteChapterOperateDTO;
    }

    @Override
    public List<DeleteChapterOperateDTO> vocChapterDOs2DeleteDTOs(List<VocChapterDO> chapterDO) {
        if ( chapterDO == null ) {
            return null;
        }

        List<DeleteChapterOperateDTO> list = new ArrayList<DeleteChapterOperateDTO>( chapterDO.size() );
        for ( VocChapterDO vocChapterDO : chapterDO ) {
            list.add( vocChapterDO2DeleteDTO( vocChapterDO ) );
        }

        return list;
    }

    protected VocChapterDTO vocChapterDOToVocChapterDTO(VocChapterDO vocChapterDO) {
        if ( vocChapterDO == null ) {
            return null;
        }

        VocChapterDTO vocChapterDTO = new VocChapterDTO();

        if ( vocChapterDO.getId() != null ) {
            vocChapterDTO.setId( String.valueOf( vocChapterDO.getId() ) );
        }
        if ( vocChapterDO.getBookId() != null ) {
            vocChapterDTO.setBookId( String.valueOf( vocChapterDO.getBookId() ) );
        }
        vocChapterDTO.setBookName( vocChapterDO.getBookName() );
        vocChapterDTO.setChapterName( vocChapterDO.getChapterName() );
        vocChapterDTO.setVocCount( vocChapterDO.getVocCount() );
        vocChapterDTO.setSortBy( vocChapterDO.getSortBy() );

        return vocChapterDTO;
    }

    protected List<VocChapterDTO> vocChapterDOListToVocChapterDTOList(List<VocChapterDO> list) {
        if ( list == null ) {
            return null;
        }

        List<VocChapterDTO> list1 = new ArrayList<VocChapterDTO>( list.size() );
        for ( VocChapterDO vocChapterDO : list ) {
            list1.add( vocChapterDOToVocChapterDTO( vocChapterDO ) );
        }

        return list1;
    }
}
