package qi;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:53:0x0159  */
    /* JADX WARN: Code duplicated, block: B:55:0x0172  */
    @Override // qi.d, qi.f, qi.b
    public final void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        float fMeasureText;
        float f10;
        float f11;
        String str;
        float fMeasureText2;
        float f12;
        float f13;
        float f14;
        ArrayList arrayList2 = arrayList;
        int i10 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-538409619")) {
            iSurgeon.surgeon$dispatch("-538409619", new Object[]{this, richFloorCountDownView, canvas, arrayList2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1858057210")) {
            iSurgeon2.surgeon$dispatch("-1858057210", new Object[]{this, richFloorCountDownView, canvas, arrayList2});
            return;
        }
        this.f15505n = 0.0f;
        if (arrayList2.size() != 0) {
            int height = richFloorCountDownView.getHeight();
            RectF rectF = this.f15483e;
            g(height, rectF);
            RectF rectF2 = this.f15482d;
            t(height, rectF2);
            float fS = s(height, rectF2);
            float f15 = f(height, rectF);
            Paint paint = this.f15509r;
            paint.setColor(this.f15486h);
            Paint paint2 = this.f15510s;
            paint2.setColor(this.f15487i);
            float f16 = this.f15484f * 2;
            int i11 = 0;
            while (i11 < arrayList2.size()) {
                canvas.save();
                String str2 = (String) arrayList2.get(i11);
                if (i11 == i10) {
                    fMeasureText = paint2.measureText(str2);
                } else {
                    fMeasureText = this.f15479a ? this.f15481c.measureText("00") : this.f15481c.measureText(str2);
                }
                if (this.f15479a) {
                    int i12 = this.f15484f;
                    float f17 = ((int) f16) - i12;
                    rectF.left = f17;
                    rectF.right = f17 + ((int) fMeasureText) + (i12 * 2);
                    if (i11 == 1 && this.f15503u == 100) {
                        float f18 = this.f15485g;
                        canvas.drawRoundRect(rectF2, f18, f18, paint);
                    } else {
                        float f19 = this.f15485g;
                        canvas.drawRoundRect(rectF, f19, f19, this.f15480b);
                    }
                }
                if (i11 == 1) {
                    f10 = 2.0f;
                    if (this.f15503u == 100) {
                        f11 = 0.0f;
                        canvas.translate(0.0f, fS);
                        canvas.drawText(str2, f16, 0.0f, paint2);
                    }
                    canvas.restore();
                    canvas.save();
                    canvas.translate(f11, f15);
                    if (i11 < 2 || this.f15503u != 100) {
                        Paint paint3 = this.f15481c;
                        str = this.f15506o;
                        fMeasureText2 = (this.f15507p - paint3.measureText(str)) / f10;
                        if (i11 != arrayList.size() - 1) {
                            canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                        }
                        f12 = this.f15484f;
                        f13 = fMeasureText + f12;
                        f14 = this.f15507p;
                    } else {
                        Paint paint4 = this.f15481c;
                        String str3 = this.f15504m;
                        float fMeasureText3 = (this.f15505n - paint4.measureText(str3)) / f10;
                        Paint paint5 = this.f15508q;
                        if (i11 == 0) {
                            f12 = 0;
                            canvas.drawText(str3, f16 + fMeasureText + f12 + fMeasureText3, (-f15) / 12.0f, paint5);
                            f13 = fMeasureText + f12;
                            f14 = this.f15505n;
                        } else {
                            canvas.drawText(str3, f16 + fMeasureText + this.f15484f + fMeasureText3, (-f15) / 12.0f, paint5);
                            f12 = this.f15484f;
                            f13 = fMeasureText + f12;
                            f14 = this.f15505n;
                        }
                    }
                    f16 = f13 + f14 + f12 + f16;
                    canvas.restore();
                    i11++;
                    arrayList2 = arrayList;
                    i10 = 1;
                } else {
                    f10 = 2.0f;
                }
                f11 = 0.0f;
                canvas.translate(0.0f, f15);
                if (str2.length() == 1 && this.f15479a) {
                    canvas.drawText(str2, (e(this.f15481c) / f10) + f16, 0.0f, this.f15481c);
                } else {
                    canvas.drawText(str2, f16, 0.0f, this.f15481c);
                }
                canvas.restore();
                canvas.save();
                canvas.translate(f11, f15);
                if (i11 < 2) {
                    Paint paint6 = this.f15481c;
                    str = this.f15506o;
                    fMeasureText2 = (this.f15507p - paint6.measureText(str)) / f10;
                    if (i11 != arrayList.size() - 1) {
                        canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                    }
                    f12 = this.f15484f;
                    f13 = fMeasureText + f12;
                    f14 = this.f15507p;
                } else {
                    Paint paint7 = this.f15481c;
                    str = this.f15506o;
                    fMeasureText2 = (this.f15507p - paint7.measureText(str)) / f10;
                    if (i11 != arrayList.size() - 1) {
                        canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                    }
                    f12 = this.f15484f;
                    f13 = fMeasureText + f12;
                    f14 = this.f15507p;
                }
                f16 = f13 + f14 + f12 + f16;
                canvas.restore();
                i11++;
                arrayList2 = arrayList;
                i10 = 1;
            }
        }
    }
}
