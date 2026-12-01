package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m0 implements SkyEditTextForPassword.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public m0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1049071920")) {
            iSurgeon.surgeon$dispatch("1049071920", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        if (skyLoginOrRegisterFragment.i) {
            RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234162);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout3 = skyLoginOrRegisterFragment.d1;
        if (relativeLayout3 != null) {
            relativeLayout3.setBackgroundResource(2131234175);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-626064169")) {
            iSurgeon.surgeon$dispatch("-626064169", new Object[]{this});
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500851655")) {
            iSurgeon.surgeon$dispatch("-500851655", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        skyLoginOrRegisterFragment.F = true;
        TextView textView = skyLoginOrRegisterFragment.a1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int size = skyLoginOrRegisterFragment.y1.size();
        for (int i = 0; i < size; i++) {
            yl.i1 i1VarA = yl.i1.b.a();
            Boolean boolValueOf = null;
            if (i1VarA != null) {
                SkyEditTextForPassword skyEditTextForPassword = skyLoginOrRegisterFragment.T;
                boolValueOf = Boolean.valueOf(i1VarA.e(i, skyEditTextForPassword != null ? skyEditTextForPassword.getText() : null));
            }
            if (Boolean.TRUE.equals(boolValueOf)) {
                skyLoginOrRegisterFragment.y1.get(i).onCheckedSuccess();
            } else {
                skyLoginOrRegisterFragment.F = false;
                skyLoginOrRegisterFragment.y1.get(i).onCheckedFailed();
            }
        }
        RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(skyLoginOrRegisterFragment.F);
        }
        if (skyLoginOrRegisterFragment.F || !skyLoginOrRegisterFragment.E) {
            if (skyLoginOrRegisterFragment.i) {
                RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
                if (relativeLayout2 != null) {
                    relativeLayout2.setBackgroundResource(2131234149);
                    return;
                }
                return;
            }
            RelativeLayout relativeLayout3 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234173);
                return;
            }
            return;
        }
        if (skyLoginOrRegisterFragment.i) {
            RelativeLayout relativeLayout4 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout4 != null) {
                relativeLayout4.setBackgroundResource(2131234162);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout5 = skyLoginOrRegisterFragment.d1;
        if (relativeLayout5 != null) {
            relativeLayout5.setBackgroundResource(2131234175);
        }
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForPassword.b
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2108168179")) {
            iSurgeon.surgeon$dispatch("2108168179", new Object[]{this});
            return;
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = this.a.S;
        if (skyEditTextForEmailOrPhone != null) {
            skyEditTextForEmailOrPhone.clearFocus();
        }
    }
}
