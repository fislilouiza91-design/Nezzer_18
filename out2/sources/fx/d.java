package fx;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final c a;

    public d() {
        this(0);
    }

    @NotNull
    public final g a(int i, @Nullable JSONObject jSONObject) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300096670")) {
            return (g) iSurgeon.surgeon$dispatch("300096670", new Object[]{this, jSONObject, Integer.valueOf(i)});
        }
        g gVar = new g(32255, jSONObject);
        ISurgeon iSurgeon2 = $surgeonFlag;
        JSONObject jSONObject3 = null;
        if (InstrumentAPI.support(iSurgeon2, "2886035")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("2886035", new Object[]{this, jSONObject});
        } else if (jSONObject == null) {
            jSONObject = null;
        } else {
            JSONObject jSONObject4 = jSONObject.getJSONObject("body");
            if (jSONObject4 != null) {
                jSONObject = jSONObject4;
            }
            JSONArray jSONArray = jSONObject.getJSONArray("result");
            if (jSONArray != null && !jSONArray.isEmpty()) {
                jSONObject = jSONArray.getJSONObject(0);
            }
        }
        if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("mods")) == null) {
            return gVar;
        }
        a.b bVarA = a.a.a(jSONObject.getJSONArray("templates"));
        fy.a aVarA = f.a.a(jSONObject, bVarA.b());
        gVar.m(aVarA);
        if (!bVarA.a().isEmpty()) {
            this.a.a(bVarA.a());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1778064211")) {
            iSurgeon3.surgeon$dispatch("-1778064211", new Object[]{this, jSONObject2, aVarA, Integer.valueOf(i), gVar});
        } else {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("listItems");
            if (jSONArray2 != null) {
                int size = jSONArray2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                    if (jSONObject5 != null) {
                        com.aliexpress.android.aesearch.common.floor.product.d dVar = new com.aliexpress.android.aesearch.common.floor.product.d();
                        dVar.F0(aVarA);
                        dVar.C(jSONObject5);
                        if (dVar.getTItemType().length() != 0) {
                            dVar.u1(i2);
                            dVar.t1(i + i2);
                            gVar.c().add(dVar);
                        }
                    }
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1878451911")) {
            jSONObject3 = (JSONObject) iSurgeon4.surgeon$dispatch("1878451911", new Object[]{this, jSONObject2});
        } else {
            JSONObject jSONObject6 = jSONObject2.getJSONObject("popx");
            JSONObject jSONObject7 = jSONObject6 != null ? jSONObject6.getJSONObject("content") : null;
            if (jSONObject7 != null && "true".equalsIgnoreCase(jSONObject7.getString("pop"))) {
                jSONObject3 = jSONObject7.getJSONObject("params");
            }
        }
        gVar.p(jSONObject3);
        gVar.k(jSONObject.getJSONObject("searchPromiseDTO"));
        return gVar;
    }

    public d(@NotNull c cVar) {
        i.f(cVar, "templateSeam");
        this.a = cVar;
    }

    public /* synthetic */ d(int i) {
        this(c.a.a.b());
    }
}
