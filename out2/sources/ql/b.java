package ql;

import bm.n;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.f;
import dm.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements f.a<Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ a d;

    public b(a aVar, String str, String str2, String str3) {
        this.d = aVar;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final Object run(f.b bVar) {
        boolean z;
        a aVar = this.d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376825470")) {
            return iSurgeon.surgeon$dispatch("1376825470", new Object[]{this, bVar});
        }
        n nVar = new n();
        nVar.b(this.a);
        nVar.e(this.b);
        nVar.f(this.c);
        nVar.d("android");
        nVar.c(y51.c.b().c().c());
        try {
            nVar.request();
            if (!z) {
                return null;
            }
        } catch (GdmBaseException e) {
            j.a("SkyAuthCenter_RequestLogout_Error", e);
            if (!z) {
                return null;
            }
        } finally {
            if (aVar.g) {
                aVar.p();
            }
        }
        return null;
    }
}
