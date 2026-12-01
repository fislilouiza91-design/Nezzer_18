package com.alibaba.global.payment.ui.widgets;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnectionWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends InputConnectionWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1761776889")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1761776889", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).booleanValue();
        }
        if (i12 == 1 || i13 == 0 || i12 == 0) {
            return sendKeyEvent(new KeyEvent(0, 67)) && sendKeyEvent(new KeyEvent(1, 67));
        }
        return super.deleteSurroundingText(i12, i13);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642284876")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1642284876", new Object[]{this, keyEvent})).booleanValue();
        }
        if (keyEvent.getKeyCode() == 67) {
            keyEvent.getAction();
        }
        return super.sendKeyEvent(keyEvent);
    }
}
