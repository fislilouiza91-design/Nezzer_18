package com.ahe.android.hybridengine.widget.calander;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import androidx.annotation.ColorInt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomMonthView extends MonthView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f5698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f5699c;
    protected Paint mOutRangeTextPaint;

    public CustomMonthView(Context context) {
        super(context);
    }

    public final void a(@ColorInt int i10, Paint paint) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1297972281")) {
            iSurgeon.surgeon$dispatch("1297972281", new Object[]{this, paint, Integer.valueOf(i10)});
            return;
        }
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setColor(i10);
        paint.setTextSize(g4.a.c(getContext()));
        paint.setTypeface(Typeface.DEFAULT_BOLD);
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseView
    public void initPaint() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948497450")) {
            iSurgeon.surgeon$dispatch("1948497450", new Object[]{this});
            return;
        }
        super.initPaint();
        this.mOutRangeTextPaint = new Paint();
        this.f5698b = new Paint();
        this.f5699c = new Paint();
        a(-3355444, this.mOutRangeTextPaint);
        a(-1, this.f5698b);
        a(-15658735, this.f5699c);
    }

    @Override // com.ahe.android.hybridengine.widget.calander.MonthView
    public boolean onDrawSelected(Canvas canvas, Calendar calendar, int i10, int i11, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083685862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2083685862", new Object[]{this, canvas, calendar, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10)})).booleanValue();
        }
        int i12 = (this.mItemWidth / 2) + i10;
        int i13 = (this.mItemHeight / 2) + i11;
        int i14 = this.f5697a;
        float f10 = i13;
        this.mSelectedPaint.setShader(new LinearGradient(i12 - i14, f10, i14 + i12, f10, Color.parseColor("#FF8100"), Color.parseColor("#FE560A"), Shader.TileMode.REPEAT));
        canvas.drawCircle(i12, f10, this.f5697a, this.mSelectedPaint);
        return false;
    }

    @Override // com.ahe.android.hybridengine.widget.calander.MonthView
    public void onDrawText(Canvas canvas, Calendar calendar, int i10, int i11, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "34058080")) {
            iSurgeon.surgeon$dispatch("34058080", new Object[]{this, canvas, calendar, Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        float f10 = this.mTextBaseLine + i11;
        int i12 = (this.mItemWidth / 2) + i10;
        if (calendar.isCurrentDay() && !isInRange(calendar)) {
            canvas.drawText("今", i12, f10, this.mOutRangeTextPaint);
            return;
        }
        if (calendar.isCurrentDay() && !z11) {
            canvas.drawText("今", i12, f10, this.f5699c);
            return;
        }
        if (calendar.isCurrentDay()) {
            canvas.drawText("今", i12, f10, this.f5698b);
            return;
        }
        if (z11) {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, f10, this.mSelectTextPaint);
        } else if (isInRange(calendar)) {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, f10, this.mCurMonthTextPaint);
        } else {
            canvas.drawText(String.valueOf(calendar.getDay()), i12, f10, this.mOutRangeTextPaint);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseMonthView
    public void onLoopStart(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-234521063")) {
            iSurgeon.surgeon$dispatch("-234521063", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        }
    }

    @Override // com.ahe.android.hybridengine.widget.calander.BaseMonthView, com.ahe.android.hybridengine.widget.calander.BaseView
    public void onPreviewHook() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-20836500")) {
            iSurgeon.surgeon$dispatch("-20836500", new Object[]{this});
        } else {
            this.f5697a = (Math.min(this.mItemWidth, this.mItemHeight) / 5) * 2;
        }
    }
}
