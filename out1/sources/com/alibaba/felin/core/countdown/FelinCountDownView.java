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
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class FelinCountDownView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DAYS_MILL = 86400000;
    public static final long HOURS_MILL = 3600000;
    public static final String LOG_TAG = "FelinCountDownView";
    public static final long MIN_MILL = 60000;
    public static final long SECONDS_MILL = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f9457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f9458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f9459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f9460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f9461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9462l;
    protected List<String> list;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f9464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f9465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f9466p;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<FelinCountDownView> f9467a;

        public final void a(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-908914034")) {
                iSurgeon.surgeon$dispatch("-908914034", new Object[]{this, Long.valueOf(j10)});
                return;
            }
            FelinCountDownView felinCountDownView = this.f9467a.get();
            if (felinCountDownView == null) {
                cancel();
                return;
            }
            felinCountDownView.invalidate(felinCountDownView.getContext(), j10);
            if (felinCountDownView.f9466p != null) {
                for (int i10 = 0; i10 < felinCountDownView.f9466p.size(); i10++) {
                    ((a) felinCountDownView.f9466p.get(i10)).a();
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
        public final void onTick(long j10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1480598259")) {
                iSurgeon.surgeon$dispatch("-1480598259", new Object[]{this, Long.valueOf(j10)});
            } else {
                a(j10);
            }
        }
    }

    public FelinCountDownView(Context context) {
        this(context, null);
    }

    public final String a(Context context, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1819534467")) {
            return (String) iSurgeon.surgeon$dispatch("-1819534467", new Object[]{this, context, Long.valueOf(j10), Boolean.FALSE, Boolean.TRUE});
        }
        long j11 = j10 / HOURS_MILL;
        long j12 = (j10 % HOURS_MILL) / MIN_MILL;
        long j13 = (j10 % MIN_MILL) / 1000;
        return CodeInputView.EMPTY_TEXT + (j11 >= 10 ? String.valueOf(j11) : e.b(j11, SplashScreen.track.spmD)) + ":" + (j12 >= 10 ? String.valueOf(j12) : e.b(j12, SplashScreen.track.spmD)) + ":" + (j13 >= 10 ? String.valueOf(j13) : e.b(j13, SplashScreen.track.spmD));
    }

    public void addCountDownTimerListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1654662743")) {
            iSurgeon.surgeon$dispatch("-1654662743", new Object[]{this, aVar});
        } else if (aVar != null) {
            ArrayList arrayList = this.f9466p;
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
        b bVar = this.f9461k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f10;
        int i10 = 0;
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
        Rect rect = this.f9460j;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint paint = this.f9458h;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f11 = measuredHeight;
        float f12 = f11 - fontMetrics.bottom;
        float f13 = fontMetrics.top;
        float f14 = 2.0f;
        float f15 = ((f12 + f13) / 2.0f) - f13;
        canvas.translate(0.0f, f15);
        int i11 = this.f9464n;
        float f16 = i11;
        while (i10 < this.list.size()) {
            String str = this.list.get(i10);
            float fMeasureText = paint.measureText(str);
            float fMeasureText2 = (this.f9463m - paint.measureText(":")) / f14;
            boolean z10 = this.f9456f;
            Paint paint2 = this.f9457g;
            if (z10) {
                paint2.setStrokeWidth(1.0f);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setColor(this.f9453c);
                int i12 = ((int) f16) - i11;
                rect.left = i12;
                rect.right = (i11 * 2) + i12 + ((int) fMeasureText);
                RectF rectF = new RectF(rect);
                canvas.translate(0.0f, -f15);
                int i13 = this.f9453c;
                int i14 = this.f9462l;
                if (i13 != 0) {
                    canvas.drawRoundRect(rectF, i14, i14, paint2);
                }
                paint2.setStyle(Paint.Style.FILL);
                paint2.setStrokeWidth(0.0f);
                paint2.setColor(this.f9451a);
                canvas.drawRoundRect(new RectF(rect.left + 1, rect.top + 1, rect.right - 1, rect.bottom - 1), i14, i14, paint2);
                f10 = 0.0f;
                canvas.translate(0.0f, f15);
            } else {
                fMeasureText = fMeasureText;
                f10 = 0.0f;
            }
            canvas.drawText(str, f16, f10, paint);
            if (i10 != this.list.size() - 1) {
                boolean z11 = this.f9456f;
                Paint paint3 = this.f9459i;
                if (z11) {
                    paint2.setStyle(Paint.Style.FILL);
                    paint2.setStrokeWidth(f10);
                    paint2.setColor(this.f9453c);
                    canvas.drawText(":", f16 + fMeasureText + i11 + fMeasureText2, (-f15) / 12.0f, paint3);
                } else {
                    canvas.drawText(":", f16 + fMeasureText + i11 + fMeasureText2, (-f15) / 12.0f, paint3);
                }
            }
            f16 += fMeasureText + i11 + this.f9463m + i11;
            i10++;
            f11 = f11;
            f14 = 2.0f;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f11, f15);
    }

    public void finalize() throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-881624143")) {
            iSurgeon.surgeon$dispatch("-881624143", new Object[]{this});
            return;
        }
        try {
            b bVar = this.f9461k;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public int getmBorderColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "772076238") ? ((Integer) iSurgeon.surgeon$dispatch("772076238", new Object[]{this})).intValue() : this.f9453c;
    }

    public void invalidate(Context context, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755263472")) {
            iSurgeon.surgeon$dispatch("1755263472", new Object[]{this, context, Long.valueOf(j10)});
            return;
        }
        String[] strArrSplit = a(context, j10).split(":");
        this.list.clear();
        this.list.addAll(Arrays.asList(strArrSplit));
        invalidate();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iMax;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516103196")) {
            iSurgeon.surgeon$dispatch("516103196", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1993647463");
        int i12 = this.f9464n;
        Paint paint = this.f9458h;
        if (zSupport) {
            iMax = ((Integer) iSurgeon2.surgeon$dispatch("1993647463", new Object[]{this})).intValue();
        } else {
            int size2 = this.list.size();
            if (size2 == 0) {
                iMax = 0;
            } else {
                int iMeasureText = 0;
                for (int i13 = 0; i13 < this.list.size(); i13++) {
                    iMeasureText += (int) paint.measureText(this.list.get(i13));
                }
                float fMax = Math.max(paint.measureText(":"), (paint.measureText(q.FORCE_ONLINE_FAILED) + (i12 * 2)) / 4.0f);
                this.f9463m = fMax;
                iMax = (size2 * 2 * i12) + ((size2 - 1) * ((int) fMax)) + iMeasureText + 8;
            }
        }
        if (mode != Integer.MIN_VALUE) {
            iMax = Math.max(iMax, size);
        }
        if (mode2 != 1073741824) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            i11 = View.MeasureSpec.makeMeasureSpec(InstrumentAPI.support(iSurgeon3, "111902716") ? ((Integer) iSurgeon3.surgeon$dispatch("111902716", new Object[]{this})).intValue() : ((int) Math.abs(paint.getFontMetrics().ascent)) + (i12 * 2), 1073741824);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), i11);
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1849174116")) {
            iSurgeon.surgeon$dispatch("1849174116", new Object[]{this});
            return;
        }
        b bVar = this.f9461k;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1157358045")) {
            iSurgeon.surgeon$dispatch("-1157358045", new Object[]{this});
        } else {
            startCountDown(this.f9465o - System.currentTimeMillis());
        }
    }

    public void setSplitTextColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1610662650")) {
            iSurgeon.surgeon$dispatch("-1610662650", new Object[]{this, Integer.valueOf(i10)});
        } else if (this.f9455e != i10) {
            this.f9455e = i10;
            this.f9459i.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989464326")) {
            iSurgeon.surgeon$dispatch("-989464326", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f9456f = true;
        if (this.f9451a != i10) {
            this.f9451a = i10;
            this.f9457g.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1551592632")) {
            iSurgeon.surgeon$dispatch("-1551592632", new Object[]{this, Integer.valueOf(i10)});
        } else if (this.f9452b != i10) {
            this.f9452b = i10;
            this.f9458h.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextSize(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1424451669")) {
            iSurgeon.surgeon$dispatch("1424451669", new Object[]{this, Float.valueOf(f10)});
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
        if (this.f9454d != i10) {
            this.f9454d = i10;
            this.f9458h.setTextSize(i10);
            this.f9459i.setTextSize(this.f9454d);
            if (this.f9456f) {
                this.f9457g.setTextSize(this.f9454d);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(Context context, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1596906183")) {
            iSurgeon.surgeon$dispatch("1596906183", new Object[]{this, context, Long.valueOf(j10)});
            return;
        }
        String[] strArrSplit = a(context, j10).split(":");
        this.list.clear();
        this.list.addAll(Arrays.asList(strArrSplit));
    }

    public void setmBorderColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "915828884")) {
            iSurgeon.surgeon$dispatch("915828884", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f9453c = i10;
        }
    }

    public void startCountDown(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1187083300")) {
            iSurgeon.surgeon$dispatch("1187083300", new Object[]{this, Long.valueOf(j10)});
            return;
        }
        b bVar = this.f9461k;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f9465o = System.currentTimeMillis() + j10;
        b bVar2 = new b(j10, 1000L);
        WeakReference<FelinCountDownView> weakReference = new WeakReference<>(this);
        bVar2.f9467a = weakReference;
        setUpViewWidth(weakReference.get().getContext(), j10);
        this.f9461k = bVar2;
        bVar2.start();
    }

    public FelinCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9460j = new Rect();
        this.list = new ArrayList();
        this.f9463m = 0.0f;
        this.f9464n = 0;
        this.f9466p = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.o0);
        this.f9451a = typedArrayObtainStyledAttributes.getColor(10, Color.parseColor("#e62e04"));
        this.f9456f = typedArrayObtainStyledAttributes.getBoolean(8, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        int color = typedArrayObtainStyledAttributes.getColor(11, getResources().getColor(R.color.white));
        this.f9452b = color;
        this.f9455e = typedArrayObtainStyledAttributes.getColor(9, color);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f9454d = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, getResources().getDimensionPixelOffset(2131165503));
        this.f9462l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelOffset(2131165504));
        ISurgeon iSurgeon = $surgeonFlag;
        this.f9464n = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) (InstrumentAPI.support(iSurgeon, "1676832624") ? ((Float) iSurgeon.surgeon$dispatch("1676832624", new Object[]{context, Float.valueOf(2.0f)})).floatValue() : o.b(context, 1, 2.0f)));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f9457g = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f9451a);
        paint.setTextSize(this.f9454d);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f9458h = paint2;
        paint2.setColor(this.f9452b);
        paint2.setTextSize(this.f9454d);
        paint2.setAntiAlias(true);
        if (z10) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        Paint paint3 = new Paint();
        this.f9459i = paint3;
        paint3.setColor(this.f9455e);
        paint3.setTextSize(this.f9454d);
        paint3.setAntiAlias(true);
        if (z10) {
            paint3.setFakeBoldText(true);
        }
        if (string != null) {
            paint3.setTypeface(Typeface.create(string, 0));
        }
        for (int i10 = 0; i10 < 3; i10++) {
            this.list.add("00");
        }
    }

    public FelinCountDownView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }
}
