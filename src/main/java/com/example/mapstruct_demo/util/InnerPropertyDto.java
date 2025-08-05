package com.example.mapstruct_demo.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
public class InnerPropertyDto {
    private int innerPropertyId;

    public int getInnerPropertyId() {
        return innerPropertyId;
    }

    public void setInnerPropertyId(int innerPropertyId) {
        this.innerPropertyId = innerPropertyId;
    }
}
