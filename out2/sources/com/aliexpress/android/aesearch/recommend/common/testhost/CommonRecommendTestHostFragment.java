package com.aliexpress.android.aesearch.recommend.common.testhost;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.arch.h;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.android.aesearch.service.recommend.ICommonRecommendModuleService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/common/testhost/CommonRecommendTestHostFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", InitSecurityBridge.BLANK_STRING, "<init>", "()V", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRecommendTestHostFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a g = new a();

    @NotNull
    public final c a = new c();

    @NotNull
    public final e b = new e(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.common.testhost.CommonRecommendTestHostFragment$source$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m413invoke();
            return l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m413invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "473206116")) {
                iSurgeon.surgeon$dispatch("473206116", new Object[]{this});
            } else {
                this.this$0.a.k();
            }
        }
    }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.recommend.common.testhost.CommonRecommendTestHostFragment$source$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m414invoke();
            return l.a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m414invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602288835")) {
                iSurgeon.surgeon$dispatch("602288835", new Object[]{this});
            } else {
                this.this$0.a.n();
            }
        }
    });

    @Nullable
    public ANCContainerView c;

    @Nullable
    public CommonRecommendTestHostLoadMoreProvider d;

    @Nullable
    public lz.a e;

    @Nullable
    public d f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CommonRecommendTestHostFragment a(@NotNull b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "121881762")) {
                return (CommonRecommendTestHostFragment) iSurgeon.surgeon$dispatch("121881762", new Object[]{this, bVar});
            }
            i.f(bVar, "args");
            CommonRecommendTestHostFragment commonRecommendTestHostFragment = new CommonRecommendTestHostFragment();
            Bundle bundle = new Bundle();
            bundle.putString("biz_type", bVar.a());
            commonRecommendTestHostFragment.setArguments(bundle);
            return commonRecommendTestHostFragment;
        }
    }

    @Nullable
    public final ViewGroup E2(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298060645")) {
            return (ViewGroup) iSurgeon.surgeon$dispatch("-298060645", new Object[]{this, dVar});
        }
        i.f(dVar, "model");
        ANCContainerView aNCContainerView = this.c;
        if (aNCContainerView != null) {
            int dataPositionByModel = aNCContainerView.getDataPositionByModel(dVar);
            RecyclerView recyclerView = aNCContainerView.getRecyclerView();
            if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(dataPositionByModel)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                if (!view.isShown()) {
                    view = null;
                }
                if (view instanceof ViewGroup) {
                    return (ViewGroup) view;
                }
            }
        }
        return null;
    }

    public final void F2(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620593093")) {
            iSurgeon.surgeon$dispatch("-1620593093", new Object[]{this, str, jSONObject});
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("imageData", jSONObject.toJSONString());
        Nav.d(activity).C(bundle).z(str);
    }

    public final void G2(@NotNull Class<? extends IAncItemModel> cls, @NotNull st.a<?> aVar) {
        ANCAdapterHelper adapterHelper;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445697100")) {
            iSurgeon.surgeon$dispatch("-1445697100", new Object[]{this, cls, aVar});
            return;
        }
        i.f(cls, "modelClass");
        i.f(aVar, "delegate");
        ANCContainerView aNCContainerView = this.c;
        if (aNCContainerView == null || (adapterHelper = aNCContainerView.getAdapterHelper()) == null) {
            return;
        }
        adapterHelper.o(cls, aVar);
    }

    public final void H2(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888301922")) {
            iSurgeon.surgeon$dispatch("1888301922", new Object[]{this, str});
            return;
        }
        h hVar = h.d;
        e eVar = this.b;
        eVar.L(hVar);
        eVar.A(true);
        CommonRecommendTestHostLoadMoreProvider commonRecommendTestHostLoadMoreProvider = this.d;
        if (commonRecommendTestHostLoadMoreProvider != null) {
            commonRecommendTestHostLoadMoreProvider.b(LoadMoreState.STATE_FAILURE, str);
        }
    }

    public final void I2(@NotNull List<? extends List<? extends IAncItemModel>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162505107")) {
            iSurgeon.surgeon$dispatch("-1162505107", new Object[]{this, list});
            return;
        }
        i.f(list, "sections");
        this.b.D(list);
        ANCContainerView aNCContainerView = this.c;
        if (aNCContainerView != null) {
            aNCContainerView.resetExposure();
        }
        SwipeRefreshLayout swipeRefreshLayout = this.c;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.post(new com.aliexpress.android.abtest.v2.d(this, 2));
        }
    }

    public final void J2(@NotNull lz.d dVar) {
        LoadMoreState loadMoreState;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "814222845")) {
            iSurgeon.surgeon$dispatch("814222845", new Object[]{this, dVar});
            return;
        }
        i.f(dVar, "state");
        h hVar = dVar.e() ? h.e : h.d;
        e eVar = this.b;
        eVar.L(hVar);
        if (!dVar.c() && dVar.b() == null) {
            z = false;
        }
        eVar.A(z);
        if (dVar.e()) {
            loadMoreState = LoadMoreState.STATE_LOADING;
        } else if (dVar.b() != null) {
            loadMoreState = LoadMoreState.STATE_FAILURE;
        } else {
            loadMoreState = dVar.c() ? LoadMoreState.STATE_COMPLETE : LoadMoreState.STATE_NO_MORE;
        }
        CommonRecommendTestHostLoadMoreProvider commonRecommendTestHostLoadMoreProvider = this.d;
        if (commonRecommendTestHostLoadMoreProvider != null) {
            commonRecommendTestHostLoadMoreProvider.b(loadMoreState, null);
        }
    }

    public final void K2() {
        RecyclerView recyclerView;
        Integer numValueOf;
        Integer num;
        int iIntValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140685150")) {
            iSurgeon.surgeon$dispatch("1140685150", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.c;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        Integer numValueOf2 = null;
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager == null) {
            return;
        }
        int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions((int[]) null);
        i.e(iArrFindFirstVisibleItemPositions, "layoutManager.findFirstVisibleItemPositions(null)");
        ArrayList arrayList = new ArrayList();
        for (int i : iArrFindFirstVisibleItemPositions) {
            if (i >= 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Integer num2 = (Integer) y.S(arrayList);
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions((int[]) null);
            i.e(iArrFindLastVisibleItemPositions, "layoutManager.findLastVisibleItemPositions(null)");
            ArrayList arrayList2 = new ArrayList();
            for (int i2 : iArrFindLastVisibleItemPositions) {
                if (i2 >= 0) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Integer num3 = (Integer) y.R(arrayList2);
            if (num3 != null) {
                int iIntValue3 = num3.intValue();
                List<List<IAncItemModel>> listH = this.b.H();
                if (listH != null) {
                    ArrayList arrayListN = s.n(listH);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (!InstrumentAPI.support(iSurgeon2, "1750847442")) {
                        int size = arrayListN.size();
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            if (i3 >= size) {
                                numValueOf = null;
                                break;
                            }
                            if (arrayListN.get(i3) instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                                if (i3 >= iIntValue2) {
                                    numValueOf = Integer.valueOf(i4);
                                    break;
                                }
                                i4++;
                            }
                            i3++;
                        }
                    } else {
                        numValueOf = (Integer) iSurgeon2.surgeon$dispatch("1750847442", new Object[]{this, arrayListN, num2});
                    }
                    if (numValueOf != null) {
                        int iIntValue4 = numValueOf.intValue();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "1332090385")) {
                            num = (Integer) iSurgeon3.surgeon$dispatch("1332090385", new Object[]{this, arrayListN, num3});
                        } else {
                            int size2 = arrayListN.size();
                            int i5 = 0;
                            for (int i6 = 0; i6 < size2; i6++) {
                                if (arrayListN.get(i6) instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                                    if (i6 <= iIntValue3) {
                                        numValueOf2 = Integer.valueOf(i5);
                                    }
                                    i5++;
                                }
                            }
                            num = numValueOf2;
                        }
                        if (num == null || (iIntValue = num.intValue()) < iIntValue4) {
                            return;
                        }
                        this.a.m(iIntValue4, iIntValue);
                    }
                }
            }
        }
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369612811")) {
            return (View) iSurgeon.surgeon$dispatch("-1369612811", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559370, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…t_host, container, false)");
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576280785")) {
            iSurgeon.surgeon$dispatch("-1576280785", new Object[]{this});
            return;
        }
        this.a.j();
        this.e = null;
        super.onDestroy();
    }

    public final void onDestroyView() {
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1056272566")) {
            iSurgeon.surgeon$dispatch("-1056272566", new Object[]{this});
            return;
        }
        this.a.j();
        d dVar = this.f;
        if (dVar != null && (aNCContainerView = this.c) != null && (recyclerView = aNCContainerView.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(dVar);
        }
        this.f = null;
        this.d = null;
        this.c = null;
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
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
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        b bVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567034296")) {
            iSurgeon.surgeon$dispatch("-1567034296", new Object[]{this, view, bundle});
            return;
        }
        i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        iy.a aVar = new iy.a(view);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-237386063");
        lz.a aVarCreateBridge = null;
        c cVar = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-237386063", new Object[]{this, aVar});
        } else {
            ?? r8 = (ANCContainerView) aVar.b(2131362856);
            if (r8 != 0) {
                this.c = r8;
                Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
                i.e(lifecycle, "viewLifecycleOwner.lifecycle");
                r8.bindObserver(lifecycle);
                e0 e0Var = new e0();
                e0Var.m(this.b);
                r8.setViewModel(new com.aliexpress.android.aesearch.recommend.common.testhost.a(e0Var));
                r8.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
                RecyclerView recyclerView = r8.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
                }
                r8.setPreloadNumber(6);
                Context context = r8.getContext();
                i.e(context, "container.context");
                CommonRecommendTestHostLoadMoreProvider commonRecommendTestHostLoadMoreProvider = new CommonRecommendTestHostLoadMoreProvider(context, new CommonRecommendTestHostFragment$setupContainer$provider$1(cVar));
                this.d = commonRecommendTestHostLoadMoreProvider;
                r8.setLoadMoreProvider(commonRecommendTestHostLoadMoreProvider);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1309130345")) {
                    iSurgeon3.surgeon$dispatch("-1309130345", new Object[]{this, r8});
                } else {
                    d dVar = new d(this);
                    this.f = dVar;
                    RecyclerView recyclerView2 = r8.getRecyclerView();
                    if (recyclerView2 != null) {
                        recyclerView2.addOnScrollListener(dVar);
                    }
                }
            }
        }
        cVar.i(this);
        if (this.e == null) {
            ICommonRecommendModuleService iCommonRecommendModuleService = (ICommonRecommendModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ICommonRecommendModuleService.class);
            if (iCommonRecommendModuleService != null) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-26860336")) {
                    bVarA = (b) iSurgeon4.surgeon$dispatch("-26860336", new Object[]{this});
                } else {
                    b.a aVar2 = b.b;
                    Bundle arguments = getArguments();
                    bVarA = aVar2.a(arguments != null ? arguments.getString("biz_type") : null);
                }
                aVarCreateBridge = iCommonRecommendModuleService.createBridge(this, new lz.b(bVarA.a()), cVar);
            }
            this.e = aVarCreateBridge;
            if (aVarCreateBridge != null) {
                cVar.h(aVarCreateBridge);
            }
            cVar.n();
        }
        ANCContainerView aNCContainerView = this.c;
        if (aNCContainerView != null) {
            cVar.l(aNCContainerView);
        }
    }
}
