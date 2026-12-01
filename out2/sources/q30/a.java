package q30;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class a implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Monitor.TargetField(name = "incremental_config_set")
    public CopyOnWriteArrayList a;

    @Monitor.TargetField(name = "incremental_config_items")
    public CopyOnWriteArrayList b;
    public CopyOnWriteArrayList c;
    public volatile boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile boolean g;

    /* JADX INFO: renamed from: q30.a$a, reason: collision with other inner class name */
    public static class C0185a {
        public static final a a;

        static {
            a aVar = new a();
            aVar.a = new CopyOnWriteArrayList();
            aVar.b = new CopyOnWriteArrayList();
            aVar.c = new CopyOnWriteArrayList();
            aVar.d = false;
            aVar.e = false;
            aVar.f = false;
            aVar.g = false;
            a = aVar;
        }
    }

    public static e s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108620064")) {
            return (e) iSurgeon.surgeon$dispatch("-2108620064", new Object[0]);
        }
        return !PopLayer.m().x() ? b.s() : C0185a.a;
    }

    @Override // q30.e
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1821804610") ? ((Boolean) iSurgeon.surgeon$dispatch("-1821804610", new Object[]{this})).booleanValue() : this.g;
    }

    @Override // q30.e
    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614176402")) {
            iSurgeon.surgeon$dispatch("1614176402", new Object[]{this, Boolean.valueOf(z)});
        } else {
            t30.f.a("ConfigIncrementalInfoManager, setIsDirty %s", Boolean.valueOf(z));
            this.g = z;
        }
    }

    @Override // q30.e
    public final List<BaseConfigItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1716860640") ? (List) iSurgeon.surgeon$dispatch("1716860640", new Object[]{this}) : this.b;
    }

    @Override // q30.e
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1710847782")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1710847782", new Object[]{this})).booleanValue();
        }
        return this.d || this.e;
    }

    @Override // q30.e
    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1484436862") ? (List) iSurgeon.surgeon$dispatch("-1484436862", new Object[]{this}) : this.a;
    }

    @Override // q30.e
    public final List<JSONObject> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "617685364") ? (List) iSurgeon.surgeon$dispatch("617685364", new Object[]{this}) : this.c;
    }

    @Override // q30.e
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828508296")) {
            iSurgeon.surgeon$dispatch("-828508296", new Object[]{this});
        } else {
            this.a.clear();
        }
    }

    @Override // q30.e
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123644444")) {
            iSurgeon.surgeon$dispatch("123644444", new Object[]{this});
        } else {
            this.c.clear();
        }
    }

    @Override // q30.e
    public final void i(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "43549894")) {
            iSurgeon.surgeon$dispatch("43549894", new Object[]{this, baseConfigItem});
        } else {
            this.b.add(baseConfigItem);
        }
    }

    @Override // q30.e
    public final void j(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459546751")) {
            iSurgeon.surgeon$dispatch("-1459546751", new Object[]{this, jSONObject});
        } else {
            if (jSONObject == null) {
                return;
            }
            this.c.add(jSONObject);
        }
    }

    @Override // q30.e
    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1815697519")) {
            iSurgeon.surgeon$dispatch("1815697519", new Object[]{this, Boolean.TRUE});
        } else {
            this.f = true;
        }
    }

    @Override // q30.e
    public final void l(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440670002")) {
            iSurgeon.surgeon$dispatch("1440670002", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    @Override // q30.e
    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647289168")) {
            iSurgeon.surgeon$dispatch("-647289168", new Object[]{this});
        } else {
            this.b.clear();
        }
    }

    @Override // q30.e
    public final void n(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "889976794")) {
            iSurgeon.surgeon$dispatch("889976794", new Object[]{this, str});
        } else {
            this.a.remove(str);
        }
    }

    @Override // q30.e
    public final void o(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843315035")) {
            iSurgeon.surgeon$dispatch("843315035", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.e = z;
        }
    }

    @Override // q30.e
    public final void p(BaseConfigItem baseConfigItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1995617975")) {
            iSurgeon.surgeon$dispatch("-1995617975", new Object[]{this, baseConfigItem});
        } else {
            this.b.remove(baseConfigItem);
        }
    }

    @Override // q30.e
    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1540614447") ? ((Boolean) iSurgeon.surgeon$dispatch("-1540614447", new Object[]{this})).booleanValue() : this.f;
    }

    @Override // q30.e
    public final void r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314499459")) {
            iSurgeon.surgeon$dispatch("-1314499459", new Object[]{this, str});
        } else {
            this.a.add(str);
        }
    }
}
