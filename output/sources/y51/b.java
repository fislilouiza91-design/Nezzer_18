package y51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.utils.Pack;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements IAppConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f73898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pack<String> f73899b;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-547674400")) {
                return (b) iSurgeon.surgeon$dispatch("-547674400", new Object[]{this});
            }
            b bVar = new b();
            bVar.f73898a = false;
            return bVar;
        }
    }

    public static a j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-771257499") ? (a) iSurgeon.surgeon$dispatch("-771257499", new Object[0]) : new a();
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1711874380")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1711874380", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80871641")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("80871641", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490555467")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1490555467", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "366485454") ? ((Boolean) iSurgeon.surgeon$dispatch("366485454", new Object[]{this})).booleanValue() : this.f73898a;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2140684988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2140684988", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "927420450")) {
            iSurgeon.surgeon$dispatch("927420450", new Object[]{this});
        } else {
            this.f73898a = true;
        }
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final Pack<String> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-647256108")) {
            return (Pack) iSurgeon.surgeon$dispatch("-647256108", new Object[]{this});
        }
        if (this.f73899b == null) {
            this.f73899b = new Pack<>();
        }
        return this.f73899b;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final String getAppKey() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1111728079")) {
            return (String) iSurgeon.surgeon$dispatch("1111728079", new Object[]{this});
        }
        return null;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "461405137")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("461405137", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-682942243")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-682942243", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.aliexpress.service.config.IAppConfig
    public final boolean isDebug() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065592064")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2065592064", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
