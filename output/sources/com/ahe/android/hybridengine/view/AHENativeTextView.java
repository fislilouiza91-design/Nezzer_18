package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeTextView extends TextView implements j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f7566a;

    public AHENativeTextView(Context context) {
        super(context);
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void createBackgroundImageHandler(com.ahe.android.hybridengine.widget.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344136083")) {
            iSurgeon.surgeon$dispatch("-344136083", new Object[]{this, dVar});
        } else {
            this.f7566a = a.c(this.f7566a, dVar);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public String getBackgroundImageUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-208452192") ? (String) iSurgeon.surgeon$dispatch("-208452192", new Object[]{this}) : a.e(this.f7566a);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485982986")) {
            iSurgeon.surgeon$dispatch("-1485982986", new Object[]{this, canvas});
        } else {
            a.d(this, canvas, this.f7566a);
            super.onDraw(canvas);
        }
    }

    @Override // com.ahe.android.hybridengine.view.j
    public void setBackgroundImageBitmap(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883668438")) {
            iSurgeon.surgeon$dispatch("883668438", new Object[]{this, bitmap});
        } else {
            a.f(this.f7566a, bitmap);
        }
    }

    public AHENativeTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AHENativeTextView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
