package tg1;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {
    public static final /* synthetic */ int a = 0;

    static {
        new e();
    }

    @JvmStatic
    public static final void a(@NotNull a aVar, @NotNull a aVar2) {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            i.f(aVar, "x");
            i.f(aVar2, "b");
            int[] iArr = aVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            float[] fArr = aVar.c;
            float[] fArr2 = aVar2.c;
            if (i <= 0) {
                return;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                if (i2 > 0) {
                    int i6 = 0;
                    while (true) {
                        int i7 = i6 + 1;
                        if (i3 > 0) {
                            int i8 = 0;
                            while (true) {
                                int i9 = i8 + 1;
                                int i10 = (i6 * i3) + (i4 * i2 * i3) + i8;
                                fArr[i10] = fArr[i10] + fArr2[i8];
                                if (i9 >= i3) {
                                    break;
                                } else {
                                    i8 = i9;
                                }
                            }
                        }
                        if (i7 >= i2) {
                            break;
                        } else {
                            i6 = i7;
                        }
                    }
                }
                if (i5 >= i) {
                    return;
                } else {
                    i4 = i5;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }

    @JvmStatic
    @NotNull
    public static final a b(@NotNull a[] aVarArr) {
        int i;
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            int i2 = aVarArr[0].a[0];
            int length = aVarArr.length - 1;
            if (length >= 0) {
                int i3 = 0;
                i = 0;
                while (true) {
                    int i4 = i3 + 1;
                    i += aVarArr[i3].a[1];
                    if (i4 > length) {
                        break;
                    }
                    i3 = i4;
                }
            } else {
                i = 0;
            }
            a aVar = new a(new int[]{i2, i});
            float[] fArr = aVar.c;
            if (i2 > 0) {
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    int i7 = i5 * i;
                    int length2 = aVarArr.length - 1;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            int i9 = i8 + 1;
                            a aVar2 = aVarArr[i8];
                            float[] fArr2 = aVar2.c;
                            int i10 = aVar2.a[1];
                            System.arraycopy(fArr2, i5 * i10, fArr, i7, i10);
                            i7 += i10;
                            if (i9 > length2) {
                                break;
                            }
                            i8 = i9;
                        }
                    }
                    if (i6 >= i2) {
                        break;
                    }
                    i5 = i6;
                }
            }
            return aVar;
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final a c(@NotNull a aVar, @NotNull a aVar2) {
        a aVar3;
        float[] fArr;
        float[] fArr2;
        a aVar4 = null;
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            i.f(aVar, "x");
            i.f(aVar2, "w");
            int[] iArr = aVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            int[] iArr2 = aVar2.a;
            int i4 = iArr2[0];
            int i5 = (i2 - i4) + 1;
            int i6 = iArr2[2];
            a aVar5 = new a(new int[]{i, i5, i6});
            float[] fArr3 = aVar.c;
            float[] fArr4 = aVar5.c;
            float[] fArr5 = aVar2.c;
            if (i > 0) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    if (i6 > 0) {
                        int i9 = 0;
                        while (true) {
                            aVar3 = aVar4;
                            int i10 = i9 + 1;
                            if (i5 > 0) {
                                int i11 = 0;
                                while (true) {
                                    int i12 = i11 + 1;
                                    float f = BitmapDescriptorFactory.HUE_RED;
                                    if (i4 > 0) {
                                        int i13 = 0;
                                        while (true) {
                                            fArr = fArr3;
                                            int i14 = i13 + 1;
                                            if (i3 > 0) {
                                                int i15 = 0;
                                                while (true) {
                                                    fArr2 = fArr5;
                                                    int i16 = i15 + 1;
                                                    try {
                                                        f = (fArr[((i13 + i11) * i3) + (i2 * i3 * i7) + i15] * fArr2[(((i13 * i3) + i15) * i6) + i9]) + f;
                                                        if (i16 >= i3) {
                                                            break;
                                                        }
                                                        i15 = i16;
                                                        fArr5 = fArr2;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        dh1.a.a(e.class, th);
                                                        return aVar3;
                                                    }
                                                }
                                            } else {
                                                fArr2 = fArr5;
                                            }
                                            if (i14 >= i4) {
                                                break;
                                            }
                                            fArr5 = fArr2;
                                            i13 = i14;
                                            fArr3 = fArr;
                                        }
                                    } else {
                                        fArr = fArr3;
                                        fArr2 = fArr5;
                                    }
                                    fArr4[(i11 * i6) + (i5 * i6 * i7) + i9] = f;
                                    if (i12 >= i5) {
                                        break;
                                    }
                                    fArr3 = fArr;
                                    fArr5 = fArr2;
                                    i11 = i12;
                                }
                            } else {
                                fArr = fArr3;
                                fArr2 = fArr5;
                            }
                            if (i10 >= i6) {
                                break;
                            }
                            fArr3 = fArr;
                            fArr5 = fArr2;
                            i9 = i10;
                            aVar4 = aVar3;
                        }
                    } else {
                        fArr = fArr3;
                        fArr2 = fArr5;
                        aVar3 = aVar4;
                    }
                    if (i8 >= i) {
                        break;
                    }
                    fArr3 = fArr;
                    fArr5 = fArr2;
                    i7 = i8;
                    aVar4 = aVar3;
                }
            }
            return aVar5;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = null;
        }
    }

    @JvmStatic
    @NotNull
    public static final a d(@NotNull a aVar, @NotNull a aVar2, @NotNull a aVar3) {
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            i.f(aVar, "x");
            i.f(aVar2, "w");
            i.f(aVar3, "b");
            int i = aVar.a[0];
            int i2 = aVar3.a[0];
            a aVarH = h(aVar, aVar2);
            float[] fArr = aVar3.c;
            float[] fArr2 = aVarH.c;
            if (i > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i2 > 0) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            int i7 = (i3 * i2) + i5;
                            fArr2[i7] = fArr2[i7] + fArr[i5];
                            if (i6 >= i2) {
                                break;
                            }
                            i5 = i6;
                        }
                    }
                    if (i4 >= i) {
                        break;
                    }
                    i3 = i4;
                }
            }
            return aVarH;
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final a e(@NotNull String[] strArr, @NotNull a aVar) {
        a aVar2;
        a aVar3 = null;
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            i.f(aVar, "w");
            int length = strArr.length;
            int i = aVar.a[1];
            a aVar4 = new a(new int[]{length, 128, i});
            float[] fArr = aVar4.c;
            float[] fArr2 = aVar.c;
            if (length > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    int[] iArrC = f.a.c(strArr[i2]);
                    int i4 = 0;
                    while (true) {
                        int i5 = i4 + 1;
                        aVar2 = aVar3;
                        try {
                            System.arraycopy(fArr2, iArrC[i4] * i, fArr, (i4 * i) + (i * 128 * i2), i);
                            if (i5 >= 128) {
                                break;
                            }
                            i4 = i5;
                            aVar3 = aVar2;
                        } catch (Throwable th) {
                            th = th;
                            dh1.a.a(e.class, th);
                            return aVar2;
                        }
                    }
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                    aVar3 = aVar2;
                }
            }
            return aVar4;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar3;
        }
    }

    @JvmStatic
    public static final void f(@NotNull a aVar) {
        int i;
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            i.f(aVar, "x");
            int[] iArr = aVar.a;
            if (1 >= iArr.length) {
                return;
            }
            int length = iArr.length;
            if (1 < length) {
                int i2 = 1;
                i = 1;
                while (true) {
                    int i3 = i2 + 1;
                    i *= aVar.a[i2];
                    if (i3 >= length) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            } else {
                i = 1;
            }
            int[] iArr2 = {aVar.a[0], i};
            aVar.a = iArr2;
            int iA = a.C0128a.a(iArr2);
            float[] fArr = new float[iA];
            System.arraycopy(aVar.c, 0, fArr, 0, Math.min(aVar.b, iA));
            aVar.c = fArr;
            aVar.b = iA;
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }

    @JvmStatic
    @NotNull
    public static final a g(@NotNull a aVar, int i) {
        a aVar2;
        float[] fArr;
        a aVar3 = null;
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            i.f(aVar, "x");
            int[] iArr = aVar.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            int i4 = iArr[2];
            int i5 = (i3 - i) + 1;
            a aVar4 = new a(new int[]{i2, i5, i4});
            float[] fArr2 = aVar.c;
            float[] fArr3 = aVar4.c;
            if (i2 > 0) {
                int i6 = 0;
                while (true) {
                    int i7 = i6 + 1;
                    if (i4 > 0) {
                        int i8 = 0;
                        while (true) {
                            int i9 = i8 + 1;
                            if (i5 > 0) {
                                int i10 = 0;
                                while (true) {
                                    aVar2 = aVar3;
                                    int i11 = i10 + 1;
                                    int i12 = i10 * i4;
                                    int i13 = (i6 * i5 * i4) + i12 + i8;
                                    int i14 = (i6 * i3 * i4) + i12 + i8;
                                    try {
                                        fArr3[i13] = Float.MIN_VALUE;
                                        if (i > 0) {
                                            int i15 = 0;
                                            while (true) {
                                                int i16 = i15 + 1;
                                                fArr = fArr2;
                                                fArr3[i13] = Math.max(fArr3[i13], fArr[(i15 * i4) + i14]);
                                                if (i16 >= i) {
                                                    break;
                                                }
                                                fArr2 = fArr;
                                                i15 = i16;
                                            }
                                        } else {
                                            fArr = fArr2;
                                        }
                                        if (i11 >= i5) {
                                            break;
                                        }
                                        fArr2 = fArr;
                                        i10 = i11;
                                        aVar3 = aVar2;
                                    } catch (Throwable th) {
                                        th = th;
                                        dh1.a.a(e.class, th);
                                        return aVar2;
                                    }
                                }
                            } else {
                                fArr = fArr2;
                                aVar2 = aVar3;
                            }
                            if (i9 >= i4) {
                                break;
                            }
                            fArr2 = fArr;
                            i8 = i9;
                            aVar3 = aVar2;
                        }
                    } else {
                        fArr = fArr2;
                        aVar2 = aVar3;
                    }
                    if (i7 >= i2) {
                        break;
                    }
                    fArr2 = fArr;
                    i6 = i7;
                    aVar3 = aVar2;
                }
            }
            return aVar4;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = null;
        }
    }

    @JvmStatic
    @NotNull
    public static final a h(@NotNull a aVar, @NotNull a aVar2) {
        a aVar3;
        a aVar4 = null;
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            i.f(aVar, "x");
            i.f(aVar2, "w");
            int i = aVar.a[0];
            int[] iArr = aVar2.a;
            int i2 = iArr[0];
            int i3 = iArr[1];
            a aVar5 = new a(new int[]{i, i3});
            float[] fArr = aVar.c;
            float[] fArr2 = aVar2.c;
            float[] fArr3 = aVar5.c;
            if (i > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i3 > 0) {
                        int i6 = 0;
                        while (true) {
                            int i7 = i6 + 1;
                            int i8 = (i4 * i3) + i6;
                            fArr3[i8] = 0.0f;
                            if (i2 > 0) {
                                int i9 = 0;
                                while (true) {
                                    aVar3 = aVar4;
                                    int i10 = i9 + 1;
                                    try {
                                        fArr3[i8] = (fArr[(i4 * i2) + i9] * fArr2[(i9 * i3) + i6]) + fArr3[i8];
                                        if (i10 >= i2) {
                                            break;
                                        }
                                        i9 = i10;
                                        aVar4 = aVar3;
                                    } catch (Throwable th) {
                                        th = th;
                                        dh1.a.a(e.class, th);
                                        return aVar3;
                                    }
                                }
                            } else {
                                aVar3 = aVar4;
                            }
                            if (i7 >= i3) {
                                break;
                            }
                            i6 = i7;
                            aVar4 = aVar3;
                        }
                    } else {
                        aVar3 = aVar4;
                    }
                    if (i5 >= i) {
                        break;
                    }
                    i4 = i5;
                    aVar4 = aVar3;
                }
            }
            return aVar5;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = aVar4;
        }
    }

    @JvmStatic
    public static final void i(@NotNull a aVar) {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            i.f(aVar, "x");
            float[] fArr = aVar.c;
            int length = fArr.length - 1;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (fArr[i] < BitmapDescriptorFactory.HUE_RED) {
                    fArr[i] = 0.0f;
                }
                if (i2 > length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }

    @JvmStatic
    public static final void j(@NotNull a aVar) {
        if (dh1.a.b(e.class)) {
            return;
        }
        try {
            i.f(aVar, "x");
            int[] iArr = aVar.a;
            int i = 0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            float[] fArr = aVar.c;
            if (i2 <= 0) {
                return;
            }
            while (true) {
                int i4 = i + 1;
                int i5 = i * i3;
                int i6 = i5 + i3;
                float f = Float.MIN_VALUE;
                if (i5 < i6) {
                    int i7 = i5;
                    while (true) {
                        int i8 = i7 + 1;
                        float f2 = fArr[i7];
                        if (f2 > f) {
                            f = f2;
                        }
                        if (i8 >= i6) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                float f3 = BitmapDescriptorFactory.HUE_RED;
                if (i5 < i6) {
                    int i9 = i5;
                    while (true) {
                        int i10 = i9 + 1;
                        float fExp = (float) Math.exp(fArr[i9] - f);
                        fArr[i9] = fExp;
                        f3 += fExp;
                        if (i10 >= i6) {
                            break;
                        } else {
                            i9 = i10;
                        }
                    }
                }
                if (i5 < i6) {
                    while (true) {
                        int i11 = i5 + 1;
                        fArr[i5] = fArr[i5] / f3;
                        if (i11 >= i6) {
                            break;
                        } else {
                            i5 = i11;
                        }
                    }
                }
                if (i4 >= i2) {
                    return;
                } else {
                    i = i4;
                }
            }
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
        }
    }

    @JvmStatic
    @NotNull
    public static final a k(@NotNull a aVar) {
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            a aVar2 = new a(new int[]{i2, i});
            float[] fArr = aVar.c;
            float[] fArr2 = aVar2.c;
            if (i > 0) {
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i2 > 0) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            fArr2[(i5 * i) + i3] = fArr[(i3 * i2) + i5];
                            if (i6 >= i2) {
                                break;
                            }
                            i5 = i6;
                        }
                    }
                    if (i4 >= i) {
                        break;
                    }
                    i3 = i4;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    public static final a l(@NotNull a aVar) {
        if (dh1.a.b(e.class)) {
            return null;
        }
        try {
            int[] iArr = aVar.a;
            int i = iArr[0];
            int i2 = iArr[1];
            int i3 = iArr[2];
            a aVar2 = new a(new int[]{i3, i2, i});
            float[] fArr = aVar.c;
            float[] fArr2 = aVar2.c;
            if (i > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    if (i2 > 0) {
                        int i6 = 0;
                        while (true) {
                            int i7 = i6 + 1;
                            if (i3 > 0) {
                                int i8 = 0;
                                while (true) {
                                    int i9 = i8 + 1;
                                    fArr2[(i6 * i) + (i8 * i * i2) + i4] = fArr[(i6 * i3) + (i4 * i2 * i3) + i8];
                                    if (i9 >= i3) {
                                        break;
                                    }
                                    i8 = i9;
                                }
                            }
                            if (i7 >= i2) {
                                break;
                            }
                            i6 = i7;
                        }
                    }
                    if (i5 >= i) {
                        break;
                    }
                    i4 = i5;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            dh1.a.a(e.class, th);
            return null;
        }
    }
}
