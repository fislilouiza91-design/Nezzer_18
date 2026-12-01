package g20;

import aq0.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final a d = new a("GLOBAL", InitSecurityBridge.BLANK_STRING, "com.aliexpress.android.countryregion.sdk.EmptyRegionEntryApplication");
    public static a e = null;
    public final String a;
    public final String b;
    public final String c;

    public a(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479305721")) {
            return (a) iSurgeon.surgeon$dispatch("1479305721", new Object[0]);
        }
        a aVar = e;
        return aVar != null ? aVar : d;
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978983849")) {
            iSurgeon.surgeon$dispatch("-1978983849", new Object[]{"com.aliexpress.app.init.region.GlobalRegionEntryApplication"});
        } else if (e == null) {
            e = new a("GLOBAL", InitSecurityBridge.BLANK_STRING, "com.aliexpress.app.init.region.GlobalRegionEntryApplication");
        }
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-372750076")) {
            return (String) iSurgeon.surgeon$dispatch("-372750076", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("RegionConfig{region='");
        sb.append(this.a);
        sb.append("', aabBundleName='");
        sb.append(this.b);
        sb.append("', entryAppClzName='");
        return a0.b(sb, this.c, "'}");
    }
}
