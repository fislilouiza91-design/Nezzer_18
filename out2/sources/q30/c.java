package q30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class c implements f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Monitor.TargetField(name = "config_set")
    public Object a;

    @Monitor.TargetField(name = "config_items")
    public Object b;

    @Monitor.TargetField(name = "black_list")
    public List<String> c;

    @Monitor.TargetField(name = "page_orange_version")
    public volatile String d;
    public volatile boolean e;
    public volatile boolean f;

    public static class a {
        public static final c a;

        static {
            c cVar = new c();
            cVar.a = new CopyOnWriteArrayList();
            cVar.b = new CopyOnWriteArrayList();
            cVar.c = new CopyOnWriteArrayList();
            cVar.e = false;
            a = cVar;
        }
    }

    public static f m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047131980")) {
            return (f) iSurgeon.surgeon$dispatch("-1047131980", new Object[0]);
        }
        return !PopLayer.m().x() ? d.m() : a.a;
    }

    @Override // q30.f
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1279207476") ? ((Boolean) iSurgeon.surgeon$dispatch("1279207476", new Object[]{this})).booleanValue() : this.e;
    }

    @Override // q30.f
    public final void b(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563616776")) {
            iSurgeon.surgeon$dispatch("1563616776", new Object[]{this, Boolean.valueOf(z)});
        } else {
            t30.f.a("ConfigObserverInfoManager, setIsDirty %s", Boolean.valueOf(z));
            this.e = z;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<com.aliexpress.android.globalhouyi.trigger.BaseConfigItem>] */
    @Override // q30.f
    public final List<BaseConfigItem> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2134155818") ? (List) iSurgeon.surgeon$dispatch("2134155818", new Object[]{this}) : this.b;
    }

    @Override // q30.f
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "410058020") ? ((Boolean) iSurgeon.surgeon$dispatch("410058020", new Object[]{this})).booleanValue() : this.f;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<java.lang.String>] */
    @Override // q30.f
    public final List<String> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-956628916") ? (List) iSurgeon.surgeon$dispatch("-956628916", new Object[]{this}) : this.a;
    }

    @Override // q30.f
    public final void f(List<BaseConfigItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468072930")) {
            iSurgeon.surgeon$dispatch("1468072930", new Object[]{this, list});
        } else {
            this.b = list;
        }
    }

    @Override // q30.f
    public final void g(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595747120")) {
            iSurgeon.surgeon$dispatch("-1595747120", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.f = z;
        }
    }

    @Override // q30.f
    public final List<String> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "32290441") ? (List) iSurgeon.surgeon$dispatch("32290441", new Object[]{this}) : this.c;
    }

    @Override // q30.f
    public final String i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "981349492") ? (String) iSurgeon.surgeon$dispatch("981349492", new Object[]{this}) : this.d;
    }

    @Override // q30.f
    public final void j(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1505523613")) {
            iSurgeon.surgeon$dispatch("-1505523613", new Object[]{this, list});
        } else {
            this.c = list;
        }
    }

    @Override // q30.f
    public final void k(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097252608")) {
            iSurgeon.surgeon$dispatch("-2097252608", new Object[]{this, list});
        } else {
            this.a = list;
        }
    }

    @Override // q30.f
    public final void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814731542")) {
            iSurgeon.surgeon$dispatch("-814731542", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }
}
