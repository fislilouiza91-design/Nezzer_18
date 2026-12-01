package ia;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.app.a0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ke.f;
import ke.g;
import ke.i;
import q0.q;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends ia.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String F;
    public final Handler J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f14011r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public WeakReference<f> f14014u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HashMap f14012s = new HashMap();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HashMap f14013t = new HashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14015v = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final HashMap f14018y = new HashMap();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14019z = false;
    public String A = "-1";
    public String B = CodeInputView.EMPTY_TEXT;
    public bb.d C = null;
    public boolean D = false;
    public String E = null;
    public Map<String, String> G = new HashMap();
    public boolean H = false;
    public final ka.a I = new ka.a();
    public d K = null;
    public d L = null;
    public final a M = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FixedSizeBlockingDeque<lb0.b> f14016w = new FixedSizeBlockingDeque<>(40);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FixedSizeBlockingDeque<ja.a> f14017x = new FixedSizeBlockingDeque<>(40);

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1727623909")) {
                iSurgeon.surgeon$dispatch("1727623909", new Object[]{this});
            } else {
                c.Q(c.this);
            }
        }
    }

    public class b implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "402222089")) {
                return iSurgeon.surgeon$dispatch("402222089", new Object[]{this, bVar});
            }
            c.Q(c.this);
            return null;
        }
    }

    public c(String str) {
        this.f14011r = str;
        if (!za.a.f17434a.q()) {
            this.J = new Handler(a0.b("rcmd_cache_thread").getLooper());
        }
        ka.c cVar = ka.c.f14400a;
        if (cVar.a(this.f14011r)) {
            t().setPageSize(cVar.g());
        } else {
            t().setPageSize(20);
        }
    }

    public static void Q(c cVar) {
        FixedSizeBlockingDeque<lb0.b> fixedSizeBlockingDeque;
        boolean z10 = true;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1934559374")) {
            iSurgeon.surgeon$dispatch("-1934559374", new Object[]{cVar});
            return;
        }
        FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque2 = cVar.f14017x;
        if (fixedSizeBlockingDeque2 == null || (fixedSizeBlockingDeque = cVar.f14016w) == null) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = true;
            for (ja.a aVar : fixedSizeBlockingDeque2) {
                if (!z11) {
                    sb2.append(";");
                }
                sb2.append(aVar.c());
                sb2.append(",");
                sb2.append(aVar.a());
                sb2.append(",");
                sb2.append(aVar.b());
                z11 = false;
            }
            if (!fixedSizeBlockingDeque.isEmpty()) {
                sb2.append("=");
                for (lb0.b bVar : fixedSizeBlockingDeque) {
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(bVar.a);
                    sb2.append(",");
                    sb2.append(bVar.b);
                    sb2.append(",");
                    sb2.append(bVar.c);
                    z10 = false;
                }
            }
            if (TextUtils.isEmpty(sb2)) {
                return;
            }
            cVar.I.b(sb2.toString(), cVar.X());
        } catch (Throwable th2) {
            cVar.o0(th2.getMessage());
        }
    }

    @Override // y9.b
    public final boolean C(y9.b.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1064532561") ? ((Boolean) iSurgeon.surgeon$dispatch("-1064532561", new Object[]{this, cVar})).booleanValue() : super.C(cVar);
    }

    @Override // ia.a
    public void M(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74916568")) {
            iSurgeon.surgeon$dispatch("74916568", new Object[]{this, map});
            return;
        }
        super.M(map);
        map.putAll(zd0.a.a());
        map.put("appId", z9.a.a());
        HashMap map2 = this.f14013t;
        if (map2 != null) {
            map.putAll(map2);
        }
        y51.c.b().a().isDebug();
    }

    @Override // ia.a
    public void N(HashMap map) {
        String strH;
        FixedSizeBlockingDeque<lb0.b> fixedSizeBlockingDeque;
        Map<String, String> mapF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520188311")) {
            iSurgeon.surgeon$dispatch("-520188311", new Object[]{this, map});
            return;
        }
        super.N(map);
        bb.d dVar = this.C;
        if (dVar != null && (mapF = dVar.f()) != null) {
            map.putAll(mapF);
        }
        map.putAll(zd0.a.a());
        if (j61.a.b().k()) {
            try {
                String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                map.put("userId", strValueOf);
                map.put("userMemberSeq", strValueOf);
            } catch (SkyNeedLoginException e10) {
                e10.printStackTrace();
            }
        }
        try {
            String strE = j61.a.b().e();
            if (strE != null && !strE.isEmpty()) {
                map.put("userid_algo", strE);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        map.put("isAENSearch", "true");
        map.put("_city", ka.c.d());
        Province provinceB = k.a().b();
        map.put("_state", provinceB != null ? provinceB.code : CodeInputView.EMPTY_TEXT);
        map.put("shipToCountry", tg0.e.q().g());
        map.put("locale", Env.findLocale());
        map.put("currency", sc.a.a());
        map.put("visitorId", ne.a.c(com.aidc.immortal.a.f6247a));
        map.put("scenario", this.f14011r);
        map.put("hyperspaceBucketId", ka.c.f());
        Map<String, String> mapB = ka.c.b();
        mapB.putAll(this.f14018y);
        if (this.f14015v) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1920775995")) {
                iSurgeon2.surgeon$dispatch("-1920775995", new Object[]{this, mapB});
            } else {
                try {
                    FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque2 = this.f14017x;
                    if (fixedSizeBlockingDeque2 != null && (fixedSizeBlockingDeque = this.f14016w) != null) {
                        if (fixedSizeBlockingDeque2.isEmpty() && fixedSizeBlockingDeque.isEmpty()) {
                            R(mapB);
                        } else {
                            String strZ = Z();
                            if (strZ != null) {
                                mapB.put("prePageClickProducts", strZ);
                            }
                            String strA0 = a0();
                            if (strA0 != null) {
                                mapB.put("prePageExposureProducts", strA0);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    o0(th3.getMessage());
                }
            }
        }
        if (this.D) {
            mapB.put("supportTab", "true");
        }
        map.put("extraConfig", bu.a.b(mapB));
        ka.c cVar = ka.c.f14400a;
        if (cVar.a(this.f14011r)) {
            map.put("pageSize", String.valueOf(cVar.g()));
        } else {
            map.put("pageSize", q.NOT_INSTALL_FAILED);
        }
        map.put("cardCount", ((o() == null || this.H) ? 0 : this.K.getCells().size()) + CodeInputView.EMPTY_TEXT);
        WeakReference<f> weakReference = this.f14014u;
        if (weakReference != null && weakReference.get() != null && (strH = ka.c.h(this.f14014u.get())) != null) {
            map.put("spm-url", strH);
        }
        HashMap map2 = this.f14012s;
        if (map2 != null) {
            map.putAll(map2);
        }
        if (o() != null && q() > 1) {
            if (!this.K.b().isEmpty()) {
                map.putAll(o().b());
            } else if (d0() != null && !d0().b().isEmpty()) {
                map.putAll(d0().b());
            }
        }
        if (f0()) {
            du.b bVarA = du.c.b.a();
            if (cVar.e(this) && bVarA != null && bVarA.isMNNEnable() && bVarA.isDaiEnable()) {
                map.put("hasEdgeCache", "true");
            }
        }
        map.put("supportNJ", "true");
        SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
        if (searchDebugUtil.e() && searchDebugUtil.a(z9.a.a())) {
            for (ub.b bVar : searchDebugUtil.b()) {
                if (!TextUtils.isEmpty(bVar.a()) && !TextUtils.isEmpty(bVar.b())) {
                    map.put(bVar.a(), bVar.b());
                }
            }
        }
        if (f0()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1638061396")) {
                iSurgeon3.surgeon$dispatch("-1638061396", new Object[]{this, map});
                return;
            }
            try {
                String str = (String) map.get("page");
                String str2 = (String) map.get("streamId");
                if (str != null && str2 != null) {
                    if (!this.B.equals(str2)) {
                        this.B = str2;
                    } else if (this.A.equals(str)) {
                        HashMap map3 = new HashMap();
                        map3.put("page", str);
                        map3.put("streamId", str2);
                        if (o() != null) {
                            map3.put("isSuccess", String.valueOf(o().isSuccess()));
                            map3.put("pageNo", String.valueOf(o().getPage()));
                        }
                        i.t(CodeInputView.EMPTY_TEXT, "AEXsearchCheckRepeatRequestExceptions", map3);
                    }
                    this.A = str;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // ia.a
    public final void P(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474669802")) {
            iSurgeon.surgeon$dispatch("474669802", new Object[]{this, map});
            return;
        }
        super.P(map);
        try {
            List<String> listAsList = Arrays.asList("scenario");
            ArrayList arrayList = new ArrayList();
            for (String str : listAsList) {
                if (!((HashMap) map).containsKey(str)) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("missingParams", JSON.toJSONString(arrayList));
            map2.put("appId", z9.a.a());
            map2.put("requestParams", JSON.toJSONString(map));
            map2.put("scenario", this.f14011r);
            sb.a.a(this.F, 20006, map2);
        } catch (Exception unused) {
        }
    }

    public final void R(Map<String, String> map) {
        String str;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-288943822")) {
            iSurgeon.surgeon$dispatch("-288943822", new Object[]{this, map});
            return;
        }
        String strA = this.I.a(X());
        if (strA != null) {
            String[] strArrSplit = strA.split("=");
            if (strArrSplit.length > 0 && (str2 = strArrSplit[0]) != null) {
                map.put("prePageExposureProducts", str2);
            }
            if (strArrSplit.length <= 1 || (str = strArrSplit[1]) == null) {
                return;
            }
            map.put("prePageClickProducts", str);
        }
    }

    public final void S(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1991056049")) {
            iSurgeon.surgeon$dispatch("-1991056049", new Object[]{this, map});
        } else {
            this.f14018y.putAll(map);
        }
    }

    public void T(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790002823")) {
            iSurgeon.surgeon$dispatch("-790002823", new Object[]{this, "originalUrl", str2});
            return;
        }
        if (this.f14013t == null) {
            this.f14013t = new HashMap();
        }
        this.f14013t.put("originalUrl", str2);
    }

    public void U(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460608483")) {
            iSurgeon.surgeon$dispatch("-1460608483", new Object[]{this, str, str2});
            return;
        }
        if (this.f14012s == null) {
            this.f14012s = new HashMap();
        }
        this.f14012s.put(str, str2);
    }

    public final void V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903467528")) {
            iSurgeon.surgeon$dispatch("1903467528", new Object[]{this});
            return;
        }
        Handler handler = this.J;
        if (handler == null) {
            d61.e.b().b(new b());
            return;
        }
        a aVar = this.M;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 500L);
    }

    public final boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "606990082") ? ((Boolean) iSurgeon.surgeon$dispatch("606990082", new Object[]{this})).booleanValue() : super.f();
    }

    public final String X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "990867088") ? (String) iSurgeon.surgeon$dispatch("990867088", new Object[]{this}) : this.f14011r;
    }

    @Override // y9.b
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final d o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1519300898") ? (d) iSurgeon.surgeon$dispatch("-1519300898", new Object[]{this}) : this.K;
    }

    public final String Z() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742878949")) {
            return (String) iSurgeon.surgeon$dispatch("-742878949", new Object[]{this});
        }
        FixedSizeBlockingDeque<lb0.b> fixedSizeBlockingDeque = this.f14016w;
        if (fixedSizeBlockingDeque == null) {
            return null;
        }
        try {
            if (!fixedSizeBlockingDeque.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (lb0.b bVar : fixedSizeBlockingDeque) {
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(bVar.a);
                    sb2.append(",");
                    sb2.append(bVar.b);
                    sb2.append(",");
                    sb2.append(bVar.c);
                    z10 = false;
                }
                return sb2.toString();
            }
        } catch (Exception e10) {
            o0(e10.getMessage());
        }
        return null;
    }

    @Override // ia.a, y9.b
    @NonNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-164320740")) {
            return (Map) iSurgeon.surgeon$dispatch("-164320740", new Object[]{this});
        }
        p0(this.f14012s);
        Map<String, String> mapA = super.a();
        this.G = mapA;
        return mapA;
    }

    public final String a0() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567812645")) {
            return (String) iSurgeon.surgeon$dispatch("-1567812645", new Object[]{this});
        }
        FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque = this.f14017x;
        if (fixedSizeBlockingDeque == null) {
            return null;
        }
        try {
            if (!fixedSizeBlockingDeque.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                for (ja.a aVar : fixedSizeBlockingDeque) {
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(aVar.c());
                    sb2.append(",");
                    sb2.append(aVar.a());
                    sb2.append(",");
                    sb2.append(aVar.b());
                    z10 = false;
                }
                return sb2.toString();
            }
        } catch (Exception e10) {
            o0(e10.getMessage());
        }
        return null;
    }

    public final String b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "418371373") ? (String) iSurgeon.surgeon$dispatch("418371373", new Object[]{this}) : this.F;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    public final String c0() {
        String str;
        g spmTracker;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-645720571")) {
            return (String) iSurgeon.surgeon$dispatch("-645720571", new Object[]{this});
        }
        if (this.E == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-824668009")) {
                str = (String) iSurgeon2.surgeon$dispatch("-824668009", new Object[]{this});
            } else {
                f fVar = this.f14014u.get();
                if (fVar == null || g.a(fVar) == null || (spmTracker = g.a(fVar).getSpmTracker()) == null) {
                    str = null;
                } else {
                    String[] strArrSplit = spmTracker.c().split("\\.");
                    if (strArrSplit.length == 4) {
                        str = strArrSplit[1];
                        if (ka.b.a(str)) {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                }
            }
            this.E = str;
        }
        return this.E;
    }

    public final d d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "608790204") ? (d) iSurgeon.surgeon$dispatch("608790204", new Object[]{this}) : this.L;
    }

    public final Map<String, String> e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1708569272") ? (Map) iSurgeon.surgeon$dispatch("1708569272", new Object[]{this}) : this.f14012s;
    }

    @Override // y9.b
    public boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1451151690")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1451151690", new Object[]{this})).booleanValue();
        }
        if (this.f14019z) {
            return false;
        }
        return super.f();
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-709089222") ? ((Boolean) iSurgeon.surgeon$dispatch("-709089222", new Object[]{this})).booleanValue() : "appJustForYouNew".equals(X());
    }

    @Override // y9.b
    public final JSONObject g(y9.b.c cVar, Map map, @NonNull da.d dVar, ea.a aVar, ia.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1869168763") ? (JSONObject) iSurgeon.surgeon$dispatch("-1869168763", new Object[]{this, cVar, map, dVar, aVar, bVar}) : super.g(cVar, map, dVar, aVar, bVar);
    }

    @Override // y9.b
    @NonNull
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public e x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1407225853")) {
            return (e) iSurgeon.surgeon$dispatch("-1407225853", new Object[]{this});
        }
        X();
        return new e();
    }

    public final void h0(lb0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883117925")) {
            iSurgeon.surgeon$dispatch("883117925", new Object[]{this, bVar});
            return;
        }
        FixedSizeBlockingDeque<lb0.b> fixedSizeBlockingDeque = this.f14016w;
        if (fixedSizeBlockingDeque != null) {
            fixedSizeBlockingDeque.offer(bVar);
            V();
        }
    }

    public final void i0(ja.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-99257995")) {
            iSurgeon.surgeon$dispatch("-99257995", new Object[]{this, aVar});
            return;
        }
        FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque = this.f14017x;
        if (fixedSizeBlockingDeque != null) {
            fixedSizeBlockingDeque.offer(aVar);
            V();
        }
    }

    public final void j0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-964144922")) {
            iSurgeon.surgeon$dispatch("-964144922", new Object[]{this, str});
        } else {
            this.f14011r = str;
        }
    }

    public final void k0(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923605784")) {
            iSurgeon.surgeon$dispatch("-923605784", new Object[]{this, dVar});
        } else {
            this.K = dVar;
        }
    }

    public final void l0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "202282833")) {
            iSurgeon.surgeon$dispatch("202282833", new Object[]{this, str});
        } else {
            this.F = str;
        }
    }

    public final void m0(WeakReference<f> weakReference) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909450279")) {
            iSurgeon.surgeon$dispatch("-1909450279", new Object[]{this, weakReference});
        } else {
            this.f14014u = weakReference;
        }
    }

    public final void n0(d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-422700062")) {
            iSurgeon.surgeon$dispatch("-422700062", new Object[]{this, dVar});
        } else {
            this.L = dVar;
        }
    }

    public final void o0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "320125140")) {
            iSurgeon.surgeon$dispatch("320125140", new Object[]{this, str});
        } else {
            if (str == null) {
                return;
            }
            HashMap map = new HashMap();
            map.put(AHESnapshotModel.KEY_ERROR_MSG, str);
            i.t("RcmdDataSoruce", "RcmdDataSource_Exposure_Error", map);
        }
    }

    public void p0(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1421686835")) {
            iSurgeon.surgeon$dispatch("1421686835", new Object[]{this, map});
            return;
        }
        if (av0.b.a()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            String strN = InstrumentAPI.support(iSurgeon2, "-1270984598") ? (String) iSurgeon2.surgeon$dispatch("-1270984598", new Object[]{this}) : ib0.a.c().n("Floor_Mock_Time", CodeInputView.EMPTY_TEXT);
            if (TextUtils.isEmpty(strN) || "null".equals(strN)) {
                return;
            }
            map.put("mockCurrentTime", strN);
        }
    }

    @Override // y9.b
    public final f s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216843164")) {
            return (f) iSurgeon.surgeon$dispatch("216843164", new Object[]{this});
        }
        WeakReference<f> weakReference = this.f14014u;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // y9.b
    public final void y(y9.b.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "271556832")) {
            iSurgeon.surgeon$dispatch("271556832", new Object[]{this, cVar});
            return;
        }
        super.y(cVar);
        if (cVar != null) {
            this.H = cVar.f17272a;
        }
    }
}
