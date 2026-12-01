package z61;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyReloginFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyReloginFragment a;

    public p(SkyPasskeyReloginFragment skyPasskeyReloginFragment) {
        this.a = skyPasskeyReloginFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1148090944")) {
            iSurgeon.surgeon$dispatch("-1148090944", new Object[]{this, view});
            return;
        }
        SkyShellActivity skyShellActivity = this.a.q;
        if (skyShellActivity != null) {
            skyShellActivity.onSwitchToLogin();
        }
    }
}
