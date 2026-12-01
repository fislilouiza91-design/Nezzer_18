package n1;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f14769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f14770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f14771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f14772f;

    public a(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f14767a = f10;
        this.f14768b = f11;
        this.f14769c = f12;
        this.f14770d = f13;
        this.f14771e = f14;
        this.f14772f = f15;
    }

    @NonNull
    public static a a(@ColorInt int i10) {
        j jVar = j.f14788k;
        float fB = b.b(Color.red(i10));
        float fB2 = b.b(Color.green(i10));
        float fB3 = b.b(Color.blue(i10));
        float[][] fArr = b.f14776d;
        float[] fArr2 = fArr[0];
        float f10 = (fArr2[2] * fB3) + (fArr2[1] * fB2) + (fArr2[0] * fB);
        float[] fArr3 = fArr[1];
        float f11 = (fArr3[2] * fB3) + (fArr3[1] * fB2) + (fArr3[0] * fB);
        float[] fArr4 = fArr[2];
        float[] fArr5 = {f10, f11, (fB3 * fArr4[2]) + (fB2 * fArr4[1]) + (fB * fArr4[0])};
        float[][] fArr6 = b.f14773a;
        float f12 = fArr5[0];
        float[] fArr7 = fArr6[0];
        float f13 = fArr7[0] * f12;
        float f14 = fArr5[1];
        float f15 = (fArr7[1] * f14) + f13;
        float f16 = fArr5[2];
        float f17 = (fArr7[2] * f16) + f15;
        float[] fArr8 = fArr6[1];
        float f18 = (fArr8[2] * f16) + (fArr8[1] * f14) + (fArr8[0] * f12);
        float[] fArr9 = fArr6[2];
        float f19 = (f16 * fArr9[2]) + (f14 * fArr9[1]) + (f12 * fArr9[0]);
        float[] fArr10 = jVar.f14795g;
        float f20 = fArr10[0] * f17;
        float f21 = fArr10[1] * f18;
        float f22 = fArr10[2] * f19;
        float fAbs = Math.abs(f20);
        float f23 = jVar.f14796h;
        float fPow = (float) Math.pow(((double) (fAbs * f23)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f21) * f23)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f22) * f23)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f20) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f21) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f22) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f24 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d10)) / 11.0f;
        float f25 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f26 = fSignum2 * 20.0f;
        float f27 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f26)) / 20.0f;
        float f28 = (((fSignum * 40.0f) + f26) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f25, f24)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f29 = fAtan2;
        float f30 = (3.1415927f * f29) / 180.0f;
        float f31 = f28 * jVar.f14790b;
        float f32 = jVar.f14789a;
        float f33 = jVar.f14792d;
        float fPow4 = ((float) Math.pow(f31 / f32, jVar.f14798j * f33)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f34 = f32 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.f14794f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) f29) < 20.14d ? 360.0f + f29 : f29)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.f14793e) * jVar.f14791c) * ((float) Math.sqrt((f25 * f25) + (f24 * f24)))) / (f27 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        float f35 = jVar.f14797i * fSqrt;
        Math.sqrt((fPow5 * f33) / f34);
        float f36 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f35 * 0.0228f) + 1.0f)) * 43.85965f;
        double d11 = f30;
        return new a(f29, fSqrt, fPow4, f36, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    @NonNull
    public static a b(@FloatRange(from = 0.0d, to = 100.0d) float f10, @FloatRange(from = 0.0d, to = Double.POSITIVE_INFINITY, toInclusive = false) float f11, @FloatRange(from = 0.0d, to = 360.0d) float f12) {
        j jVar = j.f14788k;
        float f13 = jVar.f14792d;
        double d10 = ((double) f10) / 100.0d;
        Math.sqrt(d10);
        float f14 = jVar.f14789a + 4.0f;
        float f15 = jVar.f14797i * f11;
        Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * jVar.f14792d) / f14);
        float f16 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f15) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f16, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @ColorInt
    public final int c(@NonNull j jVar) {
        float fSqrt;
        float f10 = this.f14768b;
        double d10 = f10;
        float f11 = this.f14769c;
        if (d10 != 0.0d) {
            double d11 = f11;
            if (d11 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f10 / ((float) Math.sqrt(d11 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, jVar.f14794f), 0.73d), 1.1111111111111112d);
        double d12 = (this.f14767a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d12) + 3.8d)) * 0.25f;
        float fPow2 = jVar.f14789a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) jVar.f14792d)) / ((double) jVar.f14798j)));
        float f12 = fCos * 3846.1538f * jVar.f14793e * jVar.f14791c;
        float f13 = fPow2 / jVar.f14790b;
        float fSin = (float) Math.sin(d12);
        float fCos2 = (float) Math.cos(d12);
        float f14 = (((0.305f + f13) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f12 * 23.0f)));
        float f15 = fCos2 * f14;
        float f16 = f14 * fSin;
        float f17 = f13 * 460.0f;
        float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
        float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
        float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18))));
        float fSignum = Math.signum(f18);
        float f21 = 100.0f / jVar.f14796h;
        float fPow3 = fSignum * f21 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20)))), 2.380952380952381d));
        float[] fArr = jVar.f14795g;
        float f22 = fPow3 / fArr[0];
        float f23 = fSignum2 / fArr[1];
        float f24 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f14774b;
        float[] fArr3 = fArr2[0];
        float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
        float[] fArr4 = fArr2[1];
        float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
        float[] fArr5 = fArr2[2];
        return o1.a.a(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
    }
}
