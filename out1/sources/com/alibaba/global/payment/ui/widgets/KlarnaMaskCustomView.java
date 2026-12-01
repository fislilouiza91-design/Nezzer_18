package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class KlarnaMaskCustomView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m0 f12060a;

    public KlarnaMaskCustomView(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1989808892") ? ((Boolean) iSurgeon.surgeon$dispatch("1989808892", new Object[]{this, motionEvent})).booleanValue() : super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160342605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("160342605", new Object[]{this, motionEvent})).booleanValue();
        }
        if (isEnabled()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        m0 m0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "673538103")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("673538103", new Object[]{this, motionEvent})).booleanValue();
        }
        if (isEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 1 && (m0Var = this.f12060a) != null) {
            m0Var.onTopMaskViewClicked();
        }
        return true;
    }

    public void setCallback(m0 m0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-521722347")) {
            iSurgeon.surgeon$dispatch("-521722347", new Object[]{this, m0Var});
        } else if (m0Var != null) {
            this.f12060a = m0Var;
        }
    }

    public KlarnaMaskCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
