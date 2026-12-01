package com.lazada.msg.ui.fragment;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.inputpanel.InputPanelPresenter;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements InputPanelPresenter.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MessageListFragment a;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1508353482")) {
                iSurgeon.surgeon$dispatch("-1508353482", new Object[]{this});
                return;
            }
            MessageFlowWidget messageFlowWidget = h.this.a.c;
            if (messageFlowWidget != null) {
                messageFlowWidget.scrollToBottom(false);
            }
        }
    }

    public h(MessageListFragment messageListFragment) {
        this.a = messageListFragment;
    }

    @Override // com.lazada.msg.ui.component.inputpanel.InputPanelPresenter.b
    public final void a(InputPanelPresenter.PanelType panelType, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605510440")) {
            iSurgeon.surgeon$dispatch("1605510440", new Object[]{this, panelType, Boolean.valueOf(z)});
        } else if (z) {
            this.a.r.postDelayed(new a(), 200L);
        }
    }
}
