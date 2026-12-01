package gz1;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z {

    @JvmField
    @NotNull
    public final byte[] a;

    @JvmField
    public int b;

    @JvmField
    public int c;

    @JvmField
    public boolean d;

    @JvmField
    public final boolean e;

    @JvmField
    @Nullable
    public z f;

    @JvmField
    @Nullable
    public z g;

    public z() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    @Nullable
    public final z a() {
        z zVar = this.f;
        if (zVar == this) {
            zVar = null;
        }
        z zVar2 = this.g;
        kotlin.jvm.internal.i.c(zVar2);
        zVar2.f = this.f;
        z zVar3 = this.f;
        kotlin.jvm.internal.i.c(zVar3);
        zVar3.g = this.g;
        this.f = null;
        this.g = null;
        return zVar;
    }

    @NotNull
    public final void b(@NotNull z segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        segment.g = this;
        segment.f = this.f;
        z zVar = this.f;
        kotlin.jvm.internal.i.c(zVar);
        zVar.g = segment;
        this.f = segment;
    }

    @NotNull
    public final z c() {
        this.d = true;
        return new z(true, this.a, this.b, this.c);
    }

    public final void d(@NotNull z sink, int i) {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (!sink.e) {
            throw new IllegalStateException("only owner can write");
        }
        int i2 = sink.c;
        int i3 = i2 + i;
        byte[] bArr = sink.a;
        if (i3 > 8192) {
            if (sink.d) {
                throw new IllegalArgumentException();
            }
            int i4 = sink.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            kotlin.collections.l.b(bArr, 0, bArr, i4, i2);
            sink.c -= sink.b;
            sink.b = 0;
        }
        int i5 = sink.c;
        int i6 = this.b;
        kotlin.collections.l.b(this.a, i5, bArr, i6, i6 + i);
        sink.c += i;
        this.b += i;
    }

    public z(boolean z, @NotNull byte[] data, int i, int i2) {
        kotlin.jvm.internal.i.f(data, "data");
        this.a = data;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }
}
