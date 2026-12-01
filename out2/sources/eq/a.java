package eq;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.l;
import com.aliexpress.adc.utils.w;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nLocalOrangeCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalOrangeCache.kt\ncom/aliexpress/adc/cache/orange/LocalOrangeCache\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,127:1\n215#2,2:128\n*S KotlinDebug\n*F\n+ 1 LocalOrangeCache.kt\ncom/aliexpress/adc/cache/orange/LocalOrangeCache\n*L\n66#1:128,2\n*E\n"})
public class a implements c.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @NotNull
    public final List<String> b;

    @Nullable
    public final com.aliexpress.adc.manifest.provider.c.a c;

    @NotNull
    public final c d;

    @NotNull
    public final ConcurrentHashMap<String, JSONObject> e = new ConcurrentHashMap<>();

    @NotNull
    public final wr.b f;

    public a(@NotNull String str, @NotNull List list, @Nullable com.aliexpress.adc.manifest.provider.c.a aVar) {
        this.a = str;
        this.b = list;
        this.c = aVar;
        this.d = new c(str);
        this.f = dq.a.a(str, "disk");
    }

    public static void b(LinkedHashMap linkedHashMap, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832323520")) {
            iSurgeon.surgeon$dispatch("-832323520", new Object[]{linkedHashMap, aVar});
            return;
        }
        i.f(aVar, "this$0");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            l.b bVarF = new l.b().f(aVar.a);
            String str = (String) entry.getValue();
            String str2 = (String) entry.getKey();
            ISurgeon iSurgeon2 = $surgeonFlag;
            String strC = InstrumentAPI.support(iSurgeon2, "-1248977539") ? (String) iSurgeon2.surgeon$dispatch("-1248977539", new Object[]{aVar, str}) : w.a.c(str, EmptyList.INSTANCE, false);
            if (bVarF != null) {
                bVarF.g("genCacheKey");
            }
            wr.b bVar = aVar.f;
            String str3 = bVar.read(strC);
            if (bVarF != null) {
                bVarF.g("readFromDisk");
            }
            JSONObject jSONObjectE = aVar.e(str3);
            if (bVarF != null) {
                bVarF.g("parserToJsonObject");
            }
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = aVar.e;
            com.aliexpress.adc.manifest.provider.c.a aVar2 = aVar.c;
            if (jSONObjectE != null) {
                concurrentHashMap.put(str2, jSONObjectE);
                if (aVar2 != null) {
                    aVar2.b(jSONObjectE);
                }
                if (bVarF != null) {
                    bVarF.g("onManifestUpdate");
                }
                if (bVarF != null) {
                    bVarF.d();
                }
            } else {
                String strH = or.c.h(6, str, null);
                if (strH != null && strH.length() != 0) {
                    JSONObject jSONObjectE2 = aVar.e(strH);
                    if (jSONObjectE2 != null) {
                        concurrentHashMap.put(str2, jSONObjectE2);
                        if (aVar2 != null) {
                            aVar2.b(jSONObjectE2);
                        }
                        d.w("read from download " + str + " success");
                    }
                    if (bVarF != null) {
                        bVarF.g("downloadSuccess");
                    }
                    bVar.a(strC, strH);
                    if (bVarF != null) {
                        bVarF.g("save");
                    }
                    if (bVarF != null) {
                        bVarF.d();
                    }
                }
            }
        }
    }

    @Override // eq.c.a
    public void a(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1237564072")) {
            iSurgeon.surgeon$dispatch("1237564072", new Object[]{this, map});
            return;
        }
        i.f(map, AHEWrapperView.DATA);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : this.b) {
            String str2 = map.get(str);
            if (str2 != null && t.t(str2, "http", false)) {
                linkedHashMap.put(str, str2);
            }
        }
        StringBuilder sb = new StringBuilder("[LocalOrangeCache] ");
        String str3 = this.a;
        sb.append(str3);
        sb.append(" , update config and begin to download And update : ");
        sb.append(map);
        d.w(sb.toString());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "219432744")) {
            iSurgeon2.surgeon$dispatch("219432744", new Object[]{this, linkedHashMap});
        } else {
            TaskUtil.a.g(new com.aliexpress.adc.ssr.chunk.c(1, linkedHashMap, this), "orange_cache_".concat(str3));
        }
    }

    @Nullable
    public final JSONObject c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "852670905") ? (JSONObject) iSurgeon.surgeon$dispatch("852670905", new Object[]{this, str}) : this.e.get(str);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "961692404")) {
            iSurgeon.surgeon$dispatch("961692404", new Object[]{this});
        } else {
            this.d.b(this);
        }
    }

    public final JSONObject e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1526823571")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1526823571", new Object[]{this, str});
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                return JSON.parseObject(str);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }
}
