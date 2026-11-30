package com.algaworks.algasensors.temperature.processing;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedEpochRandomGenerator;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

public class UUIDv7 {

    @Test
    void shouldGenerateUUIDv7() {
        UUID uuid1 = IdGenerator.generateUUID();

        OffsetDateTime uuidDAteTime = UUIDv7Utils.extractOffsetDateTime(uuid1)
                .truncatedTo(ChronoUnit.MINUTES);
    }
}
