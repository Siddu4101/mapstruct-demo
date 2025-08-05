package com.example.mapstruct_demo;

import com.example.mapstruct_demo.dto.DestinationDto;
import com.example.mapstruct_demo.dto.SourceDto;
import com.example.mapstruct_demo.mapper.CustomMapper;
import com.example.mapstruct_demo.util.InnerPropertyDto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class MapstructDemoApplication implements CommandLineRunner {

	private final CustomMapper customMapper;

    public MapstructDemoApplication(CustomMapper customMapper) {
        this.customMapper = customMapper;
    }

    public static void main(String[] args) {
		SpringApplication.run(MapstructDemoApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		List<SourceDto> sourceDtos = List.of(new SourceDto(1, new InnerPropertyDto(1)), new SourceDto(2, new InnerPropertyDto(2)));
		List<DestinationDto> destinationDtos = customMapper.mapSourceDtoListToDestinationDtoList(sourceDtos);
		System.out.println(Arrays.toString(destinationDtos.toArray()));
	}
}
