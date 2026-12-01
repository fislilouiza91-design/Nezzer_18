package fq;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.upr.pojo.ModuleConfig;
import com.aliexpress.adc.cache.upr.pojo.PageConfig;
import com.aliexpress.adc.cache.upr.pojo.UprConfig;
import com.aliexpress.service.utils.l;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nUprDataModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UprDataModel.kt\ncom/aliexpress/adc/cache/upr/UprDataModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,89:1\n1#2:90\n658#3:91\n739#3,4:92\n759#3,2:96\n775#3,4:98\n658#3:102\n739#3,4:103\n*S KotlinDebug\n*F\n+ 1 UprDataModel.kt\ncom/aliexpress/adc/cache/upr/UprDataModel\n*L\n70#1:91\n70#1:92,4\n80#1:96,2\n80#1:98,4\n84#1:102\n84#1:103,4\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public UprConfig a;

    @Nullable
    public final UprConfig a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1105784219") ? (UprConfig) iSurgeon.surgeon$dispatch("1105784219", new Object[]{this}) : this.a;
    }

    @NotNull
    public final Map<String, ModuleConfig> b(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1866003452")) {
            return (Map) iSurgeon.surgeon$dispatch("-1866003452", new Object[]{this, jSONObject});
        }
        Set setKeySet = jSONObject.keySet();
        i.e(setKeySet, "jsonObject.keys");
        x xVarY = y.y(setKeySet);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : xVarY.a) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            Pair pair = new Pair(str, jSONObject2 != null ? ModuleConfig.INSTANCE.parseModuleConfig(jSONObject2) : null);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final UprConfig c(String str) {
        Map map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824555584")) {
            return (UprConfig) iSurgeon.surgeon$dispatch("-824555584", new Object[]{this, str});
        }
        JSONObject object = JSON.parseObject(str);
        JSONObject jSONObject = object.getJSONObject("cssConfigs");
        Map map2 = null;
        Map<String, ModuleConfig> mapB = jSONObject != null ? b(jSONObject) : null;
        JSONObject jSONObject2 = object.getJSONObject("moduleConfigs");
        Map<String, ModuleConfig> mapB2 = jSONObject2 != null ? b(jSONObject2) : null;
        JSONObject jSONObject3 = object.getJSONObject("pageConfigs");
        if (jSONObject3 != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1194596408")) {
                map = (Map) iSurgeon2.surgeon$dispatch("1194596408", new Object[]{this, jSONObject3});
            } else {
                Set setKeySet = jSONObject3.keySet();
                i.e(setKeySet, "jsonObject.keys");
                x xVarY = y.y(setKeySet);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : xVarY.a) {
                    linkedHashMap.put(obj, jSONObject3.getString((String) obj));
                }
                map = linkedHashMap;
            }
        } else {
            map = null;
        }
        JSONObject jSONObject4 = object.getJSONObject("templateConfigs");
        if (jSONObject4 != null) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1651168330")) {
                map2 = (Map) iSurgeon3.surgeon$dispatch("-1651168330", new Object[]{this, jSONObject4});
            } else {
                Set setKeySet2 = jSONObject4.keySet();
                i.e(setKeySet2, "jsonObject.keys");
                x xVarY2 = y.y(setKeySet2);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (String str2 : xVarY2.a) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    Pair pair = new Pair(str2, jSONObject5 != null ? PageConfig.INSTANCE.parserPageConfig(jSONObject5) : null);
                    linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                }
                map2 = linkedHashMap2;
            }
        }
        return new UprConfig(mapB, mapB2, map, map2);
    }

    @Nullable
    public final synchronized void d(@NotNull String str) {
        UprConfig uprConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-432144024")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1959042582")) {
            uprConfigC = (UprConfig) iSurgeon2.surgeon$dispatch("1959042582", new Object[]{this, str});
        } else {
            try {
                uprConfigC = c(str);
            } catch (Throwable th) {
                Throwable th2 = Result.exceptionOrNull-impl(Result.constructor-impl(g.a(th)));
                if (th2 != null) {
                    l.c("UPRCacheManager", String.valueOf(th2), new Object[0]);
                }
                uprConfigC = null;
            }
        }
        synchronized (this) {
            this.a = uprConfigC;
            kotlin.l lVar = kotlin.l.a;
        }
    }
}
