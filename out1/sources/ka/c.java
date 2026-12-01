package ka;

import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.utils.service.ISearchServiceV3;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.service.utils.x;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.Map;
import ke.f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;
import xa.d;
import xa.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f14400a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f14401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static String f14402c;

    @JvmStatic
    @NotNull
    public static final Map<String, String> b() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175018976")) {
            return (Map) iSurgeon.surgeon$dispatch("-1175018976", new Object[0]);
        }
        HashMap map = new HashMap();
        String strA = e.a();
        i.e(strA, "getSVersion()");
        map.put("sversion", strA);
        map.put("supportJarvis", String.valueOf(d.d()));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "40846619")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("40846619", new Object[]{f14400a})).booleanValue();
        } else if ((!x.a("en_RU", tg0.i.e().getAppLanguage()) && !x.a("ru_RU", tg0.i.e().getAppLanguage())) || !x.a(tg0.e.q().g(), "RU")) {
            zBooleanValue = false;
        }
        map.put("plusFlag", String.valueOf(zBooleanValue));
        map.put("supportMuise", "true");
        return map;
    }

    @JvmStatic
    @NotNull
    public static final String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1466712958")) {
            return (String) iSurgeon.surgeon$dispatch("-1466712958", new Object[0]);
        }
        City cityA = tg0.b.c().a();
        if (cityA == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        String str = cityA.code;
        i.e(str, "city.code");
        return str;
    }

    @JvmStatic
    @NotNull
    public static final String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2033554217")) {
            return (String) iSurgeon.surgeon$dispatch("2033554217", new Object[0]);
        }
        String str = f14402c;
        if (str != null) {
            return str;
        }
        try {
            du.b bVarA = du.c.b.a();
            if (bVarA == null) {
                return SplashScreen.track.spmD;
            }
            String strC = ne.a.c(com.aidc.immortal.a.f6247a);
            if (strC == null) {
                strC = CodeInputView.EMPTY_TEXT;
            }
            f14402c = String.valueOf(bVarA.getHyperspaceBucketIdForPercentageMode(strC, "ae_edge_compute_layer", q.NOT_INSTALL_FAILED));
            if (TextUtils.isEmpty(strC)) {
                return SplashScreen.track.spmD;
            }
            String str2 = f14402c;
            i.c(str2);
            return str2;
        } catch (Exception unused) {
            return SplashScreen.track.spmD;
        }
    }

    @JvmStatic
    @Nullable
    public static final String h(@Nullable f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980587508")) {
            return (String) iSurgeon.surgeon$dispatch("-1980587508", new Object[]{fVar});
        }
        if (fVar == null) {
            return null;
        }
        try {
            return UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(fVar.getHostActivity());
        } catch (Exception e10) {
            ph.e.h("RcmdTrack", e10, new Object[0]);
            return null;
        }
    }

    public final boolean a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001374774")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2001374774", new Object[]{this, str})).booleanValue();
        }
        if (str == null) {
            return false;
        }
        return str.equals("appJustForYouNew");
    }

    public final float c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1595330448")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1595330448", new Object[]{this})).floatValue();
        }
        try {
            JSONObject bottomComplianceParams = ((ISearchServiceV3) com.alibaba.droid.ripper.c.getServiceInstance(ISearchServiceV3.class)).getBottomComplianceParams();
            if ((bottomComplianceParams != null ? bottomComplianceParams.getString("cardHeightRatio") : null) == null) {
                return 1.41f;
            }
            String string = bottomComplianceParams.getString("cardHeightRatio");
            i.e(string, "complianceParams.getString(\"cardHeightRatio\")");
            return Float.parseFloat(string);
        } catch (Exception unused) {
            return 1.41f;
        }
    }

    public final boolean e(@Nullable ia.c cVar) {
        ia.d dVarO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-52870660")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-52870660", new Object[]{this, cVar})).booleanValue();
        }
        JSONObject jSONObjectC = (cVar == null || (dVarO = cVar.o()) == null) ? null : dVarO.c();
        JSONObject jSONObject = jSONObjectC != null ? jSONObjectC.getJSONObject("edgeConfig") : null;
        Boolean bool = jSONObject != null ? jSONObject.getBoolean("enable_request_cache") : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355910759")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-355910759", new Object[]{this})).intValue();
        }
        if (f14401b == 0) {
            f14401b = ib0.a.c().f("search_sp_preference_page_size", 20);
        }
        int i10 = f14401b;
        if (i10 < 20) {
            return 20;
        }
        return i10;
    }

    public final boolean i(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-367379423")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-367379423", new Object[]{this, str})).booleanValue();
        }
        return "KR".equals(tg0.e.q().g()) && str != null && str.equals("appJustForYouNew");
    }

    public final void j(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1247721381")) {
            iSurgeon.surgeon$dispatch("-1247721381", new Object[]{this, str});
            return;
        }
        if (str == null) {
            return;
        }
        try {
            int i10 = Integer.parseInt(str);
            if (i10 < 20 || f14401b == i10) {
                return;
            }
            f14401b = i10;
            ib0.a.c().w("search_sp_preference_page_size", i10);
        } catch (Exception unused) {
        }
    }
}
