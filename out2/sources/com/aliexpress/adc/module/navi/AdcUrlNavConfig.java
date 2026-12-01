package com.aliexpress.adc.module.navi;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.w;
import com.aliexpress.android.aesearch.common.ahe.handler.b;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import ke.i;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AdcUrlNavConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final AdcUrlNavConfig a = new AdcUrlNavConfig();

    @NotNull
    public static final e b = f.b(new a<ConcurrentHashMap<String, List<? extends AdcUrlConvertRule>>>() { // from class: com.aliexpress.adc.module.navi.AdcUrlNavConfig$convertRules$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ConcurrentHashMap<String, List<AdcUrlConvertRule>> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-437879043") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("-437879043", new Object[]{this}) : new ConcurrentHashMap<>();
        }
    });

    @NotNull
    public static final AtomicBoolean c = new AtomicBoolean(true);

    public static void a(Uri uri, Uri uri2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "424199954")) {
            iSurgeon.surgeon$dispatch("424199954", new Object[]{uri, uri2});
            return;
        }
        Properties properties = new Properties();
        properties.put(DialogData.ActionBtn.ACTION_URL, uri.toString());
        properties.put("newUrl", uri2.toString());
        i.d("AdcUrlConverter", properties);
    }

    @Nullable
    public final Uri b(@Nullable Uri uri) {
        Object obj;
        List<AdcUrlConvertRule> list;
        AdcUrlConvertRule adcUrlConvertRule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809345581")) {
            return (Uri) iSurgeon.surgeon$dispatch("1809345581", new Object[]{this, uri});
        }
        if (uri != null && TextUtils.isEmpty(er.a.a.j(uri))) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1918385741") ? ((Boolean) iSurgeon2.surgeon$dispatch("1918385741", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_biz_url_nav_transform_v3", true)) {
                String str = uri.getHost() + uri.getPath();
                try {
                    if (str.length() > 0) {
                        List<String> listJ = AdcConfigManager.a.j("adc_uri_transform_host_path_list", EmptyList.INSTANCE);
                        if (!listJ.isEmpty() && listJ.contains(str)) {
                            return w.a.a(uri, i0.i(new Pair[]{new Pair("adc_manifest", ManifestProperty.FetchType.DEFAULT), new Pair("adc_translate", "true")}));
                        }
                    }
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    d.i("AdcUrlNavConfig", "defaultHostList match failed, e = " + th2);
                }
                try {
                    AdcUrlNavConfig adcUrlNavConfig = a;
                    adcUrlNavConfig.d();
                    if (!adcUrlNavConfig.c().isEmpty() && (list = adcUrlNavConfig.c().get(str)) != null) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (!InstrumentAPI.support(iSurgeon3, "841898121")) {
                            Iterator<AdcUrlConvertRule> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    adcUrlConvertRule = null;
                                    break;
                                }
                                AdcUrlConvertRule next = it.next();
                                if (next.matchRule(uri)) {
                                    adcUrlConvertRule = next;
                                    break;
                                }
                            }
                        } else {
                            adcUrlConvertRule = (AdcUrlConvertRule) iSurgeon3.surgeon$dispatch("841898121", new Object[]{adcUrlNavConfig, uri, list});
                        }
                        if (adcUrlConvertRule != null) {
                            String str2 = adcUrlConvertRule.renameUrl;
                            Uri.Builder builderClearQuery = str2 == null || str2.length() == 0 ? uri.buildUpon().clearQuery() : Uri.parse(adcUrlConvertRule.renameUrl).buildUpon();
                            Set<String> queryParameterNames = uri.getQueryParameterNames();
                            for (String str3 : queryParameterNames) {
                                List<String> list2 = adcUrlConvertRule.removeQuerys;
                                Map<String, String> map = adcUrlConvertRule.renameQuerys;
                                String str4 = map != null ? map.get(str3) : null;
                                if (str4 == null || str4.length() == 0) {
                                    List<String> list3 = list2;
                                    if ((list3 == null || list3.isEmpty()) || !list2.contains(str3)) {
                                        builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                                    }
                                } else {
                                    builderClearQuery.appendQueryParameter(str4, uri.getQueryParameter(str3));
                                }
                            }
                            Map<String, String> map2 = adcUrlConvertRule.addQuerys;
                            if (!(map2 == null || map2.isEmpty())) {
                                kotlin.jvm.internal.i.e(map2, "addQuerys");
                                for (Map.Entry<String, String> entry : map2.entrySet()) {
                                    String value = entry.getValue();
                                    if (!(value == null || value.length() == 0) && !queryParameterNames.contains(entry.getKey())) {
                                        builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            Uri uriBuild = builderClearQuery.build();
                            TaskUtil.j(new b(uri, uriBuild, 1), ManifestProperty.FetchType.DEFAULT);
                            if (j.a.f()) {
                                d.x("AdcUrlNavConfig, origin url = " + uri + ", new url = " + uriBuild);
                            }
                            return uriBuild;
                        }
                    }
                } catch (Throwable th3) {
                    Throwable thA = s6.a.a(th3);
                    if (thA != null) {
                        d.i("AdcUrlNavConfig", "fillBizParamsIfNeeded failed, e = " + thA);
                    }
                }
            }
        }
        return null;
    }

    public final ConcurrentHashMap<String, List<AdcUrlConvertRule>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1865872583") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("1865872583", new Object[]{this}) : (ConcurrentHashMap) b.getValue();
    }

    public final void d() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "290138360")) {
            iSurgeon.surgeon$dispatch("290138360", new Object[]{this});
            return;
        }
        if (c.compareAndSet(true, false)) {
            try {
                com.aliexpress.adc.utils.l.b bVar = new com.aliexpress.adc.utils.l.b();
                bVar.f("initUrlConfig");
                c().clear();
                String strH = AdcConfigManager.a.h("adc_biz_url_solution_config_v3", "{\"www.aliexpress.com/p/reverse-pages/detail.html\":[{\"matchQuerys\":{\"refundOnly\":\"*\"}},{\"removeQuerys\":[\"_forceUseSystemWebView\"],\"addQuerys\":{\"adc_manifest\":\"dispute_detail\",\"adc_translate\":\"true\"}}],\"www.aliexpress.com/p/reverse-pages/start.html\":[{\"removeQuerys\":[\"_forceUseSystemWebView\"],\"addQuerys\":{\"adc_manifest\":\"dispute_start\",\"adc_translate\":\"true\"}}],\"m.aliexpress.com/p/merge-market/index.html\":[{\"addQuerys\":{\"adc_manifest\":\"ae_mergeboss\",\"disableNav\":\"YES\",\"_immersiveMode\":\"true\",\"adc_translate\":\"true\"}}],\"m.aliexpress.com/p/gogo-match-cc/index.html\":[{\"addQuerys\":{\"adc_manifest\":\"ae_gogomatch\",\"disableNav\":\"YES\",\"_immersiveMode\":\"true\",\"adc_translate\":\"true\"}}]}");
                HashMap map = new HashMap();
                if (strH != null) {
                    try {
                        if (strH.length() != 0) {
                            JSONObject object = JSON.parseObject(strH);
                            for (String str : object.keySet()) {
                                JSONArray jSONArray = object.getJSONArray(str);
                                if (jSONArray != null) {
                                    ArrayList arrayList = new ArrayList();
                                    int size = jSONArray.size();
                                    for (int i = 0; i < size; i++) {
                                        AdcUrlConvertRule adcUrlConvertRule = (AdcUrlConvertRule) jSONArray.getObject(i, AdcUrlConvertRule.class);
                                        if (adcUrlConvertRule != null) {
                                            arrayList.add(adcUrlConvertRule);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        kotlin.jvm.internal.i.e(str, "hostPath");
                                        map.put(str, y.i0(arrayList));
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                }
                obj = Result.constructor-impl(l.a);
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    d.i("AdcUrlNavConfig", "initUrlConfig parse failed, e = " + th2);
                }
                c().putAll(map);
                bVar.d();
                Result.constructor-impl(l.a);
            } catch (Throwable th3) {
                Result.constructor-impl(g.a(th3));
            }
        }
    }
}
