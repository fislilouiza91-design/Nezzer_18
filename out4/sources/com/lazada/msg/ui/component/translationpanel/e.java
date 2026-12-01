package com.lazada.msg.ui.component.translationpanel;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationPanel a;

    public e(TranslationPanel translationPanel) {
        this.a = translationPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-719328401")) {
            iSurgeon.surgeon$dispatch("-719328401", new Object[]{this, view});
            return;
        }
        Intent intent = new Intent();
        TranslationPanel translationPanel = this.a;
        intent.putExtra("account_id", translationPanel.m);
        intent.setClass(translationPanel.a, TranslationSettingActivity.class);
        ((Activity) translationPanel.a).startActivityForResult(intent, 1);
    }
}
