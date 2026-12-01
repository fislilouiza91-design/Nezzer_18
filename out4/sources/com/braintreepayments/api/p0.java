package com.braintreepayments.api;

import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p0 {

    @NotNull
    public static final a b = new a();
    public static final long c = TimeUnit.MINUTES.toMillis(5);

    @Nullable
    public static volatile p0 d;

    @NotNull
    public final e0 a;

    public static final class a {
    }

    @VisibleForTesting
    public p0(@NotNull e0 e0Var) {
        this.a = e0Var;
    }
}
