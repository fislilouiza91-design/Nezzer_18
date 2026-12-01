package com.facebook.internal;

import android.graphics.Bitmap;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class x {

    @NotNull
    public final w a;

    @Nullable
    public final Exception b;
    public final boolean c;

    @Nullable
    public final Bitmap d;

    public x(@NotNull w wVar, @Nullable Exception exc, boolean z, @Nullable Bitmap bitmap) {
        kotlin.jvm.internal.i.f(wVar, ProtocolConst.KEY_REQUEST);
        this.a = wVar;
        this.b = exc;
        this.c = z;
        this.d = bitmap;
    }
}
