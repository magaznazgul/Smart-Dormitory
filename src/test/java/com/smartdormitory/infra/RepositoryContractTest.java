package com.smartdormitory.infra;

import com.smartdormitory.domain.Request;
import com.smartdormitory.domain.RequestRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryContractTest {

    @TempDir
    Path tempDir;

    @Test
    void bothRepositoriesShouldFollowSameContract() {

        List<RequestRepository> repositories = List.of(
                new InMemoryRequestRepository(),
                new SqliteRequestRepository(
                        "jdbc:sqlite:" + tempDir.resolve("test.db")
                )
        );

        for (RequestRepository repository : repositories) {

            Request request = new Request(
                    1,
                    "Аружан",
                    "101",
                    "Жарық жоқ",
                    "repair"
            );

            repository.save(request);

            assertEquals(1, repository.findAll().size());

            assertTrue(repository.findById(1).isPresent());

            Request found = repository.findById(1).orElseThrow();

            assertEquals(1, found.getId());
            assertEquals("Аружан", found.getResidentName());
            assertEquals("101", found.getRoomNumber());
            assertEquals("Жарық жоқ", found.getDescription());
            assertEquals("repair", found.getCategory());
        }
    }
}