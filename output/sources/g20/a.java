package g20;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f53331d = new a("GLOBAL", "", "com.aliexpress.android.countryregion.sdk.EmptyRegionEntryApplication");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static a f53332e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f53334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53335c;

    public a(String str, String str2, String str3) {
        this.f53333a = str;
        this.f53334b = str2;
        this.f53335c = str3;
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479305721")) {
            return (a) iSurgeon.surgeon$dispatch("1479305721", new Object[0]);
        }
        a aVar = f53332e;
        return aVar != null ? aVar : f53331d;
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978983849")) {
            iSurgeon.surgeon$dispatch("-1978983849", new Object[]{"com.aliexpress.app.init.region.GlobalRegionEntryApplication"});
        } else if (f53332e == null) {
            f53332e = new a("GLOBAL", "", "com.aliexpress.app.init.region.GlobalRegionEntryApplication");
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372750076")) {
            return (String) iSurgeon.surgeon$dispatch("-372750076", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("RegionConfig{region='");
        sb2.append(this.f53333a);
        sb2.append("', aabBundleName='");
        sb2.append(this.f53334b);
        sb2.append("', entryAppClzName='");
        return a0.b(sb2, this.f53335c, "'}");
    }
}
