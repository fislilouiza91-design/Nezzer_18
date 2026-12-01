package qi;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f15479a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f15480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f15481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f15482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f15483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15485g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f15487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f15488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15489k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f15490l;

    public a() {
        new Rect();
        this.f15482d = new RectF();
        this.f15483e = new RectF();
        this.f15484f = 0;
        this.f15485g = 0;
        this.f15486h = 0;
        this.f15487i = -16777216;
        this.f15488j = -1;
        this.f15490l = 0L;
    }

    @Override // qi.b
    @CallSuper
    public final void a(Context context, long j10, @NonNull ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895353344")) {
            iSurgeon.surgeon$dispatch("-895353344", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        long jC = pi.a.c(j10);
        if (this.f15490l == jC) {
            return;
        }
        this.f15490l = jC;
        i(context, j10, arrayList);
    }

    @Override // qi.b
    public int d(ArrayList arrayList) {
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-785150658")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-785150658", new Object[]{this, arrayList})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-224145198")) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("-224145198", new Object[]{this})).floatValue();
        } else {
            Paint.FontMetrics fontMetrics = this.f15481c.getFontMetrics();
            fFloatValue = fontMetrics.bottom + (-fontMetrics.top);
        }
        return ((int) Math.abs(fFloatValue)) + 4;
    }

    public final float e(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-253471059") ? ((Float) iSurgeon.surgeon$dispatch("-253471059", new Object[]{this, paint})).floatValue() : paint.measureText("00") - paint.measureText(SplashScreen.track.spmD);
    }

    public final float f(int i10, RectF rectF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1475458206")) {
            return ((Float) iSurgeon.surgeon$dispatch("1475458206", new Object[]{this, rectF, Integer.valueOf(i10)})).floatValue();
        }
        Paint.FontMetrics fontMetrics = this.f15481c.getFontMetrics();
        float f10 = fontMetrics.top;
        float f11 = -f10;
        return fontMetrics.bottom + f11 >= ((float) (i10 - 1)) ? f11 : rectF.top - f10;
    }

    public final void g(int i10, RectF rectF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056328887")) {
            iSurgeon.surgeon$dispatch("2056328887", new Object[]{this, rectF, Integer.valueOf(i10)});
            return;
        }
        if (rectF == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.f15481c.getFontMetrics();
        float f10 = (-fontMetrics.top) + fontMetrics.bottom;
        if (f10 >= i10 - 1) {
            rectF.top = 0.0f;
            rectF.bottom = i10;
        } else {
            float f11 = (i10 - f10) / 2.0f;
            rectF.top = f11;
            rectF.bottom = f11 + f10;
        }
    }

    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631530621")) {
            iSurgeon.surgeon$dispatch("-631530621", new Object[]{this});
        }
    }

    public abstract void i(Context context, long j10, ArrayList arrayList);

    public final void j(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-728966107")) {
            iSurgeon.surgeon$dispatch("-728966107", new Object[]{this, paint});
        } else {
            this.f15480b = paint;
        }
    }

    public void k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145543534")) {
            iSurgeon.surgeon$dispatch("1145543534", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15485g = i10;
        }
    }

    public void l(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711787297")) {
            iSurgeon.surgeon$dispatch("1711787297", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15486h = i10;
        }
    }

    public void m(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "498350722")) {
            iSurgeon.surgeon$dispatch("498350722", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15487i = i10;
        }
    }

    public void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1696006882")) {
            iSurgeon.surgeon$dispatch("-1696006882", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15488j = i10;
        }
    }

    public void o(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446278535")) {
            iSurgeon.surgeon$dispatch("-446278535", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15484f = i10;
        }
    }

    public void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778638708")) {
            iSurgeon.surgeon$dispatch("-1778638708", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f15479a = z10;
        }
    }

    public void q(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-454798635")) {
            iSurgeon.surgeon$dispatch("-454798635", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f15489k = i10;
        }
    }

    public final void r(Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1881065988")) {
            iSurgeon.surgeon$dispatch("1881065988", new Object[]{this, paint});
        } else {
            this.f15481c = paint;
        }
    }

    public a(@NonNull Paint paint, @NonNull Paint paint2) {
        new Rect();
        this.f15482d = new RectF();
        this.f15483e = new RectF();
        this.f15484f = 0;
        this.f15485g = 0;
        this.f15486h = 0;
        this.f15487i = -16777216;
        this.f15488j = -1;
        this.f15490l = 0L;
        this.f15481c = paint;
        this.f15480b = paint2;
    }
}
