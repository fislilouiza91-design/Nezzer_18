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
    public e j;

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
        eVar.g = 0;
        eVar.h = 0;
        eVar.i = new PointF();
        eVar.s = true;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        eVar.b = scaledTouchSlop;
        eVar.d = viewConfiguration.getScaledMinimumFlingVelocity();
        eVar.e = viewConfiguration.getScaledMaximumFlingVelocity();
        eVar.a = new Scroller(context);
        eVar.u = eVar.new b();
        viewConfiguration.getScaledDoubleTapSlop();
        eVar.c = scaledTouchSlop * scaledTouchSlop;
        this.j = eVar;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579197338")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1579197338", new Object[]{this, motionEvent})).booleanValue();
        }
        e eVar = this.j;
        if (eVar != null) {
            eVar.c(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIsDoubleTapZoomEnabled(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2017947309")) {
            iSurgeon.surgeon$dispatch("2017947309", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e eVar = this.j;
        if (eVar != null) {
            eVar.f(z);
        }
    }

    public void setIsLongpressEnabled(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2028741589")) {
            iSurgeon.surgeon$dispatch("-2028741589", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        e eVar = this.j;
        if (eVar != null) {
            eVar.d(z);
        }
    }

    public void setOnDoubleTapListener(e.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1351843218")) {
            iSurgeon.surgeon$dispatch("1351843218", new Object[]{this, cVar});
            return;
        }
        e eVar = this.j;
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
        e eVar = this.j;
        if (eVar != null) {
            eVar.g();
        }
    }

    public void setOnImageFlingListener(e.InterfaceC0049e interfaceC0049e) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468134656")) {
            iSurgeon.surgeon$dispatch("1468134656", new Object[]{this, interfaceC0049e});
            return;
        }
        e eVar = this.j;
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
        e eVar = this.j;
        if (eVar != null) {
            eVar.i();
        }
    }

    public MultiTransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MultiTransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }
}
