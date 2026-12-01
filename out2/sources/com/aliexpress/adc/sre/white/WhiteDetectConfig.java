package com.aliexpress.adc.sre.white;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.BaseOrangeConfig;
import com.aliexpress.adc.sdk.monitor.ErrorCode;
import com.aliexpress.adc.utils.TaskUtil;
import com.aliexpress.adc.utils.m;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nWhiteDetectConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhiteDetectConfig.kt\ncom/aliexpress/adc/sre/white/WhiteDetectConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1#2:408\n766#3:409\n857#3,2:410\n1549#3:412\n1620#3,3:413\n766#3:416\n857#3,2:417\n1549#3:419\n1620#3,3:420\n1855#3:423\n1855#3,2:424\n1856#3:426\n*S KotlinDebug\n*F\n+ 1 WhiteDetectConfig.kt\ncom/aliexpress/adc/sre/white/WhiteDetectConfig\n*L\n288#1:409\n288#1:410,2\n290#1:412\n290#1:413,3\n314#1:416\n314#1:417,2\n316#1:419\n316#1:420,3\n377#1:423\n381#1:424,2\n377#1:426\n*E\n"})
public final class WhiteDetectConfig extends BaseOrangeConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final WhiteDetectConfig d = new WhiteDetectConfig();

    @NotNull
    public static final kotlin.e e = kotlin.f.b(new kv1.a<ab0.c>() { // from class: com.aliexpress.adc.sre.white.WhiteDetectConfig$kvCache$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ab0.c m37invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-449768468") ? (ab0.c) iSurgeon.surgeon$dispatch("-449768468", new Object[]{this}) : new ab0.c(com.aidc.immortal.a.a, "white_detect");
        }
    });

    @NotNull
    public static final ArrayList f = r.i(new String[]{"MainActivity"});

    @NotNull
    public static final ArrayList g = r.i(new String[]{"ANCHomeTabViewPagerFragment"});

    @NotNull
    public static final ConcurrentHashMap<String, g> h = new ConcurrentHashMap<>();

    @NotNull
    public static final AtomicBoolean i = new AtomicBoolean(false);

    public static void q(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630625231")) {
            iSurgeon.surgeon$dispatch("-630625231", new Object[]{map});
            return;
        }
        kotlin.jvm.internal.i.f(map, "$data");
        ConcurrentHashMap<String, g> concurrentHashMap = h;
        concurrentHashMap.clear();
        concurrentHashMap.putAll(d.W());
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp != null) {
            SharedPreferences.Editor editorEdit = aEApp.getSharedPreferences("ae_enable_startup_optimize_sp", 0).edit();
            String str = (String) map.get("enable_native_white_detect_v2");
            editorEdit.putBoolean("enable_native_white_detect_v2", str != null ? Boolean.parseBoolean(str) : false);
            String str2 = (String) map.get("native_white_detect_page_configs");
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            editorEdit.putString("native_white_detect_page_configs", str2);
            CharSequence charSequence = (CharSequence) map.get("native_white_detect_delay_time");
            if (charSequence != null && charSequence.length() != 0) {
                String str3 = (String) map.get("native_white_detect_delay_time");
                editorEdit.putFloat("native_white_detect_delay_time", str3 != null ? Float.parseFloat(str3) : 3.5f);
            }
            editorEdit.apply();
        }
    }

    @NotNull
    public final List<String> A() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1667568823") ? (List) iSurgeon.surgeon$dispatch("1667568823", new Object[]{this}) : j("disable_report_detect_image_for_countries", EmptyList.INSTANCE);
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2070628189") ? ((Boolean) iSurgeon.surgeon$dispatch("-2070628189", new Object[]{this})).booleanValue() : c("enable_classify_render_error", true);
    }

    public final boolean C() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-412622306") ? ((Boolean) iSurgeon.surgeon$dispatch("-412622306", new Object[]{this})).booleanValue() : c("enable_new_detector", true);
    }

    public final boolean D(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2099081063")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2099081063", new Object[]{this, str})).booleanValue();
        }
        if (!f.contains(str) && G()) {
            X();
            ConcurrentHashMap<String, g> concurrentHashMap = h;
            if (!concurrentHashMap.isEmpty()) {
                return concurrentHashMap.containsKey(str);
            }
        }
        return false;
    }

    public final boolean E(@NotNull DetectTiming detectTiming) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413427346")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("413427346", new Object[]{this, detectTiming})).booleanValue();
        }
        kotlin.jvm.internal.i.f(detectTiming, "timing");
        return (detectTiming.getCode() & e(15, "timing")) > 0;
    }

    public final boolean F(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1504901314")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1504901314", new Object[]{this, str, str2})).booleanValue();
        }
        kotlin.jvm.internal.i.f(str, "activity");
        if (g.contains(str)) {
            com.aliexpress.adc.utils.d.a.g("enableDetectFragment = false, hit ignore, fragment= ".concat(str2));
            return false;
        }
        if (G()) {
            X();
            ConcurrentHashMap<String, g> concurrentHashMap = h;
            if (!concurrentHashMap.isEmpty()) {
                return concurrentHashMap.containsKey(str + '.' + str2);
            }
        }
        return false;
    }

    public final boolean G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228829852")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("228829852", new Object[]{this})).booleanValue();
        }
        if (com.aliexpress.adc.utils.j.a.f()) {
            return true;
        }
        return c("enable_native_white_detect_v2", false);
    }

    public final boolean H(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761522308")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("761522308", new Object[]{this, application})).booleanValue();
        }
        kotlin.jvm.internal.i.f(application, "context");
        if (com.aliexpress.adc.utils.j.a.f()) {
            return true;
        }
        try {
            boolean z = application.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getBoolean("enable_native_white_detect_v2", false);
            com.aliexpress.adc.utils.d.a.g("enableNativeWhiteDetectLifeCycle = " + z);
            return z;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return false;
        }
    }

    public final boolean I(@NotNull String str) {
        AEApp aEApp;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026887824")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2026887824", new Object[]{this, str})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "-624455172") ? ((Boolean) iSurgeon2.surgeon$dispatch("-624455172", new Object[]{this, str})).booleanValue() : str.equals("MainActivity");
        ConcurrentHashMap<String, g> concurrentHashMap = h;
        if (!zBooleanValue) {
            if (G()) {
                X();
                if (!concurrentHashMap.isEmpty()) {
                    try {
                        Set<String> setKeySet = concurrentHashMap.keySet();
                        kotlin.jvm.internal.i.e(setKeySet, "nativeWhiteDetectPageConfig.keys");
                        ArrayList<String> arrayList = new ArrayList();
                        for (Object obj : setKeySet) {
                            String str2 = (String) obj;
                            kotlin.jvm.internal.i.e(str2, "it");
                            if (w.u(str2, ".", false)) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(s.m(arrayList));
                        for (String str3 : arrayList) {
                            kotlin.jvm.internal.i.e(str3, "it");
                            arrayList2.add((String) w.M(str3, new String[]{"."}, 0, 6).get(0));
                        }
                        if (!concurrentHashMap.containsKey(str)) {
                            return arrayList2.contains(str);
                        }
                        return true;
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                        return false;
                    }
                }
            }
            return false;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-771646156")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("-771646156", new Object[]{this, str})).booleanValue();
        }
        try {
            if (concurrentHashMap.isEmpty() && (aEApp = com.aidc.immortal.a.a) != null && (string = aEApp.getSharedPreferences("ae_enable_startup_optimize_sp", 0).getString("native_white_detect_page_configs", InitSecurityBridge.BLANK_STRING)) != null && string.length() != 0) {
                concurrentHashMap.clear();
                concurrentHashMap.putAll(d.c0(w.M(string, new String[]{","}, 0, 6)));
            }
            Set<String> setKeySet2 = concurrentHashMap.keySet();
            kotlin.jvm.internal.i.e(setKeySet2, "nativeWhiteDetectPageConfig.keys");
            ArrayList<String> arrayList3 = new ArrayList();
            for (Object obj2 : setKeySet2) {
                String str4 = (String) obj2;
                kotlin.jvm.internal.i.e(str4, "it");
                if (w.u(str4, ".", false)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(s.m(arrayList3));
            for (String str5 : arrayList3) {
                kotlin.jvm.internal.i.e(str5, "it");
                arrayList4.add((String) w.M(str5, new String[]{"."}, 0, 6).get(0));
            }
            if (concurrentHashMap.containsKey(str)) {
                return true;
            }
            return arrayList4.contains(str);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final boolean J() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1907807019") ? ((Boolean) iSurgeon.surgeon$dispatch("1907807019", new Object[]{this})).booleanValue() : c("enable_detect_repeat", true);
    }

    public final boolean K() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-216848299") ? ((Boolean) iSurgeon.surgeon$dispatch("-216848299", new Object[]{this})).booleanValue() : c("enable_report_chunk_render_end", true);
    }

    public final boolean L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2139014952") ? ((Boolean) iSurgeon.surgeon$dispatch("2139014952", new Object[]{this})).booleanValue() : c("enable_report_white_on_invisible", true);
    }

    public final boolean M() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231919128") ? ((Boolean) iSurgeon.surgeon$dispatch("-231919128", new Object[]{this})).booleanValue() : c("enable_upload_region_cookie", true);
    }

    public final boolean N() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "595827162") ? ((Boolean) iSurgeon.surgeon$dispatch("595827162", new Object[]{this})).booleanValue() : c("enable_report_detect_image", true);
    }

    public final int O() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1203994837") ? ((Integer) iSurgeon.surgeon$dispatch("-1203994837", new Object[]{this})).intValue() : e(75, "enable_report_detect_image_device_score");
    }

    @NotNull
    public final List<String> P() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-267242101") ? (List) iSurgeon.surgeon$dispatch("-267242101", new Object[]{this}) : j("enable_report_detect_image_for_page_ids", EmptyList.INSTANCE);
    }

    public final int Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100108120") ? ((Integer) iSurgeon.surgeon$dispatch("-2100108120", new Object[]{this})).intValue() : e(80, "report_detect_image_quality");
    }

    public final boolean R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "467487816")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("467487816", new Object[]{this})).booleanValue();
        }
        return U().getInt(com.aliexpress.adc.utils.i.c(), 0) >= e(3, "report_detect_image_limit_per_day");
    }

    public final int S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-817729385") ? ((Integer) iSurgeon.surgeon$dispatch("-817729385", new Object[]{this})).intValue() : e(6000, "detect_delay_time");
    }

    public final int T() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1702208894") ? ((Integer) iSurgeon.surgeon$dispatch("-1702208894", new Object[]{this})).intValue() : e(6, "error_list_size");
    }

    public final ab0.a U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1287442966") ? (ab0.a) iSurgeon.surgeon$dispatch("-1287442966", new Object[]{this}) : (ab0.a) e.getValue();
    }

    @Nullable
    public final g V(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328342393")) {
            return (g) iSurgeon.surgeon$dispatch("-328342393", new Object[]{this, str});
        }
        kotlin.jvm.internal.i.f(str, "pageClass");
        return h.get(str);
    }

    public final Map<String, g> W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036781669")) {
            return (Map) iSurgeon.surgeon$dispatch("2036781669", new Object[]{this});
        }
        List<String> listJ = j("native_white_detect_page_configs", EmptyList.INSTANCE);
        return listJ.isEmpty() ? i0.e() : c0(listJ);
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774986002")) {
            iSurgeon.surgeon$dispatch("-774986002", new Object[]{this});
        } else if (i.compareAndSet(false, true)) {
            ConcurrentHashMap<String, g> concurrentHashMap = h;
            if (concurrentHashMap.isEmpty()) {
                concurrentHashMap.putAll(W());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0067 A[RETURN] */
    public final boolean Y(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225501781")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("225501781", new Object[]{this, Integer.valueOf(i2)})).booleanValue();
        }
        for (Object obj : j("fatal_error_code_array", r.g(new String[]{String.valueOf(ErrorCode.ERROR_JS_RUNTIME_ERROR.getCode()), String.valueOf(ErrorCode.ERROR_JS_RUNTIME_LIST_EMPTY.getCode())}))) {
            if (kotlin.jvm.internal.i.a((String) obj, String.valueOf(i2))) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final float Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "877169706") ? ((Float) iSurgeon.surgeon$dispatch("877169706", new Object[]{this})).floatValue() : d("detect_bottom_element_valid_threshold", CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }

    public final float a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-616732766") ? ((Float) iSurgeon.surgeon$dispatch("-616732766", new Object[]{this})).floatValue() : d("detect_top_element_valid_threshold", 0.1f);
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240861215")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("240861215", new Object[]{this})).booleanValue();
        }
        return e(2, "detect_valid_report_white") == 1;
    }

    public final Map<String, g> c0(List<String> list) {
        Integer numH;
        Integer numH2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514889435")) {
            return (Map) iSurgeon.surgeon$dispatch("1514889435", new Object[]{this, list});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (String str : list) {
                if (str.length() > 0) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Iterator it = w.M(str, new String[]{"&"}, 0, 6).iterator();
                    while (it.hasNext()) {
                        List listM = w.M((String) it.next(), new String[]{"="}, 2, 2);
                        if (listM.size() == 2) {
                            linkedHashMap2.put(w.X((String) listM.get(0)).toString(), w.X((String) listM.get(1)).toString());
                        }
                    }
                    String str2 = (String) linkedHashMap2.get("className");
                    String str3 = InitSecurityBridge.BLANK_STRING;
                    if (str2 == null) {
                        str2 = InitSecurityBridge.BLANK_STRING;
                    }
                    String str4 = (String) linkedHashMap2.get("alias");
                    if (str4 != null) {
                        str3 = str4;
                    }
                    if (str2.length() > 0 && str3.length() > 0) {
                        String str5 = (String) linkedHashMap2.get("topContentRatioThreshold");
                        int iIntValue = (str5 == null || (numH2 = kotlin.text.s.h(str5)) == null) ? 0 : numH2.intValue();
                        String str6 = (String) linkedHashMap2.get("bottomContentRatioThreshold");
                        linkedHashMap.put(str2, new g(str2, str3, iIntValue, (str6 == null || (numH = kotlin.text.s.h(str6)) == null) ? 0 : numH.intValue()));
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
            return linkedHashMap;
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
            return linkedHashMap;
        }
    }

    public final void d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-888466360")) {
            iSurgeon.surgeon$dispatch("-888466360", new Object[]{this});
        } else {
            String strC = com.aliexpress.adc.utils.i.c();
            U().putInt(strC, U().getInt(strC, 0) + 1);
        }
    }

    public final int e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1877354701") ? ((Integer) iSurgeon.surgeon$dispatch("1877354701", new Object[]{this})).intValue() : e(6000, "stay_time_threshold");
    }

    public final float f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1060514483") ? ((Float) iSurgeon.surgeon$dispatch("1060514483", new Object[]{this})).floatValue() : d("top_content_ratio_threshold", 0.05f);
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1299878695") ? (String) iSurgeon.surgeon$dispatch("-1299878695", new Object[]{this}) : "ae_white_screen_config";
    }

    public final float g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1260592586") ? ((Float) iSurgeon.surgeon$dispatch("-1260592586", new Object[]{this})).floatValue() : d("top_element_ratio_threshold", 0.1f);
    }

    @NotNull
    public final List<String> h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1300926746") ? (List) iSurgeon.surgeon$dispatch("-1300926746", new Object[]{this}) : j("white_detect_perf_keys", EmptyList.INSTANCE);
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    public final void n(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608596626")) {
            iSurgeon.surgeon$dispatch("-608596626", new Object[]{this, map});
        } else {
            kotlin.jvm.internal.i.f(map, AHEWrapperView.DATA);
            TaskUtil.h(new com.alibaba.aliexpresshd.home.ui.w(map, 1), "WhiteDetectConfig update");
        }
    }

    public final float r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1921734547") ? ((Float) iSurgeon.surgeon$dispatch("1921734547", new Object[]{this})).floatValue() : d("bottom_content_ratio_threshold", 0.05f);
    }

    public final float s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-399372522") ? ((Float) iSurgeon.surgeon$dispatch("-399372522", new Object[]{this})).floatValue() : d("bottom_element_ratio_threshold", 0.1f);
    }

    public final float t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1466101696") ? ((Float) iSurgeon.surgeon$dispatch("-1466101696", new Object[]{this})).floatValue() : d("detect_bottom_content_valid_threshold", CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }

    public final float u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2113639114")) {
            return ((Float) iSurgeon.surgeon$dispatch("2113639114", new Object[]{this})).floatValue();
        }
        return (!N() || m.a.b() < O()) ? d("cv_detect_scale", 0.05f) : d("cv_detect_scale_upload", 0.1f);
    }

    public final float v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-708359348") ? ((Float) iSurgeon.surgeon$dispatch("-708359348", new Object[]{this})).floatValue() : d("detect_top_content_valid_threshold", 0.05f);
    }

    public final float w() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1606385630") ? ((Float) iSurgeon.surgeon$dispatch("-1606385630", new Object[]{this})).floatValue() : d("upload_bottom_content_valid_threshold", 0.1f);
    }

    public final float x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2028816726") ? ((Float) iSurgeon.surgeon$dispatch("-2028816726", new Object[]{this})).floatValue() : d("upload_top_content_valid_threshold", 0.1f);
    }

    @NotNull
    public final List<String> y() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-665199829") ? (List) iSurgeon.surgeon$dispatch("-665199829", new Object[]{this}) : j("detect_top_valid_page_white_list", EmptyList.INSTANCE);
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422649304")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1422649304", new Object[]{this})).booleanValue();
        }
        return e(2, "detect_valid_report_white") == 2;
    }
}
