package com.aliexpress.module.qrcode.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ScanMaskView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f34896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f34897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f34898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34900e;

    public ScanMaskView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228477678")) {
            iSurgeon.surgeon$dispatch("228477678", new Object[]{this, canvas});
            return;
        }
        View viewFindViewById = this.f34900e != 0 ? getRootView().findViewById(this.f34900e) : null;
        if (viewFindViewById == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        viewFindViewById.getLocationOnScreen(iArr2);
        float f12 = (iArr2[0] - iArr[0]) + 1;
        float f13 = (iArr2[1] - iArr[1]) - 1;
        float width = (viewFindViewById.getWidth() + f12) - 2.0f;
        float height = (viewFindViewById.getHeight() + f13) - 2.0f;
        RectF rectF = this.f34898c;
        rectF.set(f12, f13, width, height);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f34896a);
        Paint paint = this.f34897b;
        float f14 = this.f34899d;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        canvas.restoreToCount(iSaveLayer);
    }

    public void setScanRectViewId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485358154")) {
            iSurgeon.surgeon$dispatch("-1485358154", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f34900e = i12;
        }
    }

    public ScanMaskView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScanMaskView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        Paint paint = new Paint(1);
        this.f34896a = paint;
        Paint paint2 = new Paint(1);
        this.f34897b = paint2;
        this.f34898c = new RectF();
        paint.setColor(Integer.MIN_VALUE);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStyle(style);
        this.f34899d = context.getResources().getDisplayMetrics().density * 10.0f;
    }
}
