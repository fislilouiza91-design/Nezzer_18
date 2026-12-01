package nm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.c0;
import okhttp3.r;
import okhttp3.y;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static y a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737425461")) {
            return (y) iSurgeon.surgeon$dispatch("1737425461", new Object[]{str, null});
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append("?");
        y.a aVar = new y.a();
        aVar.g(sb.substring(0, sb.length() - 1));
        aVar.e(NetType.GET, (c0) null);
        return aVar.b();
    }

    public static y b(TreeMap treeMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016444285")) {
            return (y) iSurgeon.surgeon$dispatch("-1016444285", new Object[]{"https://api.instagram.com/oauth/access_token", treeMap});
        }
        r.a aVar = new r.a();
        for (Map.Entry entry : treeMap.entrySet()) {
            aVar.a((String) entry.getKey(), (String) entry.getValue());
        }
        r rVar = new r(aVar.a, aVar.b);
        y.a aVar2 = new y.a();
        aVar2.g("https://api.instagram.com/oauth/access_token");
        aVar2.e(NetType.POST, rVar);
        return aVar2.b();
    }
}
