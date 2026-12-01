package com.aliexpress.module.global.payment.front.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.taobao.windvane.jsbridge.api.d;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PayTimeLoading extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f30844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f30845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f30846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f30847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f30850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f30852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f30853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f30854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f30855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f30856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f30857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f30858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f30859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f30860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f30861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Bitmap f30862s;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-775767875")) {
                iSurgeon.surgeon$dispatch("-775767875", new Object[]{this});
                return;
            }
            PayTimeLoading payTimeLoading = PayTimeLoading.this;
            PayTimeLoading.access$104(payTimeLoading);
            PayTimeLoading.access$144(payTimeLoading, 3);
            for (int i12 = 0; i12 < 3; i12++) {
                payTimeLoading.f30847d[i12] = 127;
            }
            payTimeLoading.f30847d[payTimeLoading.f30849f] = 255;
            payTimeLoading.postInvalidate();
        }
    }

    public PayTimeLoading(Context context, AttributeSet attributeSet) {
        char c12;
        float fA;
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f30844a = paint;
        Paint paint2 = new Paint();
        this.f30845b = paint2;
        setLayerType(2, null);
        Resources resources = context.getResources();
        float dimension = resources.getDimension(2131166290);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977226780")) {
            iSurgeon.surgeon$dispatch("977226780", new Object[]{this, Float.valueOf(dimension)});
        } else {
            paint2.setColor(androidx.core.content.res.a.b(resources, 2131101134, null));
            paint2.setAntiAlias(true);
            paint2.setDither(true);
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            paint2.setTextSize(dimension);
            paint.setColor(androidx.core.content.res.a.b(resources, 2131099903, null));
            paint.setAntiAlias(true);
            paint.setDither(true);
            paint.setStyle(style);
            paint.setAlpha(201);
        }
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166295);
        this.f30850g = dimensionPixelOffset;
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(2131166284);
        this.f30851h = dimensionPixelOffset2;
        this.f30852i = resources.getDimension(2131166294);
        int dimensionPixelOffset3 = resources.getDimensionPixelOffset(2131166287);
        int dimensionPixelOffset4 = resources.getDimensionPixelOffset(2131166285);
        this.f30853j = resources.getDimension(2131166286);
        float f12 = dimensionPixelOffset;
        this.f30854k = a(f12, dimensionPixelOffset3);
        this.f30855l = resources.getDimension(2131166289);
        String string = resources.getString(2131890040);
        float dimension2 = resources.getDimension(2131166288);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-288325942")) {
            c12 = 3;
            string = (String) iSurgeon2.surgeon$dispatch("-288325942", new Object[]{this, string, Float.valueOf(f12), Float.valueOf(dimension2), paint2});
        } else {
            c12 = 3;
            float f13 = f12 - (dimension2 * 2.0f);
            if (paint2.measureText(string) > f13) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                string = InstrumentAPI.support(iSurgeon3, "-746831590") ? (String) iSurgeon3.surgeon$dispatch("-746831590", new Object[]{this, string, Float.valueOf(f13), paint2}) : d.b(string.substring(0, paint2.breakText(string, true, f13, null) - 2), "...");
            }
        }
        this.f30848e = string;
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "504184332")) {
            Float fValueOf = Float.valueOf(f12);
            Object[] objArr = new Object[4];
            objArr[0] = this;
            objArr[1] = string;
            objArr[2] = fValueOf;
            objArr[c12] = paint2;
            fA = ((Float) iSurgeon4.surgeon$dispatch("504184332", objArr)).floatValue();
        } else {
            fA = a(f12, paint2.measureText(string));
        }
        this.f30856m = fA;
        float dimension3 = resources.getDimension(2131166292);
        this.f30857n = dimension3;
        this.f30858o = resources.getDimension(2131166291);
        float dimension4 = resources.getDimension(2131166293);
        float f14 = (dimension3 * 2.0f) + dimension4;
        this.f30860q = f14;
        this.f30859p = a(f12, (f14 * 3.0f) - dimension4);
        ISurgeon iSurgeon5 = $surgeonFlag;
        this.f30862s = InstrumentAPI.support(iSurgeon5, "392374020") ? (Bitmap) iSurgeon5.surgeon$dispatch("392374020", new Object[]{this, Integer.valueOf(dimensionPixelOffset3), Integer.valueOf(dimensionPixelOffset4)}) : Bitmap.createScaledBitmap(BitmapFactory.decodeResource(resources, 2131232759), dimensionPixelOffset3, dimensionPixelOffset4, true);
        this.f30846c = new a();
        this.f30849f = 0;
        this.f30861r = new RectF(0.0f, 0.0f, f12, dimensionPixelOffset2);
        this.f30847d = new int[]{CommonSearchBar.STROKE_ALPHA_OPAQUE, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR};
    }

    public static /* synthetic */ int access$104(PayTimeLoading payTimeLoading) {
        int i12 = payTimeLoading.f30849f + 1;
        payTimeLoading.f30849f = i12;
        return i12;
    }

    public static /* synthetic */ int access$144(PayTimeLoading payTimeLoading, int i12) {
        int i13 = payTimeLoading.f30849f % i12;
        payTimeLoading.f30849f = i13;
        return i13;
    }

    public final float a(float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778926193") ? ((Float) iSurgeon.surgeon$dispatch("-778926193", new Object[]{this, Float.valueOf(f12), Float.valueOf(f13)})).floatValue() : (f12 - f13) / 2.0f;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-761617075")) {
            iSurgeon.surgeon$dispatch("-761617075", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            removeCallbacks(this.f30846c);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776292944")) {
            iSurgeon.surgeon$dispatch("-776292944", new Object[]{this, canvas});
            return;
        }
        a aVar = this.f30846c;
        removeCallbacks(aVar);
        RectF rectF = this.f30861r;
        Paint paint = this.f30844a;
        float f12 = this.f30852i;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        Paint paint2 = this.f30845b;
        paint2.setAlpha(CommonSearchBar.STROKE_ALPHA_OPAQUE);
        int iSave = canvas.save();
        canvas.translate(this.f30854k, this.f30853j);
        canvas.drawBitmap(this.f30862s, 0.0f, 0.0f, paint2);
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        canvas.translate(this.f30856m, this.f30855l);
        canvas.drawText(this.f30848e, 0.0f, 0.0f, paint2);
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(this.f30859p, this.f30858o);
        for (int i12 = 0; i12 < 3; i12++) {
            paint2.setAlpha(this.f30847d[i12]);
            canvas.drawCircle(0.0f, 0.0f, this.f30857n, paint2);
            canvas.translate(this.f30860q, 0.0f);
        }
        canvas.restoreToCount(iSave3);
        postDelayed(aVar, 300L);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105437395")) {
            iSurgeon.surgeon$dispatch("105437395", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
        } else {
            setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(this.f30850g, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(this.f30851h, UCCore.VERIFY_POLICY_QUICK));
        }
    }
}
