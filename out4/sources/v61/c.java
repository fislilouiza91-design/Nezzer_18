package v61;

import android.view.View;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public c(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937320510")) {
            iSurgeon.surgeon$dispatch("937320510", new Object[]{this, view});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        ReloginConfig reloginConfig = skyReloginPassFragment.E;
        int i = reloginConfig.loginType;
        if (i == 0) {
            reloginConfig.loginType = 4;
            skyReloginPassFragment.b3();
        } else if (i == 4) {
            reloginConfig.loginType = 0;
            skyReloginPassFragment.c3();
        }
    }
}
