package com.example.testtask.service;

import com.example.testtask.dto.CreateDataRecordRequest;
import com.example.testtask.dto.DataRecordResponse;
import com.example.testtask.repository.DataRecordRepository;
import com.example.testtask.repository.DataSourceRegistry;
import com.example.testtask.repository.DatabaseTarget;
import com.example.testtask.repository.StoredDataRecord;
import com.example.testtask.routing.DatabaseRouter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DataRecordService {

    private final DataSourceRegistry dataSourceRegistry;
    private final DatabaseRouter databaseRouter;
    private final DataRecordRepository dataRecordRepository;

    public DataRecordResponse create(CreateDataRecordRequest request) {
        int databaseIndex = databaseRouter.resolveDatabaseIndex(request.type(), dataSourceRegistry.size());
        DatabaseTarget target = dataSourceRegistry.getByIndex(databaseIndex);
        StoredDataRecord record = dataRecordRepository.save(target, request);

        return new DataRecordResponse(
                "Данные успешно сохранены",
                record.id(),
                record.type(),
                record.randomText(),
                record.databaseIndex(),
                record.databaseName(),
                record.createdAt()
        );
    }
}
