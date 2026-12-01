package az1;

import aq0.a0;
import gz1.d0;
import gz1.e0;
import gz1.y;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class n implements Closeable {

    @NotNull
    public static final Logger d;
    public final b a;
    public final az1.b.a b;
    public final y c;

    public static final class a {
        public static int a(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException(androidx.emoji2.text.flatbuffer.d.a(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        }
    }

    static {
        Logger logger = Logger.getLogger(c.class.getName());
        kotlin.jvm.internal.i.e(logger, "Logger.getLogger(Http2::class.java.name)");
        d = logger;
    }

    public n(@NotNull y source) {
        kotlin.jvm.internal.i.f(source, "source");
        this.c = source;
        b bVar = new b(source);
        this.a = bVar;
        this.b = new az1.b.a(bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c.close();
    }

    /* JADX WARN: Code duplicated, block: B:149:0x025f  */
    /* JADX WARN: Code duplicated, block: B:157:0x0296  */
    /* JADX WARN: Code duplicated, block: B:159:0x029a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x010e  */
    public final boolean f(boolean z, @NotNull d.c cVar) throws IOException {
        d dVar;
        o oVarN;
        ByteString byteStringR;
        y yVar = this.c;
        try {
            yVar.C(9L);
            int iS = wy1.d.s(yVar);
            if (iS > 16384) {
                throw new IOException(androidx.appcompat.view.menu.c.a(iS, "FRAME_SIZE_ERROR: "));
            }
            int iN = yVar.n() & 255;
            byte bN = yVar.n();
            int i = bN & 255;
            int iZ = yVar.z();
            int i2 = iZ & Integer.MAX_VALUE;
            Level level = Level.FINE;
            Logger logger = d;
            if (logger.isLoggable(level)) {
                c.e.getClass();
                logger.fine(c.a(i2, iS, iN, i, true));
            }
            if (z && iN != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                c.e.getClass();
                String[] strArr = c.b;
                sb.append(iN < strArr.length ? strArr[iN] : wy1.d.h("0x%02x", Integer.valueOf(iN)));
                throw new IOException(sb.toString());
            }
            ErrorCode errorCode = null;
            switch (iN) {
                case 0:
                    if (i2 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
                    }
                    boolean z2 = (bN & 1) != 0;
                    if ((bN & 32) != 0) {
                        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
                    }
                    int iN2 = (bN & 8) != 0 ? yVar.n() & 255 : 0;
                    cVar.a(z2, i2, yVar, a.a(iS, i, iN2));
                    yVar.E(iN2);
                    return true;
                case 1:
                    if (i2 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
                    }
                    boolean z3 = (bN & 1) != 0;
                    int iN3 = (bN & 8) != 0 ? yVar.n() & 255 : 0;
                    if ((bN & 32) != 0) {
                        i(cVar, i2);
                        iS -= 5;
                    }
                    cVar.c(i2, h(a.a(iS, i, iN3), iN3, i, i2), z3);
                    return true;
                case 2:
                    if (iS != 5) {
                        throw new IOException(androidx.core.os.l.c(iS, "TYPE_PRIORITY length: ", " != 5"));
                    }
                    if (i2 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    i(cVar, i2);
                    return true;
                case 3:
                    if (iS != 4) {
                        throw new IOException(androidx.core.os.l.c(iS, "TYPE_RST_STREAM length: ", " != 4"));
                    }
                    if (i2 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iZ2 = yVar.z();
                    ErrorCode.INSTANCE.getClass();
                    for (ErrorCode errorCode2 : ErrorCode.values()) {
                        if (errorCode2.getHttpCode() == iZ2) {
                            errorCode = errorCode2;
                            if (errorCode != null) {
                                throw new IOException(androidx.appcompat.view.menu.c.a(iZ2, "TYPE_RST_STREAM unexpected error code: "));
                            }
                            dVar = d.this;
                            dVar.getClass();
                            if (i2 != 0 || (iZ & 1) != 0) {
                                oVarN = dVar.n(i2);
                                if (oVarN != null) {
                                    oVarN.k(errorCode);
                                }
                                return true;
                            }
                            dVar.i.c(new k(dVar.c + '[' + i2 + "] onReset", dVar, i2, errorCode), 0L);
                            return true;
                        }
                    }
                    if (errorCode != null) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iZ2, "TYPE_RST_STREAM unexpected error code: "));
                    }
                    dVar = d.this;
                    dVar.getClass();
                    if (i2 != 0) {
                    }
                    oVarN = dVar.n(i2);
                    if (oVarN != null) {
                        oVarN.k(errorCode);
                    }
                    return true;
                case 4:
                    if (i2 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bN & 1) != 0) {
                        if (iS != 0) {
                            throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                        }
                        return true;
                    }
                    if (iS % 6 != 0) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iS, "TYPE_SETTINGS length % 6 != 0: "));
                    }
                    s sVar = new s();
                    kotlin.ranges.c cVarD = kotlin.ranges.h.d(kotlin.ranges.h.e(0, iS), 6);
                    int first = cVarD.getFirst();
                    int last = cVarD.getLast();
                    int step = cVarD.getStep();
                    if (step < 0 ? first >= last : first <= last) {
                        while (true) {
                            short sA = yVar.A();
                            byte[] bArr = wy1.d.a;
                            int i3 = sA & 65535;
                            int iZ3 = yVar.z();
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    i3 = 4;
                                } else if (i3 == 4) {
                                    if (iZ3 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i3 = 7;
                                } else if (i3 == 5 && (iZ3 < 16384 || iZ3 > 16777215)) {
                                    throw new IOException(androidx.appcompat.view.menu.c.a(iZ3, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
                                }
                            } else if (iZ3 != 0 && iZ3 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            sVar.c(i3, iZ3);
                            if (first != last) {
                                first += step;
                            }
                        }
                    }
                    d dVar2 = d.this;
                    dVar2.h.c(new g(a0.b(new StringBuilder(), dVar2.c, " applyAndAckSettings"), cVar, sVar), 0L);
                    return true;
                case 5:
                    if (i2 == 0) {
                        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
                    }
                    int iN4 = (bN & 8) != 0 ? yVar.n() & 255 : 0;
                    cVar.e(yVar.z() & Integer.MAX_VALUE, h(a.a(iS - 4, i, iN4), iN4, i, i2));
                    return true;
                case 6:
                    if (iS != 8) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iS, "TYPE_PING length != 8: "));
                    }
                    if (i2 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    cVar.d(yVar.z(), yVar.z(), (bN & 1) != 0);
                    return true;
                case 7:
                    if (iS < 8) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iS, "TYPE_GOAWAY length < 8: "));
                    }
                    if (i2 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int iZ4 = yVar.z();
                    int iZ5 = yVar.z();
                    int i4 = iS - 8;
                    ErrorCode.INSTANCE.getClass();
                    for (ErrorCode errorCode3 : ErrorCode.values()) {
                        if (errorCode3.getHttpCode() == iZ5) {
                            errorCode = errorCode3;
                            if (errorCode != null) {
                                throw new IOException(androidx.appcompat.view.menu.c.a(iZ5, "TYPE_GOAWAY unexpected error code: "));
                            }
                            byteStringR = ByteString.EMPTY;
                            if (i4 > 0) {
                                byteStringR = yVar.r(i4);
                            }
                            cVar.b(iZ4, errorCode, byteStringR);
                            return true;
                        }
                    }
                    if (errorCode != null) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iZ5, "TYPE_GOAWAY unexpected error code: "));
                    }
                    byteStringR = ByteString.EMPTY;
                    if (i4 > 0) {
                        byteStringR = yVar.r(i4);
                    }
                    cVar.b(iZ4, errorCode, byteStringR);
                    return true;
                case 8:
                    if (iS != 4) {
                        throw new IOException(androidx.appcompat.view.menu.c.a(iS, "TYPE_WINDOW_UPDATE length !=4: "));
                    }
                    long jZ = ((long) yVar.z()) & 2147483647L;
                    if (jZ == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i2 == 0) {
                        synchronized (d.this) {
                            d dVar3 = d.this;
                            dVar3.u += jZ;
                            dVar3.notifyAll();
                            kotlin.l lVar = kotlin.l.a;
                        }
                        return true;
                    }
                    o oVarI = d.this.i(i2);
                    if (oVarI != null) {
                        synchronized (oVarI) {
                            oVarI.d += jZ;
                            if (jZ > 0) {
                                oVarI.notifyAll();
                            }
                            kotlin.l lVar2 = kotlin.l.a;
                        }
                        return true;
                    }
                    return true;
                default:
                    yVar.E(iS);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final List<az1.a> h(int i, int i2, int i3, int i4) throws IOException {
        b bVar = this.a;
        bVar.d = i;
        bVar.a = i;
        bVar.e = i2;
        bVar.b = i3;
        bVar.c = i4;
        while (true) {
            az1.b.a aVar = this.b;
            y yVar = aVar.b;
            boolean zF = yVar.f();
            ArrayList arrayList = aVar.a;
            if (zF) {
                List<az1.a> listI0 = kotlin.collections.y.i0(arrayList);
                arrayList.clear();
                return listI0;
            }
            byte bN = yVar.n();
            byte[] bArr = wy1.d.a;
            int i5 = bN & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((bN & 128) == 128) {
                int iE = aVar.e(i5, 127);
                int i6 = iE - 1;
                if (i6 >= 0) {
                    az1.a[] aVarArr = az1.b.a;
                    if (i6 <= aVarArr.length - 1) {
                        arrayList.add(aVarArr[i6]);
                    }
                }
                int length = aVar.d + 1 + (i6 - az1.b.a.length);
                if (length >= 0) {
                    az1.a[] aVarArr2 = aVar.c;
                    if (length < aVarArr2.length) {
                        az1.a aVar2 = aVarArr2[length];
                        kotlin.jvm.internal.i.c(aVar2);
                        arrayList.add(aVar2);
                    }
                }
                throw new IOException(androidx.appcompat.view.menu.c.a(iE, "Header index too large "));
            }
            if (i5 == 64) {
                az1.a[] aVarArr3 = az1.b.a;
                ByteString byteStringD = aVar.d();
                az1.b.a(byteStringD);
                aVar.c(new az1.a(byteStringD, aVar.d()));
            } else if ((bN & 64) == 64) {
                aVar.c(new az1.a(aVar.b(aVar.e(i5, 63) - 1), aVar.d()));
            } else if ((bN & 32) == 32) {
                int iE2 = aVar.e(i5, 31);
                aVar.g = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + aVar.g);
                }
                int i7 = aVar.f;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        az1.a[] aVarArr4 = aVar.c;
                        kotlin.collections.l.g(aVarArr4, null, 0, aVarArr4.length);
                        aVar.d = aVar.c.length - 1;
                        aVar.e = 0;
                        aVar.f = 0;
                    } else {
                        aVar.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                az1.a[] aVarArr5 = az1.b.a;
                ByteString byteStringD2 = aVar.d();
                az1.b.a(byteStringD2);
                arrayList.add(new az1.a(byteStringD2, aVar.d()));
            } else {
                arrayList.add(new az1.a(aVar.b(aVar.e(i5, 15) - 1), aVar.d()));
            }
        }
    }

    public final void i(d.c cVar, int i) throws IOException {
        y yVar = this.c;
        yVar.z();
        yVar.n();
        byte[] bArr = wy1.d.a;
    }

    public static final class b implements d0 {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public final y f;

        public b(@NotNull y source) {
            kotlin.jvm.internal.i.f(source, "source");
            this.f = source;
        }

        @Override // gz1.d0
        @NotNull
        public final e0 d() {
            return this.f.c.d();
        }

        @Override // gz1.d0
        public final long v(@NotNull gz1.g sink, long j) throws IOException {
            int i;
            int iZ;
            kotlin.jvm.internal.i.f(sink, "sink");
            do {
                int i2 = this.d;
                y yVar = this.f;
                if (i2 == 0) {
                    yVar.E(this.e);
                    this.e = 0;
                    if ((this.b & 4) == 0) {
                        i = this.c;
                        int iS = wy1.d.s(yVar);
                        this.d = iS;
                        this.a = iS;
                        int iN = yVar.n() & 255;
                        this.b = yVar.n() & 255;
                        Logger logger = n.d;
                        if (logger.isLoggable(Level.FINE)) {
                            c cVar = c.e;
                            int i3 = this.c;
                            int i4 = this.a;
                            int i5 = this.b;
                            cVar.getClass();
                            logger.fine(c.a(i3, i4, iN, i5, true));
                        }
                        iZ = yVar.z() & Integer.MAX_VALUE;
                        this.c = iZ;
                        if (iN != 9) {
                            throw new IOException(iN + " != TYPE_CONTINUATION");
                        }
                    }
                } else {
                    long jV = yVar.v(sink, Math.min(j, i2));
                    if (jV != -1) {
                        this.d -= (int) jV;
                        return jV;
                    }
                }
                return -1L;
            } while (iZ == i);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
        }
    }
}
