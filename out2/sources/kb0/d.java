package kb0;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements d61.f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;

    public d(String str) {
        this.a = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException */
    public final Object run(d61.f.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1973380253")) {
            return iSurgeon.surgeon$dispatch("-1973380253", new Object[]{this, bVar});
        }
        f fVar = new f();
        fVar.setAffiliateParameter((String) ke.i.e.get("affi_params"));
        fVar.c(this.a);
        fVar.b(null);
        try {
            dh0.j.b("send");
            fVar.request();
            dh0.j.b("success");
        } catch (GdmBaseException e) {
            e.printStackTrace();
            dh0.j.b("fail");
        }
        return null;
    }
}
