package j71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.traffic.sdk.model.AEGTDdlModel;
import d61.f;
import o71.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a<T> implements f.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ com.aliexpress.module.traffic.a.b.a a;

    public a(com.aliexpress.module.traffic.a.b.a aVar) {
        this.a = aVar;
    }

    public final Object run(f.b bVar) {
        com.aliexpress.module.traffic.a.b.a aVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338559379")) {
            return (Void) iSurgeon.surgeon$dispatch("338559379", new Object[]{this, bVar});
        }
        try {
            AEGTDdlModel aEGTDdlModel = (AEGTDdlModel) new m71.a(b.a()).request();
            c.c("DDLManager", "resolveDdl,result:" + aEGTDdlModel);
            if (aEGTDdlModel == null) {
                aVar.a("result is null");
            } else {
                aVar.b(aEGTDdlModel);
            }
            return null;
        } catch (Exception e) {
            c.b("DDLManager", "resolveDdl,error:" + e);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            aVar.a(message);
            return null;
        }
    }
}
