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
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f15526z = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Context f15527y;

    public k(Context context, Paint paint, Paint paint2) {
        super(context, paint, paint2);
        this.f15527y = context;
    }

    @Override // qi.j, qi.d, qi.f, qi.b
    public final void b(RichFloorCountDownView richFloorCountDownView, Canvas canvas, ArrayList arrayList) {
        float fMeasureText;
        float f10;
        ArrayList arrayList2;
        k kVar = this;
        Canvas canvas2 = canvas;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362995728")) {
            iSurgeon.surgeon$dispatch("1362995728", new Object[]{kVar, richFloorCountDownView, canvas2, arrayList});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-695262653")) {
            iSurgeon2.surgeon$dispatch("-695262653", new Object[]{kVar, richFloorCountDownView, canvas2, arrayList});
            return;
        }
        if (arrayList.size() != 0) {
            ArrayList arrayList3 = new ArrayList(arrayList);
            int height = richFloorCountDownView.getHeight();
            RectF rectF = kVar.f15483e;
            kVar.g(height, rectF);
            RectF rectF2 = kVar.f15482d;
            kVar.t(height, rectF2);
            float fS = kVar.s(height, rectF2);
            float f11 = kVar.f(height, rectF);
            Paint paint = kVar.f15509r;
            paint.setColor(kVar.f15486h);
            Paint paint2 = kVar.f15510s;
            paint2.setColor(kVar.f15487i);
            float f12 = kVar.f15484f;
            boolean z10 = kVar.z();
            if (kVar.f15503u == 100) {
                if (!kVar.z() || arrayList3.size() < 2) {
                    f15526z = 1;
                } else {
                    f15526z = 3;
                    String str = (String) arrayList3.remove(0);
                    String str2 = (String) arrayList3.remove(0);
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    arrayList4.add(str2);
                    arrayList4.add(str);
                    arrayList3 = arrayList4;
                }
            }
            float fY = f12;
            int i10 = 0;
            while (i10 < arrayList3.size()) {
                canvas2.save();
                String str3 = (String) arrayList3.get(i10);
                if (i10 == f15526z) {
                    fMeasureText = paint2.measureText(str3);
                } else {
                    fMeasureText = kVar.f15479a ? kVar.f15481c.measureText("00") : kVar.f15481c.measureText(str3);
                }
                if (kVar.f15479a) {
                    int i11 = kVar.f15484f;
                    float f13 = ((int) fY) - i11;
                    rectF.left = f13;
                    rectF.right = f13 + ((int) fMeasureText) + (i11 * 2);
                    if (i10 == f15526z && kVar.f15503u == 100) {
                        float f14 = kVar.f15485g;
                        canvas2.drawRoundRect(rectF2, f14, f14, paint);
                    } else {
                        float f15 = kVar.f15485g;
                        canvas2.drawRoundRect(rectF, f15, f15, kVar.f15480b);
                    }
                }
                if (i10 == f15526z && kVar.f15503u == 100) {
                    canvas2.translate(0.0f, fS);
                    canvas2.drawText(str3, fY, 0.0f, paint2);
                } else {
                    canvas2.translate(0.0f, f11);
                    if (str3.length() == 1 && kVar.f15479a) {
                        canvas2.drawText(str3, (kVar.e(kVar.f15481c) / 2.0f) + fY, 0.0f, kVar.f15481c);
                    } else {
                        canvas2.drawText(str3, fY, 0.0f, kVar.f15481c);
                    }
                }
                canvas2.restore();
                canvas2.save();
                canvas2.translate(0.0f, f11);
                if (z10) {
                    ArrayList arrayList5 = arrayList3;
                    f10 = f11;
                    arrayList2 = arrayList5;
                    fY = kVar.y(canvas2, arrayList2, f10, fY, i10, 3, 2, fMeasureText);
                } else {
                    ArrayList arrayList6 = arrayList3;
                    f10 = f11;
                    arrayList2 = arrayList6;
                    fY = y(canvas, arrayList2, f10, fY, i10, 0, 1, fMeasureText);
                }
                canvas.restore();
                i10++;
                float f16 = f10;
                arrayList3 = arrayList2;
                f11 = f16;
                kVar = this;
                canvas2 = canvas;
            }
            arrayList3.clear();
        }
    }

    @Override // qi.f, qi.b
    public final int c(ArrayList arrayList) {
        int i10;
        int i11;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "596551507")) {
            return ((Integer) iSurgeon.surgeon$dispatch("596551507", new Object[]{this, arrayList})).intValue();
        }
        if (arrayList.size() == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            String str = (String) arrayList.get(i12);
            iMeasureText += (int) (i12 == f15526z ? this.f15510s.measureText(str) : this.f15479a ? this.f15481c.measureText("00") : this.f15481c.measureText(str));
        }
        float fMeasureText = this.f15481c.measureText(this.f15506o);
        float fMeasureText2 = this.f15481c.measureText(this.f15504m);
        float fMax = Math.max(fMeasureText, (this.f15481c.measureText(q.FORCE_ONLINE_FAILED) + (this.f15484f * 2)) / 4.0f);
        this.f15507p = fMax;
        this.f15505n = fMeasureText2;
        if (this.f15503u == 100) {
            i10 = (((int) fMax) * 2) + ((int) (iMeasureText + fMeasureText2));
            i11 = this.f15484f * 8;
        } else {
            i10 = (((int) fMax) * 2) + iMeasureText;
            i11 = this.f15484f * 6;
        }
        return i11 + i10;
    }

    @Override // qi.j, qi.d, qi.f, qi.a
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58475281")) {
            iSurgeon.surgeon$dispatch("-58475281", new Object[]{this});
        } else {
            super.h();
        }
    }

    @Override // qi.j
    public final void w(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765707575")) {
            iSurgeon.surgeon$dispatch("-1765707575", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f15510s.setFakeBoldText(z10);
        }
    }

    @Override // qi.j
    public final void x(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1783559161")) {
            iSurgeon.surgeon$dispatch("-1783559161", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f15502t.setFakeBoldText(z10);
        }
    }

    public final float y(Canvas canvas, ArrayList arrayList, float f10, float f11, int i10, int i11, int i12, float f12) {
        int i13;
        float f13;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587519239")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1587519239", new Object[]{this, canvas, arrayList, Float.valueOf(f10), Float.valueOf(f11), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Float.valueOf(f12)})).floatValue();
        }
        if (i10 == i12 && this.f15503u == 100) {
            Paint paint = this.f15481c;
            String str = this.f15504m;
            float fMeasureText = paint.measureText(str);
            canvas.drawText(str, f11 + f12 + this.f15484f, (-f10) / 12.0f, this.f15508q);
            f12 += fMeasureText;
            i13 = this.f15484f;
        } else {
            if (i10 != i11 || this.f15503u != 100) {
                Paint paint2 = this.f15481c;
                String str2 = this.f15506o;
                float fMeasureText2 = (this.f15507p - paint2.measureText(str2)) / 2.0f;
                if (i10 != arrayList.size() - 1) {
                    canvas.drawText(str2, f11 + f12 + this.f15484f + fMeasureText2, (-f10) / 12.0f, this.f15502t);
                    f13 = this.f15484f;
                    f12 = f12 + f13 + this.f15507p;
                } else {
                    canvas.translate(this.f15484f, 0.0f);
                    i13 = this.f15484f;
                }
                return f12 + f13 + f11;
            }
            canvas.translate(this.f15484f, 0.0f);
            i13 = this.f15484f;
        }
        f13 = i13;
        return f12 + f13 + f11;
    }

    @TargetApi(JSONToken.COLON)
    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1433882716")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1433882716", new Object[]{this})).booleanValue();
        }
        return this.f15527y.getResources().getConfiguration().getLayoutDirection() == 1;
    }
}
