package com.braintreepayments.api;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f41201b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f41202c = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static volatile p0 f41203d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e0 f41204a;

    public static final class a {
    }

    @VisibleForTesting
    public p0(@NotNull e0 e0Var) {
        this.f41204a = e0Var;
    }
}
