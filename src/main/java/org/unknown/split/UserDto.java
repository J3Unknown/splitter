package org.unknown.split;

import lombok.Value;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link org.unknown.split.user.entity.User}
 */
@Value
public class UserDto implements Serializable {
    Instant createdAt;
    Long id;
    String name;
    String email;
    String defaultCurrency;
}