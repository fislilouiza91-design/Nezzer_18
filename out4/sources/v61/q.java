package v61;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class q implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public q(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548716937")) {
            iSurgeon.surgeon$dispatch("-1548716937", new Object[]{this, view});
            return;
        }
        q61.g gVarF = c0.g().f();
        if (gVarF != null) {
            gVarF.i(this.a.getPage(), "Password_Click");
        }
    }
}
