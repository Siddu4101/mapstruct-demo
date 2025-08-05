package com.example.mapstruct_demo.mapper;

import com.example.mapstruct_demo.dto.DestinationDto;
import com.example.mapstruct_demo.dto.SourceDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Service;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomMapper {

    @Mapping(source = "sourceId", target = "destinationId")
    @Mapping(source = "sourceInnerPropertyDto.innerPropertyId", target = "destinationInnerProperty.innerPropertyId")
    DestinationDto mapSourceDtoToDestinationDto(SourceDto sourceDto);
    List<DestinationDto> mapSourceDtoListToDestinationDtoList(List<SourceDto> sourceDtoList);

}
