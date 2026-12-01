package rv;

import android.app.Activity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;

    public b(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "540778053")) {
            iSurgeon.surgeon$dispatch("540778053", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258270280")) {
            iSurgeon.surgeon$dispatch("1258270280", new Object[]{this});
        } else {
            Nav.d(this.a).z(this.b);
        }
    }
}
