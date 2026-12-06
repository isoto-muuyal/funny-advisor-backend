package org.iss.funny_advisor.requests;

import java.util.UUID;

public record MessageRequest(UUID messageId, String userId, String message) {
}
