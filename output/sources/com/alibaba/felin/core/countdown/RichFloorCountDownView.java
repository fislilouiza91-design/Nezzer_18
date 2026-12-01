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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.uc.webview.export.extension.UCCore;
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
    public int f11577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11583g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11584h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f11585i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f11586j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f11587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f11588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11589m;
    qi.b mCountDownViewBehavior;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f11591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList f11593q;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<RichFloorCountDownView> f11594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11595b;

        public b(long j12, @NonNull RichFloorCountDownView richFloorCountDownView) {
            super(j12, 500L);
            this.f11595b = 2;
            this.f11594a = new WeakReference<>(richFloorCountDownView);
            richFloorCountDownView.setUpViewWidth(j12);
        }

        public final void a(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1433550800")) {
                iSurgeon.surgeon$dispatch("-1433550800", new Object[]{this, Long.valueOf(j12)});
                return;
            }
            RichFloorCountDownView richFloorCountDownView = this.f11594a.get();
            if (richFloorCountDownView == null) {
                cancel();
                return;
            }
            richFloorCountDownView.invalidate(j12);
            if (richFloorCountDownView.f11593q != null) {
                for (int i12 = 0; i12 < richFloorCountDownView.f11593q.size(); i12++) {
                    ((a) richFloorCountDownView.f11593q.get(i12)).a();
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
        public final void onTick(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1149610543")) {
                iSurgeon.surgeon$dispatch("1149610543", new Object[]{this, Long.valueOf(j12)});
                return;
            }
            int i12 = this.f11595b;
            if (i12 != 2) {
                this.f11595b = i12 + 1;
            } else {
                a(j12);
                this.f11595b--;
            }
        }
    }

    public RichFloorCountDownView(Context context) {
        this(context, null);
    }

    public final void a() {
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742927125")) {
            iSurgeon.surgeon$dispatch("1742927125", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.f11588l;
        arrayList.clear();
        int i13 = this.f11592p;
        if (i13 == 1) {
            arrayList.add("0");
            arrayList.add(getContext().getString(R.string.str_day));
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
            return;
        }
        if (i13 == 4) {
            arrayList.add("0");
            arrayList.add(getContext().getString(R.string.time_d));
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
            return;
        }
        if (i13 == 5) {
            arrayList.add("0");
            arrayList.add(getContext().getString(R.string.time_d));
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
            return;
        }
        if (i13 == 6) {
            arrayList.add("0");
            arrayList.add(getContext().getString(R.string.time_d));
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
            return;
        }
        if (i13 == 2) {
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
        } else {
            while (i12 < 3) {
                arrayList.add("00");
                i12++;
            }
        }
    }

    public void addCountDownTimerListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "14566893")) {
            iSurgeon.surgeon$dispatch("14566893", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f11593q;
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
        b bVar = this.f11587k;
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
            this.mCountDownViewBehavior.b(this, canvas, this.f11588l);
        }
    }

    public void finalize() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774744113")) {
            iSurgeon.surgeon$dispatch("-1774744113", new Object[]{this});
            return;
        }
        try {
            b bVar = this.f11587k;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception unused) {
        }
    }

    public void invalidate(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "982273906")) {
            iSurgeon.surgeon$dispatch("982273906", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.mCountDownViewBehavior.a(getContext(), j12, this.f11588l);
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
        if (this.f11591o >= System.currentTimeMillis()) {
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
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901475646")) {
            iSurgeon.surgeon$dispatch("901475646", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        qi.b bVar = this.mCountDownViewBehavior;
        ArrayList arrayList = this.f11588l;
        int iC = bVar.c(arrayList);
        if (mode != Integer.MIN_VALUE) {
            iC = Math.max(iC, size);
        }
        if (mode2 != 1073741824) {
            i13 = View.MeasureSpec.makeMeasureSpec(this.mCountDownViewBehavior.d(arrayList), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iC, UCCore.VERIFY_POLICY_QUICK), i13);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404721798")) {
            iSurgeon.surgeon$dispatch("1404721798", new Object[]{this});
            return;
        }
        b bVar = this.f11587k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050478015")) {
            iSurgeon.surgeon$dispatch("-2050478015", new Object[]{this});
        } else {
            startCountDown(this.f11591o - System.currentTimeMillis());
        }
    }

    public void removeCountDownTimeListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-214684504")) {
            iSurgeon.surgeon$dispatch("-214684504", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f11593q;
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
            this.f11587k = bVar;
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

    public void setCountDownViewBehaviorType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1722713066")) {
            iSurgeon.surgeon$dispatch("-1722713066", new Object[]{this, Integer.valueOf(i12)});
        } else {
            if (this.f11592p == i12) {
                return;
            }
            this.f11592p = i12;
            this.mCountDownViewBehavior = c.a(this.f11586j, this.f11585i).l(i12).i(this.f11590n).e(this.f11589m).j(this.f11584h).f(this.f11579c).g(this.f11580d).h(this.f11583g).k(this.f11577a).d(getContext()).b();
            a();
            requestLayout();
        }
    }

    public void setDayBold(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1922488890")) {
            iSurgeon.surgeon$dispatch("-1922488890", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof j) {
            ((j) bVar).w(z12);
            postInvalidate();
        }
    }

    public void setFontFamily(Typeface typeface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89903362")) {
            iSurgeon.surgeon$dispatch("-89903362", new Object[]{this, typeface});
        } else {
            this.f11586j.setTypeface(typeface);
        }
    }

    public void setGap(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "140120330")) {
            iSurgeon.surgeon$dispatch("140120330", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0 || this.f11590n == i12) {
            return;
        }
        this.f11590n = i12;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).o(i12);
            postInvalidate();
        }
    }

    public void setItemRadius(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972983149")) {
            iSurgeon.surgeon$dispatch("972983149", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0 || this.f11589m == i12) {
            return;
        }
        this.f11589m = i12;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).k(i12);
            postInvalidate();
        }
    }

    public void setShowTextBackground(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832372527")) {
            iSurgeon.surgeon$dispatch("-832372527", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f11584h = z12;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof qi.a) {
            ((qi.a) bVar).p(z12);
        }
    }

    public void setSplitBold(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2126547516")) {
            iSurgeon.surgeon$dispatch("-2126547516", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof j) {
            ((j) bVar).x(z12);
            postInvalidate();
        }
    }

    public void setSplitTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294057892")) {
            iSurgeon.surgeon$dispatch("1294057892", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f11577a = i12;
        qi.b bVar = this.mCountDownViewBehavior;
        if (bVar instanceof d) {
            ((d) bVar).q(i12);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1249093404")) {
            iSurgeon.surgeon$dispatch("1249093404", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f11584h = true;
        if (this.f11578b != i12) {
            this.f11578b = i12;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).p(true);
            }
            this.f11585i.setColor(this.f11578b);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575855638")) {
            iSurgeon.surgeon$dispatch("-575855638", new Object[]{this, Integer.valueOf(i12)});
        } else if (this.f11581e != i12) {
            this.f11581e = i12;
            this.f11586j.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "486095731")) {
            iSurgeon.surgeon$dispatch("486095731", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        if (f12 < 0.0f) {
            return;
        }
        float f13 = getResources().getDisplayMetrics().density;
        if (f13 <= 0.0f) {
            f13 = 160.0f;
        }
        int i12 = (int) ((f12 * f13) + 0.5f);
        if (this.f11582f != i12) {
            this.f11582f = i12;
            this.f11586j.setTextSize(i12);
            if (this.f11584h) {
                this.f11585i.setTextSize(this.f11582f);
            }
            postInvalidate();
        }
    }

    public void setTextSizeByPx(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720447979")) {
            iSurgeon.surgeon$dispatch("-1720447979", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 >= 0 && this.f11582f != i12) {
            this.f11582f = i12;
            this.f11586j.setTextSize(i12);
            if (this.f11584h) {
                this.f11585i.setTextSize(this.f11582f);
            }
            postInvalidate();
        }
    }

    public void setTimeBold(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2132710229")) {
            iSurgeon.surgeon$dispatch("-2132710229", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        Paint paint = this.f11586j;
        if (paint != null) {
            paint.setFakeBoldText(z12);
            postInvalidate();
        }
    }

    public void setUnitBackgroundColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839043227")) {
            iSurgeon.surgeon$dispatch("-1839043227", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f11584h = true;
        if (this.f11579c != i12) {
            this.f11579c = i12;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).p(true);
                ((qi.a) this.mCountDownViewBehavior).l(this.f11579c);
            }
            postInvalidate();
        }
    }

    public void setUnitColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1476952435")) {
            iSurgeon.surgeon$dispatch("1476952435", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.f11580d != i12) {
            this.f11580d = i12;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).m(i12);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1048816105")) {
            iSurgeon.surgeon$dispatch("-1048816105", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        if (f12 < 0.0f) {
            return;
        }
        float f13 = getResources().getDisplayMetrics().density;
        if (f13 <= 0.0f) {
            f13 = 160.0f;
        }
        int i12 = (int) ((f12 * f13) + 0.5f);
        if (this.f11583g != i12) {
            this.f11583g = i12;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).n(i12);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSizeByPx(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1142868807")) {
            iSurgeon.surgeon$dispatch("-1142868807", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 >= 0 && this.f11583g != i12) {
            this.f11583g = i12;
            qi.b bVar = this.mCountDownViewBehavior;
            if (bVar instanceof qi.a) {
                ((qi.a) bVar).n(i12);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579001413")) {
            iSurgeon.surgeon$dispatch("-1579001413", new Object[]{this, Long.valueOf(j12)});
        } else {
            this.mCountDownViewBehavior.a(getContext(), j12, this.f11588l);
        }
    }

    public void startCountDown(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727503290")) {
            iSurgeon.surgeon$dispatch("-1727503290", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (j12 < 0) {
            return;
        }
        b bVar = this.f11587k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f11591o = System.currentTimeMillis() + j12;
        b bVar2 = new b(j12, this);
        this.f11587k = bVar2;
        bVar2.start();
    }

    public void startCountDownByTargetTime(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200575717")) {
            iSurgeon.surgeon$dispatch("-1200575717", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        if (j12 < System.currentTimeMillis()) {
            return;
        }
        b bVar = this.f11587k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f11591o = j12;
        b bVar2 = new b(this.f11591o - System.currentTimeMillis(), this);
        this.f11587k = bVar2;
        bVar2.start();
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11588l = new ArrayList();
        this.f11590n = 0;
        this.f11593q = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.Z2);
        this.f11578b = typedArrayObtainStyledAttributes.getColor(9, Color.parseColor("#e62e04"));
        this.f11584h = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.f11579c = typedArrayObtainStyledAttributes.getColor(1, 0);
        this.f11580d = typedArrayObtainStyledAttributes.getColor(2, -16777216);
        this.f11577a = typedArrayObtainStyledAttributes.getColor(3, -16777216);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f11581e = typedArrayObtainStyledAttributes.getColor(10, -1);
        String string = typedArrayObtainStyledAttributes.getString(7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, getResources().getDimensionPixelOffset(2131165500));
        this.f11582f = dimensionPixelSize;
        this.f11583g = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f11589m = getResources().getDimensionPixelOffset(2131165501);
        this.f11592p = typedArrayObtainStyledAttributes.getInt(0, 0);
        ISurgeon iSurgeon = $surgeonFlag;
        this.f11590n = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, (int) (InstrumentAPI.support(iSurgeon, "2012985874") ? ((Float) iSurgeon.surgeon$dispatch("2012985874", new Object[]{context, Float.valueOf(2.0f)})).floatValue() : o.b(context, 1, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f11585i = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f11578b);
        paint.setTextSize(this.f11582f);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f11586j = paint2;
        paint2.setColor(this.f11581e);
        paint2.setTextSize(this.f11582f);
        paint2.setAntiAlias(true);
        if (z12) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        this.mCountDownViewBehavior = c.a(paint2, paint).l(this.f11592p).i(this.f11590n).e(this.f11589m).j(this.f11584h).f(this.f11579c).g(this.f11580d).h(this.f11583g).k(this.f11577a).b();
        a();
    }

    public void setCountDownViewBehavior(int i12, qi.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425999523")) {
            iSurgeon.surgeon$dispatch("1425999523", new Object[]{this, Integer.valueOf(i12), aVar});
            return;
        }
        this.f11592p = i12;
        this.mCountDownViewBehavior = c.a(this.f11586j, this.f11585i).i(this.f11590n).e(this.f11589m).j(this.f11584h).f(this.f11579c).g(this.f11580d).h(this.f11583g).k(this.f11577a).c(aVar);
        a();
        requestLayout();
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet, int i12) {
        this(context, attributeSet);
    }
}
