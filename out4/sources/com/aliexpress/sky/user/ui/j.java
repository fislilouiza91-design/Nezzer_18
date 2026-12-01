package com.aliexpress.sky.user.ui;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;
import com.aliexpress.sky.user.widgets.SkyPasswordCheckTipText;
import kotlin.text.w;
import yl.i1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements SkyEditTextForPassword.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkySetPasswordActivity a;

    public j(SkySetPasswordActivity skySetPasswordActivity) {
        this.a = skySetPasswordActivity;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134605651")) {
            iSurgeon.surgeon$dispatch("-1134605651", new Object[]{this});
            return;
        }
        SkySetPasswordActivity skySetPasswordActivity = this.a;
        RelativeLayout relativeLayout = skySetPasswordActivity.r;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        RelativeLayout relativeLayout2 = skySetPasswordActivity.r;
        if (relativeLayout2 != null) {
            relativeLayout2.setBackgroundResource(2131234175);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1098797844")) {
            iSurgeon.surgeon$dispatch("1098797844", new Object[]{this});
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524620380")) {
            iSurgeon.surgeon$dispatch("524620380", new Object[]{this});
            return;
        }
        SkySetPasswordActivity skySetPasswordActivity = this.a;
        skySetPasswordActivity.b = true;
        TextView textView = skySetPasswordActivity.k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int size = skySetPasswordActivity.c.size();
        for (int i = 0; i < size; i++) {
            i1 i1VarA = i1.b.a();
            Boolean boolValueOf = null;
            if (i1VarA != null) {
                SkyEditTextForPassword skyEditTextForPassword = skySetPasswordActivity.h;
                boolValueOf = Boolean.valueOf(i1VarA.e(i, skyEditTextForPassword != null ? skyEditTextForPassword.getText() : null));
            }
            if (Boolean.TRUE.equals(boolValueOf)) {
                ((SkyPasswordCheckTipText) skySetPasswordActivity.c.get(i)).onCheckedSuccess();
            } else {
                skySetPasswordActivity.b = false;
                ((SkyPasswordCheckTipText) skySetPasswordActivity.c.get(i)).onCheckedFailed();
            }
        }
        RelativeLayout relativeLayout = skySetPasswordActivity.r;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(skySetPasswordActivity.b);
        }
        if (!skySetPasswordActivity.b) {
            RelativeLayout relativeLayout2 = skySetPasswordActivity.r;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234175);
                return;
            }
            return;
        }
        String strA = androidx.recyclerview.widget.b.a("ae_sky_ui", "newUICountryList", "US,SA,AE,QA,KW,BH,OM", "getInstance().getConfig(…                        )");
        String strG = tg0.e.q().g();
        kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
        if (w.u(strA, strG, false)) {
            RelativeLayout relativeLayout3 = skySetPasswordActivity.r;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234163);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout4 = skySetPasswordActivity.r;
        if (relativeLayout4 != null) {
            relativeLayout4.setBackgroundResource(2131234173);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161327082")) {
            iSurgeon.surgeon$dispatch("-1161327082", new Object[]{this});
        }
    }
}
