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
import com.taobao.analysis.v3.Constants;
import com.uc.webview.export.extension.UCCore;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CountDownView extends View {
    public static final String LOG_TAG = "CountDownView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f12326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f12327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f12328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f12329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12333l;
    protected List<String> list;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f12334m;

    public interface a {
        void a();
    }

    public static class b extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<CountDownView> f12335a;

        public final void a(long j12) {
            CountDownView countDownView = this.f12335a.get();
            if (countDownView == null) {
                cancel();
                return;
            }
            countDownView.invalidate(j12);
            if (countDownView.f12334m != null) {
                for (int i12 = 0; i12 < countDownView.f12334m.size(); i12++) {
                    ((a) countDownView.f12334m.get(i12)).a();
                }
            }
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            a(0L);
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j12) {
            a(j12);
        }
    }

    public CountDownView(Context context) {
        this(context, null);
    }

    public void addCountDownTimerListener(a aVar) {
        if (aVar != null) {
            ArrayList arrayList = this.f12334m;
            if (arrayList.contains(aVar)) {
                return;
            }
            arrayList.add(aVar);
        }
    }

    public void cancel() {
        b bVar = this.f12329h;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f12;
        super.draw(canvas);
        if (this.list.size() == 0) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        canvas.save();
        Rect rect = this.f12328g;
        int i12 = 0;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint paint = this.f12327f;
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f13 = measuredHeight;
        float f14 = f13 - fontMetrics.bottom;
        float f15 = fontMetrics.top;
        float f16 = 2.0f;
        float f17 = ((f14 + f15) / 2.0f) - f15;
        canvas.translate(0.0f, f17);
        int i13 = this.f12332k;
        float f18 = i13;
        while (i12 < this.list.size()) {
            String str = this.list.get(i12);
            float fMeasureText = paint.measureText(str);
            float fMeasureText2 = (this.f12331j - paint.measureText(Constants.Symbol.COLON)) / f16;
            boolean z12 = this.f12325d;
            Paint paint2 = this.f12326e;
            if (z12) {
                int i14 = ((int) f18) - i13;
                rect.left = i14;
                rect.right = (i13 * 2) + i14 + ((int) fMeasureText);
                RectF rectF = new RectF(rect);
                canvas.translate(0.0f, -f17);
                int i15 = this.f12330i;
                canvas.drawRoundRect(rectF, i15, i15, paint2);
                f12 = 0.0f;
                canvas.translate(0.0f, f17);
            } else {
                f12 = 0.0f;
            }
            canvas.drawText(str, f18, f12, paint);
            if (i12 != this.list.size() - 1) {
                if (this.f12325d) {
                    canvas.drawText(Constants.Symbol.COLON, f18 + fMeasureText + i13 + fMeasureText2, (-f17) / 12.0f, paint2);
                } else {
                    canvas.drawText(Constants.Symbol.COLON, f18 + fMeasureText + i13 + fMeasureText2, (-f17) / 12.0f, paint);
                }
            }
            f18 += fMeasureText + i13 + this.f12331j + i13;
            i12++;
            rect = rect;
            f16 = 2.0f;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f13, f17);
    }

    public void finalize() throws Throwable {
        try {
            b bVar = this.f12329h;
            if (bVar != null) {
                bVar.cancel();
            }
            super.finalize();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public void invalidate(long j12) {
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = this.list.size();
        int i14 = this.f12332k;
        Paint paint = this.f12327f;
        int iMax = 0;
        if (size2 != 0) {
            int iMeasureText = 0;
            while (iMax < this.list.size()) {
                iMeasureText += (int) paint.measureText(this.list.get(iMax));
                iMax++;
            }
            float fMax = Math.max(paint.measureText(Constants.Symbol.COLON), (paint.measureText("22") + (i14 * 2)) / 4.0f);
            this.f12331j = fMax;
            iMax = (size2 * 2 * i14) + ((size2 - 1) * ((int) fMax)) + iMeasureText;
        }
        if (mode != Integer.MIN_VALUE) {
            iMax = Math.max(iMax, size);
        }
        if (mode2 != 1073741824) {
            i13 = View.MeasureSpec.makeMeasureSpec((i14 * 2) + ((int) Math.abs(paint.getFontMetrics().ascent)), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMax, UCCore.VERIFY_POLICY_QUICK), i13);
    }

    public void onPause() {
        b bVar = this.f12329h;
        if (bVar != null) {
            bVar.cancel();
        }
    }

    public void onResume() {
        startCountDown(this.f12333l - System.currentTimeMillis());
    }

    public void setTextBackgroundColor(@ColorInt int i12) {
        this.f12325d = true;
        if (this.f12322a != i12) {
            this.f12322a = i12;
            this.f12326e.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i12) {
        if (this.f12323b != i12) {
            this.f12323b = i12;
            this.f12327f.setColor(i12);
            postInvalidate();
        }
    }

    public void setTextSize(float f12) {
        if (f12 < 0.0f) {
            return;
        }
        float f13 = getResources().getDisplayMetrics().density;
        if (f13 <= 0.0f) {
            f13 = 160.0f;
        }
        int i12 = (int) ((f12 * f13) + 0.5f);
        if (this.f12324c != i12) {
            this.f12324c = i12;
            this.f12327f.setTextSize(i12);
            if (this.f12325d) {
                this.f12326e.setTextSize(this.f12324c);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j12) {
    }

    public void startCountDown(long j12) {
        b bVar = this.f12329h;
        if (bVar != null) {
            bVar.cancel();
        }
        this.f12333l = System.currentTimeMillis() + j12;
        b bVar2 = new b(j12, 1000L);
        bVar2.f12335a = new WeakReference<>(this);
        setUpViewWidth(j12);
        this.f12329h = bVar2;
        bVar2.start();
    }

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12328g = new Rect();
        this.list = new ArrayList();
        this.f12331j = 0.0f;
        this.f12332k = 0;
        this.f12334m = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25063o0);
        this.f12322a = typedArrayObtainStyledAttributes.getColor(10, Color.parseColor("#e62e04"));
        this.f12325d = typedArrayObtainStyledAttributes.getBoolean(8, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f12323b = typedArrayObtainStyledAttributes.getColor(11, getResources().getColor(R.color.white));
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f12324c = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, getResources().getDimensionPixelOffset(2131165503));
        this.f12330i = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelOffset(2131165504));
        this.f12332k = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) o.b(context, 1, 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f12326e = paint;
        paint.setAntiAlias(true);
        paint.setColor(this.f12322a);
        paint.setTextSize(this.f12324c);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f12327f = paint2;
        paint2.setColor(this.f12323b);
        paint2.setTextSize(this.f12324c);
        paint2.setAntiAlias(true);
        if (z12) {
            paint2.setFakeBoldText(true);
        }
        if (string != null) {
            paint2.setTypeface(Typeface.create(string, 0));
        }
        for (int i12 = 0; i12 < 3; i12++) {
            this.list.add("00");
        }
    }

    public CountDownView(Context context, AttributeSet attributeSet, int i12) {
        this(context, attributeSet);
    }
}
