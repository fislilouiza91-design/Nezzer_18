package com.facebook.internal;

import android.graphics.Bitmap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w f42723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Exception f42724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f42725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Bitmap f42726d;

    public x(@NotNull w request, @Nullable Exception exc, boolean z12, @Nullable Bitmap bitmap) {
        kotlin.jvm.internal.i.f(request, "request");
        this.f42723a = request;
        this.f42724b = exc;
        this.f42725c = z12;
        this.f42726d = bitmap;
    }
}
