package qa;

import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ActivateTypedBean;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.SuggestQueryBean;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.ut.mini.UTPageHitHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f15443a = new a();

    @SourceDebugExtension({"SMAP\nSuggestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestUtil.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/shadow/SuggestUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n766#2:187\n857#2,2:188\n1855#2,2:190\n*S KotlinDebug\n*F\n+ 1 SuggestUtil.kt\ncom/alibaba/aliexpress/android/search/core/searchbox/shadow/SuggestUtil$Companion\n*L\n137#1:187\n137#1:188,2\n138#1:190,2\n*E\n"})
    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull HashMap map, @Nullable ArrayList arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2089665277")) {
                iSurgeon.surgeon$dispatch("-2089665277", new Object[]{this, map, arrayList, Boolean.TRUE});
                return;
            }
            if (arrayList == null) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ActivateTypedBean activateTypedBean = (ActivateTypedBean) it.next();
                if (activateTypedBean instanceof SuggestQueryBean) {
                    String strP = ((SuggestQueryBean) activateTypedBean).keywords;
                    if (!TextUtils.isEmpty(strP)) {
                        i.e(strP, "keyword");
                        if (w.u(strP, ",", false)) {
                            strP = t.p(strP, ",", "|-f-|");
                        }
                    }
                    if (sb3.length() > 0) {
                        sb3.append("|");
                    }
                    sb3.append(strP);
                    if (sb2.length() > 0) {
                        sb2.append("|");
                    }
                    sb2.append("keyword");
                }
            }
            if (sb3.length() > 0) {
                map.put("sug_content", sb3.toString());
            }
            if (sb3.length() > 0) {
                map.put("exp_type", sb2.toString());
            }
        }

        @JvmStatic
        @Nullable
        public final void b(@Nullable JSONObject jSONObject, @NotNull HashMap map) {
            JSONObject jSONObject2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "45507070")) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject != null && (jSONObject2 = jSONObject.getJSONObject("utLogMap")) != null) {
                jSONObject3.putAll(jSONObject2);
            }
            map.put("utLogMap", jSONObject3.toString());
        }

        @NotNull
        public final Map c(@Nullable String str, @Nullable Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1996213753")) {
                return (Map) iSurgeon.surgeon$dispatch("1996213753", new Object[]{this, map, str, Boolean.FALSE});
            }
            HashMap mapB = k.b("appId", str);
            HashMap map2 = new HashMap();
            map2.put("locale", Env.findLocale());
            map2.put("language", com.alibaba.aliexpress.painter.util.c.b() == null ? "en" : com.alibaba.aliexpress.painter.util.c.b());
            map2.put("shipToCountry", tg0.e.q().g());
            City cityA = tg0.b.c().a();
            map2.put("shipToCity", cityA == null ? CodeInputView.EMPTY_TEXT : cityA.code);
            map2.put("clientType", "android");
            map2.put("aggrement_version", "1");
            map2.put("utdid", ne.a.c(com.aidc.immortal.a.f6247a));
            map2.put("deviceId", ne.a.c(com.aidc.immortal.a.f6247a));
            map2.put("appVersion", String.valueOf(wa0.b.b()));
            map2.put("sversion", xa.e.a());
            map2.put("before_page", e());
            map2.put("isAENSearch", "true");
            map2.putAll(map);
            try {
                map2.put("availableNativeMap", d().toJSONString());
            } catch (Exception unused) {
            }
            try {
                map2.put("userId", String.valueOf(j61.a.b().c().memberSeq));
            } catch (Throwable unused2) {
            }
            if (ya.b.d()) {
                map2.put("isAENImageSearch", "true");
            }
            String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
            if (appCurrencyCode != null) {
                map2.put("currency", appCurrencyCode);
            }
            SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
            if (searchDebugUtil.e() && searchDebugUtil.a(str)) {
                List<ub.b> listB = searchDebugUtil.b();
                ArrayList<ub.b> arrayList = new ArrayList();
                for (Object obj : listB) {
                    ub.b bVar = (ub.b) obj;
                    if (bVar.a().length() > 0 && bVar.b().length() > 0) {
                        arrayList.add(obj);
                    }
                }
                for (ub.b bVar2 : arrayList) {
                    map2.put(bVar2.a(), bVar2.b());
                }
            }
            String jSONString = JSON.toJSONString(map2);
            i.e(jSONString, "toJSONString(tppParams)");
            mapB.put("params", jSONString);
            return mapB;
        }

        @NotNull
        public final JSONObject d() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1001859631")) {
                return (JSONObject) iSurgeon.surgeon$dispatch("-1001859631", new Object[]{this});
            }
            JSONObject jSONObject = new JSONObject();
            LinkedList linkedList = new LinkedList();
            linkedList.add("aeActivationSearchHistory");
            linkedList.add("nt_activation_search_history");
            jSONObject.put("searchHistoryEntry", linkedList);
            LinkedList linkedList2 = new LinkedList();
            linkedList.add("activationDiscoverMore");
            linkedList2.add("nt_activation_search_discovery");
            jSONObject.put("searchDiscoveryEntry", linkedList2);
            LinkedList linkedList3 = new LinkedList();
            linkedList3.add("aeActivationHotSearchRanking");
            linkedList3.add("nt_activation_search_ranking");
            jSONObject.put("searchHotEntry", linkedList3);
            LinkedList linkedList4 = new LinkedList();
            linkedList4.add("dx");
            jSONObject.put("dx", linkedList4);
            return jSONObject;
        }

        @NotNull
        public final String e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1881284184")) {
                return (String) iSurgeon.surgeon$dispatch("-1881284184", new Object[]{this});
            }
            String lastCacheKey = UTPageHitHelper.getInstance().getLastCacheKey();
            return (lastCacheKey == null || !w.u(lastCacheKey, "ProductList", false)) ? "index" : "srp";
        }
    }
}
