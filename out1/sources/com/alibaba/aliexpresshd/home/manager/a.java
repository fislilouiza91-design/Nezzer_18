package com.alibaba.aliexpresshd.home.manager;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends qi.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // qi.i, qi.b
    public final void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2129460428")) {
            iSurgeon.surgeon$dispatch("-2129460428", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        if (arrayList.size() == 0) {
            return;
        }
        int height = richFloorCountDownView.getHeight();
        RectF rectF = this.f15483e;
        g(height, rectF);
        float f10 = f(height, rectF);
        float f11 = 0.0f;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            canvas.save();
            String str = (String) arrayList.get(i10);
            float fMeasureText = this.f15481c.measureText(str);
            Paint paint = this.f15481c;
            String str2 = this.f15521m;
            float fMeasureText2 = ((this.f15522n - paint.measureText(str2)) / 2.0f) * 1.5f;
            if (this.f15479a) {
                int i11 = this.f15484f;
                float f12 = ((int) f11) - i11;
                rectF.left = f12;
                rectF.right = f12 + ((int) fMeasureText) + (i11 * 2);
                float f13 = this.f15485g;
                canvas.drawRoundRect(rectF, f13, f13, this.f15480b);
            }
            canvas.translate(0.0f, f10);
            this.f15481c.setTypeface(Typeface.create("sans-serif-medium", 3));
            canvas.drawText(str, f11, 0.0f, this.f15481c);
            if (i10 != arrayList.size() - 1) {
                if (this.f15479a) {
                    this.f15480b.setTypeface(Typeface.create("sans-serif-medium", 1));
                    canvas.drawText(str2, f11 + fMeasureText + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15480b);
                } else {
                    this.f15481c.setTypeface(Typeface.create("sans-serif-medium", 1));
                    canvas.drawText(str2, f11 + fMeasureText + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15481c);
                }
            }
            float f14 = this.f15484f;
            f11 += fMeasureText + f14 + this.f15522n + f14;
            canvas.restore();
        }
    }

    @Override // qi.i, qi.b
    public final int c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072624759")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1072624759", new Object[]{this, arrayList})).intValue();
        }
        int size = arrayList.size();
        if (size == 0) {
            return 0;
        }
        this.f15481c.setTypeface(Typeface.create("sans-serif-medium", 3));
        int iMeasureText = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iMeasureText += (int) this.f15481c.measureText((String) arrayList.get(i10));
        }
        float fMax = Math.max(this.f15481c.measureText(this.f15521m), (this.f15481c.measureText(q0.q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 4.0f);
        this.f15522n = fMax;
        return (size * 2 * this.f15484f) + ((size - 1) * ((int) fMax)) + iMeasureText;
    }

    @Override // qi.i, qi.a
    public final void i(Context context, long j10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974196830")) {
            iSurgeon.surgeon$dispatch("-1974196830", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        String[] strArrSplit = pi.a.a(context, j10, false).split(":");
        arrayList.clear();
        arrayList.addAll(Arrays.asList(strArrSplit));
    }
}
