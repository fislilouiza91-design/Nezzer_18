package v61;

import android.text.Editable;
import android.text.Selection;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import com.aliexpress.sky.user.widgets.SkyPasswordEditTextWithEye;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements SkyPasswordEditTextWithEye.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public r(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247691384")) {
            iSurgeon.surgeon$dispatch("-247691384", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            Editable text = this.a.l.getText();
            Selection.setSelection(text, text.length());
        }
    }
}
