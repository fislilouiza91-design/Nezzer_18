package com.alibaba.felin.core.countdown;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.credentials.e;
import com.ahe.android.hybridengine.widget.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.taobao.analysis.v3.Constants;
import com.uc.webview.export.extension.UCCore;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinCountDownView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DAYS_MILL = 86400000;
    public static final long HOURS_MILL = 3600000;
    public static final String LOG_TAG = "FelinCountDownView";
    public static final long MIN_MILL = 60000;
    public static final long SECONDS_MILL = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f11566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f11567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f11568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f11569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f11570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11571l;
    protected List<String> list;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f11574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f11575p;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<FelinCountDownView> f11576a;

        public final void a(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-908914034")) {
                iSurgeon.surgeon$dispatch("-908914034", new Object[]{this, Long.valueOf(j12)});
                return;
            }
            FelinCountDownView felinCountDownView = this.f11576a.get();
            if (felinCountDownView == null) {
                cancel();
                return;
            }
            felinCountDownView.invalidate(felinCountDownView.getContext(), j12);
            if (felinCountDownView.f11575p != null) {
                for (int i12 = 0; i12 < felinCountDownView.f11575p.size(); i12++) {
                    ((a) felinCountDownView.f11575p.get(i12)).a();
                }
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2066156065")) {
                iSurgeon.surgeon$dispatch("2066156065", new Object[]{this});
            } else {
                a(0L);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1480598259")) {
                iSurgeon.surgeon$dispatch("-1480598259", new Object[]{this, Long.valueOf(j12)});
            } else {
                a(j12);
            }
        }
    }

    public FelinCountDownView(Context context) {
        this(context, null);
    }

    public final String a(Context context, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819534467")) {
            return (String) iSurgeon.surgeon$dispatch("-1819534467", new Object[]{this, context, Long.valueOf(j12), Boolean.FALSE, Boolean.TRUE});
        }
        long j13 = j12 / 3600000;
        long j14 = (j12 % 3600000) / 60000;
        long j15 = (j12 % 60000) / 1000;
        return "" + (j13 >= 10 ? String.valueOf(j13) : e.b(j13, "0")) + Constants.Symbol.COLON + (j14 >= 10 ? String.valueOf(j14) : e.b(j14, "0")) + Constants.Symbol.COLON + (j15 >= 10 ? String.valueOf(j15) : e.b(j15, "0"));
    }

    public void addCountDownTimerListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654662743")) {
            iSurgeon.surgeon$dispatch("-1654662743", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f11575p;
            if (arrayList.contains(aVar)) {
                return;
            }
            arrayList.add(aVar);
        }
    }

    public void cancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256834475")) {
            iSurgeon.surgeon$dispatch("-1256834475", new Object[]{this});
            return;
        }
        b bVar = this.f11570k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f12;
        int i12 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-311110150")) {
            iSurgeon.surgeon$dispatch("-311110150", new Object[]{this, canvas});
            return;
        }
        super.draw(canvas);
        if (this.list.size() == 0) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        canvas.save();
        Rect rect = this.f11569j;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint paint = this.f11567h;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f13 = measuredHeight;
        float f14 = f13 - fontMetrics.bottom;
        float f15 = fontMetrics.top;
        float f16 = 2.0f;
        float f17 = ((f14 + f15) / 2.0f) - f15;
        canvas.translate(0.0f, f17);
        int i13 = this.f11573n;
        float f18 = i13;
        while (i12 < this.list.size()) {
            String str = this.list.get(i12);
            float fMeasureText = paint.measureText(str);
            float fMeasureText2 = (this.f11572m - paint.measureText(Constants.Symbol.COLON)) / f16;
            boolean z12 = this.f11565f;
            Paint paint2 = this.f11566g;
            if (z12) {
                paint2.setStrokeWidth(1.0f);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setColor(this.f11562c);
                int i14 = ((int) f18) - i13;
                rect.left = i14;
                rect.right = (i13 * 2) + i14 + ((int) fMeasureText);
                RectF rectF = new RectF(rect);
                canvas.translate(0.0f, -f17);
                int i15 = this.f11562c;
                int i16 = this.f11571l;
                if (i15 != 0) {
                    canvas.drawRoundRect(rectF, i16, i16, paint2);
                }
                paint2.setStyle(Paint.Style.FILL);
                paint2.setStrokeWidth(0.0f);
                paint2.setColor(this.f11560a);
                canvas.drawRoundRect(new RectF(rect.left + 1, rect.top + 1, rect.right - 1, rect.bottom - 1), i16, i16, paint2);
                f12 = 0.0f;
                canvas.translate(0.0f, f17);
            } else {
                fMeasureText = fMeasureText;
                f12 = 0.0f;
            }
            canvas.drawText(str, f18, f12, paint);
            if (i12 != this.list.size() - 1) {
                boolean z13 = this.f11565f;
                Paint paint3 = this.f11568i;
                if (z13) {
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setStrokeWidth(f12);
                    paint2.setColor(this.f11562c);
                    canvas.drawText(Constants.Symbol.COLON, f18 + fMeasureText + i13 + fMeasureText2, (-f17) / 12.0f, paint3);
                } else {
                    canvas.drawText(Constants.Symbol.COLON, f18 + fMeasureText + i13 + fMeasureText2, (-f17) / 12.0f, paint3);
                }
            }
            f18 += fMeasureText + i13 + this.f11572m + i13;
            i12++;
            f13 = f13;
            f16 = 2.0f;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f13, f17);
    }

    public void finalize() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881624143")) {
            iSurgeon.surgeon$dispatch("-881624143", new Object[]{this});
            return;
        }
        try {
            b bVar = this.f11570k;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public int getmBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772076238") ? ((Integer) iSurgeon.surgeon$dispatch("772076238", new Object[]{this})).intValue() : this.f11562c;
    }

    public void invalidate(Context context, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755263472")) {
            iSurgeon.surgeon$dispatch("1755263472", new Object[]{this, context, Long.valueOf(j12)});
            return;
        }
        String[] strArrSplit = a(context, j12).split(Constants.Symbol.COLON);
        this.list.clear();
        this.list.addAll(Arrays.asList(strArrSplit));
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int iMax;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516103196")) {
            iSurgeon.surgeon$dispatch("516103196", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1993647463");
        int i14 = this.f11573n;
        Paint paint = this.f11567h;
        if (zSupport) {
            iMax = ((Integer) iSurgeon2.surgeon$dispatch("1993647463", new Object[]{this})).intValue();
        } else {
            int size2 = this.list.size();
            if (size2 == 0) {
                iMax = 0;
            } else {
                int iMeasureText = 0;
                for (int i15 = 0; i15 < this.list.size(); i15++) {
                    iMeasureText += (int) paint.measureText(this.list.get(i15));
                }
                float fMax = Math.max(paint.measureText(Constants.Symbol.COLON), (paint.measureText("22") + (i14 * 2)) / 4.0f);
                this.f11572m = fMax;
                iMax = (size2 * 2 * i14) + ((size2 - 1) * ((int) fMax)) + iMeasureText + 8;
            }
        }
        if (mode != Integer.MIN_VALUE) {
            iMax = Math.max(iMax, size);
        }
        if (mode2 != 1073741824) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            i13 = View.MeasureSpec.makeMeasureSpec(InstrumentAPI.support(iSurgeon3, "111902716") ? ((Integer) iSurgeon3.surgeon$dispatch("111902716", new Object[]{this})).intValue() : ((int) Math.abs(paint.getFontMetrics().ascent)) + (i14 * 2), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMax, UCCore.VERIFY_POLICY_QUICK), i13);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849174116")) {
            iSurgeon.surgeon$dispatch("1849174116", new Object[]{this});
            return;
        }
        b bVar = this.f11570k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157358045")) {
            iSurgeon.surgeon$dispatch("-1157358045", new Object[]{this});
        } else {
            startCountDown(this.f11574o - System.currentTimeMillis());
        }
    }

    public void setSplitTextColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610662650")) {
            iSurgeon.surgeon$dispatch("-1610662650", new Object[]{this, Integer.valueOf(i12)});
        } else if (this.f11564e != i12) {
            this.f11564e = i12;
            this.f11568i.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989464326")) {
            iSurgeon.surgeon$dispatch("-989464326", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.f11565f = true;
        if (this.f11560a != i12) {
            this.f11560a = i12;
            this.f11566g.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551592632")) {
            iSurgeon.surgeon$dispatch("-1551592632", new Object[]{this, Integer.valueOf(i12)});
        } else if (this.f11561b != i12) {
            this.f11561b = i12;
            this.f11567h.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextSize(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424451669")) {
            iSurgeon.surgeon$dispatch("1424451669", new Object[]{this, Float.valueOf(f12)});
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
        if (this.f11563d != i12) {
            this.f11563d = i12;
            this.f11567h.setTextSize(i12);
            this.f11568i.setTextSize(this.f11563d);
            if (this.f11565f) {
                this.f11566g.setTextSize(this.f11563d);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(Context context, long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596906183")) {
            iSurgeon.surgeon$dispatch("1596906183", new Object[]{this, context, Long.valueOf(j12)});
            return;
        }
        String[] strArrSplit = a(context, j12).split(Constants.Symbol.COLON);
        this.list.clear();
        this.list.addAll(Arrays.asList(strArrSplit));
    }

    public void setmBorderColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915828884")) {
            iSurgeon.surgeon$dispatch("915828884", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f11562c = i12;
        }
    }

    public void startCountDown(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187083300")) {
            iSurgeon.surgeon$dispatch("1187083300", new Object[]{this, Long.valueOf(j12)});
            return;
        }
        b bVar = this.f11570k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f11574o = System.currentTimeMillis() + j12;
        b bVar2 = new b(j12, 1000L);
        WeakReference<FelinCountDownView> weakReference = new WeakReference<>(this);
        bVar2.f11576a = weakReference;
        setUpViewWidth(weakReference.get().getContext(), j12);
        this.f11570k = bVar2;
        bVar2.start();
    }

    public FelinCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11569j = new Rect();
        this.list = new ArrayList();
        this.f11572m = 0.0f;
        this.f11573n = 0;
        this.f11575p = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25063o0);
        this.f11560a = typedArrayObtainStyledAttributes.getColor(10, Color.parseColor("#e62e04"));
        this.f11565f = typedArrayObtainStyledAttributes.getBoolean(8, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int color = typedArrayObtainStyledAttributes.getColor(11, getResources().getColor(R.color.white));
        this.f11561b = color;
        this.f11564e = typedArrayObtainStyledAttributes.getColor(9, color);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f11563d = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, getResources().getDimensionPixelOffset(2131165503));
        this.f11571l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelOffset(2131165504));
        ISurgeon iSurgeon = $surgeonFlag;
        this.f11573n = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) (InstrumentAPI.support(iSurgeon, "1676832624") ? ((Float) iSurgeon.surgeon$dispatch("1676832624", new Object[]{context, Float.valueOf(2.0f)})).floatValue() : o.b(context, 1, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f11566g = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f11560a);
        paint.setTextSize(this.f11563d);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f11567h = paint2;
        paint2.setColor(this.f11561b);
        paint2.setTextSize(this.f11563d);
        paint2.setAntiAlias(true);
        if (z12) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        Paint paint3 = new Paint();
        this.f11568i = paint3;
        paint3.setColor(this.f11564e);
        paint3.setTextSize(this.f11563d);
        paint3.setAntiAlias(true);
        if (z12) {
            paint3.setFakeBoldText(true);
        }
        if (string != null) {
            paint3.setTypeface(Typeface.create(string, 0));
        }
        for (int i12 = 0; i12 < 3; i12++) {
            this.list.add("00");
        }
    }

    public FelinCountDownView(Context context, AttributeSet attributeSet, int i12) {
        this(context, attributeSet);
    }
}
