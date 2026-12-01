package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeFastText extends View implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f5420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f5421c;
    public StaticLayout staticLayout;

    public AHENativeFastText(Context context) {
        this(context, null);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107695254")) {
            iSurgeon.surgeon$dispatch("1107695254", new Object[]{this, dVar});
        } else {
            this.f5421c = a.c(this.f5421c, dVar);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-570967287") ? (String) iSurgeon.surgeon$dispatch("-570967287", new Object[]{this}) : a.e(this.f5421c);
    }

    public StaticLayout getStaticLayout() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1041985736") ? (StaticLayout) iSurgeon.surgeon$dispatch("-1041985736", new Object[]{this}) : this.staticLayout;
    }

    public float getTranslateY() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334801502") ? ((Float) iSurgeon.surgeon$dispatch("334801502", new Object[]{this})).floatValue() : this.f5419a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886032301")) {
            iSurgeon.surgeon$dispatch("1886032301", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        a.d(this, canvas, this.f5421c);
        canvas.save();
        canvas.translate(this.f5420b, this.f5419a);
        StaticLayout staticLayout = this.staticLayout;
        if (staticLayout != null) {
            staticLayout.draw(canvas);
        }
        canvas.restore();
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-63376179")) {
            iSurgeon.surgeon$dispatch("-63376179", new Object[]{this, bitmap});
        } else {
            a.f(this.f5421c, bitmap);
        }
    }

    public void setStaticLayout(StaticLayout staticLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971217806")) {
            iSurgeon.surgeon$dispatch("-971217806", new Object[]{this, staticLayout});
        } else {
            this.staticLayout = staticLayout;
        }
    }

    public void setTranslateX(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "847862685")) {
            iSurgeon.surgeon$dispatch("847862685", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5420b = f10;
        }
    }

    public void setTranslateY(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "848786206")) {
            iSurgeon.surgeon$dispatch("848786206", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5419a = f10;
        }
    }

    public AHENativeFastText(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AHENativeFastText(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
