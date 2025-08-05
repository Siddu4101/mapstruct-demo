package com.example.mapstruct_demo.mapper;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.boot.CommandLineRunner;

import java.util.Arrays;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
class SourceDto {
    private int sourceId;
}

@Data
@AllArgsConstructor
@NoArgsConstructor
class DestinationDto {
    private int destinationId;
}

@Mapper(componentModel = "spring")
interface CustomMap {
    @Mapping(source = "sourceId", target = "destinationId")
    DestinationDto map(SourceDto source);
    List<DestinationDto> mapList(List<SourceDto> sourceDtos);
}

public class TestMapper implements CommandLineRunner {
    private final CustomMap customMap;

    public TestMapper(CustomMap customMap) {
        this.customMap = customMap;
    }

    public static void main(String[] args) {
        System.out.println("application started");
    }

    @Override
    public void run(String... args) throws Exception {

        List<SourceDto> sourceDtos = List.of(new SourceDto(1), new SourceDto(2));
        List<DestinationDto> map = customMap.mapList(sourceDtos);
        System.out.println(Arrays.toString(map.toArray()));
    }
}