package o1;

import android.graphics.Path;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import q0.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f14920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f14921b;

        public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z10, boolean z11) {
            double d10;
            double d11;
            double radians = Math.toRadians(f16);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d12 = f10;
            double d13 = f11;
            double d14 = f14;
            double d15 = ((d13 * dSin) + (d12 * dCos)) / d14;
            double d16 = f15;
            double d17 = ((d13 * dCos) + (((double) (-f10)) * dSin)) / d16;
            double d18 = f13;
            double d19 = ((d18 * dSin) + (((double) f12) * dCos)) / d14;
            double d20 = ((d18 * dCos) + (((double) (-f12)) * dSin)) / d16;
            double d21 = d15 - d19;
            double d22 = d17 - d20;
            double d23 = (d15 + d19) / 2.0d;
            double d24 = (d17 + d20) / 2.0d;
            double d25 = (d22 * d22) + (d21 * d21);
            if (d25 == 0.0d) {
                return;
            }
            double d26 = (1.0d / d25) - 0.25d;
            if (d26 < 0.0d) {
                float fSqrt = (float) (Math.sqrt(d25) / 1.99999d);
                a(path, f10, f11, f12, f13, f14 * fSqrt, fSqrt * f15, f16, z10, z11);
                return;
            }
            double dSqrt = Math.sqrt(d26);
            double d27 = d21 * dSqrt;
            double d28 = dSqrt * d22;
            if (z10 == z11) {
                d10 = d23 - d28;
                d11 = d24 + d27;
            } else {
                d10 = d23 + d28;
                d11 = d24 - d27;
            }
            double dAtan2 = Math.atan2(d17 - d11, d15 - d10);
            double dAtan3 = Math.atan2(d20 - d11, d19 - d10) - dAtan2;
            if (z11 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d29 = d10 * d14;
            double d30 = d11 * d16;
            double d31 = (d29 * dCos) - (d30 * dSin);
            double d32 = (d30 * dCos) + (d29 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d33 = d13;
            double d34 = -d14;
            double d35 = d34 * dCos2;
            double d36 = d16 * dSin2;
            double d37 = (d35 * dSin3) - (d36 * dCos3);
            double d38 = d34 * dSin2;
            double d39 = d16 * dCos2;
            double d40 = (dCos3 * d39) + (dSin3 * d38);
            double d41 = dAtan3 / ((double) iCeil);
            double d42 = dAtan2;
            int i10 = 0;
            while (i10 < iCeil) {
                double d43 = d42 + d41;
                double dSin4 = Math.sin(d43);
                double dCos4 = Math.cos(d43);
                double d44 = d41;
                double d45 = (((d14 * dCos2) * dCos4) + d31) - (d36 * dSin4);
                int i11 = iCeil;
                double d46 = d38;
                double d47 = (d39 * dSin4) + (d14 * dSin2 * dCos4) + d32;
                double d48 = (d35 * dSin4) - (d36 * dCos4);
                double d49 = (dCos4 * d39) + (dSin4 * d46);
                double d50 = d43 - d42;
                double dTan = Math.tan(d50 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d50)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d37 * dSqrt2) + d12), (float) ((d40 * dSqrt2) + d33), (float) (d45 - (dSqrt2 * d48)), (float) (d47 - (dSqrt2 * d49)), (float) d45, (float) d47);
                i10++;
                d12 = d45;
                d33 = d47;
                d31 = d31;
                d42 = d43;
                dCos2 = dCos2;
                d40 = d49;
                d37 = d48;
                d41 = d44;
                iCeil = i11;
                d38 = d46;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i10;
            int i11;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float[] fArr = new float[6];
            char c10 = 0;
            char c11 = 'm';
            int i12 = 0;
            while (i12 < aVarArr.length) {
                a aVar = aVarArr[i12];
                char c12 = aVar.f14920a;
                float[] fArr2 = aVar.f14921b;
                float f21 = fArr[c10];
                float f22 = fArr[1];
                float f23 = fArr[2];
                float f24 = fArr[3];
                float f25 = fArr[4];
                float f26 = fArr[5];
                switch (c12) {
                    case 'A':
                    case 'a':
                        i10 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i10 = 6;
                        break;
                    case r.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    case 'V':
                    case 'h':
                    case 'v':
                        i10 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        i10 = 4;
                        break;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(f25, f26);
                        f21 = f25;
                        f23 = f21;
                        f22 = f26;
                        f24 = f22;
                    default:
                        i10 = 2;
                        break;
                }
                float f27 = f22;
                float f28 = f25;
                float f29 = f26;
                float f30 = f21;
                int i13 = 0;
                while (i13 < fArr2.length) {
                    if (c12 == 'A') {
                        i11 = i13;
                        fArr2 = fArr2;
                        float f31 = f27;
                        c12 = c12;
                        int i14 = i11 + 5;
                        int i15 = i11 + 6;
                        a(path, f30, f31, fArr2[i14], fArr2[i15], fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                        f23 = fArr2[i14];
                        f30 = f23;
                        f10 = fArr2[i15];
                        f24 = f10;
                    } else if (c12 == 'C') {
                        i11 = i13;
                        c12 = c12;
                        fArr2 = fArr2;
                        int i16 = i11 + 2;
                        int i17 = i11 + 3;
                        int i18 = i11 + 4;
                        int i19 = i11 + 5;
                        path.cubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                        float f32 = fArr2[i18];
                        float f33 = fArr2[i19];
                        f30 = f32;
                        f23 = fArr2[i16];
                        f24 = fArr2[i17];
                        f10 = f33;
                    } else if (c12 != 'H') {
                        if (c12 == 'Q') {
                            i11 = i13;
                            fArr2 = fArr2;
                            int i20 = i11 + 1;
                            int i21 = i11 + 2;
                            int i22 = i11 + 3;
                            path.quadTo(fArr2[i11], fArr2[i20], fArr2[i21], fArr2[i22]);
                            f11 = fArr2[i11];
                            f24 = fArr2[i20];
                            f30 = fArr2[i21];
                            f10 = fArr2[i22];
                        } else if (c12 == 'V') {
                            i11 = i13;
                            c12 = c12;
                            fArr2 = fArr2;
                            path.lineTo(f30, fArr2[i11]);
                            f10 = fArr2[i11];
                        } else if (c12 != 'a') {
                            if (c12 == 'c') {
                                i11 = i13;
                                int i23 = i11 + 2;
                                int i24 = i11 + 3;
                                int i25 = i11 + 4;
                                int i26 = i11 + 5;
                                path.rCubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i23], fArr2[i24], fArr2[i25], fArr2[i26]);
                                float f34 = fArr2[i23] + f30;
                                float f35 = f27 + fArr2[i24];
                                f30 += fArr2[i25];
                                f27 += fArr2[i26];
                                f23 = f34;
                                f24 = f35;
                            } else if (c12 != 'h') {
                                if (c12 != 'q') {
                                    if (c12 != 'v') {
                                        if (c12 == 'L') {
                                            i11 = i13;
                                            int i27 = i11 + 1;
                                            path.lineTo(fArr2[i11], fArr2[i27]);
                                            f16 = fArr2[i11];
                                            f10 = fArr2[i27];
                                        } else if (c12 == 'M') {
                                            i11 = i13;
                                            f16 = fArr2[i11];
                                            f10 = fArr2[i11 + 1];
                                            if (i11 > 0) {
                                                path.lineTo(f16, f10);
                                            } else {
                                                path.moveTo(f16, f10);
                                                f30 = f16;
                                                f28 = f30;
                                                f29 = f10;
                                            }
                                            c12 = c12;
                                            fArr2 = fArr2;
                                        } else if (c12 == 'S') {
                                            i11 = i13;
                                            if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                f30 = (f30 * 2.0f) - f23;
                                                f27 = (f27 * 2.0f) - f24;
                                            }
                                            float f36 = f30;
                                            int i28 = i11 + 1;
                                            int i29 = i11 + 2;
                                            int i30 = i11 + 3;
                                            path.cubicTo(f36, f27, fArr2[i11], fArr2[i28], fArr2[i29], fArr2[i30]);
                                            f11 = fArr2[i11];
                                            f24 = fArr2[i28];
                                            f30 = fArr2[i29];
                                            f10 = fArr2[i30];
                                            fArr2 = fArr2;
                                        } else if (c12 != 'T') {
                                            if (c12 == 'l') {
                                                i11 = i13;
                                                int i31 = i11 + 1;
                                                path.rLineTo(fArr2[i11], fArr2[i31]);
                                                f30 += fArr2[i11];
                                                f15 = fArr2[i31];
                                            } else if (c12 == 'm') {
                                                i11 = i13;
                                                float f37 = fArr2[i11];
                                                f30 += f37;
                                                float f38 = fArr2[i11 + 1];
                                                f27 += f38;
                                                if (i11 > 0) {
                                                    path.rLineTo(f37, f38);
                                                } else {
                                                    path.rMoveTo(f37, f38);
                                                    f28 = f30;
                                                    f10 = f27;
                                                    f29 = f10;
                                                }
                                            } else if (c12 == 's') {
                                                if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                                    f17 = f27 - f24;
                                                    f18 = f30 - f23;
                                                } else {
                                                    f18 = 0.0f;
                                                    f17 = 0.0f;
                                                }
                                                int i32 = i13 + 1;
                                                int i33 = i13 + 2;
                                                int i34 = i13 + 3;
                                                i11 = i13;
                                                path.rCubicTo(f18, f17, fArr2[i13], fArr2[i32], fArr2[i33], fArr2[i34]);
                                                f12 = fArr2[i11] + f30;
                                                f13 = f27 + fArr2[i32];
                                                f30 += fArr2[i33];
                                                f14 = fArr2[i34];
                                            } else if (c12 != 't') {
                                                i11 = i13;
                                            } else {
                                                if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                    f19 = f30 - f23;
                                                    f20 = f27 - f24;
                                                } else {
                                                    f20 = 0.0f;
                                                    f19 = 0.0f;
                                                }
                                                int i35 = i13 + 1;
                                                path.rQuadTo(f19, f20, fArr2[i13], fArr2[i35]);
                                                float f39 = f19 + f30;
                                                float f40 = f27 + f20;
                                                f30 += fArr2[i13];
                                                f27 += fArr2[i35];
                                                f24 = f40;
                                                i11 = i13;
                                                f23 = f39;
                                            }
                                            c12 = c12;
                                        } else {
                                            i11 = i13;
                                            if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                                f30 = (f30 * 2.0f) - f23;
                                                f27 = (f27 * 2.0f) - f24;
                                            }
                                            float f41 = f27;
                                            int i36 = i11 + 1;
                                            path.quadTo(f30, f41, fArr2[i11], fArr2[i36]);
                                            f24 = f41;
                                            c12 = c12;
                                            fArr2 = fArr2;
                                            f23 = f30;
                                            f30 = fArr2[i11];
                                            f10 = fArr2[i36];
                                        }
                                        f30 = f16;
                                        c12 = c12;
                                        fArr2 = fArr2;
                                    } else {
                                        i11 = i13;
                                        path.rLineTo(0.0f, fArr2[i11]);
                                        f15 = fArr2[i11];
                                    }
                                    f27 += f15;
                                } else {
                                    i11 = i13;
                                    int i37 = i11 + 1;
                                    int i38 = i11 + 2;
                                    int i39 = i11 + 3;
                                    path.rQuadTo(fArr2[i11], fArr2[i37], fArr2[i38], fArr2[i39]);
                                    f12 = fArr2[i11] + f30;
                                    f13 = f27 + fArr2[i37];
                                    f30 += fArr2[i38];
                                    f14 = fArr2[i39];
                                }
                                f27 += f14;
                                f23 = f12;
                                f24 = f13;
                            } else {
                                i11 = i13;
                                path.rLineTo(fArr2[i11], 0.0f);
                                f30 += fArr2[i11];
                            }
                            f10 = f27;
                            c12 = c12;
                        } else {
                            i11 = i13;
                            int i40 = i11 + 5;
                            float f42 = fArr2[i40] + f30;
                            int i41 = i11 + 6;
                            float f43 = fArr2[i41] + f27;
                            fArr2 = fArr2;
                            float f44 = f30;
                            float f45 = f27;
                            c12 = c12;
                            a(path, f44, f45, f42, f43, fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                            f30 = f44 + fArr2[i40];
                            f10 = fArr2[i41] + f45;
                            f24 = f10;
                            f23 = f30;
                        }
                        f23 = f11;
                    } else {
                        i11 = i13;
                        fArr2 = fArr2;
                        f10 = f27;
                        c12 = c12;
                        path.lineTo(fArr2[i11], f10);
                        f30 = fArr2[i11];
                    }
                    c11 = c12;
                    c12 = c11;
                    fArr2 = fArr2;
                    f27 = f10;
                    i13 = i11 + i10;
                    path = path;
                }
                fArr[0] = f30;
                fArr[1] = f27;
                fArr[2] = f23;
                fArr[3] = f24;
                fArr[4] = f28;
                fArr[5] = f29;
                c11 = aVarArr[i12].f14920a;
                i12++;
                c10 = 0;
            }
        }
    }

    public static boolean a(@Nullable a[] aVarArr, @Nullable a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            char c10 = aVar.f14920a;
            a aVar2 = aVarArr2[i10];
            if (c10 != aVar2.f14920a || aVar.f14921b.length != aVar2.f14921b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i10, length);
        float[] fArr2 = new float[i10];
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
        int i10;
        float[] fArrB;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i12 < str.length()) {
            while (i12 < str.length()) {
                char cCharAt = str.charAt(i12);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i13, i12).trim();
                        if (strTrim.length() <= 0) {
                            if (strTrim.charAt(i11) != 'z' || strTrim.charAt(i11) == 'Z') {
                                i10 = 0;
                                fArrB = new float[0];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i14 = 1;
                                    int i15 = 0;
                                    while (i14 < length) {
                                        boolean z10 = false;
                                        boolean z11 = false;
                                        boolean z12 = false;
                                        boolean z13 = false;
                                        for (int i16 = i14; i16 < strTrim.length(); i16++) {
                                            char cCharAt2 = strTrim.charAt(i16);
                                            if (cCharAt2 == ' ') {
                                                z10 = false;
                                                z12 = true;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        z10 = false;
                                                        z12 = true;
                                                        break;
                                                    case '-':
                                                        if (i16 == i14 || z10) {
                                                            z10 = false;
                                                        } else {
                                                            z10 = false;
                                                            z12 = true;
                                                            z13 = true;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (z11) {
                                                            z10 = false;
                                                            z12 = true;
                                                            z13 = true;
                                                        } else {
                                                            z10 = false;
                                                            z11 = true;
                                                        }
                                                        break;
                                                    default:
                                                        z10 = false;
                                                        break;
                                                }
                                            } else {
                                                z10 = true;
                                            }
                                            if (z12) {
                                                if (i14 < i16) {
                                                    fArr[i15] = Float.parseFloat(strTrim.substring(i14, i16));
                                                    i15++;
                                                }
                                                if (z13) {
                                                    i14 = i16;
                                                } else {
                                                    i14 = i16 + 1;
                                                }
                                            }
                                        }
                                        if (i14 < i16) {
                                            fArr[i15] = Float.parseFloat(strTrim.substring(i14, i16));
                                            i15++;
                                        }
                                        if (z13) {
                                            i14 = i16;
                                        } else {
                                            i14 = i16 + 1;
                                        }
                                    }
                                    fArrB = b(fArr, i15);
                                    i10 = 0;
                                } catch (NumberFormatException e10) {
                                    throw new RuntimeException(android.taobao.windvane.extra.uc.i.b("error in parsing \"", strTrim, "\""), e10);
                                }
                            }
                            char cCharAt3 = strTrim.charAt(i10);
                            a aVar = new a();
                            aVar.f14920a = cCharAt3;
                            aVar.f14921b = fArrB;
                            arrayList.add(aVar);
                        }
                        i13 = i12;
                        i11 = 0;
                        i12++;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i12++;
            }
            strTrim = str.substring(i13, i12).trim();
            if (strTrim.length() <= 0) {
                if (strTrim.charAt(i11) != 'z') {
                    i10 = 0;
                    fArrB = new float[0];
                } else {
                    i10 = 0;
                    fArrB = new float[0];
                }
                char cCharAt4 = strTrim.charAt(i10);
                a aVar2 = new a();
                aVar2.f14920a = cCharAt4;
                aVar2.f14921b = fArrB;
                arrayList.add(aVar2);
            }
            i13 = i12;
            i11 = 0;
            i12++;
        }
        if (i12 - i13 == 1 && i13 < str.length()) {
            char cCharAt5 = str.charAt(i13);
            a aVar3 = new a();
            aVar3.f14920a = cCharAt5;
            aVar3.f14921b = new float[0];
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
        } catch (RuntimeException e10) {
            throw new RuntimeException(android.taobao.windvane.embed.a.c("Error in parsing ", str), e10);
        }
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            a aVar2 = new a();
            aVar2.f14920a = aVar.f14920a;
            float[] fArr = aVar.f14921b;
            aVar2.f14921b = b(fArr, fArr.length);
            aVarArr2[i10] = aVar2;
        }
        return aVarArr2;
    }
}
