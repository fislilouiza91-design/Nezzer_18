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
public class i extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f15521m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15522n;

    @Override // qi.b
    public void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-318034394")) {
            iSurgeon.surgeon$dispatch("-318034394", new Object[]{this, richFloorCountDownView, canvas, arrayList});
            return;
        }
        if (arrayList.size() == 0) {
            return;
        }
        int height = richFloorCountDownView.getHeight();
        RectF rectF = this.f15483e;
        g(height, rectF);
        float f10 = f(height, rectF);
        float f11 = this.f15484f;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            canvas.save();
            String str = (String) arrayList.get(i10);
            float fMeasureText = this.f15481c.measureText(str);
            Paint paint = this.f15481c;
            String str2 = this.f15521m;
            float fMeasureText2 = (this.f15522n - paint.measureText(str2)) / 2.0f;
            if (this.f15479a) {
                int i11 = this.f15484f;
                float f12 = ((int) f11) - i11;
                rectF.left = f12;
                rectF.right = f12 + ((int) fMeasureText) + (i11 * 2);
                float f13 = this.f15485g;
                canvas.drawRoundRect(rectF, f13, f13, this.f15480b);
            }
            canvas.translate(0.0f, f10);
            canvas.drawText(str, f11, 0.0f, this.f15481c);
            if (i10 != arrayList.size() - 1) {
                if (this.f15479a) {
                    canvas.drawText(str2, f11 + fMeasureText + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15480b);
                } else {
                    canvas.drawText(str2, f11 + fMeasureText + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15481c);
                }
            }
            float f14 = this.f15484f;
            f11 += fMeasureText + f14 + this.f15522n + f14;
            canvas.restore();
        }
    }

    @Override // qi.b
    public int c(ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058192535")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2058192535", new Object[]{this, arrayList})).intValue();
        }
        int size = arrayList.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            iMeasureText += (int) this.f15481c.measureText((String) arrayList.get(i10));
        }
        float fMax = Math.max(this.f15481c.measureText(this.f15521m), (this.f15481c.measureText(q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 4.0f);
        this.f15522n = fMax;
        return (size * 2 * this.f15484f) + ((size - 1) * ((int) fMax)) + iMeasureText;
    }

    @Override // qi.a
    public void i(Context context, long j10, ArrayList arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296306668")) {
            iSurgeon.surgeon$dispatch("-1296306668", new Object[]{this, context, Long.valueOf(j10), arrayList});
            return;
        }
        String[] strArrSplit = pi.a.a(context, j10, false).split(":");
        arrayList.clear();
        arrayList.addAll(Arrays.asList(strArrSplit));
    }
}
