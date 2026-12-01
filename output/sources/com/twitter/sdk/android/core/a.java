package com.twitter.sdk.android.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    @SerializedName("created_at")
    protected final long createdAt;

    public a() {
        this(System.currentTimeMillis());
    }

    public abstract boolean isExpired();

    public a(long j12) {
        this.createdAt = j12;
    }
}
