package n71;

import aj1.j;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.traffic.sdk.http.AEGTMtopRequestModel;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JvmStatic
    public static final void a(@NotNull AEGTMtopRequestModel aEGTMtopRequestModel, @Nullable String str, @Nullable t31.a.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578999345")) {
            iSurgeon.surgeon$dispatch("1578999345", new Object[]{aEGTMtopRequestModel, str, null, dVar});
            return;
        }
        String name = Thread.currentThread().getName();
        o71.c.c("SmartNavi", "resolveSmartNavi,requestModel:" + aEGTMtopRequestModel + ",url:" + str + ",extraParams:null,callback:" + dVar + ",threadName:" + name);
        try {
            d.a().b(aEGTMtopRequestModel, str, dVar);
            o71.b.a("resolveSmartNavi", "url:" + str + ",extraParams:" + JSON.toJSONString((Object) null));
        } catch (Throwable th) {
            o71.c.b("SmartNavi", "resolveDdl,error:" + th);
            HashMap map = new HashMap();
            map.put("threadName", name);
            map.put("url", str);
            map.put("errorMsg", th.getMessage());
            j.g("resolveSmartNavi_Error", map);
        }
    }
}
