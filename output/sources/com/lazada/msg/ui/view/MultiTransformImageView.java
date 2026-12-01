package com.lazada.msg.ui.view;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.view.e.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class MultiTransformImageView extends TransformImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f48320j;

    public MultiTransformImageView(Context context) {
        this(context, null);
    }

    public void init(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110000733")) {
            iSurgeon.surgeon$dispatch("2110000733", new Object[]{this, context});
            return;
        }
        e eVar = new e();
        eVar.f48407g = 0;
        eVar.f48408h = 0;
        eVar.f48409i = new PointF();
        eVar.f48419s = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        eVar.f48402b = scaledTouchSlop;
        eVar.f48404d = viewConfiguration.getScaledMinimumFlingVelocity();
        eVar.f48405e = viewConfiguration.getScaledMaximumFlingVelocity();
        eVar.f48401a = new Scroller(context);
        eVar.f48421u = eVar.new b();
        viewConfiguration.getScaledDoubleTapSlop();
        eVar.f48403c = scaledTouchSlop * scaledTouchSlop;
        this.f48320j = eVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579197338")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1579197338", new Object[]{this, motionEvent})).booleanValue();
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.c(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIsDoubleTapZoomEnabled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017947309")) {
            iSurgeon.surgeon$dispatch("2017947309", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.f(z12);
        }
    }

    public void setIsLongpressEnabled(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028741589")) {
            iSurgeon.surgeon$dispatch("-2028741589", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.d(z12);
        }
    }

    public void setOnDoubleTapListener(e.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351843218")) {
            iSurgeon.surgeon$dispatch("1351843218", new Object[]{this, cVar});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.e();
        }
    }

    public void setOnGestureListener(e.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761033828")) {
            iSurgeon.surgeon$dispatch("761033828", new Object[]{this, dVar});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.g();
        }
    }

    public void setOnImageFlingListener(e.InterfaceC0394e interfaceC0394e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468134656")) {
            iSurgeon.surgeon$dispatch("1468134656", new Object[]{this, interfaceC0394e});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.h();
        }
    }

    public void setOnMoveListener(e.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93213184")) {
            iSurgeon.surgeon$dispatch("-93213184", new Object[]{this, fVar});
            return;
        }
        e eVar = this.f48320j;
        if (eVar != null) {
            eVar.i();
        }
    }

    public MultiTransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MultiTransformImageView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        init(context);
    }
}
