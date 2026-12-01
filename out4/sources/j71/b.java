package j71;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.e;
import kotlin.jvm.JvmStatic;
import o71.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    public static final String[] a() {
        i71.a aVarA;
        i71.a aVarA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-181412358")) {
            return (String[]) iSurgeon.surgeon$dispatch("-181412358", new Object[]{a});
        }
        g71.a.C0073a c0073a = g71.a.e;
        h71.a aVarA3 = c0073a.a().a();
        String strD = null;
        String strC = (aVarA3 == null || (aVarA2 = aVarA3.a()) == null) ? null : aVarA2.c();
        if (strC == null) {
            strC = "mtop.aliexpress.adlink.smartnavi.ddl";
        }
        h71.a aVarA4 = c0073a.a().a();
        if (aVarA4 != null && (aVarA = aVarA4.a()) != null) {
            strD = aVarA.d();
        }
        if (strD == null) {
            strD = "1.0";
        }
        return new String[]{strC, strC, strD, "POST"};
    }

    @JvmStatic
    public static final void b(@Nullable com.aliexpress.module.traffic.a.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855179008")) {
            iSurgeon.surgeon$dispatch("1855179008", new Object[]{"", null, aVar});
            return;
        }
        c.c("DDLManager", "resolveDdl,url:,threadName:" + Thread.currentThread().getName());
        try {
            e.b().b(new a(aVar));
            o71.b.a("resolveDdl", "url:,extraParams:" + JSON.toJSONString((Object) null));
        } catch (Exception e) {
            c.b("DDLManager", "resolveDdl,error:" + e);
        }
    }
}
