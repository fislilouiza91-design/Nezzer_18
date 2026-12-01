package az1;

import gz1.x;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class p implements Closeable {
    public static final Logger f = Logger.getLogger(c.class.getName());
    public final gz1.g a;
    public int b;
    public boolean c;

    @NotNull
    public final b.C0001b d;
    public final x e;

    public p(@NotNull x sink) {
        kotlin.jvm.internal.i.f(sink, "sink");
        this.e = sink;
        gz1.g gVar = new gz1.g();
        this.a = gVar;
        this.b = 16384;
        this.d = new b.C0001b(gVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.c = true;
        this.e.close();
    }

    public final synchronized void f(@NotNull s peerSettings) throws IOException {
        try {
            kotlin.jvm.internal.i.f(peerSettings, "peerSettings");
            if (this.c) {
                throw new IOException("closed");
            }
            int i = this.b;
            int i2 = peerSettings.a;
            if ((i2 & 32) != 0) {
                i = peerSettings.b[5];
            }
            this.b = i;
            if (((i2 & 2) != 0 ? peerSettings.b[1] : -1) != -1) {
                b.C0001b c0001b = this.d;
                int i3 = (i2 & 2) != 0 ? peerSettings.b[1] : -1;
                c0001b.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = c0001b.c;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        c0001b.a = Math.min(c0001b.a, iMin);
                    }
                    c0001b.b = true;
                    c0001b.c = iMin;
                    int i5 = c0001b.g;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            a[] aVarArr = c0001b.d;
                            kotlin.collections.l.g(aVarArr, null, 0, aVarArr.length);
                            c0001b.e = c0001b.d.length - 1;
                            c0001b.f = 0;
                            c0001b.g = 0;
                        } else {
                            c0001b.a(i5 - iMin);
                        }
                    }
                }
            }
            i(0, 0, 4, 1);
            this.e.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        this.e.flush();
    }

    public final synchronized void h(boolean z, int i, @Nullable gz1.g gVar, int i2) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        i(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            kotlin.jvm.internal.i.c(gVar);
            this.e.a0(gVar, i2);
        }
    }

    public final void i(int i, int i2, int i3, int i4) throws IOException {
        Level level = Level.FINE;
        Logger logger = f;
        if (logger.isLoggable(level)) {
            c.e.getClass();
            logger.fine(c.a(i, i2, i3, i4, false));
        }
        if (i2 > this.b) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.b + ": " + i2).toString());
        }
        if ((i & ((int) 2147483648L)) != 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "reserved bit set: ").toString());
        }
        byte[] bArr = wy1.d.a;
        x writeMedium = this.e;
        kotlin.jvm.internal.i.f(writeMedium, "$this$writeMedium");
        writeMedium.Q((i2 >>> 16) & 255);
        writeMedium.Q((i2 >>> 8) & 255);
        writeMedium.Q(i2 & 255);
        writeMedium.Q(i3 & 255);
        writeMedium.Q(i4 & 255);
        writeMedium.h(i & Integer.MAX_VALUE);
    }

    public final synchronized void k(int i, @NotNull ErrorCode errorCode, @NotNull byte[] bArr) throws IOException {
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        if (this.c) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        i(0, bArr.length + 8, 7, 0);
        this.e.h(i);
        this.e.h(errorCode.getHttpCode());
        if (bArr.length != 0) {
            this.e.D(bArr);
        }
        this.e.flush();
    }

    public final synchronized void n(int i, @NotNull ArrayList arrayList, boolean z) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        this.d.d(arrayList);
        long j = this.a.b;
        long jMin = Math.min(this.b, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        i(i, (int) jMin, 1, i2);
        this.e.a0(this.a, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.b, j2);
                j2 -= jMin2;
                i(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.e.a0(this.a, jMin2);
            }
        }
    }

    public final synchronized void r(int i, int i2, boolean z) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        i(0, 8, 6, z ? 1 : 0);
        this.e.h(i);
        this.e.h(i2);
        this.e.flush();
    }

    public final synchronized void s(int i, @NotNull ErrorCode errorCode) throws IOException {
        kotlin.jvm.internal.i.f(errorCode, "errorCode");
        if (this.c) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        i(i, 4, 3, 0);
        this.e.h(errorCode.getHttpCode());
        this.e.flush();
    }

    public final synchronized void y(@NotNull s settings) throws IOException {
        int i;
        try {
            kotlin.jvm.internal.i.f(settings, "settings");
            if (this.c) {
                throw new IOException("closed");
            }
            i(0, Integer.bitCount(settings.a) * 6, 4, 0);
            int i2 = 0;
            while (i2 < 10) {
                boolean z = true;
                if (((1 << i2) & settings.a) == 0) {
                    z = false;
                }
                if (z) {
                    if (i2 != 4) {
                        i = i2 != 7 ? i2 : 4;
                    } else {
                        i = 3;
                    }
                    x xVar = this.e;
                    if (xVar.b) {
                        throw new IllegalStateException("closed");
                    }
                    xVar.a.u0(i);
                    xVar.f();
                    this.e.h(settings.b[i2]);
                }
                i2++;
            }
            this.e.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void z(int i, long j) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        i(i, 4, 8, 0);
        this.e.h((int) j);
        this.e.flush();
    }
}
