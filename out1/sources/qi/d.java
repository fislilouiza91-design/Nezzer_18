package qi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Paint f15502t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15503u;

    public d(Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f15502t = new Paint();
        this.f15503u = 100;
    }

    @Override // qi.f, qi.b
    public void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        float f10;
        float f11;
        float f12;
        int i10 = 0;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40198598")) {
            iSurgeon.surgeon$dispatch("40198598", new Object[]{this, richFloorCountDownView, canvas, arrayList});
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
        float f13 = f(height, rectF);
        Paint paint = this.f15509r;
        paint.setColor(this.f15486h);
        Paint paint2 = this.f15510s;
        paint2.setColor(this.f15487i);
        float f14 = this.f15484f;
        while (i10 < arrayList.size()) {
            canvas.save();
            String str = (String) arrayList.get(i10);
            float fMeasureText = i10 == i11 ? paint2.measureText(str) : this.f15481c.measureText("00");
            if (this.f15479a) {
                int i12 = this.f15484f;
                float f15 = ((int) f14) - i12;
                rectF.left = f15;
                rectF.right = f15 + ((int) fMeasureText) + (i12 * 2);
                if (i10 == 1 && this.f15503u == 100) {
                    float f16 = this.f15485g;
                    canvas.drawRoundRect(rectF2, f16, f16, paint);
                } else {
                    float f17 = this.f15485g;
                    canvas.drawRoundRect(rectF, f17, f17, this.f15480b);
                }
            }
            if (i10 == 1 && this.f15503u == 100) {
                canvas.translate(0.0f, fS);
                canvas.drawText(str, f14, 0.0f, paint2);
            } else {
                canvas.translate(0.0f, f13);
                if (str.length() == 1) {
                    canvas.drawText(str, (e(this.f15481c) / 2.0f) + f14, 0.0f, this.f15481c);
                } else {
                    canvas.drawText(str, f14, 0.0f, this.f15481c);
                }
            }
            canvas.restore();
            canvas.save();
            canvas.translate(0.0f, f13);
            if (i10 >= 2 || this.f15503u != 100) {
                Paint paint3 = this.f15481c;
                String str2 = this.f15506o;
                float fMeasureText2 = (this.f15507p - paint3.measureText(str2)) / 2.0f;
                if (i10 != arrayList.size() - 1) {
                    canvas.drawText(str2, f14 + fMeasureText + this.f15484f + fMeasureText2, (-f13) / 12.0f, this.f15502t);
                }
                f10 = this.f15484f;
                f11 = fMeasureText + f10;
                f12 = this.f15507p;
            } else {
                Paint paint4 = this.f15481c;
                String str3 = this.f15504m;
                canvas.drawText(str3, f14 + fMeasureText + this.f15484f + ((this.f15505n - paint4.measureText(str3)) / 2.0f), (-f13) / 12.0f, this.f15508q);
                f10 = this.f15484f;
                f11 = fMeasureText + f10;
                f12 = this.f15505n;
            }
            f14 = f11 + f12 + f10 + f14;
            canvas.restore();
            i10++;
            i11 = 1;
        }
    }

    @Override // qi.f, qi.a
    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1581524133")) {
            iSurgeon.surgeon$dispatch("1581524133", new Object[]{this});
            return;
        }
        super.h();
        Paint paint = this.f15502t;
        paint.setColor(this.f15489k);
        paint.setTextSize(this.f15488j);
        paint.setAntiAlias(true);
    }

    @Override // qi.f, qi.a
    public final void i(Context context, long j10, ArrayList arrayList) {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775412812")) {
            iSurgeon.surgeon$dispatch("-1775412812", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        String strB = pi.a.b(context, j10);
        String[] strArrSplit2 = strB.split(" ");
        if (strArrSplit2.length > 2) {
            strArrSplit = strArrSplit2[strArrSplit2.length - 1].split(":");
            this.f15503u = 100;
        } else {
            strArrSplit = strB.split(":");
            this.f15503u = AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE;
        }
        arrayList.clear();
        for (int i10 = 0; i10 < strArrSplit2.length - 1; i10++) {
            arrayList.add(strArrSplit2[i10]);
        }
        if (strArrSplit != null) {
            arrayList.addAll(Arrays.asList(strArrSplit));
        }
    }

    @Override // qi.a
    public final void q(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791324297")) {
            iSurgeon.surgeon$dispatch("-791324297", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        this.f15489k = i10;
        Paint paint = this.f15502t;
        paint.setColor(i10);
        paint.setTextSize(this.f15488j);
        paint.setAntiAlias(true);
    }
}
