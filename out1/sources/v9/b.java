package v9;

import ba.d;
import ca.h;
import com.alibaba.aliexpress.android.search.core.net.bean.error.NetError;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchNetRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchNetRequest.kt\ncom/alibaba/aliexpress/android/search/core/net/base/SearchNetRequest\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,107:1\n215#2,2:108\n*S KotlinDebug\n*F\n+ 1 SearchNetRequest.kt\ncom/alibaba/aliexpress/android/search/core/net/base/SearchNetRequest\n*L\n62#1:108,2\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public h f16659a;

    @NotNull
    public final b a(@NotNull h.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2120261908")) {
            return (b) iSurgeon.surgeon$dispatch("2120261908", new Object[]{this, aVar});
        }
        h hVar = this.f16659a;
        if (hVar == null) {
            return this;
        }
        hVar.f4505a = aVar;
        return this;
    }

    @NotNull
    public final b b(@Nullable HashMap map) {
        HashMap map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695432675")) {
            return (b) iSurgeon.surgeon$dispatch("695432675", new Object[]{this, map});
        }
        this.f16659a = new h();
        if (!map.isEmpty()) {
            h hVar = this.f16659a;
            if (hVar != null) {
                hVar.f4507c = new h.b();
            }
            h hVar2 = this.f16659a;
            h.b bVar = hVar2 != null ? hVar2.f4507c : null;
            if (bVar != null) {
                bVar.f4697a = true;
            }
            if (hVar2 != null) {
                hVar2.f4506b = new HashMap();
            }
            h hVar3 = this.f16659a;
            if (hVar3 != null && (map2 = hVar3.f4506b) != null) {
                map2.putAll(map);
            }
        }
        return this;
    }

    @NotNull
    public final JSONObject c() {
        d dVar;
        JSONObject jSONObjectC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1447852426")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1447852426", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-607644501")) {
            dVar = (d) iSurgeon2.surgeon$dispatch("-607644501", new Object[]{this});
        } else {
            d dVar2 = new d();
            h hVar = this.f16659a;
            if (hVar != null) {
                try {
                    h.a aVar = hVar.f4505a;
                    va0.a aVar2 = new a(aVar.f4696c, aVar.f4694a, aVar.f4695b, "POST");
                    HashMap map = hVar.f4506b;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            aVar2.putRequest((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    Object objB = oc.b.a.a().b(aVar2);
                    if (objB instanceof String) {
                        i.e(objB, "resultObject");
                        byte[] bytes = ((String) objB).getBytes(kotlin.text.d.b);
                        i.e(bytes, "this as java.lang.String).getBytes(charset)");
                        dVar2.j(bytes);
                    } else if (objB instanceof JSONObject) {
                        i.e(objB, "resultObject");
                        dVar2.l((JSONObject) objB);
                    } else {
                        dVar2.k(new NetError(0, "request exception"));
                    }
                } catch (GdmBaseException e10) {
                    dVar2.k(new NetError(6, "request exception", e10));
                    dVar2.k(new NetError(0, "MtopNetRequest is null"));
                } catch (Exception e11) {
                    dVar2.k(new NetError(0, "request exception", e11));
                    dVar2.k(new NetError(0, "MtopNetRequest is null"));
                }
            } else {
                dVar2.k(new NetError(0, "MtopNetRequest is null"));
            }
            dVar = dVar2;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1135828916")) {
            return (JSONObject) iSurgeon3.surgeon$dispatch("1135828916", new Object[]{this, dVar});
        }
        try {
            jSONObjectC = d.c(dVar);
        } catch (ResultException e12) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestErrorMsg", e12.getError().getErrorMsg());
            if (e12.getError().isNetError()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("netMsg", e12);
                jSONObject2.put("netCode", Integer.valueOf(e12.getError().getErrorCode()));
                jSONObject2.put("netMtopCode", e12.getError().getMtopCode());
                jSONObject.put("extraError", jSONObject2);
            }
            jSONObjectC = jSONObject;
        }
        return jSONObjectC == null ? new JSONObject() : jSONObjectC;
    }
}
