package m4;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.ahe.android.hybridengine.AHEOptimizeConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.j;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEGroupSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHEImageSpanWidgetNode;
import com.ahe.android.hybridengine.widget.richtext.AHETextSpanWidgetNode;
import com.ahe.android.preview.AHETemplatePreviewActivity;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import u5.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f14638a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f14639b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f14640c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f14641d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f14642e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f14643f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f14644g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f14645h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static double f14646i = 1.0d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static SharedPreferences f14647j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static HashSet f14648k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Boolean f14649l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static HashMap f14650m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f14651n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static HashMap f14652o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f14653p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f14654q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f14655r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Boolean f14656s;

    /* JADX INFO: renamed from: m4.a$a, reason: collision with other inner class name */
    public class C0157a implements m4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m4.b f14657a;

        public C0157a(m4.b bVar) {
            this.f14657a = bVar;
        }

        @Override // m4.c
        public final void onConfigUpdate(String str, Map<String, String> map) {
            m4.b bVar = this.f14657a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1080158635")) {
                iSurgeon.surgeon$dispatch("1080158635", new Object[]{this, str, map});
                return;
            }
            if ("ahe_config_common_android".equals(str)) {
                try {
                    Boolean.parseBoolean(bVar.getConfig(str, "group_snapshot_switch", "false").trim());
                    a.f14639b = Boolean.parseBoolean(bVar.getConfig(str, "enable_expand_diff", "true").trim());
                    a.f14640c = Boolean.parseBoolean(bVar.getConfig(str, "enable_release_thread_pool", "true").trim());
                    a.f14642e = Boolean.parseBoolean(bVar.getConfig(str, "enable_color_error_report", "false").trim());
                    a.f14638a = Boolean.parseBoolean(bVar.getConfig(str, "enable_open_weak_engine", "true").trim());
                    a.f14643f = Boolean.parseBoolean(bVar.getConfig(str, "enable_track_native_render", "true").trim());
                    a.f14641d = Boolean.parseBoolean(bVar.getConfig(str, "enable_force_layout", "false").trim());
                    a.f14653p = Boolean.parseBoolean(bVar.getConfig(str, "enable_fix_batch_gc", "false").trim());
                    a.f14654q = Boolean.parseBoolean(bVar.getConfig(str, "enable_batch_fetch_load_only", "true").trim());
                    a.f14655r = Boolean.parseBoolean(bVar.getConfig(str, "enable_perform_sample_ahead", "true").trim());
                    a.a(bVar.getConfig(str, "enable_optimize_pipeline", "true").trim());
                } catch (Throwable th2) {
                    b5.a.e("AHEConfigCenter:registerConfigListener", th2, new String[0]);
                }
            }
        }
    }

    public class b implements m4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m4.b f14658a;

        public b(m4.b bVar) {
            this.f14658a = bVar;
        }

        @Override // m4.c
        public final void onConfigUpdate(String str, Map<String, String> map) {
            m4.b bVar = this.f14658a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-845374676")) {
                iSurgeon.surgeon$dispatch("-845374676", new Object[]{this, str, map});
                return;
            }
            if ("ahe_expand_diff".equals(str)) {
                try {
                    String config = bVar.getConfig(str, "expand_diff_template_list", null);
                    if (config != null && a.k() != null) {
                        a.k().edit().putString("expand_diff_template_list", config).apply();
                    }
                    a.f14651n = Boolean.parseBoolean(bVar.getConfig(str, "enable_talk_back_optimize", "false").trim());
                    String config2 = bVar.getConfig(str, "node_cache_white_list", null);
                    if (config2 == null || a.k() == null) {
                        return;
                    }
                    a.k().edit().putString("node_cache_white_list", config2).apply();
                } catch (Throwable th2) {
                    b5.a.e("AHEConfigCenter:registerConfigListener", th2, new String[0]);
                }
            }
        }
    }

    public class c implements m4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m4.b f14659a;

        public c(m4.b bVar) {
            this.f14659a = bVar;
        }

        @Override // m4.c
        public final void onConfigUpdate(String str, Map<String, String> map) {
            m4.b bVar = this.f14659a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1524059309")) {
                iSurgeon.surgeon$dispatch("1524059309", new Object[]{this, str, map});
                return;
            }
            try {
                String config = bVar.getConfig(str, "ahe_convert_host_set", "{\"https://g.alicdn.com\":\"https://assets.aliexpress-media.com/g\"}");
                if (config != null && a.k() != null) {
                    a.k().edit().putString("ahe_convert_host_set", config).apply();
                }
                a.f14644g = Boolean.parseBoolean(bVar.getConfig(str, "enable_download_downgrade", "false").trim());
                a.f14645h = a.b(bVar.getConfig(str, "read_timeout", SplashScreen.track.spmD));
                a.f14646i = a.c(bVar.getConfig(str, "sample_download_finish", "1"), a.f14646i);
            } catch (Throwable th2) {
                b5.a.e("AHEConfigCenter:registerConfigListener", th2, new String[0]);
            }
        }
    }

    public static void A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684997998")) {
            iSurgeon.surgeon$dispatch("684997998", new Object[0]);
            return;
        }
        m4.b bVarB = j.b();
        if (bVarB == null) {
            return;
        }
        bVarB.a(new String[]{"ahe_config_common_android"}, new C0157a(bVarB));
        bVarB.a(new String[]{"ahe_expand_diff"}, new b(bVarB));
        bVarB.a(new String[]{"ahe_download"}, new c(bVarB));
        g();
        e();
    }

    public static boolean B(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931796717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("931796717", new Object[]{aHERuntimeContext})).booleanValue();
        }
        return false;
    }

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619845134")) {
            iSurgeon.surgeon$dispatch("-1619845134", new Object[]{str});
        } else {
            if (k() == null || str == null) {
                return;
            }
            k().edit().putString("enable_optimize_pipeline", str).apply();
        }
    }

    public static int b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1983316191")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1983316191", new Object[]{str, 0})).intValue();
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static double c(String str, double d10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832760925")) {
            return ((Double) iSurgeon.surgeon$dispatch("-1832760925", new Object[]{str, Double.valueOf(d10)})).doubleValue();
        }
        try {
            return Double.parseDouble(str);
        } catch (Throwable unused) {
            return d10;
        }
    }

    public static boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1003113405") ? ((Boolean) iSurgeon.surgeon$dispatch("1003113405", new Object[0])).booleanValue() : f14644g;
    }

    public static synchronized Map<String, Object> e() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426109127")) {
            return (Map) iSurgeon.surgeon$dispatch("-426109127", new Object[0]);
        }
        try {
            if (f14650m == null) {
                f14650m = new HashMap();
                if (k() != null && (string = k().getString("ahe_convert_host_set", "{\"https://g.alicdn.com\":\"https://assets.aliexpress-media.com/g\"}")) != null) {
                    f14650m.putAll(JSON.parseObject(string));
                }
            }
        } catch (Throwable unused) {
        }
        return f14650m;
    }

    public static boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877051697")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1877051697", new Object[0])).booleanValue();
        }
        return f14646i > Math.random();
    }

    public static Set<String> g() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235133156")) {
            return (Set) iSurgeon.surgeon$dispatch("-235133156", new Object[0]);
        }
        try {
            if (f14648k == null) {
                f14648k = new HashSet();
                if (k() != null && (string = k().getString("expand_diff_template_list", null)) != null) {
                    f14648k = new HashSet(Arrays.asList(string.split(",")));
                }
            }
        } catch (Throwable unused) {
        }
        return f14648k;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    public static synchronized Map<String, Integer> h() {
        Integer numValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402711547")) {
            return (Map) iSurgeon.surgeon$dispatch("402711547", new Object[0]);
        }
        try {
            if (f14652o == null && k() != null) {
                String string = k().getString("node_cache_white_list", null);
                HashMap map = new HashMap();
                f14652o = map;
                if (string != null) {
                    String[] strArrSplit = string.split(",");
                    for (int i10 = 0; i10 < strArrSplit.length; i10 += 2) {
                        String str = strArrSplit[i10];
                        int i11 = i10 + 1;
                        if (i11 < strArrSplit.length) {
                            String str2 = strArrSplit[i11];
                            if (TextUtils.isEmpty(str2)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf(Integer.parseInt(str2));
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            f14652o.put(str, numValueOf);
                        }
                    }
                } else {
                    map.put("homepage", 20);
                }
            }
        } catch (Throwable unused) {
        }
        return f14652o;
    }

    public static int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1458014267") ? ((Integer) iSurgeon.surgeon$dispatch("-1458014267", new Object[0])).intValue() : f14645h;
    }

    public static int j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1057686949")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1057686949", new Object[0])).intValue();
        }
        return 5;
    }

    public static SharedPreferences k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1344302908")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("-1344302908", new Object[0]);
        }
        if (f14647j == null && AHEngine.p() != null) {
            f14647j = AHEngine.p().getSharedPreferences("ahe_sp_file", 0);
        }
        return f14647j;
    }

    public static void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1860157195")) {
            iSurgeon.surgeon$dispatch("-1860157195", new Object[0]);
        }
    }

    public static boolean m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-482012500") ? ((Boolean) iSurgeon.surgeon$dispatch("-482012500", new Object[0])).booleanValue() : f14654q;
    }

    public static boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604674565") ? ((Boolean) iSurgeon.surgeon$dispatch("604674565", new Object[0])).booleanValue() : f14642e;
    }

    public static boolean o(AHETemplateItem aHETemplateItem) {
        Set<String> setG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578017767")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1578017767", new Object[]{aHETemplateItem})).booleanValue();
        }
        if (aHETemplateItem == null || aHETemplateItem.name == null || (setG = g()) == null || !f14639b || setG.isEmpty()) {
            return false;
        }
        return setG.contains(aHETemplateItem.name);
    }

    public static boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1286646525") ? ((Boolean) iSurgeon.surgeon$dispatch("1286646525", new Object[0])).booleanValue() : f14653p;
    }

    public static boolean q(String str, AHEOptimizeConfig aHEOptimizeConfig, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1311650411")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1311650411", new Object[]{str, aHEOptimizeConfig, aHETemplateItem})).booleanValue();
        }
        if (y(str, aHEOptimizeConfig) && aHETemplateItem != null && aHETemplateItem.name != null) {
            if ((f.f16403a.e() && ("search".equals(str) || AHETemplatePreviewActivity.PREVIEW_AHE.equals(str))) || aHEOptimizeConfig.f4811a == 1) {
                return true;
            }
            HashSet hashSet = aHEOptimizeConfig.f4812b;
            if (hashSet != null && !hashSet.isEmpty()) {
                return hashSet.contains(aHETemplateItem.name);
            }
        }
        return false;
    }

    public static boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "604600712") ? ((Boolean) iSurgeon.surgeon$dispatch("604600712", new Object[0])).booleanValue() : f14655r;
    }

    public static boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831925977") ? ((Boolean) iSurgeon.surgeon$dispatch("-831925977", new Object[0])).booleanValue() : f14640c;
    }

    public static boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1419434222") ? ((Boolean) iSurgeon.surgeon$dispatch("1419434222", new Object[0])).booleanValue() : f14651n;
    }

    public static boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1248888956") ? ((Boolean) iSurgeon.surgeon$dispatch("1248888956", new Object[0])).booleanValue() : f14643f;
    }

    public static boolean v() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-191614908") ? ((Boolean) iSurgeon.surgeon$dispatch("-191614908", new Object[0])).booleanValue() : f14638a;
    }

    public static boolean w(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1965040500")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1965040500", new Object[]{aHEWidgetNode})).booleanValue();
        }
        if (aHEWidgetNode == null) {
            return false;
        }
        return (aHEWidgetNode instanceof AHETextSpanWidgetNode) || (aHEWidgetNode instanceof AHEImageSpanWidgetNode) || (aHEWidgetNode instanceof AHEGroupSpanWidgetNode) || aHEWidgetNode.isVirtualWidgetNode();
    }

    public static synchronized boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        boolean z10 = false;
        if (InstrumentAPI.support(iSurgeon, "-1263865754")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1263865754", new Object[0])).booleanValue();
        }
        Context contextP = AHEngine.p();
        if (contextP == null) {
            return false;
        }
        Boolean bool = f14656s;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            AccessibilityManager accessibilityManager = (AccessibilityManager) contextP.getSystemService("accessibility");
            boolean zIsEnabled = accessibilityManager.isEnabled();
            boolean zIsTouchExplorationEnabled = accessibilityManager.isTouchExplorationEnabled();
            if (zIsEnabled && zIsTouchExplorationEnabled) {
                z10 = true;
            }
            f14656s = Boolean.valueOf(z10);
        } catch (Throwable th2) {
            th2.printStackTrace();
            f14656s = Boolean.FALSE;
        }
        return f14656s.booleanValue();
    }

    public static boolean y(String str, AHEOptimizeConfig aHEOptimizeConfig) {
        boolean zBooleanValue;
        String string;
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-437477167")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-437477167", new Object[]{str, aHEOptimizeConfig})).booleanValue();
        }
        if (str != null) {
            if (!f.f16403a.e() || (!str.equals("search") && !str.equals(AHETemplatePreviewActivity.PREVIEW_AHE))) {
                if (aHEOptimizeConfig != null) {
                    synchronized (a.class) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1984013361")) {
                            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1984013361", new Object[0])).booleanValue();
                        } else {
                            try {
                                if (f14649l == null && k() != null && (string = k().getString("enable_optimize_pipeline", null)) != null) {
                                    f14649l = Boolean.valueOf(Boolean.parseBoolean(string));
                                }
                            } catch (Throwable unused) {
                            }
                            if (f14649l == null) {
                                f14649l = Boolean.TRUE;
                            }
                            zBooleanValue = f14649l.booleanValue();
                        }
                    }
                    if (zBooleanValue && ((i10 = aHEOptimizeConfig.f4811a) == 1 || i10 == 2)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "36127324") ? ((Boolean) iSurgeon.surgeon$dispatch("36127324", new Object[0])).booleanValue() : f14641d;
    }
}
