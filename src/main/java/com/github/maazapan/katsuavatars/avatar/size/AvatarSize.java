package com.github.maazapan.katsuavatars.avatar.size;

public enum AvatarSize {

    SMALL('\uA000'),
    MEDIUM('\uA008'),
    NORMAL('\uA010'),
    LARGE('\uA018');

    private final char unicodeChar;

    AvatarSize(char unicodeChar) {
        this.unicodeChar = unicodeChar;
    }

    public char getUnicodeChar() {
        return unicodeChar;
    }


    public static boolean exists(String size) {
        for (AvatarSize value : values()) {
            if (value.name().equalsIgnoreCase(size)) {
                return true;
            }
        }
        return false;
    }

    public static AvatarSize fromString(String size) {
        for (AvatarSize value : values()) {

            if (value.name().equalsIgnoreCase(size)) {
                return value;
            }
        }
        return null;
    }

    public static AvatarSize getSizeFromPlaceholder(String placeholder) {
        for (AvatarSize s : values()) {
            if (placeholder.toUpperCase().contains(s.name())) {
                return s;
            }
        }
        return null;
    }
}
