package com.aliexpress.android.moduleaidetail.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaidetail.ui.event.DetailBroadcastManager;
import com.aliexpress.android.moduleaidetail.ui.liftbar.AILiftBarView;
import com.aliexpress.android.moduleaidetail.ui.overlay.InstallmentListFragment;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.repo.AISkuLinkParamsStub;
import com.aliexpress.android.moduleaisku.repo.AISkuPanelFlashCache;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelActivity;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.moduleaisku.util.DetailLayoutStateTracker;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import com.aliexpress.component.searchframework.rcmd.database.DetailIPVVIewModel;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.global.payment.result.AEPaymentResultFragment2;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.share.service.IShareService;
import com.aliexpress.module.wish.service.IWishService;
import com.aliexpress.module.wish.service.pojo.WishlistAddResultWithGroupList;
import com.aliexpress.module_shipping_address_service.IShippingAddressService;
import com.aliexpress.service.config.IAppConfig;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.fragment.OpenVerifyEmailFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTTracker;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import nc0.c.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/AIProductDetailFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AIProductDetailFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public j50.a A;

    @Nullable
    public DetailLayoutStateTracker B;

    @Nullable
    public FirebaseAnalytics C;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.bottombar.r0 D;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.bottombar.q0 E;
    public long F;
    public long G;

    @Nullable
    public AlertDialog K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public AIProductDetailViewModel a;
    public b b;
    public a0 c;
    public AIDetailPageSource d;
    public com.ahe.android.hybridengine.x0 e;
    public AIDetailAHEAdapterDelegate f;
    public d70.a g;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.toolbar.c i;

    @Nullable
    public AIDetailBottomBarHelper j;

    @Nullable
    public AILiftBarView k;

    @Nullable
    public DetailBroadcastManager n;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.m o;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.d p;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.k q;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.n r;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.o s;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.h t;
    public int u;
    public boolean v;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.a w;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.f x;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.g y;

    @Nullable
    public com.aliexpress.android.moduleaidetail.ui.event.l z;

    @NotNull
    public final kotlin.e h = kotlin.f.b(new kv1.a<k70.c>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$aheScrollToIndexHandler$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        public final k70.c invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "62518405")) {
                return (k70.c) iSurgeon.surgeon$dispatch("62518405", new Object[]{this});
            }
            final AIProductDetailFragment aIProductDetailFragment = this.this$0;
            kv1.a<Integer> aVar = new kv1.a<Integer>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$aheScrollToIndexHandler$2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Integer m663invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1035023627")) {
                        return (Integer) iSurgeon2.surgeon$dispatch("-1035023627", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
                    if (jSONObject != null) {
                        return jSONObject.getInteger("collectCardOffset");
                    }
                    return null;
                }
            };
            final AIProductDetailFragment aIProductDetailFragment2 = this.this$0;
            return new k70.c(aVar, new kv1.l<Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$aheScrollToIndexHandler$2.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).intValue());
                    return kotlin.l.a;
                }

                public final void invoke(int i) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1371652086")) {
                        iSurgeon2.surgeon$dispatch("1371652086", new Object[]{this, Integer.valueOf(i)});
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment2.a;
                    if (aIProductDetailViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
                    if (jSONObject != null) {
                        jSONObject.put("collectCardOffset", Integer.valueOf(i));
                    }
                }
            });
        }
    });

    @NotNull
    public final k60.a l = new k60.a();

    @NotNull
    public final n70.d.a m = new n70.d.a();

    @NotNull
    public final AIProductDetailFragment$autoExposureAllowedProvider$1 H = new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$autoExposureAllowedProvider$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m664invoke() {
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1520078252")) {
                return (Boolean) iSurgeon.surgeon$dispatch("-1520078252", new Object[]{this});
            }
            AIProductDetailViewModel aIProductDetailViewModel = this.this$0.a;
            if (aIProductDetailViewModel != null) {
                if (aIProductDetailViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (aIProductDetailViewModel.h2().f()) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    };

    @NotNull
    public final a I = new a();

    @NotNull
    public final com.alibaba.aliexpress.android.search.image.presenter.g J = new com.alibaba.aliexpress.android.search.image.presenter.g(this, 4);

    public static final class a implements t70.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // t70.d
        public final void a(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "746179178")) {
                iSurgeon.surgeon$dispatch("746179178", new Object[]{this, str, str2, "findsimilar"});
                return;
            }
            j50.a aVar = AIProductDetailFragment.this.A;
            if (aVar != null) {
                j50.a.f(aVar, str, str2, "findsimilar", null, 24);
            }
        }

        @Override // t70.d
        public final void b(@NotNull String str, @NotNull String str2, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "484815815")) {
                iSurgeon.surgeon$dispatch("484815815", new Object[]{this, str, str2, "findsimilar", Boolean.valueOf(z)});
                return;
            }
            j50.a aVar = AIProductDetailFragment.this.A;
            if (aVar != null) {
                j50.a.b(aVar, str, str2, "findsimilar", null, Boolean.valueOf(z), 8);
            }
        }
    }

    public static /* synthetic */ void A3(AIProductDetailFragment aIProductDetailFragment, String str) {
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailFragment.z3((JSONObject) aIProductDetailViewModel.r2().d(), str);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void E2(AIProductDetailFragment aIProductDetailFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-109501157")) {
            iSurgeon.surgeon$dispatch("-109501157", new Object[]{aIProductDetailFragment});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.u3();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void F2(AIProductDetailFragment aIProductDetailFragment, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1278021024")) {
            iSurgeon.surgeon$dispatch("-1278021024", new Object[]{aIProductDetailFragment, jSONObject});
            return;
        }
        if (jSONObject != null) {
            aIProductDetailFragment.y3().e();
            AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
            if (aIDetailPageSource != null) {
                aIDetailPageSource.W(jSONObject);
            } else {
                kotlin.jvm.internal.i.o("pageSource");
                throw null;
            }
        }
    }

    public static void G2(AIProductDetailFragment aIProductDetailFragment, a60.e eVar) {
        View view;
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "177496688")) {
            iSurgeon.surgeon$dispatch("177496688", new Object[]{aIProductDetailFragment, eVar});
            return;
        }
        if (eVar.b() <= aIProductDetailFragment.F) {
            return;
        }
        aIProductDetailFragment.F = eVar.b();
        int iA = aIProductDetailFragment.l.a(eVar.a());
        if (iA < 0 || (view = aIProductDetailFragment.getView()) == null || (aNCContainerView = (ANCContainerView) view.findViewById(2131362218)) == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        recyclerView.scrollToPosition(iA);
    }

    public static void H2(AIProductDetailFragment aIProductDetailFragment, GetShareCouponResult getShareCouponResult) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58779884")) {
            iSurgeon.surgeon$dispatch("58779884", new Object[]{aIProductDetailFragment, getShareCouponResult});
            return;
        }
        if (getShareCouponResult == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-665741086")) {
            iSurgeon2.surgeon$dispatch("-665741086", new Object[]{aIProductDetailFragment, getShareCouponResult});
            return;
        }
        Context context = aIProductDetailFragment.getContext();
        if (context == null) {
            return;
        }
        GetShareCouponResult.resultData resultdata = getShareCouponResult.data;
        List<GetShareCouponResult.resultData.ShareCouon> list = resultdata != null ? resultdata.respondRewards : null;
        List<GetShareCouponResult.resultData.ShareCouon> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            nc0.c cVar = new nc0.c(context, 2131952368);
            View viewInflate = LayoutInflater.from(cVar.getContext()).inflate(2131560635, (ViewGroup) null);
            ((ListView) viewInflate.findViewById(2131364942)).setAdapter((ListAdapter) cVar.new a(cVar.getContext(), list));
            ((ImageView) viewInflate.findViewById(2131364185)).setOnClickListener(new nc0.a(cVar));
            ((TextView) viewInflate.findViewById(2131367922)).setOnClickListener(new nc0.b(cVar));
            cVar.setContentView(viewInflate);
            cVar.setCancelable(false);
            cVar.show();
        }
        if (getShareCouponResult.code == 0 || (str = getShareCouponResult.text) == null) {
            return;
        }
        String str2 = str.length() > 0 ? str : null;
        if (str2 != null) {
            ToastUtil.b(context, 1, str2);
        }
    }

    public static void I2(AIProductDetailFragment aIProductDetailFragment, List list) {
        TabLayout tabLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1353984795")) {
            iSurgeon.surgeon$dispatch("1353984795", new Object[]{aIProductDetailFragment, list});
            return;
        }
        DetailLayoutStateTracker detailLayoutStateTracker = aIProductDetailFragment.B;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.n(list);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        if (c70.c.a.a()) {
            kotlin.jvm.internal.i.e(list, "floorList");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof n60.a) {
                    arrayList.add(obj);
                }
            }
            n60.a aVar = (n60.a) kotlin.collections.y.I(arrayList);
            if (aVar != null) {
                A3(aIProductDetailFragment, aVar.U0());
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aIProductDetailViewModel.q3()) {
            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailFragment.v = !aIProductDetailViewModel2.l2();
        }
        kotlin.jvm.internal.i.e(list, "floorList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof jt.b) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        k60.a aVar2 = aIProductDetailFragment.l;
        aVar2.d(arrayList2);
        AILiftBarView aILiftBarView = aIProductDetailFragment.k;
        if (aILiftBarView != null) {
            aILiftBarView.setUseRealDataRender(true);
        }
        List<k60.a.C0151a> listC = aVar2.c();
        AILiftBarView aILiftBarView2 = aIProductDetailFragment.k;
        if (aILiftBarView2 != null) {
            aILiftBarView2.updateTabs(listC);
        }
        if (!listC.isEmpty() || (tabLayout = aIProductDetailFragment.k) == null) {
            return;
        }
        tabLayout.setVisibility(8);
    }

    public static void J2(AIProductDetailFragment aIProductDetailFragment, y50.j.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1990486608")) {
            iSurgeon.surgeon$dispatch("1990486608", new Object[]{aIProductDetailFragment, aVar});
            return;
        }
        kotlin.jvm.internal.i.e(aVar, "chunk");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1336118644")) {
            iSurgeon2.surgeon$dispatch("1336118644", new Object[]{aIProductDetailFragment, aVar});
            return;
        }
        if (aVar.a() instanceof y50.d.f) {
            String strB = aVar.b();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1967658899")) {
                iSurgeon3.surgeon$dispatch("1967658899", new Object[]{aIProductDetailFragment, strB});
                return;
            } else {
                AISkuPanelFlashCache.a.g(aIProductDetailFragment.w3(), strB);
                return;
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strB2 = aVar.b();
        String strC = aVar.c();
        List<String> list = AIProductDetailViewModel.d2;
        aIProductDetailViewModel.N3(strB2, strC, null);
    }

    public static void K2(AIProductDetailFragment aIProductDetailFragment, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638203717")) {
            iSurgeon.surgeon$dispatch("638203717", new Object[]{aIProductDetailFragment, map});
            return;
        }
        if (map != null) {
            com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
            if (lVar != null) {
                lVar.j(map);
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar2 = aIProductDetailFragment.z;
            if (lVar2 != null) {
                lVar2.e();
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar3 = aIProductDetailFragment.z;
            if (lVar3 != null) {
                lVar3.c(null);
            }
        }
    }

    public static void L2(AIProductDetailFragment aIProductDetailFragment, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1186510024")) {
            iSurgeon.surgeon$dispatch("-1186510024", new Object[]{aIProductDetailFragment, list});
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource == null) {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
        kotlin.jvm.internal.i.e(list, "updates");
        List<com.aliexpress.android.moduleaidetail.viewmodel.j> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(list2));
        for (com.aliexpress.android.moduleaidetail.viewmodel.j jVar : list2) {
            arrayList.add(new Pair(jVar.b(), jVar.a()));
        }
        aIDetailPageSource.g0(arrayList);
    }

    public static void M2(AIProductDetailFragment aIProductDetailFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418719764")) {
            iSurgeon.surgeon$dispatch("-1418719764", new Object[]{aIProductDetailFragment, iVar});
        } else if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d)) {
            aIProductDetailFragment.B3();
        }
    }

    public static void N2(Ref.ObjectRef objectRef, AIProductDetailFragment aIProductDetailFragment, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101455410")) {
            iSurgeon.surgeon$dispatch("2101455410", new Object[]{objectRef, aIProductDetailFragment, map});
            return;
        }
        if (!kotlin.jvm.internal.i.a(map, objectRef.element)) {
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel.v1();
        }
        kotlin.jvm.internal.i.e(map, "values");
        objectRef.element = map;
    }

    public static void O2(AIProductDetailFragment aIProductDetailFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1115497514")) {
            iSurgeon.surgeon$dispatch("-1115497514", new Object[]{aIProductDetailFragment, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity != null) {
            ToastUtil.b(activity, 0, str);
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.g2().m((Object) null);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void P2(AIProductDetailFragment aIProductDetailFragment, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "252836934")) {
            iSurgeon.surgeon$dispatch("252836934", new Object[]{aIProductDetailFragment, map});
            return;
        }
        if (map != null) {
            com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
            if (lVar != null) {
                lVar.k(map);
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar2 = aIProductDetailFragment.z;
            if (lVar2 != null) {
                lVar2.f();
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar3 = aIProductDetailFragment.z;
            if (lVar3 != null) {
                lVar3.c(null);
            }
        }
    }

    public static void Q2(AIProductDetailFragment aIProductDetailFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-879543948")) {
            iSurgeon.surgeon$dispatch("-879543948", new Object[]{aIProductDetailFragment});
        } else {
            AISkuPanelFlashCache.a.f(aIProductDetailFragment.w3());
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    public static void R2(AIProductDetailFragment aIProductDetailFragment, JSONObject jSONObject) {
        com.aliexpress.android.moduleaidetail.ui.bottombar.r0 r0Var;
        String str;
        JSONObject jSONObject2;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1931467103")) {
            iSurgeon.surgeon$dispatch("-1931467103", new Object[]{aIProductDetailFragment, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailFragment, "this$0");
        try {
            FragmentActivity activity = aIProductDetailFragment.getActivity();
            if (activity != null && !activity.isDestroyed()) {
                com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
                if (zVar.S0(jSONObject)) {
                    AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (aIProductDetailViewModel.X2().e()) {
                        Boolean bool = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("bottomBarExtraInfo")) == null) ? null : jSONObject2.getBoolean("prohibitQuickOrderAndAddToCart");
                        if (!(bool == null ? false : bool.booleanValue())) {
                            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                            if (aIProductDetailViewModel2 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g gVarQ1 = aIProductDetailViewModel2.q1();
                            if (gVarQ1 != null) {
                                AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
                                if (aIProductDetailViewModel3 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                String strA = aIProductDetailViewModel3.X1().f(gVarQ1).a();
                                if (kotlin.text.w.u(strA, "aliexpress://order/orderConfirm?", false) && (r0Var = aIProductDetailFragment.D) != null) {
                                    if (zVar.c0(jSONObject)) {
                                        String strU = gVarQ1.u();
                                        if (strU == null) {
                                            str = strA;
                                        } else {
                                            if (strU.length() > 0) {
                                                str = strA + "&shareGroup=" + strU;
                                            } else {
                                                str = strA;
                                            }
                                        }
                                        String strV = gVarQ1.v();
                                        if (strV != null) {
                                            if (strV.length() <= 0) {
                                                z = false;
                                            }
                                            if (z) {
                                                str = str + "&shareGroupCode=" + strV;
                                            }
                                        }
                                        r0Var.b(str, gVarQ1.h());
                                    }
                                    r0Var.b(strA, gVarQ1.h());
                                }
                            }
                        }
                    }
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void S2(AIProductDetailFragment aIProductDetailFragment, kotlin.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60563110")) {
            iSurgeon.surgeon$dispatch("60563110", new Object[]{aIProductDetailFragment, lVar});
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource != null) {
            aIDetailPageSource.e0();
        } else {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
    }

    public static void T2(AIProductDetailFragment aIProductDetailFragment, kotlin.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220762467")) {
            iSurgeon.surgeon$dispatch("220762467", new Object[]{aIProductDetailFragment, lVar});
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource != null) {
            aIDetailPageSource.c0();
        } else {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
    }

    public static void U2(AIProductDetailFragment aIProductDetailFragment, Pair pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "753691631")) {
            iSurgeon.surgeon$dispatch("753691631", new Object[]{aIProductDetailFragment, pair});
            return;
        }
        if (pair == null) {
            return;
        }
        Object first = pair.getFirst();
        String str = (String) pair.getSecond();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2025890755")) {
            iSurgeon2.surgeon$dispatch("-2025890755", new Object[]{aIProductDetailFragment, first, str});
        } else {
            FragmentActivity activity = aIProductDetailFragment.getActivity();
            if (activity != null) {
                try {
                    IWishService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IWishService.class);
                    if ((first instanceof WishlistAddResultWithGroupList) && serviceInstance != null) {
                        serviceInstance.showAddWishListWithGroupListResult(activity, (WishlistAddResultWithGroupList) first, str);
                    }
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.y1();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static void V2(AIProductDetailFragment aIProductDetailFragment, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-198736990")) {
            iSurgeon.surgeon$dispatch("-198736990", new Object[]{aIProductDetailFragment, bool});
            return;
        }
        b bVar = aIProductDetailFragment.b;
        if (bVar != null) {
            bVar.p1(com.alibaba.arch.h.d);
        } else {
            kotlin.jvm.internal.i.o("ancViewModel");
            throw null;
        }
    }

    public static void W2(AIProductDetailFragment aIProductDetailFragment, Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289652758")) {
            iSurgeon.surgeon$dispatch("-289652758", new Object[]{aIProductDetailFragment, l});
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource != null) {
            aIDetailPageSource.T();
        } else {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
    }

    public static void X2(AIProductDetailFragment aIProductDetailFragment, Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046739752")) {
            iSurgeon.surgeon$dispatch("2046739752", new Object[]{aIProductDetailFragment, l});
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource != null) {
            aIDetailPageSource.f0();
        } else {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
    }

    public static void Y2(AIProductDetailFragment aIProductDetailFragment, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-618184211")) {
            iSurgeon.surgeon$dispatch("-618184211", new Object[]{aIProductDetailFragment, iVar});
        } else if (kotlin.jvm.internal.i.a(iVar.a, com.alibaba.arch.h.d)) {
            aIProductDetailFragment.B3();
        }
    }

    public static void Z2(AIProductDetailFragment aIProductDetailFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637502265")) {
            iSurgeon.surgeon$dispatch("-637502265", new Object[]{aIProductDetailFragment});
            return;
        }
        kotlin.jvm.internal.i.f(aIProductDetailFragment, "this$0");
        try {
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel.q4(defaultTracker != null ? defaultTracker.getPageSpmPre(aIProductDetailFragment.getActivity()) : null);
            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailViewModel2.r4(defaultTracker != null ? defaultTracker.getPageSpmUrl(aIProductDetailFragment.getActivity()) : null);
            Map pageAllProperties = defaultTracker != null ? defaultTracker.getPageAllProperties(aIProductDetailFragment.getActivity()) : null;
            if (pageAllProperties != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = (String) pageAllProperties.get("utparam-url");
                if (str != null) {
                    linkedHashMap.put("utparam-url", str);
                }
                String str2 = (String) pageAllProperties.get("utparam-pre");
                if (str2 != null) {
                    linkedHashMap.put("utparam-pre", str2);
                }
                if (!linkedHashMap.isEmpty()) {
                    AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel3 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aIProductDetailViewModel3.s4(linkedHashMap);
                }
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void a3(AIProductDetailFragment aIProductDetailFragment, y50.j.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-566306134")) {
            iSurgeon.surgeon$dispatch("-566306134", new Object[]{aIProductDetailFragment, bVar});
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = aIProductDetailFragment.i;
        if (cVar != null) {
            cVar.n();
        }
        b bVar2 = aIProductDetailFragment.b;
        if (bVar2 == null) {
            kotlin.jvm.internal.i.o("ancViewModel");
            throw null;
        }
        com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
        bVar2.p1(com.alibaba.arch.h.a.a(bVar.a(), (Throwable) null));
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0121  */
    public static void b3(AIProductDetailFragment aIProductDetailFragment, JSONObject jSONObject) {
        String string;
        IShareService serviceInstance;
        JSONObject jSONObject2;
        Integer integer;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-583374017")) {
            iSurgeon.surgeon$dispatch("-583374017", new Object[]{aIProductDetailFragment, jSONObject});
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = aIProductDetailFragment.i;
        if (cVar != null) {
            cVar.q(jSONObject);
        }
        com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar2 = aIProductDetailFragment.i;
        if (cVar2 != null) {
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            y50.i iVarN2 = aIProductDetailViewModel.N2();
            cVar2.x(iVarN2 != null ? iVarN2.W() : null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2146707929")) {
            iSurgeon2.surgeon$dispatch("2146707929", new Object[]{aIProductDetailFragment, jSONObject});
        } else if (!aIProductDetailFragment.P && jSONObject != null) {
            aIProductDetailFragment.P = true;
            JSONObject jSONObject4 = jSONObject.getJSONObject("recommendInfo");
            String string2 = jSONObject4 != null ? jSONObject4.getString("newSellerRecommendParams") : null;
            ke.f activity = aIProductDetailFragment.getActivity();
            ke.f fVar = activity instanceof ke.f ? activity : null;
            HashMap map = new HashMap();
            try {
                String string3 = jSONObject.getString("defaultImageUrl");
                String str = InitSecurityBridge.BLANK_STRING;
                if (string3 == null) {
                    string3 = InitSecurityBridge.BLANK_STRING;
                }
                map.put("productImage", string3);
                AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                if (aIProductDetailViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                String strF2 = aIProductDetailViewModel2.F2();
                if (strF2 != null) {
                    str = strF2;
                }
                map.put("productId", str);
                Result.constructor-impl((String) map.put("style", "style_detail_head_v1"));
                AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
                if (aIProductDetailViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aIProductDetailViewModel3.c3().c(aIProductDetailFragment.getActivity(), fVar, string2, map);
                AIProductDetailViewModel aIProductDetailViewModel4 = aIProductDetailFragment.a;
                if (aIProductDetailViewModel4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aIProductDetailViewModel4.A4();
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (!c70.c.a.a()) {
            aIProductDetailFragment.z3(jSONObject, null);
        }
        com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
        if (lVar != null) {
            lVar.c(null);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-703979073")) {
            iSurgeon3.surgeon$dispatch("-703979073", new Object[]{aIProductDetailFragment, jSONObject});
        } else if (!aIProductDetailFragment.M) {
            aIProductDetailFragment.M = true;
            if (jSONObject != null) {
                try {
                    JSONObject jSONObject5 = jSONObject.getJSONObject("sellerInfo");
                    if (jSONObject5 != null) {
                        string = jSONObject5.getString("sellerId");
                    } else {
                        string = null;
                    }
                    if (string != null && string.length() != 0 && (serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShareService.class)) != null) {
                        serviceInstance.getShareIcon(new com.alibaba.global.payment.ui.widgets.o0(aIProductDetailFragment), "ProductDetail", "socialShare", string);
                        Result.constructor-impl(kotlin.l.a);
                    }
                } catch (Throwable th2) {
                    Result.constructor-impl(kotlin.g.a(th2));
                }
            } else {
                string = null;
                if (string != null) {
                    serviceInstance.getShareIcon(new com.alibaba.global.payment.ui.widgets.o0(aIProductDetailFragment), "ProductDetail", "socialShare", string);
                    Result.constructor-impl(kotlin.l.a);
                }
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel5 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel5.U3((jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("sellerInfo")) == null) ? null : jSONObject3.getString("sellerId"));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "944000304")) {
            iSurgeon4.surgeon$dispatch("944000304", new Object[]{aIProductDetailFragment, jSONObject});
        } else if (jSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject6 = jSONObject.getJSONObject("sellerInfo");
            if (jSONObject6 != null) {
                linkedHashMap.put("sellerId", jSONObject6.getString("sellerLoginId"));
            }
            JSONObject jSONObject7 = jSONObject.getJSONObject("itemInfo");
            if (jSONObject7 != null) {
                linkedHashMap.put("categoryId", jSONObject7.getString("categoryId"));
            }
            DetailIPVVIewModel.g.d(aIProductDetailFragment.getContext(), linkedHashMap);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1320588425")) {
            iSurgeon5.surgeon$dispatch("1320588425", new Object[]{aIProductDetailFragment, jSONObject});
        } else if (!aIProductDetailFragment.L && x50.a.a.b()) {
            if (jSONObject != null) {
                try {
                    jSONObject2 = jSONObject.getJSONObject("itemInfo");
                } catch (Throwable th3) {
                    Result.constructor-impl(kotlin.g.a(th3));
                }
            } else {
                jSONObject2 = null;
            }
            if (jSONObject2 != null && (integer = jSONObject2.getInteger("itemStatus")) != null && integer.intValue() != 0) {
                aIProductDetailFragment.L = true;
                ke.i.f("Page_ProductDetail", "pdpItemStatus", kotlin.collections.i0.k(new Pair[]{new Pair("itemStatus", jSONObject2.getString("itemStatus"))}));
            }
            Result.constructor-impl(kotlin.l.a);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-304136400")) {
            iSurgeon6.surgeon$dispatch("-304136400", new Object[]{aIProductDetailFragment, jSONObject});
            return;
        }
        FragmentActivity activity2 = aIProductDetailFragment.getActivity();
        AIProductDetailActivity aIProductDetailActivity = activity2 instanceof AIProductDetailActivity ? (AIProductDetailActivity) activity2 : null;
        if (jSONObject == null || aIProductDetailActivity == null) {
            return;
        }
        if (kotlin.jvm.internal.i.a(jSONObject.getString("needPurchaseLimitedPopup"), "true")) {
            if (aIProductDetailFragment.O) {
                return;
            }
            aIProductDetailFragment.O = true;
            o60.a.a.c(aIProductDetailActivity, jSONObject);
            return;
        }
        JSONObject jSONObject8 = jSONObject.getJSONObject("itemInfo");
        Integer integer2 = jSONObject8 != null ? jSONObject8.getInteger("itemStatus") : null;
        if (integer2 != null && integer2.intValue() == 0) {
            if (kotlin.jvm.internal.i.a(jSONObject8.getBoolean("hasStock"), Boolean.FALSE)) {
                JSONObject jSONObject9 = jSONObject.getJSONObject("i18n");
                aIProductDetailFragment.G3(aIProductDetailActivity, jSONObject, jSONObject9 != null ? jSONObject9.getString("sku_out_of_stock") : null, true);
                return;
            }
            return;
        }
        if (integer2 != null && integer2.intValue() == 1) {
            aIProductDetailFragment.G3(aIProductDetailActivity, jSONObject, aIProductDetailFragment.getString(2131887495), false);
            j50.a aVar = aIProductDetailFragment.A;
            if (aVar != null) {
                j50.a.b(aVar, "Page_Detail_BDG_item_Unsellable", "0", null, com.alibaba.global.payment.cards.d.a("itemStatus", jSONObject8.getString("itemStatus")), null, 20);
            }
        }
    }

    public static void c3(AIProductDetailFragment aIProductDetailFragment, c60.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1444948853")) {
            iSurgeon.surgeon$dispatch("1444948853", new Object[]{aIProductDetailFragment, bVar});
            return;
        }
        String strA = bVar.a();
        int iC = bVar.c();
        String strB = bVar.b();
        String strD = bVar.d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2038112323")) {
            iSurgeon2.surgeon$dispatch("2038112323", new Object[]{aIProductDetailFragment, strA, Integer.valueOf(iC), strB, strD});
            return;
        }
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strF2 = aIProductDetailViewModel.F2();
        if (strF2 == null) {
            return;
        }
        Bundle bundleV3 = aIProductDetailFragment.v3(iC, strF2, strA, strB, strD);
        Bundle bundle = new Bundle();
        bundle.putString("productId", strF2);
        bundle.putBundle("detailArgs", bundleV3);
        DetailIPVVIewModel.g.f(activity, bundleV3);
        activity.startActivity(new Intent((Context) activity, (Class<?>) AISkuPanelActivity.class).putExtras(bundle));
    }

    public static void d3(AIProductDetailFragment aIProductDetailFragment, a60.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451770770")) {
            iSurgeon.surgeon$dispatch("-451770770", new Object[]{aIProductDetailFragment, fVar});
            return;
        }
        if (fVar.a() <= aIProductDetailFragment.G) {
            return;
        }
        aIProductDetailFragment.G = fVar.a();
        com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = aIProductDetailFragment.i;
        if (cVar != null) {
            cVar.t(fVar.b());
        }
    }

    public static void e3(AIProductDetailFragment aIProductDetailFragment, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692259690")) {
            iSurgeon.surgeon$dispatch("692259690", new Object[]{aIProductDetailFragment, Integer.valueOf(i)});
            return;
        }
        if (i == 1) {
            com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = aIProductDetailFragment.i;
            if (cVar != null) {
                cVar.A();
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
            if (lVar != null) {
                lVar.c(null);
            }
        }
    }

    public static void f3(ANCContainerView aNCContainerView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339957588")) {
            iSurgeon.surgeon$dispatch("-1339957588", new Object[]{aNCContainerView, view});
        } else {
            ANCContainerView.scrollToTop$default(aNCContainerView, false, 1, null);
        }
    }

    public static void g3(AIProductDetailFragment aIProductDetailFragment, c60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246559543")) {
            iSurgeon.surgeon$dispatch("-1246559543", new Object[]{aIProductDetailFragment, cVar});
            return;
        }
        com.aliexpress.android.moduleaidetail.ui.event.l lVar = aIProductDetailFragment.z;
        if (lVar != null) {
            lVar.c(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$observeViewModel$2$1] */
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
    public static void h3(final AIProductDetailFragment aIProductDetailFragment, com.aliexpress.android.moduleaidetail.viewmodel.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139755676")) {
            iSurgeon.surgeon$dispatch("1139755676", new Object[]{aIProductDetailFragment, kVar});
            return;
        }
        if (kVar == null) {
            return;
        }
        AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
        if (aIDetailPageSource == 0) {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
        aIDetailPageSource.a0(kVar.b(), kVar.a(), new kv1.l<List<? extends AHETemplateItem>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$observeViewModel$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((List<? extends AHETemplateItem>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull List<? extends AHETemplateItem> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1807883585")) {
                    iSurgeon2.surgeon$dispatch("-1807883585", new Object[]{this, list});
                    return;
                }
                kotlin.jvm.internal.i.f(list, "templates");
                AIDetailAHEAdapterDelegate aIDetailAHEAdapterDelegate = this.this$0.f;
                if (aIDetailAHEAdapterDelegate != null) {
                    aIDetailAHEAdapterDelegate.x(list);
                } else {
                    kotlin.jvm.internal.i.o("aheAdapterDelegate");
                    throw null;
                }
            }
        });
        b bVar = aIProductDetailFragment.b;
        if (bVar == null) {
            kotlin.jvm.internal.i.o("ancViewModel");
            throw null;
        }
        bVar.p1(com.alibaba.arch.h.d);
        View view = aIProductDetailFragment.getView();
        if (view != null) {
            view.post(new b8.a(aIProductDetailFragment, 1));
        }
        if (!com.aliexpress.android.moduleaisku.util.z.a.W0()) {
            AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
            if (aIProductDetailViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailFragment.C3((JSONObject) aIProductDetailViewModel.r2().d());
        } else if (kVar.a().isRealData()) {
            AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
            if (aIProductDetailViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            aIProductDetailFragment.C3((JSONObject) aIProductDetailViewModel2.r2().d());
        }
        if (kVar.a().isRealData()) {
            aIProductDetailFragment.E3();
        }
    }

    public static void i3(n70.a aVar, Long l) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-973602072")) {
            iSurgeon.surgeon$dispatch("-973602072", new Object[]{aVar, l});
        } else {
            aVar.a();
        }
    }

    public static final Map j3(AIProductDetailFragment aIProductDetailFragment) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99051358")) {
            return (Map) iSurgeon.surgeon$dispatch("99051358", new Object[]{aIProductDetailFragment});
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        return aIProductDetailViewModel == null ? kotlin.collections.i0.e() : j50.a.g.a(aIProductDetailViewModel);
    }

    public static final FindSimilarRouteParams k3(AIProductDetailFragment aIProductDetailFragment) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "710079888")) {
            return (FindSimilarRouteParams) iSurgeon.surgeon$dispatch("710079888", new Object[]{aIProductDetailFragment});
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        if (jSONObject == null) {
            return null;
        }
        t70.c cVar = t70.c.a;
        AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
        if (aIProductDetailViewModel2 != null) {
            y50.i iVarN2 = aIProductDetailViewModel2.N2();
            return cVar.b(jSONObject, iVarN2 != null ? iVarN2.W() : null, null);
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }

    public static final com.aliexpress.android.moduleaidetail.ui.toolbar.e l3(AIProductDetailFragment aIProductDetailFragment, String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412569571")) {
            return (com.aliexpress.android.moduleaidetail.ui.toolbar.e) iSurgeon.surgeon$dispatch("-1412569571", new Object[]{aIProductDetailFragment, str});
        }
        try {
            obj = Result.constructor-impl(new com.aliexpress.android.moduleaidetail.ui.toolbar.e(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (com.aliexpress.android.moduleaidetail.ui.toolbar.e) obj;
    }

    public static final void m3(AIProductDetailFragment aIProductDetailFragment, String str) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056333329")) {
            iSurgeon.surgeon$dispatch("2056333329", new Object[]{aIProductDetailFragment, str});
            return;
        }
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity == null) {
            return;
        }
        if (!j61.a.b().k()) {
            bg0.a.b(activity, new w0(aIProductDetailFragment, str));
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            aIProductDetailViewModel.x1(str);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static final void n3(AIProductDetailFragment aIProductDetailFragment, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1543061281")) {
            iSurgeon.surgeon$dispatch("-1543061281", new Object[]{aIProductDetailFragment, obj});
            return;
        }
        ke.i.F("Page_Detail", "BDG_Discounts_Click", kotlin.collections.i0.g(new Pair[]{new Pair("pdp_promotion_revision", "true")}));
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity == null) {
            return;
        }
        if (j61.a.b().k()) {
            aIProductDetailFragment.F3(obj);
        } else {
            bg0.a.b(activity, new x0(aIProductDetailFragment, obj));
        }
    }

    public static final void o3(AIProductDetailFragment aIProductDetailFragment) {
        String strConcat;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1081810389")) {
            iSurgeon.surgeon$dispatch("-1081810389", new Object[]{aIProductDetailFragment});
            return;
        }
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject6 = (JSONObject) aIProductDetailViewModel.r2().d();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "272603221")) {
            strConcat = (String) iSurgeon2.surgeon$dispatch("272603221", new Object[]{aIProductDetailFragment, jSONObject6});
        } else {
            String string = (jSONObject6 == null || (jSONObject5 = jSONObject6.getJSONObject("sellerInfo")) == null) ? null : jSONObject5.getString("storeHome");
            String string2 = (jSONObject6 == null || (jSONObject2 = jSONObject6.getJSONObject("actionConfInfo")) == null || (jSONObject3 = jSONObject2.getJSONObject("actionConfs")) == null || (jSONObject4 = jSONObject3.getJSONObject("store")) == null) ? null : jSONObject4.getString("actionTarget");
            if (string2 != null && string2.length() != 0) {
                string = string2;
            }
            if ((string == null || string.length() == 0) && jSONObject6 != null) {
                JSONObject jSONObject7 = jSONObject6.getJSONObject("sellerInfo");
                String string3 = jSONObject7 != null ? jSONObject7.getString("sellerId") : null;
                if (string3 == null) {
                    string3 = InitSecurityBridge.BLANK_STRING;
                }
                strConcat = "http://m.aliexpress.com/store/storeHome.htm?sellerAdminSeq=".concat(string3);
            } else {
                strConcat = string;
            }
            JSONObject jSONObject8 = (jSONObject6 == null || (jSONObject = jSONObject6.getJSONObject("channelInfo")) == null) ? null : jSONObject.getJSONObject("bottomBar");
            String string4 = jSONObject8 != null ? jSONObject8.getString("brandBarLinkUrl") : null;
            if (jSONObject8 != null && string4 != null && string4.length() != 0) {
                strConcat = string4;
            }
        }
        if (strConcat != null && strConcat.length() != 0) {
            Nav.d(activity).z(strConcat);
            dh0.c0.i(activity);
        }
        try {
            ke.i.F("Page_Detail", "Bottom_Bar_GoToStore", (Map) null);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final void p3(AIProductDetailFragment aIProductDetailFragment, String str, Map map, boolean z) {
        Object obj;
        HashMap map2;
        String str2;
        String str3;
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        try {
            if (InstrumentAPI.support(iSurgeon, "1531501371")) {
                iSurgeon.surgeon$dispatch("1531501371", new Object[]{aIProductDetailFragment, str, map, Boolean.valueOf(z)});
                return;
            }
            try {
                obj = Result.constructor-impl(aIProductDetailFragment.getKvMap());
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Map map3 = (Map) obj;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = map;
            if (!z || map.isEmpty()) {
                if (z) {
                    if (map3 != null) {
                        map2 = new HashMap();
                        for (Object obj2 : map3.entrySet()) {
                            map2.put(((Map.Entry) obj2).getKey(), (String) ((Map.Entry) obj2).getValue());
                        }
                    } else {
                        map2 = null;
                    }
                    objectRef.element = map2;
                }
            } else if (map3 != null) {
                for (Map.Entry entry : map3.entrySet()) {
                    String str4 = (String) entry.getKey();
                    String str5 = (String) entry.getValue();
                    Map map4 = (Map) objectRef.element;
                    if (map4 != null) {
                    }
                }
            }
            if (objectRef.element == null) {
                objectRef.element = new HashMap();
            }
            if (map3 != null && (str3 = (String) map3.get("productId")) != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    ((Map) objectRef.element).put("productId", str3);
                    ((Map) objectRef.element).put("isNewDetail", "true");
                }
            }
            if (map3 != null && (str2 = (String) map3.get("product_type")) != null) {
                String str6 = str2.length() > 0 ? str2 : null;
                if (str6 != null) {
                    ((Map) objectRef.element).put("product_type", str6);
                }
            }
            String page = aIProductDetailFragment.getPage();
            Map map5 = (Map) objectRef.element;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : map5.entrySet()) {
                if (((String) entry2.getValue()) != null) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            ke.i.F(page, str, linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$2] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$3] */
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
    public static final void q3(final AIProductDetailFragment aIProductDetailFragment, View view, androidx.lifecycle.x xVar) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826376728")) {
            iSurgeon.surgeon$dispatch("-1826376728", new Object[]{aIProductDetailFragment, view, xVar});
            return;
        }
        n70.d dVar = n70.d.a;
        AIProductDetailViewModel aIProductDetailViewModel = aIProductDetailFragment.a;
        if (aIProductDetailViewModel != null) {
            dVar.c(view, xVar, aIProductDetailViewModel.m2(), new kv1.a<FindSimilarRouteParams>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final FindSimilarRouteParams m688invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "309909220") ? (FindSimilarRouteParams) iSurgeon2.surgeon$dispatch("309909220", new Object[]{this}) : AIProductDetailFragment.k3(this.this$0);
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-878886167")) {
                        return (String) iSurgeon2.surgeon$dispatch("-878886167", new Object[]{this});
                    }
                    t70.b bVar = t70.b.a;
                    AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0.a;
                    if (aIProductDetailViewModel2 != null) {
                        return bVar.d((JSONObject) aIProductDetailViewModel2.r2().d());
                    }
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onBindFindSimilarChip$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-185784470")) {
                        return (String) iSurgeon2.surgeon$dispatch("-185784470", new Object[]{this});
                    }
                    t70.b bVar = t70.b.a;
                    AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0.a;
                    if (aIProductDetailViewModel2 != null) {
                        return bVar.c((JSONObject) aIProductDetailViewModel2.r2().d());
                    }
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }, aIProductDetailFragment.I, aIProductDetailFragment.m);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public static final boolean r3(AIProductDetailFragment aIProductDetailFragment) {
        Object obj;
        s51.a aVarCreateZipCodePrepositionComponent;
        boolean zPerformClick = false;
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "132392151")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("132392151", new Object[]{aIProductDetailFragment})).booleanValue();
        }
        FragmentActivity activity = aIProductDetailFragment.getActivity();
        if (activity == null) {
            return false;
        }
        try {
            IShippingAddressService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShippingAddressService.class);
            if (serviceInstance != null && (aVarCreateZipCodePrepositionComponent = serviceInstance.createZipCodePrepositionComponent()) != null) {
                zPerformClick = aVarCreateZipCodePrepositionComponent.performClick(activity, "pdp");
            }
            obj = Result.constructor-impl(Boolean.valueOf(zPerformClick));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static final void s3(AIProductDetailFragment aIProductDetailFragment) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1885779790")) {
            iSurgeon.surgeon$dispatch("1885779790", new Object[]{aIProductDetailFragment});
            return;
        }
        Context context = aIProductDetailFragment.getContext();
        if (context == null) {
            return;
        }
        AlertDialog alertDialog = aIProductDetailFragment.K;
        if (alertDialog == null || !alertDialog.isShowing()) {
            try {
                AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle(2131887429).setMessage(2131887427).setPositiveButton(2131887432, (DialogInterface.OnClickListener) null).create();
                aIProductDetailFragment.K = alertDialogCreate;
                if (alertDialogCreate != null) {
                    alertDialogCreate.show();
                }
                HashMap map = new HashMap();
                map.put("spm", "a1z65.detail.Featured_feedback_tips.0");
                map.put("spm-cnt", "a1z65.detail.Featured_feedback_tips.0");
                ke.i.F("Page_Detail", "legalClick", map);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final int t3(AIProductDetailFragment aIProductDetailFragment) {
        aIProductDetailFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1327947624")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1327947624", new Object[]{aIProductDetailFragment})).intValue();
        }
        Resources resources = aIProductDetailFragment.getResources();
        d70.a aVar = aIProductDetailFragment.g;
        if (aVar != null) {
            return resources.getDimensionPixelSize(aVar.c() ? 2131165372 : 2131165373);
        }
        kotlin.jvm.internal.i.o("toolbarViewModel");
        throw null;
    }

    public static final void u3(AIProductDetailFragment aIProductDetailFragment, View view, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2146130986")) {
            iSurgeon.surgeon$dispatch("2146130986", new Object[]{aIProductDetailFragment, view, Integer.valueOf(i)});
            return;
        }
        if (view == null) {
            return;
        }
        if (i > 6) {
            if (view.getVisibility() != 0) {
                view.setVisibility(0);
                view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), 2130771996));
                return;
            }
            return;
        }
        if (view.getVisibility() != 8) {
            view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), 2130771997));
            view.setVisibility(8);
        }
    }

    public final void B3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762195119")) {
            iSurgeon.surgeon$dispatch("-1762195119", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().d(EventBean.build(EventType.build("AECouponDidAcquire", 2184)));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void C3(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927187584")) {
            iSurgeon.surgeon$dispatch("1927187584", new Object[]{this, jSONObject});
            return;
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new com.alibaba.aliexpress.android.search.recommend.c(this, jSONObject, 1), 500L);
        }
    }

    public final String D3() {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61792099")) {
            return (String) iSurgeon.surgeon$dispatch("61792099", new Object[]{this});
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getStringExtra("productId");
    }

    public final void E3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1644694204")) {
            iSurgeon.surgeon$dispatch("-1644694204", new Object[]{this});
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        com.alibaba.aliexpress.android.search.image.presenter.g gVar = this.J;
        view.removeCallbacks(gVar);
        view.postDelayed(gVar, 500L);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:41:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    public final void F3(Object obj) {
        String str;
        StringBuilder sb;
        AIProductDetailViewModel aIProductDetailViewModel;
        c60.c cVar;
        String strF;
        AIProductDetailViewModel aIProductDetailViewModel2;
        SelectedShippingInfo selectedShippingInfoJ2;
        String selectedShippingCode;
        String string;
        String string2;
        AIProductDetailViewModel aIProductDetailViewModel3;
        JSONObject jSONObjectR2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        AIProductDetailViewModel aIProductDetailViewModel4;
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750075305")) {
            iSurgeon.surgeon$dispatch("-750075305", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        FragmentActivity activity = getActivity();
        if (map != null && activity != null) {
            if (map.get("productId") != null) {
                Object obj2 = map.get("productId");
                AIProductDetailViewModel aIProductDetailViewModel5 = this.a;
                if (aIProductDetailViewModel5 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (kotlin.jvm.internal.i.a(obj2, aIProductDetailViewModel5.F2())) {
                    str = (String) map.get(DialogData.ActionBtn.ACTION_URL);
                    if (str != null && str.length() != 0) {
                        sb = new StringBuilder(str);
                        aIProductDetailViewModel = this.a;
                        if (aIProductDetailViewModel != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        cVar = (c60.c) aIProductDetailViewModel.X2().v().d();
                        if (cVar != null) {
                            strF = cVar.f();
                        } else {
                            strF = null;
                        }
                        if (strF != null && strF.length() != 0) {
                            ah0.a.a("&skuId=", strF, "&quantity=", sb);
                            aIProductDetailViewModel4 = this.a;
                            if (aIProductDetailViewModel4 != null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            num = (Integer) aIProductDetailViewModel4.G2().d();
                            if (num == null) {
                                num = 1;
                            }
                            sb.append(num.intValue());
                        }
                        aIProductDetailViewModel2 = this.a;
                        if (aIProductDetailViewModel2 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        selectedShippingInfoJ2 = aIProductDetailViewModel2.j2();
                        if (selectedShippingInfoJ2 != null) {
                            selectedShippingCode = selectedShippingInfoJ2.getSelectedShippingCode();
                        } else {
                            selectedShippingCode = null;
                        }
                        if (selectedShippingInfoJ2 != null) {
                            string = selectedShippingInfoJ2.getDiscountExt();
                        } else {
                            string = null;
                        }
                        if (string == null && selectedShippingCode != null) {
                            aIProductDetailViewModel3 = this.a;
                            if (aIProductDetailViewModel3 != null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            jSONObjectR2 = aIProductDetailViewModel3.R2();
                            if (jSONObjectR2 != null || (jSONObject = jSONObjectR2.getJSONObject("deliveryExtraInfoMap")) == null || (jSONObject2 = jSONObject.getJSONObject(selectedShippingCode)) == null) {
                                string = null;
                            } else {
                                string = jSONObject2.getString("discountExt");
                            }
                        }
                        if (string != null && string.length() != 0) {
                            sb.append("&discountExt=");
                            sb.append(URLEncoder.encode(string, "UTF-8"));
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString(DialogData.ActionBtn.ACTION_URL, sb.toString());
                        bundle.putBoolean("showH5Overlay", true);
                        string2 = (String) map.get("title");
                        if (string2 == null) {
                            string2 = getString(2131891390);
                            kotlin.jvm.internal.i.e(string2, "getString(R.string.tv_detail_coupon)");
                        }
                        bundle.putString("_title", string2);
                        Nav.d(activity).c(198).C(bundle).z("https://m.aliexpress.com/app/tips_overlay.htm");
                    }
                }
            } else {
                str = (String) map.get(DialogData.ActionBtn.ACTION_URL);
                if (str != null) {
                    sb = new StringBuilder(str);
                    aIProductDetailViewModel = this.a;
                    if (aIProductDetailViewModel != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    cVar = (c60.c) aIProductDetailViewModel.X2().v().d();
                    if (cVar != null) {
                        strF = cVar.f();
                    } else {
                        strF = null;
                    }
                    if (strF != null) {
                        ah0.a.a("&skuId=", strF, "&quantity=", sb);
                        aIProductDetailViewModel4 = this.a;
                        if (aIProductDetailViewModel4 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        num = (Integer) aIProductDetailViewModel4.G2().d();
                        if (num == null) {
                            num = 1;
                        }
                        sb.append(num.intValue());
                    }
                    aIProductDetailViewModel2 = this.a;
                    if (aIProductDetailViewModel2 != null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    selectedShippingInfoJ2 = aIProductDetailViewModel2.j2();
                    if (selectedShippingInfoJ2 != null) {
                        selectedShippingCode = selectedShippingInfoJ2.getSelectedShippingCode();
                    } else {
                        selectedShippingCode = null;
                    }
                    if (selectedShippingInfoJ2 != null) {
                        string = selectedShippingInfoJ2.getDiscountExt();
                    } else {
                        string = null;
                    }
                    if (string == null) {
                        aIProductDetailViewModel3 = this.a;
                        if (aIProductDetailViewModel3 != null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        jSONObjectR2 = aIProductDetailViewModel3.R2();
                        if (jSONObjectR2 != null) {
                            string = null;
                        } else {
                            string = null;
                        }
                    }
                    if (string != null) {
                        sb.append("&discountExt=");
                        sb.append(URLEncoder.encode(string, "UTF-8"));
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(DialogData.ActionBtn.ACTION_URL, sb.toString());
                    bundle2.putBoolean("showH5Overlay", true);
                    string2 = (String) map.get("title");
                    if (string2 == null) {
                        string2 = getString(2131891390);
                        kotlin.jvm.internal.i.e(string2, "getString(R.string.tv_detail_coupon)");
                    }
                    bundle2.putString("_title", string2);
                    Nav.d(activity).c(198).C(bundle2).z("https://m.aliexpress.com/app/tips_overlay.htm");
                }
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel6 = this.a;
        if (aIProductDetailViewModel6 != null) {
            aIProductDetailViewModel6.r1(getContext());
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }

    public final void G3(AIProductDetailActivity aIProductDetailActivity, JSONObject jSONObject, String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579144180")) {
            iSurgeon.surgeon$dispatch("579144180", new Object[]{this, aIProductDetailActivity, jSONObject, str, Boolean.valueOf(z)});
        } else {
            if (this.N) {
                return;
            }
            this.N = true;
            o60.a.a.b(aIProductDetailActivity, jSONObject, str, z);
        }
    }

    public final int H3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976460232")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-976460232", new Object[]{this})).intValue();
        }
        Resources resources = getResources();
        d70.a aVar = this.g;
        if (aVar != null) {
            return resources.getDimensionPixelSize(aVar.c() ? 2131165368 : 2131165369);
        }
        kotlin.jvm.internal.i.o("toolbarViewModel");
        throw null;
    }

    @NotNull
    public final Map<String, String> getKvMap() {
        Intent intent;
        String stringExtra;
        Object obj;
        Intent intent2;
        String stringExtra2;
        HashMap mapA;
        String stringExtra3;
        Map mapConvertPVParamsToMap;
        String strF;
        String strN;
        String strV;
        String strY;
        String strH;
        String strP;
        String strZ;
        String strC0;
        String strY2;
        String strK;
        String strA;
        String strR;
        String strS;
        String strR2;
        String strM;
        String strQ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1674545771")) {
            return (Map) iSurgeon.surgeon$dispatch("-1674545771", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1521785890")) {
            return (Map) iSurgeon2.surgeon$dispatch("-1521785890", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            AIProductDetailViewModel aIProductDetailViewModel = this.a;
            kotlin.l lVar = null;
            y50.i iVarN2 = aIProductDetailViewModel != null ? aIProductDetailViewModel.N2() : null;
            AIProductDetailViewModel aIProductDetailViewModel2 = this.a;
            String strF2 = aIProductDetailViewModel2 != null ? aIProductDetailViewModel2.F2() : null;
            if (strF2 == null) {
                strF2 = iVarN2 != null ? iVarN2.J() : null;
            }
            if (strF2 != null) {
                if (strF2.length() <= 0) {
                    strF2 = null;
                }
                if (strF2 != null) {
                    linkedHashMap.put("productId", strF2);
                    kotlin.l lVar2 = kotlin.l.a;
                }
            }
            linkedHashMap.put("isNewDetail", "true");
            if (iVarN2 != null && (strQ = iVarN2.Q()) != null) {
                if (strQ.length() <= 0 || strQ.equals("N/A")) {
                    strQ = null;
                }
                if (strQ != null) {
                    linkedHashMap.put("_rid", strQ);
                    kotlin.l lVar3 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strM = iVarN2.M()) != null) {
                if (strM.length() <= 0) {
                    strM = null;
                }
                if (strM != null) {
                    linkedHashMap.put("pvid", strM);
                    kotlin.l lVar4 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strR2 = iVarN2.R()) != null) {
                if (strR2.length() <= 0) {
                    strR2 = null;
                }
                if (strR2 != null) {
                    linkedHashMap.put("scm-cnt", strR2);
                    kotlin.l lVar5 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strS = iVarN2.S()) != null) {
                if (strS.length() <= 0) {
                    strS = null;
                }
                if (strS != null) {
                    linkedHashMap.put("scm-url", strS);
                    kotlin.l lVar6 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strR = iVarN2.r()) != null) {
                if (strR.length() <= 0) {
                    strR = null;
                }
                if (strR != null) {
                    linkedHashMap.put("focusType", strR);
                    kotlin.l lVar7 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strA = iVarN2.A()) != null) {
                if (strA.length() <= 0) {
                    strA = null;
                }
                if (strA != null) {
                    linkedHashMap.put("pageFrom", strA);
                    kotlin.l lVar8 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strK = iVarN2.K()) != null) {
                if (strK.length() <= 0) {
                    strK = null;
                }
                if (strK != null) {
                    linkedHashMap.put("promotionId", strK);
                    kotlin.l lVar9 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strY2 = iVarN2.y()) != null) {
                if (strY2.length() <= 0) {
                    strY2 = null;
                }
                if (strY2 != null) {
                    linkedHashMap.put("md", strY2);
                    kotlin.l lVar10 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strC0 = iVarN2.c0()) != null) {
                if (strC0.length() <= 0) {
                    strC0 = null;
                }
                if (strC0 != null) {
                    linkedHashMap.put(InitSecurityBridge.ARGS_TID, strC0);
                    kotlin.l lVar11 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strZ = iVarN2.Z()) != null) {
                if (strZ.length() <= 0) {
                    strZ = null;
                }
                if (strZ != null) {
                    linkedHashMap.put("srcSns", strZ);
                    kotlin.l lVar12 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strP = iVarN2.P()) != null) {
                if (strP.length() <= 0) {
                    strP = null;
                }
                if (strP != null) {
                    linkedHashMap.put("_t", strP);
                    kotlin.l lVar13 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strH = iVarN2.h()) != null) {
                if (strH.length() <= 0) {
                    strH = null;
                }
                if (strH != null) {
                    linkedHashMap.put("businessType", strH);
                    kotlin.l lVar14 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strY = iVarN2.Y()) != null) {
                if (strY.length() <= 0) {
                    strY = null;
                }
                if (strY != null) {
                    linkedHashMap.put("spreadType", strY);
                    kotlin.l lVar15 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strV = iVarN2.v()) != null) {
                if (strV.length() <= 0) {
                    strV = null;
                }
                if (strV != null) {
                    linkedHashMap.put("invitationCode", strV);
                    kotlin.l lVar16 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strN = iVarN2.n()) != null) {
                if (strN.length() <= 0) {
                    strN = null;
                }
                if (strN != null) {
                    linkedHashMap.put("customShareIcon", strN);
                    kotlin.l lVar17 = kotlin.l.a;
                }
            }
            if (iVarN2 != null && (strF = iVarN2.F()) != null) {
                if (strF.length() <= 0) {
                    strF = null;
                }
                if (strF != null) {
                    linkedHashMap.put("pdp_src", strF);
                    kotlin.l lVar18 = kotlin.l.a;
                }
            }
            AEBasicActivity activity = getActivity();
            if ((activity instanceof AEBasicActivity) && activity.getIntent() != null && (stringExtra3 = activity.getIntent().getStringExtra("_t")) != null && (mapConvertPVParamsToMap = activity.convertPVParamsToMap(stringExtra3)) != null) {
                for (Map.Entry entry : mapConvertPVParamsToMap.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str != null && str2 != null && !linkedHashMap.containsKey(str)) {
                        linkedHashMap.put(str, str2);
                    }
                }
                kotlin.l lVar19 = kotlin.l.a;
            }
            if (activity != null && (intent2 = activity.getIntent()) != null && (stringExtra2 = intent2.getStringExtra("detail.trace.page")) != null && (mapA = dh0.g.a(stringExtra2)) != null) {
                for (Map.Entry entry2 : mapA.entrySet()) {
                    String str3 = (String) entry2.getKey();
                    String str4 = (String) entry2.getValue();
                    if (str3 != null && str4 != null) {
                        linkedHashMap.put(str3, str4);
                    }
                }
                kotlin.l lVar20 = kotlin.l.a;
            }
            if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("tpp")) != null) {
                if (stringExtra.length() <= 0) {
                    stringExtra = null;
                }
                if (stringExtra != null) {
                    try {
                        String strDecode = URLDecoder.decode(stringExtra, "utf-8");
                        int i = ie.a.a;
                        Object object = JSON.parseObject(strDecode, HashMap.class);
                        HashMap map = object instanceof HashMap ? (HashMap) object : null;
                        if (map != null) {
                            for (Map.Entry entry3 : map.entrySet()) {
                                String str5 = (String) entry3.getKey();
                                String str6 = (String) entry3.getValue();
                                if (str5 != null && str5.length() != 0 && str6 != null && str6.length() != 0) {
                                    linkedHashMap.put(str5, str6);
                                }
                            }
                            lVar = kotlin.l.a;
                        }
                        obj = Result.constructor-impl(lVar);
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(kotlin.g.a(th));
                    }
                    Result.box-impl(obj);
                }
            }
        } catch (Exception unused) {
        }
        String appLanguage = LanguageUtil.getAppLanguage();
        kotlin.jvm.internal.i.e(appLanguage, "getAppLanguage()");
        linkedHashMap.put("_lang", appLanguage);
        return linkedHashMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1739176874") ? (String) iSurgeon.surgeon$dispatch("-1739176874", new Object[]{this}) : "Detail";
    }

    @NotNull
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1072166338") ? (String) iSurgeon.surgeon$dispatch("1072166338", new Object[]{this}) : "detail";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744424514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1744424514", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onAttach(@NotNull Context context) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427634609")) {
            iSurgeon.surgeon$dispatch("427634609", new Object[]{this, context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        super/*u51.b*/.onAttach(context);
        try {
            obj = Result.constructor-impl(FirebaseAnalytics.getInstance(context));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        this.C = (FirebaseAnalytics) obj;
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1123683662")) {
            iSurgeon.surgeon$dispatch("-1123683662", new Object[]{this, configuration});
            return;
        }
        kotlin.jvm.internal.i.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.j;
        if (aIDetailBottomBarHelper != null) {
            AIProductDetailViewModel aIProductDetailViewModel = this.a;
            if (aIProductDetailViewModel != null) {
                aIDetailBottomBarHelper.O((JSONObject) aIProductDetailViewModel.r2().d());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        IAppConfig iAppConfigA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088105204")) {
            iSurgeon.surgeon$dispatch("1088105204", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        y51.c cVarB = y51.c.b();
        if (cVarB == null || (iAppConfigA = cVarB.a()) == null || !iAppConfigA.isDebug()) {
            return;
        }
        Toast.makeText(requireContext(), "aiDetail", 0).show();
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-413793264")) {
            return (View) iSurgeon.surgeon$dispatch("-413793264", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559363, viewGroup, false);
    }

    public final void onDestroyView() {
        Context applicationContext;
        DetailBroadcastManager detailBroadcastManager;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622613809")) {
            iSurgeon.surgeon$dispatch("-1622613809", new Object[]{this});
            return;
        }
        DetailLayoutStateTracker detailLayoutStateTracker = this.B;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.l();
        }
        this.B = null;
        x50.a.a.d(this.H);
        com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = this.i;
        if (cVar != null) {
            cVar.k();
        }
        super.onDestroyView();
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel.s1();
        AIProductDetailViewModel aIProductDetailViewModel2 = this.a;
        if (aIProductDetailViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel2.E1();
        AIDetailPageSource aIDetailPageSource = this.d;
        if (aIDetailPageSource == null) {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
        aIDetailPageSource.V();
        com.ahe.android.hybridengine.x0 x0Var = this.e;
        if (x0Var == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            aHEngineH.B();
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.S();
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper2 = this.j;
        if (aIDetailBottomBarHelper2 != null) {
            aIDetailBottomBarHelper2.H();
        }
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null && (detailBroadcastManager = this.n) != null) {
            detailBroadcastManager.c(applicationContext);
        }
        com.aliexpress.android.moduleaidetail.ui.event.m mVar = this.o;
        if (mVar != null) {
            mVar.c();
        }
        com.aliexpress.android.moduleaidetail.ui.event.d dVar = this.p;
        if (dVar != null) {
            dVar.b();
        }
        com.aliexpress.android.moduleaidetail.ui.event.k kVar = this.q;
        if (kVar != null) {
            kVar.c();
        }
        com.aliexpress.android.moduleaidetail.ui.event.n nVar = this.r;
        if (nVar != null) {
            nVar.a();
        }
        com.aliexpress.android.moduleaidetail.ui.event.o oVar = this.s;
        if (oVar != null) {
            oVar.a();
        }
        com.aliexpress.android.moduleaidetail.ui.event.h hVar = this.t;
        if (hVar != null) {
            hVar.c();
        }
        com.aliexpress.android.moduleaidetail.ui.event.a aVar = this.w;
        if (aVar != null) {
            aVar.a();
        }
        com.aliexpress.android.moduleaidetail.ui.event.f fVar = this.x;
        if (fVar != null) {
            fVar.b();
        }
        com.aliexpress.android.moduleaidetail.ui.event.g gVar = this.y;
        if (gVar != null) {
            gVar.c();
        }
        j50.a aVar2 = this.A;
        if (aVar2 != null) {
            j50.a.f(aVar2, "BDG_Back_Btn_Click", "navibar", "back", null, 24);
        }
        com.aliexpress.android.moduleaidetail.ui.event.l lVar = this.z;
        if (lVar != null) {
            lVar.h();
        }
        com.aliexpress.android.moduleaidetail.ui.event.l lVar2 = this.z;
        if (lVar2 != null) {
            lVar2.b();
        }
        com.aliexpress.android.moduleaidetail.ui.bottombar.q0 q0Var = this.E;
        if (q0Var != null) {
            q0Var.b();
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963988472")) {
            iSurgeon.surgeon$dispatch("963988472", new Object[]{this});
            return;
        }
        super.onPause();
        DetailLayoutStateTracker detailLayoutStateTracker = this.B;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.p();
        }
        com.ahe.android.hybridengine.x0 x0Var = this.e;
        if (x0Var == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            aHEngineH.C();
        }
        com.aliexpress.android.moduleaidetail.ui.bottombar.q0 q0Var = this.E;
        if (q0Var != null) {
            q0Var.e();
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466658063")) {
            iSurgeon.surgeon$dispatch("1466658063", new Object[]{this});
            return;
        }
        super.onResume();
        DetailLayoutStateTracker detailLayoutStateTracker = this.B;
        if (detailLayoutStateTracker != null) {
            detailLayoutStateTracker.q();
        }
        com.ahe.android.hybridengine.x0 x0Var = this.e;
        if (x0Var == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            aHEngineH.D();
        }
        AIDetailBottomBarHelper aIDetailBottomBarHelper = this.j;
        if (aIDetailBottomBarHelper != null) {
            aIDetailBottomBarHelper.P();
        }
        com.aliexpress.android.moduleaidetail.ui.event.l lVar = this.z;
        if (lVar != null) {
            lVar.c(null);
        }
        x3();
        com.aliexpress.android.moduleaidetail.ui.bottombar.q0 q0Var = this.E;
        if (q0Var != null) {
            q0Var.f();
        }
    }

    public final void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1007093260")) {
            iSurgeon.surgeon$dispatch("1007093260", new Object[]{this});
            return;
        }
        super.onStart();
        com.ahe.android.hybridengine.x0 x0Var = this.e;
        if (x0Var == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            aHEngineH.I();
        }
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1569304282")) {
            iSurgeon.surgeon$dispatch("1569304282", new Object[]{this});
            return;
        }
        super.onStop();
        com.ahe.android.hybridengine.x0 x0Var = this.e;
        if (x0Var == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        AHEngine aHEngineH = x0Var.h();
        if (aHEngineH != null) {
            aHEngineH.J();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$7] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$8] */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager] */
    /* JADX WARN: Type inference failed for: r1v126, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v148, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$1] */
    /* JADX WARN: Type inference failed for: r1v39, types: [com.aliexpress.android.moduleaidetail.ui.event.f] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$4] */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.View, com.aliexpress.android.moduleaidetail.ui.liftbar.AILiftBarView] */
    /* JADX WARN: Type inference failed for: r2v90, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$2] */
    /* JADX WARN: Type inference failed for: r4v134 */
    /* JADX WARN: Type inference failed for: r4v135 */
    /* JADX WARN: Type inference failed for: r4v136 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v48, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$2] */
    /* JADX WARN: Type inference failed for: r4v55, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$1] */
    /* JADX WARN: Type inference failed for: r4v61, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$3] */
    /* JADX WARN: Type inference failed for: r4v63, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$4] */
    /* JADX WARN: Type inference failed for: r4v65, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$5] */
    /* JADX WARN: Type inference failed for: r4v67, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$6] */
    /* JADX WARN: Type inference failed for: r4v69, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$7] */
    /* JADX WARN: Type inference failed for: r4v74, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$9] */
    /* JADX WARN: Type inference failed for: r4v78, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$11] */
    /* JADX WARN: Type inference failed for: r4v80, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$12] */
    /* JADX WARN: Type inference failed for: r4v88, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$2] */
    /* JADX WARN: Type inference failed for: r5v41, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$3] */
    /* JADX WARN: Type inference failed for: r5v42, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$3] */
    /* JADX WARN: Type inference failed for: r6v1, types: [h50.a] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    /* JADX WARN: Type inference failed for: r6v20, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$4] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBuyNowResultHandler$scheduler$1] */
    /* JADX WARN: Type inference failed for: r7v16, types: [com.aliexpress.android.moduleaidetail.ui.toolbar.c] */
    /* JADX WARN: Type inference failed for: r7v18, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBottomBar$helper$1] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$4] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$1] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$5] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$onViewCreated$6] */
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
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) throws Throwable {
        final kv1.a<AIProductDetailFragment> aVar;
        Throwable th;
        char c;
        ?? stringExtra;
        Intent intent;
        String queryParameter;
        Intent intent2;
        ?? r6;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Context applicationContext;
        DetailBroadcastManager detailBroadcastManager;
        String string;
        Intent intent3;
        Uri data;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1642923507")) {
            iSurgeon.surgeon$dispatch("-1642923507", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        ?? r7 = h50.a.a;
        this.a = r7.h();
        x50.a.a.a(this.H);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AIDetailPageSource aIDetailPageSourceF = r7.f(contextRequireContext, aIProductDetailViewModel, new kv1.a<Activity>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Activity m691invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "1102401298") ? (Activity) iSurgeon2.surgeon$dispatch("1102401298", new Object[]{this}) : AIProductDetailFragment.this.getActivity();
            }
        });
        this.d = aIDetailPageSourceF;
        if (aIDetailPageSourceF == null) {
            kotlin.jvm.internal.i.o("pageSource");
            throw null;
        }
        this.b = r7.c(aIDetailPageSourceF);
        this.c = r7.e();
        j50.a aVar2 = new j50.a(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "-440552406") ? (Map) iSurgeon2.surgeon$dispatch("-440552406", new Object[]{this}) : AIProductDetailFragment.j3(AIProductDetailFragment.this);
            }
        });
        aVar2.i(this);
        this.A = aVar2;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1514833002")) {
            aVar = (kv1.a) iSurgeon2.surgeon$dispatch("-1514833002", new Object[]{this});
        } else if (e50.a.a.a()) {
            final WeakReference weakReference = new WeakReference(this);
            aVar = new kv1.a<AIProductDetailFragment>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$createAheCallbackFragmentProvider$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final AIProductDetailFragment m665invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "192591640") ? (AIProductDetailFragment) iSurgeon3.surgeon$dispatch("192591640", new Object[]{this}) : weakReference.get();
                }
            };
        } else {
            aVar = new kv1.a<AIProductDetailFragment>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$createAheCallbackFragmentProvider$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final AIProductDetailFragment m666invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-364502260") ? (AIProductDetailFragment) iSurgeon3.surgeon$dispatch("-364502260", new Object[]{this}) : this.this$0;
                }
            };
        }
        com.ahe.android.hybridengine.x0 x0VarB = r7.b(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m693invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m693invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1724363405")) {
                    iSurgeon3.surgeon$dispatch("-1724363405", new Object[]{this});
                    return;
                }
                AIProductDetailFragment aIProductDetailFragment = (AIProductDetailFragment) aVar.invoke();
                if (aIProductDetailFragment != null) {
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel2 != null) {
                        aIProductDetailViewModel2.h4();
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }
        }, new kv1.a<Activity>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Activity m694invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "957628182")) {
                    return (Activity) iSurgeon3.surgeon$dispatch("957628182", new Object[]{this});
                }
                AIProductDetailFragment aIProductDetailFragment = (AIProductDetailFragment) aVar.invoke();
                if (aIProductDetailFragment != null) {
                    return aIProductDetailFragment.getActivity();
                }
                return null;
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m695invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m695invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1466197967")) {
                    iSurgeon3.surgeon$dispatch("-1466197967", new Object[]{this});
                    return;
                }
                AIProductDetailFragment aIProductDetailFragment = (AIProductDetailFragment) aVar.invoke();
                if (aIProductDetailFragment != null) {
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel2 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    boolean zL2 = aIProductDetailViewModel2.l2();
                    AIProductDetailViewModel aIProductDetailViewModel3 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel3 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aIProductDetailViewModel3.e4();
                    AIProductDetailViewModel aIProductDetailViewModel4 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel4 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    aIProductDetailViewModel4.A4();
                    if (zL2) {
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel5 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel5 != null) {
                        aIProductDetailViewModel5.w3();
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }
        }, new kv1.p<JSONObject, JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((JSONObject) obj, (JSONObject) obj2);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "777435024")) {
                    iSurgeon3.surgeon$dispatch("777435024", new Object[]{this, jSONObject, jSONObject2});
                    return;
                }
                AIProductDetailFragment aIProductDetailFragment = (AIProductDetailFragment) aVar.invoke();
                if (aIProductDetailFragment != null) {
                    AIDetailPageSource aIDetailPageSource = aIProductDetailFragment.d;
                    if (aIDetailPageSource == null) {
                        kotlin.jvm.internal.i.o("pageSource");
                        throw null;
                    }
                    aIDetailPageSource.i0(jSONObject, jSONObject2);
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel2 != null) {
                        aIProductDetailViewModel2.Y3(jSONObject);
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment.onViewCreated.8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m696invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m696invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1208032529")) {
                    iSurgeon3.surgeon$dispatch("-1208032529", new Object[]{this});
                    return;
                }
                AIProductDetailFragment aIProductDetailFragment = (AIProductDetailFragment) aVar.invoke();
                if (aIProductDetailFragment != null) {
                    AIProductDetailViewModel aIProductDetailViewModel2 = aIProductDetailFragment.a;
                    if (aIProductDetailViewModel2 != null) {
                        aIProductDetailViewModel2.w3();
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }
        });
        this.e = x0VarB;
        if (x0VarB == null) {
            kotlin.jvm.internal.i.o("aheEngineRouter");
            throw null;
        }
        j50.a aVar3 = this.A;
        if (aVar3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f = r7.a(x0VarB, aVar3);
        this.g = r7.g();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1012752818")) {
            iSurgeon3.surgeon$dispatch("1012752818", new Object[]{this, view});
            th = null;
            c = 0;
        } else {
            ANCContainerView aNCContainerView = (ANCContainerView) view.findViewById(2131362218);
            Lifecycle lifecycle = getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "lifecycle");
            aNCContainerView.bindObserver(lifecycle);
            RecyclerView recyclerView = aNCContainerView.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            }
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.i.e(contextRequireContext2, "requireContext()");
            aNCContainerView.setAncLayoutManger(new AccurateOffsetStaggeredLayoutManager(contextRequireContext2));
            b bVar = this.b;
            if (bVar == null) {
                kotlin.jvm.internal.i.o("ancViewModel");
                throw null;
            }
            aNCContainerView.setViewModel(bVar);
            if (com.aliexpress.android.moduleaisku.util.z.a.w()) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                th = null;
                kotlin.jvm.internal.i.e(fragmentActivityRequireActivity, "requireActivity()");
                c = 0;
                this.B = new DetailLayoutStateTracker(fragmentActivityRequireActivity, aNCContainerView, "Page_Detail", new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initAncContainer$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Boolean m667invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "554936390")) {
                            return (Boolean) iSurgeon4.surgeon$dispatch("554936390", new Object[]{this});
                        }
                        AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0.a;
                        if (aIProductDetailViewModel2 != null) {
                            return Boolean.valueOf(aIProductDetailViewModel2.h2().f());
                        }
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                });
                AIProductDetailViewModel aIProductDetailViewModel2 = this.a;
                if (aIProductDetailViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aIProductDetailViewModel2.x2().f(getViewLifecycleOwner(), new com.alibaba.arch.lifecycle.c(new kv1.l<kotlin.l, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initAncContainer$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((kotlin.l) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull kotlin.l lVar) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-6262873")) {
                            iSurgeon4.surgeon$dispatch("-6262873", new Object[]{this, lVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(lVar, "it");
                        DetailLayoutStateTracker detailLayoutStateTracker = this.this$0.B;
                        if (detailLayoutStateTracker != null) {
                            detailLayoutStateTracker.o();
                        }
                    }
                }));
                AIProductDetailViewModel aIProductDetailViewModel3 = this.a;
                if (aIProductDetailViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                aIProductDetailViewModel3.Q1().f(getViewLifecycleOwner(), new com.alibaba.arch.lifecycle.c(new kv1.l<Set<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initAncContainer$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Set<String>) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull Set<String> set) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1249396248")) {
                            iSurgeon4.surgeon$dispatch("1249396248", new Object[]{this, set});
                            return;
                        }
                        kotlin.jvm.internal.i.f(set, "it");
                        DetailLayoutStateTracker detailLayoutStateTracker = this.this$0.B;
                        if (detailLayoutStateTracker != null) {
                            detailLayoutStateTracker.j(set);
                        }
                    }
                }));
            } else {
                th = null;
                c = 0;
            }
            a0 a0Var = this.c;
            if (a0Var == null) {
                Throwable th2 = th;
                kotlin.jvm.internal.i.o("componentRegistry");
                throw th2;
            }
            AIProductDetailViewModel aIProductDetailViewModel4 = this.a;
            if (aIProductDetailViewModel4 == null) {
                Throwable th3 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th3;
            }
            com.ahe.android.hybridengine.x0 x0Var = this.e;
            if (x0Var == null) {
                Throwable th4 = th;
                kotlin.jvm.internal.i.o("aheEngineRouter");
                throw th4;
            }
            AIDetailPageSource aIDetailPageSource = this.d;
            if (aIDetailPageSource == null) {
                Throwable th5 = th;
                kotlin.jvm.internal.i.o("pageSource");
                throw th5;
            }
            a0Var.z(aIProductDetailViewModel4, x0Var, aIDetailPageSource, new AIProductDetailFragment$initAncContainer$4(this));
            a0 a0Var2 = this.c;
            if (a0Var2 == null) {
                Throwable th6 = th;
                kotlin.jvm.internal.i.o("componentRegistry");
                throw th6;
            }
            AIDetailPageSource aIDetailPageSource2 = this.d;
            if (aIDetailPageSource2 == null) {
                Throwable th7 = th;
                kotlin.jvm.internal.i.o("pageSource");
                throw th7;
            }
            a0Var2.A(aNCContainerView, aIDetailPageSource2);
            ANCAdapterHelper adapterHelper = aNCContainerView.getAdapterHelper();
            AIDetailAHEAdapterDelegate aIDetailAHEAdapterDelegate = this.f;
            if (aIDetailAHEAdapterDelegate == null) {
                Throwable th8 = th;
                kotlin.jvm.internal.i.o("aheAdapterDelegate");
                throw th8;
            }
            aIDetailAHEAdapterDelegate.setLifecycleOwner(adapterHelper.h());
            adapterHelper.g().E().k(IAncItemModel.class, aIDetailAHEAdapterDelegate);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1652852942")) {
            Object[] objArr = new Object[2];
            objArr[c] = this;
            objArr[1] = view;
            iSurgeon4.surgeon$dispatch("1652852942", objArr);
        } else {
            Toolbar toolbarFindViewById = view.findViewById(2131366872);
            FragmentActivity activity = getActivity();
            d70.a aVar4 = this.g;
            if (aVar4 == null) {
                Throwable th9 = th;
                kotlin.jvm.internal.i.o("toolbarViewModel");
                throw th9;
            }
            this.i = new com.aliexpress.android.moduleaidetail.ui.toolbar.c(activity, toolbarFindViewById, aVar4);
            FragmentActivity activity2 = getActivity();
            ?? data2 = (activity2 == null || (intent2 = activity2.getIntent()) == null) ? th : intent2.getData();
            String strD3 = D3();
            if (data2 == 0 || (queryParameter = data2.getQueryParameter("targetPage")) == null) {
                stringExtra = queryParameter;
                FragmentActivity activity3 = getActivity();
                stringExtra = (activity3 == null || (intent = activity3.getIntent()) == null) ? th : intent.getStringExtra("targetPage");
            }
            stringExtra = queryParameter;
            com.aliexpress.android.moduleaidetail.ui.toolbar.c cVar = this.i;
            if (cVar != null) {
                j50.a aVar5 = this.A;
                if (aVar5 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.p(aVar5);
            }
            ?? r8 = this.i;
            if (r8 != 0) {
                androidx.lifecycle.x viewLifecycleOwner = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
                r8.m(viewLifecycleOwner, strD3, stringExtra, getKvMap());
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1218229755")) {
            Object[] objArr2 = new Object[2];
            objArr2[c] = this;
            objArr2[1] = view;
            iSurgeon5.surgeon$dispatch("1218229755", objArr2);
        } else {
            FragmentActivity activity4 = getActivity();
            AIProductDetailViewModel aIProductDetailViewModel5 = this.a;
            if (aIProductDetailViewModel5 == null) {
                Throwable th10 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th10;
            }
            AIDetailBottomBarHelper aIDetailBottomBarHelperD = r7.d(activity4, view, aIProductDetailViewModel5, new kv1.a<Map<String, String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBottomBar$helper$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final Map<String, String> invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon6, "-1105350401") ? (Map) iSurgeon6.surgeon$dispatch("-1105350401", new Object[]{this}) : this.this$0.getKvMap();
                }
            });
            this.j = aIDetailBottomBarHelperD;
            androidx.lifecycle.x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            aIDetailBottomBarHelperD.L(viewLifecycleOwner2, D3());
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1916281118")) {
                Object[] objArr3 = new Object[1];
                objArr3[c] = this;
                iSurgeon6.surgeon$dispatch("-1916281118", objArr3);
            } else {
                FragmentActivity activity5 = getActivity();
                AIProductDetailViewModel aIProductDetailViewModel6 = this.a;
                if (aIProductDetailViewModel6 == null) {
                    Throwable th11 = th;
                    kotlin.jvm.internal.i.o("viewModel");
                    throw th11;
                }
                com.aliexpress.android.moduleaidetail.ui.bottombar.r0 r0Var = new com.aliexpress.android.moduleaidetail.ui.bottombar.r0(activity5, aIProductDetailViewModel6.X1());
                androidx.lifecycle.x viewLifecycleOwner3 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
                r0Var.c(viewLifecycleOwner3);
                this.D = r0Var;
                AIProductDetailViewModel aIProductDetailViewModel7 = this.a;
                if (aIProductDetailViewModel7 == null) {
                    Throwable th12 = th;
                    kotlin.jvm.internal.i.o("viewModel");
                    throw th12;
                }
                com.aliexpress.android.moduleaidetail.ui.bottombar.q0 q0Var = new com.aliexpress.android.moduleaidetail.ui.bottombar.q0(aIProductDetailViewModel7.X1(), new kv1.a<com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBuyNowResultHandler$scheduler$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g m673invoke() {
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-1713640084")) {
                            return (com.aliexpress.android.moduleaidetail.viewmodel.bottombar.g) iSurgeon7.surgeon$dispatch("-1713640084", new Object[]{this});
                        }
                        AIProductDetailViewModel aIProductDetailViewModel8 = this.this$0.a;
                        if (aIProductDetailViewModel8 != null) {
                            return aIProductDetailViewModel8.q1();
                        }
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                });
                q0Var.d();
                this.E = q0Var;
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-830856919")) {
                Object[] objArr4 = new Object[1];
                objArr4[c] = this;
                iSurgeon7.surgeon$dispatch("-830856919", objArr4);
            } else {
                FragmentManager childFragmentManager = getChildFragmentManager();
                kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
                n70.a aVar6 = new n70.a(childFragmentManager, new kv1.a<FindSimilarRouteParams>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initFindSimilarPopupCoordinator$coordinator$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final FindSimilarRouteParams m677invoke() {
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon8, "-133545900") ? (FindSimilarRouteParams) iSurgeon8.surgeon$dispatch("-133545900", new Object[]{this}) : AIProductDetailFragment.k3(this.this$0);
                    }
                }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initFindSimilarPopupCoordinator$coordinator$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    public final String invoke() {
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "1120976761")) {
                            return (String) iSurgeon8.surgeon$dispatch("1120976761", new Object[]{this});
                        }
                        t70.b bVar2 = t70.b.a;
                        AIProductDetailViewModel aIProductDetailViewModel8 = this.this$0.a;
                        if (aIProductDetailViewModel8 != null) {
                            return bVar2.b((JSONObject) aIProductDetailViewModel8.r2().d());
                        }
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initFindSimilarPopupCoordinator$coordinator$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @Nullable
                    public final String invoke() {
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "1814078458")) {
                            return (String) iSurgeon8.surgeon$dispatch("1814078458", new Object[]{this});
                        }
                        t70.b bVar2 = t70.b.a;
                        AIProductDetailViewModel aIProductDetailViewModel8 = this.this$0.a;
                        if (aIProductDetailViewModel8 != null) {
                            return bVar2.a((JSONObject) aIProductDetailViewModel8.r2().d());
                        }
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }, this.I, new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initFindSimilarPopupCoordinator$coordinator$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Boolean m680invoke() {
                        ISurgeon iSurgeon8 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon8, "624228610")) {
                            return (Boolean) iSurgeon8.surgeon$dispatch("624228610", new Object[]{this});
                        }
                        t70.f fVar = t70.f.a;
                        AIProductDetailViewModel aIProductDetailViewModel8 = this.this$0.a;
                        if (aIProductDetailViewModel8 != null) {
                            return Boolean.valueOf(fVar.a((JSONObject) aIProductDetailViewModel8.r2().d()));
                        }
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                });
                AIProductDetailViewModel aIProductDetailViewModel8 = this.a;
                if (aIProductDetailViewModel8 == null) {
                    Throwable th13 = th;
                    kotlin.jvm.internal.i.o("viewModel");
                    throw th13;
                }
                aIProductDetailViewModel8.Y2().f(getViewLifecycleOwner(), new com.aliexpress.android.aehome.page.o(aVar6, i));
            }
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-133784933")) {
            Object[] objArr5 = new Object[2];
            objArr5[c] = this;
            objArr5[1] = view;
            iSurgeon8.surgeon$dispatch("-133784933", objArr5);
        } else {
            ?? r2 = (AILiftBarView) view.findViewById(2131362223);
            if (r2 != 0) {
                this.k = r2;
                AIProductDetailViewModel aIProductDetailViewModel9 = this.a;
                if (aIProductDetailViewModel9 == null) {
                    Throwable th14 = th;
                    kotlin.jvm.internal.i.o("viewModel");
                    throw th14;
                }
                if (aIProductDetailViewModel9.q3()) {
                    r2.setVisibility(8);
                    this.v = true;
                }
                r2.setCommonParamsProvider(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initLiftBar$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final Map<String, String> invoke() {
                        ISurgeon iSurgeon9 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon9, "1447497367") ? (Map) iSurgeon9.surgeon$dispatch("1447497367", new Object[]{this}) : AIProductDetailFragment.j3(this.this$0);
                    }
                });
                ANCContainerView aNCContainerView2 = (ANCContainerView) view.findViewById(2131362218);
                if (aNCContainerView2 != null) {
                    Context contextRequireContext3 = requireContext();
                    kotlin.jvm.internal.i.e(contextRequireContext3, "requireContext()");
                    int iH3 = H3() + dh0.c0.g(contextRequireContext3);
                    ViewGroup.LayoutParams layoutParams = r2.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        r6 = th;
                    }
                    if (r6 != 0) {
                        r6 = marginLayoutParams;
                        ((ViewGroup.MarginLayoutParams) r6).topMargin = iH3;
                        r2.setLayoutParams(r6);
                    }
                    r6 = marginLayoutParams;
                    r2.setOnTabClickListener(new AIProductDetailFragment$initLiftBar$3(this, contextRequireContext3, aNCContainerView2));
                    r2.bindScrollListener(aNCContainerView2, this.l);
                    View viewFindViewById = view.findViewById(2131364380);
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(new com.aliexpress.android.aeaicart.ui.floor.k(aNCContainerView2, i));
                    }
                    RecyclerView recyclerView2 = aNCContainerView2.getRecyclerView();
                    if (recyclerView2 != null) {
                        recyclerView2.addOnScrollListener(new g1(this, contextRequireContext3, viewFindViewById));
                    }
                }
            }
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "745345055")) {
            Object[] objArr6 = new Object[1];
            objArr6[c] = this;
            iSurgeon9.surgeon$dispatch("745345055", objArr6);
        } else {
            this.n = new DetailBroadcastManager(new b1(this));
            Context context = getContext();
            if (context != null && (applicationContext = context.getApplicationContext()) != null && (detailBroadcastManager = this.n) != null) {
                detailBroadcastManager.b(applicationContext);
            }
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-1451955731")) {
            Object[] objArr7 = new Object[1];
            objArr7[c] = this;
            iSurgeon10.surgeon$dispatch("-1451955731", objArr7);
        } else {
            h1 h1Var = new h1(this);
            androidx.lifecycle.x viewLifecycleOwner4 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner4, "viewLifecycleOwner");
            com.aliexpress.android.moduleaidetail.ui.event.m mVar = new com.aliexpress.android.moduleaidetail.ui.event.m(h1Var, viewLifecycleOwner4);
            this.o = mVar;
            mVar.b();
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-712092582")) {
            Object[] objArr8 = new Object[1];
            objArr8[c] = this;
            iSurgeon11.surgeon$dispatch("-712092582", objArr8);
        } else {
            com.aliexpress.android.moduleaidetail.ui.event.d dVar = new com.aliexpress.android.moduleaidetail.ui.event.d(new y0(this), new kv1.a<Activity>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Activity m668invoke() {
                    ISurgeon iSurgeon12 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon12, "1770924678") ? (Activity) iSurgeon12.surgeon$dispatch("1770924678", new Object[]{this}) : this.this$0.getActivity();
                }
            }, new kv1.a<View>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final View m669invoke() {
                    ISurgeon iSurgeon12 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon12, "-1987301181")) {
                        return (View) iSurgeon12.surgeon$dispatch("-1987301181", new Object[]{this});
                    }
                    View view2 = this.this$0.getView();
                    if (view2 != null) {
                        return view2.findViewById(2131368389);
                    }
                    return null;
                }
            });
            this.p = dVar;
            androidx.lifecycle.x viewLifecycleOwner5 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner5, "viewLifecycleOwner");
            AIProductDetailViewModel aIProductDetailViewModel10 = this.a;
            if (aIProductDetailViewModel10 == null) {
                Throwable th15 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th15;
            }
            dVar.c(viewLifecycleOwner5, aIProductDetailViewModel10.r2());
            com.aliexpress.android.moduleaidetail.ui.event.k kVar = new com.aliexpress.android.moduleaidetail.ui.event.k(new kv1.a<Activity>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Activity m670invoke() {
                    ISurgeon iSurgeon12 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon12, "1698538120") ? (Activity) iSurgeon12.surgeon$dispatch("1698538120", new Object[]{this}) : this.this$0.getActivity();
                }
            });
            this.q = kVar;
            androidx.lifecycle.x viewLifecycleOwner6 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner6, "viewLifecycleOwner");
            AIProductDetailViewModel aIProductDetailViewModel11 = this.a;
            if (aIProductDetailViewModel11 == null) {
                Throwable th16 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th16;
            }
            kVar.e(viewLifecycleOwner6, aIProductDetailViewModel11.U2());
            com.aliexpress.android.moduleaidetail.ui.event.n nVar = new com.aliexpress.android.moduleaidetail.ui.event.n();
            this.r = nVar;
            androidx.lifecycle.x viewLifecycleOwner7 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner7, "viewLifecycleOwner");
            nVar.b(viewLifecycleOwner7);
            new kv1.a<Activity>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBatchBHandlers$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Activity m671invoke() {
                    ISurgeon iSurgeon12 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon12, "1626151562") ? (Activity) iSurgeon12.surgeon$dispatch("1626151562", new Object[]{this}) : this.this$0.getActivity();
                }
            };
            com.aliexpress.android.moduleaidetail.ui.event.o oVar = new com.aliexpress.android.moduleaidetail.ui.event.o();
            this.s = oVar;
            androidx.lifecycle.x viewLifecycleOwner8 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner8, "viewLifecycleOwner");
            com.aliexpress.android.moduleaidetail.ui.event.o.b(oVar, viewLifecycleOwner8);
        }
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "-771083096")) {
            Object[] objArr9 = new Object[1];
            objArr9[c] = this;
            iSurgeon12.surgeon$dispatch("-771083096", objArr9);
        } else {
            this.t = new com.aliexpress.android.moduleaidetail.ui.event.h(new e1(this));
        }
        ISurgeon iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "459396708")) {
            Object[] objArr10 = new Object[1];
            objArr10[c] = this;
            iSurgeon13.surgeon$dispatch("459396708", objArr10);
        } else {
            com.aliexpress.android.moduleaidetail.ui.event.a aVar7 = new com.aliexpress.android.moduleaidetail.ui.event.a(requireActivity());
            this.w = aVar7;
            aVar7.b("goToStore", new g60.h(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m683invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m683invoke() {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "1286235725")) {
                        iSurgeon14.surgeon$dispatch("1286235725", new Object[]{this});
                    } else {
                        AIProductDetailFragment.o3(this.this$0);
                    }
                }
            }));
            aVar7.b("openUrl", new g60.k());
            aVar7.b("zipcodeClick", new g60.l(new AIProductDetailFragment$initUltronEventRegistrar$2(this)));
            aVar7.b("goToReviewPic", new g60.f());
            aVar7.b("newReviewClick", new g60.j(new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "523769669")) {
                        iSurgeon14.surgeon$dispatch("523769669", new Object[]{this, jSONObject});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    AppCompatActivity activity6 = this.this$0.getActivity();
                    AppCompatActivity appCompatActivity = activity6 instanceof AppCompatActivity ? activity6 : null;
                    if (appCompatActivity == null) {
                        return;
                    }
                    l60.d dVar2 = l60.d.a;
                    AIProductDetailViewModel aIProductDetailViewModel12 = this.this$0.a;
                    if (aIProductDetailViewModel12 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    String strF2 = aIProductDetailViewModel12.F2();
                    AIProductDetailViewModel aIProductDetailViewModel13 = this.this$0.a;
                    if (aIProductDetailViewModel13 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    JSONObject jSONObject2 = (JSONObject) aIProductDetailViewModel13.r2().d();
                    String string2 = jSONObject2 != null ? jSONObject2.getString("pdpReviewParams") : null;
                    final AIProductDetailFragment aIProductDetailFragment = this.this$0;
                    kv1.a<kotlin.l> aVar8 = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$3.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m685invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m685invoke() {
                            ISurgeon iSurgeon15 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon15, "-2134190434")) {
                                iSurgeon15.surgeon$dispatch("-2134190434", new Object[]{this});
                                return;
                            }
                            TabLayout tabLayout = aIProductDetailFragment.k;
                            if (tabLayout == null || tabLayout.getVisibility() != 0) {
                                return;
                            }
                            TabLayout tabLayout2 = aIProductDetailFragment.k;
                            if (tabLayout2 != null) {
                                tabLayout2.setVisibility(8);
                            }
                            aIProductDetailFragment.v = true;
                        }
                    };
                    final AIProductDetailFragment aIProductDetailFragment2 = this.this$0;
                    dVar2.b(appCompatActivity, jSONObject, strF2, string2, aVar8, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$3.2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m686invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m686invoke() {
                            ISurgeon iSurgeon15 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon15, "-2005107715")) {
                                iSurgeon15.surgeon$dispatch("-2005107715", new Object[]{this});
                                return;
                            }
                            AIProductDetailViewModel aIProductDetailViewModel14 = aIProductDetailFragment2.a;
                            if (aIProductDetailViewModel14 == null) {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                            if (aIProductDetailViewModel14.q3()) {
                                AIProductDetailViewModel aIProductDetailViewModel15 = aIProductDetailFragment2.a;
                                if (aIProductDetailViewModel15 == null) {
                                    kotlin.jvm.internal.i.o("viewModel");
                                    throw null;
                                }
                                if (!aIProductDetailViewModel15.l2()) {
                                    return;
                                }
                            }
                            AIProductDetailFragment aIProductDetailFragment3 = aIProductDetailFragment2;
                            if (aIProductDetailFragment3.v) {
                                TabLayout tabLayout = aIProductDetailFragment3.k;
                                if (tabLayout != null) {
                                    tabLayout.setVisibility(0);
                                }
                                aIProductDetailFragment2.v = false;
                            }
                        }
                    });
                }
            }));
            aVar7.b("buyerShowClick", new g60.c(new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-1176970810")) {
                        iSurgeon14.surgeon$dispatch("-1176970810", new Object[]{this, jSONObject});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, "params");
                    AppCompatActivity activity6 = this.this$0.getActivity();
                    AppCompatActivity appCompatActivity = activity6 instanceof AppCompatActivity ? activity6 : null;
                    if (appCompatActivity == null) {
                        return;
                    }
                    l60.c cVar2 = l60.c.a;
                    AIProductDetailViewModel aIProductDetailViewModel12 = this.this$0.a;
                    if (aIProductDetailViewModel12 != null) {
                        cVar2.b(appCompatActivity, jSONObject, aIProductDetailViewModel12.F2());
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }));
            aVar7.b("goToH5Description", new g60.d(new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Boolean) obj).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(boolean z) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "45035563")) {
                        iSurgeon14.surgeon$dispatch("45035563", new Object[]{this, Boolean.valueOf(z)});
                        return;
                    }
                    FragmentActivity activity6 = this.this$0.getActivity();
                    if (activity6 == null) {
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel12 = this.this$0.a;
                    if (aIProductDetailViewModel12 != null) {
                        Nav.d(activity6).c(198).C(aIProductDetailViewModel12.z1(z)).z("https://m.aliexpress.com/app/web_view.htm");
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }));
            aVar7.b("goToSku", new g60.g(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "2072039666")) {
                        iSurgeon14.surgeon$dispatch("2072039666", new Object[]{this, str});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "from");
                    com.aliexpress.android.moduleaisku.util.z zVar = com.aliexpress.android.moduleaisku.util.z.a;
                    AIProductDetailViewModel aIProductDetailViewModel12 = this.this$0.a;
                    if (aIProductDetailViewModel12 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (zVar.b0((JSONObject) aIProductDetailViewModel12.r2().d())) {
                        str = "from_group_buy";
                    }
                    AIProductDetailViewModel aIProductDetailViewModel13 = this.this$0.a;
                    if (aIProductDetailViewModel13 != null) {
                        aIProductDetailViewModel13.j3(0, str);
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            }));
            aVar7.b("trackClick", new g60.o(new kv1.q<String, Map<String, String>, Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (Map<String, String>) obj2, ((Boolean) obj3).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @NotNull Map<String, String> map, boolean z) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "1272349312")) {
                        iSurgeon14.surgeon$dispatch("1272349312", new Object[]{this, str, map, Boolean.valueOf(z)});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                    kotlin.jvm.internal.i.f(map, "params");
                    AIProductDetailFragment.p3(this.this$0, str, map, z);
                }
            }));
            aVar7.b("placeOrder", new g60.b());
            aVar7.b("showFeedbackLegalInfo", new g60.n(new AIProductDetailFragment$initUltronEventRegistrar$8(this)));
            aVar7.b("popHalfH5Page", new g60.m(new kv1.q<String, String, Double, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (Double) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str, @Nullable String str2, @Nullable Double d) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "371972515")) {
                        iSurgeon14.surgeon$dispatch("371972515", new Object[]{this, str, str2, d});
                        return;
                    }
                    if (str == null || str.length() == 0) {
                        return;
                    }
                    Bundle bundleA = androidx.recyclerview.widget.c.a(DialogData.ActionBtn.ACTION_URL, str);
                    if (str2 != null) {
                        bundleA.putString("_title", str2);
                    }
                    if (d != null) {
                        double dDoubleValue = d.doubleValue();
                        if (dDoubleValue > 0.0d && dDoubleValue <= 1.0d) {
                            bundleA.putDouble("heightFactor", dDoubleValue);
                        }
                    }
                    bundleA.putBoolean("showH5Overlay", true);
                    FragmentActivity activity6 = this.this$0.getActivity();
                    if (activity6 != null) {
                        Nav.d(activity6).C(bundleA).z("https://m.aliexpress.com/app/tips_overlay.htm");
                    }
                }
            }));
            aVar7.b("pdpCollectCoupon", new g60.a(new AIProductDetailFragment$initUltronEventRegistrar$10(this)));
            aVar7.b("showInstallmentForm", new g60.i(new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject) {
                    Object obj;
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "1180522070")) {
                        iSurgeon14.surgeon$dispatch("1180522070", new Object[]{this, jSONObject});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, "installmentInfo");
                    try {
                        obj = Result.constructor-impl((b60.c) JSON.toJavaObject(jSONObject, b60.c.class));
                    } catch (Throwable th17) {
                        obj = Result.constructor-impl(kotlin.g.a(th17));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    b60.c cVar2 = (b60.c) obj;
                    if (cVar2 == null) {
                        return;
                    }
                    FragmentManager parentFragmentManager = this.this$0.getParentFragmentManager();
                    kotlin.jvm.internal.i.e(parentFragmentManager, "parentFragmentManager");
                    InstallmentListFragment installmentListFragment = new InstallmentListFragment();
                    installmentListFragment.G2(cVar2);
                    installmentListFragment.show(parentFragmentManager, "InstallmentListFragment");
                }
            }));
            aVar7.b("goToItemSpec", new g60.e(new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((JSONObject) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable JSONObject jSONObject) {
                    Bundle bundle2;
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-520218409")) {
                        iSurgeon14.surgeon$dispatch("-520218409", new Object[]{this, jSONObject});
                        return;
                    }
                    Context context2 = this.this$0.getContext();
                    if (context2 == null) {
                        return;
                    }
                    if (jSONObject != null ? kotlin.jvm.internal.i.a(jSONObject.getBoolean("showPropsGroups"), Boolean.TRUE) : false) {
                        bundle2 = new Bundle();
                        bundle2.putString("propGroups", jSONObject.getString("propGroups"));
                        bundle2.putBoolean("isGalaxy", true);
                        bundle2.putBoolean("showSpec", true);
                    } else {
                        bundle2 = new Bundle();
                        bundle2.putString("title", context2.getString(2131887569));
                        bundle2.putString("props", jSONObject != null ? jSONObject.getString("allAppGroups") : null);
                        bundle2.putBoolean("isGalaxy", true);
                    }
                    a9.f.a(context2, bundle2, "https://m.aliexpress.com/app/tips_overlay.htm");
                }
            }));
            aVar7.b("scrollToIndex", new s70.f(new kv1.p<Integer, AHERuntimeContext, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$13
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Number) obj).intValue(), (AHERuntimeContext) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(int i2, @Nullable AHERuntimeContext aHERuntimeContext) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "-1071148681")) {
                        iSurgeon14.surgeon$dispatch("-1071148681", new Object[]{this, Integer.valueOf(i2), aHERuntimeContext});
                    } else {
                        this.this$0.y3().d(i2, aHERuntimeContext);
                    }
                }
            }));
            aVar7.b("onScrollEnd", new s70.e(new kv1.l<AHERuntimeContext, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initUltronEventRegistrar$14
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AHERuntimeContext) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable AHERuntimeContext aHERuntimeContext) {
                    ISurgeon iSurgeon14 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon14, "497733123")) {
                        iSurgeon14.surgeon$dispatch("497733123", new Object[]{this, aHERuntimeContext});
                    } else {
                        this.this$0.y3().c(aHERuntimeContext);
                    }
                }
            }));
        }
        ISurgeon iSurgeon14 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon14, "38650546")) {
            Object[] objArr11 = new Object[1];
            objArr11[c] = this;
            iSurgeon14.surgeon$dispatch("38650546", objArr11);
        } else {
            ?? fVar = new com.aliexpress.android.moduleaidetail.ui.event.f(new c1(this));
            this.x = fVar;
            androidx.lifecycle.x viewLifecycleOwner9 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner9, "viewLifecycleOwner");
            AIProductDetailViewModel aIProductDetailViewModel12 = this.a;
            if (aIProductDetailViewModel12 == null) {
                Throwable th17 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th17;
            }
            fVar.c(viewLifecycleOwner9, aIProductDetailViewModel12.d2(), new kv1.a<JSONObject>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final JSONObject m674invoke() {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "1925273050")) {
                        return (JSONObject) iSurgeon15.surgeon$dispatch("1925273050", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel13 = this.this$0.a;
                    if (aIProductDetailViewModel13 != null) {
                        return (JSONObject) aIProductDetailViewModel13.r2().d();
                    }
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            }, new kv1.a<String>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                public final String invoke() {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "526537127")) {
                        return (String) iSurgeon15.surgeon$dispatch("526537127", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel13 = this.this$0.a;
                    if (aIProductDetailViewModel13 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    c60.c cVar2 = (c60.c) aIProductDetailViewModel13.X2().v().d();
                    if (cVar2 != null) {
                        return cVar2.f();
                    }
                    return null;
                }
            }, new kv1.a<Boolean>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initCartDataRefreshHandler$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m676invoke() {
                    ISurgeon iSurgeon15 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon15, "-634846987")) {
                        return (Boolean) iSurgeon15.surgeon$dispatch("-634846987", new Object[]{this});
                    }
                    AIProductDetailViewModel aIProductDetailViewModel13 = this.this$0.a;
                    if (aIProductDetailViewModel13 != null) {
                        return Boolean.valueOf(aIProductDetailViewModel13.X2().e());
                    }
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
            });
        }
        ISurgeon iSurgeon15 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon15, "-2130823401")) {
            Object[] objArr12 = new Object[1];
            objArr12[c] = this;
            iSurgeon15.surgeon$dispatch("-2130823401", objArr12);
        } else {
            com.aliexpress.android.moduleaidetail.ui.event.g gVar = new com.aliexpress.android.moduleaidetail.ui.event.g(new d1(this));
            this.y = gVar;
            gVar.b();
        }
        ISurgeon iSurgeon16 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon16, "-784207258")) {
            Object[] objArr13 = new Object[1];
            objArr13[c] = this;
            iSurgeon16.surgeon$dispatch("-784207258", objArr13);
        } else {
            AIProductDetailViewModel aIProductDetailViewModel13 = this.a;
            if (aIProductDetailViewModel13 == null) {
                Throwable th18 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th18;
            }
            com.aliexpress.android.moduleaidetail.ui.event.l lVar = new com.aliexpress.android.moduleaidetail.ui.event.l(this, aIProductDetailViewModel13);
            this.z = lVar;
            lVar.d();
            com.aliexpress.android.moduleaidetail.ui.event.l lVar2 = this.z;
            if (lVar2 != null) {
                androidx.lifecycle.x viewLifecycleOwner10 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner10, "viewLifecycleOwner");
                AIProductDetailViewModel aIProductDetailViewModel14 = this.a;
                if (aIProductDetailViewModel14 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw th;
                }
                lVar2.g(viewLifecycleOwner10, aIProductDetailViewModel14.n2());
            }
            x3();
        }
        ISurgeon iSurgeon17 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon17, "-559787643")) {
            Object[] objArr14 = new Object[1];
            objArr14[c] = this;
            iSurgeon17.surgeon$dispatch("-559787643", objArr14);
        } else {
            k50.b bVar2 = k50.b.a;
            if (bVar2.a(this.C)) {
                bVar2.b(this.C, D3());
            }
        }
        ISurgeon iSurgeon18 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon18, "1783589555")) {
            Object[] objArr15 = new Object[1];
            objArr15[c] = this;
            iSurgeon18.surgeon$dispatch("1783589555", objArr15);
        } else {
            AIProductDetailViewModel aIProductDetailViewModel15 = this.a;
            if (aIProductDetailViewModel15 == null) {
                Throwable th19 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th19;
            }
            final int i2 = 0;
            aIProductDetailViewModel15.f2().f(getViewLifecycleOwner(), new e0(this, i2));
            AIProductDetailViewModel aIProductDetailViewModel16 = this.a;
            if (aIProductDetailViewModel16 == null) {
                Throwable th20 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th20;
            }
            aIProductDetailViewModel16.L2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.f0
                public final void onChanged(Object obj) {
                    switch (i2) {
                        case 0:
                            AIProductDetailFragment.h3((AIProductDetailFragment) this, (com.aliexpress.android.moduleaidetail.viewmodel.k) obj);
                            break;
                        default:
                            OpenVerifyEmailFragment.q3(this, (com.alibaba.arch.i) obj);
                            break;
                    }
                }
            });
            AIProductDetailViewModel aIProductDetailViewModel17 = this.a;
            if (aIProductDetailViewModel17 == null) {
                Throwable th21 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th21;
            }
            aIProductDetailViewModel17.k2().f(getViewLifecycleOwner(), new k0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel18 = this.a;
            if (aIProductDetailViewModel18 == null) {
                Throwable th22 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th22;
            }
            aIProductDetailViewModel18.D2().f(getViewLifecycleOwner(), new l0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel19 = this.a;
            if (aIProductDetailViewModel19 == null) {
                Throwable th23 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th23;
            }
            aIProductDetailViewModel19.n2().f(getViewLifecycleOwner(), new com.alibaba.global.payment.cards.a(this, 1));
            AIProductDetailViewModel aIProductDetailViewModel20 = this.a;
            if (aIProductDetailViewModel20 == null) {
                Throwable th24 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th24;
            }
            final int i3 = 0;
            aIProductDetailViewModel20.S2().f(getViewLifecycleOwner(), new m0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel21 = this.a;
            if (aIProductDetailViewModel21 == null) {
                Throwable th25 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th25;
            }
            aIProductDetailViewModel21.R1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.n0
                public final void onChanged(Object obj) {
                    switch (i3) {
                        case 0:
                            AIProductDetailFragment.S2(this, (kotlin.l) obj);
                            break;
                        default:
                            AEPaymentResultFragment2.H3(this, (IDMComponent) obj);
                            break;
                    }
                }
            });
            AIProductDetailViewModel aIProductDetailViewModel22 = this.a;
            if (aIProductDetailViewModel22 == null) {
                Throwable th26 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th26;
            }
            aIProductDetailViewModel22.y2().f(getViewLifecycleOwner(), new com.alibaba.global.payment.cards.c(this, 1));
            AIProductDetailViewModel aIProductDetailViewModel23 = this.a;
            if (aIProductDetailViewModel23 == null) {
                Throwable th27 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th27;
            }
            final int i4 = 0;
            aIProductDetailViewModel23.L1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.o0
                public final void onChanged(Object obj) {
                    switch (i4) {
                        case 0:
                            AIProductDetailFragment.F2(this, (JSONObject) obj);
                            break;
                        case 1:
                            AEPaymentResultFragment2.G3(this, (JSONObject) obj);
                            break;
                        default:
                            KRHomeFragmentV5.n3(this, (lt.c) obj);
                            break;
                    }
                }
            });
            AIProductDetailViewModel aIProductDetailViewModel24 = this.a;
            if (aIProductDetailViewModel24 == null) {
                Throwable th28 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th28;
            }
            aIProductDetailViewModel24.S1().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.p0
                public final void onChanged(Object obj) {
                    switch (i4) {
                        case 0:
                            AIProductDetailFragment.M2(this, (com.alibaba.arch.i) obj);
                            break;
                        case 1:
                            AEPaymentResultFragment2.I3(this, (com.alibaba.arch.i) obj);
                            break;
                        default:
                            KRHomeFragmentV5.G2(this, (com.aliexpress.module.home.homev3.dx.f) obj);
                            break;
                    }
                }
            });
            AIProductDetailViewModel aIProductDetailViewModel25 = this.a;
            if (aIProductDetailViewModel25 == null) {
                Throwable th29 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th29;
            }
            aIProductDetailViewModel25.W1().f(getViewLifecycleOwner(), new com.aliexpress.android.aesearch.srp.module.brandzone.b(this, 1));
            AIProductDetailViewModel aIProductDetailViewModel26 = this.a;
            if (aIProductDetailViewModel26 == null) {
                Throwable th30 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th30;
            }
            int i5 = 0;
            aIProductDetailViewModel26.g2().f(getViewLifecycleOwner(), new q0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel27 = this.a;
            if (aIProductDetailViewModel27 == null) {
                Throwable th31 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th31;
            }
            aIProductDetailViewModel27.I2().f(getViewLifecycleOwner(), new r0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel28 = this.a;
            if (aIProductDetailViewModel28 == null) {
                Throwable th32 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th32;
            }
            aIProductDetailViewModel28.h3().f(getViewLifecycleOwner(), new s0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel29 = this.a;
            if (aIProductDetailViewModel29 == null) {
                Throwable th33 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th33;
            }
            aIProductDetailViewModel29.i2().f(getViewLifecycleOwner(), new t0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel30 = this.a;
            if (aIProductDetailViewModel30 == null) {
                Throwable th34 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th34;
            }
            aIProductDetailViewModel30.X2().r().f(getViewLifecycleOwner(), new u0(this, i5));
            AIProductDetailViewModel aIProductDetailViewModel31 = this.a;
            if (aIProductDetailViewModel31 == null) {
                Throwable th35 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th35;
            }
            aIProductDetailViewModel31.O2().f(getViewLifecycleOwner(), new v0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel32 = this.a;
            if (aIProductDetailViewModel32 == null) {
                Throwable th36 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th36;
            }
            aIProductDetailViewModel32.r2().f(getViewLifecycleOwner(), new com.alibaba.global.payment.ui.fragments.a(this, 1));
            AIProductDetailViewModel aIProductDetailViewModel33 = this.a;
            if (aIProductDetailViewModel33 == null) {
                Throwable th37 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th37;
            }
            aIProductDetailViewModel33.X2().v().f(getViewLifecycleOwner(), new com.alibaba.global.payment.ui.fragments.b(this, 1));
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = kotlin.collections.i0.e();
            AIProductDetailViewModel aIProductDetailViewModel34 = this.a;
            if (aIProductDetailViewModel34 == null) {
                Throwable th38 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th38;
            }
            aIProductDetailViewModel34.X2().x().f(getViewLifecycleOwner(), new com.aliexpress.android.aehome.modules.topBar.ui.f(objectRef, this, i));
            AIProductDetailViewModel aIProductDetailViewModel35 = this.a;
            if (aIProductDetailViewModel35 == null) {
                Throwable th39 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th39;
            }
            final int i6 = 0;
            aIProductDetailViewModel35.o2().f(getViewLifecycleOwner(), new g0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel36 = this.a;
            if (aIProductDetailViewModel36 == null) {
                Throwable th40 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th40;
            }
            aIProductDetailViewModel36.p2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.h0
                public final void onChanged(Object obj) {
                    switch (i6) {
                        case 0:
                            AIProductDetailFragment.P2((AIProductDetailFragment) this, (HashMap) obj);
                            break;
                        default:
                            com.aliexpress.module.home.homev3.view.manager.o.e((com.aliexpress.module.home.homev3.view.manager.o) this, (String) obj);
                            break;
                    }
                }
            });
            AIProductDetailViewModel aIProductDetailViewModel37 = this.a;
            if (aIProductDetailViewModel37 == null) {
                Throwable th41 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th41;
            }
            aIProductDetailViewModel37.P2().f(getViewLifecycleOwner(), new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.i0
                public final void onChanged(Object obj) {
                    switch (i6) {
                        case 0:
                            AIProductDetailFragment.d3((AIProductDetailFragment) this, (a60.f) obj);
                            break;
                        default:
                            OpenWalletBindPhoneFragment.n3(this, (com.alibaba.arch.i) obj);
                            break;
                    }
                }
            });
            b bVar3 = this.b;
            if (bVar3 == null) {
                Throwable th42 = th;
                kotlin.jvm.internal.i.o("ancViewModel");
                throw th42;
            }
            bVar3.o1().f(getViewLifecycleOwner(), new j0(this, 0));
            AIProductDetailViewModel aIProductDetailViewModel38 = this.a;
            if (aIProductDetailViewModel38 == null) {
                Throwable th43 = th;
                kotlin.jvm.internal.i.o("viewModel");
                throw th43;
            }
            if (aIProductDetailViewModel38.r3()) {
                A3(this, th);
            }
        }
        ISurgeon iSurgeon19 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon19, "1201214262")) {
            iSurgeon19.surgeon$dispatch("1201214262", new Object[]{this});
            return;
        }
        FragmentActivity activity6 = getActivity();
        if (activity6 == null || (intent3 = activity6.getIntent()) == null || (data = intent3.getData()) == null || (string = data.toString()) == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        FragmentActivity activity7 = getActivity();
        Intent intent4 = activity7 != null ? activity7.getIntent() : null;
        if (intent4 == null) {
            return;
        }
        b bVar4 = this.b;
        if (bVar4 == null) {
            kotlin.jvm.internal.i.o("ancViewModel");
            throw null;
        }
        bVar4.p1(com.alibaba.arch.h.e);
        AIProductDetailViewModel aIProductDetailViewModel39 = this.a;
        if (aIProductDetailViewModel39 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel39.M3(intent4, string);
        AIProductDetailViewModel aIProductDetailViewModel40 = this.a;
        if (aIProductDetailViewModel40 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel40.a4();
        AIProductDetailViewModel aIProductDetailViewModel41 = this.a;
        if (aIProductDetailViewModel41 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel41.a2().e();
        ISurgeon iSurgeon20 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon20, "-158578335")) {
            iSurgeon20.surgeon$dispatch("-158578335", new Object[]{this});
        } else {
            AIProductDetailViewModel aIProductDetailViewModel42 = this.a;
            if (aIProductDetailViewModel42 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            String strF2 = aIProductDetailViewModel42.F2();
            if (strF2 != null) {
                AIProductDetailViewModel aIProductDetailViewModel43 = this.a;
                if (aIProductDetailViewModel43 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                y50.i iVarN2 = aIProductDetailViewModel43.N2();
                if (iVarN2 != null) {
                    AIProductDetailViewModel aIProductDetailViewModel44 = this.a;
                    if (aIProductDetailViewModel44 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    ?? A2 = aIProductDetailViewModel44.a2();
                    String strX = iVarN2.X();
                    String strI = iVarN2.i();
                    String strV = iVarN2.V();
                    String strC = iVarN2.C();
                    String strE = iVarN2.E();
                    String strW = iVarN2.W();
                    AIProductDetailViewModel aIProductDetailViewModel45 = this.a;
                    if (aIProductDetailViewModel45 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    boolean zQ3 = aIProductDetailViewModel45.q3();
                    String strW2 = iVarN2.w();
                    AIProductDetailViewModel aIProductDetailViewModel46 = this.a;
                    if (aIProductDetailViewModel46 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    A2.h(strF2, strX, strI, strV, strC, strE, strW, zQ3, strW2, aIProductDetailViewModel46.h2(), new kv1.l<List<? extends IGalaxyComponent>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List<? extends IGalaxyComponent>) obj);
                            return kotlin.l.a;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$1$1] */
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
                        public final void invoke(@NotNull List<? extends IGalaxyComponent> list) {
                            ISurgeon iSurgeon21 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon21, "1651575035")) {
                                iSurgeon21.surgeon$dispatch("1651575035", new Object[]{this, list});
                                return;
                            }
                            kotlin.jvm.internal.i.f(list, "components");
                            final AIProductDetailFragment aIProductDetailFragment = this.this$0;
                            AIDetailPageSource aIDetailPageSource3 = aIProductDetailFragment.d;
                            if (aIDetailPageSource3 != 0) {
                                aIDetailPageSource3.Z(list, new kv1.l<List<? extends AHETemplateItem>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$1.1
                                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                    {
                                        super(1);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        invoke((List<? extends AHETemplateItem>) obj);
                                        return kotlin.l.a;
                                    }

                                    public final void invoke(@NotNull List<? extends AHETemplateItem> list2) {
                                        ISurgeon iSurgeon22 = $surgeonFlag;
                                        if (InstrumentAPI.support(iSurgeon22, "172123342")) {
                                            iSurgeon22.surgeon$dispatch("172123342", new Object[]{this, list2});
                                            return;
                                        }
                                        kotlin.jvm.internal.i.f(list2, "templates");
                                        AIDetailAHEAdapterDelegate aIDetailAHEAdapterDelegate2 = aIProductDetailFragment.f;
                                        if (aIDetailAHEAdapterDelegate2 != null) {
                                            aIDetailAHEAdapterDelegate2.x(list2);
                                        } else {
                                            kotlin.jvm.internal.i.o("aheAdapterDelegate");
                                            throw null;
                                        }
                                    }
                                });
                            } else {
                                kotlin.jvm.internal.i.o("pageSource");
                                throw null;
                            }
                        }
                    }, new kv1.p<String, RenderDataType, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$startCacheLookup$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((String) obj, (RenderDataType) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull String str, @NotNull RenderDataType renderDataType) {
                            ISurgeon iSurgeon21 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon21, "-1013689481")) {
                                iSurgeon21.surgeon$dispatch("-1013689481", new Object[]{this, str, renderDataType});
                                return;
                            }
                            kotlin.jvm.internal.i.f(str, "json");
                            kotlin.jvm.internal.i.f(renderDataType, "type");
                            AIProductDetailViewModel aIProductDetailViewModel47 = this.this$0.a;
                            if (aIProductDetailViewModel47 != null) {
                                aIProductDetailViewModel47.N3(str, null, renderDataType);
                            } else {
                                kotlin.jvm.internal.i.o("viewModel");
                                throw null;
                            }
                        }
                    });
                }
            }
        }
        AIProductDetailViewModel aIProductDetailViewModel47 = this.a;
        if (aIProductDetailViewModel47 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        aIProductDetailViewModel47.w4();
        com.aliexpress.android.moduleaidetail.ui.event.h hVar = this.t;
        if (hVar != null) {
            AIProductDetailViewModel aIProductDetailViewModel48 = this.a;
            if (aIProductDetailViewModel48 != null) {
                hVar.b(aIProductDetailViewModel48.F2());
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01ae A[PHI: r0
      0x01ae: PHI (r0v182 java.lang.Integer) = (r0v43 java.lang.Integer), (r0v48 java.lang.Integer) binds: [B:107:0x01ac, B:112:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    public final Bundle v3(int i, String str, String str2, String str3, String str4) {
        Object obj;
        String str5;
        String string;
        Integer numH;
        Object obj2;
        int iIntValue;
        String string2;
        Serializable serializable;
        String strF0;
        String strM;
        JSONObject jSONObject;
        JSONObject object;
        String string3;
        String strD;
        String str6;
        Object obj3;
        String strB;
        String strL;
        String strK;
        String strI;
        Bundle arguments;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2035685654")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-2035685654", new Object[]{this, str, str2, Integer.valueOf(i), str3, str4});
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        y50.i iVarN2 = aIProductDetailViewModel.N2();
        AIProductDetailViewModel aIProductDetailViewModel2 = this.a;
        if (aIProductDetailViewModel2 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONObject jSONObject2 = (JSONObject) aIProductDetailViewModel2.r2().d();
        AIProductDetailViewModel aIProductDetailViewModel3 = this.a;
        if (aIProductDetailViewModel3 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        c60.c cVar = (c60.c) aIProductDetailViewModel3.X2().v().d();
        String strF = cVar != null ? cVar.f() : null;
        Bundle bundle = new Bundle();
        AIProductDetailViewModel aIProductDetailViewModel4 = this.a;
        if (aIProductDetailViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (!aIProductDetailViewModel4.m3() && (arguments = getArguments()) != null) {
            bundle.putAll(arguments);
            kotlin.l lVar = kotlin.l.a;
        }
        AIProductDetailViewModel aIProductDetailViewModel5 = this.a;
        if (aIProductDetailViewModel5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        bundle.putSerializable("dxSelectedShipping", aIProductDetailViewModel5.j2());
        bundle.putSerializable("productId", str);
        AIProductDetailViewModel aIProductDetailViewModel6 = this.a;
        if (aIProductDetailViewModel6 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        SelectedShippingInfo selectedShippingInfoJ2 = aIProductDetailViewModel6.j2();
        bundle.putString("shipFromId", selectedShippingInfoJ2 != null ? selectedShippingInfoJ2.getShippingFromCountryCode() : null);
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (iVarN2 != null && (strI = iVarN2.i()) != null) {
                if (strI.length() > 0) {
                    linkedHashMap.put("channel", strI);
                }
                kotlin.l lVar2 = kotlin.l.a;
            }
            if (iVarN2 != null && (strK = iVarN2.K()) != null) {
                if (strK.length() > 0) {
                    linkedHashMap.put("promotionId", strK);
                }
                kotlin.l lVar3 = kotlin.l.a;
            }
            if (iVarN2 != null && (strL = iVarN2.L()) != null) {
                if (strL.length() > 0) {
                    linkedHashMap.put("promotionType", strL);
                }
                kotlin.l lVar4 = kotlin.l.a;
            }
            if (iVarN2 != null && (strB = iVarN2.b()) != null) {
                if (strB.length() > 0) {
                    linkedHashMap.put("actId", strB);
                }
                kotlin.l lVar5 = kotlin.l.a;
            }
            obj = Result.constructor-impl(JSON.toJSONString(linkedHashMap));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = InitSecurityBridge.BLANK_STRING;
        }
        bundle.putString("place_order_param", (String) obj);
        AIProductDetailViewModel aIProductDetailViewModel7 = this.a;
        if (aIProductDetailViewModel7 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strL2 = aIProductDetailViewModel7.X2().l();
        if (strL2 == null) {
            strL2 = strF;
        }
        bundle.putString("localSelectedSkuId", strL2);
        bundle.putString("current_tab", jSONObject2 != null ? jSONObject2.getString("currentBusinessMode") : null);
        if (jSONObject2 != null) {
            try {
                JSONObject jSONObject3 = jSONObject2.getJSONObject("localSyncInfo");
                if (jSONObject3 != null) {
                    str5 = InitSecurityBridge.BLANK_STRING;
                    try {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("skuQuantityMap");
                        if (jSONObject4 != null) {
                            JSONObject jSONObject5 = jSONObject4.getJSONObject(strF == null ? str5 : strF);
                            if (jSONObject5 != null && (string = jSONObject5.getString("defaultQuantity4SkuPanel")) != null) {
                                numH = kotlin.text.s.h(string);
                            }
                        }
                        obj2 = Result.constructor-impl(numH);
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = Result.constructor-impl(kotlin.g.a(th));
                    }
                } else {
                    str5 = InitSecurityBridge.BLANK_STRING;
                }
                numH = null;
                obj2 = Result.constructor-impl(numH);
            } catch (Throwable th3) {
                th = th3;
                str5 = InitSecurityBridge.BLANK_STRING;
                obj2 = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            str5 = InitSecurityBridge.BLANK_STRING;
            numH = null;
            obj2 = Result.constructor-impl(numH);
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num = (Integer) obj2;
        if (num == null) {
            AIProductDetailViewModel aIProductDetailViewModel8 = this.a;
            if (aIProductDetailViewModel8 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            num = (Integer) aIProductDetailViewModel8.X2().s().d();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = num.intValue();
        }
        if (i > 0) {
            iIntValue = i;
        }
        bundle.putString("quantity", String.valueOf(iIntValue));
        bundle.putString("intent_extra_sku_from", str2);
        bundle.putString("selectSKUID", strF);
        AIProductDetailViewModel aIProductDetailViewModel9 = this.a;
        if (aIProductDetailViewModel9 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        bundle.putString("selectedPropValueIds", aIProductDetailViewModel9.X2().k());
        bundle.putBoolean("isVirtualTypeProduct", kotlin.jvm.internal.i.a(jSONObject2 != null ? jSONObject2.getString("isVirtualProduct") : null, "true"));
        AIProductDetailViewModel aIProductDetailViewModel10 = this.a;
        if (aIProductDetailViewModel10 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        bundle.putString("detailTraceId", aIProductDetailViewModel10.B2());
        bundle.putString("detailPageSource", iVarN2 != null ? iVarN2.V() : null);
        if (!kotlin.jvm.internal.i.a(str2, "from_add_to_shopcart")) {
            AIProductDetailViewModel aIProductDetailViewModel11 = this.a;
            if (aIProductDetailViewModel11 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            bundle.putBoolean("hasClickedBuyNowBtn", aIProductDetailViewModel11.s2());
        }
        AIProductDetailViewModel aIProductDetailViewModel12 = this.a;
        if (aIProductDetailViewModel12 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (!aIProductDetailViewModel12.m3()) {
            bundle.putString("channel", iVarN2 != null ? iVarN2.i() : null);
            bundle.putString("sourceType", iVarN2 != null ? iVarN2.W() : null);
            bundle.putString("trackParams", iVarN2 != null ? iVarN2.d0() : null);
            bundle.putString("combineBizType", iVarN2 != null ? iVarN2.k() : null);
            bundle.putString("fromPageHash", iVarN2 != null ? iVarN2.s() : null);
            bundle.putString("promotionId", iVarN2 != null ? iVarN2.K() : null);
            bundle.putBoolean("hideQuantity", iVarN2 != null ? iVarN2.t() : false);
            bundle.putBoolean("hideShipping", iVarN2 != null ? iVarN2.u() : false);
            bundle.putString("pdp_ext_f", iVarN2 != null ? iVarN2.C() : null);
            bundle.putString("preselectLogisticsCompany", iVarN2 != null ? iVarN2.G() : null);
            bundle.putString("preselectLogisticsGroup", iVarN2 != null ? iVarN2.H() : null);
            bundle.putString("invitationCode", iVarN2 != null ? iVarN2.v() : null);
            bundle.putBoolean("disableAddWhenInvalid", iVarN2 != null ? iVarN2.o() : false);
            bundle.putString("business", iVarN2 != null ? iVarN2.g() : null);
            if (iVarN2 == null || (strD = iVarN2.E()) == null) {
                strD = iVarN2 != null ? iVarN2.D() : null;
            }
            if (strD == null || strD.length() == 0) {
                str6 = str5;
            } else {
                try {
                    obj3 = Result.constructor-impl(URLDecoder.decode(strD, "UTF-8"));
                } catch (Throwable th4) {
                    obj3 = Result.constructor-impl(kotlin.g.a(th4));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = str5;
                }
                str6 = (String) obj3;
            }
            bundle.putString("pdp_npi", str6);
        }
        AIProductDetailViewModel aIProductDetailViewModel13 = this.a;
        if (aIProductDetailViewModel13 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        JSONArray jSONArrayZ2 = aIProductDetailViewModel13.Z2();
        if (jSONArrayZ2 != null) {
            if (jSONArrayZ2.size() >= 2) {
                JSONObject jSONObject6 = jSONArrayZ2.getJSONObject(0);
                String string4 = kotlin.jvm.internal.i.a(jSONObject6 != null ? jSONObject6.getString("selected") : null, "true") ? jSONObject6.getString("queryParam") : jSONArrayZ2.getJSONObject(1).getString("queryParam");
                if (string4 != null && (object = JSON.parseObject(string4)) != null && (string3 = object.getString("pdp_ext_f")) != null) {
                    bundle.putString("pdp_ext_f", string3);
                    kotlin.l lVar6 = kotlin.l.a;
                }
            }
            kotlin.l lVar7 = kotlin.l.a;
        }
        AIProductDetailViewModel aIProductDetailViewModel14 = this.a;
        if (aIProductDetailViewModel14 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strH1 = aIProductDetailViewModel14.h1(bundle.getString("pdp_ext_f"));
        if (strH1 != null) {
            bundle.putString("pdp_ext_f", strH1);
            kotlin.l lVar8 = kotlin.l.a;
        }
        AIProductDetailViewModel aIProductDetailViewModel15 = this.a;
        if (aIProductDetailViewModel15 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strF2 = aIProductDetailViewModel15.X2().f((jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("localSyncInfo")) == null) ? null : jSONObject.getJSONArray("skuPathList"));
        if (strF2 != null) {
            if (strF2.length() <= 0) {
                strF2 = null;
            }
            if (strF2 != null) {
                strF = strF2;
            }
        }
        bundle.putString("selectedSkuIds", strF);
        bundle.putBoolean("skuPanelSwitchNew", true);
        AIProductDetailViewModel aIProductDetailViewModel16 = this.a;
        if (aIProductDetailViewModel16 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        bundle.putBoolean("remindMeForClient", aIProductDetailViewModel16.J2());
        bundle.putBoolean("fromPdp", true);
        bundle.putBoolean("fromNewUltronPdp", true);
        if (iVarN2 != null && (strM = iVarN2.m()) != null) {
            bundle.putString("currentVehicleId", strM);
            kotlin.l lVar9 = kotlin.l.a;
        }
        if (iVarN2 != null && (strF0 = iVarN2.f0()) != null) {
            bundle.putString("AEGarageReqKey", strF0);
            kotlin.l lVar10 = kotlin.l.a;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (serializable = arguments2.getSerializable("key_selectedSkuExtraInfo")) != null) {
            bundle.putSerializable("key_selectedSkuExtraInfo", serializable);
            kotlin.l lVar11 = kotlin.l.a;
        }
        AIProductDetailViewModel aIProductDetailViewModel17 = this.a;
        if (aIProductDetailViewModel17 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strV2 = aIProductDetailViewModel17.V2();
        if (strV2 == null) {
            strV2 = str5;
        }
        bundle.putString("sizeCountryCodeNotConsume", strV2);
        bundle.putString("mSizeCountry", strV2);
        AIProductDetailViewModel aIProductDetailViewModel18 = this.a;
        if (aIProductDetailViewModel18 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        AISkuLinkParamsStub aISkuLinkParamsStubV4 = aIProductDetailViewModel18.v4();
        if (aISkuLinkParamsStubV4 != null) {
            bundle.putSerializable("linkParams", aISkuLinkParamsStubV4);
            kotlin.l lVar12 = kotlin.l.a;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("_kr_coin_update_time")) != null) {
            if (string2.length() > 0) {
                bundle.putString("_kr_coin_update_time", string2);
            }
            kotlin.l lVar13 = kotlin.l.a;
        }
        bundle.putString("_from_galaxy_detail_", "true");
        try {
            Map<String, List<SelectedShippingInfo>> mapA = AISkuPanelFragment.W.a();
            AIProductDetailViewModel aIProductDetailViewModel19 = this.a;
            if (aIProductDetailViewModel19 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            mapA.put(str, aIProductDetailViewModel19.T2());
            Result.constructor-impl(kotlin.l.a);
            if (str3 != null && str3.length() != 0) {
                bundle.putString("selectedSkuId", str3);
                bundle.putString("selectSKUID", str3);
                bundle.putString("selectedSkuIds", str3);
                bundle.putString("localSelectedSkuId", str3);
            }
            if (str4 != null && str4.length() != 0) {
                bundle.putString("sub_channel", str4);
            }
            kotlin.l lVar14 = kotlin.l.a;
            return bundle;
        } catch (Throwable th5) {
            Result.constructor-impl(kotlin.g.a(th5));
        }
    }

    public final Bundle w3() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-498568441")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-498568441", new Object[]{this});
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        String strF2 = aIProductDetailViewModel.F2();
        if (strF2 == null) {
            return null;
        }
        try {
            obj = Result.constructor-impl(v3(0, strF2, "from_buy_now", null, null));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (Bundle) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final void x3() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794100065")) {
            iSurgeon.surgeon$dispatch("-1794100065", new Object[]{this});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.a;
        if (aIProductDetailViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aIProductDetailViewModel.a3() == null && (view = getView()) != null) {
            view.postDelayed(new b40.e(this, 3), 500L);
        }
    }

    public final k70.c y3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1519775907") ? (k70.c) iSurgeon.surgeon$dispatch("-1519775907", new Object[]{this}) : (k70.c) this.h.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f7 A[PHI: r15
      0x00f7: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:54:0x00de, B:60:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    public final void z3(JSONObject jSONObject, String str) {
        String str2;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1697289625")) {
            iSurgeon.surgeon$dispatch("1697289625", new Object[]{this, str, jSONObject});
            return;
        }
        if (!this.Q) {
            View view = getView();
            ANCContainerView aNCContainerView = view != null ? (ANCContainerView) view.findViewById(2131362218) : null;
            if (aNCContainerView != null) {
                AIProductDetailViewModel aIProductDetailViewModel = this.a;
                if (aIProductDetailViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                c70.b bVarH2 = aIProductDetailViewModel.H2();
                if (bVarH2 != null) {
                    AIProductDetailViewModel aIProductDetailViewModel2 = this.a;
                    if (aIProductDetailViewModel2 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    if (!aIProductDetailViewModel2.r3()) {
                        if (str != null) {
                            str2 = str;
                        } else {
                            str = (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("recommendInfo")) == null) ? null : jSONObject2.getString("scenario");
                            if (str != null) {
                                str2 = str;
                            } else if (jSONObject == null) {
                                return;
                            } else {
                                str2 = "appDetailPlatformRecommend";
                            }
                        }
                        if (bVarH2.a(str2)) {
                            this.Q = true;
                            com.alibaba.aliexpress.android.search.recommend.service.b bVarC = bVarH2.c();
                            Lifecycle lifecycle = getLifecycle();
                            AIDetailPageSource aIDetailPageSource = this.d;
                            if (aIDetailPageSource == null) {
                                kotlin.jvm.internal.i.o("pageSource");
                                throw null;
                            }
                            bVarC.r(str2, aNCContainerView, lifecycle, aIDetailPageSource, this);
                            bVarH2.e();
                            return;
                        }
                        return;
                    }
                    if (bVarH2.a("appDetailPlatformRecommend")) {
                        this.Q = true;
                        com.alibaba.aliexpress.android.search.recommend.service.b bVarC2 = bVarH2.c();
                        Lifecycle lifecycle2 = getLifecycle();
                        AIDetailPageSource aIDetailPageSource2 = this.d;
                        if (aIDetailPageSource2 == null) {
                            kotlin.jvm.internal.i.o("pageSource");
                            throw null;
                        }
                        bVarC2.r("appDetailPlatformRecommend", aNCContainerView, lifecycle2, aIDetailPageSource2, this);
                        bVarH2.e();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("appId", "668");
                        AIProductDetailViewModel aIProductDetailViewModel3 = this.a;
                        if (aIProductDetailViewModel3 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        jSONObject3.put("currentItemList", aIProductDetailViewModel3.F2());
                        jSONObject3.put("scenario", "appDetailPlatformRecommend");
                        jSONObject3.put("totalCnt", "200");
                        AIProductDetailViewModel aIProductDetailViewModel4 = this.a;
                        if (aIProductDetailViewModel4 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        y50.i iVarN2 = aIProductDetailViewModel4.N2();
                        jSONObject3.put("targetPage", iVarN2 != null ? iVarN2.a0() : null);
                        AIProductDetailViewModel aIProductDetailViewModel5 = this.a;
                        if (aIProductDetailViewModel5 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        y50.i iVarN3 = aIProductDetailViewModel5.N2();
                        jSONObject3.put("miniEntryPool", iVarN3 != null ? iVarN3.z() : null);
                        bVarH2.d(jSONObject3, null);
                    }
                }
            }
        }
    }
}
