package qi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class f extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f15504m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15505n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f15506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f15508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f15509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Paint f15510s;

    public f(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f15504m = " ";
        this.f15505n = 0.0f;
        this.f15506o = ":";
        this.f15507p = 0.0f;
        this.f15508q = new Paint();
        this.f15509r = new Paint();
        this.f15510s = new Paint();
    }

    @Override // qi.b
    public void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        float f10;
        float f11;
        float f12;
        float f13;
        int i10 = 0;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2032101455")) {
            iSurgeon.surgeon$dispatch("2032101455", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        if (arrayList.size() == 0) {
            return;
        }
        int height = richFloorCountDownView.getHeight();
        RectF rectF = this.f15483e;
        g(height, rectF);
        RectF rectF2 = this.f15482d;
        t(height, rectF2);
        float fS = s(height, rectF2);
        float f14 = f(height, rectF);
        Paint paint = this.f15509r;
        paint.setColor(this.f15486h);
        Paint paint2 = this.f15510s;
        paint2.setColor(this.f15487i);
        float f15 = this.f15484f;
        while (i10 < arrayList.size()) {
            canvas.save();
            String str = (String) arrayList.get(i10);
            float fMeasureText = i10 == i11 ? paint2.measureText(str) : this.f15481c.measureText("00");
            if (this.f15479a) {
                int i12 = this.f15484f;
                float f16 = ((int) f15) - i12;
                rectF.left = f16;
                rectF.right = f16 + ((int) fMeasureText) + (i12 * 2);
                if (i10 == 1) {
                    float f17 = this.f15485g;
                    canvas.drawRoundRect(rectF2, f17, f17, paint);
                } else {
                    float f18 = this.f15485g;
                    canvas.drawRoundRect(rectF, f18, f18, this.f15480b);
                }
            }
            if (i10 == 1) {
                canvas.translate(0.0f, fS);
                canvas.drawText(str, f15, 0.0f, paint2);
                f10 = 2.0f;
            } else {
                canvas.translate(0.0f, f14);
                f10 = 2.0f;
                if (str.length() == 1) {
                    canvas.drawText(str, (e(this.f15481c) / 2.0f) + f15, 0.0f, this.f15481c);
                } else {
                    canvas.drawText(str, f15, 0.0f, this.f15481c);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, f14);
            if (i10 < 2) {
                Paint paint3 = this.f15481c;
                String str2 = this.f15504m;
                canvas.drawText(str2, f15 + fMeasureText + this.f15484f + ((this.f15505n - paint3.measureText(str2)) / f10), (-f14) / 12.0f, this.f15508q);
                f11 = this.f15484f;
                f12 = fMeasureText + f11;
                f13 = this.f15505n;
            } else {
                Paint paint4 = this.f15481c;
                String str3 = this.f15506o;
                float fMeasureText2 = (this.f15507p - paint4.measureText(str3)) / f10;
                if (i10 != arrayList.size() - 1) {
                    if (this.f15479a) {
                        canvas.drawText(str3, f15 + fMeasureText + this.f15484f + fMeasureText2, (-f14) / 12.0f, this.f15480b);
                    } else {
                        canvas.drawText(str3, f15 + fMeasureText + this.f15484f + fMeasureText2, (-f14) / 12.0f, this.f15481c);
                    }
                }
                f11 = this.f15484f;
                f12 = fMeasureText + f11;
                f13 = this.f15507p;
            }
            f15 = f12 + f13 + f11 + f15;
            canvas.restore();
            i10++;
            i11 = 1;
        }
    }

    @Override // qi.b
    public int c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757256338")) {
            return ((Integer) iSurgeon.surgeon$dispatch("757256338", new Object[]{this, arrayList})).intValue();
        }
        int size = arrayList.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str = (String) arrayList.get(i10);
            iMeasureText += (int) (str.length() == 1 ? this.f15481c.measureText("00") : this.f15481c.measureText(str));
        }
        float fMeasureText = this.f15481c.measureText(this.f15506o);
        this.f15507p = Math.max(fMeasureText, (this.f15481c.measureText(q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 4.0f);
        float fMax = Math.max(fMeasureText, (this.f15481c.measureText(q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 5.0f);
        this.f15505n = fMax;
        return (size * 2 * this.f15484f) + (((int) this.f15507p) * 2) + ((int) ((fMax * 2.0f) + iMeasureText));
    }

    @Override // qi.a, qi.b
    public final int d(ArrayList arrayList) {
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-530408461")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-530408461", new Object[]{this, arrayList})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1779016496")) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("1779016496", new Object[]{this})).floatValue();
        } else {
            Paint.FontMetrics fontMetrics = this.f15510s.getFontMetrics();
            fFloatValue = fontMetrics.bottom + (-fontMetrics.top);
        }
        return Math.max(((int) Math.abs(fFloatValue)) + 4, super.d(arrayList));
    }

    @Override // qi.a
    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225329874")) {
            iSurgeon.surgeon$dispatch("-1225329874", new Object[]{this});
            return;
        }
        this.f15508q.setColor(0);
        Paint paint = this.f15509r;
        paint.setAntiAlias(true);
        paint.setTextSize(this.f15480b.getTextSize());
        paint.setStyle(Paint.Style.FILL);
        int i10 = this.f15488j;
        Paint paint2 = this.f15510s;
        if (i10 > 0) {
            paint2.setTextSize(i10);
        } else {
            paint2.setTextSize(this.f15481c.getTextSize());
        }
        paint2.setAntiAlias(this.f15481c.isAntiAlias());
        paint2.setFakeBoldText(this.f15481c.isFakeBoldText());
        paint2.setTypeface(this.f15481c.getTypeface());
    }

    @Override // qi.a
    public void i(Context context, long j10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006107395")) {
            iSurgeon.surgeon$dispatch("-2006107395", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        String[] strArrSplit = pi.a.a(context, j10, true).split(" ");
        String[] strArrSplit2 = strArrSplit.length > 2 ? strArrSplit[strArrSplit.length - 1].split(":") : null;
        arrayList.clear();
        for (int i10 = 0; i10 < strArrSplit.length - 1; i10++) {
            arrayList.add(strArrSplit[i10]);
        }
        if (strArrSplit2 != null) {
            arrayList.addAll(Arrays.asList(strArrSplit2));
        }
    }

    @Override // qi.a
    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1629304298")) {
            iSurgeon.surgeon$dispatch("-1629304298", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.l(i10);
        Paint paint = this.f15509r;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    @Override // qi.a
    public final void m(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643729719")) {
            iSurgeon.surgeon$dispatch("1643729719", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.m(i10);
        Paint paint = this.f15510s;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    @Override // qi.a
    public final void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135038519")) {
            iSurgeon.surgeon$dispatch("-135038519", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.n(i10);
        Paint paint = this.f15510s;
        if (paint != null) {
            paint.setTextSize(i10);
        }
    }

    public final float s(int i10, RectF rectF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1312380800")) {
            return ((Float) iSurgeon.surgeon$dispatch("1312380800", new Object[]{this, rectF, Integer.valueOf(i10)})).floatValue();
        }
        Paint.FontMetrics fontMetrics = this.f15510s.getFontMetrics();
        float f10 = fontMetrics.top;
        float f11 = -f10;
        return fontMetrics.bottom + f11 >= ((float) (i10 - 1)) ? f11 : rectF.top - f10;
    }

    public final void t(int i10, RectF rectF) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "629822051")) {
            iSurgeon.surgeon$dispatch("629822051", new Object[]{this, rectF, Integer.valueOf(i10)});
            return;
        }
        if (rectF == null) {
            return;
        }
        Paint.FontMetrics fontMetrics = this.f15510s.getFontMetrics();
        float f10 = (-fontMetrics.top) + fontMetrics.bottom;
        if (f10 >= i10 - 1) {
            rectF.top = 0.0f;
            rectF.bottom = i10;
        } else {
            float f11 = (i10 - f10) / 2.0f;
            rectF.top = f11;
            rectF.bottom = f11 + f10;
        }
    }
}
