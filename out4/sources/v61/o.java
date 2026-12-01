package v61;

import android.text.TextUtils;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o implements View.OnFocusChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public o(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372479205")) {
            iSurgeon.surgeon$dispatch("-372479205", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        SkyReloginPassFragment skyReloginPassFragment = this.a;
        String strTrim = skyReloginPassFragment.j.getText().toString().trim();
        if (!z && TextUtils.isEmpty(strTrim)) {
            skyReloginPassFragment.j.setBackgroundResource(2131234307);
        } else {
            skyReloginPassFragment.j.setBackgroundResource(2131234167);
        }
        skyReloginPassFragment.Z2(strTrim);
    }
}
