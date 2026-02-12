package com.production_backend_starter.payload;

import jakarta.validation.constraints.NotNull;

public record LoginDto(@NotNull
                       String username,

                       @NotNull
                       String password) {
}
