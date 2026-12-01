package rb0;

import android.taobao.windvane.extra.uc.v;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.d;
import d61.e;
import d61.f;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public static l a(String str, String str2, JSONObject jSONObject, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609987719")) {
            return (l) iSurgeon.surgeon$dispatch("1609987719", new Object[]{str, str2, jSONObject, eVar});
        }
        i.f(str, "$cacheKey");
        i.f(str2, "$biz");
        com.aliexpress.component.ahe.ext.c.a.b(System.currentTimeMillis(), str);
        jb0.a.t().l(0, str2, JSON.toJSONBytes(jSONObject, new SerializerFeature[0]), str);
        return l.a;
    }

    public static l b(String str, String str2, f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133500651")) {
            return (l) iSurgeon.surgeon$dispatch("-2133500651", new Object[]{str, str2, eVar});
        }
        i.f(str, "$biz");
        i.f(str2, "$cacheKey");
        jb0.a.t().r(0, str, str2);
        return l.a;
    }

    public final void c(@NotNull final String str, @NotNull final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880265806")) {
            iSurgeon.surgeon$dispatch("1880265806", new Object[]{this, str, str2});
            return;
        }
        i.f(str, "biz");
        i.f(str2, "cacheKey");
        e.b().f(new f.a() { // from class: rb0.a
            public final Object run(f.b bVar) {
                return c.b(str, str2, (f.e) bVar);
            }
        }, d.a.c);
    }

    @Nullable
    public final JSONObject d(long j, @NotNull String str, @NotNull String str2) {
        byte[] bArrG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133950573")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1133950573", new Object[]{this, str, str2, Long.valueOf(j)});
        }
        i.f(str, "biz");
        i.f(str2, "cacheKey");
        try {
            if (System.currentTimeMillis() - com.aliexpress.component.ahe.ext.c.a.a(str2) <= j && (bArrG = jb0.a.t().g(0, str, str2)) != null) {
                Object obj = JSON.parse(bArrG, new Feature[0]);
                if (obj instanceof JSONObject) {
                    return (JSONObject) obj;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            com.aliexpress.service.utils.l.c("CacheManager", e.toString(), new Object[0]);
            return null;
        }
    }

    @NotNull
    public final String e(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2145487950")) {
            return (String) iSurgeon.surgeon$dispatch("2145487950", new Object[]{this, str});
        }
        StringBuilder sbB = v.b(str, "ahe_ext_floor_cache");
        sbB.append((Object) bb0.b.j().getAppCurrencyCode());
        return sbB.toString();
    }

    public final void f(@Nullable final JSONObject jSONObject, @NotNull final String str, @NotNull final String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694799834")) {
            iSurgeon.surgeon$dispatch("-694799834", new Object[]{this, str, str2, jSONObject});
            return;
        }
        i.f(str, "biz");
        i.f(str2, "cacheKey");
        if (jSONObject == null) {
            return;
        }
        e.b().b(new f.a() { // from class: rb0.b
            public final Object run(f.b bVar) {
                return c.a(str2, str, jSONObject, (f.e) bVar);
            }
        });
    }
}
