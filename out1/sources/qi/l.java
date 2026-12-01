package qi;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Code duplicated, block: B:50:0x0142  */
    /* JADX WARN: Code duplicated, block: B:52:0x015b  */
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
        int i10 = 0;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "104611927")) {
            iSurgeon.surgeon$dispatch("104611927", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-334591652")) {
            iSurgeon2.surgeon$dispatch("-334591652", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        this.f15505n = 0.0f;
        if (arrayList.size() != 0) {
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
            while (i10 < arrayList.size()) {
                canvas.save();
                String str2 = (String) arrayList.get(i10);
                if (i10 == i11) {
                    fMeasureText = paint2.measureText(str2);
                } else {
                    fMeasureText = this.f15479a ? this.f15481c.measureText("00") : this.f15481c.measureText(str2);
                }
                if (this.f15479a) {
                    int i12 = this.f15484f;
                    float f17 = ((int) f16) - i12;
                    rectF.left = f17;
                    rectF.right = f17 + ((int) fMeasureText) + (i12 * 2);
                    if (i10 == 1 && this.f15503u == 100) {
                        float f18 = this.f15485g;
                        canvas.drawRoundRect(rectF2, f18, f18, paint);
                    } else {
                        float f19 = this.f15485g;
                        canvas.drawRoundRect(rectF, f19, f19, this.f15480b);
                    }
                }
                if (i10 == 1) {
                    f10 = 2.0f;
                    if (this.f15503u == 100) {
                        f11 = 0.0f;
                        canvas.translate(0.0f, fS);
                        canvas.drawText(str2, f16, 0.0f, paint2);
                    }
                    canvas.restore();
                    canvas.save();
                    canvas.translate(f11, f15);
                    if (i10 < 2 || this.f15503u != 100) {
                        Paint paint3 = this.f15481c;
                        str = this.f15506o;
                        fMeasureText2 = (this.f15507p - paint3.measureText(str)) / f10;
                        if (i10 != arrayList.size() - 1) {
                            canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                        }
                        f12 = this.f15484f;
                        f13 = fMeasureText + f12;
                        f14 = this.f15507p;
                    } else {
                        Paint paint4 = this.f15481c;
                        String str3 = this.f15504m;
                        canvas.drawText(str3, f16 + fMeasureText + this.f15484f + ((this.f15505n - paint4.measureText(str3)) / f10), (-f15) / 12.0f, this.f15508q);
                        f12 = this.f15484f;
                        f13 = fMeasureText + f12;
                        f14 = this.f15505n;
                    }
                    f16 = f13 + f14 + f12 + f16;
                    canvas.restore();
                    i10++;
                    i11 = 1;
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
                if (i10 < 2) {
                    Paint paint5 = this.f15481c;
                    str = this.f15506o;
                    fMeasureText2 = (this.f15507p - paint5.measureText(str)) / f10;
                    if (i10 != arrayList.size() - 1) {
                        canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                    }
                    f12 = this.f15484f;
                    f13 = fMeasureText + f12;
                    f14 = this.f15507p;
                } else {
                    Paint paint6 = this.f15481c;
                    str = this.f15506o;
                    fMeasureText2 = (this.f15507p - paint6.measureText(str)) / f10;
                    if (i10 != arrayList.size() - 1) {
                        canvas.drawText(str, f16 + fMeasureText + this.f15484f + fMeasureText2, (-f15) / 12.0f, this.f15502t);
                    }
                    f12 = this.f15484f;
                    f13 = fMeasureText + f12;
                    f14 = this.f15507p;
                }
                f16 = f13 + f14 + f12 + f16;
                canvas.restore();
                i10++;
                i11 = 1;
            }
        }
    }
}
