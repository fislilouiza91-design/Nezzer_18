package com.alibaba.aliexpress.android.search.widget;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.g0;
import androidx.p002lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.AeSearchBarActionPointDTO;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.CommonTraceInfo;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ImageBean;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShaddingTextStyle;
import com.alibaba.aliexpress.android.search.core.searchbox.bean.ShadingDTO;
import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.aliexpress.android.search.util.widget.loop.LoopLinearLayoutManager;
import com.alibaba.aliexpress.android.search.util.widget.loop.LoopRecyclerView;
import com.alibaba.aliexpress.android.service.SearchServiceImpl;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.OrderConfirmReceiptGoodsDialog;
import com.aliexpress.module.global.payment.test.AEFrontPaymentTestFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.search.service.ISearchService;
import com.aliexpress.module.search.service.widget.ISearchBox;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.w.library.page.bonus.fragment.BonusContainerFragment;
import com.ut.mini.UTAnalytics;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/alibaba/aliexpress/android/search/widget/CommonSearchBox;", "Lcom/aliexpress/module/search/service/widget/ISearchBox;", "Landroidx/lifecycle/i;", "Loa/a;", "a", "b", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCommonSearchBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonSearchBox.kt\ncom/alibaba/aliexpress/android/search/widget/CommonSearchBox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,652:1\n1#2:653\n*E\n"})
public final class CommonSearchBox implements ISearchBox, androidx.p002lifecycle.i, oa.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final b f7556v = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final HashMap f7557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f7558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f7559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Boolean f7560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final HashMap f7561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ViewGroup f7562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final TextView f7563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final View f7564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final LoopRecyclerView f7565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final LinearLayout f7566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public k f7567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final RemoteImageView f7568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final RemoteImageView f7569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public AeSearchBarActionPointDTO f7570n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public List<AeSearchBarActionPointDTO> f7571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final AEIconFontView f7572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7575s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7576t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7577u;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public FragmentActivity f7578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public ViewGroup f7579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final HashMap f7580c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final HashMap f7581d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public String f7582e = CommonSearchBox.f7556v.a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public String f7583f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public Boolean f7584g;

        @Nullable
        public final ISearchBox a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1405118170")) {
                return (ISearchBox) iSurgeon.surgeon$dispatch("-1405118170", new Object[]{this});
            }
            FragmentActivity fragmentActivity = this.f7578a;
            if (fragmentActivity == null) {
                ph.e.i("CommonSearchBox", "context should not be null");
                return null;
            }
            ViewGroup viewGroup = this.f7579b;
            if (viewGroup != null) {
                return new CommonSearchBox(fragmentActivity, viewGroup, this.f7580c, this.f7582e, this.f7583f, this.f7584g, this.f7581d);
            }
            ph.e.i("CommonSearchBox", "parent should not be null");
            return null;
        }

        @NotNull
        public final a b(@Nullable String str, @Nullable String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1028009599")) {
                return (a) iSurgeon.surgeon$dispatch("1028009599", new Object[]{this, str, str2});
            }
            this.f7581d.put(str, str2);
            return this;
        }

        @NotNull
        public final a c(@Nullable FragmentActivity fragmentActivity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1967839938")) {
                return (a) iSurgeon.surgeon$dispatch("1967839938", new Object[]{this, fragmentActivity});
            }
            this.f7578a = fragmentActivity;
            return this;
        }

        @NotNull
        public final a d() {
            Boolean bool = Boolean.TRUE;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1994229956")) {
                return (a) iSurgeon.surgeon$dispatch("-1994229956", new Object[]{this, bool});
            }
            this.f7584g = bool;
            return this;
        }

        @NotNull
        public final a e(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489748305")) {
                return (a) iSurgeon.surgeon$dispatch("489748305", new Object[]{this, str});
            }
            if (str != null) {
                this.f7580c.put("itemId", str);
            }
            return this;
        }

        @NotNull
        public final a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1107899615")) {
                return (a) iSurgeon.surgeon$dispatch("-1107899615", new Object[]{this, "detail"});
            }
            this.f7580c.put("osf", "detail");
            return this;
        }

        @NotNull
        public final a g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "147475237")) {
                return (a) iSurgeon.surgeon$dispatch("147475237", new Object[]{this, "Page_ProductDetail"});
            }
            this.f7583f = "Page_ProductDetail";
            return this;
        }

        @NotNull
        public final a h(@Nullable ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-970474262")) {
                return (a) iSurgeon.surgeon$dispatch("-970474262", new Object[]{this, viewGroup});
            }
            this.f7579b = viewGroup;
            return this;
        }

        @NotNull
        public final a i(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1206303954")) {
                return (a) iSurgeon.surgeon$dispatch("1206303954", new Object[]{this, str});
            }
            this.f7582e = str;
            return this;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "828551737") ? (String) iSurgeon.surgeon$dispatch("828551737", new Object[]{this}) : "style_default";
        }
    }

    public CommonSearchBox(@Nullable FragmentActivity fragmentActivity, @Nullable ViewGroup viewGroup, @NotNull HashMap map, @NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull HashMap map2) {
        kotlin.jvm.internal.i.f(map, "extraParams");
        kotlin.jvm.internal.i.f(str, "style");
        kotlin.jvm.internal.i.f(map2, "spmParams");
        this.f7557a = map;
        this.f7558b = str;
        this.f7559c = str2;
        this.f7560d = bool;
        this.f7561e = map2;
        final int i10 = 0;
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(2131560825, viewGroup, false);
        kotlin.jvm.internal.i.d(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        this.f7562f = viewGroup2;
        dh0.f.j(viewGroup2);
        if (g0.b(fragmentActivity)) {
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "context as LifecycleOwner).lifecycle");
            lifecycle.a(this);
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2066302528")) {
            iSurgeon.surgeon$dispatch("2066302528", new Object[]{this});
        } else {
            View viewFindViewById = viewGroup2.findViewById(2131366252);
            this.f7563g = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
            this.f7564h = viewGroup2.findViewById(2131366052);
            View viewFindViewById2 = viewGroup2.findViewById(2131366253);
            this.f7565i = viewFindViewById2 instanceof LoopRecyclerView ? (LoopRecyclerView) viewFindViewById2 : null;
            View viewFindViewById3 = viewGroup2.findViewById(2131362544);
            this.f7566j = viewFindViewById3 instanceof LinearLayout ? (LinearLayout) viewFindViewById3 : null;
            View viewFindViewById4 = viewGroup2.findViewById(2131365822);
            this.f7568l = viewFindViewById4 instanceof RemoteImageView ? (RemoteImageView) viewFindViewById4 : null;
            View viewFindViewById5 = viewGroup2.findViewById(2131364525);
            this.f7569m = viewFindViewById5 instanceof RemoteImageView ? (RemoteImageView) viewFindViewById5 : null;
            View viewFindViewById6 = viewGroup2.findViewById(2131364530);
            this.f7572p = viewFindViewById6 instanceof AEIconFontView ? (AEIconFontView) viewFindViewById6 : null;
            View view = this.f7564h;
            if (view != null) {
                view.setOnClickListener(new com.alibaba.aliexpress.android.search.widget.a(this, 0));
            }
            if (str.equals("style_red")) {
                RemoteImageView remoteImageView = this.f7568l;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(0);
                }
                RemoteImageView remoteImageView2 = this.f7569m;
                if (remoteImageView2 != null) {
                    remoteImageView2.setVisibility(8);
                }
                viewGroup2.setBackgroundResource(2131231341);
            }
            String str3 = (String) map.get("osf");
            if (str3 != null && "detail".equals(str3) && (xa.g.d() || xa.g.e() || xa.g.c())) {
                RemoteImageView remoteImageView3 = this.f7569m;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(8);
                }
                AEIconFontView aEIconFontView = this.f7572p;
                if (aEIconFontView != null) {
                    aEIconFontView.setVisibility(0);
                }
                if (xa.g.c()) {
                    viewGroup2.setBackgroundResource(2131230884);
                } else {
                    viewGroup2.setBackgroundResource(2131233901);
                }
            }
            LinearLayout linearLayout = this.f7566j;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RemoteImageView remoteImageView4 = this.f7569m;
            if (remoteImageView4 != null) {
                remoteImageView4.setVisibility(8);
            }
            AEIconFontView aEIconFontView2 = this.f7572p;
            if (aEIconFontView2 != null) {
                aEIconFontView2.setVisibility(8);
            }
            View viewFindViewById7 = viewGroup2.findViewById(2131365435);
            viewFindViewById7 = viewFindViewById7 == null ? null : viewFindViewById7;
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.f7566j;
            if (linearLayout2 != null) {
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.widget.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i10) {
                            case 0:
                                CommonSearchBox.d((CommonSearchBox) this, view2);
                                break;
                            case 1:
                                OrderConfirmReceiptGoodsDialog.G2((OrderConfirmReceiptGoodsDialog) this, view2);
                                break;
                            case 2:
                                com.aliexpress.module.cart.dynamic_island.g.H2((com.aliexpress.module.cart.dynamic_island.g) this, view2);
                                break;
                            case 3:
                                AEFrontPaymentTestFragment.L2((AEFrontPaymentTestFragment) this, view2);
                                break;
                            case 4:
                                KRHomeFragmentV5.W2((KRHomeFragmentV5) this, view2);
                                break;
                            case 5:
                                BonusContainerFragment.J2((BonusContainerFragment) this, view2);
                                break;
                            default:
                                SkyPasskeyCreateAccountFragment.U2((SkyPasskeyCreateAccountFragment) this, view2);
                                break;
                        }
                    }
                });
            }
            if (str.equals("style_grey")) {
                viewGroup2.setBackgroundResource(2131233900);
            } else if (str.equals("style_detail_v1")) {
                View view2 = this.f7564h;
                if (view2 != null) {
                    view2.setBackgroundResource(2131231353);
                }
                TextView textView = this.f7563g;
                if (textView != null) {
                    textView.setTextColor(Color.parseColor("#666666"));
                }
            } else if (str.equals("style_half")) {
                View view3 = this.f7564h;
                if (view3 != null) {
                    view3.setBackgroundResource(2131231356);
                }
                AEIconFontView aEIconFontView3 = this.f7572p;
                if (aEIconFontView3 != null) {
                    aEIconFontView3.setVisibility(0);
                }
                RemoteImageView remoteImageView5 = this.f7569m;
                if (remoteImageView5 != null) {
                    remoteImageView5.setVisibility(8);
                }
                LinearLayout linearLayout3 = this.f7566j;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                View viewFindViewById8 = viewGroup2.findViewById(2131365435);
                viewFindViewById8 = viewFindViewById8 == null ? null : viewFindViewById8;
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(0);
                }
            }
        }
        g();
        ke.i.f(str2, "SearchBox_Exposure", new HashMap());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1584320762")) {
            iSurgeon2.surgeon$dispatch("-1584320762", new Object[]{this, fragmentActivity, viewGroup});
            return;
        }
        try {
            HashMap map3 = new HashMap();
            String str4 = CodeInputView.EMPTY_TEXT;
            map3.put("pageName", str2 == null ? CodeInputView.EMPTY_TEXT : str2);
            String packageName = fragmentActivity != null ? fragmentActivity.getPackageName() : null;
            if (packageName != null) {
                str4 = packageName;
            }
            map3.put("context", str4);
            map3.put("parent", String.valueOf(viewGroup));
            ke.i.t("Page_ANC_SearchBox", "ANC_CommonSearchBox", map3);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void c(CommonSearchBox commonSearchBox, View view) {
        CommonTraceInfo commonTraceInfo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941044840")) {
            iSurgeon.surgeon$dispatch("1941044840", new Object[]{commonSearchBox, view});
            return;
        }
        kotlin.jvm.internal.i.f(commonSearchBox, "this$0");
        kotlin.jvm.internal.i.f(view, "view");
        Context context = view.getContext();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-466363723")) {
            iSurgeon2.surgeon$dispatch("-466363723", new Object[]{commonSearchBox, context});
            return;
        }
        if (context != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(SearchActivity.KEY_BACK_RELOAD_HINT, false);
            HashMap map = commonSearchBox.f7557a;
            if (map.get("osf") != null) {
                bundle.putString("osf", (String) map.get("osf"));
            }
            if (map.get("selectedSwitches") != null) {
                bundle.putString("selectedSwitches", (String) map.get("selectedSwitches"));
            }
            bundle.putString("commonTransferData", JSON.toJSONString(map));
            Nav.d(context).C(bundle).z("https://m.aliexpress.com/app/search.htm");
        }
        try {
            HashMap map2 = new HashMap();
            AeSearchBarActionPointDTO aeSearchBarActionPointDTO = commonSearchBox.f7570n;
            if (aeSearchBarActionPointDTO != null && (commonTraceInfo = aeSearchBarActionPointDTO.traceInfo) != null) {
                Map<String, String> map3 = commonTraceInfo.click;
                if (map3 != null) {
                    map2.putAll(map3);
                }
                JSONObject jSONObject = commonTraceInfo.utLogMap;
                if (jSONObject != null) {
                    map2.put("utLogMap", CodeInputView.EMPTY_TEXT + jSONObject);
                }
            }
            String str = (String) commonSearchBox.f7561e.get("searchbarSpm");
            if (str != null) {
            }
            ke.i.F(commonSearchBox.f7559c, "ClickSeachBox", map2);
        } catch (Exception unused) {
        }
    }

    public static void d(CommonSearchBox commonSearchBox, View view) {
        AeSearchBarActionPointDTO aeSearchBarActionPointDTO;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "731802601")) {
            iSurgeon.surgeon$dispatch("731802601", new Object[]{commonSearchBox, view});
            return;
        }
        kotlin.jvm.internal.i.f(commonSearchBox, "this$0");
        List<AeSearchBarActionPointDTO> list = commonSearchBox.f7571o;
        if (list != null) {
            LoopRecyclerView loopRecyclerView = commonSearchBox.f7565i;
            RecyclerView.LayoutManager layoutManager = loopRecyclerView != null ? loopRecyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iFindFirstVisibleItemPosition = linearLayoutManager != null ? linearLayoutManager.findFirstVisibleItemPosition() : 0;
            List<AeSearchBarActionPointDTO> list2 = commonSearchBox.f7571o;
            aeSearchBarActionPointDTO = list.get(iFindFirstVisibleItemPosition % (list2 != null ? list2.size() : 1));
        } else {
            aeSearchBarActionPointDTO = null;
        }
        commonSearchBox.k(true);
        oa.b bVar = oa.b.f15047a;
        HashMap map = commonSearchBox.f7557a;
        if (aeSearchBarActionPointDTO == null) {
            LinearLayout linearLayout = commonSearchBox.f7566j;
            bVar.b(linearLayout != null ? linearLayout.getContext() : null, commonSearchBox.f7559c, map, aeSearchBarActionPointDTO);
        } else {
            String str = aeSearchBarActionPointDTO.query;
            LinearLayout linearLayout2 = commonSearchBox.f7566j;
            bVar.a(linearLayout2 != null ? linearLayout2.getContext() : null, str, map);
        }
    }

    @Override // oa.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1855621323")) {
            iSurgeon.surgeon$dispatch("1855621323", new Object[]{this});
        }
    }

    @Override // oa.a
    public final void b(@Nullable JSONObject jSONObject) {
        ShadingDTO shadingDTO;
        List<AeSearchBarActionPointDTO> querys;
        Object obj;
        Context context;
        TextView textView = this.f7563g;
        LoopRecyclerView loopRecyclerView = this.f7565i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435710336")) {
            iSurgeon.surgeon$dispatch("1435710336", new Object[]{this, jSONObject});
            return;
        }
        if (this.f7573q || jSONObject == null || (shadingDTO = (ShadingDTO) JSON.toJavaObject(jSONObject, ShadingDTO.class)) == null || (querys = shadingDTO.getQuerys()) == null || querys.isEmpty()) {
            return;
        }
        if (querys.size() > 1 && !f()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "354538807")) {
                iSurgeon2.surgeon$dispatch("354538807", new Object[]{this, querys});
                return;
            }
            this.f7571o = querys;
            if (loopRecyclerView == null || (context = loopRecyclerView.getContext()) == null) {
                return;
            }
            if (loopRecyclerView != null) {
                loopRecyclerView.setLayoutManager(new LoopLinearLayoutManager(context));
            }
            new PagerSnapHelper().attachToRecyclerView(loopRecyclerView);
            if (loopRecyclerView != null) {
                loopRecyclerView.setVisibility(0);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (this.f7567k == null) {
                this.f7567k = new k();
            }
            if (loopRecyclerView != null) {
                loopRecyclerView.setAdapter(this.f7567k);
            }
            k kVar = this.f7567k;
            if (kVar != null) {
                kVar.s(y.i0(querys));
            }
            if (loopRecyclerView != null) {
                loopRecyclerView.setLoopItemChange(new kv1.l<Integer, l>() { // from class: com.alibaba.aliexpress.android.search.widget.CommonSearchBox$initShadingList$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke(((Number) obj2).intValue());
                        return l.a;
                    }

                    public final void invoke(int i10) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1273317859")) {
                            iSurgeon3.surgeon$dispatch("-1273317859", new Object[]{this, Integer.valueOf(i10)});
                            return;
                        }
                        List<AeSearchBarActionPointDTO> list = this.this$0.f7571o;
                        AeSearchBarActionPointDTO aeSearchBarActionPointDTO = list != null ? list.get(i10 % list.size()) : null;
                        if (aeSearchBarActionPointDTO != null) {
                            this.this$0.i(aeSearchBarActionPointDTO);
                            oa.c.a().e(aeSearchBarActionPointDTO);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (loopRecyclerView != null) {
            loopRecyclerView.setVisibility(8);
        }
        AeSearchBarActionPointDTO aeSearchBarActionPointDTO = querys.get(0);
        if (aeSearchBarActionPointDTO == null || TextUtils.isEmpty(aeSearchBarActionPointDTO.query)) {
            return;
        }
        aeSearchBarActionPointDTO.fromCache = false;
        oa.c.a().e(aeSearchBarActionPointDTO);
        this.f7570n = aeSearchBarActionPointDTO;
        if (!this.f7574r) {
            if (textView != null) {
                textView.setText(aeSearchBarActionPointDTO.query);
            }
            ImageBean imageBean = aeSearchBarActionPointDTO.image;
            String str = aeSearchBarActionPointDTO.query;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1697291141")) {
                iSurgeon3.surgeon$dispatch("-1697291141", new Object[]{this, imageBean, str});
            } else if (imageBean != null && !TextUtils.isEmpty(imageBean.url) && !TextUtils.isEmpty(str)) {
                te.g.n().q(new d(imageBean, this), RequestParams.p().O0(imageBean.url).e(true));
            }
            try {
                ShaddingTextStyle shaddingTextStyle = aeSearchBarActionPointDTO.shaddingTextStyle;
                String str2 = shaddingTextStyle != null ? shaddingTextStyle.textColor : null;
                if (!TextUtils.isEmpty(str2) && textView != null) {
                    textView.setTextColor(Color.parseColor(str2));
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            Throwable th3 = Result.exceptionOrNull-impl(obj);
            if (th3 != null) {
                th3.printStackTrace();
            }
        }
        if (Boolean.TRUE.equals(this.f7560d)) {
            return;
        }
        i(aeSearchBarActionPointDTO);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1566037565")) {
            iSurgeon.surgeon$dispatch("1566037565", new Object[]{this});
            return;
        }
        this.f7577u = false;
        LoopRecyclerView loopRecyclerView = this.f7565i;
        if (loopRecyclerView != null) {
            loopRecyclerView.stopAutoScroll();
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1454425166") ? ((Boolean) iSurgeon.surgeon$dispatch("1454425166", new Object[]{this})).booleanValue() : kotlin.jvm.internal.i.a(this.f7558b, "style_half");
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095676551")) {
            iSurgeon.surgeon$dispatch("-2095676551", new Object[]{this});
            return;
        }
        ISearchService iSearchService = (ISearchService) li.a.f14610b.a(ISearchService.class);
        if (iSearchService != null) {
            boolean zF = x.f((String) null);
            HashMap map = this.f7557a;
            if (zF) {
                map.put("noShading", "true");
                TextView textView = this.f7563g;
                if (textView != null) {
                    textView.setText((CharSequence) null);
                }
            }
            this.f7574r = zF;
            map.put(SearchServiceImpl.NEW_HOME_TYPE, "true");
            String str = (String) map.get("itemId");
            if (str != null) {
                map.put("trigger_item_list", str);
            }
            if (!f()) {
                map.put("needCarousel", "true");
            }
            iSearchService.getSearchShadding(map, this);
        }
    }

    @Nullable
    public final TextView getHintTv() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2118429427")) {
            return (TextView) iSurgeon.surgeon$dispatch("2118429427", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final ViewGroup getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "746884914") ? (ViewGroup) iSurgeon.surgeon$dispatch("746884914", new Object[]{this}) : this.f7562f;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "780079992")) {
            iSurgeon.surgeon$dispatch("780079992", new Object[]{this});
            return;
        }
        this.f7577u = true;
        LoopRecyclerView loopRecyclerView = this.f7565i;
        if (loopRecyclerView != null) {
            loopRecyclerView.startAutoScroll();
        }
        if (this.f7576t) {
            return;
        }
        k(false);
    }

    public final void i(AeSearchBarActionPointDTO aeSearchBarActionPointDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044681731")) {
            iSurgeon.surgeon$dispatch("1044681731", new Object[]{this, aeSearchBarActionPointDTO, Boolean.FALSE});
            return;
        }
        if (aeSearchBarActionPointDTO == null) {
            return;
        }
        try {
            this.f7575s = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CommonTraceInfo commonTraceInfo = aeSearchBarActionPointDTO.traceInfo;
            if (commonTraceInfo != null) {
                Map<String, String> map = commonTraceInfo.exposure;
                if (map != null) {
                    linkedHashMap.putAll(map);
                }
                JSONObject jSONObject = commonTraceInfo.utLogMap;
                if (jSONObject != null) {
                    aeSearchBarActionPointDTO.fromMemoryCache = true;
                    jSONObject.put("fromMemoryCache", (Object) "false");
                    jSONObject.put("fromCache", (Object) "false");
                    linkedHashMap.put("utLogMap", CodeInputView.EMPTY_TEXT + jSONObject);
                }
            }
            String str = (String) this.f7561e.get("shadingSpm");
            if (str != null) {
            }
            ke.i.f(this.f7559c, "Shading_Keyword_Show", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058001341")) {
            iSurgeon.surgeon$dispatch("2058001341", new Object[]{this});
        } else {
            if (this.f7575s) {
                return;
            }
            i(this.f7570n);
        }
    }

    public final void k(boolean z10) {
        AeSearchBarActionPointDTO aeSearchBarActionPointDTO;
        CommonTraceInfo commonTraceInfo;
        Map map;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147973886")) {
            iSurgeon.surgeon$dispatch("-1147973886", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        try {
            List<AeSearchBarActionPointDTO> list = this.f7571o;
            if (list != null) {
                LoopRecyclerView loopRecyclerView = this.f7565i;
                RecyclerView.LayoutManager layoutManager = loopRecyclerView != null ? loopRecyclerView.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iFindFirstVisibleItemPosition = linearLayoutManager != null ? linearLayoutManager.findFirstVisibleItemPosition() : 0;
                List<AeSearchBarActionPointDTO> list2 = this.f7571o;
                aeSearchBarActionPointDTO = list.get(iFindFirstVisibleItemPosition % (list2 != null ? list2.size() : 1));
            } else {
                aeSearchBarActionPointDTO = null;
            }
            HashMap map2 = this.f7561e;
            String str = this.f7559c;
            if (z10) {
                if ((aeSearchBarActionPointDTO != null ? aeSearchBarActionPointDTO.traceInfo : null) == null || (map = aeSearchBarActionPointDTO.traceInfo.click) == null) {
                    map = new HashMap();
                }
                if ((aeSearchBarActionPointDTO != null ? aeSearchBarActionPointDTO.query : null) != null) {
                    map.put("clickKw", aeSearchBarActionPointDTO.query);
                }
                if ((aeSearchBarActionPointDTO != null ? aeSearchBarActionPointDTO.traceInfo : null) != null && (jSONObject = aeSearchBarActionPointDTO.traceInfo.utLogMap) != null) {
                    map.put("utLogMap", jSONObject.toJSONString());
                    UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(JSON.toJSONString(aeSearchBarActionPointDTO.traceInfo.utLogMap));
                }
                if (aeSearchBarActionPointDTO != null) {
                    String str2 = (String) map2.get("shadingSpm");
                    if (str2 != null) {
                    }
                    ke.i.F(str, "Shading_Button_Click", map);
                }
                String str3 = (String) map2.get("searchIconSpm");
                if (str3 != null) {
                }
                ke.i.F(str, "Search_Icon_Click", map);
            } else {
                this.f7576t = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (aeSearchBarActionPointDTO != null && (commonTraceInfo = aeSearchBarActionPointDTO.traceInfo) != null) {
                    Map<String, String> map3 = commonTraceInfo.exposure;
                    if (map3 != null) {
                        linkedHashMap.putAll(map3);
                    }
                    linkedHashMap.put("utLogMap", commonTraceInfo.utLogMap.toJSONString());
                }
                String str4 = (String) map2.get("searchIconSpm");
                if (str4 != null) {
                }
                ke.i.f(str, str + "_Icon_Exposure", linkedHashMap);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onCreate(@NotNull androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387819204")) {
            iSurgeon.surgeon$dispatch("-1387819204", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136475675")) {
            iSurgeon.surgeon$dispatch("-1136475675", new Object[]{this, context});
            return;
        }
        try {
            if (context instanceof androidx.p002lifecycle.x) {
                Lifecycle lifecycle = ((androidx.p002lifecycle.x) context).getLifecycle();
                kotlin.jvm.internal.i.e(lifecycle, "context as LifecycleOwner).lifecycle");
                lifecycle.c(this);
            }
        } catch (Exception e10) {
            ph.e.i("CommonSearchBox", a8.a.a(CodeInputView.EMPTY_TEXT, e10));
        }
        this.f7573q = true;
    }

    @Override // androidx.p002lifecycle.i
    public final void onPause(@NotNull androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138813018")) {
            iSurgeon.surgeon$dispatch("-1138813018", new Object[]{this, xVar});
            return;
        }
        LoopRecyclerView loopRecyclerView = this.f7565i;
        if (loopRecyclerView != null) {
            loopRecyclerView.stopAutoScroll();
        }
    }

    public final void onRefresh() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621426370")) {
            iSurgeon.surgeon$dispatch("1621426370", new Object[]{this});
        } else {
            g();
        }
    }

    public final void onReset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "581227470")) {
            iSurgeon.surgeon$dispatch("581227470", new Object[]{this});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onResume(@NotNull androidx.p002lifecycle.x xVar) {
        LoopRecyclerView loopRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997130157")) {
            iSurgeon.surgeon$dispatch("1997130157", new Object[]{this, xVar});
        } else {
            if (!this.f7577u || (loopRecyclerView = this.f7565i) == null) {
                return;
            }
            loopRecyclerView.startAutoScroll();
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStart(@NotNull androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809024274")) {
            iSurgeon.surgeon$dispatch("1809024274", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onStop(@NotNull androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1408048190")) {
            iSurgeon.surgeon$dispatch("-1408048190", new Object[]{this, xVar});
        }
    }

    @Override // androidx.p002lifecycle.i
    public final void onDestroy(@NotNull androidx.p002lifecycle.x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1721691990")) {
            iSurgeon.surgeon$dispatch("-1721691990", new Object[]{this, xVar});
            return;
        }
        LoopRecyclerView loopRecyclerView = this.f7565i;
        if (loopRecyclerView != null) {
            loopRecyclerView.onDestroy();
        }
    }
}
