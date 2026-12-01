package la;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.monitor.analysis.SearchMonitorDelegate;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.aliexpress.service.utils.x;
import com.ut.device.UTDevice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import q0.q;
import tg0.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends y9.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final FixedSizeBlockingDeque<w9.c> f14596u = new FixedSizeBlockingDeque<>(40);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final FixedSizeBlockingDeque<w9.c> f14597v = new FixedSizeBlockingDeque<>(20);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final FixedSizeBlockingDeque<w9.c> f14598w = new FixedSizeBlockingDeque<>(10);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final HashMap f14599x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f14600q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f14601r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f14602s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SearchMonitorDelegate f14603t = new SearchMonitorDelegate();

    static {
        HashMap map = new HashMap();
        f14599x = map;
        map.put("n", "pageSize");
    }

    public static String S(Map<String, String> map) {
        Map map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-239510620")) {
            return (String) iSurgeon.surgeon$dispatch("-239510620", new Object[]{map});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2075983242")) {
            map2 = (Map) iSurgeon2.surgeon$dispatch("2075983242", new Object[]{map});
        } else {
            HashMap map3 = new HashMap();
            for (String str : map.keySet()) {
                if (!x.a("params", str)) {
                    String str2 = map.get(str);
                    String str3 = (String) f14599x.get(str);
                    if (str2 != null) {
                        if (str3 != null) {
                            map3.put(str3, map.get(str));
                        } else {
                            map3.put(str, map.get(str));
                        }
                    }
                }
            }
            map2 = map3;
        }
        return JSON.toJSONString(map2);
    }

    @Override // y9.e
    public final void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129346512")) {
            iSurgeon.surgeon$dispatch("-129346512", new Object[]{this});
        } else {
            this.f17262m.put("n", q.NOT_INSTALL_FAILED);
        }
    }

    @Override // y9.e
    public final void N() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582346974")) {
            iSurgeon.surgeon$dispatch("1582346974", new Object[]{this});
            return;
        }
        if (this.f14601r) {
            this.f14601r = false;
        }
        super.N();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1271110782")) {
            iSurgeon2.surgeon$dispatch("-1271110782", new Object[]{this});
            return;
        }
        this.f17262m.put("page", CodeInputView.EMPTY_TEXT + (j() + 1));
        HashMap map = this.f17262m;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-833036063")) {
            str = (String) iSurgeon3.surgeon$dispatch("-833036063", new Object[]{this});
        } else {
            str = Q() ? null : "mainSearch";
        }
        map.put("searchBizScene", str);
        this.f17262m.put("utd_id", UTDevice.getUtdid(com.aidc.immortal.a.f6247a));
        this.f17262m.put("ttid", wa0.a.b());
        this.f17262m.put("deviceId", ne.a.c(com.aidc.immortal.a.f6247a));
        this.f17262m.put("appVersion", String.valueOf(wa0.b.b()));
        this.f17262m.put("clientType", "android");
        this.f17262m.put("locale", Env.findLocale());
        if (j() == 0 && this.f17258i && !SearchDebugUtil.f7521a.g()) {
            this.f17262m.put("isStream", "true");
            this.f17260k = true;
            tb.a.b(new b());
        } else {
            this.f17260k = false;
            this.f17262m.remove("isStream");
            tb.a.b(new c());
        }
        String str2 = this.f17256g;
        if (str2 != null) {
            this.f17262m.put("streamId", str2);
        }
        String str3 = this.f17257h;
        if (str3 != null) {
            this.f17262m.put("researched", str3);
        }
        try {
            this.f17262m.keySet().removeAll(this.f14602s.keySet());
            if (j() > 0) {
                this.f17262m.putAll(this.f14602s);
            }
        } catch (Throwable th2) {
            ph.e.i("SrpTppDatasource", d8.b.a(CodeInputView.EMPTY_TEXT, th2));
        }
        try {
            int iD = DeviceEvaluateManager.a.d();
            this.f17262m.put("deviceLevel", CodeInputView.EMPTY_TEXT + iD);
        } catch (Throwable th3) {
            ph.e.i("SrpTppDatasource", d8.b.a(CodeInputView.EMPTY_TEXT, th3));
        }
        String appLanguage = i.e().getAppLanguage();
        if (appLanguage != null) {
            String[] strArrSplit = appLanguage.split("_");
            if (strArrSplit.length > 0) {
                this.f17262m.put("lang", strArrSplit[0]);
            } else {
                this.f17262m.put("lang", "en");
            }
        } else {
            this.f17262m.put("lang", "en");
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-2112369071")) {
            iSurgeon4.surgeon$dispatch("-2112369071", new Object[]{this});
        } else {
            StringBuilder sb2 = new StringBuilder();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append("unifiedRapidFilter");
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append("aeDelivery");
            if (sb2.length() > 0) {
                this.f17262m.put("abBucket", sb2.toString());
            }
        }
        if (av0.b.a()) {
            this.f17262m.put("debug", "true");
        }
        try {
            if (j61.a.b().k()) {
                String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                this.f17262m.put("userMemberSeq", strValueOf);
                this.f17262m.put("userId", strValueOf);
            }
        } catch (Throwable th4) {
            ph.e.i("SrpTppDatasource", d8.b.a(CodeInputView.EMPTY_TEXT, th4));
        }
        try {
            String strE = j61.a.b().e();
            if (strE != null && !strE.isEmpty()) {
                this.f17262m.put("userid_algo", strE);
            }
        } catch (Throwable th5) {
            ph.e.i("SrpTppDatasource", d8.b.a(CodeInputView.EMPTY_TEXT, th5));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1968553954")) {
            iSurgeon5.surgeon$dispatch("-1968553954", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ha.a.a().b(i(), new d(this));
            synchronized (y9.e.class) {
                y9.e.class.wait(20L);
            }
            if (x.e(this.f14600q)) {
                this.f14600q = R(i());
            }
            if (x.f(this.f14600q)) {
                this.f17262m.put("pv_feature", this.f14600q);
                this.f14600q = null;
            }
        } catch (Exception e10) {
            HashMap map2 = new HashMap(1);
            map2.put("errorMessage", e10.getMessage());
            ke.i.g("PV_Feature_Error_Exposure", map2);
            e10.printStackTrace();
        }
        ph.e.j("SrpTppDatasource", "addPvFeature time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        this.f14603t.f(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "pvFeatureTime");
    }

    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342302137")) {
            return (String) iSurgeon.surgeon$dispatch("342302137", new Object[]{this});
        }
        return Q() ? "16881" : "999";
    }

    public final String P(FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque) {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092515733")) {
            return (String) iSurgeon.surgeon$dispatch("2092515733", new Object[]{this, fixedSizeBlockingDeque});
        }
        if (fixedSizeBlockingDeque == null) {
            return null;
        }
        try {
            if (!fixedSizeBlockingDeque.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (w9.c cVar : new LinkedBlockingDeque((Collection) fixedSizeBlockingDeque)) {
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(cVar.c());
                    sb2.append(",");
                    sb2.append(cVar.d());
                    sb2.append(",");
                    sb2.append(cVar.b());
                    z10 = false;
                }
                return sb2.toString();
            }
        } catch (Exception e10) {
            V(e10.getMessage());
        }
        return null;
    }

    public final boolean Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192094999")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1192094999", new Object[]{this})).booleanValue();
        }
        "shopSearch".equals(null);
        return false;
    }

    public final String R(String str) {
        JSONArray array;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969375659")) {
            return (String) iSurgeon.surgeon$dispatch("-1969375659", new Object[]{this, str});
        }
        if (str != null && !str.isEmpty()) {
            try {
                String string = com.aidc.immortal.a.f6247a.getSharedPreferences("pv_feature_cache", 0).getString("pv_feature_exposure_records", null);
                if (!TextUtils.isEmpty(string) && (array = JSON.parseArray(string)) != null && !array.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z10 = true;
                    for (int i10 = 0; i10 < array.size(); i10++) {
                        JSONObject jSONObject = array.getJSONObject(i10);
                        if (jSONObject != null && str.equals(jSONObject.getString("query"))) {
                            String string2 = jSONObject.getString("productId");
                            if (!TextUtils.isEmpty(string2)) {
                                if (!z10) {
                                    sb2.append(",");
                                }
                                sb2.append(string2);
                                z10 = false;
                            }
                        }
                    }
                    if (sb2.length() > 0) {
                        return sb2.toString();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public final void T(w9.c cVar) {
        FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque;
        FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1748613398")) {
            iSurgeon.surgeon$dispatch("1748613398", new Object[]{this, cVar});
            return;
        }
        if (cVar != null && (fixedSizeBlockingDeque2 = f14597v) != null) {
            fixedSizeBlockingDeque2.offer(cVar);
        }
        if (cVar == null || (fixedSizeBlockingDeque = f14598w) == null || cVar.a() != 1) {
            return;
        }
        fixedSizeBlockingDeque.offer(cVar);
    }

    public final void U(w9.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1980816884")) {
            iSurgeon.surgeon$dispatch("-1980816884", new Object[]{this, cVar});
            return;
        }
        FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque = f14596u;
        if (fixedSizeBlockingDeque != null) {
            fixedSizeBlockingDeque.offer(cVar);
        }
        FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque2 = f14598w;
        if (fixedSizeBlockingDeque2 == null || cVar.a() != 1) {
            return;
        }
        fixedSizeBlockingDeque2.offer(cVar);
    }

    public final void V(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-992065510")) {
            iSurgeon.surgeon$dispatch("-992065510", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, str);
            ke.i.t("SrpTppDatasource", "SrpTppDatasource_Exposure_Error", map);
        }
    }

    @Override // y9.e, y9.b
    @NonNull
    public final Map<String, String> a() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1156353302")) {
            return (Map) iSurgeon.surgeon$dispatch("1156353302", new Object[]{this});
        }
        HashMap map = new HashMap();
        N();
        map.put("appId", O());
        HashMap map2 = this.f17262m;
        map2.put("supportNJ", "true");
        map2.put("supportNewFeedback", "true");
        map2.put("isAENSearch", "true");
        SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
        if (searchDebugUtil.e() && searchDebugUtil.a(O())) {
            for (ub.b bVar : searchDebugUtil.b()) {
                if (!TextUtils.isEmpty(bVar.a()) && !TextUtils.isEmpty(bVar.b())) {
                    map2.put(bVar.a(), bVar.b());
                }
            }
        }
        if (map2 != null) {
            String strP = P(f14597v);
            if (strP != null) {
                map2.put("prePageClickProducts", strP);
            }
            String strP2 = P(f14596u);
            if (strP2 != null) {
                map2.put("prePageExposureProducts", strP2);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1161499699")) {
                string = (String) iSurgeon2.surgeon$dispatch("-1161499699", new Object[]{this});
            } else {
                try {
                    FixedSizeBlockingDeque<w9.c> fixedSizeBlockingDeque = f14598w;
                    if (fixedSizeBlockingDeque == null || fixedSizeBlockingDeque.isEmpty()) {
                        string = null;
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        boolean z10 = true;
                        for (w9.c cVar : new LinkedBlockingDeque((Collection) fixedSizeBlockingDeque)) {
                            if (!z10) {
                                sb2.append(";");
                            }
                            sb2.append(cVar.c());
                            sb2.append(",");
                            sb2.append(cVar.d());
                            sb2.append(",");
                            sb2.append(cVar.b());
                            sb2.append(",");
                            sb2.append(cVar.e());
                            z10 = false;
                        }
                        string = sb2.toString();
                    }
                } catch (Exception e10) {
                    V(e10.getMessage());
                }
            }
            if (string != null) {
                map2.put("prePageP4pProducts", string);
            }
            map.put("params", S(map2));
        }
        da.d dVar = this.f17250a;
        if (dVar instanceof da.e) {
            da.e eVar = (da.e) dVar;
            eVar.g("mtop.relationrecommend.aliexpressrecommend.recommend");
            eVar.h("1.0");
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1548534684")) {
            iSurgeon3.surgeon$dispatch("-1548534684", new Object[]{this, map2});
        } else if (map2 != null) {
            try {
                List<String> listAsList = Arrays.asList(SearchPageParams.KEY_QUERY, "osf");
                ArrayList arrayList = new ArrayList();
                for (String str : listAsList) {
                    if (!map2.containsKey(str)) {
                        arrayList.add(str);
                    }
                }
                if (!arrayList.isEmpty()) {
                    HashMap map3 = new HashMap();
                    map3.put("missingParams", JSON.toJSONString(arrayList));
                    map3.put("appId", O());
                    map3.put("requestParams", JSON.toJSONString(map2));
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    sb.a.a(InstrumentAPI.support(iSurgeon4, "-929077705") ? (String) iSurgeon4.surgeon$dispatch("-929077705", new Object[]{this}) : "ProductList", 20001, map3);
                }
            } catch (Exception unused) {
            }
        }
        return map;
    }

    @Override // y9.b
    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1262875964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1262875964", new Object[]{this})).booleanValue();
        }
        HashMap map = this.f17262m;
        if (map != null) {
            map.remove("hasBottomTitle");
        }
        return super.e();
    }

    @Override // y9.e, y9.b
    @NonNull
    public final da.d x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-209810111") ? (da.e) iSurgeon.surgeon$dispatch("-209810111", new Object[]{this}) : new da.e();
    }
}
