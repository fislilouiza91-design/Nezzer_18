package com.bumptech.glide;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum MemoryCategory {
    LOW(0.5f),
    NORMAL(1.0f),
    HIGH(1.5f);

    private final float multiplier;

    MemoryCategory(float f12) {
        this.multiplier = f12;
    }

    public float getMultiplier() {
        return this.multiplier;
    }
}
