package com.lazada.msg.ui.fragment;

import android.view.MotionEvent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.combinepanel.MessagePanel;
import com.taobao.message.opensdk.component.panel.MessageInputStateEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i implements View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageListFragment a;

    public i(MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MessagePanel messagePanel;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475607658")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1475607658", new Object[]{this, view, motionEvent})).booleanValue();
        }
        int action = motionEvent.getAction();
        MessageListFragment messageListFragment = this.a;
        if (action == 0) {
            messageListFragment.F = true;
            return false;
        }
        if (messageListFragment.F && (messagePanel = messageListFragment.a) != null) {
            messageListFragment.F = false;
            messagePanel.hideBottomViewExcept(MessageInputStateEnum.VIEW_NONE);
        }
        return false;
    }
}
