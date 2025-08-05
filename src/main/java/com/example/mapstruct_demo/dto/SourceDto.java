package com.example.mapstruct_demo.dto;

import com.example.mapstruct_demo.util.InnerPropertyDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class SourceDto {
    private int sourceId;
    private InnerPropertyDto sourceInnerPropertyDto;

//    public int getSourceId() {
//        return sourceId;
//    }
//    public InnerPropertyDto getSourceInnerPropertyDto(){
//        return sourceInnerPropertyDto;
//    }
}
