package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TranslationSettingActivity f48034a;

    public j(TranslationSettingActivity translationSettingActivity) {
        this.f48034a = translationSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902380116")) {
            iSurgeon.surgeon$dispatch("1902380116", new Object[]{this, view});
        } else {
            this.f48034a.finish();
        }
    }
}
