package com.aliexpress.component.searchframework.rcmd.detail;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.service.utils.x;
import de0.b;
import de0.g;
import de0.h;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import ke.f;
import kotlin.jvm.internal.i;
import kv1.l;
import ph.e;
import rb.c;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class DetailStoreRcmdManager implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public b a;
    public h b;
    public final HashMap c = new HashMap();
    public final String d;
    public final f e;
    public final HashMap<String, String> f;
    public final JSONObject g;
    public JSONObject h;
    public JSONObject i;
    public RelativeLayout j;
    public FrameLayout k;
    public final boolean l;
    public boolean m;
    public final boolean n;
    public AHETemplateItem o;
    public final a9.a p;
    public final l8.b q;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public f b;
        public final HashMap<String, String> c = new HashMap<>();
        public final JSONObject d = new JSONObject();

        public final void a(JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "177511424")) {
            } else {
                this.d.putAll(jSONObject);
            }
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-81485823")) {
            } else {
                this.c.put(str, str2);
            }
        }

        public final DetailStoreRcmdManager c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1246844250") ? (DetailStoreRcmdManager) iSurgeon.surgeon$dispatch("-1246844250", new Object[]{this}) : new DetailStoreRcmdManager(this.a, this.b, this.c, this.d);
        }

        public final void d(FragmentActivity fragmentActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "613728410")) {
            } else {
                new WeakReference(fragmentActivity);
            }
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1858963300")) {
            } else {
                this.a = "detail";
            }
        }

        public final void f(f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-143562816")) {
            } else {
                this.b = fVar;
            }
        }
    }

    public DetailStoreRcmdManager(@NonNull String str, f fVar, HashMap map, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        this.g = jSONObject2;
        this.l = true;
        this.m = false;
        this.n = false;
        x0 x0VarA = k8.b.a.a(true);
        a9.a aVar = new a9.a();
        this.p = aVar;
        this.q = new l8.b(x0VarA, new l() { // from class: de0.e
            public final Object invoke(Object obj) {
                this.a.p.c((rb.d) obj);
                return null;
            }
        }, this.d);
        this.d = str;
        this.e = fVar;
        this.f = map;
        jSONObject2.putAll(jSONObject);
        if (jSONObject != null && jSONObject.getString("style") != null) {
            this.n = jSONObject.getString("style").equals("style_detail_head_v1");
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-562992976")) {
            iSurgeon.surgeon$dispatch("-562992976", new Object[]{this});
        } else {
            aVar.d(new String[]{"search_dsa_refresh_list"}, this);
        }
    }

    public static void a(DetailStoreRcmdManager detailStoreRcmdManager, JSONObject jSONObject) {
        detailStoreRcmdManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1075417662")) {
            iSurgeon.surgeon$dispatch("-1075417662", new Object[]{detailStoreRcmdManager, jSONObject});
        } else if (jSONObject != null) {
            jSONObject.put("isDetailRcmdData", "true");
        }
    }

    public static void c(DetailStoreRcmdManager detailStoreRcmdManager, JSONObject jSONObject, JSONObject jSONObject2) {
        detailStoreRcmdManager.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432104411")) {
            iSurgeon.surgeon$dispatch("432104411", new Object[]{detailStoreRcmdManager, jSONObject, jSONObject2});
            return;
        }
        if (detailStoreRcmdManager.a == null) {
            return;
        }
        View view = detailStoreRcmdManager.j;
        if (view == null && (view = detailStoreRcmdManager.k) == null) {
            view = null;
        }
        if (view == null) {
            return;
        }
        view.post(new g(detailStoreRcmdManager, jSONObject, jSONObject2));
    }

    public final void b(@NonNull d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023441332")) {
            iSurgeon.surgeon$dispatch("-1023441332", new Object[]{this, dVar});
        } else if ("search_dsa_refresh_list".equals(dVar.b())) {
            this.q.h();
        }
    }

    public final void d(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "199167129")) {
            iSurgeon.surgeon$dispatch("199167129", new Object[]{this, Boolean.valueOf(z), jSONObject});
            return;
        }
        HashMap<String, String> map = this.f;
        if (!z) {
            jSONObject.put("cellStyle", "grid");
            jSONObject.put("location", "middle");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "308677306")) {
                jSONObject2 = (JSONObject) iSurgeon2.surgeon$dispatch("308677306", new Object[]{this, map});
            } else {
                jSONObject2 = new JSONObject();
                jSONObject2.putAll(map);
            }
            jSONObject.put("tppParams", jSONObject2);
            return;
        }
        jSONObject.put("cellStyle", "grid");
        jSONObject.put("location", "top");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "308677306")) {
            jSONObject3 = (JSONObject) iSurgeon3.surgeon$dispatch("308677306", new Object[]{this, map});
        } else {
            jSONObject3 = new JSONObject();
            jSONObject3.putAll(map);
        }
        jSONObject.put("tppParams", jSONObject3);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1945901771")) {
            iSurgeon4.surgeon$dispatch("1945901771", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject4 = this.g;
        String string = jSONObject4.getString("productImage");
        if (x.f(string)) {
            JSONObject jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("image", string, "cf", "detail_bigimg");
            jSONObjectB.put("osf", "detail_bigimg");
            jSONObjectB.put("subScenario", "slide_find_similar");
            jSONObjectB.put("isSimilarPage", "true");
            jSONObjectB.put("productId", jSONObject4.getString("productId"));
            jSONObject.put("similarData", jSONObjectB);
        }
    }

    public final void e(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "552565590")) {
            iSurgeon.surgeon$dispatch("552565590", new Object[]{this, map});
        } else {
            this.c.putAll(map);
        }
    }

    public final View f(FrameLayout frameLayout) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-40788194")) {
            return (View) iSurgeon.surgeon$dispatch("-40788194", new Object[]{this, frameLayout});
        }
        FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null) {
            return frameLayout2;
        }
        if (!j()) {
            return this.k;
        }
        HashMap<String, String> map = this.f;
        if (map != null && map.containsKey("cellStyle") && Objects.equals(map.get("cellStyle"), "slider")) {
            FrameLayout frameLayout3 = new FrameLayout(frameLayout.getContext());
            b bVar = this.a;
            if (bVar != null && (jSONObject = this.i) != null) {
                bVar.l(frameLayout3, this.o, jSONObject, this.q.d());
            }
            this.k = frameLayout3;
        } else {
            g(frameLayout, false);
        }
        return this.k;
    }

    public final void g(ViewGroup viewGroup, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1128008803")) {
            iSurgeon.surgeon$dispatch("-1128008803", new Object[]{this, viewGroup, Boolean.valueOf(z)});
            return;
        }
        l8.b bVar = this.q;
        if (!z) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            JSONObject jSONObject = this.i;
            if (jSONObject != null && this.a != null) {
                d(jSONObject, false);
                this.a.l(frameLayout, this.o, this.i, bVar.d());
            }
            this.k = frameLayout;
            return;
        }
        this.j = new RelativeLayout(viewGroup.getContext());
        JSONObject jSONObject2 = this.h;
        if (jSONObject2 == null || this.a == null) {
            return;
        }
        d(jSONObject2, true);
        FrameLayout frameLayout2 = new FrameLayout(viewGroup.getContext());
        this.a.l(frameLayout2, this.o, this.h, bVar.d());
        this.j.removeAllViews();
        this.j.addView(frameLayout2);
    }

    @Keep
    public View getTopStoreRcmdView(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398941180")) {
            return (View) iSurgeon.surgeon$dispatch("398941180", new Object[]{this, viewGroup});
        }
        RelativeLayout relativeLayout = this.j;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        if (j()) {
            g(viewGroup, true);
            return this.j;
        }
        if (this.b == null) {
            l8.b bVar = this.q;
            i.f(this.d, "bizType");
            i.f(bVar, "searchViewAdapter");
            this.b = new h();
        }
        return this.j;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1594424094")) {
            iSurgeon.surgeon$dispatch("-1594424094", new Object[]{this});
        }
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719554210")) {
            iSurgeon.surgeon$dispatch("1719554210", new Object[]{this});
            return;
        }
        if (j()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2006055578")) {
                iSurgeon2.surgeon$dispatch("-2006055578", new Object[]{this});
                return;
            }
            b bVar = new b(this.d, (f) new WeakReference(this.e).get(), this.q);
            this.a = bVar;
            de0.a aVarE = bVar.e();
            if (aVarE == null) {
                return;
            }
            HashMap<String, String> map = this.f;
            if (map != null) {
                for (String str : map.keySet()) {
                    aVarE.U(str, map.get(str));
                }
            }
            aVarE.U("isAENDetailSearch", "true");
            ITrafficService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ITrafficService.class);
            if (serviceInstance != null) {
                String outsideSrcApp = serviceInstance.getOutsideSrcApp();
                if (x.f(outsideSrcApp)) {
                    aVarE.U("srcApp", outsideSrcApp);
                }
                e.j("DetailPreloadManager", new Object[]{android.taobao.windvane.embed.a.c("sourceApplication = ", outsideSrcApp)});
            }
            aVarE.S(this.c);
            this.a.c(new de0.f(this), true, false, false);
        }
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1579293788") ? ((Boolean) iSurgeon.surgeon$dispatch("-1579293788", new Object[]{this})).booleanValue() : ya.b.a.a("appDetailStoreTopRecommend");
    }

    @Keep
    public void onHideTopStoreRcmd() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695808459")) {
            iSurgeon.surgeon$dispatch("1695808459", new Object[]{this});
        } else {
            this.m = false;
        }
    }

    @Keep
    public void onMiddleRcmdDisplayPosChanged(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205495716")) {
            iSurgeon.surgeon$dispatch("205495716", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
    }

    @Keep
    public void onShowTopStoreRcmd() {
        RelativeLayout relativeLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-899518288")) {
            iSurgeon.surgeon$dispatch("-899518288", new Object[]{this});
            return;
        }
        if (this.a != null && (relativeLayout = this.j) != null) {
            try {
                AHERootView childAt = ((FrameLayout) relativeLayout.getChildAt(0)).getChildAt(0);
                if (childAt instanceof AHERootView) {
                    l8.b bVar = this.q;
                    if (bVar.c() != null) {
                        bVar.c().h().F(childAt);
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (this.l && !this.m) {
            if (this.n) {
                ke.i.g("BigPic_Default_FindSimilar_Exp", new HashMap());
            } else {
                ke.i.g("BigPic_defaultviewmore", new HashMap());
            }
        }
        this.m = true;
    }
}
