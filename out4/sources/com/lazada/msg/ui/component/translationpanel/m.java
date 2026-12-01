package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationSettingActivity a;

    public m(TranslationSettingActivity translationSettingActivity) {
        this.a = translationSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167035889")) {
            iSurgeon.surgeon$dispatch("167035889", new Object[]{this, view});
            return;
        }
        TranslationSettingActivity translationSettingActivity = this.a;
        if (Boolean.parseBoolean(translationSettingActivity.getString(2131888726))) {
            translationSettingActivity.n.g(translationSettingActivity.i, translationSettingActivity.k);
        } else {
            translationSettingActivity.onSetLanguageSuccess();
        }
    }
}
