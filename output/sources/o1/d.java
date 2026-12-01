package o1;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.monitor.impl.data.fps.ScrollFrameCollector;
import com.uc.crashsdk.export.CrashStatKey;
import com.uc.crashsdk.export.ExitType;
import java.util.ArrayList;
import q0.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f63599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f63600b;

        public static void a(Path path, float f12, float f13, float f14, float f15, float f16, float f17, float f18, boolean z12, boolean z13) {
            double d12;
            double d13;
            double radians = Math.toRadians(f18);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d14 = f12;
            double d15 = f13;
            double d16 = f16;
            double d17 = ((d15 * dSin) + (d14 * dCos)) / d16;
            double d18 = f17;
            double d19 = ((d15 * dCos) + (((double) (-f12)) * dSin)) / d18;
            double d22 = f15;
            double d23 = ((d22 * dSin) + (((double) f14) * dCos)) / d16;
            double d24 = ((d22 * dCos) + (((double) (-f14)) * dSin)) / d18;
            double d25 = d17 - d23;
            double d26 = d19 - d24;
            double d27 = (d17 + d23) / 2.0d;
            double d28 = (d19 + d24) / 2.0d;
            double d29 = (d26 * d26) + (d25 * d25);
            if (d29 == 0.0d) {
                return;
            }
            double d32 = (1.0d / d29) - 0.25d;
            if (d32 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d29) / 1.99999d);
                a(path, f12, f13, f14, f15, f16 * fSqrt, fSqrt * f17, f18, z12, z13);
                return;
            }
            double dSqrt = Math.sqrt(d32);
            double d33 = d25 * dSqrt;
            double d34 = dSqrt * d26;
            if (z12 == z13) {
                d12 = d27 - d34;
                d13 = d28 + d33;
            } else {
                d12 = d27 + d34;
                d13 = d28 - d33;
            }
            double dAtan2 = Math.atan2(d19 - d13, d17 - d12);
            double dAtan3 = Math.atan2(d24 - d13, d23 - d12) - dAtan2;
            if (z13 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d35 = d12 * d16;
            double d36 = d13 * d18;
            double d37 = (d35 * dCos) - (d36 * dSin);
            double d38 = (d36 * dCos) + (d35 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d39 = d15;
            double d42 = -d16;
            double d43 = d42 * dCos2;
            double d44 = d18 * dSin2;
            double d45 = (d43 * dSin3) - (d44 * dCos3);
            double d46 = d42 * dSin2;
            double d47 = d18 * dCos2;
            double d48 = (dCos3 * d47) + (dSin3 * d46);
            double d49 = dAtan3 / ((double) iCeil);
            double d52 = dAtan2;
            int i12 = 0;
            while (i12 < iCeil) {
                double d53 = d52 + d49;
                double dSin4 = Math.sin(d53);
                double dCos4 = Math.cos(d53);
                double d54 = d49;
                double d55 = (((d16 * dCos2) * dCos4) + d37) - (d44 * dSin4);
                int i13 = iCeil;
                double d56 = d46;
                double d57 = (d47 * dSin4) + (d16 * dSin2 * dCos4) + d38;
                double d58 = (d43 * dSin4) - (d44 * dCos4);
                double d59 = (dCos4 * d47) + (dSin4 * d56);
                double d62 = d53 - d52;
                double dTan = Math.tan(d62 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d62)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d45 * dSqrt2) + d14), (float) ((d48 * dSqrt2) + d39), (float) (d55 - (dSqrt2 * d58)), (float) (d57 - (dSqrt2 * d59)), (float) d55, (float) d57);
                i12++;
                d14 = d55;
                d39 = d57;
                d37 = d37;
                d52 = d53;
                dCos2 = dCos2;
                d48 = d59;
                d45 = d58;
                d49 = d54;
                iCeil = i13;
                d46 = d56;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i12;
            int i13;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f22;
            float f23;
            float f24;
            float[] fArr = new float[6];
            char c12 = 0;
            char c13 = 'm';
            int i14 = 0;
            while (i14 < aVarArr.length) {
                a aVar = aVarArr[i14];
                char c14 = aVar.f63599a;
                float[] fArr2 = aVar.f63600b;
                float f25 = fArr[c12];
                float f26 = fArr[1];
                float f27 = fArr[2];
                float f28 = fArr[3];
                float f29 = fArr[4];
                float f32 = fArr[5];
                switch (c14) {
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                        i12 = 7;
                        break;
                    case 'C':
                    case GetShortUrlCallback.OTHER_ERROR /* 99 */:
                        i12 = 6;
                        break;
                    case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    case 'V':
                    case 'h':
                    case 'v':
                        i12 = 1;
                        break;
                    case EventCenter.EVENT_CPU_LOAD /* 81 */:
                    case ScrollFrameCollector.MOVIE_JANK_FRAME_TIME /* 83 */:
                    case 'q':
                    case 's':
                        i12 = 4;
                        break;
                    case EventCenter.EVENT_POWER_CONNECTED /* 90 */:
                    case 'z':
                        path.close();
                        path.moveTo(f29, f32);
                        f25 = f29;
                        f27 = f25;
                        f26 = f32;
                        f28 = f26;
                    default:
                        i12 = 2;
                        break;
                }
                float f33 = f26;
                float f34 = f29;
                float f35 = f32;
                float f36 = f25;
                int i15 = 0;
                while (i15 < fArr2.length) {
                    if (c14 == 'A') {
                        i13 = i15;
                        fArr2 = fArr2;
                        float f37 = f33;
                        c14 = c14;
                        int i16 = i13 + 5;
                        int i17 = i13 + 6;
                        a(path, f36, f37, fArr2[i16], fArr2[i17], fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
                        f27 = fArr2[i16];
                        f36 = f27;
                        f12 = fArr2[i17];
                        f28 = f12;
                    } else if (c14 == 'C') {
                        i13 = i15;
                        c14 = c14;
                        fArr2 = fArr2;
                        int i18 = i13 + 2;
                        int i19 = i13 + 3;
                        int i22 = i13 + 4;
                        int i23 = i13 + 5;
                        path.cubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i18], fArr2[i19], fArr2[i22], fArr2[i23]);
                        float f38 = fArr2[i22];
                        float f39 = fArr2[i23];
                        f36 = f38;
                        f27 = fArr2[i18];
                        f28 = fArr2[i19];
                        f12 = f39;
                    } else if (c14 != 'H') {
                        if (c14 == 'Q') {
                            i13 = i15;
                            fArr2 = fArr2;
                            int i24 = i13 + 1;
                            int i25 = i13 + 2;
                            int i26 = i13 + 3;
                            path.quadTo(fArr2[i13], fArr2[i24], fArr2[i25], fArr2[i26]);
                            f13 = fArr2[i13];
                            f28 = fArr2[i24];
                            f36 = fArr2[i25];
                            f12 = fArr2[i26];
                        } else if (c14 == 'V') {
                            i13 = i15;
                            c14 = c14;
                            fArr2 = fArr2;
                            path.lineTo(f36, fArr2[i13]);
                            f12 = fArr2[i13];
                        } else if (c14 != 'a') {
                            if (c14 == 'c') {
                                i13 = i15;
                                int i27 = i13 + 2;
                                int i28 = i13 + 3;
                                int i29 = i13 + 4;
                                int i32 = i13 + 5;
                                path.rCubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i32]);
                                float f40 = fArr2[i27] + f36;
                                float f42 = f33 + fArr2[i28];
                                f36 += fArr2[i29];
                                f33 += fArr2[i32];
                                f27 = f40;
                                f28 = f42;
                            } else if (c14 != 'h') {
                                if (c14 != 'q') {
                                    if (c14 != 'v') {
                                        if (c14 == 'L') {
                                            i13 = i15;
                                            int i33 = i13 + 1;
                                            path.lineTo(fArr2[i13], fArr2[i33]);
                                            f18 = fArr2[i13];
                                            f12 = fArr2[i33];
                                        } else if (c14 == 'M') {
                                            i13 = i15;
                                            f18 = fArr2[i13];
                                            f12 = fArr2[i13 + 1];
                                            if (i13 > 0) {
                                                path.lineTo(f18, f12);
                                            } else {
                                                path.moveTo(f18, f12);
                                                f36 = f18;
                                                f34 = f36;
                                                f35 = f12;
                                            }
                                            c14 = c14;
                                            fArr2 = fArr2;
                                        } else if (c14 == 'S') {
                                            i13 = i15;
                                            if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                f36 = (f36 * 2.0f) - f27;
                                                f33 = (f33 * 2.0f) - f28;
                                            }
                                            float f43 = f36;
                                            int i34 = i13 + 1;
                                            int i35 = i13 + 2;
                                            int i36 = i13 + 3;
                                            path.cubicTo(f43, f33, fArr2[i13], fArr2[i34], fArr2[i35], fArr2[i36]);
                                            f13 = fArr2[i13];
                                            f28 = fArr2[i34];
                                            f36 = fArr2[i35];
                                            f12 = fArr2[i36];
                                            fArr2 = fArr2;
                                        } else if (c14 != 'T') {
                                            if (c14 == 'l') {
                                                i13 = i15;
                                                int i37 = i13 + 1;
                                                path.rLineTo(fArr2[i13], fArr2[i37]);
                                                f36 += fArr2[i13];
                                                f17 = fArr2[i37];
                                            } else if (c14 == 'm') {
                                                i13 = i15;
                                                float f44 = fArr2[i13];
                                                f36 += f44;
                                                float f45 = fArr2[i13 + 1];
                                                f33 += f45;
                                                if (i13 > 0) {
                                                    path.rLineTo(f44, f45);
                                                } else {
                                                    path.rMoveTo(f44, f45);
                                                    f34 = f36;
                                                    f12 = f33;
                                                    f35 = f12;
                                                }
                                            } else if (c14 == 's') {
                                                if (c13 == 'c' || c13 == 's' || c13 == 'C' || c13 == 'S') {
                                                    f19 = f33 - f28;
                                                    f22 = f36 - f27;
                                                } else {
                                                    f22 = 0.0f;
                                                    f19 = 0.0f;
                                                }
                                                int i38 = i15 + 1;
                                                int i39 = i15 + 2;
                                                int i42 = i15 + 3;
                                                i13 = i15;
                                                path.rCubicTo(f22, f19, fArr2[i15], fArr2[i38], fArr2[i39], fArr2[i42]);
                                                f14 = fArr2[i13] + f36;
                                                f15 = f33 + fArr2[i38];
                                                f36 += fArr2[i39];
                                                f16 = fArr2[i42];
                                            } else if (c14 != 't') {
                                                i13 = i15;
                                            } else {
                                                if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                    f23 = f36 - f27;
                                                    f24 = f33 - f28;
                                                } else {
                                                    f24 = 0.0f;
                                                    f23 = 0.0f;
                                                }
                                                int i43 = i15 + 1;
                                                path.rQuadTo(f23, f24, fArr2[i15], fArr2[i43]);
                                                float f46 = f23 + f36;
                                                float f47 = f33 + f24;
                                                f36 += fArr2[i15];
                                                f33 += fArr2[i43];
                                                f28 = f47;
                                                i13 = i15;
                                                f27 = f46;
                                            }
                                            c14 = c14;
                                        } else {
                                            i13 = i15;
                                            if (c13 == 'q' || c13 == 't' || c13 == 'Q' || c13 == 'T') {
                                                f36 = (f36 * 2.0f) - f27;
                                                f33 = (f33 * 2.0f) - f28;
                                            }
                                            float f48 = f33;
                                            int i44 = i13 + 1;
                                            path.quadTo(f36, f48, fArr2[i13], fArr2[i44]);
                                            f28 = f48;
                                            c14 = c14;
                                            fArr2 = fArr2;
                                            f27 = f36;
                                            f36 = fArr2[i13];
                                            f12 = fArr2[i44];
                                        }
                                        f36 = f18;
                                        c14 = c14;
                                        fArr2 = fArr2;
                                    } else {
                                        i13 = i15;
                                        path.rLineTo(0.0f, fArr2[i13]);
                                        f17 = fArr2[i13];
                                    }
                                    f33 += f17;
                                } else {
                                    i13 = i15;
                                    int i45 = i13 + 1;
                                    int i46 = i13 + 2;
                                    int i47 = i13 + 3;
                                    path.rQuadTo(fArr2[i13], fArr2[i45], fArr2[i46], fArr2[i47]);
                                    f14 = fArr2[i13] + f36;
                                    f15 = f33 + fArr2[i45];
                                    f36 += fArr2[i46];
                                    f16 = fArr2[i47];
                                }
                                f33 += f16;
                                f27 = f14;
                                f28 = f15;
                            } else {
                                i13 = i15;
                                path.rLineTo(fArr2[i13], 0.0f);
                                f36 += fArr2[i13];
                            }
                            f12 = f33;
                            c14 = c14;
                        } else {
                            i13 = i15;
                            int i48 = i13 + 5;
                            float f49 = fArr2[i48] + f36;
                            int i49 = i13 + 6;
                            float f51 = fArr2[i49] + f33;
                            fArr2 = fArr2;
                            float f52 = f36;
                            float f53 = f33;
                            c14 = c14;
                            a(path, f52, f53, f49, f51, fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != 0.0f, fArr2[i13 + 4] != 0.0f);
                            f36 = f52 + fArr2[i48];
                            f12 = fArr2[i49] + f53;
                            f28 = f12;
                            f27 = f36;
                        }
                        f27 = f13;
                    } else {
                        i13 = i15;
                        fArr2 = fArr2;
                        f12 = f33;
                        c14 = c14;
                        path.lineTo(fArr2[i13], f12);
                        f36 = fArr2[i13];
                    }
                    c13 = c14;
                    c14 = c13;
                    fArr2 = fArr2;
                    f33 = f12;
                    i15 = i13 + i12;
                    path = path;
                }
                fArr[0] = f36;
                fArr[1] = f33;
                fArr[2] = f27;
                fArr[3] = f28;
                fArr[4] = f34;
                fArr[5] = f35;
                c13 = aVarArr[i14].f63599a;
                i14++;
                c12 = 0;
            }
        }
    }

    public static boolean a(@Nullable a[] aVarArr, @Nullable a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            a aVar = aVarArr[i12];
            char c12 = aVar.f63599a;
            a aVar2 = aVarArr2[i12];
            if (c12 != aVar2.f63599a || aVar.f63600b.length != aVar2.f63600b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i12, length);
        float[] fArr2 = new float[i12];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[Catch: NumberFormatException -> 0x00b1, TryCatch #0 {NumberFormatException -> 0x00b1, blocks: (B:26:0x005b, B:29:0x006f, B:31:0x0075, B:35:0x0081, B:48:0x009d, B:50:0x00a3, B:56:0x00b8, B:57:0x00bb), top: B:71:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e2 A[SYNTHETIC] */
    public static a[] c(String str) {
        String strTrim;
        int i12;
        float[] fArrB;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        int i14 = 1;
        int i15 = 0;
        while (i14 < str.length()) {
            while (i14 < str.length()) {
                char cCharAt = str.charAt(i14);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i15, i14).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i13) != 'z' || strTrim.charAt(i13) == 'Z') {
                                i12 = 0;
                                fArrB = new float[0];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i16 = 1;
                                    int i17 = 0;
                                    while (i16 < length) {
                                        boolean z12 = false;
                                        boolean z13 = false;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        for (int i18 = i16; i18 < strTrim.length(); i18++) {
                                            char cCharAt2 = strTrim.charAt(i18);
                                            if (cCharAt2 == ' ') {
                                                z12 = false;
                                                z14 = true;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        z12 = false;
                                                        z14 = true;
                                                        break;
                                                    case CrashStatKey.ANR_FAKE_BG_TIMES /* 45 */:
                                                        if (i18 == i16 || z12) {
                                                            z12 = false;
                                                        } else {
                                                            z12 = false;
                                                            z14 = true;
                                                            z15 = true;
                                                        }
                                                        break;
                                                    case CrashStatKey.UNEXP_CRASH_JAVA_TIMES /* 46 */:
                                                        if (z13) {
                                                            z12 = false;
                                                            z14 = true;
                                                            z15 = true;
                                                        } else {
                                                            z12 = false;
                                                            z13 = true;
                                                        }
                                                        break;
                                                    default:
                                                        z12 = false;
                                                        break;
                                                }
                                            } else {
                                                z12 = true;
                                            }
                                            if (z14) {
                                                if (i16 < i18) {
                                                    fArr[i17] = Float.parseFloat(strTrim.substring(i16, i18));
                                                    i17++;
                                                }
                                                if (z15) {
                                                    i16 = i18;
                                                } else {
                                                    i16 = i18 + 1;
                                                }
                                            }
                                        }
                                        if (i16 < i18) {
                                            fArr[i17] = Float.parseFloat(strTrim.substring(i16, i18));
                                            i17++;
                                        }
                                        if (z15) {
                                            i16 = i18;
                                        } else {
                                            i16 = i18 + 1;
                                        }
                                    }
                                    fArrB = b(fArr, i17);
                                    i12 = 0;
                                } catch (NumberFormatException e12) {
                                    throw new RuntimeException(android.taobao.windvane.extra.uc.i.b("error in parsing \"", strTrim, "\""), e12);
                                }
                            }
                            char cCharAt3 = strTrim.charAt(i12);
                            a aVar = new a();
                            aVar.f63599a = cCharAt3;
                            aVar.f63600b = fArrB;
                            arrayList.add(aVar);
                        }
                        i15 = i14;
                        i13 = 0;
                        i14++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i14++;
            }
            strTrim = str.substring(i15, i14).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i13) != 'z') {
                    i12 = 0;
                    fArrB = new float[0];
                } else {
                    i12 = 0;
                    fArrB = new float[0];
                }
                char cCharAt4 = strTrim.charAt(i12);
                a aVar2 = new a();
                aVar2.f63599a = cCharAt4;
                aVar2.f63600b = fArrB;
                arrayList.add(aVar2);
            }
            i15 = i14;
            i13 = 0;
            i14++;
        }
        if (i14 - i15 == 1 && i15 < str.length()) {
            char cCharAt5 = str.charAt(i15);
            a aVar3 = new a();
            aVar3.f63599a = cCharAt5;
            aVar3.f63600b = new float[0];
            arrayList.add(aVar3);
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] aVarArrC = c(str);
        if (aVarArrC == null) {
            return null;
        }
        try {
            a.b(aVarArrC, path);
            return path;
        } catch (RuntimeException e12) {
            throw new RuntimeException(android.taobao.windvane.embed.a.c("Error in parsing ", str), e12);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i12 = 0; i12 < aVarArr.length; i12++) {
            a aVar = aVarArr[i12];
            a aVar2 = new a();
            aVar2.f63599a = aVar.f63599a;
            float[] fArr = aVar.f63600b;
            aVar2.f63600b = b(fArr, fArr.length);
            aVarArr2[i12] = aVar2;
        }
        return aVarArr2;
    }
}
