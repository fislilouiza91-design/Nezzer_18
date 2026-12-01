package gz1;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    @NotNull
    public final byte[] f54264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f54265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f54266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public boolean f54267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public final boolean f54268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    @Nullable
    public z f54269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    @Nullable
    public z f54270g;

    public z() {
        this.f54264a = new byte[8192];
        this.f54268e = true;
        this.f54267d = false;
    }

    @Nullable
    public final z a() {
        z zVar = this.f54269f;
        if (zVar == this) {
            zVar = null;
        }
        z zVar2 = this.f54270g;
        kotlin.jvm.internal.i.c(zVar2);
        zVar2.f54269f = this.f54269f;
        z zVar3 = this.f54269f;
        kotlin.jvm.internal.i.c(zVar3);
        zVar3.f54270g = this.f54270g;
        this.f54269f = null;
        this.f54270g = null;
        return zVar;
    }

    @NotNull
    public final void b(@NotNull z segment) {
        kotlin.jvm.internal.i.f(segment, "segment");
        segment.f54270g = this;
        segment.f54269f = this.f54269f;
        z zVar = this.f54269f;
        kotlin.jvm.internal.i.c(zVar);
        zVar.f54270g = segment;
        this.f54269f = segment;
    }

    @NotNull
    public final z c() {
        this.f54267d = true;
        return new z(true, this.f54264a, this.f54265b, this.f54266c);
    }

    public final void d(@NotNull z sink, int i12) {
        kotlin.jvm.internal.i.f(sink, "sink");
        if (!sink.f54268e) {
            throw new IllegalStateException("only owner can write");
        }
        int i13 = sink.f54266c;
        int i14 = i13 + i12;
        byte[] bArr = sink.f54264a;
        if (i14 > 8192) {
            if (sink.f54267d) {
                throw new IllegalArgumentException();
            }
            int i15 = sink.f54265b;
            if (i14 - i15 > 8192) {
                throw new IllegalArgumentException();
            }
            kotlin.collections.l.b(bArr, 0, bArr, i15, i13);
            sink.f54266c -= sink.f54265b;
            sink.f54265b = 0;
        }
        int i16 = sink.f54266c;
        int i17 = this.f54265b;
        kotlin.collections.l.b(this.f54264a, i16, bArr, i17, i17 + i12);
        sink.f54266c += i12;
        this.f54265b += i12;
    }

    public z(boolean z12, @NotNull byte[] data, int i12, int i13) {
        kotlin.jvm.internal.i.f(data, "data");
        this.f54264a = data;
        this.f54265b = i12;
        this.f54266c = i13;
        this.f54267d = z12;
        this.f54268e = false;
    }
}
