package com.aliexpress.adc.config;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.adc.prefetch.html.j;
import com.aliexpress.adc.sdk.network.NetWorkStatus;
import com.aliexpress.adc.utils.m;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nSnapshotConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotConfig.kt\ncom/aliexpress/adc/config/SnapshotConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,459:1\n1#2:460\n1855#3,2:461\n*S KotlinDebug\n*F\n+ 1 SnapshotConfig.kt\ncom/aliexpress/adc/config/SnapshotConfig\n*L\n391#1:461,2\n*E\n"})
public final class e extends BaseOrangeConfig {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final e d = new e();

    @NotNull
    public static final List<String> e = r.g(new String[]{"300000512", "300000444", "300001505", "300002660", "300003448"});

    @Nullable
    public static Boolean f;

    @JvmStatic
    public static final boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917001259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-917001259", new Object[0])).booleanValue();
        }
        if (f == null) {
            f = Boolean.valueOf(d.c("enable_load_opt_v2", false));
        }
        return i.a(f, Boolean.TRUE);
    }

    public final boolean A(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1000000772")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1000000772", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        er.a aVar = er.a.a;
        if (aVar.z(uri)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1493298635")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("1493298635", new Object[]{this, uri})).booleanValue();
            }
            if (t()) {
                String string = uri.toString();
                i.e(string, "uri.toString()");
                if (!q(string)) {
                    String string2 = uri.toString();
                    i.e(string2, "uri.toString()");
                    if (er.a.O(string2)) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (!aVar.P(uri)) {
            return false;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "591766543")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("591766543", new Object[]{this, uri})).booleanValue();
        }
        if (c("enable_bottom_tab_cdn_html_prefetch", false) && m.a.b() <= e(55, "bottom_tab_cdn_html_prefetch_device_score")) {
            String string3 = uri.toString();
            i.e(string3, "uri.toString()");
            if (!q(string3) && er.a.O(string3)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<String> B() {
        Object obj;
        String lowerCase;
        e eVar = d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1739495446")) {
            return (List) iSurgeon.surgeon$dispatch("1739495446", new Object[]{this});
        }
        try {
            String strH = eVar.h("cdn_html_prefetch_url_config_v2", InitSecurityBridge.BLANK_STRING);
            if (strH.length() > 0) {
                String strG = tg0.e.q().g();
                if (strG != null) {
                    Locale locale = Locale.ROOT;
                    i.e(locale, "ROOT");
                    lowerCase = strG.toLowerCase(locale);
                    i.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase != null && lowerCase.length() != 0) {
                    JSONObject object = JSON.parseObject(strH);
                    Set<String> setKeySet = object.keySet();
                    i.e(setKeySet, "regionUrlObj.keys");
                    for (String str : setKeySet) {
                        if (!i.a(str, ManifestProperty.FetchType.DEFAULT)) {
                            i.e(str, "it");
                            if (w.u(str, lowerCase, false)) {
                                return eVar.E(object, str);
                            }
                        }
                    }
                    return eVar.E(object, ManifestProperty.FetchType.DEFAULT);
                }
            }
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.adc.utils.d.e("getConfigPrefetchUrlList error : " + th2);
        }
        return EmptyList.INSTANCE;
    }

    @NotNull
    public final List<String> C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1210304407")) {
            return (List) iSurgeon.surgeon$dispatch("-1210304407", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        try {
            String strH = d.d.h("prerender_activity_id", "300003448");
            if (strH.length() > 0) {
                arrayList.add(strH);
            }
            Result.constructor-impl(Boolean.valueOf(arrayList.addAll(d.j("cdn_html_prefetch_white_activity", e))));
            return arrayList;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return arrayList;
        }
    }

    @NotNull
    public final List<String> D() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1413696632") ? (List) iSurgeon.surgeon$dispatch("-1413696632", new Object[]{this}) : e;
    }

    public final List<String> E(JSONObject jSONObject, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255291269")) {
            return (List) iSurgeon.surgeon$dispatch("255291269", new Object[]{this, jSONObject, str});
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2 != null) {
                Integer integer = jSONObject2.getInteger("device_score");
                Integer integer2 = jSONObject2.getInteger("start_time");
                int iIntValue = integer2 == null ? 0 : integer2.intValue();
                Integer integer3 = jSONObject2.getInteger("end_time");
                long jCurrentTimeMillis = System.currentTimeMillis() / ((long) SecExceptionCode.SEC_ERROR_ATLAS_ENC);
                if (jCurrentTimeMillis > iIntValue) {
                    if (jCurrentTimeMillis < (integer3 != null ? Long.valueOf(integer3.intValue()) : null).longValue()) {
                        int iB = m.a.b();
                        i.e(integer, "deviceScore");
                        if (iB <= integer.intValue()) {
                            String string = jSONObject2.getString("url_list");
                            if (string == null) {
                                string = InitSecurityBridge.BLANK_STRING;
                            }
                            return w.M(string, new String[]{","}, 0, 6);
                        }
                    }
                }
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        return EmptyList.INSTANCE;
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    @NotNull
    public final String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "581172840") ? (String) iSurgeon.surgeon$dispatch("581172840", new Object[]{this}) : "adc_snapshot_config";
    }

    @Override // com.aliexpress.adc.config.BaseOrangeConfig
    public final void n(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1869426111")) {
            iSurgeon.surgeon$dispatch("1869426111", new Object[]{this, map});
        } else {
            i.f(map, AHEWrapperView.DATA);
            j.a.m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    public final boolean q(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-93456611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-93456611", new Object[]{this, str})).booleanValue();
        }
        try {
            for (Object obj : d.j("tab_cdn_html_prefetch_black_page_list", EmptyList.INSTANCE)) {
                if (w.u(str, (String) obj, false)) {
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
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1439647420") ? ((Boolean) iSurgeon.surgeon$dispatch("1439647420", new Object[]{this})).booleanValue() : c("enable_csr_snapshot", false);
    }

    public final boolean s(@NotNull Uri uri) {
        String strJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-820753810")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-820753810", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (r()) {
            er.a aVar = er.a.a;
            if (!aVar.c(uri)) {
                List<String> listJ = j("csr_snapshot_white_list", EmptyList.INSTANCE);
                if (!listJ.isEmpty() && (strJ = aVar.j(uri)) != null) {
                    return listJ.contains(strJ);
                }
            }
        }
        return false;
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120783833")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1120783833", new Object[]{this})).booleanValue();
        }
        if (z()) {
            return c("enable_embed_tab_cdn_html_prefetch", false);
        }
        return false;
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457713076")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1457713076", new Object[]{this})).booleanValue();
        }
        return c("enable_ssr_snapshot_tab_scene", true) && m.a.b() <= e(100, "ssr_snapshot_tab_scene_score");
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01bc  */
    public final boolean w(@NotNull Uri uri) {
        boolean zBooleanValue;
        Object next;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794256437")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-794256437", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (z()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1082713656");
            m mVar = m.a;
            e eVar = d;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1082713656", new Object[]{this, uri})).booleanValue();
            } else {
                try {
                    if (!w.u(d.d.h("prerender_activity_id", "300003448"), er.a.g(uri), false) || !eVar.c("enable_sale_page_html_prefetch", true)) {
                        int iE = eVar.e(-1, "cdn_html_prefetch_score_" + er.a.m(uri));
                        if (iE == -1) {
                            int iE2 = eVar.e(-1, "cdn_html_prefetch_score_" + er.a.g(uri));
                            if (iE2 == -1) {
                                Result.constructor-impl(l.a);
                            } else if (mVar.b() <= iE2) {
                            }
                            zBooleanValue = false;
                        } else if (mVar.b() > iE) {
                            zBooleanValue = false;
                        }
                    }
                    zBooleanValue = true;
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
            if (!zBooleanValue) {
                er.a aVar = er.a.a;
                if (aVar.z(uri) || aVar.P(uri)) {
                    return A(uri);
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1896825146")) {
                    zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1896825146", new Object[]{this, uri})).booleanValue();
                } else {
                    String string = uri.toString();
                    i.e(string, "uri.toString()");
                    Iterator<T> it = j("cdn_html_prefetch_white_activity", e).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!w.u(string, (String) next, false));
                    if (next == null) {
                        zBooleanValue2 = false;
                    } else {
                        if (mVar.b() > e(100, "cdn_html_prefetch_device_score")) {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "301215125")) {
                                zBooleanValue3 = ((Boolean) iSurgeon4.surgeon$dispatch("301215125", new Object[]{this})).booleanValue();
                            } else {
                                try {
                                    String strH = eVar.h("cdn_html_prefetch_extra_region", InitSecurityBridge.BLANK_STRING);
                                    if (TextUtils.isEmpty(strH)) {
                                        zBooleanValue3 = false;
                                    } else {
                                        String strG = tg0.e.q().g();
                                        i.e(strG, "region");
                                        if (w.u(strH, strG, false)) {
                                            if (mVar.b() <= eVar.e(65, "cdn_html_prefetch_extra_device_score")) {
                                                zBooleanValue3 = true;
                                            } else {
                                                Result.constructor-impl(l.a);
                                            }
                                        }
                                        zBooleanValue3 = false;
                                    }
                                } catch (Throwable th2) {
                                    Result.constructor-impl(g.a(th2));
                                }
                            }
                            if (!zBooleanValue3) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (!(InstrumentAPI.support(iSurgeon5, "-306175159") ? ((Boolean) iSurgeon5.surgeon$dispatch("-306175159", new Object[]{this})).booleanValue() : c("enable_amdc_bad_net_snapshot", true)) || !NetWorkStatus.a.h()) {
                                    zBooleanValue2 = false;
                                }
                            }
                        }
                        zBooleanValue2 = true;
                    }
                }
                if (zBooleanValue2) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "273611916") ? ((Boolean) iSurgeon.surgeon$dispatch("273611916", new Object[]{this})).booleanValue() : c("enable_ssr_snapshot", true);
    }

    public final boolean y(@NotNull Uri uri) {
        Object next;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1897703550")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1897703550", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        if (x()) {
            if (!kq.a.a.a()) {
                er.a aVar = er.a.a;
                if (!aVar.d(uri)) {
                    String string = uri.toString();
                    i.e(string, "uri.toString()");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1488497067")) {
                        zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1488497067", new Object[]{this, string})).booleanValue();
                    } else {
                        try {
                            Iterator<T> it = d.j("ssr_snapshot_black_page", EmptyList.INSTANCE).iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!w.u(string, (String) next, false));
                            zBooleanValue = next != null;
                        } catch (Throwable th) {
                            Result.constructor-impl(g.a(th));
                        }
                    }
                    if (!zBooleanValue) {
                        if (aVar.z(uri) || aVar.P(uri)) {
                            return u();
                        }
                        if (c("enable_ssr_snapshot_all_page", true)) {
                            if (er.a.m(uri).length() > 0) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-585653131") ? ((Boolean) iSurgeon.surgeon$dispatch("-585653131", new Object[]{this})).booleanValue() : c("enable_cdn_html_prefetch", true);
    }
}
