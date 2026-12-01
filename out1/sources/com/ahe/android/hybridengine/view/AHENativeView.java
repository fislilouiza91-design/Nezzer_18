package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeView extends View implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5464a;

    public AHENativeView(Context context) {
        super(context);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1266191642")) {
            iSurgeon.surgeon$dispatch("1266191642", new Object[]{this, dVar});
        } else {
            this.f5464a = a.c(this.f5464a, dVar);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1613865331") ? (String) iSurgeon.surgeon$dispatch("-1613865331", new Object[]{this}) : a.e(this.f5464a);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022158167")) {
            iSurgeon.surgeon$dispatch("-1022158167", new Object[]{this, canvas});
        } else {
            super.onDraw(canvas);
            a.d(this, canvas, this.f5464a);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326650167")) {
            iSurgeon.surgeon$dispatch("-326650167", new Object[]{this, bitmap});
        } else {
            a.f(this.f5464a, bitmap);
        }
    }

    public AHENativeView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public AHENativeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
