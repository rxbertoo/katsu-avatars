package com.github.maazapan.katsuavatars.avatar;

public class Avatar {

    private final String[] colors;
    private final String name;

    private boolean stored;

    public Avatar(String name, String[] colors) {
        this.colors = colors;
        this.stored = false;
        this.name = name;
    }

    public String[] getColors() {
        return colors;
    }

    public void setStored(boolean stored) {
        this.stored = stored;
    }

    public boolean isStored() {
        return stored;
    }

    public String getName() {
        return name;
    }
}

