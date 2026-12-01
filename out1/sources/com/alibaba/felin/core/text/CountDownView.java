package com.alibaba.felin.core.text;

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
import com.ahe.android.hybridengine.widget.o;
import com.aliexpress.app.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CountDownView extends View {
    public static final String LOG_TAG = "CountDownView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f10217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f10218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f10219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f10220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f10224l;
    protected List<String> list;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f10225m;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<CountDownView> f10226a;

        public final void a(long j10) {
            CountDownView countDownView = this.f10226a.get();
            if (countDownView == null) {
                cancel();
                return;
            }
            countDownView.invalidate(j10);
            if (countDownView.f10225m != null) {
                for (int i10 = 0; i10 < countDownView.f10225m.size(); i10++) {
                    ((a) countDownView.f10225m.get(i10)).a();
                }
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            a(0L);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j10) {
            a(j10);
        }
    }

    public CountDownView(Context context) {
        this(context, null);
    }

    public void addCountDownTimerListener(a aVar) {
        if (aVar != null) {
            ArrayList arrayList = this.f10225m;
            if (arrayList.contains(aVar)) {
                return;
            }
            arrayList.add(aVar);
        }
    }

    public void cancel() {
        b bVar = this.f10220h;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f10;
        super.draw(canvas);
        if (this.list.size() == 0) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        canvas.save();
        Rect rect = this.f10219g;
        int i10 = 0;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint paint = this.f10218f;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f11 = measuredHeight;
        float f12 = f11 - fontMetrics.bottom;
        float f13 = fontMetrics.top;
        float f14 = 2.0f;
        float f15 = ((f12 + f13) / 2.0f) - f13;
        canvas.translate(0.0f, f15);
        int i11 = this.f10223k;
        float f16 = i11;
        while (i10 < this.list.size()) {
            String str = this.list.get(i10);
            float fMeasureText = paint.measureText(str);
            float fMeasureText2 = (this.f10222j - paint.measureText(":")) / f14;
            boolean z10 = this.f10216d;
            Paint paint2 = this.f10217e;
            if (z10) {
                int i12 = ((int) f16) - i11;
                rect.left = i12;
                rect.right = (i11 * 2) + i12 + ((int) fMeasureText);
                RectF rectF = new RectF(rect);
                canvas.translate(0.0f, -f15);
                int i13 = this.f10221i;
                canvas.drawRoundRect(rectF, i13, i13, paint2);
                f10 = 0.0f;
                canvas.translate(0.0f, f15);
            } else {
                f10 = 0.0f;
            }
            canvas.drawText(str, f16, f10, paint);
            if (i10 != this.list.size() - 1) {
                if (this.f10216d) {
                    canvas.drawText(":", f16 + fMeasureText + i11 + fMeasureText2, (-f15) / 12.0f, paint2);
                } else {
                    canvas.drawText(":", f16 + fMeasureText + i11 + fMeasureText2, (-f15) / 12.0f, paint);
                }
            }
            f16 += fMeasureText + i11 + this.f10222j + i11;
            i10++;
            rect = rect;
            f14 = 2.0f;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f11, f15);
    }

    public void finalize() throws Throwable {
        try {
            b bVar = this.f10220h;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void invalidate(long j10) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = this.list.size();
        int i12 = this.f10223k;
        Paint paint = this.f10218f;
        int iMax = 0;
        if (size2 != 0) {
            int iMeasureText = 0;
            while (iMax < this.list.size()) {
                iMeasureText += (int) paint.measureText(this.list.get(iMax));
                iMax++;
            }
            float fMax = Math.max(paint.measureText(":"), (paint.measureText(q.FORCE_ONLINE_FAILED) + (i12 * 2)) / 4.0f);
            this.f10222j = fMax;
            iMax = (size2 * 2 * i12) + ((size2 - 1) * ((int) fMax)) + iMeasureText;
        }
        if (mode != Integer.MIN_VALUE) {
            iMax = Math.max(iMax, size);
        }
        if (mode2 != 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec((i12 * 2) + ((int) Math.abs(paint.getFontMetrics().ascent)), 1073741824);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), i11);
    }

    public void onPause() {
        b bVar = this.f10220h;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        startCountDown(this.f10224l - System.currentTimeMillis());
    }

    public void setTextBackgroundColor(@ColorInt int i10) {
        this.f10216d = true;
        if (this.f10213a != i10) {
            this.f10213a = i10;
            this.f10217e.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i10) {
        if (this.f10214b != i10) {
            this.f10214b = i10;
            this.f10218f.setColor(i10);
            postInvalidate();
        }
    }

    public void setTextSize(float f10) {
        if (f10 < 0.0f) {
            return;
        }
        float f11 = getResources().getDisplayMetrics().density;
        if (f11 <= 0.0f) {
            f11 = 160.0f;
        }
        int i10 = (int) ((f10 * f11) + 0.5f);
        if (this.f10215c != i10) {
            this.f10215c = i10;
            this.f10218f.setTextSize(i10);
            if (this.f10216d) {
                this.f10217e.setTextSize(this.f10215c);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j10) {
    }

    public void startCountDown(long j10) {
        b bVar = this.f10220h;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f10224l = System.currentTimeMillis() + j10;
        b bVar2 = new b(j10, 1000L);
        bVar2.f10226a = new WeakReference<>(this);
        setUpViewWidth(j10);
        this.f10220h = bVar2;
        bVar2.start();
    }

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10219g = new Rect();
        this.list = new ArrayList();
        this.f10222j = 0.0f;
        this.f10223k = 0;
        this.f10225m = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.o0);
        this.f10213a = typedArrayObtainStyledAttributes.getColor(10, Color.parseColor("#e62e04"));
        this.f10216d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f10214b = typedArrayObtainStyledAttributes.getColor(11, getResources().getColor(R.color.white));
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f10215c = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, getResources().getDimensionPixelOffset(2131165503));
        this.f10221i = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelOffset(2131165504));
        this.f10223k = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) o.b(context, 1, 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f10217e = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f10213a);
        paint.setTextSize(this.f10215c);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f10218f = paint2;
        paint2.setColor(this.f10214b);
        paint2.setTextSize(this.f10215c);
        paint2.setAntiAlias(true);
        if (z10) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        for (int i10 = 0; i10 < 3; i10++) {
            this.list.add("00");
        }
    }

    public CountDownView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet);
    }
}
