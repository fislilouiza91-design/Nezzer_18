package hz1;

import gz1.g;
import gz1.u;
import gz1.z;
import java.io.EOFException;
import kotlin.jvm.internal.i;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @NotNull
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(d.b);
        i.e(bytes, "(this as java.lang.String).getBytes(charset)");
        a = bytes;
    }

    @NotNull
    public static final String a(@NotNull g readUtf8Line, long j) throws EOFException {
        i.f(readUtf8Line, "$this$readUtf8Line");
        if (j > 0) {
            long j2 = j - 1;
            if (readUtf8Line.A(j2) == ((byte) 13)) {
                String strH0 = readUtf8Line.h0(j2, d.b);
                readUtf8Line.l0(2L);
                return strH0;
            }
        }
        String strH1 = readUtf8Line.h0(j, d.b);
        readUtf8Line.l0(1L);
        return strH1;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a7 A[LOOP:0: B:5:0x001d->B:44:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a6 A[SYNTHETIC] */
    public static final int b(@NotNull g selectPrefix, @NotNull u options, boolean z) {
        int i;
        byte[] bArr;
        int i2;
        int i3;
        z zVar;
        byte[] bArr2;
        int i4;
        i.f(selectPrefix, "$this$selectPrefix");
        i.f(options, "options");
        z zVar2 = selectPrefix.a;
        if (zVar2 == null) {
            return z ? -2 : -1;
        }
        int i5 = zVar2.b;
        int i6 = zVar2.c;
        byte[] bArr3 = zVar2.a;
        z zVar3 = zVar2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int[] iArr = options.b;
            int i10 = iArr[i7];
            int i11 = i7 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (zVar3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr3[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            zVar3 = zVar3.f;
                            i.c(zVar3);
                            i3 = zVar3.b;
                            i2 = zVar3.c;
                            bArr = zVar3.a;
                            if (zVar3 == zVar2) {
                                zVar3 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        byte[] bArr4 = bArr;
                        i7 = -i;
                        i5 = i3;
                        i6 = i2;
                        bArr3 = bArr4;
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            int i16 = (i10 * (-1)) + i11;
            while (true) {
                int i17 = i5 + 1;
                int i18 = i11 + 1;
                if ((bArr3[i5] & 255) == iArr[i11]) {
                    boolean z2 = i18 == i16;
                    if (i17 == i6) {
                        i.c(zVar3);
                        z zVar4 = zVar3.f;
                        i.c(zVar4);
                        i4 = zVar4.b;
                        int i19 = zVar4.c;
                        bArr2 = zVar4.a;
                        if (zVar4 != zVar2) {
                            zVar = zVar4;
                            i6 = i19;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            i6 = i19;
                            zVar = null;
                        }
                    } else {
                        zVar = zVar3;
                        bArr2 = bArr3;
                        i4 = i17;
                    }
                    if (z2) {
                        i = iArr[i18];
                        int i20 = i4;
                        i2 = i6;
                        i3 = i20;
                        byte[] bArr5 = bArr2;
                        zVar3 = zVar;
                        bArr = bArr5;
                        break;
                    }
                    i5 = i4;
                    bArr3 = bArr2;
                    zVar3 = zVar;
                    i11 = i18;
                }
                return i8;
            }
            if (i >= 0) {
                return i;
            }
            byte[] bArr6 = bArr;
            i7 = -i;
            i5 = i3;
            i6 = i2;
            bArr3 = bArr6;
        }
        if (z) {
            return -2;
        }
        return i8;
    }
}
