package v61;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginSMSCodeReqFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements View.OnFocusChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginSMSCodeReqFragment a;

    public u(SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment) {
        this.a = skyReloginSMSCodeReqFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2019972385")) {
            iSurgeon.surgeon$dispatch("-2019972385", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        SkyReloginSMSCodeReqFragment skyReloginSMSCodeReqFragment = this.a;
        String strTrim = skyReloginSMSCodeReqFragment.k.getText().toString().trim();
        if (!z && TextUtils.isEmpty(strTrim)) {
            skyReloginSMSCodeReqFragment.k.setBackgroundResource(2131234307);
        } else {
            skyReloginSMSCodeReqFragment.k.setBackgroundResource(2131234167);
        }
        skyReloginSMSCodeReqFragment.P2(strTrim);
    }
}
