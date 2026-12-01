package com.aliexpress.android.aesearch.recommend.module.waterfall;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e0;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.floor.product.ItemAHEFloorHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.recommend.module.waterfall.loadmore.RcmdLoadMoreImpl;
import com.aliexpress.android.aesearch.recommend.module.waterfall.sortproduct.SortProductModule;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.m;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.settings.service.ISettingService;
import com.aliexpress.service.nav.Nav;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kotlinx.coroutines.flow.g1;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z1;
import kv1.l;
import kv1.p;
import kv1.q;
import kv1.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/RcmdTabPageFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "Lnt/c;", "<init>", "()V", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RcmdTabPageFragment extends AEBasicFragment implements nt.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a l = new a();

    @Nullable
    public ANCContainerView a;

    @Nullable
    public RcmdLoadMoreImpl b;

    @Nullable
    public com.aliexpress.android.aesearch.common.ahe.widget.player.b c;

    @Nullable
    public x0 g;

    @Nullable
    public z1 j;

    @NotNull
    public final c d = new c();

    @NotNull
    public final kotlin.e e = kotlin.f.b(new kv1.a<com.aliexpress.android.aesearch.recommend.page.b>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$pageViewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.aliexpress.android.aesearch.recommend.page.b m431invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-916461320") ? (com.aliexpress.android.aesearch.recommend.page.b) iSurgeon.surgeon$dispatch("-916461320", new Object[]{this}) : (com.aliexpress.android.aesearch.recommend.page.b) new z0(this.this$0.requireParentFragment()).a(com.aliexpress.android.aesearch.recommend.page.b.class);
        }
    });

    @NotNull
    public final kotlin.e f = kotlin.f.b(new kv1.a<RcmdTabPageViewModel>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$viewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RcmdTabPageViewModel m447invoke() {
            String strD;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "543617306")) {
                return (RcmdTabPageViewModel) iSurgeon.surgeon$dispatch("543617306", new Object[]{this});
            }
            RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
            x0 x0Var = rcmdTabPageFragment.g;
            kx.b bVar = x0Var != null ? new kx.b(x0Var) : null;
            kz.b bVar2 = RcmdTabPageFragment.N2(rcmdTabPageFragment) ? null : (kz.b) y.J(this.this$0.Z2(), (List) this.this$0.Y2().n1().getValue());
            if (RcmdTabPageFragment.N2(this.this$0)) {
                strD = "recommendThemeTab";
            } else {
                strD = bVar2 != null ? bVar2.d() : null;
                if (strD == null) {
                    strD = InitSecurityBridge.BLANK_STRING;
                }
            }
            RcmdTabPageFragment rcmdTabPageFragment2 = this.this$0;
            return (RcmdTabPageViewModel) new z0(rcmdTabPageFragment2, new RcmdTabPageViewModel.b(strD, rcmdTabPageFragment2.Y2().N0(bVar2 != null ? bVar2.a() : null, strD), bVar, this.this$0.Y2().c1())).a(RcmdTabPageViewModel.class);
        }
    });

    @NotNull
    public final ly.c h = new ly.c();

    @NotNull
    public final ez.c i = new ez.c(new kv1.a<Activity>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$snapShotActionInterface$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Activity m445invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1183550488") ? (Activity) iSurgeon.surgeon$dispatch("1183550488", new Object[]{this}) : this.this$0.getActivity();
        }
    }, new kv1.a<ke.f>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$snapShotActionInterface$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @Nullable
        public final ke.f invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "352736106")) {
                return (ke.f) iSurgeon.surgeon$dispatch("352736106", new Object[]{this});
            }
            ke.f parentFragment = this.this$0.getParentFragment();
            if (parentFragment instanceof ke.f) {
                return parentFragment;
            }
            return null;
        }
    });

    @NotNull
    public final Handler k = new Handler(Looper.getMainLooper());

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RcmdTabPageFragment a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "532787495")) {
                return (RcmdTabPageFragment) iSurgeon.surgeon$dispatch("532787495", new Object[]{this});
            }
            RcmdTabPageFragment rcmdTabPageFragment = new RcmdTabPageFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("position", 0);
            bundle.putBoolean("is_fallback", true);
            rcmdTabPageFragment.setArguments(bundle);
            return rcmdTabPageFragment;
        }

        @NotNull
        public final RcmdTabPageFragment b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1854968444")) {
                return (RcmdTabPageFragment) iSurgeon.surgeon$dispatch("1854968444", new Object[]{this, Integer.valueOf(i)});
            }
            RcmdTabPageFragment rcmdTabPageFragment = new RcmdTabPageFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("position", i);
            rcmdTabPageFragment.setArguments(bundle);
            return rcmdTabPageFragment;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadMoreState.values().length];
            iArr[LoadMoreState.IDLE.ordinal()] = 1;
            iArr[LoadMoreState.LOADING.ordinal()] = 2;
            iArr[LoadMoreState.NO_MORE.ordinal()] = 3;
            iArr[LoadMoreState.ERROR.ordinal()] = 4;
            iArr[LoadMoreState.DISABLED.ordinal()] = 5;
            a = iArr;
        }
    }

    public static final class c extends pt.b<IAncItemModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
            A(false);
        }

        @Override // pt.e, pt.g
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-316840335")) {
                iSurgeon.surgeon$dispatch("-316840335", new Object[]{this});
                return;
            }
            super.a();
            boolean zB = ky.b.a.b();
            RcmdTabPageFragment rcmdTabPageFragment = RcmdTabPageFragment.this;
            if (zB) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "source.loadMore: position=", sb);
                sbA.append(rcmdTabPageFragment.Z2());
                sbA.append(", isForYou=");
                sbA.append(rcmdTabPageFragment.b3().G1());
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            rcmdTabPageFragment.d3();
        }
    }

    public static void E2(RcmdTabPageFragment rcmdTabPageFragment, RecyclerView recyclerView) {
        RecyclerView recyclerView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1062749533")) {
            iSurgeon.surgeon$dispatch("1062749533", new Object[]{rcmdTabPageFragment, recyclerView});
            return;
        }
        kotlin.jvm.internal.i.f(rcmdTabPageFragment, "this$0");
        ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
        if (aNCContainerView == null || (recyclerView2 = aNCContainerView.getRecyclerView()) == null || recyclerView2.getChildCount() > 0) {
            return;
        }
        String strC1 = rcmdTabPageFragment.Y2().c1();
        StringBuilder sb = new StringBuilder("RcmdTabPage blank detected in onCardBind requestLayout, childCount=0, adapterCount=");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        sb.append(adapter != null ? Integer.valueOf(adapter.getItemCount()) : null);
        sb.append(", rvWidth=");
        sb.append(recyclerView.getWidth());
        sb.append(", rvHeight=");
        sb.append(recyclerView.getHeight());
        sb.append(", isComputingLayout=");
        sb.append(recyclerView.isComputingLayout());
        sb.append(", isAttachedToWindow=");
        sb.append(recyclerView.isAttachedToWindow());
        sb.append(", position=");
        sb.append(rcmdTabPageFragment.Z2());
        qx.a.a.a(strC1, "80003", sb.toString(), null);
        try {
            recyclerView2.requestLayout();
        } catch (Exception e) {
            qx.a.a.a(rcmdTabPageFragment.Y2().c1(), "80003", "RcmdTabPage requestLayout exception, error=" + e.getClass().getSimpleName() + ": " + e.getMessage() + ", position=" + rcmdTabPageFragment.Z2(), null);
        }
    }

    public static void F2(RcmdTabPageFragment rcmdTabPageFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478155035")) {
            iSurgeon.surgeon$dispatch("1478155035", new Object[]{rcmdTabPageFragment});
        } else {
            kotlin.jvm.internal.i.f(rcmdTabPageFragment, "this$0");
            rcmdTabPageFragment.f3();
        }
    }

    public static void G2(RcmdTabPageFragment rcmdTabPageFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678700595")) {
            iSurgeon.surgeon$dispatch("-678700595", new Object[]{rcmdTabPageFragment, view});
            return;
        }
        if (rcmdTabPageFragment.b3().q1() < 1) {
            ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
            if (aNCContainerView != null) {
                aNCContainerView.setPendingAnchorPosition(0, 0);
            }
            ANCContainerView aNCContainerView2 = rcmdTabPageFragment.a;
            if (aNCContainerView2 != null) {
                aNCContainerView2.scrollToTop(false);
            }
        }
        rcmdTabPageFragment.d3();
    }

    public static void H2(RcmdTabPageFragment rcmdTabPageFragment) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1707976391")) {
            iSurgeon.surgeon$dispatch("-1707976391", new Object[]{rcmdTabPageFragment});
            return;
        }
        kotlin.jvm.internal.i.f(rcmdTabPageFragment, "this$0");
        ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        boolean z = recyclerView.getChildCount() > 0 || itemCount <= 0;
        String str = z ? "80005" : "80006";
        String strC1 = rcmdTabPageFragment.Y2().c1();
        StringBuilder sbA = sf.g.a("RcmdTabPage onCardBind recovery, recovered=", ", childCount=", z);
        sbA.append(recyclerView.getChildCount());
        sbA.append(", adapterCount=");
        sbA.append(itemCount);
        sbA.append(", rvHeight=");
        sbA.append(recyclerView.getHeight());
        sbA.append(", position=");
        sbA.append(rcmdTabPageFragment.Z2());
        qx.a.a.a(strC1, str, sbA.toString(), null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void I2(RcmdTabPageFragment rcmdTabPageFragment, LoadMoreState loadMoreState) throws NoWhenBranchMatchedException {
        com.aliexpress.anc.recyclerview.loadmore.LoadMoreState loadMoreState2;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025476528")) {
            iSurgeon.surgeon$dispatch("-2025476528", new Object[]{rcmdTabPageFragment, loadMoreState});
            return;
        }
        boolean z = rcmdTabPageFragment.b3().g1() != null;
        ky.b bVar = ky.b.a;
        if (bVar.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdTabPage"));
            sb.append(": ");
            sb.append("applyLoadMoreState: state=" + loadMoreState + ", compliance=" + z + ", position=" + rcmdTabPageFragment.Z2());
            System.out.println((Object) sb.toString());
        }
        int i = b.a[loadMoreState.ordinal()];
        if (i == 1) {
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_COMPLETE;
        } else if (i != 2) {
            c cVar = rcmdTabPageFragment.d;
            if (i == 3) {
                if (bVar.b()) {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "applyLoadMoreState: NO_MORE setHasMore(true), position=", sb2);
                    sbA.append(rcmdTabPageFragment.Z2());
                    sb2.append(sbA.toString());
                    System.out.println((Object) sb2.toString());
                }
                cVar.A(true);
                loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_NO_MORE;
            } else if (i == 4) {
                if (!z) {
                    if (bVar.b()) {
                        StringBuilder sb3 = new StringBuilder();
                        StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "applyLoadMoreState: ERROR setHasMore(true), position=", sb3);
                        sbA2.append(rcmdTabPageFragment.Z2());
                        sb3.append(sbA2.toString());
                        System.out.println((Object) sb3.toString());
                    }
                    cVar.A(true);
                }
                loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_FAILURE;
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_DISABLE;
            }
        } else {
            loadMoreState2 = com.aliexpress.anc.recyclerview.loadmore.LoadMoreState.STATE_LOADING;
        }
        RcmdLoadMoreImpl rcmdLoadMoreImpl = rcmdTabPageFragment.b;
        if (rcmdLoadMoreImpl != null) {
            rcmdLoadMoreImpl.b(loadMoreState2, null);
        }
    }

    public static final void J2(RcmdTabPageFragment rcmdTabPageFragment, String str) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758866181")) {
            iSurgeon.surgeon$dispatch("-758866181", new Object[]{rcmdTabPageFragment, str});
        } else {
            rcmdTabPageFragment.b3().S0(str);
        }
    }

    public static final kz.a K2(RcmdTabPageFragment rcmdTabPageFragment, JSONObject jSONObject) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576761411")) {
            return (kz.a) iSurgeon.surgeon$dispatch("1576761411", new Object[]{rcmdTabPageFragment, jSONObject});
        }
        long longValue = jSONObject.getLongValue("templateVersion");
        Long lValueOf = Long.valueOf(longValue);
        if (longValue <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 10000L;
        int intValue = jSONObject.getIntValue("appearAfterRequestCount");
        Integer numValueOf = Integer.valueOf(intValue);
        if (intValue <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 13;
        float floatValue = jSONObject.getFloatValue("cardHeightRatio");
        Float fValueOf = floatValue > CommonSearchBar.STYLE_ALPHA_TRANSPARENT ? Float.valueOf(floatValue) : null;
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.41f;
        String string = jSONObject.getString("templateName");
        String str = string == null ? InitSecurityBridge.BLANK_STRING : string;
        String string2 = jSONObject.getString("templateUrl");
        String str2 = string2 == null ? InitSecurityBridge.BLANK_STRING : string2;
        String string3 = jSONObject.getString("viewMoreTitle");
        return new kz.a(str, jLongValue, str2, iIntValue, fFloatValue, string3 == null ? InitSecurityBridge.BLANK_STRING : string3, jSONObject.getIntValue("marginBottom"), jSONObject.toJSONString());
    }

    public static final void L2(RcmdTabPageFragment rcmdTabPageFragment, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933382570")) {
            iSurgeon.surgeon$dispatch("-933382570", new Object[]{rcmdTabPageFragment, jSONObject, dVar});
            return;
        }
        ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
        if (aNCContainerView == null) {
            return;
        }
        RecyclerView.ViewHolder viewHolderByModel = aNCContainerView.getViewHolderByModel(dVar);
        BaseViewHolder baseViewHolder = viewHolderByModel instanceof BaseViewHolder ? (BaseViewHolder) viewHolderByModel : null;
        if (baseViewHolder != null) {
            int sectionPosition = baseViewHolder.getSectionPosition();
            ly.c cVar = rcmdTabPageFragment.h;
            SortProductModule sortProductModule = (SortProductModule) cVar.b("sort_product");
            if (sortProductModule != null) {
                sortProductModule.r(jSONObject, dVar, sectionPosition);
            }
            SortProductModule sortProductModule2 = (SortProductModule) cVar.b("sort_product");
            if (sortProductModule2 != null) {
                sortProductModule2.q(jSONObject);
            }
        }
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
    public static final void M2(RcmdTabPageFragment rcmdTabPageFragment, ANCContainerView aNCContainerView, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar, String str, String str2) {
        ke.f fVarA;
        zy.a aVar;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493264586")) {
            iSurgeon.surgeon$dispatch("-493264586", new Object[]{rcmdTabPageFragment, aNCContainerView, jSONObject, dVar, str, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-448648562")) {
            iSurgeon2.surgeon$dispatch("-448648562", new Object[]{rcmdTabPageFragment, str, str2});
        } else if (str != null && !w.E(str) && !w.E(str2)) {
            Fragment parentFragment = rcmdTabPageFragment.getParentFragment();
            ke.f fVar = parentFragment instanceof ke.f ? (ke.f) parentFragment : null;
            if (fVar != null && (fVarA = ke.g.a(fVar)) != null) {
                ke.g.h(fVarA, str, str2);
            }
        }
        rcmdTabPageFragment.b3().R1(dVar.f1(), dVar.h1());
        String strC = ne.a.c(aNCContainerView.getContext());
        if (strC == null) {
            strC = InitSecurityBridge.BLANK_STRING;
        }
        rcmdTabPageFragment.b3().C1(dVar, jSONObject, strC);
        rcmdTabPageFragment.b3().a1();
        boolean zF1 = rcmdTabPageFragment.b3().F1(dVar.y0());
        ly.c cVar = rcmdTabPageFragment.h;
        if (!zF1 && (aVar = (zy.a) cVar.b("jarvis")) != null) {
            aVar.j(jSONObject, dVar);
        }
        SortProductModule sortProductModule = (SortProductModule) cVar.b("sort_product");
        if (sortProductModule != null) {
            sortProductModule.t();
        }
    }

    public static final boolean N2(RcmdTabPageFragment rcmdTabPageFragment) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807081221")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1807081221", new Object[]{rcmdTabPageFragment})).booleanValue();
        }
        Bundle arguments = rcmdTabPageFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("is_fallback");
        }
        return false;
    }

    public static final void O2(RcmdTabPageFragment rcmdTabPageFragment) {
        RecyclerView recyclerView;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786088119")) {
            iSurgeon.surgeon$dispatch("-1786088119", new Object[]{rcmdTabPageFragment});
            return;
        }
        ArrayList arrayListN = s.n(rcmdTabPageFragment.b3().A1());
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListN) {
            if (obj instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.aliexpress.android.aesearch.common.floor.product.d) it.next()).s1();
        }
        ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
            if (childViewHolder instanceof ItemAHEFloorHolder) {
                ((ItemAHEFloorHolder) childViewHolder).u0();
            }
        }
    }

    public static final void P2(RcmdTabPageFragment rcmdTabPageFragment) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546751177")) {
            iSurgeon.surgeon$dispatch("-546751177", new Object[]{rcmdTabPageFragment});
        } else {
            rcmdTabPageFragment.d.u().e(new com.aliexpress.android.aesearch.recommend.module.waterfall.c(rcmdTabPageFragment));
        }
    }

    public static final void Q2(RcmdTabPageFragment rcmdTabPageFragment) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189068782")) {
            iSurgeon.surgeon$dispatch("-189068782", new Object[]{rcmdTabPageFragment});
        } else {
            rcmdTabPageFragment.d.u().e(new d(rcmdTabPageFragment));
        }
    }

    public static final void R2(RcmdTabPageFragment rcmdTabPageFragment) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1903496555")) {
            iSurgeon.surgeon$dispatch("-1903496555", new Object[]{rcmdTabPageFragment});
            return;
        }
        z1 z1Var = rcmdTabPageFragment.j;
        if (z1Var != null) {
            z1Var.f((CancellationException) null);
        }
        x viewLifecycleOwner = rcmdTabPageFragment.getViewLifecycleOwner();
        kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
        rcmdTabPageFragment.j = kotlinx.coroutines.f.a(androidx.lifecycle.y.a(viewLifecycleOwner), (z) null, (CoroutineStart) null, new RcmdTabPageFragment$scheduleSaveSPData$1(rcmdTabPageFragment, null), 3);
    }

    public static final void S2(RcmdTabPageFragment rcmdTabPageFragment, boolean z) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "938998390")) {
            iSurgeon.surgeon$dispatch("938998390", new Object[]{rcmdTabPageFragment, Boolean.valueOf(z)});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdTabPage"));
            sb.append(": ");
            sb.append("setSourceHasMore(" + z + "), position=" + rcmdTabPageFragment.Z2());
            System.out.println((Object) sb.toString());
        }
        rcmdTabPageFragment.d.A(z);
    }

    public static final void T2(RcmdTabPageFragment rcmdTabPageFragment, JSONObject jSONObject, l lVar) {
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451567088")) {
            iSurgeon.surgeon$dispatch("-451567088", new Object[]{rcmdTabPageFragment, jSONObject, lVar});
            return;
        }
        try {
            ISettingService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(ISettingService.class);
            if (serviceInstance == null) {
                return;
            }
            serviceInstance.showUniversalSafetyFilter(jSONObject, new g(lVar));
        } catch (Exception unused) {
        }
    }

    public static final void U2(RcmdTabPageFragment rcmdTabPageFragment) {
        ANCContainerView aNCContainerView;
        RecyclerView recyclerView;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "500399875")) {
            iSurgeon.surgeon$dispatch("500399875", new Object[]{rcmdTabPageFragment});
        } else {
            if (!rcmdTabPageFragment.b3().n2() || (aNCContainerView = rcmdTabPageFragment.a) == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
                return;
            }
            recyclerView.post(new com.alibaba.global.payment.ui.viewmodel.l(rcmdTabPageFragment, 2));
        }
    }

    public static final void V2(RcmdTabPageFragment rcmdTabPageFragment) {
        RecyclerView recyclerView;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026524867")) {
            iSurgeon.surgeon$dispatch("-2026524867", new Object[]{rcmdTabPageFragment});
            return;
        }
        ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null || recyclerView.getChildCount() != 0) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter != null ? adapter.getItemCount() : 0) <= 0) {
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "tryRecoverBlankByScrolling: childCount=0, adapterCount=", sb);
            RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
            sbA.append(adapter2 != null ? Integer.valueOf(adapter2.getItemCount()) : null);
            sbA.append(", position=");
            sbA.append(rcmdTabPageFragment.Z2());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        String strC1 = rcmdTabPageFragment.Y2().c1();
        StringBuilder sb2 = new StringBuilder("RcmdTabPage blank detected in onCardBind, childCount=0, adapterCount=");
        RecyclerView.Adapter adapter3 = recyclerView.getAdapter();
        sb2.append(adapter3 != null ? Integer.valueOf(adapter3.getItemCount()) : null);
        sb2.append(", rvWidth=");
        sb2.append(recyclerView.getWidth());
        sb2.append(", rvHeight=");
        sb2.append(recyclerView.getHeight());
        sb2.append(", isComputingLayout=");
        sb2.append(recyclerView.isComputingLayout());
        sb2.append(", isAttachedToWindow=");
        sb2.append(recyclerView.isAttachedToWindow());
        sb2.append(", position=");
        sb2.append(rcmdTabPageFragment.Z2());
        qx.a.a.a(strC1, "80003", sb2.toString(), null);
        Handler handler = rcmdTabPageFragment.k;
        handler.post(new com.alibaba.aliexpress.android.search.core.ahe.holder.g(rcmdTabPageFragment, recyclerView, 2));
        handler.postDelayed(new com.aliexpress.android.aeflash.utils.f(rcmdTabPageFragment, 1), 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$wireSecondThemeTabClick$1] */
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
    public static final void W2(final RcmdTabPageFragment rcmdTabPageFragment) {
        int i = 0;
        rcmdTabPageFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1272274372")) {
            iSurgeon.surgeon$dispatch("1272274372", new Object[]{rcmdTabPageFragment});
            return;
        }
        rcmdTabPageFragment.d.D(rcmdTabPageFragment.b3().A1());
        if (rcmdTabPageFragment.b3().z1()) {
            ANCContainerView aNCContainerView = rcmdTabPageFragment.a;
            if (aNCContainerView != null) {
                aNCContainerView.setPendingAnchorPosition(0, 0);
            }
            ANCContainerView aNCContainerView2 = rcmdTabPageFragment.a;
            if (aNCContainerView2 != null) {
                aNCContainerView2.scrollToTop(false);
            }
            rcmdTabPageFragment.b3().h1();
        }
        ANCContainerView aNCContainerView3 = rcmdTabPageFragment.a;
        if (aNCContainerView3 != null) {
            aNCContainerView3.resetExposure();
        }
        SortProductModule sortProductModule = (SortProductModule) rcmdTabPageFragment.h.b("sort_product");
        if (sortProductModule != null) {
            fy.a aVar = (fy.a) rcmdTabPageFragment.b3().y1().getValue();
            sortProductModule.u(aVar != null ? aVar.f() : null);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1895124969")) {
            iSurgeon2.surgeon$dispatch("-1895124969", new Object[]{rcmdTabPageFragment});
            return;
        }
        List<wx.a> listU1 = rcmdTabPageFragment.b3().u1();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listU1) {
            if (obj instanceof com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.c) {
                arrayList.add(obj);
            }
        }
        final com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.c cVar = (com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.c) y.I(arrayList);
        if (cVar == 0) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1917815930")) {
            iSurgeon3.surgeon$dispatch("1917815930", new Object[]{rcmdTabPageFragment, cVar});
        } else {
            Iterator<cz.a> it = cVar.W0().iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (it.next().d()) {
                    break;
                } else {
                    i++;
                }
            }
            cVar.Y0(i);
        }
        cVar.X0(new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$wireSecondThemeTabClick$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke(((Number) obj2).intValue());
                return kotlin.l.a;
            }

            public final void invoke(int i2) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "995840855")) {
                    iSurgeon4.surgeon$dispatch("995840855", new Object[]{this, Integer.valueOf(i2)});
                    return;
                }
                this.this$0.b3().c1();
                if (cVar.V0() == i2) {
                    cVar.Y0(-1);
                    this.this$0.b3().f1();
                    this.this$0.b3().l2(cVar.U0(), null);
                    ANCContainerView aNCContainerView4 = this.this$0.a;
                    if (aNCContainerView4 != null) {
                        aNCContainerView4.setPendingAnchorPosition(0, 0);
                    }
                    ANCContainerView aNCContainerView5 = this.this$0.a;
                    if (aNCContainerView5 != null) {
                        aNCContainerView5.scrollToTop(false);
                    }
                    this.this$0.b3().p2();
                    if (this.this$0.b3().G1()) {
                        RcmdTabPageViewModel.c2(this.this$0.b3());
                        return;
                    } else {
                        this.this$0.Y2().y1(this.this$0.Z2(), RcmdTabPageViewModel.q2(this.this$0.b3()));
                        return;
                    }
                }
                cVar.Y0(i2);
                cz.a aVar2 = (cz.a) y.J(i2, cVar.W0());
                if (aVar2 != null) {
                    RcmdTabPageFragment rcmdTabPageFragment2 = this.this$0;
                    com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.c cVar2 = cVar;
                    rcmdTabPageFragment2.b3().m2(aVar2.b());
                    rcmdTabPageFragment2.b3().l2(cVar2.U0(), aVar2.c());
                    ANCContainerView aNCContainerView6 = rcmdTabPageFragment2.a;
                    if (aNCContainerView6 != null) {
                        aNCContainerView6.setPendingAnchorPosition(0, 0);
                    }
                    ANCContainerView aNCContainerView7 = rcmdTabPageFragment2.a;
                    if (aNCContainerView7 != null) {
                        aNCContainerView7.scrollToTop(false);
                    }
                    rcmdTabPageFragment2.b3().p2();
                    if (rcmdTabPageFragment2.b3().G1()) {
                        RcmdTabPageViewModel.c2(rcmdTabPageFragment2.b3());
                    } else {
                        rcmdTabPageFragment2.Y2().y1(rcmdTabPageFragment2.Z2(), rcmdTabPageFragment2.b3().s2());
                    }
                }
            }
        });
    }

    @Override // nt.c
    public final boolean Q1(@NotNull IAncItemModel iAncItemModel) {
        String strH1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2086632146")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2086632146", new Object[]{this, iAncItemModel})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "model");
        if (g()) {
            com.aliexpress.android.aesearch.common.floor.product.d dVar = iAncItemModel instanceof com.aliexpress.android.aesearch.common.floor.product.d ? (com.aliexpress.android.aesearch.common.floor.product.d) iAncItemModel : null;
            if (dVar != null && (strH1 = dVar.h1()) != null && strH1.length() > 0) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final String X2(int i) {
        List<List<IAncItemModel>> listH;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1601091412")) {
            return (String) iSurgeon.surgeon$dispatch("1601091412", new Object[]{this, Integer.valueOf(i)});
        }
        if (i >= 0 && (listH = this.d.H()) != null) {
            for (List<IAncItemModel> list : listH) {
                if (i < list.size()) {
                    IAncItemModel iAncItemModel = list.get(i);
                    com.aliexpress.android.aesearch.common.floor.product.d dVar = iAncItemModel instanceof com.aliexpress.android.aesearch.common.floor.product.d ? (com.aliexpress.android.aesearch.common.floor.product.d) iAncItemModel : null;
                    if (dVar == null) {
                        break;
                    }
                    String strH1 = dVar.h1();
                    if (strH1.length() > 0) {
                        return strH1;
                    }
                } else {
                    i -= list.size();
                }
            }
        }
        return null;
    }

    public final com.aliexpress.android.aesearch.recommend.page.b Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1689174000") ? (com.aliexpress.android.aesearch.recommend.page.b) iSurgeon.surgeon$dispatch("-1689174000", new Object[]{this}) : (com.aliexpress.android.aesearch.recommend.page.b) this.e.getValue();
    }

    public final int Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28078482")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-28078482", new Object[]{this})).intValue();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("position");
        }
        return 0;
    }

    public final int a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-219586661") ? ((Integer) iSurgeon.surgeon$dispatch("-219586661", new Object[]{this})).intValue() : Z2();
    }

    public final RcmdTabPageViewModel b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-559430670") ? (RcmdTabPageViewModel) iSurgeon.surgeon$dispatch("-559430670", new Object[]{this}) : (RcmdTabPageViewModel) this.f.getValue();
    }

    @Override // nt.c
    public final void c1(@Nullable JSONObject jSONObject, boolean z, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89459838")) {
            iSurgeon.surgeon$dispatch("-89459838", new Object[]{this, jSONObject, Boolean.valueOf(z), Integer.valueOf(i)});
        } else {
            if (jSONObject == null || !z) {
                return;
            }
            b3().j2(i, jSONObject);
        }
    }

    @Nullable
    public final RecyclerView c3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802114487")) {
            return (RecyclerView) iSurgeon.surgeon$dispatch("802114487", new Object[]{this});
        }
        ANCContainerView aNCContainerView = this.a;
        if (aNCContainerView != null) {
            return aNCContainerView.getRecyclerView();
        }
        return null;
    }

    public final void d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253713345")) {
            iSurgeon.surgeon$dispatch("253713345", new Object[]{this});
            return;
        }
        if (b3().G1()) {
            b3().H1();
            return;
        }
        if (b3().J1()) {
            if (b3().q1() >= 1) {
                Y2().x1(Z2(), b3().r2());
                return;
            }
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "requestHostNextPage: first screen retry, position=", sb);
                sbA.append(Z2());
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            ANCContainerView aNCContainerView = this.a;
            if (aNCContainerView != null) {
                aNCContainerView.setPendingAnchorPosition(0, 0);
            }
            ANCContainerView aNCContainerView2 = this.a;
            if (aNCContainerView2 != null) {
                aNCContainerView2.scrollToTop(false);
            }
            b3().o2();
            Y2().y1(Z2(), RcmdTabPageViewModel.q2(b3()));
        }
    }

    public final void e3(@Nullable x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-874385580")) {
            iSurgeon.surgeon$dispatch("-874385580", new Object[]{this, x0Var});
        } else {
            this.g = x0Var;
        }
    }

    public final void f3() {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-317899829")) {
            iSurgeon.surgeon$dispatch("-317899829", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.a;
        if (aNCContainerView == null || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        StaggeredGridLayoutManager layoutManager = recyclerView.getLayoutManager();
        StaggeredGridLayoutManager staggeredGridLayoutManager = layoutManager instanceof StaggeredGridLayoutManager ? layoutManager : null;
        if (staggeredGridLayoutManager == null) {
            return;
        }
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        int[] iArr2 = new int[spanCount];
        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < spanCount; i++) {
            int i2 = iArr[i];
            if (i2 >= 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Integer num = (Integer) y.S(arrayList);
        if (num != null) {
            int iIntValue = num.intValue();
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < spanCount; i3++) {
                int i4 = iArr2[i3];
                if (i4 >= 0) {
                    arrayList2.add(Integer.valueOf(i4));
                }
            }
            Integer num2 = (Integer) y.R(arrayList2);
            if (num2 != null) {
                b3().Z0(iIntValue, num2.intValue());
            }
        }
    }

    @Override // nt.c
    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499325075")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1499325075", new Object[]{this})).booleanValue();
        }
        return Z2() == 0 && ez.d.a.a();
    }

    @Override // nt.c
    @Nullable
    public final y4.d l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2023497320") ? (y4.d) iSurgeon.surgeon$dispatch("-2023497320", new Object[]{this}) : this.i;
    }

    @Override // nt.c
    @Nullable
    public final ac0.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "168188496")) {
            return (ac0.a) iSurgeon.surgeon$dispatch("168188496", new Object[]{this});
        }
        return null;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588257947")) {
            return (View) iSurgeon.surgeon$dispatch("-588257947", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131560593, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…b_page, container, false)");
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678393382")) {
            iSurgeon.surgeon$dispatch("-678393382", new Object[]{this});
            return;
        }
        z1 z1Var = this.j;
        if (z1Var != null) {
            z1Var.f((CancellationException) null);
        }
        b3().e1();
        this.h.a();
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.c;
        if (bVar != null) {
            bVar.h();
        }
        this.c = null;
        this.a = null;
        this.b = null;
        this.g = null;
        super.onDestroyView();
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "113727811")) {
            iSurgeon.surgeon$dispatch("113727811", new Object[]{this});
            return;
        }
        super.onPause();
        this.h.d();
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.c;
        if (bVar != null) {
            bVar.l();
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "878381348")) {
            iSurgeon.surgeon$dispatch("878381348", new Object[]{this});
            return;
        }
        super.onResume();
        this.h.e();
        com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar = this.c;
        if (bVar != null) {
            bVar.m();
        }
        if (!b3().G1() && b3().I1()) {
            if (ky.b.a.b()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "onResume: requestHostRefresh position=", sb);
                sbA.append(Z2());
                sb.append(sbA.toString());
                System.out.println((Object) sb.toString());
            }
            ANCContainerView aNCContainerView = this.a;
            if (aNCContainerView != null) {
                aNCContainerView.setPendingAnchorPosition(0, 0);
            }
            ANCContainerView aNCContainerView2 = this.a;
            if (aNCContainerView2 != null) {
                aNCContainerView2.scrollToTop(false);
            }
            b3().o2();
            Y2().y1(Z2(), RcmdTabPageViewModel.q2(b3()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:104:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:107:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:110:0x0541  */
    /* JADX WARN: Code duplicated, block: B:111:0x054a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0555  */
    /* JADX WARN: Code duplicated, block: B:114:0x0564  */
    /* JADX WARN: Code duplicated, block: B:117:0x0575  */
    /* JADX WARN: Code duplicated, block: B:120:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:121:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:125:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:128:0x060d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0616  */
    /* JADX WARN: Code duplicated, block: B:132:0x0621  */
    /* JADX WARN: Code duplicated, block: B:135:0x0651  */
    /* JADX WARN: Code duplicated, block: B:136:0x065a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0665  */
    /* JADX WARN: Code duplicated, block: B:142:0x0690  */
    /* JADX WARN: Code duplicated, block: B:143:0x0699  */
    /* JADX WARN: Code duplicated, block: B:146:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:149:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:153:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x070e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0717  */
    /* JADX WARN: Code duplicated, block: B:159:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0255  */
    /* JADX WARN: Code duplicated, block: B:41:0x0260  */
    /* JADX WARN: Code duplicated, block: B:43:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x0390  */
    /* JADX WARN: Code duplicated, block: B:65:0x0398  */
    /* JADX WARN: Code duplicated, block: B:68:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x03b2 A[Catch: Exception -> 0x040e, TryCatch #0 {Exception -> 0x040e, blocks: (B:66:0x03aa, B:69:0x03b2, B:70:0x03c4, B:72:0x03ca, B:75:0x03d7, B:77:0x03e6, B:80:0x03f0, B:83:0x03f7, B:88:0x0411, B:89:0x0418, B:91:0x042b, B:92:0x0464, B:94:0x046a, B:96:0x0480), top: B:159:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:72:0x03ca A[Catch: Exception -> 0x040e, TryCatch #0 {Exception -> 0x040e, blocks: (B:66:0x03aa, B:69:0x03b2, B:70:0x03c4, B:72:0x03ca, B:75:0x03d7, B:77:0x03e6, B:80:0x03f0, B:83:0x03f7, B:88:0x0411, B:89:0x0418, B:91:0x042b, B:92:0x0464, B:94:0x046a, B:96:0x0480), top: B:159:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:85:0x040b  */
    /* JADX WARN: Code duplicated, block: B:91:0x042b A[Catch: Exception -> 0x040e, TryCatch #0 {Exception -> 0x040e, blocks: (B:66:0x03aa, B:69:0x03b2, B:70:0x03c4, B:72:0x03ca, B:75:0x03d7, B:77:0x03e6, B:80:0x03f0, B:83:0x03f7, B:88:0x0411, B:89:0x0418, B:91:0x042b, B:92:0x0464, B:94:0x046a, B:96:0x0480), top: B:159:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:94:0x046a A[Catch: Exception -> 0x040e, TryCatch #0 {Exception -> 0x040e, blocks: (B:66:0x03aa, B:69:0x03b2, B:70:0x03c4, B:72:0x03ca, B:75:0x03d7, B:77:0x03e6, B:80:0x03f0, B:83:0x03f7, B:88:0x0411, B:89:0x0418, B:91:0x042b, B:92:0x0464, B:94:0x046a, B:96:0x0480), top: B:159:0x03aa }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0480 A[Catch: Exception -> 0x040e, TRY_LEAVE, TryCatch #0 {Exception -> 0x040e, blocks: (B:66:0x03aa, B:69:0x03b2, B:70:0x03c4, B:72:0x03ca, B:75:0x03d7, B:77:0x03e6, B:80:0x03f0, B:83:0x03f7, B:88:0x0411, B:89:0x0418, B:91:0x042b, B:92:0x0464, B:94:0x046a, B:96:0x0480), top: B:159:0x03aa }] */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x042b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x0480, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, androidx.swiperefreshlayout.widget.SwipeRefreshLayout, com.aliexpress.anc.core.container.ANCContainerView] */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$2] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$3] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$4] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$5] */
    /* JADX WARN: Type inference failed for: r5v25, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$delegate$1] */
    /* JADX WARN: Type inference failed for: r7v11, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$1] */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$onViewCreated$1] */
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
        char c2;
        char c3;
        ISurgeon iSurgeon;
        com.aliexpress.android.aesearch.recommend.module.marketingfloor.b bVar;
        ISurgeon iSurgeon2;
        nt.f fVarK;
        HashMap map;
        ArrayList arrayList;
        Iterator<IDMComponent> it;
        ky.b bVar2;
        JSONObject data;
        String string;
        String string2;
        Pair<List<com.aliexpress.android.aesearch.common.floor.product.d>, Map<String, JSONObject>> pairP0;
        ISurgeon iSurgeon3;
        ISurgeon iSurgeon4;
        ISurgeon iSurgeon5;
        boolean zM;
        ISurgeon iSurgeon6;
        ISurgeon iSurgeon7;
        ISurgeon iSurgeon8;
        ISurgeon iSurgeon9;
        ISurgeon iSurgeon10;
        ISurgeon iSurgeon11;
        ISurgeon iSurgeon12;
        ISurgeon iSurgeon13 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon13, "-1352760616")) {
            iSurgeon13.surgeon$dispatch("-1352760616", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        final ?? r0 = (ANCContainerView) view;
        this.a = r0;
        ISurgeon iSurgeon14 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon14, "-561803211");
        c cVar = this.d;
        if (zSupport) {
            iSurgeon14.surgeon$dispatch("-561803211", new Object[]{this, r0});
        } else {
            r0.setAncSpConfig(new e(this));
            r0.setSearchExposureStrategy();
            Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "viewLifecycleOwner.lifecycle");
            r0.bindObserver(lifecycle);
            e0 e0Var = new e0();
            e0Var.m(cVar);
            r0.setViewModel(new com.aliexpress.android.aesearch.recommend.module.waterfall.a(e0Var));
            r0.setStickyType("sticky_type_overlay");
            r0.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
            r0.setNestedScrollingEnabled(true);
            RecyclerView recyclerView = r0.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            }
            RecyclerView recyclerView2 = r0.getRecyclerView();
            if (recyclerView2 != null) {
                Context context = r0.getContext();
                kotlin.jvm.internal.i.e(context, "container.context");
                recyclerView2.addItemDecoration(new tt.i(context).i(6.0f).d().f().e(true).b());
            }
            r0.setPreloadNumber(6);
            Context context2 = r0.getContext();
            kotlin.jvm.internal.i.e(context2, "container.context");
            RcmdLoadMoreImpl rcmdLoadMoreImpl = new RcmdLoadMoreImpl(context2, new aw0.e(this, 1), RcmdTabPageFragment$setupContainer$loadMore$2.INSTANCE);
            this.b = rcmdLoadMoreImpl;
            r0.setLoadMoreProvider(rcmdLoadMoreImpl);
            com.aliexpress.android.aesearch.common.ahe.widget.player.b bVar3 = new com.aliexpress.android.aesearch.common.ahe.widget.player.b();
            RecyclerView recyclerView3 = r0.getRecyclerView();
            if (recyclerView3 != null) {
                bVar3.g(recyclerView3);
            }
            this.c = bVar3;
            RecyclerView recyclerView4 = r0.getRecyclerView();
            if (recyclerView4 != null) {
                recyclerView4.addOnScrollListener(new f(this));
            }
        }
        b3().W0(new bz.g(new kv1.a<nt.g>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment.onViewCreated.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final nt.g invoke() {
                ISurgeon iSurgeon15 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon15, "-414383239") ? (nt.g) iSurgeon15.surgeon$dispatch("-414383239", new Object[]{this}) : RcmdTabPageFragment.this.d.l();
            }
        }));
        ISurgeon iSurgeon15 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon15, "830286385")) {
            r0.getAdapterHelper().n(new dy.a(new kv1.a<Float>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Float m432invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "2145679920") ? (Float) iSurgeon16.surgeon$dispatch("2145679920", new Object[]{this}) : Float.valueOf(this.this$0.Y2().Z0());
                }
            }), "skeleton_card");
            r0.getAdapterHelper().n(new com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.b(this, Z2()), "sceondThemeTabs");
            r0.getAdapterHelper().n(new yy.a(this.g, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m434invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m434invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "-637363898")) {
                        iSurgeon16.surgeon$dispatch("-637363898", new Object[]{this});
                    } else {
                        this.this$0.b3().t2();
                        this.this$0.d3();
                    }
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m435invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m435invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "-508281179")) {
                        iSurgeon16.surgeon$dispatch("-508281179", new Object[]{this});
                    } else {
                        this.this$0.b3().i2();
                        this.this$0.d3();
                    }
                }
            }), "nt_rcmd_bottom_compliance_cell");
            wy.a aVar = new wy.a(this.g);
            r0.getAdapterHelper().n(aVar, "rcmdAhe");
            r0.getAdapterHelper().n(aVar, "marketingFloorChoice");
            x0 x0Var = this.g;
            if (x0Var != null) {
                com.aliexpress.android.aesearch.recommend.module.waterfall.b bVar4 = new com.aliexpress.android.aesearch.recommend.module.waterfall.b(x0Var, Y2().j1(), Y2().c1(), g() ? this : null, g() ? b3().B1() : null, new kv1.a<Float>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$delegate$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Float m438invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "1639677911") ? (Float) iSurgeon16.surgeon$dispatch("1639677911", new Object[]{this}) : Float.valueOf(this.this$0.Y2().Z0());
                    }
                });
                c2 = 0;
                c3 = 1;
                com.aliexpress.android.aesearch.common.floor.product.a aVar2 = new com.aliexpress.android.aesearch.common.floor.product.a(new RcmdTabPageFragment$registerDelegate$4(this), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m436invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-250115741")) {
                            iSurgeon16.surgeon$dispatch("-250115741", new Object[]{this});
                        } else {
                            RcmdTabPageFragment.O2(this.this$0);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m436invoke();
                        return kotlin.l.a;
                    }
                }, new q<String, JSONObject, wx.a, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$6
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(3);
                    }

                    public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar3) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-425354241")) {
                            iSurgeon16.surgeon$dispatch("-425354241", new Object[]{this, str, jSONObject, aVar3});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, "extInfo");
                        kotlin.jvm.internal.i.f(aVar3, "floor");
                        this.this$0.b3().n1(str, jSONObject, aVar3, new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$6.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            public final void invoke(@Nullable String str2) {
                                ISurgeon iSurgeon17 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon17, "610357535")) {
                                    iSurgeon17.surgeon$dispatch("610357535", new Object[]{this, str2});
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return kotlin.l.a;
                            }
                        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$6.2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m437invoke() {
                                ISurgeon iSurgeon17 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon17, "-464558092")) {
                                    iSurgeon17.surgeon$dispatch("-464558092", new Object[]{this});
                                }
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m437invoke();
                                return kotlin.l.a;
                            }
                        });
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((String) obj, (JSONObject) obj2, (wx.a) obj3);
                        return kotlin.l.a;
                    }
                }, new p<String, JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$7
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "1141605541")) {
                            iSurgeon16.surgeon$dispatch("1141605541", new Object[]{this, str, jSONObject});
                            return;
                        }
                        kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                        kotlin.jvm.internal.i.f(jSONObject, "imageData");
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("imageData", jSONObject.toJSONString());
                            Nav.d(activity).C(bundle2).z(str);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (JSONObject) obj2);
                        return kotlin.l.a;
                    }
                }, null, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$8
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-793790069")) {
                            iSurgeon16.surgeon$dispatch("-793790069", new Object[]{this, str, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar, "<anonymous parameter 1>");
                        String strC = ne.a.c(r0.getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        this.b3().D1(str, strC);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }
                }, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$9
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "700122380")) {
                            iSurgeon16.surgeon$dispatch("700122380", new Object[]{this, str, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar, "<anonymous parameter 1>");
                        String strC = ne.a.c(r0.getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        this.b3().D1(str, strC);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }
                }, new p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$10
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "805141002")) {
                            iSurgeon16.surgeon$dispatch("805141002", new Object[]{this, str, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(dVar, "<anonymous parameter 1>");
                        String strC = ne.a.c(r0.getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        this.b3().E1(str, strC);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }
                }, new p<JSONObject, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$11
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-2018596038")) {
                            iSurgeon16.surgeon$dispatch("-2018596038", new Object[]{this, jSONObject, str});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, "p4pData");
                        kotlin.jvm.internal.i.f(str, "productId");
                        String strC = ne.a.c(r0.getContext());
                        if (strC == null) {
                            strC = InitSecurityBridge.BLANK_STRING;
                        }
                        this.b3().e2(jSONObject, str, strC);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (String) obj2);
                        return kotlin.l.a;
                    }
                }, new p<String, Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$12
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public final void invoke(@NotNull String str, int i) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-1546818246")) {
                            iSurgeon16.surgeon$dispatch("-1546818246", new Object[]{this, str, Integer.valueOf(i)});
                        } else {
                            kotlin.jvm.internal.i.f(str, "productId");
                            this.this$0.b3().S1(i, str);
                        }
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((String) obj, ((Number) obj2).intValue());
                        return kotlin.l.a;
                    }
                }, new r<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, String, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$13
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @Nullable String str, @NotNull String str2) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-1980801801")) {
                            iSurgeon16.surgeon$dispatch("-1980801801", new Object[]{this, jSONObject, dVar, str, str2});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "vm");
                        kotlin.jvm.internal.i.f(str2, "spmD");
                        RcmdTabPageFragment.M2(this.this$0, r0, jSONObject, dVar, str, str2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2, (String) obj3, (String) obj4);
                        return kotlin.l.a;
                    }
                }, this.c, 16);
                aVar2.t(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-732536363")) {
                            iSurgeon16.surgeon$dispatch("-732536363", new Object[]{this, jSONObject, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "vm");
                        RcmdTabPageFragment.L2(this.this$0, jSONObject, dVar);
                    }
                });
                aVar2.x(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "1248625716")) {
                            iSurgeon16.surgeon$dispatch("1248625716", new Object[]{this, jSONObject, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "vm");
                        vy.b bVar5 = (vy.b) this.this$0.h.b("addcart_overlay");
                        if (bVar5 != null) {
                            bVar5.k(jSONObject, dVar);
                        }
                    }
                });
                aVar2.w(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }

                    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-1065179501")) {
                            iSurgeon16.surgeon$dispatch("-1065179501", new Object[]{this, jSONObject, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "vm");
                        String string3 = jSONObject.getString("productId");
                        if (string3 == null) {
                            string3 = dVar.h1();
                        } else {
                            if (string3.length() <= 0) {
                                string3 = null;
                            }
                            if (string3 == null) {
                                string3 = dVar.h1();
                            }
                        }
                        Integer numValueOf = Integer.valueOf(jSONObject.getIntValue("pageIndex"));
                        Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                        this.this$0.b3().R1(num != null ? num.intValue() : dVar.f1(), string3);
                    }
                });
                aVar2.s(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "915982578")) {
                            iSurgeon16.surgeon$dispatch("915982578", new Object[]{this, jSONObject, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "<anonymous parameter 1>");
                        SortProductModule sortProductModule = (SortProductModule) this.this$0.h.b("sort_product");
                        if (sortProductModule != null) {
                            sortProductModule.p(jSONObject);
                        }
                    }
                });
                aVar2.u(new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$14$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                        return kotlin.l.a;
                    }

                    public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-1397822639")) {
                            iSurgeon16.surgeon$dispatch("-1397822639", new Object[]{this, jSONObject, dVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                        kotlin.jvm.internal.i.f(dVar, "<anonymous parameter 1>");
                        SortProductModule sortProductModule = (SortProductModule) this.this$0.h.b("sort_product");
                        if (sortProductModule != null) {
                            sortProductModule.s(jSONObject);
                        }
                    }
                });
                bVar4.v(aVar2);
                r0.getAdapterHelper().o(com.aliexpress.android.aesearch.common.floor.product.d.class, bVar4);
                r0.getAdapterHelper().n(new tx.a(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerDelegate$15
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m433invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m433invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "520389372")) {
                            iSurgeon16.surgeon$dispatch("520389372", new Object[]{this});
                        } else {
                            this.this$0.b3().d2();
                            this.this$0.b3().H1();
                        }
                    }
                }), "viewMore");
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "122696191")) {
                Object[] objArr = new Object[2];
                objArr[c2] = this;
                objArr[c3] = r0;
                iSurgeon.surgeon$dispatch("122696191", objArr);
            } else {
                kv1.a<ly.a> aVar3 = new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final ly.a invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "-1298346731") ? (ly.a) iSurgeon16.surgeon$dispatch("-1298346731", new Object[]{this}) : new vy.b(this.this$0.b3());
                    }
                };
                ly.c cVar2 = this.h;
                cVar2.f("addcart_overlay", aVar3);
                cVar2.f("jarvis", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final ly.a invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "-1827265770") ? (ly.a) iSurgeon16.surgeon$dispatch("-1827265770", new Object[]{this}) : new zy.a(this.this$0.b3());
                    }
                });
                cVar2.f("sort_product", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final ly.a invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "1938782487") ? (ly.a) iSurgeon16.surgeon$dispatch("1938782487", new Object[]{this}) : new SortProductModule(this.this$0.b3());
                    }
                });
                cVar2.f("rcmd_coupon_refresh", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$4
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final ly.a invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "1409863448") ? (ly.a) iSurgeon16.surgeon$dispatch("1409863448", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.poprefresh.a(this.this$0.b3(), this.this$0.Y2(), this.this$0.Z2());
                    }
                });
                cVar2.f("rcmd_marketing_floor", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$5
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final ly.a invoke() {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon16, "880944409") ? (ly.a) iSurgeon16.surgeon$dispatch("880944409", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.marketingfloor.b();
                    }
                });
                cVar2.c(new ly.b(this, r0.getRecyclerView(), r0, this.g));
                bVar = (com.aliexpress.android.aesearch.recommend.module.marketingfloor.b) cVar2.b("rcmd_marketing_floor");
                if (bVar != null) {
                    x viewLifecycleOwner = getViewLifecycleOwner();
                    kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
                    androidx.lifecycle.y.a(viewLifecycleOwner).b(new RcmdTabPageFragment$registerModules$6(this, bVar, null));
                }
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1810368490")) {
                Object[] objArr2 = new Object[1];
                objArr2[c2] = this;
                iSurgeon2.surgeon$dispatch("-1810368490", objArr2);
            } else if (g()) {
                if (Y2().h1()) {
                    pairP0 = Y2().P0();
                    if (pairP0 == null && !((List) pairP0.getFirst()).isEmpty()) {
                        List list = (List) pairP0.component1();
                        b3().B1().e((Map) pairP0.component2());
                        ky.b bVar5 = ky.b.a;
                        if (bVar5.b()) {
                            StringBuilder sb = new StringBuilder();
                            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "snapshot index from preload: size=", sb);
                            sbA.append(b3().B1().c());
                            sb.append(sbA.toString());
                            System.out.println((Object) sb.toString());
                        }
                        List[] listArr = new List[1];
                        listArr[c2] = y.i0(list);
                        cVar.D(kotlin.collections.r.i(listArr));
                        if (bVar5.b()) {
                            StringBuilder sb2 = new StringBuilder();
                            StringBuilder sbA2 = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "snapshot first frame (preloaded): ", sb2);
                            sbA2.append(list.size());
                            sbA2.append(" items");
                            sb2.append(sbA2.toString());
                            System.out.println((Object) sb2.toString());
                        }
                    } else if (ky.b.a.b()) {
                        System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPage", ": snapshot preloaded but empty, skip"));
                    }
                } else {
                    try {
                        fVarK = cVar.k();
                        if (fVarK == null) {
                            map = new HashMap();
                            arrayList = new ArrayList();
                            it = fVarK.b().iterator();
                            while (it.hasNext()) {
                                data = it.next().getData();
                                if (data != null && kotlin.jvm.internal.i.a(data.getBoolean("isAHESP"), Boolean.TRUE) && (string = data.getString("productId")) != null && string.length() != 0) {
                                    map.put(string, data);
                                    com.aliexpress.android.aesearch.common.floor.product.d dVar = new com.aliexpress.android.aesearch.common.floor.product.d();
                                    dVar.v1(string);
                                    string2 = data.getString("tItemType");
                                    if (string2 == null) {
                                        string2 = InitSecurityBridge.BLANK_STRING;
                                    }
                                    dVar.setTItemType(string2);
                                    arrayList.add(dVar);
                                }
                            }
                            b3().B1().e(map);
                            bVar2 = ky.b.a;
                            if (bVar2.b()) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(ky.b.a("RcmdTabPage"));
                                sb3.append(": ");
                                sb3.append("snapshot index populated: size=" + b3().B1().c());
                                System.out.println((Object) sb3.toString());
                            }
                            if (!arrayList.isEmpty()) {
                                List[] listArr2 = new List[1];
                                listArr2[c2] = y.i0(arrayList);
                                cVar.D(kotlin.collections.r.i(listArr2));
                                if (bVar2.b()) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(ky.b.a("RcmdTabPage"));
                                    sb4.append(": ");
                                    sb4.append("snapshot first frame: " + arrayList.size() + " items");
                                    System.out.println((Object) sb4.toString());
                                }
                            }
                        }
                    } catch (Exception e) {
                        if (ky.b.a.b()) {
                            StringBuilder sb5 = new StringBuilder();
                            System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "snapshot loadSPData failed: ", sb5), sb5));
                        }
                    }
                }
            }
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1158287594")) {
                Object[] objArr3 = new Object[1];
                objArr3[c2] = this;
                iSurgeon3.surgeon$dispatch("1158287594", objArr3);
            } else if (b3().G1()) {
                g1 g1Var = new g1(Y2().n1(), Y2().Y0(), new RcmdTabPageFragment$observeSharedPage$1(this, null));
                RcmdTabPageFragment$observeSharedPage$2 rcmdTabPageFragment$observeSharedPage$2 = new p<JSONObject, JSONObject, Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeSharedPage$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @NotNull
                    public final Boolean invoke(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-393734053")) {
                            return (Boolean) iSurgeon16.surgeon$dispatch("-393734053", new Object[]{this, jSONObject, jSONObject2});
                        }
                        return Boolean.valueOf(jSONObject == jSONObject2);
                    }
                };
                l lVar = FlowKt__DistinctKt.a;
                kotlin.jvm.internal.i.d(rcmdTabPageFragment$observeSharedPage$2, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
                kotlin.jvm.internal.p.e(2, rcmdTabPageFragment$observeSharedPage$2);
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r2 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new DistinctFlowImpl(g1Var, lVar, rcmdTabPageFragment$observeSharedPage$2), new RcmdTabPageFragment$observeSharedPage$3(this, null));
                x viewLifecycleOwner2 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r2, androidx.lifecycle.y.a(viewLifecycleOwner2));
            }
            iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "321126410")) {
                Object[] objArr4 = new Object[1];
                objArr4[c2] = this;
                iSurgeon4.surgeon$dispatch("321126410", objArr4);
            } else {
                iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-605526521")) {
                    Object[] objArr5 = new Object[1];
                    objArr5[c2] = this;
                    zM = ((Boolean) iSurgeon5.surgeon$dispatch("-605526521", objArr5)).booleanValue();
                } else {
                    zM = t.m(tg0.e.q().g(), "KR", true);
                }
                if (zM) {
                    final w1<JSONObject> w1VarW0 = Y2().W0();
                    FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r3 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new kotlinx.coroutines.flow.c<JSONObject>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2, reason: invalid class name */
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2,2:223\n*E\n"})
                        public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.d {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            public final /* synthetic */ kotlinx.coroutines.flow.d a;

                            /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                            @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2", f = "RcmdTabPageFragment.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                                Object L$0;
                                Object L$1;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(kotlin.coroutines.e eVar) {
                                    super(eVar);
                                }

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) {
                                    ISurgeon iSurgeon = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon, "-567834853")) {
                                        return iSurgeon.surgeon$dispatch("-567834853", new Object[]{this, obj});
                                    }
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(kotlinx.coroutines.flow.d dVar) {
                                this.a = dVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                            @Nullable
                            public final Object emit(Object obj, @NotNull kotlin.coroutines.e eVar) {
                                AnonymousClass1 anonymousClass1;
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-822789953")) {
                                    return iSurgeon.surgeon$dispatch("-822789953", new Object[]{this, obj, eVar});
                                }
                                if (eVar instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) eVar;
                                    int i = anonymousClass1.label;
                                    if ((i & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label = i - Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(eVar);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(eVar);
                                }
                                Object obj2 = anonymousClass1.result;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    kotlin.g.b(obj2);
                                    if (((JSONObject) obj) != null) {
                                        anonymousClass1.label = 1;
                                        if (this.a.emit(obj, anonymousClass1) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    }
                                } else {
                                    if (i2 != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    kotlin.g.b(obj2);
                                }
                                return kotlin.l.a;
                            }
                        }

                        @Nullable
                        public final Object d(@NotNull kotlinx.coroutines.flow.d dVar2, @NotNull kotlin.coroutines.e eVar) {
                            ISurgeon iSurgeon16 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon16, "-343327629")) {
                                return iSurgeon16.surgeon$dispatch("-343327629", new Object[]{this, dVar2, eVar});
                            }
                            Object objD = w1VarW0.d(new AnonymousClass2(dVar2), eVar);
                            return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
                        }
                    }, new RcmdTabPageFragment$observeComplianceFields$2(this, null));
                    x viewLifecycleOwner3 = getViewLifecycleOwner();
                    kotlin.jvm.internal.i.e(viewLifecycleOwner3, "viewLifecycleOwner");
                    kotlinx.coroutines.flow.e.d(r3, androidx.lifecycle.y.a(viewLifecycleOwner3));
                }
            }
            iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1095473630")) {
                Object[] objArr6 = new Object[1];
                objArr6[c2] = this;
                iSurgeon6.surgeon$dispatch("-1095473630", objArr6);
            } else {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r4 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b3().r1(), new RcmdTabPageFragment$observeDataChanged$1(this, null));
                x viewLifecycleOwner4 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner4, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r4, androidx.lifecycle.y.a(viewLifecycleOwner4));
            }
            iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1049640086")) {
                Object[] objArr7 = new Object[1];
                objArr7[c2] = this;
                iSurgeon7.surgeon$dispatch("1049640086", objArr7);
            } else {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r5 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b3().v1(), new RcmdTabPageFragment$observeLoadMoreState$1(this, null));
                x viewLifecycleOwner5 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner5, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r5, androidx.lifecycle.y.a(viewLifecycleOwner5));
            }
            iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-1489007888")) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = this;
                iSurgeon8.surgeon$dispatch("-1489007888", objArr8);
            } else if (!b3().G1()) {
                final p1<com.aliexpress.android.aesearch.recommend.page.c> p1VarO1 = Y2().o1();
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r6 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new kotlinx.coroutines.flow.c<com.aliexpress.android.aesearch.recommend.page.c>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2, reason: invalid class name */
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2,2:223\n*E\n"})
                    public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.d {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public final /* synthetic */ kotlinx.coroutines.flow.d a;
                        public final /* synthetic */ RcmdTabPageFragment b;

                        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                        @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2", f = "RcmdTabPageFragment.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(kotlin.coroutines.e eVar) {
                                super(eVar);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "1407408587")) {
                                    return iSurgeon.surgeon$dispatch("1407408587", new Object[]{this, obj});
                                }
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.d dVar, RcmdTabPageFragment rcmdTabPageFragment) {
                            this.a = dVar;
                            this.b = rcmdTabPageFragment;
                        }

                        /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull kotlin.coroutines.e eVar) {
                            AnonymousClass1 anonymousClass1;
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-81726449")) {
                                return iSurgeon.surgeon$dispatch("-81726449", new Object[]{this, obj, eVar});
                            }
                            if (eVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) eVar;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(eVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(eVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                kotlin.g.b(obj2);
                                if (((com.aliexpress.android.aesearch.recommend.page.c) obj).c() == this.b.Z2()) {
                                    anonymousClass1.label = 1;
                                    if (this.a.emit(obj, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.g.b(obj2);
                            }
                            return kotlin.l.a;
                        }
                    }

                    @Nullable
                    public final Object d(@NotNull kotlinx.coroutines.flow.d dVar2, @NotNull kotlin.coroutines.e eVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "1072077763")) {
                            return iSurgeon16.surgeon$dispatch("1072077763", new Object[]{this, dVar2, eVar});
                        }
                        Object objD = p1VarO1.d(new AnonymousClass2(dVar2, this), eVar);
                        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
                    }
                }, new RcmdTabPageFragment$observeWaterfallData$2(this, null));
                x viewLifecycleOwner6 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner6, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r6, androidx.lifecycle.y.a(viewLifecycleOwner6));
            }
            iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-44760226")) {
                Object[] objArr9 = new Object[1];
                objArr9[c2] = this;
                iSurgeon9.surgeon$dispatch("-44760226", objArr9);
            } else if (b3().G1()) {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r7 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().e1(), new RcmdTabPageFragment$observeSaveSnapshotRequest$1(this, null));
                x viewLifecycleOwner7 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner7, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r7, androidx.lifecycle.y.a(viewLifecycleOwner7));
            }
            iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-631054765")) {
                Object[] objArr10 = new Object[1];
                objArr10[c2] = this;
                iSurgeon10.surgeon$dispatch("-631054765", objArr10);
            } else if (b3().G1()) {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r8 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().X0(), new RcmdTabPageFragment$observeFallbackRefresh$1(this, null));
                x viewLifecycleOwner8 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner8, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r8, androidx.lifecycle.y.a(viewLifecycleOwner8));
            }
            iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "318526747")) {
                Object[] objArr11 = new Object[1];
                objArr11[c2] = this;
                iSurgeon11.surgeon$dispatch("318526747", objArr11);
            } else if (!b3().G1()) {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r9 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().i1(), new RcmdTabPageFragment$observeSoftRefresh$1(this, null));
                x viewLifecycleOwner9 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner9, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r9, androidx.lifecycle.y.a(viewLifecycleOwner9));
            }
            iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "-2015942097")) {
                Object[] objArr12 = new Object[1];
                objArr12[c2] = this;
                iSurgeon12.surgeon$dispatch("-2015942097", objArr12);
            } else {
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r11 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().d1(), new RcmdTabPageFragment$observePagerVisible$1(this, null));
                x viewLifecycleOwner10 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner10, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r11, androidx.lifecycle.y.a(viewLifecycleOwner10));
            }
        }
        iSurgeon15.surgeon$dispatch("830286385", new Object[]{this, r0});
        c2 = 0;
        c3 = 1;
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122696191")) {
            Object[] objArr13 = new Object[2];
            objArr13[c2] = this;
            objArr13[c3] = r0;
            iSurgeon.surgeon$dispatch("122696191", objArr13);
        } else {
            kv1.a<ly.a> aVar4 = new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final ly.a invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "-1298346731") ? (ly.a) iSurgeon16.surgeon$dispatch("-1298346731", new Object[]{this}) : new vy.b(this.this$0.b3());
                }
            };
            ly.c cVar3 = this.h;
            cVar3.f("addcart_overlay", aVar4);
            cVar3.f("jarvis", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final ly.a invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "-1827265770") ? (ly.a) iSurgeon16.surgeon$dispatch("-1827265770", new Object[]{this}) : new zy.a(this.this$0.b3());
                }
            });
            cVar3.f("sort_product", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final ly.a invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "1938782487") ? (ly.a) iSurgeon16.surgeon$dispatch("1938782487", new Object[]{this}) : new SortProductModule(this.this$0.b3());
                }
            });
            cVar3.f("rcmd_coupon_refresh", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final ly.a invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "1409863448") ? (ly.a) iSurgeon16.surgeon$dispatch("1409863448", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.poprefresh.a(this.this$0.b3(), this.this$0.Y2(), this.this$0.Z2());
                }
            });
            cVar3.f("rcmd_marketing_floor", new kv1.a<ly.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$registerModules$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final ly.a invoke() {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon16, "880944409") ? (ly.a) iSurgeon16.surgeon$dispatch("880944409", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.marketingfloor.b();
                }
            });
            cVar3.c(new ly.b(this, r0.getRecyclerView(), r0, this.g));
            bVar = (com.aliexpress.android.aesearch.recommend.module.marketingfloor.b) cVar3.b("rcmd_marketing_floor");
            if (bVar != null) {
                x viewLifecycleOwner11 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner11, "viewLifecycleOwner");
                androidx.lifecycle.y.a(viewLifecycleOwner11).b(new RcmdTabPageFragment$registerModules$6(this, bVar, null));
            }
        }
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1810368490")) {
            Object[] objArr14 = new Object[1];
            objArr14[c2] = this;
            iSurgeon2.surgeon$dispatch("-1810368490", objArr14);
        } else if (g()) {
            if (Y2().h1()) {
                pairP0 = Y2().P0();
                if (pairP0 == null) {
                    if (ky.b.a.b()) {
                        System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPage", ": snapshot preloaded but empty, skip"));
                    }
                } else if (ky.b.a.b()) {
                    System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPage", ": snapshot preloaded but empty, skip"));
                }
            } else {
                fVarK = cVar.k();
                if (fVarK == null) {
                    map = new HashMap();
                    arrayList = new ArrayList();
                    it = fVarK.b().iterator();
                    while (it.hasNext()) {
                        data = it.next().getData();
                        if (data != null) {
                            map.put(string, data);
                            com.aliexpress.android.aesearch.common.floor.product.d dVar2 = new com.aliexpress.android.aesearch.common.floor.product.d();
                            dVar2.v1(string);
                            string2 = data.getString("tItemType");
                            if (string2 == null) {
                                string2 = InitSecurityBridge.BLANK_STRING;
                            }
                            dVar2.setTItemType(string2);
                            arrayList.add(dVar2);
                        }
                    }
                    b3().B1().e(map);
                    bVar2 = ky.b.a;
                    if (bVar2.b()) {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(ky.b.a("RcmdTabPage"));
                        sb6.append(": ");
                        sb6.append("snapshot index populated: size=" + b3().B1().c());
                        System.out.println((Object) sb6.toString());
                    }
                    if (!arrayList.isEmpty()) {
                        List[] listArr3 = new List[1];
                        listArr3[c2] = y.i0(arrayList);
                        cVar.D(kotlin.collections.r.i(listArr3));
                        if (bVar2.b()) {
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(ky.b.a("RcmdTabPage"));
                            sb7.append(": ");
                            sb7.append("snapshot first frame: " + arrayList.size() + " items");
                            System.out.println((Object) sb7.toString());
                        }
                    }
                }
            }
        }
        iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1158287594")) {
            Object[] objArr15 = new Object[1];
            objArr15[c2] = this;
            iSurgeon3.surgeon$dispatch("1158287594", objArr15);
        } else if (b3().G1()) {
            g1 g1Var2 = new g1(Y2().n1(), Y2().Y0(), new RcmdTabPageFragment$observeSharedPage$1(this, null));
            RcmdTabPageFragment$observeSharedPage$2 rcmdTabPageFragment$observeSharedPage$3 = new p<JSONObject, JSONObject, Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeSharedPage$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final Boolean invoke(@Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "-393734053")) {
                        return (Boolean) iSurgeon16.surgeon$dispatch("-393734053", new Object[]{this, jSONObject, jSONObject2});
                    }
                    return Boolean.valueOf(jSONObject == jSONObject2);
                }
            };
            l lVar2 = FlowKt__DistinctKt.a;
            kotlin.jvm.internal.i.d(rcmdTabPageFragment$observeSharedPage$3, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
            kotlin.jvm.internal.p.e(2, rcmdTabPageFragment$observeSharedPage$3);
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r12 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new DistinctFlowImpl(g1Var2, lVar2, rcmdTabPageFragment$observeSharedPage$3), new RcmdTabPageFragment$observeSharedPage$3(this, null));
            x viewLifecycleOwner12 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner12, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r12, androidx.lifecycle.y.a(viewLifecycleOwner12));
        }
        iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "321126410")) {
            Object[] objArr16 = new Object[1];
            objArr16[c2] = this;
            iSurgeon4.surgeon$dispatch("321126410", objArr16);
        } else {
            iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-605526521")) {
                Object[] objArr17 = new Object[1];
                objArr17[c2] = this;
                zM = ((Boolean) iSurgeon5.surgeon$dispatch("-605526521", objArr17)).booleanValue();
            } else {
                zM = t.m(tg0.e.q().g(), "KR", true);
            }
            if (zM) {
                final w1 w1VarW1 = Y2().W0();
                FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r13 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new kotlinx.coroutines.flow.c<JSONObject>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2, reason: invalid class name */
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2,2:223\n*E\n"})
                    public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.d {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        public final /* synthetic */ kotlinx.coroutines.flow.d a;

                        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                        @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeComplianceFields$$inlined$filter$1$2", f = "RcmdTabPageFragment.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(kotlin.coroutines.e eVar) {
                                super(eVar);
                            }

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                ISurgeon iSurgeon = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon, "-567834853")) {
                                    return iSurgeon.surgeon$dispatch("-567834853", new Object[]{this, obj});
                                }
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(kotlinx.coroutines.flow.d dVar) {
                            this.a = dVar;
                        }

                        /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull kotlin.coroutines.e eVar) {
                            AnonymousClass1 anonymousClass1;
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "-822789953")) {
                                return iSurgeon.surgeon$dispatch("-822789953", new Object[]{this, obj, eVar});
                            }
                            if (eVar instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) eVar;
                                int i = anonymousClass1.label;
                                if ((i & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(eVar);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1(eVar);
                            }
                            Object obj2 = anonymousClass1.result;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i2 = anonymousClass1.label;
                            if (i2 == 0) {
                                kotlin.g.b(obj2);
                                if (((JSONObject) obj) != null) {
                                    anonymousClass1.label = 1;
                                    if (this.a.emit(obj, anonymousClass1) == coroutineSingletons) {
                                        return coroutineSingletons;
                                    }
                                }
                            } else {
                                if (i2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.g.b(obj2);
                            }
                            return kotlin.l.a;
                        }
                    }

                    @Nullable
                    public final Object d(@NotNull kotlinx.coroutines.flow.d dVar3, @NotNull kotlin.coroutines.e eVar) {
                        ISurgeon iSurgeon16 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon16, "-343327629")) {
                            return iSurgeon16.surgeon$dispatch("-343327629", new Object[]{this, dVar3, eVar});
                        }
                        Object objD = w1VarW1.d(new AnonymousClass2(dVar3), eVar);
                        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
                    }
                }, new RcmdTabPageFragment$observeComplianceFields$2(this, null));
                x viewLifecycleOwner13 = getViewLifecycleOwner();
                kotlin.jvm.internal.i.e(viewLifecycleOwner13, "viewLifecycleOwner");
                kotlinx.coroutines.flow.e.d(r13, androidx.lifecycle.y.a(viewLifecycleOwner13));
            }
        }
        iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1095473630")) {
            Object[] objArr18 = new Object[1];
            objArr18[c2] = this;
            iSurgeon6.surgeon$dispatch("-1095473630", objArr18);
        } else {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r14 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b3().r1(), new RcmdTabPageFragment$observeDataChanged$1(this, null));
            x viewLifecycleOwner14 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner14, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r14, androidx.lifecycle.y.a(viewLifecycleOwner14));
        }
        iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1049640086")) {
            Object[] objArr19 = new Object[1];
            objArr19[c2] = this;
            iSurgeon7.surgeon$dispatch("1049640086", objArr19);
        } else {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r15 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(b3().v1(), new RcmdTabPageFragment$observeLoadMoreState$1(this, null));
            x viewLifecycleOwner15 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner15, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r15, androidx.lifecycle.y.a(viewLifecycleOwner15));
        }
        iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1489007888")) {
            Object[] objArr20 = new Object[1];
            objArr20[c2] = this;
            iSurgeon8.surgeon$dispatch("-1489007888", objArr20);
        } else if (!b3().G1()) {
            final p1 p1VarO2 = Y2().o1();
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r16 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new kotlinx.coroutines.flow.c<com.aliexpress.android.aesearch.recommend.page.c>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2, reason: invalid class name */
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2,2:223\n*E\n"})
                public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.d {
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;
                    public final /* synthetic */ kotlinx.coroutines.flow.d a;
                    public final /* synthetic */ RcmdTabPageFragment b;

                    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$$inlined$filter$1$2", f = "RcmdTabPageFragment.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(kotlin.coroutines.e eVar) {
                            super(eVar);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            ISurgeon iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1407408587")) {
                                return iSurgeon.surgeon$dispatch("1407408587", new Object[]{this, obj});
                            }
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(kotlinx.coroutines.flow.d dVar, RcmdTabPageFragment rcmdTabPageFragment) {
                        this.a = dVar;
                        this.b = rcmdTabPageFragment;
                    }

                    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                    @Nullable
                    public final Object emit(Object obj, @NotNull kotlin.coroutines.e eVar) {
                        AnonymousClass1 anonymousClass1;
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "-81726449")) {
                            return iSurgeon.surgeon$dispatch("-81726449", new Object[]{this, obj, eVar});
                        }
                        if (eVar instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) eVar;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(eVar);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(eVar);
                        }
                        Object obj2 = anonymousClass1.result;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            kotlin.g.b(obj2);
                            if (((com.aliexpress.android.aesearch.recommend.page.c) obj).c() == this.b.Z2()) {
                                anonymousClass1.label = 1;
                                if (this.a.emit(obj, anonymousClass1) == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.g.b(obj2);
                        }
                        return kotlin.l.a;
                    }
                }

                @Nullable
                public final Object d(@NotNull kotlinx.coroutines.flow.d dVar3, @NotNull kotlin.coroutines.e eVar) {
                    ISurgeon iSurgeon16 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon16, "1072077763")) {
                        return iSurgeon16.surgeon$dispatch("1072077763", new Object[]{this, dVar3, eVar});
                    }
                    Object objD = p1VarO2.d(new AnonymousClass2(dVar3, this), eVar);
                    return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : kotlin.l.a;
                }
            }, new RcmdTabPageFragment$observeWaterfallData$2(this, null));
            x viewLifecycleOwner16 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner16, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r16, androidx.lifecycle.y.a(viewLifecycleOwner16));
        }
        iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-44760226")) {
            Object[] objArr21 = new Object[1];
            objArr21[c2] = this;
            iSurgeon9.surgeon$dispatch("-44760226", objArr21);
        } else if (b3().G1()) {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r17 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().e1(), new RcmdTabPageFragment$observeSaveSnapshotRequest$1(this, null));
            x viewLifecycleOwner17 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner17, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r17, androidx.lifecycle.y.a(viewLifecycleOwner17));
        }
        iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-631054765")) {
            Object[] objArr110 = new Object[1];
            objArr110[c2] = this;
            iSurgeon10.surgeon$dispatch("-631054765", objArr110);
        } else if (b3().G1()) {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r18 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().X0(), new RcmdTabPageFragment$observeFallbackRefresh$1(this, null));
            x viewLifecycleOwner18 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner18, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r18, androidx.lifecycle.y.a(viewLifecycleOwner18));
        }
        iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "318526747")) {
            Object[] objArr111 = new Object[1];
            objArr111[c2] = this;
            iSurgeon11.surgeon$dispatch("318526747", objArr111);
        } else if (!b3().G1()) {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r19 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().i1(), new RcmdTabPageFragment$observeSoftRefresh$1(this, null));
            x viewLifecycleOwner19 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner19, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r19, androidx.lifecycle.y.a(viewLifecycleOwner19));
        }
        iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "-2015942097")) {
            Object[] objArr112 = new Object[1];
            objArr112[c2] = this;
            iSurgeon12.surgeon$dispatch("-2015942097", objArr112);
        } else {
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r110 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(Y2().d1(), new RcmdTabPageFragment$observePagerVisible$1(this, null));
            x viewLifecycleOwner110 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner110, "viewLifecycleOwner");
            kotlinx.coroutines.flow.e.d(r110, androidx.lifecycle.y.a(viewLifecycleOwner110));
        }
    }
}
