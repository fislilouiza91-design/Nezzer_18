package d8;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.aliexpress.android.search.core.net.bean.error.ResultError;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.SuggestQueryBean;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSuggestQueryTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestQueryTask.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestQueryTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1#2:249\n1855#3,2:250\n1855#3,2:252\n*S KotlinDebug\n*F\n+ 1 SuggestQueryTask.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestQueryTask\n*L\n129#1:250,2\n170#1:252,2\n*E\n"})
public final class k implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final qa.a f12886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f12887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f12888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final x0 f12889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final c.b f12890e;

    public k(@NotNull qa.a aVar, @NotNull String str, @NotNull Map map, @NotNull x0 x0Var, @NotNull c.b bVar) {
        kotlin.jvm.internal.i.f(aVar, "requestAdapter");
        kotlin.jvm.internal.i.f(str, "keyword");
        kotlin.jvm.internal.i.f(map, "requestParams");
        kotlin.jvm.internal.i.f(x0Var, "aheEngine");
        this.f12886a = aVar;
        this.f12887b = str;
        this.f12888c = map;
        this.f12889d = x0Var;
        this.f12890e = bVar;
    }

    public final i a(JSONObject jSONObject) {
        x0 x0Var;
        AHETemplateItem aHETemplateItemF;
        JSONObject jSONObject2;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105920400")) {
            return (i) iSurgeon.surgeon$dispatch("2105920400", new Object[]{this, jSONObject});
        }
        i iVar = new i();
        JSONArray jSONArray2 = jSONObject.getJSONArray("templates");
        if (jSONArray2 != null) {
            iVar.f12881a = c(jSONArray2);
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("mods");
        if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject("itemList")) != null && (jSONArray = jSONObject2.getJSONArray("content")) != null) {
            int size = jSONArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                JSONObject jSONObject4 = jSONArray.getJSONObject(i10);
                String string = jSONObject4.getString("tItemType");
                if (string != null && t.t(string, "nt_suggest_item_v2", false)) {
                    NativeSuggestCellTypeBean nativeSuggestCellTypeBean = (NativeSuggestCellTypeBean) JSON.toJavaObject(jSONObject4, NativeSuggestCellTypeBean.class);
                    iVar.f12882b.add(nativeSuggestCellTypeBean);
                    JSONArray keywordReferList = nativeSuggestCellTypeBean.getKeywordReferList();
                    y7.a aVar = (keywordReferList == null || keywordReferList.isEmpty() || !za.b.f17439a.h()) ? new y7.a() : new y7.b();
                    aVar.setTItemType(string);
                    aVar.O0(nativeSuggestCellTypeBean);
                    iVar.f12883c.add(aVar);
                }
            }
        }
        Map<String, AHETemplateItem> map = iVar.f12881a;
        kotlin.jvm.internal.i.e(map, "templates");
        if (!map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = map.values().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                x0Var = this.f12889d;
                if (!zHasNext) {
                    break;
                }
                AHETemplateItem aHETemplateItem = (AHETemplateItem) it.next();
                if (aHETemplateItem != null && ((aHETemplateItemF = x0Var.f(aHETemplateItem)) == null || aHETemplateItemF.version != aHETemplateItem.version)) {
                    arrayList.add(aHETemplateItem);
                }
            }
            if (!arrayList.isEmpty()) {
                x0Var.e(arrayList);
            }
        }
        return iVar;
    }

    public final i b(JSONObject jSONObject) {
        x0 x0Var;
        AHETemplateItem aHETemplateItemF;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1158561449")) {
            return (i) iSurgeon.surgeon$dispatch("1158561449", new Object[]{this, jSONObject});
        }
        i iVar = new i();
        JSONArray jSONArray = jSONObject.getJSONArray("templates");
        if (jSONArray != null) {
            iVar.f12881a = c(jSONArray);
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("mods");
        if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject("asQueryList")) != null) {
            iVar.f12884d = jSONObject2.getJSONObject("trace");
            JSONArray jSONArray2 = jSONObject2.getJSONArray("content");
            if (jSONArray2 != null) {
                int size = jSONArray2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    SuggestQueryBean suggestQueryBean = (SuggestQueryBean) JSON.toJavaObject(jSONArray2.getJSONObject(i10), SuggestQueryBean.class);
                    iVar.f12882b.add(suggestQueryBean);
                    if (suggestQueryBean != null) {
                        suggestQueryBean.inputKeyword = this.f12887b;
                    }
                }
            }
        }
        Map<String, AHETemplateItem> map = iVar.f12881a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = map.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            x0Var = this.f12889d;
            if (!zHasNext) {
                break;
            }
            AHETemplateItem aHETemplateItem = (AHETemplateItem) it.next();
            if (aHETemplateItem != null && ((aHETemplateItemF = x0Var.f(aHETemplateItem)) == null || aHETemplateItemF.version != aHETemplateItem.version)) {
                arrayList.add(aHETemplateItem);
            }
        }
        if (!arrayList.isEmpty()) {
            x0Var.e(arrayList);
        }
        return iVar;
    }

    public final Map<String, AHETemplateItem> c(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-48098697")) {
            return (Map) iSurgeon.surgeon$dispatch("-48098697", new Object[]{this, jSONArray});
        }
        HashMap map = new HashMap();
        int size = jSONArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            if (jSONObject != null) {
                String string = jSONObject.getString("templateName");
                String string2 = jSONObject.getString("url");
                String string3 = jSONObject.getString("version");
                if (string != null && t.t(string, "ahe_", false) && x.f(string2) && x.f(string3)) {
                    AHETemplateItem aHETemplateItem = new AHETemplateItem();
                    aHETemplateItem.name = string;
                    aHETemplateItem.templateUrl = string2;
                    kotlin.jvm.internal.i.e(string3, "version");
                    aHETemplateItem.version = Long.parseLong(string3);
                    map.put(string, aHETemplateItem);
                }
            }
        }
        return map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1602232522")) {
            iSurgeon.surgeon$dispatch("1602232522", new Object[]{this});
            return;
        }
        System.currentTimeMillis();
        JSONObject jSONObject = null;
        JSONObject jSONObjectB = this.f12886a.b(this.f12888c, new ea.a(), null);
        c.b bVar = this.f12890e;
        if (jSONObjectB != null) {
            try {
                jSONObject = jSONObjectB.getJSONObject("body");
            } catch (Exception e10) {
                ph.e.i("SuggestQueryTask", a8.a.a(CodeInputView.EMPTY_TEXT, e10));
                if (e10 instanceof ResultException) {
                    bVar.a((ResultException) e10);
                    return;
                }
                return;
            }
        }
        if (jSONObject != null && jSONObject.size() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1018014746")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1018014746", new Object[]{this, jSONObject})).booleanValue();
            } else {
                String string = jSONObject.getString("newSuggest");
                zBooleanValue = string != null && string.equals("true");
            }
            bVar.b(zBooleanValue ? a(jSONObject) : b(jSONObject));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            JSONObject jSONObject2 = jSONObject.getJSONObject("networkPerformance");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1330503239")) {
                iSurgeon3.surgeon$dispatch("1330503239", new Object[]{this, Long.valueOf(jCurrentTimeMillis2), jSONObject2});
            } else if (jSONObject2 != null) {
                jSONObject2.put("mtopJsonParseTime", Long.valueOf(jCurrentTimeMillis2));
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("networkPerformance");
            if (jSONObject3 != null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "2039763621")) {
                    iSurgeon4.surgeon$dispatch("2039763621", new Object[]{this, jSONObject3});
                    return;
                }
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "863012485")) {
                    iSurgeon5.surgeon$dispatch("863012485", new Object[]{this, jSONObject3});
                    return;
                }
                return;
            }
            return;
        }
        bVar.a(new ResultException(new ResultError(5)));
    }
}
