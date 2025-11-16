package com.exteam.nullmark_on_specific_class;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public class UserServiceNonNull {

    // NonNull by default because the package is @NullMarked
    public String formatName(String name) {
        return name.toUpperCase();  // safe: name cannot be null
    }

    public String handleNullable(@Nullable String nickname) {
        if (nickname == null) {
            return "Anonymous";
        }
        return "NonNullString";
    }
}
