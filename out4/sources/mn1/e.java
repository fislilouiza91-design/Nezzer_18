package mn1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ a b;

    public e(a aVar, HashMap map) {
        this.b = aVar;
        this.a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1696696256")) {
            iSurgeon.surgeon$dispatch("1696696256", new Object[]{this});
            return;
        }
        a aVar = this.b;
        boolean zCompareAndSet = aVar.h.compareAndSet(true, false);
        HashMap map = this.a;
        if (!zCompareAndSet || !a.a(aVar)) {
            if (map != null) {
                aVar.j(map);
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        Iterator it = aVar.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!aVar.b.containsKey(entry.getKey())) {
                map2.put((String) entry.getKey(), (MsgCardTemplateData) entry.getValue());
            }
        }
        if (map != null) {
            map2.putAll(map);
        }
        aVar.j(map2);
    }
}
