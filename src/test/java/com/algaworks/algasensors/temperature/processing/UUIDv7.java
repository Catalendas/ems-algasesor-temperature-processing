package com.algaworks.algasensors.temperature.processing;

import com.algaworks.algasensors.temperature.processing.common.IdGenerator;
import com.algaworks.algasensors.temperature.processing.common.UUIDv7Utils;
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
