package q30;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final b a = new b();
    }

    public static b s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1671815932") ? (b) iSurgeon.surgeon$dispatch("1671815932", new Object[0]) : a.a;
    }

    @Override // q30.e
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "470264820") ? ((Boolean) iSurgeon.surgeon$dispatch("470264820", new Object[]{this})).booleanValue() : y20.a.X().c0();
    }

    @Override // q30.e
    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1234405832")) {
            iSurgeon.surgeon$dispatch("1234405832", new Object[]{this, Boolean.valueOf(z)});
        } else {
            y20.a.X().x0(z);
        }
    }

    @Override // q30.e
    public final List<BaseConfigItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29341290") ? (List) iSurgeon.surgeon$dispatch("29341290", new Object[]{this}) : y20.a.X().M();
    }

    @Override // q30.e
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1436594532") ? ((Boolean) iSurgeon.surgeon$dispatch("1436594532", new Object[]{this})).booleanValue() : y20.a.X().f0();
    }

    @Override // q30.e
    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-306305908") ? (List) iSurgeon.surgeon$dispatch("-306305908", new Object[]{this}) : y20.a.X().C();
    }

    @Override // q30.e
    public final List<JSONObject> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8178686")) {
            return (List) iSurgeon.surgeon$dispatch("8178686", new Object[]{this});
        }
        return null;
    }

    @Override // q30.e
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1889113390")) {
            iSurgeon.surgeon$dispatch("1889113390", new Object[]{this});
        } else {
            y20.a.X().l();
        }
    }

    @Override // q30.e
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820074670")) {
            iSurgeon.surgeon$dispatch("-820074670", new Object[]{this});
        }
    }

    @Override // q30.e
    public final void i(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069531908")) {
            iSurgeon.surgeon$dispatch("-2069531908", new Object[]{this, baseConfigItem});
        } else {
            y20.a.X().c(baseConfigItem);
        }
    }

    @Override // q30.e
    public final void j(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260214839")) {
            iSurgeon.surgeon$dispatch("260214839", new Object[]{this, jSONObject});
        }
    }

    @Override // q30.e
    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1444182407")) {
            iSurgeon.surgeon$dispatch("-1444182407", new Object[]{this, Boolean.TRUE});
        }
    }

    @Override // q30.e
    public final void l(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1974788028")) {
            iSurgeon.surgeon$dispatch("1974788028", new Object[]{this, Boolean.valueOf(z)});
        } else {
            y20.a.X().z0(z);
        }
    }

    @Override // q30.e
    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352964890")) {
            iSurgeon.surgeon$dispatch("-352964890", new Object[]{this});
        } else {
            y20.a.X().m();
        }
    }

    @Override // q30.e
    public final void n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593220624")) {
            iSurgeon.surgeon$dispatch("593220624", new Object[]{this, str});
        } else {
            y20.a.X().t0(str);
        }
    }

    @Override // q30.e
    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652793573")) {
            iSurgeon.surgeon$dispatch("1652793573", new Object[]{this, Boolean.valueOf(z)});
        } else {
            y20.a.X().y0(z);
        }
    }

    @Override // q30.e
    public final void p(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479923885")) {
            iSurgeon.surgeon$dispatch("-1479923885", new Object[]{this, baseConfigItem});
        } else {
            y20.a.X().u0(baseConfigItem);
        }
    }

    @Override // q30.e
    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1953159643") ? ((Boolean) iSurgeon.surgeon$dispatch("1953159643", new Object[]{this})).booleanValue() : y20.a.X().e0();
    }

    @Override // q30.e
    public final void r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1292948487")) {
            iSurgeon.surgeon$dispatch("1292948487", new Object[]{this, str});
        } else {
            y20.a.X().b(str);
        }
    }
}
