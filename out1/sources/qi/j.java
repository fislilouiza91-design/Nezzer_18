package qi;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class j extends d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f15523w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f15524x = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Context f15525v;

    public j(Context context, Paint paint, Paint paint2) {
        super(paint, paint2);
        this.f15525v = context;
    }

    @Override // qi.d, qi.f, qi.b
    public void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        float fMeasureText;
        float f10;
        float f11;
        ArrayList arrayList2;
        j jVar = this;
        Canvas canvas2 = canvas;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-138680019")) {
            iSurgeon.surgeon$dispatch("-138680019", new Object[]{jVar, richFloorCountDownView, canvas2, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1039302586")) {
            iSurgeon2.surgeon$dispatch("-1039302586", new Object[]{jVar, richFloorCountDownView, canvas2, arrayList});
            return;
        }
        jVar.f15505n = 0.0f;
        if (arrayList.size() != 0) {
            ArrayList arrayList3 = new ArrayList(arrayList);
            int height = richFloorCountDownView.getHeight();
            RectF rectF = jVar.f15483e;
            jVar.g(height, rectF);
            RectF rectF2 = jVar.f15482d;
            jVar.t(height, rectF2);
            float fS = jVar.s(height, rectF2);
            float f12 = jVar.f(height, rectF);
            Paint paint = jVar.f15509r;
            paint.setColor(jVar.f15486h);
            Paint paint2 = jVar.f15510s;
            paint2.setColor(jVar.f15487i);
            float f13 = jVar.f15484f;
            boolean zV = jVar.v();
            if (jVar.f15503u == 100) {
                if (!jVar.v() || arrayList3.size() < 2) {
                    f15523w = 0;
                    f15524x = 1;
                } else {
                    f15523w = 4;
                    f15524x = 3;
                    String str = (String) arrayList3.remove(0);
                    String str2 = (String) arrayList3.remove(0);
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    arrayList4.add(str2);
                    arrayList4.add(str);
                    arrayList3 = arrayList4;
                }
            }
            float fU = f13;
            int i10 = 0;
            while (i10 < arrayList3.size()) {
                canvas2.save();
                String str3 = (String) arrayList3.get(i10);
                if (i10 == f15524x) {
                    fMeasureText = paint2.measureText(str3);
                } else {
                    fMeasureText = jVar.f15479a ? jVar.f15481c.measureText("00") : jVar.f15481c.measureText(str3);
                }
                if (jVar.f15479a) {
                    int i11 = jVar.f15484f;
                    float f14 = ((int) fU) - i11;
                    rectF.left = f14;
                    rectF.right = f14 + ((int) fMeasureText) + (i11 * 2);
                    if (i10 == f15524x && jVar.f15503u == 100) {
                        float f15 = jVar.f15485g;
                        canvas2.drawRoundRect(rectF2, f15, f15, paint);
                    } else {
                        float f16 = jVar.f15485g;
                        canvas2.drawRoundRect(rectF, f16, f16, jVar.f15480b);
                    }
                }
                if ((i10 == f15524x || i10 == f15523w) && jVar.f15503u == 100) {
                    f10 = 0.0f;
                    canvas2.translate(0.0f, fS);
                    canvas2.drawText(str3, fU, 0.0f, paint2);
                } else {
                    f10 = 0.0f;
                    canvas2.translate(0.0f, f12);
                    if (str3.length() == 1 && jVar.f15479a) {
                        canvas2.drawText(str3, (jVar.e(jVar.f15481c) / 2.0f) + fU, 0.0f, jVar.f15481c);
                    } else {
                        canvas2.drawText(str3, fU, 0.0f, jVar.f15481c);
                    }
                }
                canvas2.restore();
                canvas2.save();
                canvas2.translate(f10, f12);
                if (zV) {
                    f11 = f12;
                    arrayList2 = arrayList3;
                    fU = jVar.u(canvas2, arrayList2, f11, fU, i10, 3, 2, fMeasureText);
                } else {
                    f11 = f12;
                    arrayList2 = arrayList3;
                    fU = u(canvas, arrayList2, f11, fU, i10, 0, 1, fMeasureText);
                }
                canvas.restore();
                i10++;
                jVar = this;
                canvas2 = canvas;
                arrayList3 = arrayList2;
                f12 = f11;
                paint2 = paint2;
            }
            arrayList3.clear();
        }
    }

    @Override // qi.d, qi.f, qi.a
    public void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794546676")) {
            iSurgeon.surgeon$dispatch("-1794546676", new Object[]{this});
        } else {
            super.h();
        }
    }

    public final float u(Canvas canvas, ArrayList arrayList, float f10, float f11, int i10, int i11, int i12, float f12) {
        float f13;
        float f14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235767274")) {
            return ((Float) iSurgeon.surgeon$dispatch("-235767274", new Object[]{this, canvas, arrayList, Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Float.valueOf(f12)})).floatValue();
        }
        if (i10 == i12 && this.f15503u == 100) {
            Paint paint = this.f15481c;
            String str = this.f15504m;
            float fMeasureText = paint.measureText(str);
            canvas.drawText(str, f11 + f12 + fMeasureText, (-f10) / 12.0f, this.f15508q);
            f14 = f12 + fMeasureText;
        } else {
            if (i10 == i11 && this.f15503u == 100) {
                canvas.translate(this.f15484f, 0.0f);
                f13 = this.f15484f;
            } else {
                Paint paint2 = this.f15481c;
                String str2 = this.f15506o;
                float fMeasureText2 = (this.f15507p - paint2.measureText(str2)) / 2.0f;
                if (i10 != arrayList.size() - 1) {
                    canvas.drawText(str2, f11 + f12 + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15502t);
                }
                f13 = this.f15484f;
                f12 = f12 + f13 + this.f15507p;
            }
            f14 = f12 + f13;
        }
        return f14 + f11;
    }

    @TargetApi(JSONToken.COLON)
    public final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485265497")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1485265497", new Object[]{this})).booleanValue();
        }
        return this.f15525v.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public void w(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072457588")) {
            iSurgeon.surgeon$dispatch("-1072457588", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f15510s.setFakeBoldText(z10);
        }
    }

    public void x(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290252534")) {
            iSurgeon.surgeon$dispatch("-1290252534", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f15502t.setFakeBoldText(z10);
        }
    }
}
