package ny;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ec.l;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"ny/h$a", "Lva0/a;", "", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends va0.a<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super("AeRecommend", "mtop.relationrecommend.AliexpressRecommend.recommend", "1.0", "POST");
        }

        @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.e
        public final Object parseResponse(String response) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1845820883")) {
                return (String) iSurgeon.surgeon$dispatch("-1845820883", new Object[]{this, response});
            }
            i.f(response, "response");
            return response;
        }
    }

    public final String a(a aVar) {
        Object objM197constructorimpl;
        com.alibaba.aliexpress.gundam.ocean.netscene.d dVar;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1726000953")) {
            return (String) iSurgeon.surgeon$dispatch("-1726000953", new Object[]{this, aVar});
        }
        try {
            com.alibaba.aliexpress.gundam.ocean.netscene.b bVar = aVar.f9950rr;
            String str = (bVar == null || (dVar = bVar.f9943b) == null || (lVar = dVar.f9947b) == null) ? null : lVar.f52105n;
            if (str == null) {
                str = "";
            }
            objM197constructorimpl = Result.m197constructorimpl(str);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        return (String) (Result.m203isFailureimpl(objM197constructorimpl) ? "" : objM197constructorimpl);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [ny.g] */
    @NotNull
    public final oy.c b(@NotNull oy.g request) {
        oy.c cVar;
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610752408")) {
            return (oy.c) iSurgeon.surgeon$dispatch("1610752408", new Object[]{this, request});
        }
        i.f(request, "request");
        try {
            final a aVar = new a();
            c.f63496a.a(request).forEach(new BiConsumer() { // from class: ny.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    aVar.putRequest((String) obj, (String) obj2);
                }
            });
            Object objB = oc.b.a.a().b(aVar);
            if (objB instanceof JSONObject) {
                object = (JSONObject) objB;
            } else {
                object = objB instanceof String ? JSON.parseObject((String) objB) : null;
            }
            return new oy.c(4, object, a(aVar), null);
        } catch (GdmServerStatusException e12) {
            String message = e12.getMessage();
            cVar = new oy.c(3, null, null, message != null ? message : "");
            return cVar;
        } catch (GdmBaseException e13) {
            String message2 = e13.getMessage();
            cVar = new oy.c(3, null, null, message2 != null ? message2 : "");
            return cVar;
        } catch (Exception e14) {
            String message3 = e14.getMessage();
            cVar = new oy.c(3, null, null, message3 != null ? message3 : "");
            return cVar;
        }
    }
}
