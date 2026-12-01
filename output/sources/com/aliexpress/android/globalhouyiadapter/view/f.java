package com.aliexpress.android.globalhouyiadapter.view;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518207856")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1518207856", new Object[]{this, view, motionEvent})).booleanValue();
        }
        return true;
    }
}
