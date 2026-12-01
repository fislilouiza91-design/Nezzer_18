package com.alibaba.arch;

import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final h f11431d = new h(Status.SUCCESS, null, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final h f11432e = new h(Status.RUNNING, null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Status f11433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f11434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Throwable f11435c;

    public static final class a {
        @JvmStatic
        @NotNull
        public static h a(@Nullable String str, @Nullable Throwable th2) {
            return new h(Status.ERROR, str, th2);
        }
    }

    public h(Status status, String str, Throwable th2) {
        this.f11433a = status;
        this.f11434b = str;
        this.f11435c = th2;
    }

    public final boolean a() {
        return this.f11433a == Status.ERROR;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.i.a(this.f11433a, hVar.f11433a) && kotlin.jvm.internal.i.a(this.f11434b, hVar.f11434b) && kotlin.jvm.internal.i.a(this.f11435c, hVar.f11435c);
    }

    public final int hashCode() {
        Status status = this.f11433a;
        int iHashCode = (status != null ? status.hashCode() : 0) * 31;
        String str = this.f11434b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Throwable th2 = this.f11435c;
        return iHashCode2 + (th2 != null ? th2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "NetworkState(status=" + this.f11433a + ", msg=" + this.f11434b + ", exception=" + this.f11435c + ")";
    }
}
