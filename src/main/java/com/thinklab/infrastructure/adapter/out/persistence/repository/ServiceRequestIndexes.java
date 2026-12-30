package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;

import java.util.List;

/** The indexes of the collection, which the kit creates at startup (kit ADR-012). One for each way the requests are looked for. */
@Singleton
public class ServiceRequestIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return ServiceRequestMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "status"), new IndexOptions().name("organisationId_1_status_1")),
                new IndexModel(Indexes.ascending("organisationId", "requesterId"), new IndexOptions().name("organisationId_1_requesterId_1")),
                new IndexModel(Indexes.ascending("organisationId", "assigneeId"), new IndexOptions().name("organisationId_1_assigneeId_1")),
                new IndexModel(Indexes.ascending("organisationId", "catalogItemId"), new IndexOptions().name("organisationId_1_catalogItemId_1")),
                ServiceRequestMongoRepositoryAdapter.NEWEST_FIRST.index("organisationId"));
    }
}
