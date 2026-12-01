package com.aliexpress.component.photopicker;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class r implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TakePhotoFragment a;

    public r(TakePhotoFragment takePhotoFragment) {
        this.a = takePhotoFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136790952")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1136790952", new Object[]{this, view, motionEvent})).booleanValue();
        }
        try {
            TakePhotoFragment.G2(this.a, motionEvent.getX(), motionEvent.getY());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
        return true;
    }
}
