package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends OutputStream implements a0 {

    @Nullable
    public final Handler a;

    @NotNull
    public final HashMap b = new HashMap();

    @Nullable
    public GraphRequest c;

    @Nullable
    public b0 d;
    public int e;

    public y(@Nullable Handler handler) {
        this.a = handler;
    }

    @Override // com.facebook.a0
    public final void f(@Nullable GraphRequest graphRequest) {
        this.c = graphRequest;
        this.d = graphRequest != null ? (b0) this.b.get(graphRequest) : null;
    }

    public final void h(long j) {
        GraphRequest graphRequest = this.c;
        if (graphRequest == null) {
            return;
        }
        if (this.d == null) {
            b0 b0Var = new b0(this.a, graphRequest);
            this.d = b0Var;
            this.b.put(graphRequest, b0Var);
        }
        b0 b0Var2 = this.d;
        if (b0Var2 != null) {
            b0Var2.f += j;
        }
        this.e += (int) j;
    }

    @Override // java.io.OutputStream
    public final void write(@NotNull byte[] bArr) {
        kotlin.jvm.internal.i.f(bArr, "buffer");
        h(bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(@NotNull byte[] bArr, int i, int i2) {
        kotlin.jvm.internal.i.f(bArr, "buffer");
        h(i2);
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        h(1L);
    }
}
