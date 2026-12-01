package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationSettingActivity a;

    public class a implements qo1.d.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // qo1.d.b
        public final void a(LanguageBean languageBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1140577637")) {
                iSurgeon.surgeon$dispatch("1140577637", new Object[]{this, languageBean});
                return;
            }
            k kVar = k.this;
            kVar.a.h = languageBean.getLangName();
            kVar.a.i = languageBean.getBreviary();
            kVar.a.c.setText(kVar.a.h);
            TranslationSettingActivity translationSettingActivity = kVar.a;
            TranslationSettingActivity.access$700(translationSettingActivity, translationSettingActivity.i);
        }
    }

    public k(TranslationSettingActivity translationSettingActivity) {
        this.a = translationSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107723725")) {
            iSurgeon.surgeon$dispatch("-107723725", new Object[]{this, view});
            return;
        }
        TranslationSettingActivity translationSettingActivity = this.a;
        translationSettingActivity.f = new qo1.d(translationSettingActivity);
        translationSettingActivity.f.b(translationSettingActivity.g);
        translationSettingActivity.f.c(new a());
        translationSettingActivity.f.d(translationSettingActivity.h);
        translationSettingActivity.f.show();
    }
}
