package com.lazada.msg.ui.component.inputpanel;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.uicommon.model.Event;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ InputPanel a;

    public b(InputPanel inputPanel) {
        this.a = inputPanel;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1412951967")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1412951967", new Object[]{this, view, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 4) {
            Boolean bool = Boolean.TRUE;
            Event<?> event = new Event<>(InputPanel.EVENT_INPUT_FOCUS_CHANGED, bool, bool);
            InputPanel inputPanel = this.a;
            inputPanel.dispatch(event);
            inputPanel.hideChatExpressionView();
            inputPanel.hideChatMoreView();
            if (inputPanel.h != null) {
                inputPanel.h.a();
            }
        }
        return false;
    }
}
