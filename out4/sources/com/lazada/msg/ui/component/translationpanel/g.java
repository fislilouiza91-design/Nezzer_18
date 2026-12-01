package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationPanel a;

    public g(TranslationPanel translationPanel) {
        this.a = translationPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444568787")) {
            iSurgeon.surgeon$dispatch("-444568787", new Object[]{this, view});
        } else {
            TranslationPanel translationPanel = this.a;
            translationPanel.n.b(translationPanel.p, translationPanel);
        }
    }
}
