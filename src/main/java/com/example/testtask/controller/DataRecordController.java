package com.example.testtask.controller;

import com.example.testtask.dto.CreateDataRecordRequest;
import com.example.testtask.dto.DataRecordResponse;
import com.example.testtask.service.DataRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class DataRecordController {

    private final DataRecordService dataRecordService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DataRecordResponse create(@Valid @RequestBody CreateDataRecordRequest request) {
        return dataRecordService.create(request);
    }
}
