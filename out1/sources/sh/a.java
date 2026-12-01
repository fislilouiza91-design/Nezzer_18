package sh;

import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.internal.JSMath;
import java.util.Locale;
import rh.g;
import rh.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends com.alibaba.android.bindingx.core.internal.a implements h.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f15822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f15823t;

    @Override // rh.h.c
    public final void e() {
        t("scrollStart", 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }

    @Override // rh.e
    public final boolean h(@NonNull String str) {
        k4.c cVar = this.f9028h.f15686d;
        if (cVar == null) {
            return false;
        }
        cVar.f(str, this);
        o();
        this.f9042p = false;
        t("end", this.f9040n, this.f9041o, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
        return true;
    }

    @Override // rh.h.c
    public final void i(float f10, float f11) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        char c10;
        int i13;
        int i14;
        int i15;
        String str;
        int i16;
        int i17;
        a aVar = this;
        int i18 = (int) (f10 - aVar.f9040n);
        int i19 = (int) (f11 - aVar.f9041o);
        int i20 = (int) f10;
        aVar.f9040n = i20;
        int i21 = (int) f11;
        aVar.f9041o = i21;
        if (i18 == 0 && i19 == 0) {
            return;
        }
        int i22 = aVar.f15823t;
        if (i19 == i22 || (i19 > 0 && i22 > 0) || (i19 < 0 && i22 < 0)) {
            z10 = false;
        } else {
            aVar.f15821r = i21;
            z10 = true;
        }
        int i23 = aVar.f15822s;
        if (i18 != i23 && ((i18 <= 0 || i23 <= 0) && (i18 >= 0 || i23 >= 0))) {
            aVar.f15820q = i20;
            z10 = true;
        }
        int i24 = i20 - aVar.f15820q;
        int i25 = i21 - aVar.f15821r;
        aVar.f15822s = i18;
        aVar.f15823t = i19;
        if (z10) {
            i10 = i18;
            i11 = i19;
            i12 = 0;
            c10 = 1;
            aVar.t("turn", i20, i21, i18, i19, i24, i25, new Object[0]);
        } else {
            i10 = i18;
            i11 = i19;
            i12 = 0;
            c10 = 1;
        }
        int i26 = aVar.f9040n;
        int i27 = aVar.f9041o;
        if (g.f15682a) {
            Locale locale = Locale.getDefault();
            Integer numValueOf = Integer.valueOf(i26);
            Integer numValueOf2 = Integer.valueOf(i27);
            Integer numValueOf3 = Integer.valueOf(i10);
            Integer numValueOf4 = Integer.valueOf(i11);
            Integer numValueOf5 = Integer.valueOf(i24);
            Integer numValueOf6 = Integer.valueOf(i25);
            Object[] objArr = new Object[6];
            objArr[i12] = numValueOf;
            objArr[c10] = numValueOf2;
            objArr[2] = numValueOf3;
            objArr[3] = numValueOf4;
            objArr[4] = numValueOf5;
            objArr[5] = numValueOf6;
            String.format(locale, "[ScrollHandler] scroll changed. (contentOffsetX:%d,contentOffsetY:%d,dx:%d,dy:%d,tdx:%d,tdy:%d)", objArr);
        }
        aVar.f9040n = i26;
        aVar.f9041o = i27;
        if (aVar.f9042p) {
            i13 = i11;
            i14 = i26;
            i15 = i27;
            str = "scroll";
            i16 = i24;
            i17 = i25;
        } else {
            aVar.f9042p = true;
            int i28 = i10;
            int i29 = i11;
            Object[] objArr2 = new Object[i12];
            i17 = i25;
            i16 = i24;
            i13 = i29;
            i10 = i28;
            str = "scroll";
            i15 = i27;
            i14 = i26;
            aVar = this;
            aVar.t("start", i26, i27, i28, i29, i24, i25, objArr2);
        }
        try {
            JSMath.applyScrollValuesToScope(aVar.f9024d, i14, i15, i10, i13, i16, i17, aVar.f9028h.f15683a);
            if (aVar.q(aVar.f9030j, aVar.f9024d)) {
                return;
            }
            aVar.p(str, aVar.f9021a, aVar.f9024d);
        } catch (Exception unused) {
        }
    }

    @Override // rh.e
    public final boolean l(@NonNull String str) {
        k4.c cVar = this.f9028h.f15686d;
        if (cVar == null) {
            return false;
        }
        cVar.a(str, this);
        return true;
    }

    @Override // rh.h.c
    public final void n(float f10, float f11) {
        t("scrollEnd", f10, f11, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }
}
