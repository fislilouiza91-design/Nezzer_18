package og0;

import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.aliexpress.gundam.ocean.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.DnsList;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(List<DnsList.Dns> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "40861574")) {
            iSurgeon.surgeon$dispatch("40861574", new Object[]{list});
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (DnsList.Dns dns : list) {
                if ("accs".equals(dns.netType)) {
                    GdmDnsDispatcher.c().f(dns.f27615ip);
                }
                arrayList.add(new d(dns.f27615ip, dns.pattern, dns.priority, dns.netType));
            }
            GdmDnsDispatcher.c().a(arrayList);
        }
    }
}
