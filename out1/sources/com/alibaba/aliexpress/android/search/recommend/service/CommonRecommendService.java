package com.alibaba.aliexpress.android.search.recommend.service;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.i;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.recommend.CommonRcmdController;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.arch.h;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import ia.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u9.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nCommonRecommendService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRecommendService.kt\ncom/alibaba/aliexpress/android/search/recommend/service/CommonRecommendService\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n215#2,2:367\n215#2,2:369\n1#3:371\n*S KotlinDebug\n*F\n+ 1 CommonRecommendService.kt\ncom/alibaba/aliexpress/android/search/recommend/service/CommonRecommendService\n*L\n105#1:367,2\n150#1:369,2\n*E\n"})
public final class CommonRecommendService implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public pt.b<IAncItemModel> f7510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public List<? extends List<? extends IAncItemModel>> f7511c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ANCContainerView f7513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public mb.a f7514f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f7509a = f.b(new kv1.a<CommonRcmdController>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService$controller$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final CommonRcmdController m151invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1429488033") ? (CommonRcmdController) iSurgeon.surgeon$dispatch("1429488033", new Object[]{this}) : new CommonRcmdController();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList<List<IAncItemModel>> f7512d = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7515g = true;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7516a;

        static {
            int[] iArr = new int[RcmdResultState.values().length];
            try {
                iArr[RcmdResultState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RcmdResultState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RcmdResultState.FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7516a = iArr;
        }
    }

    public static final void c(CommonRecommendService commonRecommendService, RcmdResultState rcmdResultState, boolean z10) {
        DataSourceCallbackManager dataSourceCallbackManagerU;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        commonRecommendService.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942521739")) {
            iSurgeon.surgeon$dispatch("-1942521739", new Object[]{commonRecommendService, rcmdResultState, Boolean.valueOf(z10)});
            return;
        }
        int i10 = a.f7516a[rcmdResultState.ordinal()];
        if (i10 == 1) {
            if (za.a.f17434a.m()) {
                pt.b<IAncItemModel> bVar = commonRecommendService.f7510b;
                if (bVar == null || (dataSourceCallbackManagerU = bVar.u()) == null) {
                    return;
                }
                dataSourceCallbackManagerU.e(new com.alibaba.aliexpress.android.search.recommend.service.a(commonRecommendService));
                return;
            }
            pt.b<IAncItemModel> bVar2 = commonRecommendService.f7510b;
            if (bVar2 != null) {
                bVar2.A(true);
            }
            com.alibaba.aliexpress.android.search.core.loadmore.b bVarW = commonRecommendService.h().w();
            if (bVarW != null) {
                bVarW.b(LoadMoreState.STATE_COMPLETE, CodeInputView.EMPTY_TEXT);
                return;
            }
            return;
        }
        if (i10 == 2) {
            pt.b<IAncItemModel> bVar3 = commonRecommendService.f7510b;
            if (bVar3 != null) {
                bVar3.A(false);
            }
            com.alibaba.aliexpress.android.search.core.loadmore.b bVarW2 = commonRecommendService.h().w();
            if (bVarW2 != null) {
                bVarW2.b(LoadMoreState.STATE_LOADING, CodeInputView.EMPTY_TEXT);
                return;
            }
            return;
        }
        if (i10 == 3) {
            pt.b<IAncItemModel> bVar4 = commonRecommendService.f7510b;
            if (bVar4 != null) {
                bVar4.A(false);
            }
            com.alibaba.aliexpress.android.search.core.loadmore.b bVarW3 = commonRecommendService.h().w();
            if (bVarW3 != null) {
                bVarW3.b(LoadMoreState.STATE_NO_MORE, CodeInputView.EMPTY_TEXT);
                return;
            }
            return;
        }
        if (z10 && za.a.f17434a.l(CodeInputView.EMPTY_TEXT)) {
            pt.b<IAncItemModel> bVar5 = commonRecommendService.f7510b;
            if (bVar5 != null) {
                bVar5.A(true);
            }
            ANCContainerView aNCContainerView = commonRecommendService.f7513e;
            if (aNCContainerView != null && (recyclerView = aNCContainerView.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            pt.b<IAncItemModel> bVar6 = commonRecommendService.f7510b;
            if (bVar6 != null) {
                bVar6.A(false);
            }
        }
        pt.b<IAncItemModel> bVar7 = commonRecommendService.f7510b;
        if (bVar7 != null) {
            h hVar = h.f9324d;
            bVar7.K(h.a.a(CodeInputView.EMPTY_TEXT, null));
        }
        com.alibaba.aliexpress.android.search.core.loadmore.b bVarW4 = commonRecommendService.h().w();
        if (bVarW4 != null) {
            bVarW4.b(LoadMoreState.STATE_FAILURE, CodeInputView.EMPTY_TEXT);
        }
    }

    public static final void d(CommonRecommendService commonRecommendService) {
        commonRecommendService.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1586059753")) {
            iSurgeon.surgeon$dispatch("1586059753", new Object[]{commonRecommendService});
            return;
        }
        ArrayList<List<IAncItemModel>> arrayList = commonRecommendService.f7512d;
        arrayList.clear();
        List<? extends List<? extends IAncItemModel>> list = commonRecommendService.f7511c;
        if (list != null) {
            arrayList.addAll(list);
        }
        pt.b<IAncItemModel> bVar = commonRecommendService.f7510b;
        if (bVar != null) {
            bVar.I(arrayList);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1517062992")) {
            iSurgeon.surgeon$dispatch("-1517062992", new Object[]{this});
        } else {
            h().a();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662233040")) {
            iSurgeon.surgeon$dispatch("662233040", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (z10) {
            h().o();
        } else {
            h().e();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1361360761")) {
            iSurgeon2.surgeon$dispatch("1361360761", new Object[]{this, Boolean.TRUE});
        } else {
            this.f7515g = true;
        }
        p();
        ANCContainerView aNCContainerView = this.f7513e;
        if (aNCContainerView != null) {
            aNCContainerView.resetExposure();
        }
    }

    public final void e(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705379132")) {
            iSurgeon.surgeon$dispatch("-705379132", new Object[]{this, "originalUrl", str});
        } else {
            h().q(str);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void f(@NotNull c<d> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443831596")) {
            iSurgeon.surgeon$dispatch("-1443831596", new Object[]{this, cVar});
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798951419")) {
            iSurgeon.surgeon$dispatch("-1798951419", new Object[]{this});
        } else {
            h().t();
        }
    }

    public final CommonRcmdController h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-736241749") ? (CommonRcmdController) iSurgeon.surgeon$dispatch("-736241749", new Object[]{this}) : (CommonRcmdController) this.f7509a.getValue();
    }

    @Nullable
    public final p<RcmdResultState, List<? extends List<? extends n>>, l> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "300822791")) {
            return (p) iSurgeon.surgeon$dispatch("300822791", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final q<RcmdResultState, List<? extends List<? extends n>>, Boolean, l> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021251268")) {
            return (q) iSurgeon.surgeon$dispatch("1021251268", new Object[]{this});
        }
        return null;
    }

    @Nullable
    public final <T extends n> HashMap<Class<? extends n>, com.aliexpress.anc.adapter.multitype.c<T, ?>> k(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130662965")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-130662965", new Object[]{this, context});
        }
        if (context == null) {
            return null;
        }
        try {
            HashMap<Class<? extends n>, com.aliexpress.anc.adapter.multitype.c<T, ?>> map = new HashMap<>();
            map.put(r8.c.class, new r8.b(context, null));
            map.put(va.b.class, new va.a());
            return map;
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
            return null;
        }
    }

    @Nullable
    public final i l(@Nullable Context context, @Nullable String str, @Nullable ke.f fVar, @Nullable ANCContainerView aNCContainerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722412790")) {
            return (i) iSurgeon.surgeon$dispatch("1722412790", new Object[]{this, context, str, fVar, Boolean.TRUE, aNCContainerView, null});
        }
        na.a.f14878a.a();
        return h().C(context, str, fVar, aNCContainerView);
    }

    public final void m(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "397056042")) {
            iSurgeon.surgeon$dispatch("397056042", new Object[]{this, str});
        } else {
            if (str == null || str.equals(CodeInputView.EMPTY_TEXT)) {
                return;
            }
            h().E(str);
        }
    }

    public final void n(@Nullable List<? extends List<? extends IAncItemModel>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1099362662")) {
            iSurgeon.surgeon$dispatch("-1099362662", new Object[]{this, list});
        } else {
            this.f7511c = list;
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void onDisplayPosChanged(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720666044")) {
            iSurgeon.surgeon$dispatch("1720666044", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        ANCContainerView aNCContainerView = this.f7513e;
        if (aNCContainerView != null) {
            aNCContainerView.triggerExposure();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "902985234")) {
            iSurgeon.surgeon$dispatch("902985234", new Object[]{this});
        } else if (this.f7513e != null) {
            h().D();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void q(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1461646862")) {
            iSurgeon.surgeon$dispatch("1461646862", new Object[]{this, str, str2});
        } else {
            h().s(str, str2);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void r(@Nullable String str, @Nullable ANCContainerView aNCContainerView, @Nullable Lifecycle lifecycle, @Nullable pt.b bVar, @Nullable AEBasicFragment aEBasicFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877939337")) {
            iSurgeon.surgeon$dispatch("1877939337", new Object[]{this, str, aNCContainerView, lifecycle, bVar, aEBasicFragment, Boolean.TRUE});
            return;
        }
        if (str == null || aNCContainerView == null || lifecycle == null || bVar == null) {
            return;
        }
        this.f7510b = bVar;
        i iVarL = l(aEBasicFragment.getContext(), str, aEBasicFragment, aNCContainerView);
        if (iVarL != null) {
            lifecycle.a(iVarL);
        }
        HashMap mapK = k(aEBasicFragment.getContext());
        if (!(mapK != null)) {
            mapK = null;
        }
        if (mapK != null) {
            for (Map.Entry entry : mapK.entrySet()) {
                aNCContainerView.getAdapterHelper().o((Class) entry.getKey(), (com.aliexpress.anc.adapter.multitype.c) entry.getValue());
            }
        }
        RecyclerView recyclerView = aNCContainerView.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        aNCContainerView.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
        Context context = aNCContainerView.getContext();
        kotlin.jvm.internal.i.e(context, "mANCContainer.context");
        RecyclerView.ItemDecoration itemDecorationB = new tt.i(context).i(8.0f).d().e(true).f().b();
        RecyclerView recyclerView2 = aNCContainerView.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(itemDecorationB);
        }
        h().j(new p<RcmdResultState, List<? extends List<? extends n>>, l>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService$initANCRecommend$loadMoreCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((RcmdResultState) obj, (List<? extends List<? extends n>>) obj2);
                return l.a;
            }

            public final void invoke(@NotNull RcmdResultState rcmdResultState, @Nullable List<? extends List<? extends n>> list) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "553617405")) {
                    iSurgeon2.surgeon$dispatch("553617405", new Object[]{this, rcmdResultState, list});
                    return;
                }
                kotlin.jvm.internal.i.f(rcmdResultState, "state");
                CommonRecommendService commonRecommendService = this.this$0;
                if (commonRecommendService.f7515g) {
                    p<RcmdResultState, List<? extends List<? extends n>>, l> pVarI = commonRecommendService.i();
                    if (pVarI != null) {
                        pVarI.invoke(rcmdResultState, list);
                    }
                    CommonRecommendService.c(this.this$0, rcmdResultState, false);
                    CommonRecommendService.d(this.this$0);
                }
            }
        });
        h().m(new q<RcmdResultState, List<? extends List<? extends n>>, Boolean, l>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService$initANCRecommend$refreshCallback$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((RcmdResultState) obj, (List<? extends List<? extends n>>) obj2, ((Boolean) obj3).booleanValue());
                return l.a;
            }

            public final void invoke(@NotNull RcmdResultState rcmdResultState, @Nullable List<? extends List<? extends n>> list, boolean z10) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1120236881")) {
                    iSurgeon2.surgeon$dispatch("1120236881", new Object[]{this, rcmdResultState, list, Boolean.valueOf(z10)});
                    return;
                }
                kotlin.jvm.internal.i.f(rcmdResultState, "state");
                CommonRecommendService commonRecommendService = this.this$0;
                if (commonRecommendService.f7515g) {
                    q<RcmdResultState, List<? extends List<? extends n>>, Boolean, l> qVarJ = commonRecommendService.j();
                    if (qVarJ != null) {
                        qVarJ.invoke(rcmdResultState, list, Boolean.FALSE);
                    }
                    CommonRecommendService.c(this.this$0, rcmdResultState, true);
                    this.this$0.n(list);
                    CommonRecommendService.d(this.this$0);
                }
            }
        });
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    @Nullable
    public final ANCContainerView s(@Nullable AEBasicActivity aEBasicActivity, @Nullable String str) {
        ANCContainerView aNCContainerView;
        ANCContainerView aNCContainerView2;
        Boolean bool = Boolean.TRUE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471466384")) {
            return (ANCContainerView) iSurgeon.surgeon$dispatch("-471466384", new Object[]{this, str, aEBasicActivity, bool});
        }
        if (str == null || aEBasicActivity == null) {
            return null;
        }
        this.f7514f = new mb.a(this);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1907746995")) {
            aNCContainerView = (ANCContainerView) iSurgeon2.surgeon$dispatch("-1907746995", new Object[]{this, aEBasicActivity});
        } else {
            aNCContainerView = new ANCContainerView(aEBasicActivity);
            aNCContainerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            aNCContainerView.setOverScrollMode(2);
            RecyclerView recyclerView = aNCContainerView.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setItemAnimator(null);
            }
            Lifecycle lifecycle = aEBasicActivity.getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "activity.lifecycle");
            aNCContainerView.bindObserver(lifecycle);
            aNCContainerView.setEnabled(true);
            mb.a aVar = this.f7514f;
            if (aVar != null) {
                aNCContainerView.setViewModel(aVar);
            }
        }
        this.f7513e = aNCContainerView;
        if (za.a.f17434a.l(CodeInputView.EMPTY_TEXT) && (aNCContainerView2 = this.f7513e) != null) {
            aNCContainerView2.setSearchExposureStrategy();
        }
        ANCContainerView aNCContainerView3 = this.f7513e;
        Lifecycle lifecycle2 = aEBasicActivity.getLifecycle();
        mb.a aVar2 = this.f7514f;
        pt.b<IAncItemModel> bVarP1 = aVar2 != null ? aVar2.p1() : null;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-814908408")) {
            iSurgeon3.surgeon$dispatch("-814908408", new Object[]{this, str, aNCContainerView3, lifecycle2, bVarP1, aEBasicActivity, bool});
        } else if (aNCContainerView3 != null && lifecycle2 != null && bVarP1 != null) {
            this.f7510b = bVarP1;
            i iVarL = l(aEBasicActivity, str, aEBasicActivity, aNCContainerView3);
            if (iVarL != null) {
                lifecycle2.a(iVarL);
            }
            HashMap mapK = k(aEBasicActivity);
            if (mapK == null) {
                mapK = null;
            }
            if (mapK != null) {
                for (Map.Entry entry : mapK.entrySet()) {
                    aNCContainerView3.getAdapterHelper().o((Class) entry.getKey(), (com.aliexpress.anc.adapter.multitype.c) entry.getValue());
                }
            }
            RecyclerView recyclerView2 = aNCContainerView3.getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.setItemAnimator(null);
            }
            aNCContainerView3.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
            Context context = aNCContainerView3.getContext();
            kotlin.jvm.internal.i.e(context, "mANCContainer.context");
            RecyclerView.ItemDecoration itemDecorationB = new tt.i(context).i(8.0f).d().e(true).f().b();
            RecyclerView recyclerView3 = aNCContainerView3.getRecyclerView();
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(itemDecorationB);
            }
            h().j(new p<RcmdResultState, List<? extends List<? extends n>>, l>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService$initANCRecommend$loadMoreCallback$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((RcmdResultState) obj, (List<? extends List<? extends n>>) obj2);
                    return l.a;
                }

                public final void invoke(@NotNull RcmdResultState rcmdResultState, @Nullable List<? extends List<? extends n>> list) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-379736932")) {
                        iSurgeon4.surgeon$dispatch("-379736932", new Object[]{this, rcmdResultState, list});
                        return;
                    }
                    kotlin.jvm.internal.i.f(rcmdResultState, "state");
                    p<RcmdResultState, List<? extends List<? extends n>>, l> pVarI = this.this$0.i();
                    if (pVarI != null) {
                        pVarI.invoke(rcmdResultState, list);
                    }
                    CommonRecommendService.c(this.this$0, rcmdResultState, false);
                    CommonRecommendService.d(this.this$0);
                }
            });
            h().m(new q<RcmdResultState, List<? extends List<? extends n>>, Boolean, l>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.CommonRecommendService$initANCRecommend$refreshCallback$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((RcmdResultState) obj, (List<? extends List<? extends n>>) obj2, ((Boolean) obj3).booleanValue());
                    return l.a;
                }

                public final void invoke(@NotNull RcmdResultState rcmdResultState, @Nullable List<? extends List<? extends n>> list, boolean z10) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-2043943790")) {
                        iSurgeon4.surgeon$dispatch("-2043943790", new Object[]{this, rcmdResultState, list, Boolean.valueOf(z10)});
                        return;
                    }
                    kotlin.jvm.internal.i.f(rcmdResultState, "state");
                    q<RcmdResultState, List<? extends List<? extends n>>, Boolean, l> qVarJ = this.this$0.j();
                    if (qVarJ != null) {
                        qVarJ.invoke(rcmdResultState, list, Boolean.FALSE);
                    }
                    CommonRecommendService.c(this.this$0, rcmdResultState, true);
                    this.this$0.n(list);
                    CommonRecommendService.d(this.this$0);
                }
            });
        }
        return this.f7513e;
    }
}
