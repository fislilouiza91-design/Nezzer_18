package x20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.norm.IABTestAdapter;
import com.aliexpress.android.globalhouyi.norm.IConfigUpdateAdapter;
import com.aliexpress.android.globalhouyi.norm.IModuleSwitchAdapter;
import com.aliexpress.android.globalhouyi.norm.IMultiProcessAdapter;
import com.aliexpress.android.globalhouyi.norm.IReopenAdapter;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public AEHouyiProcessor a;
    public u b;

    /* JADX INFO: renamed from: x20.a$a, reason: collision with other inner class name */
    public static class C0228a {
        public static final a a = new a();
    }

    public static a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-23622721") ? (a) iSurgeon.surgeon$dispatch("-23622721", new Object[0]) : C0228a.a;
    }

    public final IABTestAdapter a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "919633252")) {
            return (IABTestAdapter) iSurgeon.surgeon$dispatch("919633252", new Object[]{this});
        }
        return null;
    }

    public final IConfigUpdateAdapter b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "104423012") ? (IConfigUpdateAdapter) iSurgeon.surgeon$dispatch("104423012", new Object[]{this}) : this.a;
    }

    public final IModuleSwitchAdapter c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1220284356") ? (IModuleSwitchAdapter) iSurgeon.surgeon$dispatch("1220284356", new Object[]{this}) : this.b;
    }

    public final IMultiProcessAdapter d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-141106940")) {
            return (IMultiProcessAdapter) iSurgeon.surgeon$dispatch("-141106940", new Object[]{this});
        }
        return null;
    }

    public final IReopenAdapter e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1180943196")) {
            return (IReopenAdapter) iSurgeon.surgeon$dispatch("-1180943196", new Object[]{this});
        }
        return null;
    }

    public final void g(AEHouyiProcessor aEHouyiProcessor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013141818")) {
            iSurgeon.surgeon$dispatch("-1013141818", new Object[]{this, aEHouyiProcessor});
        } else {
            this.a = aEHouyiProcessor;
        }
    }

    public final void h(u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200998992")) {
            iSurgeon.surgeon$dispatch("-200998992", new Object[]{this, uVar});
        } else {
            this.b = uVar;
        }
    }
}
