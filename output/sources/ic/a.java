package ic;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import dc.d;
import ec.e;
import rc.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f55907e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0628a f55908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e.b f55909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f55910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g61.a f55911d;

    /* JADX INFO: renamed from: ic.a$a, reason: collision with other inner class name */
    public interface InterfaceC0628a {
        boolean a();
    }

    public static a c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984117700")) {
            return (a) iSurgeon.surgeon$dispatch("-984117700", new Object[0]);
        }
        if (f55907e == null) {
            synchronized (a.class) {
                try {
                    if (f55907e == null) {
                        f55907e = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f55907e;
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "356757632") ? (String) iSurgeon.surgeon$dispatch("356757632", new Object[]{this}) : "198.11.132.100";
    }

    public final e.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1233373877") ? (e.b) iSurgeon.surgeon$dispatch("-1233373877", new Object[]{this}) : this.f55909b;
    }

    public final d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-193390997") ? (d) iSurgeon.surgeon$dispatch("-193390997", new Object[]{this}) : this.f55911d;
    }

    public final dc.e e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2145470261")) {
            return (dc.e) iSurgeon.surgeon$dispatch("-2145470261", new Object[]{this});
        }
        return null;
    }

    public final InterfaceC0628a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1881254767") ? (InterfaceC0628a) iSurgeon.surgeon$dispatch("1881254767", new Object[]{this}) : this.f55908a;
    }

    public final c g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "549680918") ? (c) iSurgeon.surgeon$dispatch("549680918", new Object[]{this}) : this.f55910c;
    }

    public final void h(e.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "535150854")) {
        } else {
            this.f55909b = bVar;
        }
    }

    public final void i(g61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2039390341")) {
            iSurgeon.surgeon$dispatch("2039390341", new Object[]{this, aVar});
        } else if (this.f55911d != null) {
            l.c("Network.GdmOceanNetConfig", "mtopBextHeaderInjector not null, please don't set twice", new Object[0]);
        } else {
            this.f55911d = aVar;
        }
    }

    public final void j(InterfaceC0628a interfaceC0628a) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1371224530")) {
        } else {
            this.f55908a = interfaceC0628a;
        }
    }

    public final void k(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211518685")) {
        } else {
            this.f55910c = cVar;
        }
    }
}
