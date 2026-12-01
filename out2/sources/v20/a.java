package v20;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1613223845")) {
            iSurgeon.surgeon$dispatch("1613223845", new Object[]{this, str, str2, "async", jSONObject});
            return;
        }
        i.f(str, "biz");
        i.f(str2, "pageId");
        try {
            if (jSONObject.isEmpty()) {
                return;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("page");
            if (jSONObject2.isEmpty()) {
                return;
            }
            ke.i.u("hit_delta", i0.k(new Pair[]{new Pair("biz_type", str + '_' + str2 + "_async"), new Pair("hit_delta", String.valueOf(jSONObject2.containsKey("delta")))}));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }
}
