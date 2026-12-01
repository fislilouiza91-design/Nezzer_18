package bb;

import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.jarvis.bean.InsertHistoryBean;
import com.alibaba.aliexpress.android.search.core.wind.NSRcmdClickResultForServerLogic;
import com.alibaba.aliexpress.android.search.core.wind.RcmdClickResultBeanForServerLogic;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.service.task.task.BusinessResult;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nWindVaneManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindVaneManager.kt\ncom/alibaba/aliexpress/android/search/core/wind/WindVaneManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n23#2,5:341\n1#3:346\n*S KotlinDebug\n*F\n+ 1 WindVaneManager.kt\ncom/alibaba/aliexpress/android/search/core/wind/WindVaneManager\n*L\n173#1:341,5\n*E\n"})
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public a f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public a f4522b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public AHEListBean f4524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public b f4526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f4527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public String f4529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public NSRcmdClickResultForServerLogic f4530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public AHEListBean f4531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public String f4532l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final HashMap<String, Boolean> f4523c = new HashMap<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final HashMap<String, InsertHistoryBean> f4533m = new HashMap<>();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final WeakReference<RecyclerView.ViewHolder> f4534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final WeakReference<AHEListBean> f4535b;

        public a(@Nullable WeakReference<RecyclerView.ViewHolder> weakReference, @NotNull WeakReference<AHEListBean> weakReference2) {
            this.f4534a = weakReference;
            this.f4535b = weakReference2;
        }

        @Nullable
        public final WeakReference<RecyclerView.ViewHolder> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "267549097") ? (WeakReference) iSurgeon.surgeon$dispatch("267549097", new Object[]{this}) : this.f4534a;
        }

        @NotNull
        public final WeakReference<AHEListBean> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "470173871") ? (WeakReference) iSurgeon.surgeon$dispatch("470173871", new Object[]{this}) : this.f4535b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1830521070")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1830521070", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.f4534a, aVar.f4534a) && i.a(this.f4535b, aVar.f4535b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-427616091")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-427616091", new Object[]{this})).intValue();
            }
            WeakReference<RecyclerView.ViewHolder> weakReference = this.f4534a;
            return this.f4535b.hashCode() + ((weakReference != null ? weakReference.hashCode() : 0) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2023254527")) {
                return (String) iSurgeon.surgeon$dispatch("2023254527", new Object[]{this});
            }
            return "HolderPosition(holder=" + this.f4534a + ", renderBean=" + this.f4535b + ')';
        }
    }

    public static void a(d dVar, String str, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-655963549")) {
            iSurgeon.surgeon$dispatch("-655963549", new Object[]{dVar, str, businessResult});
            return;
        }
        i.f(dVar, "this$0");
        if (businessResult.isSuccessful()) {
            Object data = businessResult.getData();
            i.d(data, "null cannot be cast to non-null type com.alibaba.aliexpress.android.search.core.wind.NSRcmdClickResultForServerLogic");
            dVar.f4530j = (NSRcmdClickResultForServerLogic) data;
            dVar.f4529i = str;
        }
    }

    public final void b(@NotNull AHEListBean aHEListBean, int i10, @Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "512519343")) {
            iSurgeon.surgeon$dispatch("512519343", new Object[]{this, aHEListBean, Integer.valueOf(i10), bVar});
            return;
        }
        this.f4524d = aHEListBean;
        this.f4525e = i10;
        this.f4526f = bVar;
        this.f4528h = i10;
        this.f4527g = System.currentTimeMillis();
        this.f4523c.put(aHEListBean.getItemId(), Boolean.TRUE);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337899602")) {
            iSurgeon.surgeon$dispatch("-337899602", new Object[]{this});
            return;
        }
        this.f4523c.clear();
        this.f4524d = null;
        this.f4525e = 0;
        this.f4526f = null;
        this.f4527g = 0L;
        this.f4528h = 0;
        this.f4531k = null;
        this.f4532l = null;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500104445")) {
            iSurgeon.surgeon$dispatch("1500104445", new Object[]{this});
            return;
        }
        this.f4524d = null;
        this.f4525e = 0;
        this.f4526f = null;
        this.f4527g = 0L;
    }

    @Nullable
    public final AHEListBean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1552050471") ? (AHEListBean) iSurgeon.surgeon$dispatch("-1552050471", new Object[]{this}) : this.f4524d;
    }

    @NotNull
    public final Map<String, String> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-764553485")) {
            return (Map) iSurgeon.surgeon$dispatch("-764553485", new Object[]{this});
        }
        HashMap map = new HashMap();
        String str = this.f4532l;
        if (str != null) {
            map.put("jarvisExpInfo", str);
        }
        return map;
    }

    public final boolean g(@Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1185226608")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1185226608", new Object[]{this, aHEListBean})).booleanValue();
        }
        return this.f4523c.get(aHEListBean.getItemId()) != null;
    }

    public final boolean h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-674224365")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-674224365", new Object[]{this})).booleanValue();
        }
        AHEListBean aHEListBean = this.f4524d;
        return i.a(aHEListBean != null ? aHEListBean.getItemId() : null, this.f4529i) && this.f4530j != null;
    }

    public final boolean i(@Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1101796625")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1101796625", new Object[]{this, aHEListBean})).booleanValue();
        }
        return aHEListBean.getModel().get("jarvisMap") != null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [bb.a, com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene] */
    public final void j(@Nullable AHEListBean aHEListBean, @NotNull String str, @Nullable List<n> list, @NotNull final String str2, @Nullable Map<String, String> map, @Nullable String str3, @Nullable String str4) {
        AHEListBean aHEListBean2;
        JSONObject model;
        JSONObject jSONObject;
        Map map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659154498")) {
            iSurgeon.surgeon$dispatch("-659154498", new Object[]{this, aHEListBean, str, list, str2, map, str3, str4});
            return;
        }
        this.f4531k = aHEListBean;
        if (e.f4536a.a(str)) {
            ?? aVar = new bb.a();
            String str5 = this.f4532l;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1234895287")) {
                map2 = (Map) iSurgeon2.surgeon$dispatch("1234895287", new Object[]{this, list});
            } else {
                HashMap map3 = new HashMap();
                if (list != null && this.f4524d != null && this.f4525e < list.size() && (aHEListBean2 = this.f4524d) != null && (model = aHEListBean2.getModel()) != null && (jSONObject = model.getJSONObject("jarvisMap")) != null) {
                    String jSONString = jSONObject.toJSONString();
                    i.e(jSONString, "jarvisMap.toJSONString()");
                    map3.put("currentProduct", jSONString);
                }
                String jSONString2 = JSON.toJSONString(this.f4533m);
                i.e(jSONString2, "toJSONString(insertHistoryMap)");
                map3.put("insertHistory", jSONString2);
                map3.put("currentPosition", String.valueOf(this.f4525e));
                map2 = map3;
            }
            aVar.b(str, str2, str3, str5, map, map2, str4);
            aVar.asyncRequest(new b61.b() { // from class: bb.c
                public final void onBusinessResult(BusinessResult businessResult) {
                    d.a(this.f4519a, str2, businessResult);
                }
            });
        }
    }

    public final void k(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541765246")) {
            iSurgeon.surgeon$dispatch("-541765246", new Object[]{this, aVar});
        } else {
            this.f4521a = aVar;
        }
    }

    public final void l() {
        RcmdClickResultBeanForServerLogic result;
        WeakReference<RecyclerView.ViewHolder> weakReferenceA;
        WeakReference<AHEListBean> weakReferenceB;
        WeakReference<RecyclerView.ViewHolder> weakReferenceA2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866495501")) {
            iSurgeon.surgeon$dispatch("866495501", new Object[]{this});
            return;
        }
        NSRcmdClickResultForServerLogic nSRcmdClickResultForServerLogic = this.f4530j;
        if (nSRcmdClickResultForServerLogic == null || (result = nSRcmdClickResultForServerLogic.getResult()) == null || !"float".equals(result.position)) {
            return;
        }
        JSONObject jSONObject = result.info;
        JSONArray jSONArray = result.templates;
        if (jSONObject == null || jSONArray == null) {
            return;
        }
        long longValue = jSONObject.getLongValue("delayedExposureTime");
        long jCurrentTimeMillis = this.f4527g > 0 ? System.currentTimeMillis() - this.f4527g : Long.MAX_VALUE;
        if (longValue > 0 && jCurrentTimeMillis <= longValue) {
            tb.a.f16105a.a();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1587696259")) {
            iSurgeon2.surgeon$dispatch("-1587696259", new Object[]{this, jSONObject, jSONArray});
        } else {
            AHEListBean aHEListBean = this.f4531k;
            if (aHEListBean != null) {
                HashMap<String, Object> mExtraObj = aHEListBean.getMExtraObj();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(AHEScrollableLayout.MSG_PROPERTY_data, jSONObject);
                jSONObject2.put("templates", jSONArray);
                JSONObject jSONObject3 = new JSONObject();
                b bVar = this.f4526f;
                jSONObject3.put("width", Integer.valueOf(bVar != null ? bVar.b() : 0));
                b bVar2 = this.f4526f;
                jSONObject3.put("height", Integer.valueOf(bVar2 != null ? bVar2.a() : 0));
                jSONObject2.put("itemViewSize", jSONObject3);
                mExtraObj.put("i2qInfo", jSONObject2);
                a aVar = this.f4522b;
                Object obj = (aVar == null || (weakReferenceA2 = aVar.a()) == null) ? null : (RecyclerView.ViewHolder) weakReferenceA2.get();
                a aVar2 = this.f4522b;
                AHEListBean aHEListBean2 = (aVar2 == null || (weakReferenceB = aVar2.b()) == null) ? null : weakReferenceB.get();
                if (obj != null && (obj instanceof RcmdAHEViewHolder)) {
                    ((RcmdAHEViewHolder) obj).M0();
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1548534416")) {
                        iSurgeon3.surgeon$dispatch("-1548534416", new Object[]{this, aHEListBean2});
                    } else if (aHEListBean2 != null) {
                        HashMap<String, Object> mExtraObj2 = aHEListBean2.getMExtraObj();
                        mExtraObj2.remove("i2qInfo");
                        mExtraObj2.remove("i2qAnimate");
                        mExtraObj2.remove("storage");
                    }
                }
                a aVar3 = this.f4521a;
                Object obj2 = (aVar3 == null || (weakReferenceA = aVar3.a()) == null) ? null : (RecyclerView.ViewHolder) weakReferenceA.get();
                this.f4522b = this.f4521a;
                this.f4521a = null;
                if (obj2 != null && (obj2 instanceof RcmdAHEViewHolder)) {
                    try {
                        ((RcmdAHEViewHolder) obj2).L0(jSONObject2);
                        Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(g.a(th2));
                    }
                }
            }
        }
        HashMap<String, InsertHistoryBean> map = this.f4533m;
        InsertHistoryBean insertHistoryBean = map.get("queryInfo");
        if (insertHistoryBean == null) {
            insertHistoryBean = new InsertHistoryBean();
            map.put("queryInfo", insertHistoryBean);
        }
        insertHistoryBean.times++;
        insertHistoryBean.lastPosition = this.f4528h;
        JSONObject jSONObject4 = result.jarvisExpInfo;
        this.f4532l = jSONObject4 != null ? jSONObject4.toJSONString() : null;
    }
}
