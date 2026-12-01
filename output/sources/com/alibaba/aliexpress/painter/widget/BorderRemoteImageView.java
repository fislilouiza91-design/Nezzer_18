package com.alibaba.aliexpress.painter.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class BorderRemoteImageView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int NO_COLOR_VAL = -1;
    public int C;
    public Paint D;
    public Rect E;

    public BorderRemoteImageView(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.C = -1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21303372")) {
            iSurgeon.surgeon$dispatch("21303372", new Object[]{this, context, attributeSet});
            return;
        }
        if (context == null || attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f25030h4)) == null) {
            return;
        }
        this.C = typedArrayObtainStyledAttributes.getColor(7, -1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 1);
        if (this.C != -1) {
            Paint paint = new Paint();
            this.D = paint;
            paint.setColor(this.C);
            this.D.setStrokeWidth(dimensionPixelSize);
            this.E = new Rect();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Rect rect;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1693696264")) {
            iSurgeon.surgeon$dispatch("1693696264", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        if (this.C == -1 || this.D == null || (rect = this.E) == null) {
            return;
        }
        canvas.getClipBounds(rect);
        this.D.setColor(this.C);
        this.D.setAntiAlias(true);
        this.D.setStyle(Paint.Style.STROKE);
        canvas.drawRect(this.E, this.D);
    }

    public void showBorder(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-227860500")) {
            iSurgeon.surgeon$dispatch("-227860500", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.C = i12;
        if (i12 == -1) {
            this.D = null;
            this.E = null;
        } else {
            if (this.D == null) {
                this.D = new Paint();
                this.E = new Rect();
            }
            this.D.setColor(this.C);
        }
    }
}
