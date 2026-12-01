package okhttp3.internal.cache;

import gz1.b0;
import gz1.g;
import gz1.l;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends l {
    public boolean b;

    @NotNull
    public final Lambda c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull b0 delegate, @NotNull kv1.l<? super IOException, kotlin.l> lVar) {
        super(delegate);
        i.f(delegate, "delegate");
        this.c = (Lambda) lVar;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // gz1.l, gz1.b0
    public final void a0(@NotNull g source, long j) throws EOFException {
        i.f(source, "source");
        if (this.b) {
            source.l0(j);
            return;
        }
        try {
            super.a0(source, j);
        } catch (IOException e) {
            this.b = true;
            this.c.invoke(e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // gz1.l, gz1.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.b = true;
            this.c.invoke(e);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // gz1.l, gz1.b0, java.io.Flushable
    public final void flush() {
        if (this.b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.b = true;
            this.c.invoke(e);
        }
    }
}
