package com.alibaba.felin.core.countdown;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import qi.c;
import qi.d;
import qi.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RichFloorCountDownView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String LOG_TAG = "RichFloorCountDownView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f9476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f9477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f9478k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f9479l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9480m;
    qi.b mCountDownViewBehavior;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9481n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9482o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9483p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f9484q;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<RichFloorCountDownView> f9485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9486b;

        public b(long j10, @NonNull RichFloorCountDownView richFloorCountDownView) {
            super(j10, 500L);
            this.f9486b = 2;
            this.f9485a = new WeakReference<>(richFloorCountDownView);
            richFloorCountDownView.setUpViewWidth(j10);
        }

        public final void a(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1433550800")) {
                iSurgeon.surgeon$dispatch("-1433550800", new Object[]{this, Long.valueOf(j10)});
                return;
            }
            RichFloorCountDownView richFloorCountDownView = this.f9485a.get();
            if (richFloorCountDownView == null) {
                cancel();
                return;
            }
            richFloorCountDownView.invalidate(j10);
            if (richFloorCountDownView.f9484q != null) {
                for (int i10 = 0; i10 < richFloorCountDownView.f9484q.size(); i10++) {
                    ((a) richFloorCountDownView.f9484q.get(i10)).a();
                }
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1998250303")) {
                iSurgeon.surgeon$dispatch("1998250303", new Object[]{this});
            } else {
                a(0L);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1149610543")) {
                iSurgeon.surgeon$dispatch("1149610543", new Object[]{this, Long.valueOf(j10)});
                return;
            }
            int i10 = this.f9486b;
            if (i10 != 2) {
                this.f9486b = i10 + 1;
            } else {
                a(j10);
                this.f9486b--;
            }
        }
    }

    public RichFloorCountDownView(Context context) {
        this(context, null);
    }

    public final void a() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742927125")) {
            iSurgeon.surgeon$dispatch("1742927125", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.f9479l;
        arrayList.clear();
        int i11 = this.f9483p;
        if (i11 == 1) {
            arrayList.add(SplashScreen.track.spmD);
            arrayList.add(getContext().getString(2131891185));
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
            return;
        }
        if (i11 == 4) {
            arrayList.add(SplashScreen.track.spmD);
            arrayList.add(getContext().getString(2131891274));
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
            return;
        }
        if (i11 == 5) {
            arrayList.add(SplashScreen.track.spmD);
            arrayList.add(getContext().getString(2131891274));
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
            return;
        }
        if (i11 == 6) {
            arrayList.add(SplashScreen.track.spmD);
            arrayList.add(getContext().getString(2131891274));
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
            return;
        }
        if (i11 == 2) {
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
        } else {
            while (i10 < 3) {
                arrayList.add("00");
                i10++;
            }
        }
    }

    public void addCountDownTimerListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14566893")) {
            iSurgeon.surgeon$dispatch("14566893", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f9484q;
            if (arrayList.contains(aVar)) {
                return;
            }
            arrayList.add(aVar);
        }
    }

    public void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "391396339")) {
            iSurgeon.surgeon$dispatch("391396339", new Object[]{this});
            return;
        }
        b bVar = this.f9478k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878778524")) {
            iSurgeon.surgeon$dispatch("1878778524", new Object[]{this, canvas});
        } else {
            super.draw(canvas);
            this.mCountDownViewBehavior.b(this, canvas, this.f9479l);
        }
    }

    public void finalize() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774744113")) {
            iSurgeon.surgeon$dispatch("-1774744113", new Object[]{this});
            return;
        }
        try {
            b bVar = this.f9478k;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception unused) {
        }
    }

    public void invalidate(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982273906")) {
            iSurgeon.surgeon$dispatch("982273906", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.mCountDownViewBehavior.a(getContext(), j10, this.f9479l);
            invalidate();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "329219551")) {
            iSurgeon.surgeon$dispatch("329219551", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        if (this.f9482o >= System.currentTimeMillis()) {
            onResume();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1937824066")) {
            iSurgeon.surgeon$dispatch("1937824066", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            onPause();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901475646")) {
            iSurgeon.surgeon$dispatch("901475646", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        qi.b bVar = this.mCountDownViewBehavior;
        ArrayList arrayList = this.f9479l;
        int iC = bVar.c(arrayList);
        if (mode != Integer.MIN_VALUE) {
            iC = Math.max(iC, size);
        }
        if (mode2 != 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(this.mCountDownViewBehavior.d(arrayList), 1073741824);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iC, 1073741824), i11);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404721798")) {
            iSurgeon.surgeon$dispatch("1404721798", new Object[]{this});
            return;
        }
        b bVar = this.f9478k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050478015")) {
            iSurgeon.surgeon$dispatch("-2050478015", new Object[]{this});
        } else {
            startCountDown(this.f9482o - System.currentTimeMillis());
        }
    }

    public void removeCountDownTimeListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214684504")) {
            iSurgeon.surgeon$dispatch("-214684504", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f9484q;
            if (arrayList.contains(aVar)) {
                arrayList.remove(aVar);
            }
        }
    }

    public void setCountDownTimer(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331636472")) {
            iSurgeon.surgeon$dispatch("-1331636472", new Object[]{this, bVar});
        } else {
            this.f9478k = bVar;
        }
    }

    public void setCountDownViewBehavior(qi.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903710054")) {
            iSurgeon.surgeon$dispatch("1903710054", new Object[]{this, bVar});
            return;
        }
        this.mCountDownViewBehavior = bVar;
        a();
        requestLayout();
    }

    public void setCountDownViewBehaviorType(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722713066")) {
            iSurgeon.surgeon$dispatch("-1722713066", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (this.f9483p == i10) {
                return;
            }
            this.f9483p = i10;
            this.mCountDownViewBehavior = c.a(this.f9477j, this.f9476i).l(i10).i(this.f9481n).e(this.f9480m).j(this.f9475h).f(this.f9470c).g(this.f9471d).h(this.f9474g).k(this.f9468a).d(getContext()).b();
            a();
            requestLayout();
        }
    }

    public void setDayBold(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922488890")) {
            iSurgeon.surgeon$dispatch("-1922488890", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof j) {
            ((j) bVar).w(z10);
            postInvalidate();
        }
    }

    public void setFontFamily(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89903362")) {
            iSurgeon.surgeon$dispatch("-89903362", new Object[]{this, typeface});
        } else {
            this.f9477j.setTypeface(typeface);
        }
    }

    public void setGap(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140120330")) {
            iSurgeon.surgeon$dispatch("140120330", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 < 0 || this.f9481n == i10) {
            return;
        }
        this.f9481n = i10;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).o(i10);
            postInvalidate();
        }
    }

    public void setItemRadius(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972983149")) {
            iSurgeon.surgeon$dispatch("972983149", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 < 0 || this.f9480m == i10) {
            return;
        }
        this.f9480m = i10;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).k(i10);
            postInvalidate();
        }
    }

    public void setShowTextBackground(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832372527")) {
            iSurgeon.surgeon$dispatch("-832372527", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f9475h = z10;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).p(z10);
        }
    }

    public void setSplitBold(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126547516")) {
            iSurgeon.surgeon$dispatch("-2126547516", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof j) {
            ((j) bVar).x(z10);
            postInvalidate();
        }
    }

    public void setSplitTextColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294057892")) {
            iSurgeon.surgeon$dispatch("1294057892", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f9468a = i10;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof d) {
            ((d) bVar).q(i10);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249093404")) {
            iSurgeon.surgeon$dispatch("1249093404", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f9475h = true;
        if (this.f9469b != i10) {
            this.f9469b = i10;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).p(true);
            }
            this.f9476i.setColor(this.f9469b);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575855638")) {
            iSurgeon.surgeon$dispatch("-575855638", new Object[]{this, Integer.valueOf(i10)});
        } else if (this.f9472e != i10) {
            this.f9472e = i10;
            this.f9477j.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextSize(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486095731")) {
            iSurgeon.surgeon$dispatch("486095731", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        if (f10 < 0.0f) {
            return;
        }
        float f11 = getResources().getDisplayMetrics().density;
        if (f11 <= 0.0f) {
            f11 = 160.0f;
        }
        int i10 = (int) ((f10 * f11) + 0.5f);
        if (this.f9473f != i10) {
            this.f9473f = i10;
            this.f9477j.setTextSize(i10);
            if (this.f9475h) {
                this.f9476i.setTextSize(this.f9473f);
            }
            postInvalidate();
        }
    }

    public void setTextSizeByPx(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720447979")) {
            iSurgeon.surgeon$dispatch("-1720447979", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 >= 0 && this.f9473f != i10) {
            this.f9473f = i10;
            this.f9477j.setTextSize(i10);
            if (this.f9475h) {
                this.f9476i.setTextSize(this.f9473f);
            }
            postInvalidate();
        }
    }

    public void setTimeBold(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132710229")) {
            iSurgeon.surgeon$dispatch("-2132710229", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        Paint paint = this.f9477j;
        if (paint != null) {
            paint.setFakeBoldText(z10);
            postInvalidate();
        }
    }

    public void setUnitBackgroundColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839043227")) {
            iSurgeon.surgeon$dispatch("-1839043227", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f9475h = true;
        if (this.f9470c != i10) {
            this.f9470c = i10;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).p(true);
                ((qi.a) this.mCountDownViewBehavior).l(this.f9470c);
            }
            postInvalidate();
        }
    }

    public void setUnitColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476952435")) {
            iSurgeon.surgeon$dispatch("1476952435", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (this.f9471d != i10) {
            this.f9471d = i10;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).m(i10);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSize(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048816105")) {
            iSurgeon.surgeon$dispatch("-1048816105", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        if (f10 < 0.0f) {
            return;
        }
        float f11 = getResources().getDisplayMetrics().density;
        if (f11 <= 0.0f) {
            f11 = 160.0f;
        }
        int i10 = (int) ((f10 * f11) + 0.5f);
        if (this.f9474g != i10) {
            this.f9474g = i10;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).n(i10);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSizeByPx(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142868807")) {
            iSurgeon.surgeon$dispatch("-1142868807", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 >= 0 && this.f9474g != i10) {
            this.f9474g = i10;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).n(i10);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579001413")) {
            iSurgeon.surgeon$dispatch("-1579001413", new Object[]{this, Long.valueOf(j10)});
        } else {
            this.mCountDownViewBehavior.a(getContext(), j10, this.f9479l);
        }
    }

    public void startCountDown(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727503290")) {
            iSurgeon.surgeon$dispatch("-1727503290", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        if (j10 < 0) {
            return;
        }
        b bVar = this.f9478k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f9482o = System.currentTimeMillis() + j10;
        b bVar2 = new b(j10, this);
        this.f9478k = bVar2;
        bVar2.start();
    }

    public void startCountDownByTargetTime(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200575717")) {
            iSurgeon.surgeon$dispatch("-1200575717", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        if (j10 < System.currentTimeMillis()) {
            return;
        }
        b bVar = this.f9478k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f9482o = j10;
        b bVar2 = new b(this.f9482o - System.currentTimeMillis(), this);
        this.f9478k = bVar2;
        bVar2.start();
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9479l = new ArrayList();
        this.f9481n = 0;
        this.f9484q = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Z2);
        this.f9469b = typedArrayObtainStyledAttributes.getColor(9, Color.parseColor("#e62e04"));
        this.f9475h = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.f9470c = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.f9471d = typedArrayObtainStyledAttributes.getColor(2, -16777216);
        this.f9468a = typedArrayObtainStyledAttributes.getColor(3, -16777216);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f9472e = typedArrayObtainStyledAttributes.getColor(10, -1);
        String string = typedArrayObtainStyledAttributes.getString(7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, getResources().getDimensionPixelOffset(2131165500));
        this.f9473f = dimensionPixelSize;
        this.f9474g = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f9480m = getResources().getDimensionPixelOffset(2131165501);
        this.f9483p = typedArrayObtainStyledAttributes.getInt(0, 0);
        ISurgeon iSurgeon = $surgeonFlag;
        this.f9481n = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, (int) (InstrumentAPI.support(iSurgeon, "2012985874") ? ((Float) iSurgeon.surgeon$dispatch("2012985874", new Object[]{context, Float.valueOf(2.0f)})).floatValue() : o.b(context, 1, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f9476i = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f9469b);
        paint.setTextSize(this.f9473f);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f9477j = paint2;
        paint2.setColor(this.f9472e);
        paint2.setTextSize(this.f9473f);
        paint2.setAntiAlias(true);
        if (z10) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        this.mCountDownViewBehavior = c.a(paint2, paint).l(this.f9483p).i(this.f9481n).e(this.f9480m).j(this.f9475h).f(this.f9470c).g(this.f9471d).h(this.f9474g).k(this.f9468a).b();
        a();
    }

    public void setCountDownViewBehavior(int i10, qi.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425999523")) {
            iSurgeon.surgeon$dispatch("1425999523", new Object[]{this, Integer.valueOf(i10), aVar});
            return;
        }
        this.f9483p = i10;
        this.mCountDownViewBehavior = c.a(this.f9477j, this.f9476i).i(this.f9481n).e(this.f9480m).j(this.f9475h).f(this.f9470c).g(this.f9471d).h(this.f9474g).k(this.f9468a).c(aVar);
        a();
        requestLayout();
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }
}
