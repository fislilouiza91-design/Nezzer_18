package fb0;

import b61.d;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.aliexpress.gundam.ocean.netscene.f;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.w;
import hc.c;
import java.util.HashMap;
import java.util.Map;
import sc.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends hc.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final C0116a b = new C0116a();
    public final HashMap<String, Class<?>> a = new HashMap<>();

    /* JADX INFO: renamed from: fb0.a$a, reason: collision with other inner class name */
    public class C0116a extends w<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final Object a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1855087275") ? (a) iSurgeon.surgeon$dispatch("-1855087275", new Object[]{this}) : new a();
        }
    }

    public static a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-626121267") ? (a) iSurgeon.surgeon$dispatch("-626121267", new Object[0]) : (a) b.b();
    }

    public final void onTaskDone(d<c> dVar) {
        Map requestParams;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958825839")) {
            iSurgeon.surgeon$dispatch("-1958825839", new Object[]{this, dVar});
            return;
        }
        if (dVar.f() == 809) {
            hc.d dVar2 = (hc.d) dVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-60583187")) {
                iSurgeon2.surgeon$dispatch("-60583187", new Object[]{this, dVar2});
            } else {
                c cVar = (c) dVar2.e();
                if (cVar != null && cVar.c() != null) {
                    if (cVar.d() != null) {
                        e.b();
                    }
                    Object objC = cVar.c();
                    if ((objC instanceof String) && (requestParams = dVar2.n().getRequestParams()) != null && (str = (String) requestParams.get("action")) != null) {
                        Class<?> cls = this.a.get(str);
                        try {
                            int i = ie.a.a;
                            GdmOceanParam2Result gdmOceanParam2Result = (GdmOceanParam2Result) JSON.parseObject((String) objC, GdmOceanParam2Result.class);
                            f.a(gdmOceanParam2Result, (String) null);
                            if (gdmOceanParam2Result.body != null) {
                                cVar.g(gdmOceanParam2Result.getBody(cls));
                            }
                        } catch (Exception e) {
                            cVar.e(new GdmBaseException(e.getMessage()));
                        }
                    }
                }
                handleResult(dVar2);
            }
        }
        super.onTaskDone(dVar);
    }
}
