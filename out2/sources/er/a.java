package er;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.SnapshotApi;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.modle.AdcContainerType;
import com.aliexpress.adc.ssr.StreamingSsrConfig;
import com.aliexpress.adc.utils.j;
import com.aliexpress.adc.utils.x;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.q;
import kotlin.g;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nADCConstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ADCConstant.kt\ncom/aliexpress/adc/router/process/ADCConstant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,656:1\n1#2:657\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @JvmStatic
    public static final boolean B(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1876744540")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1876744540", new Object[]{uri})).booleanValue();
        }
        try {
            return i.a(uri.getQueryParameter("forceBottom"), "1");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    @JvmStatic
    public static final boolean D(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795270752")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-795270752", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        return i.a(uri.getQueryParameter("adc_mock_hash_tag"), "true");
    }

    @JvmStatic
    public static final boolean E(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523471289")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1523471289", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        try {
            if (!x.a(uri, "disableNav") && !x.a(uri, "_fullscreenMode") && (!AdcConfigManager.a.e("enable_immersive_hide_navbar", true) || !x.a(uri, "_immersiveMode"))) {
                Result.constructor-impl(l.a);
                return false;
            }
            return true;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    @JvmStatic
    public static final boolean F(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "751946079") ? ((Boolean) iSurgeon.surgeon$dispatch("751946079", new Object[]{str})).booleanValue() : w.u(str, "wh_offline=true", false);
    }

    @JvmStatic
    public static final boolean G(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-327959438")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-327959438", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        try {
            return i.a(uri.getQueryParameter("adc_popup"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    @JvmStatic
    public static final boolean J(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1791128704")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1791128704", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        return i.a(uri.getQueryParameter("resistant"), "true");
    }

    @JvmStatic
    public static final boolean M(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-54074638")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-54074638", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        return i.a(uri.getQueryParameter(SnapshotApi.NAME), "true");
    }

    @JvmStatic
    public static final boolean O(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064934583")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2064934583", new Object[]{str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return StreamingSsrConfig.a.c(str);
    }

    @JvmStatic
    public static final boolean R(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514021164")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1514021164", new Object[]{uri})).booleanValue();
        }
        i.f(uri, "uri");
        return i.a(uri.getQueryParameter("noUC"), "true");
    }

    @JvmStatic
    public static final boolean S(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1585322509") ? ((Boolean) iSurgeon.surgeon$dispatch("1585322509", new Object[]{str})).booleanValue() : w.u(str, "noUC", false);
    }

    @JvmStatic
    public static final boolean T(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1601480994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1601480994", new Object[]{uri})).booleanValue();
        }
        return uri != null && uri.isHierarchical();
    }

    @JvmStatic
    public static final boolean a(@Nullable Uri uri) {
        String queryParameter;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1472413081")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1472413081", new Object[]{uri})).booleanValue();
        }
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter("debugPerfLog");
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
        } else {
            queryParameter = null;
        }
        obj = Result.constructor-impl(Boolean.valueOf(i.a(queryParameter, "true")));
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    @JvmStatic
    @NotNull
    public static final String g(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309820732")) {
            return (String) iSurgeon.surgeon$dispatch("1309820732", new Object[]{uri});
        }
        i.f(uri, "uri");
        try {
            List listM = w.M(m(uri), new String[]{"/"}, 0, 6);
            return listM.size() > 1 ? (String) listM.get(0) : InitSecurityBridge.BLANK_STRING;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    @JvmStatic
    @NotNull
    public static final String i(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-607598117")) {
            return (String) iSurgeon.surgeon$dispatch("-607598117", new Object[]{uri});
        }
        return (a.z(uri) ? AdcContainerType.EMBEDDED : AdcContainerType.GENERIC).toString();
    }

    @JvmStatic
    public static final int l(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1855499212")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1855499212", new Object[]{str})).intValue();
        }
        return 0;
    }

    @JvmStatic
    @NotNull
    public static final String m(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506036804")) {
            return (String) iSurgeon.surgeon$dispatch("-1506036804", new Object[]{uri});
        }
        i.f(uri, "uri");
        String queryParameter = uri.getQueryParameter("wh_pid");
        return queryParameter == null ? InitSecurityBridge.BLANK_STRING : queryParameter;
    }

    @JvmStatic
    public static final int n(@NotNull Uri uri) {
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408891935")) {
            return ((Integer) iSurgeon.surgeon$dispatch("408891935", new Object[]{uri})).intValue();
        }
        i.f(uri, "uri");
        a aVar = a;
        try {
            if (!aVar.z(uri) && !G(uri)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-902524961")) {
                    zA = ((Boolean) iSurgeon2.surgeon$dispatch("-902524961", new Object[]{aVar, uri})).booleanValue();
                } else {
                    try {
                        zA = i.a(uri.getQueryParameter("adc_disable_safe_area"), "true");
                    } catch (Throwable th) {
                        Result.constructor-impl(g.a(th));
                        zA = false;
                    }
                }
                if (!zA) {
                    if (aVar.C(uri)) {
                        return com.aliexpress.adc.utils.i.o(com.aliexpress.adc.utils.i.j());
                    }
                    Result.constructor-impl(l.a);
                    return 39;
                }
            }
            return 0;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return 39;
        }
    }

    @JvmStatic
    public static final int o(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686055288")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1686055288", new Object[]{str})).intValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            return n(x.b(str));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return 39;
        }
    }

    @JvmStatic
    public static final boolean q(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938301450")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-938301450", new Object[]{uri})).booleanValue();
        }
        if (!T(uri) || AdcConfigManager.a.e("disable_adc", false)) {
            return false;
        }
        if (!"true".equals(uri != null ? uri.getQueryParameter("pha") : null)) {
            if (!"true".equals(uri != null ? uri.getQueryParameter("adc") : null) && !j.a.j(uri)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean r(@Nullable String str) {
        Object obj;
        Object next;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813562493")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1813562493", new Object[]{str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Iterator<T> it = AdcConfigManager.a.j("network_404_page_list", q.b("www.aliexpress.com/p/error/404.html")).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!w.u(str, (String) next, false));
            obj = Result.constructor-impl((String) next);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (Result.isFailure-impl(obj) ? null : obj) != null;
    }

    @JvmStatic
    public static final boolean t(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422570149")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1422570149", new Object[]{str})).booleanValue();
        }
        return (str == null || TextUtils.isEmpty(Uri.parse(str).getQueryParameter("wh_pid"))) ? false : true;
    }

    public final boolean A(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1135148459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1135148459", new Object[]{this, str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        try {
            a aVar = a;
            Uri uri = Uri.parse(str);
            i.e(uri, "parse(url)");
            return aVar.z(uri);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean C(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1993016085")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1993016085", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        return x.a(uri, "_immersiveMode");
    }

    public final boolean H(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972758409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1972758409", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_strategy"), "prerender");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean I(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769671259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1769671259", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        return w.u(str, "www.aliexpress.com/gcp", false);
    }

    public final boolean K(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-419901133")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-419901133", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        return i.a(j(uri), "ssr");
    }

    public final boolean L(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1763273446")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1763273446", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        try {
            return i.a(a.j(Uri.parse(str)), "ssr");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean N(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380774149")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("380774149", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_strategy"), SnapshotApi.NAME);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean P(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1376169516")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1376169516", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_scenetype"), "tabbar");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean Q(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212312854")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-212312854", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        try {
            return a.P(Uri.parse(str));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean b(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "585312259")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("585312259", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return !TextUtils.isEmpty(uri.getQueryParameter("adc_strategy"));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean c(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "309535962")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("309535962", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_disable_csr_snapshot"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean d(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220157976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("220157976", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_disable_snapshot"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean e(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1533677846")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1533677846", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("_forceUseSystemWebView"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2100287645") ? ((Boolean) iSurgeon.surgeon$dispatch("-2100287645", new Object[]{this, str})).booleanValue() : w.u(str, "_forceUseSystemWebView=true", false);
    }

    @NotNull
    public final String h(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1505724712")) {
            return (String) iSurgeon.surgeon$dispatch("-1505724712", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        try {
            String queryParameter = uri.getQueryParameter("adc_biz");
            return queryParameter == null ? InitSecurityBridge.BLANK_STRING : queryParameter;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    @Nullable
    public final String j(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1262810790")) {
            return (String) iSurgeon.surgeon$dispatch("1262810790", new Object[]{this, uri});
        }
        if (uri != null) {
            try {
                if (uri.getQueryParameter("pha_manifest") != null) {
                    return uri.getQueryParameter("pha_manifest");
                }
                if (uri.getQueryParameter("adc_manifest") != null) {
                    return uri.getQueryParameter("adc_manifest");
                }
                Result.constructor-impl(l.a);
                return null;
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
        return null;
    }

    @Nullable
    public final String k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1341269321")) {
            return (String) iSurgeon.surgeon$dispatch("1341269321", new Object[]{this, str});
        }
        if (str == null) {
            return null;
        }
        try {
            return a.j(Uri.parse(str));
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return null;
        }
    }

    @NotNull
    public final String p(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "91879984")) {
            return (String) iSurgeon.surgeon$dispatch("91879984", new Object[]{this, uri});
        }
        i.f(uri, "uri");
        try {
            String queryParameter = uri.getQueryParameter("adc_scenetype");
            return queryParameter == null ? InitSecurityBridge.BLANK_STRING : queryParameter;
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final boolean s(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1544090870")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1544090870", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        try {
            return i.a(Uri.parse(str).getQueryParameter("wh_html"), "csr");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean u(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389126923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("389126923", new Object[]{this, str})).booleanValue();
        }
        i.f(str, DialogData.ActionBtn.ACTION_URL);
        return w.u(str, "adc_strategy=cdn", false);
    }

    public final boolean v(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1300498391")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1300498391", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_strategy"), "csr_snapshot");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean w(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738916158")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-738916158", new Object[]{this, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return w.u(str, "adc_strategy=csr_snapshot", false);
    }

    public final boolean x(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638054154")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("638054154", new Object[]{this, str})).booleanValue();
        }
        if (!j.a.f() || str == null || str.length() == 0) {
            return false;
        }
        return w.u(str, "guan_socket", false);
    }

    public final boolean y(@Nullable Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "362135380")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("362135380", new Object[]{this, uri})).booleanValue();
        }
        if (uri == null) {
            return false;
        }
        try {
            return i.a(uri.getQueryParameter("adc_direct_ssr"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }

    public final boolean z(@NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792211297")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("792211297", new Object[]{this, uri})).booleanValue();
        }
        i.f(uri, "uri");
        try {
            return i.a(uri.getQueryParameter("adc_scenetype"), "embed") || i.a(uri.getQueryParameter("embed"), "true");
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
            return false;
        }
    }
}
