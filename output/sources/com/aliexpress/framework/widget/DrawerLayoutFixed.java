package com.aliexpress.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.drawerlayout.widget.DrawerLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DrawerLayoutFixed extends DrawerLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public DrawerLayoutFixed(Context context) {
        super(context);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721889553")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1721889553", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e12) {
            l.d("DrawerLayoutFixed", e12, new Object[0]);
            return false;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890300587")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-890300587", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e12) {
            l.d("DrawerLayoutFixed", e12, new Object[0]);
            return false;
        }
    }

    public DrawerLayoutFixed(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DrawerLayoutFixed(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
    }
}
