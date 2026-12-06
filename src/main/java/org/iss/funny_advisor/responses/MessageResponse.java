package org.iss.funny_advisor.responses;

import java.util.UUID;

public record MessageResponse(UUID messageId, String message) {
}
