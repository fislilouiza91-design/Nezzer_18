package at;

import bg0.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.jscore.uniapi.user.AHEUniAPIUser;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AHEUniAPIUser.a a;

    public a(AHEUniAPIUser.a aVar) {
        this.a = aVar;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1516959183")) {
            iSurgeon.surgeon$dispatch("1516959183", new Object[]{this});
        } else {
            this.a.a(null);
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455114238")) {
            iSurgeon.surgeon$dispatch("1455114238", new Object[]{this});
        } else {
            this.a.b(b.a.a());
        }
    }
}
