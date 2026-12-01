package com.lazada.msg.ui.component.inputpanel;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements View.OnKeyListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputPanel f47839a;

    public d(InputPanel inputPanel) {
        this.f47839a = inputPanel;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i12, KeyEvent keyEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "939973697")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("939973697", new Object[]{this, view, Integer.valueOf(i12), keyEvent})).booleanValue();
        }
        if (i12 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        InputPanel inputPanel = this.f47839a;
        inputPanel.dispatch(new Event<>(InputPanel.EVENT_REQUEST_DELETE_TEXT, inputPanel.f47825a.getText()));
        return true;
    }
}
