package gu;

import androidx.credentials.e1;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.e;
import d61.f;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

    static {
        new AtomicBoolean(false);
    }

    public static l a(f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1424880763")) {
            return (l) iSurgeon.surgeon$dispatch("-1424880763", new Object[]{eVar});
        }
        jb0.a.t().r(4, "SHOPCART", a.e());
        return l.a;
    }

    public static l b(JSONObject jSONObject, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814493393")) {
            return (l) iSurgeon.surgeon$dispatch("-814493393", new Object[]{jSONObject, eVar});
        }
        byte[] jSONBytes = JSON.toJSONBytes(jSONObject, new SerializerFeature[0]);
        int length = jSONBytes.length;
        jb0.a.t().l(4, "SHOPCART", jSONBytes, a.e());
        return l.a;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1589821321")) {
            iSurgeon.surgeon$dispatch("-1589821321", new Object[]{this});
        } else {
            e.b().b(new e1(2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @Nullable
    public final JSONObject d() {
        Object obj;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2022111456")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2022111456", new Object[]{this});
        }
        try {
            byte[] bArrG = jb0.a.t().g(4, "SHOPCART", a.e());
            if (bArrG == null) {
                jSONObject = null;
            } else {
                Object obj2 = JSON.parse(bArrG, new Feature[0]);
                if (obj2 instanceof JSONObject) {
                    jSONObject = (JSONObject) obj2;
                } else {
                    jSONObject = null;
                }
            }
            obj = Result.constructor-impl(jSONObject);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920076629")) {
            return (String) iSurgeon.surgeon$dispatch("920076629", new Object[]{this});
        }
        return "cart_cache_data_prefix_v4" + bb0.b.j().getAppCurrencyCode();
    }

    public final void f(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355673993")) {
            iSurgeon.surgeon$dispatch("-355673993", new Object[]{this, jSONObject});
        } else {
            e.b().b(new a(0, jSONObject));
        }
    }
}
