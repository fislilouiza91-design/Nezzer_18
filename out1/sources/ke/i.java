package ke;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.aliexpress.masonry.track.pojo.TrackStatStrategy;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.aliexpress.component.monitor.fps.PerformanceMonitorManager;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingQueue;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OrangeConfig;
import com.taobao.statistic.CT;
import com.taobao.statistic.TBS;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTHitBuilders;
import com.ut.mini.UTPageHitHelper;
import com.ut.mini.UTTracker;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Stack;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashMap f14430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static HashMap f14431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static HashMap f14432g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static TrackStatStrategy f14435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static kb0.b f14436k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static a f14442q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f14426a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Stack<String> f14427b = new Stack<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f14428c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FixedSizeBlockingQueue f14429d = new FixedSizeBlockingQueue(18);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f14433h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f14434i = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f14437l = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f14438m = com.aidc.immortal.a.f6247a.getSharedPreferences("com.alibaba.aliexpresshd", 0).getString("stat_config", null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f14439n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f14440o = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f14441p = false;

    public interface a {
        String a();
    }

    static {
        OrangeConfig.getInstance().registerListener(new String[]{"app_config", "track_config"}, new h(), true);
    }

    public static void A(e eVar, boolean z10) {
        c.f14415b = CodeInputView.EMPTY_TEXT;
        c.f14416c = CodeInputView.EMPTY_TEXT;
        try {
            if (eVar.needTrack() || z10) {
                String page = eVar.getPage();
                if (page != null && !page.startsWith("Page_")) {
                    page = "Page_" + eVar.getPage();
                }
                UTAnalytics.getInstance().getDefaultTracker().updatePageName(eVar.getHostActivity(), page);
                if ((eVar instanceof f) && ((f) eVar).getSpmTracker() != null) {
                    f fVar = (f) eVar;
                    if (fVar.needTrack() && fVar.needContainerAutoSpmTrack() && fVar.getSpmTracker() != null) {
                        N(fVar.getSpmTracker().b());
                    }
                }
                UTAnalytics.getInstance().getDefaultTracker().pageDisAppear(eVar.getHostActivity());
                if ((eVar instanceof f) && ((f) eVar).getSpmTracker() != null) {
                    String[] strArr = ((f) eVar).getSpmTracker().f14425b;
                    strArr[0] = null;
                    strArr[1] = null;
                    strArr[2] = null;
                    strArr[3] = null;
                }
                l.e("Route." + page, "onPageLeave", new Object[0]);
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public static void B(e eVar, boolean z10, Map<String, String> map) {
        try {
            if ((eVar.needTrack() || z10) && map != null && map.size() > 0) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(eVar.getHostActivity(), map);
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    @Deprecated
    public static void C(String str, CT ct, String str2, Map<String, String> map) {
        try {
            l.e("Route.Click", str + "->" + str2, new Object[0]);
            Map<String, String> mapO = o(c.b(str, str2, "2101", map));
            if (f14439n) {
                UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = new UTHitBuilders.UTControlHitBuilder(str == null ? b() : a(str), str2);
                uTControlHitBuilder.setProperties(mapO);
                UTAnalytics.getInstance().getDefaultTracker().send(uTControlHitBuilder.build());
                return;
            }
            String[] strArrM = m(mapO);
            if (strArrM != null) {
                if (x.c(str)) {
                    TBS.Adv.ctrlClicked(ct, str2, strArrM);
                    return;
                } else {
                    TBS.Adv.ctrlClicked(str, ct, str2, strArrM);
                    return;
                }
            }
            if (x.c(str)) {
                TBS.Adv.ctrlClicked(ct, str2, new String[0]);
            } else {
                TBS.Adv.ctrlClicked(str, ct, str2);
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    @Deprecated
    public static void D(String str, String str2) {
        try {
            C(str, CT.Button, str2, new HashMap());
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public static void E(@NonNull String str, @NonNull String str2, String str3, Map<String, String> map) {
        Map<String, String> mapB = c.b(str, str2, "2101", o(map != null ? new HashMap(map) : new HashMap()));
        String strA = a(str);
        mapB.put("pageName", strA);
        mapB.put("spm-cnt", str3);
        UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = new UTHitBuilders.UTControlHitBuilder(strA, str2);
        uTControlHitBuilder.setProperties(mapB);
        UTAnalytics.getInstance().getDefaultTracker().send(uTControlHitBuilder.build());
    }

    @Deprecated
    public static void F(String str, String str2, Map<String, String> map) {
        try {
            C(str, CT.Button, str2, map);
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    @Deprecated
    public static void G(f fVar, String str, String str2, String str3, boolean z10, Map<String, String> map) {
        String strE;
        String page;
        try {
            f fVarA = g.a(fVar);
            if (fVarA == null || !fVarA.needTrack()) {
                strE = null;
                page = null;
            } else {
                strE = fVarA.getSpmTracker().e(str2, str3, z10);
                page = fVarA.getPage();
            }
            if (page != null) {
                if (map == null) {
                    map = new HashMap<>();
                }
                if (!TextUtils.isEmpty(strE)) {
                    map.put("spm-cnt", strE);
                }
                C(page, CT.Button, str, map);
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public static void H(String str, String str2, String str3, Map map) {
        F(str, str2, c.a(str3, str, str2, "2101", map));
    }

    public static void I(String str, Map map) {
        try {
            if (map.isEmpty()) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                if (str2 != null && entry.getValue() == null) {
                    map.put(str2, CodeInputView.EMPTY_TEXT);
                    l.a("cement_TrackUtil", "eventId: %s, modify args map, key: %s, value null, replace with empty string", new Object[]{str, str2});
                }
            }
        } catch (Throwable th2) {
            l.d("cement_TrackUtil", th2, new Object[0]);
        }
    }

    public static void J(HashMap map) {
        if (f14430e == null) {
            f14430e = new HashMap();
        }
        f14430e.putAll(map);
    }

    public static void K(String str) {
        d dVar = d.f14422b;
        dVar.getClass();
        dVar.f14423a.put(str, Double.valueOf(System.currentTimeMillis()));
    }

    public static String L(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (!TextUtils.isEmpty(uri.getQueryParameter("spm"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("spm", str2);
        return builderBuildUpon.toString();
    }

    public static void M(@NonNull String str, @NonNull f fVar) {
        if (TextUtils.isEmpty(str) || fVar.getHostActivity() == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("spm-url", str);
            Intent intent = fVar.getHostActivity().getIntent();
            if (intent != null) {
                Uri data = intent.getData();
                if (data != null && data.getQueryParameter("spm") == null) {
                    Uri.Builder builderBuildUpon = data.buildUpon();
                    builderBuildUpon.appendQueryParameter("spm", str);
                    intent.setData(builderBuildUpon.build());
                } else if (data != null && data.getQueryParameter("spm") != null) {
                    Uri.Builder builder = new Uri.Builder();
                    builder.scheme(data.getScheme());
                    builder.authority(data.getAuthority());
                    builder.path(data.getPath());
                    builder.fragment(data.getFragment());
                    for (String str2 : data.getQueryParameterNames()) {
                        if (!"spm".equals(str2)) {
                            builder.appendQueryParameter(str2, data.getQueryParameter(str2));
                        }
                    }
                    builder.appendQueryParameter("spm", str);
                    intent.setData(builder.build());
                }
            }
            UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(fVar.getHostActivity(), map);
        } catch (Throwable th2) {
            l.d("TrackUtil", th2, new Object[0]);
        }
    }

    public static void N(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UTAnalytics.getInstance().getDefaultTracker().updateNextPageProperties(k.b("spm-url", str));
    }

    public static void O(@NonNull Activity activity, String str, @NonNull f fVar) {
        if (activity == null || fVar == null || !fVar.needTrack() || fVar.getSpmTracker() == null) {
            return;
        }
        HashMap map = new HashMap();
        if (str != null) {
            fVar.getSpmTracker().g(str);
            map.put("spm-cnt", str);
        }
        UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(activity, map);
    }

    public static void P(@NonNull Activity activity, @NonNull f fVar) {
        if (activity == null || fVar == null || !fVar.needTrack() || fVar.getSpmTracker() == null || !fVar.needContainerAutoSpmTrack()) {
            return;
        }
        fVar.getSpmTracker().k();
        O(activity, fVar.getSpmTracker().c(), fVar);
    }

    public static void Q(e eVar) {
        if (eVar.needTrack()) {
            f14428c = eVar.getPage();
        }
    }

    public static void R(@Nullable Activity activity, String str, @NonNull f fVar) {
        if (activity == null || fVar == null || fVar.getSpmTracker() == null) {
            return;
        }
        O(activity, str, fVar);
    }

    public static String a(String str) {
        return (str == null || str.startsWith("Page_")) ? str : "Page_".concat(str);
    }

    public static String b() {
        String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
        return (currentPageName == null || currentPageName.startsWith("Page_")) ? currentPageName : "Page_".concat(currentPageName);
    }

    public static void c(String str, String str2, Properties properties) {
        if (m.e(str2)) {
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str2);
        uTCustomHitBuilder.setProperties(c.b("Page_Extend", str2, "19999", ph.g.b(properties)));
        if (TextUtils.isEmpty(str)) {
            uTCustomHitBuilder.setEventPage("Page_Extend");
        } else {
            uTCustomHitBuilder.setEventPage(str);
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTCustomHitBuilder.build());
        }
    }

    @Deprecated
    public static void d(String str, Properties properties) {
        if (m.e(str)) {
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        Map<String, String> mapB = c.b("Page_Extend", str, "19999", ph.g.b(properties));
        if ("19999".equals(str)) {
            String strB = b();
            if (!properties.containsKey("pageName") && strB != null) {
                properties.put("pageName", strB);
            }
        }
        uTCustomHitBuilder.setProperties(mapB);
        uTCustomHitBuilder.setEventPage("Page_Extend");
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTCustomHitBuilder.build());
        }
    }

    public static void e(@NonNull String str, @NonNull String str2, String str3, Map<String, String> map) {
        Map<String, String> mapB = c.b(str, str2, "2201", o(map != null ? new HashMap(map) : new HashMap()));
        String strA = a(str);
        mapB.put("pageName", strA);
        mapB.put("spm-cnt", str3);
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(strA, 2201, str2, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, mapB).build());
    }

    @Deprecated
    public static void f(String str, String str2, Map<String, String> map) {
        Map<String, String> mapB = c.b(str, str2, "2201", map);
        try {
            Properties properties = new Properties();
            if (mapB != null) {
                Map<String, String> mapO = o(mapB);
                I(str2, mapO);
                properties.putAll(mapO);
            }
            if (properties.size() <= 0) {
                properties.put("1", "1");
            }
            if (TextUtils.isEmpty(str)) {
                str = f14428c;
            }
            String strA = a(str);
            if (properties.size() > 0) {
                if (f14433h) {
                    d(str2, properties);
                } else {
                    UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(strA, 2201, str2, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, mapB).build());
                }
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    @Deprecated
    public static void g(String str, Map<String, String> map) {
        Map<String, String> mapB = c.b(f14428c, str, "2201", map);
        try {
            Properties properties = new Properties();
            if (mapB != null) {
                Map<String, String> mapO = o(mapB);
                I(str, mapO);
                properties.putAll(mapO);
            }
            if (properties.size() <= 0) {
                properties.put("1", "1");
            }
            if (properties.size() > 0) {
                if (f14433h) {
                    d(str, properties);
                } else {
                    UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(f14428c, 2201, str, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, mapB).build());
                }
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public static void h(String str, String str2, String str3, Map map) {
        f(str, str2, c.a(str3, str, str2, "2201", map));
    }

    public static void i(String str, HashMap map, HashMap map2) {
        TrackStatStrategy trackStatStrategy = f14435j;
        if (trackStatStrategy == null ? true : trackStatStrategy.isStat(str)) {
            try {
                DimensionSet dimensionSetCreate = DimensionSet.create();
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    dimensionSetCreate.addDimension((String) ((Map.Entry) it.next()).getKey());
                }
                dimensionValueSetCreate.setMap(map);
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                MeasureSet measureSetCreate = MeasureSet.create();
                for (Map.Entry entry : map2.entrySet()) {
                    measureSetCreate.addMeasure((String) entry.getKey());
                    measureValueSetCreate.setValue((String) entry.getKey(), ((Double) entry.getValue()).doubleValue());
                }
                AppMonitor.register("apm", str, measureSetCreate, dimensionSetCreate);
                AppMonitor.Stat.commit("apm", str, dimensionValueSetCreate, measureValueSetCreate);
            } catch (Throwable th2) {
                l.d("cement_TrackUtil", th2, new Object[0]);
            }
        }
    }

    public static String j(f fVar, String str, String str2, String str3) {
        f fVarA = g.a(fVar);
        if (fVarA == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        g spmTracker = fVarA.getSpmTracker();
        spmTracker.getClass();
        StringBuilder sb2 = new StringBuilder(20);
        if (x.c(str)) {
            WeakReference<f> weakReference = spmTracker.f14424a;
            f fVar2 = (weakReference == null || weakReference.get() == null) ? null : weakReference.get();
            str = fVar2 != null ? g.f(fVar2).toLowerCase() : CodeInputView.EMPTY_TEXT;
        }
        sb2.append(g.i("a1z65"));
        sb2.append(".");
        sb2.append(g.i(str).toLowerCase());
        sb2.append(".");
        sb2.append(g.i(str2).toLowerCase());
        sb2.append(".");
        sb2.append(g.i(str3).toLowerCase());
        return sb2.toString();
    }

    public static void k(String str, LinkedHashMap linkedHashMap, HashMap map) {
        double dDoubleValue;
        d dVar = d.f14422b;
        dVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = dVar.f14423a;
        Double d10 = (Double) map2.get(str);
        if (d10 == null) {
            dDoubleValue = 0.0d;
        } else {
            map2.remove(str);
            dDoubleValue = jCurrentTimeMillis - d10.doubleValue();
        }
        String strC = android.taobao.windvane.embed.a.c("Android_pagePerformance_", str);
        HashMap map3 = linkedHashMap != null ? new HashMap(linkedHashMap) : new HashMap();
        HashMap map4 = map != null ? new HashMap(map) : new HashMap();
        boolean zContainsKey = map4.containsKey("TTI");
        Double d11 = (Double) map4.get("TTI");
        if (zContainsKey && d11 != null) {
            dDoubleValue = d11.doubleValue();
        }
        if (dDoubleValue <= 0.0d || dDoubleValue >= 300000.0d) {
            return;
        }
        map3.put("__shipToCountry", l());
        map3.put("__language", n());
        map3.put("__pageName", str);
        if (zContainsKey) {
            map3.put("__dataSource", "pageParam");
        } else {
            map3.put("__dataSource", "sdkParam");
        }
        map3.put("__abId", "networkEnableHttp3_" + f14441p);
        map4.put("TTI", Double.valueOf(dDoubleValue));
        i(strC, map3, map4);
    }

    public static String l() {
        String countryCode;
        try {
            countryCode = za0.k.d(za0.e.class).getCountryCode();
        } catch (Throwable th2) {
            l.d("cement_TrackUtil", th2, new Object[0]);
            countryCode = null;
        }
        return TextUtils.isEmpty(countryCode) ? "US" : countryCode;
    }

    public static String[] m(Map<String, String> map) {
        if (map.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!x.c(entry.getKey())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(entry.getKey());
                sb2.append("=");
                String value = entry.getValue();
                if (x.c(value)) {
                    value = CodeInputView.EMPTY_TEXT;
                }
                sb2.append(value);
                arrayList.add(sb2.toString());
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String n() {
        try {
            return za0.k.d(za0.e.class).getAppLanguage();
        } catch (Throwable th2) {
            l.d("cement_TrackUtil", th2, new Object[0]);
            return null;
        }
    }

    public static Map<String, String> o(Map<String, String> map) {
        String strLastElement;
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            HashMap map2 = f14430e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(map2);
                if (map2.get("affi_params") != null) {
                    map.put("affi_params", ((String) map2.get("affi_params")).replace("|", "_"));
                }
            }
            HashMap map3 = f14432g;
            if (map3 != null && !map3.isEmpty()) {
                map.putAll(f14432g);
            }
            String str = f14434i;
            if (str != null && !TextUtils.isEmpty(str)) {
                map.put("adId", f14434i);
            }
            if (!TextUtils.isEmpty(f14440o)) {
                map.put("oaid", f14440o);
            }
            a aVar = f14442q;
            String strA = aVar != null ? aVar.a() : CodeInputView.EMPTY_TEXT;
            if (!TextUtils.isEmpty(strA)) {
                map.put("_lang", strA);
            }
            HashMap map4 = f14431f;
            if (map4 != null && !map4.isEmpty()) {
                map.putAll(f14431f);
            }
        } catch (Exception e10) {
            l.d("TrackUtil", e10, new Object[0]);
        }
        Stack<String> stack = f14427b;
        if (stack.size() > 0 && (strLastElement = stack.lastElement()) != null) {
            map.put("pageId", strLastElement);
            HashMap map5 = f14426a;
            if (map5.containsKey(strLastElement)) {
                map.put("referPageId", (String) map5.get(strLastElement));
            }
        }
        return map;
    }

    public static HashMap p(@NonNull f fVar) {
        String pageSpmPre;
        String pageSpmUrl;
        HashMap map = new HashMap();
        if (fVar.getSpmTracker() == null || fVar.getHostActivity() == null) {
            pageSpmPre = CodeInputView.EMPTY_TEXT;
            pageSpmUrl = CodeInputView.EMPTY_TEXT;
        } else {
            pageSpmPre = UTAnalytics.getInstance().getDefaultTracker().getPageSpmPre(fVar.getHostActivity());
            pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(fVar.getHostActivity());
        }
        map.put("spm-pre", pageSpmPre);
        map.put("spm-url", pageSpmUrl);
        return map;
    }

    public static void q(String str, HashMap map) {
        PerformanceMonitorManager performanceMonitorManagerB;
        HashMap mapA;
        Map mapA2;
        try {
            HashMap map2 = new HashMap();
            kb0.b bVar = f14436k;
            if (bVar != null && bVar.b(str) && (mapA2 = f14436k.a()) != null) {
                map2.putAll(mapA2);
            }
            if (str.startsWith("PageRenderStatistics") && "homepage".equals(map.get(AHESnapshotModel.KEY_BIZ_TYPE)) && (performanceMonitorManagerB = PerformanceMonitorManager.b()) != null && (mapA = performanceMonitorManagerB.a()) != null) {
                map2.put("jankParams", JSON.toJSONString(mapA));
            }
            if (map2.isEmpty()) {
                return;
            }
            String str2 = (String) map.get("bizData");
            JSONObject object = str2 != null ? JSON.parseObject(str2) : new JSONObject();
            if (object != null) {
                object.putAll(map2);
                map.put("bizData", JSON.toJSONString(object));
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x00a5, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(@androidx.annotation.NonNull android.content.Intent r7, @androidx.annotation.Nullable ke.f r8) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.i.r(android.content.Intent, ke.f):void");
    }

    public static void s(LinkedHashMap linkedHashMap, BusinessResult businessResult) {
        String string;
        Map mapA = c.a("Detail", "Page_Extend", "realtime_monitor_error_event", "2201", linkedHashMap);
        if (mapA == null) {
            mapA = new HashMap();
        }
        mapA.put("__rtm_type", "biz_network_error");
        if (businessResult != null) {
            try {
                if (businessResult.getException() != null) {
                    Object json = JSON.toJSON(businessResult.getException());
                    if (json instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) json;
                        boolean zContainsKey = jSONObject.containsKey("serverErrorCode");
                        String str = CodeInputView.EMPTY_TEXT;
                        if (zContainsKey) {
                            String string2 = jSONObject.getString("serverErrorCode");
                            if (!TextUtils.isEmpty(string2)) {
                                str = CodeInputView.EMPTY_TEXT + string2;
                            }
                        }
                        String str2 = str + "::";
                        if (jSONObject.containsKey("message")) {
                            String string3 = jSONObject.getString("message");
                            if (!TextUtils.isEmpty(string3)) {
                                str2 = str2 + string3;
                            }
                        }
                        mapA.put("__rtm_desc", str2);
                    }
                }
                if (businessResult.get(hc.a.STATISTIC_DATA_KEY) != null) {
                    Object json2 = JSON.toJSON(businessResult.get(hc.a.STATISTIC_DATA_KEY));
                    if (json2 instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) json2;
                        String string4 = jSONObject2.getString(AHECanIUseDataParser.AHE_API_TYPE);
                        if (!TextUtils.isEmpty(string4)) {
                            mapA.put("__rtm_title", string4);
                        }
                        String string5 = jSONObject2.getString("eagleEyeTraceId");
                        if (!TextUtils.isEmpty(string5)) {
                            mapA.put("x-eagleeye-id", string5);
                        }
                    }
                }
                Map requestParams = businessResult.getRequestParams();
                if (requestParams != null) {
                    HashMap map = new HashMap();
                    for (String str3 : requestParams.keySet()) {
                        if (!"wua".equals(str3) && !"umidToken".equals(str3) && !"accessToken".equals(str3)) {
                            map.put(str3, (String) requestParams.get(str3));
                        }
                    }
                    mapA.put("biz-parameters", JSON.toJSONString(map));
                }
            } catch (Exception e10) {
                l.c("addMtopErrorParamsToMapError", e10.getMessage(), new Object[0]);
            }
        }
        try {
            String str4 = f14428c;
            String str5 = str4 != null ? str4 : "Page_Extend";
            Map mapB = c.b(str5, "realtime_monitor_error_event_Detail", "2101", mapA);
            if (mapB == null) {
                mapB = new HashMap();
            }
            String[] strArrM = m(o(mapB));
            if (m.e("realtime_monitor_error_event_Detail")) {
                return;
            }
            if (strArrM == null || strArrM.length != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                if (strArrM != null) {
                    boolean z10 = false;
                    for (int i10 = 0; i10 < strArrM.length; i10++) {
                        if (!m.e(strArrM[i10])) {
                            if (z10) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(strArrM[i10]);
                            z10 = true;
                        }
                    }
                }
                string = stringBuffer.toString();
            } else {
                string = null;
            }
            HashMap map2 = new HashMap();
            map2.put(LogField.PAGE.toString(), str5);
            map2.put(LogField.EVENTID.toString(), "2101");
            map2.put(LogField.ARG1.toString(), "realtime_monitor_error_event_Detail");
            if (string != null) {
                map2.put(LogField.ARGS.toString(), string);
            }
            UTAnalytics.getInstance().getDefaultTracker().send(map2);
        } catch (Exception e11) {
            l.d("track", e11, new Object[0]);
        }
    }

    public static void t(@NonNull String str, @NonNull String str2, Map<String, String> map) {
        TrackStatStrategy trackStatStrategy = f14435j;
        if (trackStatStrategy == null ? true : trackStatStrategy.isStat(str2)) {
            HashMap map2 = map != null ? new HashMap(map) : new HashMap();
            q(str2, map2);
            String strA = a(str);
            map2.put("pageName", strA);
            try {
                Properties properties = new Properties();
                Map<String, String> mapO = o(map2);
                I(str2, mapO);
                properties.putAll(mapO);
                properties.size();
                c(strA, str2, properties);
            } catch (Exception e10) {
                l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            }
        }
    }

    @Deprecated
    public static void u(String str, Map<String, String> map) {
        TrackStatStrategy trackStatStrategy = f14435j;
        if (trackStatStrategy == null ? true : trackStatStrategy.isStat(str)) {
            HashMap map2 = map != null ? new HashMap(map) : new HashMap();
            q(str, map2);
            try {
                Properties properties = new Properties();
                Map<String, String> mapO = o(map2);
                I(str, mapO);
                properties.putAll(mapO);
                if (properties.size() <= 0) {
                    properties.put("1", "1");
                }
                if (properties.size() > 0) {
                    if (!properties.containsKey("pageName")) {
                        String strB = f14428c;
                        if (TextUtils.isEmpty(strB)) {
                            strB = b();
                        }
                        if (!TextUtils.isEmpty(strB)) {
                            properties.put("pageName", strB);
                        }
                    }
                    d(str, properties);
                }
            } catch (Exception e10) {
                l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            }
        }
    }

    public static void v(String str, String str2, Map map) {
        u(str, c.a(str2, null, str, "19999", map));
    }

    public static void w(@NonNull String str, @NonNull String str2, Map<String, String> map) {
        TrackStatStrategy trackStatStrategy = f14435j;
        if (trackStatStrategy == null ? true : trackStatStrategy.isStat(str2)) {
            HashMap map2 = map != null ? new HashMap(map) : new HashMap();
            String strA = a(str);
            map2.put("pageName", strA);
            try {
                Properties properties = new Properties();
                Map<String, String> mapO = o(map2);
                I(str2, mapO);
                properties.putAll(mapO);
                properties.size();
                if (m.e(str2)) {
                    return;
                }
                UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str2);
                uTCustomHitBuilder.setProperties(c.b(strA, str2, "19999", ph.g.b(properties)));
                uTCustomHitBuilder.setEventPage(strA);
                UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
                if (defaultTracker != null) {
                    defaultTracker.send(uTCustomHitBuilder.build());
                }
            } catch (Exception e10) {
                l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            }
        }
    }

    public static void x(e eVar, Map map) {
        Stack<String> stack = f14427b;
        try {
            String strPeek = stack.isEmpty() ? null : stack.peek();
            f14429d.offer(eVar.getPage());
            String pageId = eVar.getPageId();
            boolean zContains = stack.contains(pageId);
            HashMap map2 = f14426a;
            if (zContains) {
                map2.remove(pageId);
                while (!stack.pop().equals(eVar.getPageId())) {
                }
            }
            eVar.generateNewPageId();
            String pageId2 = eVar.getPageId();
            stack.push(pageId2);
            if (x.f(strPeek)) {
                map2.put(pageId2, strPeek);
            }
            o(map).put("pageId", pageId2);
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    @Deprecated
    public static void y(e eVar) {
        try {
            eVar.needTrack();
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }

    public static void z(e eVar, boolean z10, Map<String, String> map) {
        String pageSpmPre;
        String pageSpmUrl;
        if (!(eVar instanceof f) || ((f) eVar).getSpmTracker() == null || eVar.getHostActivity() == null) {
            pageSpmPre = CodeInputView.EMPTY_TEXT;
            pageSpmUrl = pageSpmPre;
        } else {
            pageSpmPre = UTAnalytics.getInstance().getDefaultTracker().getPageSpmPre(eVar.getHostActivity());
            pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(eVar.getHostActivity());
        }
        c.f14415b = pageSpmUrl;
        c.f14416c = pageSpmPre;
        if (eVar == null) {
            return;
        }
        Stack<String> stack = f14427b;
        try {
            String strPeek = stack.isEmpty() ? null : stack.peek();
            if (eVar.needTrack() || z10) {
                f14429d.offer(eVar.getPage());
                String pageId = eVar.getPageId();
                boolean zContains = stack.contains(pageId);
                HashMap map2 = f14426a;
                if (zContains) {
                    map2.remove(pageId);
                    while (!stack.pop().equals(eVar.getPageId())) {
                    }
                }
                eVar.generateNewPageId();
                String pageId2 = eVar.getPageId();
                stack.push(pageId2);
                if (x.f(strPeek)) {
                    map2.put(pageId2, strPeek);
                }
                Map<String, String> mapO = o(map);
                mapO.put("pageId", pageId2);
                HashMap map3 = f14430e;
                if (map3 != null) {
                    map3.remove(SearchPageParams.KEY_TMURL);
                }
                UTAnalytics.getInstance().getDefaultTracker().pageAppearDonotSkip(eVar.getHostActivity(), eVar.getPage());
                if (!mapO.containsKey("spm-cnt") && (eVar instanceof f)) {
                    P(eVar.getHostActivity(), (f) eVar);
                }
                if (mapO.size() > 0) {
                    UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(eVar.getHostActivity(), mapO);
                }
                l.e("Route." + eVar.getPage(), "onPageEnter", new Object[0]);
            }
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
    }
}
