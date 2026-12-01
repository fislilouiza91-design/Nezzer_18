package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.taobao.windvane.extra.uc.v;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.ahe.holder.h.a;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.core.p4p.P4PInfo;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.android.aeaicart.ui.CartPageFragment;
import com.aliexpress.module.imagesearch.biz.realtimesearh.pipeline.nodes.ResultRenderNode;
import com.aliexpress.service.utils.x;
import com.taobao.monitor.procedure.ViewToken;
import com.taobao.opentracing.api.Span;
import com.taobao.tao.log.logger.SpanLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/holder/BaseAHEViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseAHEViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FrameLayout f6828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public nt.c f6829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public AHERootView f6838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public w8.a<?> f6839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Integer f6840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public JSONObject f6841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final e f6842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final h f6843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final kotlin.e f6844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final a f6845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6846s;

    /* JADX WARN: Type inference failed for: r4v3, types: [com.alibaba.aliexpress.android.search.core.ahe.holder.a] */
    public BaseAHEViewHolder(@NotNull FrameLayout frameLayout) {
        super(frameLayout);
        this.f6828a = frameLayout;
        this.f6835h = 1;
        this.f6836i = -1;
        this.f6842o = new e();
        h hVar = new h();
        hVar.f6874a = frameLayout;
        hVar.f6877d = hVar.new a(frameLayout);
        this.f6843p = hVar;
        this.f6844q = kotlin.f.b(new kv1.a<Context>() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder$mContext$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Context m106invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1384954591") ? (Context) iSurgeon.surgeon$dispatch("-1384954591", new Object[]{this}) : this.this$0.l0().getContext();
            }
        });
        final int i10 = 0;
        this.f6845r = new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.ahe.holder.a
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        BaseAHEViewHolder.S((BaseAHEViewHolder) this);
                        break;
                    case 1:
                        CartPageFragment.I2((CartPageFragment) this);
                        break;
                    case 2:
                        ResultRenderNode.h((ResultRenderNode) this);
                        break;
                    case 3:
                        SpanLogger.c((Span) this);
                        break;
                    default:
                        t90.h.b((kv1.a) this);
                        break;
                }
            }
        };
        this.f6846s = true;
    }

    public static void S(BaseAHEViewHolder baseAHEViewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753180205")) {
            iSurgeon.surgeon$dispatch("-1753180205", new Object[]{baseAHEViewHolder});
            return;
        }
        kotlin.jvm.internal.i.f(baseAHEViewHolder, "this$0");
        try {
            baseAHEViewHolder.B0();
        } catch (Throwable unused) {
        }
    }

    public void A0(@NotNull JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1119253233")) {
            iSurgeon.surgeon$dispatch("1119253233", new Object[]{this, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(jSONObject, "extraStatus");
        }
    }

    public final void B0() {
        JSONObject mStorage;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821762506")) {
            iSurgeon.surgeon$dispatch("-821762506", new Object[]{this});
            return;
        }
        if (this.f6838k == null || !this.f6834g || this.f6833f || !this.f6832e) {
            return;
        }
        if (a0().h() != null) {
            a0().h().F(this.f6838k);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-680543562")) {
            iSurgeon2.surgeon$dispatch("-680543562", new Object[]{this});
            return;
        }
        if (this.f6839l != null) {
            AHEListBean aHEListBeanD0 = d0();
            if (aHEListBeanD0 == null || !aHEListBeanD0.isExpose()) {
                F0(d0());
                AHEListBean aHEListBeanD1 = d0();
                if (aHEListBeanD1 != null && (mStorage = aHEListBeanD1.getMStorage()) != null) {
                    mStorage.put("isExpose", (Object) Boolean.TRUE);
                }
                AHEListBean aHEListBeanD2 = d0();
                if (aHEListBeanD2 != null) {
                    aHEListBeanD2.setExpose(true);
                }
                AHEListBean aHEListBeanD3 = d0();
                if (aHEListBeanD3 == null) {
                    return;
                }
                aHEListBeanD3.setExposed(true);
            }
        }
    }

    public final void C0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "718400668")) {
            iSurgeon.surgeon$dispatch("718400668", new Object[]{this});
            return;
        }
        if (!this.f6832e || this.f6838k == null || this.f6833f || a0() == null || a0().h() == null) {
            return;
        }
        a0().h().H(this.f6838k);
    }

    public final void D0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952970571")) {
            iSurgeon.surgeon$dispatch("-952970571", new Object[]{this});
        } else {
            this.f6828a.setVisibility(8);
        }
    }

    public final void E0(@Nullable nt.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839710015")) {
            iSurgeon.surgeon$dispatch("839710015", new Object[]{this, cVar});
        } else {
            this.f6829b = cVar;
        }
    }

    public void F0(@Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138295342")) {
            iSurgeon.surgeon$dispatch("138295342", new Object[]{this, aHEListBean});
        }
    }

    public final void G0(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590688803")) {
            iSurgeon.surgeon$dispatch("-1590688803", new Object[]{this, str});
            return;
        }
        HashMap map = new HashMap();
        if (str != null) {
            map.put(AHESnapshotModel.KEY_ERROR_MSG, str);
        }
        ke.i.t("NativeJS", "NJ_Bind_Error", map);
    }

    public final void I0() {
        AHEListBean aHEListBeanD0;
        AHEListBean aHEListBeanD1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1003900150")) {
            iSurgeon.surgeon$dispatch("-1003900150", new Object[]{this});
            return;
        }
        boolean zR0 = r0();
        a aVar = this.f6845r;
        if (zR0) {
            AHEListBean aHEListBeanD2 = d0();
            if (aHEListBeanD2 == null || !aHEListBeanD2.getRenderSuccess() || (aHEListBeanD0 = d0()) == null || !aHEListBeanD0.getPreciseAppearState() || (aHEListBeanD1 = d0()) == null || !aHEListBeanD1.getNeedExpose()) {
                return;
            }
            AHEListBean aHEListBeanD3 = d0();
            if (aHEListBeanD3 != null) {
                aHEListBeanD3.setNeedExpose(false);
            }
            this.itemView.removeCallbacks(aVar);
            this.itemView.postDelayed(aVar, 100L);
            return;
        }
        if (this.f6831d && this.f6830c && this.f6832e) {
            int sectionPosition = getSectionPosition();
            Integer num = this.f6840m;
            if (num != null && sectionPosition == num.intValue() && this.f6836i == 0) {
                return;
            }
            this.itemView.removeCallbacks(aVar);
            this.itemView.postDelayed(aVar, 100L);
            this.f6836i = 0;
        }
    }

    public final void J0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490542440")) {
            iSurgeon.surgeon$dispatch("1490542440", new Object[]{this});
            return;
        }
        this.itemView.removeCallbacks(this.f6845r);
        if (this.f6836i == 0) {
            C0();
        }
        this.f6836i = this.f6835h;
    }

    public final void K0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155071719")) {
            iSurgeon.surgeon$dispatch("155071719", new Object[]{this});
        } else if (r0()) {
            this.f6831d = true;
            I0();
        }
    }

    public final void T(@Nullable JSONObject jSONObject) {
        w9.b searchResult;
        ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap;
        JSONObject jSONObject2;
        Map<String, String> mCardModalParams;
        Map<String, String> mCardModalParams2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2114666562")) {
            iSurgeon.surgeon$dispatch("-2114666562", new Object[]{this, jSONObject});
            return;
        }
        if (this.f6841n == null || !Z(d0()) || jSONObject == null) {
            return;
        }
        try {
            e eVar = this.f6842o;
            FrameLayout frameLayout = this.f6828a;
            eVar.e(frameLayout);
            String string = jSONObject.getString("templateName");
            String string2 = jSONObject.getString("templateType");
            if (string != null && string2 != null) {
                AHEListBean aHEListBeanD0 = d0();
                if ((aHEListBeanD0 != null ? aHEListBeanD0.getMCardModalParams() : null) != null) {
                    AHEListBean aHEListBeanD1 = d0();
                    if (aHEListBeanD1 != null && (mCardModalParams2 = aHEListBeanD1.getMCardModalParams()) != null) {
                        mCardModalParams2.put("templateType", string2);
                    }
                    AHEListBean aHEListBeanD2 = d0();
                    if (aHEListBeanD2 != null && (mCardModalParams = aHEListBeanD2.getMCardModalParams()) != null) {
                        mCardModalParams.put("templateName", string);
                    }
                    JSONObject jSONObject3 = this.f6841n;
                    if (jSONObject3 != null && (jSONObject2 = jSONObject3.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) != null) {
                        jSONObject2.put("templateType", (Object) string2);
                    }
                    w8.a<?> aVarK0 = k0();
                    AHETemplateItem aHETemplateItem = (aVarK0 == null || (searchResult = aVarK0.getSearchResult()) == null || (aheTemplateMap = searchResult.getAheTemplateMap()) == null) ? null : aheTemplateMap.get(string);
                    v8.b bVar = v8.b.f16656a;
                    x0 x0VarA0 = a0();
                    w8.a<?> aVarK1 = k0();
                    AHETemplateItem aHETemplateItemH = bVar.h(x0VarA0, string, aVarK1 != null ? aVarK1.getSearchResult() : null);
                    e eVar2 = this.f6842o;
                    qb.a userContext = null;
                    Context contextH0 = h0();
                    JSONObject jSONObject4 = this.f6841n;
                    x0 x0VarA1 = a0();
                    AHERootView aHERootView = this.f6838k;
                    AHEListBean aHEListBeanD3 = d0();
                    w8.a<?> aVar = this.f6839l;
                    if (aVar != null) {
                        userContext = aVar.getUserContext();
                    }
                    eVar2.f(contextH0, jSONObject4, x0VarA1, frameLayout, aHERootView, aHEListBeanD3, aHETemplateItem, aHETemplateItemH, userContext);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public boolean U(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469962548")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1469962548", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return false;
    }

    public final void V(int i10, JSONObject jSONObject, AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562816530")) {
            iSurgeon.surgeon$dispatch("1562816530", new Object[]{this, Integer.valueOf(i10), jSONObject, aHETemplateItem});
            return;
        }
        f0<AHERootView> f0VarK = a0().k(h0(), aHETemplateItem);
        if (f0VarK.c() || f0VarK.f5124a == null) {
            if (f0VarK.a() != null) {
                v0(Integer.valueOf(i10), f0VarK.a().toString(), aHETemplateItem.name, true);
            }
            D0();
            this.f6833f = true;
            return;
        }
        AHERootView aHERootView = this.f6838k;
        FrameLayout frameLayout = this.f6828a;
        if (aHERootView != null) {
            frameLayout.removeView(aHERootView);
        }
        AHERootView aHERootView2 = f0VarK.f5124a;
        this.f6838k = aHERootView2;
        if (aHERootView2 != null) {
            aHERootView2.setTag(2131365169, this);
        }
        h hVar = this.f6843p;
        if (hVar != null) {
            hVar.a(this.f6838k);
        }
        y0(i10, jSONObject, aHETemplateItem);
        if (za.a.f17434a.p()) {
            frameLayout.addView(this.f6838k, 0);
        } else {
            frameLayout.addView(this.f6838k);
        }
        w0(jSONObject);
        o0(i10, false);
    }

    public abstract void W(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2);

    public void X(int i10, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1992756722")) {
            iSurgeon.surgeon$dispatch("-1992756722", new Object[]{this, jSONObject, Integer.valueOf(i10)});
        }
    }

    public boolean Y(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443660735")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1443660735", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return true;
    }

    public final boolean Z(@Nullable AHEListBean aHEListBean) {
        JSONObject pageInfoExtraStatus;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1451067605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1451067605", new Object[]{this, aHEListBean})).booleanValue();
        }
        String string = (aHEListBean == null || (pageInfoExtraStatus = aHEListBean.getPageInfoExtraStatus()) == null || (jSONObject = pageInfoExtraStatus.getJSONObject("modsStyle")) == null) ? null : jSONObject.getString("enableSversionMatch");
        return string != null && string.equals("true") && ya.b.f17287a.b();
    }

    @NotNull
    public final x0 a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372649590")) {
            return (x0) iSurgeon.surgeon$dispatch("1372649590", new Object[]{this});
        }
        w8.a<?> aVarK0 = k0();
        if ((aVarK0 != null ? aVarK0.getAHEEngine() : null) == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1086414131") ? (x0) iSurgeon2.surgeon$dispatch("1086414131", new Object[]{this}) : k8.b.f14397a.c();
        }
        w8.a<?> aVarK1 = k0();
        x0 aHEEngine = aVarK1 != null ? aVarK1.getAHEEngine() : null;
        kotlin.jvm.internal.i.c(aHEEngine);
        return aHEEngine;
    }

    @Nullable
    public Float b0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2031685708") ? (Float) iSurgeon.surgeon$dispatch("-2031685708", new Object[]{this, jSONObject}) : jSONObject.getFloat("cardHeightRatio");
    }

    public int c0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable RecyclerView recyclerView, @Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61905442")) {
            return ((Integer) iSurgeon.surgeon$dispatch("61905442", new Object[]{this, baseAHEViewHolder, recyclerView, aHEListBean})).intValue();
        }
        f fVar = f.f6870a;
        Context context = this.f6828a.getContext();
        w8.a<?> aVarK0 = k0();
        return fVar.a(context, aVarK0 != null ? aVarK0.getSearchResult() : null, recyclerView, baseAHEViewHolder.itemView, n0(aHEListBean), aHEListBean);
    }

    @Nullable
    public final AHEListBean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029051350")) {
            return (AHEListBean) iSurgeon.surgeon$dispatch("1029051350", new Object[]{this});
        }
        w8.a<?> aVar = this.f6839l;
        if (aVar != null) {
            return aVar.N0();
        }
        return null;
    }

    @Nullable
    public final JSONObject e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1289370343") ? (JSONObject) iSurgeon.surgeon$dispatch("1289370343", new Object[]{this}) : this.f6841n;
    }

    @NotNull
    public final ListStyle f0() {
        w9.b searchResult;
        ListStyle listStyle;
        ListStyle displayStyle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1862350553")) {
            return (ListStyle) iSurgeon.surgeon$dispatch("-1862350553", new Object[]{this});
        }
        AHEListBean aHEListBeanD0 = d0();
        if (aHEListBeanD0 != null && (displayStyle = aHEListBeanD0.getDisplayStyle()) != null) {
            return displayStyle;
        }
        w8.a<?> aVarK0 = k0();
        return (aVarK0 == null || (searchResult = aVarK0.getSearchResult()) == null || (listStyle = searchResult.getListStyle()) == null) ? ListStyle.WATERFALL : listStyle;
    }

    @Nullable
    public final AHERootView g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1897582633") ? (AHERootView) iSurgeon.surgeon$dispatch("1897582633", new Object[]{this}) : this.f6838k;
    }

    @NotNull
    public final Context h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1211168023")) {
            return (Context) iSurgeon.surgeon$dispatch("1211168023", new Object[]{this});
        }
        Object value = this.f6844q.getValue();
        kotlin.jvm.internal.i.e(value, "<get-mContext>(...)");
        return (Context) value;
    }

    public final boolean isExposureAlways() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904658007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1904658007", new Object[]{this})).booleanValue();
        }
        if (r0()) {
            return true;
        }
        return super/*com.aliexpress.anc.adapter.base.AbstractANCViewHolder*/.isExposureAlways();
    }

    public final boolean isStaggered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1863766567") ? ((Boolean) iSurgeon.surgeon$dispatch("-1863766567", new Object[]{this})).booleanValue() : this.f6846s;
    }

    @Nullable
    public final w8.a<?> j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-303034168") ? (w8.a) iSurgeon.surgeon$dispatch("-303034168", new Object[]{this}) : this.f6839l;
    }

    @Nullable
    public final w8.a<?> k0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1987012850") ? (w8.a) iSurgeon.surgeon$dispatch("1987012850", new Object[]{this}) : this.f6839l;
    }

    @NotNull
    public final ViewGroup l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-436161029") ? (ViewGroup) iSurgeon.surgeon$dispatch("-436161029", new Object[]{this}) : this.f6828a;
    }

    public boolean m0(@NotNull w8.a<?> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-281193872")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-281193872", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        return false;
    }

    public final boolean n0(@Nullable AHEListBean aHEListBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184622901")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-184622901", new Object[]{this, aHEListBean})).booleanValue();
        }
        if (aHEListBean == null) {
            return false;
        }
        return v8.b.f16656a.i(aHEListBean, f0());
    }

    public void o0(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150562357")) {
            iSurgeon.surgeon$dispatch("-150562357", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
        }
    }

    public final void onAttachedStateChange(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "134476827")) {
            iSurgeon.surgeon$dispatch("134476827", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super/*com.aliexpress.anc.adapter.base.AbstractVH*/.onAttachedStateChange(z10);
        if (z10) {
            s0();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1312335784")) {
            iSurgeon2.surgeon$dispatch("1312335784", new Object[]{this});
            return;
        }
        this.f6834g = false;
        if (!r0()) {
            C0();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-794789140")) {
            iSurgeon3.surgeon$dispatch("-794789140", new Object[]{this});
        } else if (r0()) {
            this.f6831d = false;
            this.f6830c = false;
            J0();
        }
    }

    public final void onViewWillAppear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1281400856")) {
            iSurgeon.surgeon$dispatch("-1281400856", new Object[]{this});
        } else {
            super.onViewWillAppear();
        }
    }

    public final void onViewWillDisappear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2015912502")) {
            iSurgeon.surgeon$dispatch("-2015912502", new Object[]{this});
        } else {
            super.onViewWillDisappear();
        }
    }

    public void onVisibleChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-987616702")) {
            iSurgeon.surgeon$dispatch("-987616702", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super.onVisibleChanged(z10);
        if (r0()) {
            if (z10) {
                this.f6830c = true;
                AHEListBean aHEListBeanD0 = d0();
                if (aHEListBeanD0 != null) {
                    aHEListBeanD0.setPreciseAppearState(true);
                }
                I0();
                return;
            }
            this.f6830c = false;
            AHEListBean aHEListBeanD1 = d0();
            if (aHEListBeanD1 != null) {
                aHEListBeanD1.setPreciseAppearState(false);
            }
            J0();
        }
    }

    public boolean p0(@NotNull AHETemplateItem aHETemplateItem, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133721059")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2133721059", new Object[]{this, aHETemplateItem, Integer.valueOf(i10)})).booleanValue();
        }
        return false;
    }

    public boolean r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1964987019")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1964987019", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public void s0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1633440315")) {
            iSurgeon.surgeon$dispatch("-1633440315", new Object[]{this});
            return;
        }
        this.f6834g = true;
        if (!r0()) {
            B0();
        }
        K0();
    }

    public final void setStaggered(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346376213")) {
            iSurgeon.surgeon$dispatch("-346376213", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f6846s = z10;
        }
    }

    public void t0(@NotNull Context context, int i10, @NotNull w8.a<?> aVar) {
        JSONObject jSONObject;
        P4PInfo p4PInfo;
        String str;
        w9.b searchResult;
        ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap;
        Map<String, String> mCardModalParams;
        JSONObject jSONObject2;
        long jA;
        h hVar = this.f6843p;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656430199")) {
            iSurgeon.surgeon$dispatch("656430199", new Object[]{this, context, Integer.valueOf(i10), aVar});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(aVar, "item");
        try {
            AHEListBean aHEListBeanN0 = aVar.N0();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-450993491")) {
                p4PInfo = (P4PInfo) iSurgeon2.surgeon$dispatch("-450993491", new Object[]{this, aHEListBeanN0});
            } else if (aHEListBeanN0 == null || (jSONObject = aHEListBeanN0.getModel().getJSONObject("p4p")) == null) {
                p4PInfo = null;
            } else {
                P4PInfo p4PInfo2 = new P4PInfo();
                p4PInfo2.sessionId = jSONObject.getString("sessionId");
                p4PInfo = p4PInfo2;
            }
            if (p4PInfo != null) {
                AHEListBean aHEListBeanN1 = aVar.N0();
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1203246498")) {
                    jA = ((Long) iSurgeon3.surgeon$dispatch("-1203246498", new Object[]{this, aHEListBeanN1})).longValue();
                } else {
                    jA = aHEListBeanN1 == null ? 0L : ma.a.a(aHEListBeanN1.getModel());
                }
                ma.b.a(p4PInfo, jA);
            }
            if (m0(aVar) || this.f6839l != aVar) {
                this.f6839l = aVar;
                boolean zN0 = n0(aVar.N0());
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : new StaggeredGridLayoutManager.LayoutParams(layoutParams)).setFullSpan(zN0);
                if (za.a.f17434a.p()) {
                    hVar.f(this.f6829b, aVar, getSectionPosition());
                    if (hVar.b()) {
                        return;
                    }
                }
                x0(i10, aVar, zN0);
                K0();
                boolean Z = Z(aVar.N0());
                FrameLayout frameLayout = this.f6828a;
                e eVar = this.f6842o;
                if (Z) {
                    JSONObject jSONObject3 = this.f6841n;
                    if ((jSONObject3 != null ? jSONObject3.getJSONObject("injectedData") : null) != null) {
                        JSONObject jSONObject4 = this.f6841n;
                        if (x.f((jSONObject4 == null || (jSONObject2 = jSONObject4.getJSONObject("injectedData")) == null) ? null : jSONObject2.getString("productId"))) {
                            try {
                                eVar.e(frameLayout);
                                AHEListBean aHEListBeanN2 = aVar.N0();
                                if (aHEListBeanN2 == null || (mCardModalParams = aHEListBeanN2.getMCardModalParams()) == null || (str = mCardModalParams.get("templateName")) == null) {
                                    str = null;
                                }
                                if (str != null) {
                                    w8.a<?> aVarK0 = k0();
                                    AHETemplateItem aHETemplateItem = (aVarK0 == null || (searchResult = aVarK0.getSearchResult()) == null || (aheTemplateMap = searchResult.getAheTemplateMap()) == null) ? null : aheTemplateMap.get(str);
                                    v8.b bVar = v8.b.f16656a;
                                    x0 x0VarA0 = a0();
                                    w8.a<?> aVarK1 = k0();
                                    AHETemplateItem aHETemplateItemH = bVar.h(x0VarA0, str, aVarK1 != null ? aVarK1.getSearchResult() : null);
                                    e eVar2 = this.f6842o;
                                    Context contextH0 = h0();
                                    JSONObject jSONObject5 = this.f6841n;
                                    x0 x0VarA1 = a0();
                                    AHERootView aHERootView = this.f6838k;
                                    AHEListBean aHEListBeanN3 = aVar.N0();
                                    w8.a<?> aVar2 = this.f6839l;
                                    eVar2.f(contextH0, jSONObject5, x0VarA1, frameLayout, aHERootView, aHEListBeanN3, aHETemplateItem, aHETemplateItemH, aVar2 != null ? aVar2.getUserContext() : null);
                                    return;
                                }
                                return;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                return;
                            }
                        }
                    }
                }
                eVar.e(frameLayout);
            }
        } catch (Exception e11) {
            if (aVar.N0() != null) {
                e11.getMessage();
            }
            G0(e11.getMessage());
        }
    }

    @Nullable
    public JSONObject u0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable AHEListBean aHEListBean, int i10, boolean z10, @NotNull ListStyle listStyle) {
        l8.a viewAdapter;
        w9.b searchResult;
        w9.b searchResult2;
        w9.b searchResult3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1241676988")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("1241676988", new Object[]{this, baseAHEViewHolder, aHEListBean, Integer.valueOf(i10), Boolean.valueOf(z10), listStyle});
        }
        kotlin.jvm.internal.i.f(listStyle, "listStyle");
        if (aHEListBean == null) {
            return null;
        }
        w8.a<?> aVar = this.f6839l;
        RecyclerView recyclerView = (aVar == null || (searchResult3 = aVar.getSearchResult()) == null) ? null : searchResult3.getRecyclerView();
        this.f6837j = c0(baseAHEViewHolder, recyclerView, aHEListBean);
        View view = baseAHEViewHolder.itemView;
        w8.a<?> aVar2 = this.f6839l;
        y9.b<?> dataSource = (aVar2 == null || (searchResult2 = aVar2.getSearchResult()) == null) ? null : searchResult2.getDataSource();
        int i11 = this.f6837j;
        w8.a<?> aVar3 = this.f6839l;
        String pageName = (aVar3 == null || (searchResult = aVar3.getSearchResult()) == null) ? null : searchResult.getPageName();
        if (pageName == null) {
            pageName = CodeInputView.EMPTY_TEXT;
        }
        String str = pageName;
        w8.a<?> aVar4 = this.f6839l;
        w9.b searchResult4 = aVar4 != null ? aVar4.getSearchResult() : null;
        w8.a<?> aVarK0 = k0();
        JSONObject jSONObjectD = v8.b.f16656a.d(new q(aHEListBean, i10, listStyle, view, dataSource, recyclerView, i11, str, searchResult4, (aVarK0 == null || (viewAdapter = aVarK0.getViewAdapter()) == null) ? null : Boolean.valueOf(viewAdapter.d())), new BaseAHEViewHolder$onCreateInitData$extraStatus$1(this));
        if (Y(i10)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1597079030")) {
                iSurgeon2.surgeon$dispatch("1597079030", new Object[]{this, jSONObjectD});
            } else if (jSONObjectD != null) {
                if (jSONObjectD.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status) == null) {
                    jSONObjectD.put(AHEScrollableLayout.MSG_PROPERTY_status, new JSONObject());
                }
                JSONObject jSONObject = jSONObjectD.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status);
                JSONObject jSONObject2 = jSONObject != null ? jSONObject.getJSONObject("transform") : null;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = jSONObjectD.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status);
                    if (jSONObject3 != null) {
                        jSONObject3.put("transform", (Object) jSONObject2);
                    }
                }
                jSONObject2.put("isFadeIn", "1");
            }
        }
        A0(jSONObjectD);
        return jSONObjectD;
    }

    public final void v0(@Nullable Integer num, @Nullable String str, @Nullable String str2, boolean z10) {
        String pageName;
        kv1.l<rb.d, kotlin.l> format;
        w9.b searchResult;
        w9.b searchResult2;
        w9.b searchResult3;
        w9.b searchResult4;
        w9.b searchResult5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564299032")) {
            iSurgeon.surgeon$dispatch("-564299032", new Object[]{this, str, str2, num, Boolean.valueOf(z10)});
            return;
        }
        w8.a<?> aVarK0 = k0();
        if (aVarK0 == null || (searchResult5 = aVarK0.getSearchResult()) == null || (pageName = searchResult5.getPageName()) == null) {
            pageName = "ProductList";
        }
        StringBuilder sbB = v.b(str, " , ");
        sbB.append(new Pair("position", String.valueOf(num.intValue())));
        sbB.append(" ,aheTemplateMap = ");
        w8.a<?> aVarK1 = k0();
        String bizType = null;
        sbB.append((aVarK1 == null || (searchResult4 = aVarK1.getSearchResult()) == null) ? null : searchResult4.getAheTemplateMap());
        sbB.append(" , originTemplates = ");
        w8.a<?> aVarK2 = k0();
        sbB.append((aVarK2 == null || (searchResult3 = aVarK2.getSearchResult()) == null) ? null : searchResult3.getTemplates());
        String string = sbB.toString();
        w8.a<?> aVarK3 = k0();
        sb.a.C0186a.b(30002, 2, pageName, string, i0.g(new Pair[]{new Pair("scenario", (aVarK3 == null || (searchResult2 = aVarK3.getSearchResult()) == null) ? null : searchResult2.getBizType()), new Pair("renderType", z10 ? "aheRenderError" : "renderWaterfallFlow"), new Pair("message", str2 == null ? "null" : str2)}));
        this.f6833f = true;
        w8.a<?> aVarK4 = k0();
        if (aVarK4 == null || (format = aVarK4.getFormat()) == null) {
            return;
        }
        w8.a<?> aVarK5 = k0();
        if (aVarK5 != null && (searchResult = aVarK5.getSearchResult()) != null) {
            bizType = searchResult.getBizType();
        }
        format.invoke(new rb.d(SearchEventType.SEARCH_PRODUCT_RENDER_FAIL, null, null, new Object[]{str, str2, num, bizType}, 6));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    public void w0(@Nullable JSONObject jSONObject) {
        int iFloatValue;
        JSONObject model;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-520504924")) {
            iSurgeon.surgeon$dispatch("-520504924", new Object[]{this, jSONObject});
            return;
        }
        if (r0()) {
            I0();
        } else {
            B0();
        }
        AHEListBean aHEListBeanD0 = d0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1841785491")) {
            iFloatValue = ((Integer) iSurgeon2.surgeon$dispatch("1841785491", new Object[]{this, aHEListBeanD0})).intValue();
        } else {
            JSONObject jSONObject2 = (aHEListBeanD0 == null || (model = aHEListBeanD0.getModel()) == null) ? null : model.getJSONObject("extraInfo");
            if (jSONObject2 == null || this.f6837j <= 0) {
                iFloatValue = -2;
            } else {
                try {
                    Float fB0 = b0(jSONObject2);
                    if (fB0 != null && fB0.floatValue() > 0.0f && fB0.floatValue() <= 2.0f) {
                        iFloatValue = (int) (fB0.floatValue() * this.f6837j);
                    } else {
                        iFloatValue = -2;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1581497197")) {
            iSurgeon3.surgeon$dispatch("1581497197", new Object[]{this, Integer.valueOf(iFloatValue)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = iFloatValue;
        this.itemView.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x0(int i10, w8.a<?> aVar, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561039663")) {
            iSurgeon.surgeon$dispatch("-561039663", new Object[]{this, Integer.valueOf(i10), aVar, Boolean.valueOf(z10)});
            return;
        }
        this.f6832e = false;
        this.f6833f = false;
        this.f6840m = Integer.valueOf(i10);
        JSONObject jSONObjectU0 = u0(this, aVar.N0(), i10, z10, f0());
        this.f6841n = jSONObjectU0;
        X(i10, jSONObjectU0);
        if (this.f6841n == null) {
            return;
        }
        v8.b bVar = v8.b.f16656a;
        x0 x0VarA0 = a0();
        AHEListBean aHEListBeanN0 = aVar.N0();
        String templateName = aHEListBeanN0 != null ? aHEListBeanN0.getTemplateName() : null;
        w8.a<?> aVar2 = this.f6839l;
        AHETemplateItem aHETemplateItemH = bVar.h(x0VarA0, templateName, aVar2 != null ? aVar2.getSearchResult() : null);
        if (aHETemplateItemH == null) {
            D0();
            StringBuilder sb2 = new StringBuilder("template is empty,templateName = ");
            AHEListBean aHEListBeanN1 = aVar.N0();
            sb2.append(aHEListBeanN1 != null ? aHEListBeanN1.getTemplateName() : null);
            String string = sb2.toString();
            AHEListBean aHEListBeanN2 = aVar.N0();
            v0(Integer.valueOf(i10), string, aHEListBeanN2 != null ? aHEListBeanN2.getTemplateName() : null, false);
            this.f6833f = true;
            return;
        }
        if (this.f6838k != null) {
            JSONObject jSONObject = this.f6841n;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1814545911")) {
                iSurgeon2.surgeon$dispatch("1814545911", new Object[]{this, Integer.valueOf(i10), jSONObject, aHETemplateItemH});
                return;
            } else {
                y0(i10, jSONObject, aHETemplateItemH);
                w0(jSONObject);
                return;
            }
        }
        JSONObject jSONObject2 = this.f6841n;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-407747008")) {
            iSurgeon3.surgeon$dispatch("-407747008", new Object[]{this, Integer.valueOf(i10), jSONObject2, aHETemplateItemH});
        } else {
            boolean zP0 = p0(aHETemplateItemH, i10);
            FrameLayout frameLayout = this.f6828a;
            if (zP0) {
                AHERootView aHERootView = this.f6838k;
                if (aHERootView != null) {
                    frameLayout.removeView(aHERootView);
                }
                com.alibaba.aliexpress.android.search.core.monitor.optimize.b bVarC = com.alibaba.aliexpress.android.search.core.monitor.optimize.c.f7073a.c(i10, aHETemplateItemH.name + i10, true);
                AHERootView aHERootViewA = bVarC != null ? bVarC.a() : null;
                this.f6838k = aHERootViewA;
                if (aHERootViewA != null) {
                    aHERootViewA.setTag(2131365169, this);
                    this.f6832e = true;
                    AHEListBean aHEListBeanD0 = d0();
                    if (aHEListBeanD0 != null) {
                        aHEListBeanD0.setRenderSuccess(true);
                    }
                    this.f6834g = true;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-1685658378")) {
                        iSurgeon4.surgeon$dispatch("-1685658378", new Object[]{this});
                    } else {
                        frameLayout.setVisibility(0);
                    }
                    frameLayout.addView(this.f6838k);
                    w0(jSONObject2);
                    o0(i10, true);
                } else {
                    V(i10, jSONObject2, aHETemplateItemH);
                }
            } else if (U(i10)) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-838872011")) {
                    iSurgeon5.surgeon$dispatch("-838872011", new Object[]{this, Integer.valueOf(i10), jSONObject2, aHETemplateItemH});
                } else {
                    ImageView imageView = new ImageView(frameLayout.getContext());
                    w8.a<?> aVarK0 = k0();
                    if (aVarK0 == null) {
                        aVarK0 = null;
                    }
                    w9.b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
                    imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) (f.f6870a.b(this.itemView.getContext(), searchResult, searchResult != null ? searchResult.getRecyclerView() : null, this.itemView, false) * 1.41f)));
                    imageView.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
                    imageView.setBackgroundColor(0);
                    dh0.f.j(imageView);
                    if (dh0.f.d()) {
                        imageView.setImageResource(2131232448);
                    } else {
                        imageView.setImageResource(2131232447);
                    }
                    frameLayout.addView(imageView);
                }
            } else {
                V(i10, jSONObject2, aHETemplateItemH);
            }
        }
        AHERootView aHERootView2 = this.f6838k;
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1126251793")) {
            iSurgeon6.surgeon$dispatch("1126251793", new Object[]{this, aHERootView2});
        } else if (bVar.c(d0(), h0())) {
            y8.a.f17238a.b(aHERootView2);
        }
        v8.c.f16657a.a(this.f6838k);
    }

    public final void y0(int i10, @Nullable JSONObject jSONObject, @NotNull AHETemplateItem aHETemplateItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737029480")) {
            iSurgeon.surgeon$dispatch("-1737029480", new Object[]{this, Integer.valueOf(i10), jSONObject, aHETemplateItem});
            return;
        }
        AHERootView aHERootView = this.f6838k;
        if (aHERootView != null) {
            aHERootView.setTag(2131365169, this);
        }
        AHERenderOptions.a aVar = new AHERenderOptions.a();
        w8.a<?> aVar2 = this.f6839l;
        AHERenderOptions aHERenderOptionsA = aVar.j(aVar2 != null ? aVar2.getUserContext() : null).a();
        if (this.f6838k != null && za.a.f17434a.p()) {
            h hVar = this.f6843p;
            aHERenderOptionsA.o(hVar != null ? hVar.e() : null);
        }
        AHERootView aHERootView2 = this.f6838k;
        if (aHERootView2 != null) {
            aHERootView2.setAHETemplateItem(aHETemplateItem);
        }
        f0<AHERootView> f0VarS = a0().s(h0(), jSONObject, this.f6838k, i10, aHERenderOptionsA);
        kotlin.jvm.internal.i.e(f0VarS, "getAHEEngine().renderTem…        options\n        )");
        if (f0VarS.c()) {
            if (f0VarS.a() != null) {
                v0(Integer.valueOf(i10), f0VarS.a().toString(), aHETemplateItem.name, true);
            }
            D0();
            return;
        }
        this.f6832e = true;
        AHEListBean aHEListBeanD0 = d0();
        if (aHEListBeanD0 != null) {
            aHEListBeanD0.setRenderSuccess(true);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1685658378")) {
            iSurgeon2.surgeon$dispatch("-1685658378", new Object[]{this});
        } else {
            this.f6828a.setVisibility(0);
        }
    }

    public void z0(@Nullable HashMap map) {
        AHEListBean aHEListBeanD0;
        HashMap<String, Object> mExtraObj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "302659545")) {
            iSurgeon.surgeon$dispatch("302659545", new Object[]{this, map});
        } else {
            if (this.f6839l == null || (aHEListBeanD0 = d0()) == null || (mExtraObj = aHEListBeanD0.getMExtraObj()) == null) {
                return;
            }
            mExtraObj.putAll(map);
        }
    }
}
