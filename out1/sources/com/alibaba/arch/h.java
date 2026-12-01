package com.alibaba.arch;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final h f9324d = new h(Status.SUCCESS, null, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final h f9325e = new h(Status.RUNNING, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Status f9326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Throwable f9328c;

    public static final class a {
        @JvmStatic
        @NotNull
        public static h a(@Nullable String str, @Nullable Throwable th2) {
            return new h(Status.ERROR, str, th2);
        }
    }

    public h(Status status, String str, Throwable th2) {
        this.f9326a = status;
        this.f9327b = str;
        this.f9328c = th2;
    }

    public final boolean a() {
        return this.f9326a == Status.ERROR;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.f9326a, hVar.f9326a) && kotlin.jvm.internal.i.a(this.f9327b, hVar.f9327b) && kotlin.jvm.internal.i.a(this.f9328c, hVar.f9328c);
    }

    public final int hashCode() {
        Status status = this.f9326a;
        int iHashCode = (status != null ? status.hashCode() : 0) * 31;
        String str = this.f9327b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Throwable th2 = this.f9328c;
        return iHashCode2 + (th2 != null ? th2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "NetworkState(status=" + this.f9326a + ", msg=" + this.f9327b + ", exception=" + this.f9328c + ")";
    }
}
