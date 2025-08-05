package com.example.mapstruct_demo.dto;

import com.example.mapstruct_demo.util.InnerPropertyDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DestinationDto {
    private int destinationId;
    private InnerPropertyDto destinationInnerProperty;

    public int getDestinationId() {
        return destinationId;
    }

    public InnerPropertyDto getDestinationInnerProperty() {
        return destinationInnerProperty;
    }

    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }

    public void setDestinationInnerProperty(InnerPropertyDto destinationInnerProperty) {
        this.destinationInnerProperty = destinationInnerProperty;
    }
}
