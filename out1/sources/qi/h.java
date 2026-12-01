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
public final class h extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f15514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Paint f15516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Paint f15517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Paint f15518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f15519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f15520s;

    @Override // qi.b
    public final void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        char c10;
        float fFloatValue;
        float f10;
        float fMeasureText;
        float f11;
        int i10 = 0;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663401132")) {
            iSurgeon.surgeon$dispatch("663401132", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        if (arrayList.size() != 2) {
            if (arrayList.size() == 3) {
                if (this.f15520s) {
                    richFloorCountDownView.requestLayout();
                    this.f15520s = false;
                }
                this.f15519r.b(richFloorCountDownView, canvas, arrayList);
                richFloorCountDownView.invalidate();
                return;
            }
            return;
        }
        if (arrayList.size() == 0) {
            return;
        }
        this.f15520s = true;
        int height = richFloorCountDownView.getHeight();
        RectF rectF = this.f15483e;
        g(height, rectF);
        RectF rectF2 = this.f15482d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1556391910");
        Paint paint = this.f15518q;
        if (zSupport) {
            c10 = 2;
            iSurgeon2.surgeon$dispatch("1556391910", new Object[]{this, rectF2, Integer.valueOf(height)});
        } else {
            c10 = 2;
            if (rectF2 != null) {
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f12 = (-fontMetrics.top) + fontMetrics.bottom;
                if (f12 >= height - 1) {
                    rectF2.top = 0.0f;
                    rectF2.bottom = height;
                } else {
                    float f13 = (height - f12) / 2.0f;
                    rectF2.top = f13;
                    rectF2.bottom = f13 + f12;
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "79517149")) {
            Integer numValueOf = Integer.valueOf(height);
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[1] = rectF2;
            objArr[c10] = numValueOf;
            fFloatValue = ((Float) iSurgeon3.surgeon$dispatch("79517149", objArr)).floatValue();
        } else {
            Paint.FontMetrics fontMetrics2 = paint.getFontMetrics();
            float f14 = fontMetrics2.top;
            float f15 = -f14;
            fFloatValue = fontMetrics2.bottom + f15 >= ((float) (height + (-1))) ? f15 : rectF2.top - f14;
        }
        float f16 = f(height, rectF);
        Paint paint2 = this.f15517p;
        paint2.setColor(this.f15486h);
        paint.setColor(this.f15487i);
        float f17 = this.f15484f;
        while (i10 < arrayList.size()) {
            canvas.save();
            String str = (String) arrayList.get(i10);
            if (i10 == i11) {
                fMeasureText = paint.measureText(str);
                f10 = 2.0f;
            } else {
                f10 = 2.0f;
                fMeasureText = this.f15481c.measureText("00");
            }
            if (this.f15479a) {
                int i12 = this.f15484f;
                float f18 = ((int) f17) - i12;
                rectF.left = f18;
                rectF.right = f18 + ((int) fMeasureText) + (i12 * 2);
                i11 = 1;
                if (i10 == 1) {
                    float f19 = this.f15485g;
                    canvas.drawRoundRect(rectF2, f19, f19, paint2);
                } else {
                    float f20 = this.f15485g;
                    canvas.drawRoundRect(rectF, f20, f20, this.f15480b);
                }
            }
            if (i10 == i11) {
                f11 = 0.0f;
                canvas.translate(0.0f, fFloatValue);
                canvas.drawText(str, f17, 0.0f, paint);
            } else {
                f11 = 0.0f;
                canvas.translate(0.0f, f16);
                if (str.length() == i11) {
                    canvas.drawText(str, (e(this.f15481c) / f10) + f17, 0.0f, this.f15481c);
                } else {
                    canvas.drawText(str, f17, 0.0f, this.f15481c);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(f11, f16);
            Paint paint3 = this.f15481c;
            String str2 = this.f15514m;
            canvas.drawText(str2, f17 + fMeasureText + this.f15484f + ((this.f15515n - paint3.measureText(str2)) / f10), (-f16) / 12.0f, this.f15516o);
            float f21 = this.f15484f;
            f17 += fMeasureText + f21 + this.f15515n + f21;
            canvas.restore();
            i10++;
            i11 = 1;
        }
    }

    @Override // qi.b
    public final int c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-224035857")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-224035857", new Object[]{this, arrayList})).intValue();
        }
        if (arrayList.size() == 2) {
            int size = arrayList.size();
            if (size != 0) {
                int iMeasureText = 0;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    String str = (String) arrayList.get(i10);
                    iMeasureText += (int) (str.length() == 1 ? this.f15481c.measureText("00") : this.f15481c.measureText(str));
                }
                float fMax = Math.max(this.f15481c.measureText(this.f15514m), (this.f15481c.measureText(q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 5.0f);
                this.f15515n = fMax;
                return (size * 2 * this.f15484f) + ((int) ((fMax * 2.0f) + iMeasureText));
            }
        } else if (arrayList.size() == 3) {
            return this.f15519r.c(arrayList);
        }
        return 0;
    }

    @Override // qi.a, qi.b
    public final int d(ArrayList arrayList) {
        float fFloatValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885695434")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-885695434", new Object[]{this, arrayList})).intValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1013900019")) {
            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("1013900019", new Object[]{this})).floatValue();
        } else {
            Paint.FontMetrics fontMetrics = this.f15518q.getFontMetrics();
            fFloatValue = fontMetrics.bottom + (-fontMetrics.top);
        }
        return Math.max(((int) Math.abs(fFloatValue)) + 4, super.d(arrayList));
    }

    @Override // qi.a
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701029259")) {
            iSurgeon.surgeon$dispatch("1701029259", new Object[]{this});
            return;
        }
        this.f15516o.setColor(0);
        Paint paint = this.f15517p;
        paint.setAntiAlias(true);
        paint.setTextSize(this.f15480b.getTextSize());
        paint.setStyle(Paint.Style.FILL);
        int i10 = this.f15488j;
        Paint paint2 = this.f15518q;
        if (i10 > 0) {
            paint2.setTextSize(i10);
        } else {
            paint2.setTextSize(this.f15481c.getTextSize());
        }
        paint2.setAntiAlias(this.f15481c.isAntiAlias());
        paint2.setFakeBoldText(this.f15481c.isFakeBoldText());
        paint2.setTypeface(this.f15481c.getTypeface());
        this.f15519r = c.a(this.f15481c, this.f15480b).l(0).j(this.f15479a).e(this.f15485g).i(this.f15484f).b();
    }

    @Override // qi.a
    public final void i(Context context, long j10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841115366")) {
            iSurgeon.surgeon$dispatch("-1841115366", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        String[] strArrSplit = pi.a.a(context, j10, true).split(" ");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1187459620") ? ((Boolean) iSurgeon2.surgeon$dispatch("-1187459620", new Object[]{this, strArrSplit})).booleanValue() : (strArrSplit == null || strArrSplit.length == 0) ? false : true) {
            String[] strArrSplit2 = strArrSplit.length > 2 ? strArrSplit[strArrSplit.length - 1].split(":") : null;
            long j11 = Long.parseLong(strArrSplit[0]);
            if (Long.parseLong(strArrSplit[0]) < 1) {
                if (strArrSplit2 != null) {
                    arrayList.clear();
                    arrayList.addAll(Arrays.asList(strArrSplit2));
                    return;
                }
                return;
            }
            if (j11 == 1) {
                strArrSplit[1] = context.getString(2131891186);
            }
            strArrSplit[0] = String.valueOf(j11 + 1);
            arrayList.clear();
            for (int i10 = 0; i10 < strArrSplit.length - 1; i10++) {
                arrayList.add(strArrSplit[i10]);
            }
        }
    }

    @Override // qi.a
    public final void k(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "762659702")) {
            iSurgeon.surgeon$dispatch("762659702", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.k(i10);
        b bVar = this.f15519r;
        if (bVar instanceof a) {
            ((a) bVar).k(i10);
        }
    }

    @Override // qi.a
    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691630617")) {
            iSurgeon.surgeon$dispatch("691630617", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.l(i10);
        Paint paint = this.f15517p;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    @Override // qi.a
    public final void m(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-60622470")) {
            iSurgeon.surgeon$dispatch("-60622470", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.m(i10);
        Paint paint = this.f15518q;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    @Override // qi.a
    public final void n(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328564954")) {
            iSurgeon.surgeon$dispatch("-328564954", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.n(i10);
        Paint paint = this.f15518q;
        if (paint != null) {
            paint.setTextSize(i10);
        }
    }

    @Override // qi.a
    public final void o(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598796657")) {
            iSurgeon.surgeon$dispatch("598796657", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.o(i10);
        b bVar = this.f15519r;
        if (bVar instanceof a) {
            ((a) bVar).o(i10);
        }
    }

    @Override // qi.a
    public final void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "956242580")) {
            iSurgeon.surgeon$dispatch("956242580", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.p(z10);
        b bVar = this.f15519r;
        if (bVar instanceof a) {
            ((a) bVar).p(z10);
        }
    }
}
