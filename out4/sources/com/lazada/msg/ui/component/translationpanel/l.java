package com.lazada.msg.ui.component.translationpanel;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.dialog.LanguageBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ TranslationSettingActivity a;

    public class a implements qo1.d.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // qo1.d.b
        public final void a(LanguageBean languageBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1300044122")) {
                iSurgeon.surgeon$dispatch("-1300044122", new Object[]{this, languageBean});
                return;
            }
            l lVar = l.this;
            lVar.a.k = languageBean.getBreviary();
            lVar.a.j = languageBean.getLangName();
            lVar.a.d.setText(lVar.a.j);
        }
    }

    public l(TranslationSettingActivity translationSettingActivity) {
        this.a = translationSettingActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117827566")) {
            iSurgeon.surgeon$dispatch("-2117827566", new Object[]{this, view});
            return;
        }
        TranslationSettingActivity translationSettingActivity = this.a;
        translationSettingActivity.f = new qo1.d(translationSettingActivity);
        translationSettingActivity.f.b(TranslationSettingActivity.access$800(translationSettingActivity, translationSettingActivity.i));
        translationSettingActivity.f.d(translationSettingActivity.j);
        translationSettingActivity.f.c(new a());
        translationSettingActivity.f.show();
    }
}
