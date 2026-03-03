package com.automation.core.utils.uuid;

import java.util.UUID;

public class RandomTransaction {
    private RandomTransaction() {
    }
    public static String getRandomTransactionId() {
        return "k2-auto_".concat(UUID.randomUUID().toString());
    }
}
