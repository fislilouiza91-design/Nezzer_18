package k61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g implements q61.g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ q61.j a;

    public g(q61.j jVar) {
        this.a = jVar;
    }

    @Override // q61.g
    public final void a(String str, Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329103305")) {
            iSurgeon.surgeon$dispatch("-329103305", new Object[]{this, str, map});
            return;
        }
        q61.j jVar = this.a;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("utdid", ne.a.c(o.c));
        jVar.a(str, map);
    }

    @Override // q61.g
    public final void c(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050618244")) {
            iSurgeon.surgeon$dispatch("2050618244", new Object[]{this, map});
        } else {
            this.a.c(map);
        }
    }

    @Override // q61.i
    public final void d(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000074309")) {
            iSurgeon.surgeon$dispatch("-1000074309", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE});
        } else {
            this.a.d(skyBaseTrackFragment);
        }
    }

    @Override // q61.g
    public final void e(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550779942")) {
            iSurgeon.surgeon$dispatch("550779942", new Object[]{this, str, "Sns_Fragment_Is_Showing", map});
        } else {
            this.a.e(str, map);
        }
    }

    @Override // q61.i
    public final void g(SkyBaseTrackFragment skyBaseTrackFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99952200")) {
            iSurgeon.surgeon$dispatch("-99952200", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE});
        } else {
            this.a.g(skyBaseTrackFragment);
        }
    }

    @Override // q61.i
    public final void h(SkyBaseTrackFragment skyBaseTrackFragment, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12440820")) {
            iSurgeon.surgeon$dispatch("-12440820", new Object[]{this, skyBaseTrackFragment, Boolean.FALSE, map});
        } else {
            this.a.h(skyBaseTrackFragment, map);
        }
    }

    @Override // q61.g
    public final void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050770494")) {
            iSurgeon.surgeon$dispatch("2050770494", new Object[]{this, str, str2});
        } else {
            this.a.i(str, str2);
        }
    }

    @Override // q61.g
    public final void l(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43291015")) {
            iSurgeon.surgeon$dispatch("43291015", new Object[]{this, str, "Sns_Account_Click", map});
        } else {
            this.a.l(str, map);
        }
    }
}
