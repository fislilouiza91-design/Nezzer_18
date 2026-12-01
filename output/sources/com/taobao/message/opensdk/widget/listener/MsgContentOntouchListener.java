package com.taobao.message.opensdk.widget.listener;

import android.content.ActivityNotFoundException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.MessageLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgContentOntouchListener implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MsgContentOntouchListener";
    private boolean isLongClick;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1037737073")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1037737073", new Object[]{this, view, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 1 && this.isLongClick) {
            this.isLongClick = false;
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.isLongClick = false;
        }
        if (!(view instanceof TextView)) {
            return false;
        }
        try {
            return ((TextView) view).onTouchEvent(motionEvent);
        } catch (ActivityNotFoundException e12) {
            MessageLog.w(TAG, e12, new Object[0]);
            return true;
        } catch (SecurityException e13) {
            MessageLog.w(TAG, e13, new Object[0]);
            return true;
        }
    }

    public void setIsLongClick(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623361788")) {
            iSurgeon.surgeon$dispatch("-623361788", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.isLongClick = z12;
        }
    }
}
