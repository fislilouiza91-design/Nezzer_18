package com.twitter.sdk.android.core;

import com.google.gson.annotations.SerializedName;
import com.twitter.sdk.android.core.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class h<T extends a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("auth_token")
    public final T f49059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("id")
    public final long f49060b;

    public h(T t7, long j12) {
        if (t7 == null) {
            throw new IllegalArgumentException("AuthToken must not be null.");
        }
        this.f49059a = t7;
        this.f49060b = j12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            h hVar = (h) obj;
            if (this.f49060b != hVar.f49060b) {
                return false;
            }
            T t7 = hVar.f49059a;
            T t12 = this.f49059a;
            if (t12 != null) {
                return t12.equals(t7);
            }
            if (t7 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        T t7 = this.f49059a;
        int iHashCode = t7 != null ? t7.hashCode() : 0;
        long j12 = this.f49060b;
        return (iHashCode * 31) + ((int) (j12 ^ (j12 >>> 32)));
    }
}
