package ga;

import android.util.Log;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSearchParseConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchParseConvert.kt\ncom/alibaba/aliexpress/android/search/core/net/parse/SearchParseConvert\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,243:1\n23#2,5:244\n23#2,5:249\n23#2,5:254\n23#2,5:259\n23#2,5:264\n23#2,5:269\n23#2,5:274\n23#2,5:279\n23#2,5:284\n*S KotlinDebug\n*F\n+ 1 SearchParseConvert.kt\ncom/alibaba/aliexpress/android/search/core/net/parse/SearchParseConvert\n*L\n40#1:244,5\n54#1:249,5\n150#1:254,5\n153#1:259,5\n182#1:264,5\n185#1:269,5\n208#1:274,5\n211#1:279,5\n235#1:284,5\n*E\n"})
public abstract class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final l8.a f13593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap f13594b;

    public b(@NotNull l8.a aVar) {
        i.f(aVar, "searchAdapter");
        this.f13593a = aVar;
        this.f13594b = new ConcurrentHashMap();
        b();
    }

    @Nullable
    public final BaseSearchBean a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528472263")) {
            return (BaseSearchBean) iSurgeon.surgeon$dispatch("-528472263", new Object[]{this, str});
        }
        try {
            Class cls = (Class) this.f13594b.get(str);
            if (cls != null) {
                return (BaseSearchBean) cls.newInstance();
            }
            return null;
        } catch (Exception e10) {
            if (!tb.a.f16105a.a() && !Log.isLoggable("SearchFlowLog", 2)) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public abstract void b();

    public final void c(@NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2, @Nullable w9.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936540283")) {
            iSurgeon.surgeon$dispatch("-936540283", new Object[]{this, bVar, jSONObject, jSONObject2});
            return;
        }
        i.f(jSONObject, AHEScrollableLayout.MSG_PROPERTY_data);
        if (jSONObject2 == null || bVar == null) {
            return;
        }
        try {
            String string = jSONObject.getString("tItemType");
            if (string != null && string.length() != 0) {
                BaseSearchBean baseSearchBeanA = a(string);
                w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, bVar) : null;
                if (aVarOnParse == null) {
                    tb.a.f16105a.a();
                } else {
                    d(aVarOnParse);
                    bVar.getCells().add(aVarOnParse);
                }
            }
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void d(@NotNull w9.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083273999")) {
            iSurgeon.surgeon$dispatch("-1083273999", new Object[]{this, aVar});
        } else {
            aVar.setViewAdapter(this.f13593a);
        }
    }

    public final void e(@Nullable w9.b bVar, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251896197")) {
            iSurgeon.surgeon$dispatch("1251896197", new Object[]{this, bVar, jSONObject});
            return;
        }
        if (jSONObject != null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("mods");
            JSONObject jSONObject3 = jSONObject.getJSONObject("pageInfo");
            JSONObject jSONObject4 = jSONObject.getJSONObject("modsStyle");
            String string = jSONObject3 != null ? jSONObject3.getString("finished") : null;
            if (bVar != null) {
                bVar.setOriginData(jSONObject);
            }
            if (bVar != null) {
                bVar.setPageInfo(jSONObject3);
            }
            if (bVar != null) {
                bVar.setMods(jSONObject2);
            }
            if (bVar != null) {
                bVar.setModsStyle(jSONObject4);
            }
            if (bVar == null) {
                return;
            }
            bVar.setFinished(string);
        }
    }

    public final void f(@Nullable w9.b bVar, @NotNull String str, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1152483238")) {
            iSurgeon.surgeon$dispatch("1152483238", new Object[]{this, bVar, str, jSONObject, jSONObject2});
            return;
        }
        if ("listItems".equals(str) || bVar == null || jSONObject == null || (string = jSONObject.getString("tItemType")) == null || string.length() == 0) {
            return;
        }
        try {
            BaseSearchBean baseSearchBeanA = a(string);
            w9.a aVarOnParse = baseSearchBeanA != null ? baseSearchBeanA.onParse(jSONObject2, jSONObject, bVar) : null;
            if (aVarOnParse == null) {
                tb.a.f16105a.a();
                return;
            }
            d(aVarOnParse);
            if (!bVar.getModels().containsKey(str)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(aVarOnParse);
                bVar.getModels().put(str, arrayList);
            } else {
                List<n> list = bVar.getModels().get(str);
                if (list != null) {
                    list.add(aVarOnParse);
                }
            }
        } catch (Exception e10) {
            if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                e10.getMessage();
            }
        }
    }

    public final void g(@NotNull Class cls, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946482123")) {
            iSurgeon.surgeon$dispatch("946482123", new Object[]{this, str, cls});
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f13594b;
        if (concurrentHashMap.containsKey(str)) {
            tb.a.f16105a.a();
        } else {
            concurrentHashMap.put(str, cls);
        }
    }
}
