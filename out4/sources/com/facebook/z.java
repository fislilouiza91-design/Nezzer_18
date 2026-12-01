package com.facebook;

import android.os.Handler;
import com.facebook.internal.q0;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z extends FilterOutputStream implements a0 {

    @NotNull
    public final t a;

    @NotNull
    public final HashMap b;
    public final long c;
    public final long d;
    public long e;
    public long f;

    @Nullable
    public b0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull FilterOutputStream filterOutputStream, @NotNull t tVar, @NotNull HashMap map, long j) {
        super(filterOutputStream);
        kotlin.jvm.internal.i.f(tVar, "requests");
        kotlin.jvm.internal.i.f(map, "progressMap");
        this.a = tVar;
        this.b = map;
        this.c = j;
        p pVar = p.a;
        q0.g();
        this.d = p.i.get();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            ((b0) it.next()).a();
        }
        i();
    }

    @Override // com.facebook.a0
    public final void f(@Nullable GraphRequest graphRequest) {
        this.g = graphRequest != null ? (b0) this.b.get(graphRequest) : null;
    }

    public final void h(long j) {
        b0 b0Var = this.g;
        if (b0Var != null) {
            long j2 = b0Var.d + j;
            b0Var.d = j2;
            if (j2 >= b0Var.e + b0Var.c || j2 >= b0Var.f) {
                b0Var.a();
            }
        }
        long j3 = this.e + j;
        this.e = j3;
        if (j3 >= this.f + this.d || j3 >= this.c) {
            i();
        }
    }

    public final void i() {
        if (this.e > this.f) {
            t tVar = this.a;
            for (t.a aVar : tVar.d) {
                if (aVar instanceof t.b) {
                    Handler handler = tVar.a;
                    if ((handler == null ? null : Boolean.valueOf(handler.post(new androidx.fragment.app.i((t.b) aVar, this, 3)))) == null) {
                        ((t.b) aVar).b();
                    }
                }
            }
            this.f = this.e;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(@NotNull byte[] bArr) throws IOException {
        kotlin.jvm.internal.i.f(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr);
        h(bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(@NotNull byte[] bArr, int i, int i2) throws IOException {
        kotlin.jvm.internal.i.f(bArr, "buffer");
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        h(i2);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        h(1L);
    }
}
