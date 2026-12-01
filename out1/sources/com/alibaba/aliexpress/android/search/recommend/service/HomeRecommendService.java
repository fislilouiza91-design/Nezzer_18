package com.alibaba.aliexpress.android.search.recommend.service;

import android.content.Context;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.i;
import com.alibaba.aliexpress.android.search.core.loadmore.viewmore.SearchViewMoreDelegate;
import com.alibaba.aliexpress.android.search.core.skeleton.SearchSkeletonDelegate;
import com.alibaba.aliexpress.android.search.recommend.RcmdController;
import com.alibaba.aliexpress.android.search.recommend.constant.RcmdResultState;
import com.alibaba.aliexpress.android.search.recommend.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.vm.n;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.e;
import kotlin.f;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kv1.p;
import kv1.q;
import nt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nHomeRecommendService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeRecommendService.kt\ncom/alibaba/aliexpress/android/search/recommend/service/HomeRecommendService\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,153:1\n23#2,5:154\n23#2,5:159\n*S KotlinDebug\n*F\n+ 1 HomeRecommendService.kt\ncom/alibaba/aliexpress/android/search/recommend/service/HomeRecommendService\n*L\n117#1:154,5\n133#1:159,5\n*E\n"})
public final class HomeRecommendService implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f7517a = f.b(new kv1.a<RcmdController>() { // from class: com.alibaba.aliexpress.android.search.recommend.service.HomeRecommendService$controller$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RcmdController m152invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "659498008") ? (RcmdController) iSurgeon.surgeon$dispatch("659498008", new Object[]{this}) : new RcmdController();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f7518b;

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053385468")) {
            iSurgeon.surgeon$dispatch("2053385468", new Object[]{this});
        } else {
            e().a();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void b(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62285796")) {
            iSurgeon.surgeon$dispatch("-62285796", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            b.a.e(this, z10);
        }
    }

    public final void c(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507180256")) {
            iSurgeon.surgeon$dispatch("-507180256", new Object[]{this, str, str2});
        } else {
            e().g(str, str2);
        }
    }

    public final void d(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1384515146")) {
            iSurgeon.surgeon$dispatch("1384515146", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            e().h(z10);
        }
    }

    public final d e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1329501693") ? (d) iSurgeon.surgeon$dispatch("-1329501693", new Object[]{this}) : (d) this.f7517a.getValue();
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void f(@NotNull u9.c<ia.d> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1420895480")) {
            iSurgeon.surgeon$dispatch("-1420895480", new Object[]{this, cVar});
        } else {
            e().f(cVar);
        }
    }

    @Nullable
    public final <T extends n> HashMap<Class<? extends n>, com.aliexpress.anc.adapter.multitype.c<T, ?>> g(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1628905471")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1628905471", new Object[]{this, context});
        }
        if (context == null) {
            return null;
        }
        try {
            HashMap<Class<? extends n>, com.aliexpress.anc.adapter.multitype.c<T, ?>> map = new HashMap<>();
            if (!za.b.f17439a.b()) {
                map.put(r8.c.class, new r8.b(context, this.f7518b));
            }
            map.put(ua.d.class, new ua.c());
            map.put(com.alibaba.aliexpress.android.search.core.header.ahe.d.class, new com.alibaba.aliexpress.android.search.core.header.ahe.b());
            map.put(SearchSkeletonDelegate.a.class, new SearchSkeletonDelegate());
            map.put(q8.b.class, new q8.a(context));
            map.put(com.alibaba.aliexpress.android.search.core.compliance.d.class, new com.alibaba.aliexpress.android.search.core.compliance.a());
            map.put(SearchViewMoreDelegate.a.class, new SearchViewMoreDelegate());
            return map;
        } catch (Exception unused) {
            tb.a.f16105a.a();
            return null;
        }
    }

    @Nullable
    public final <T extends n> ArrayList<com.aliexpress.anc.adapter.multitype.c<T, ?>> h(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507294430")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1507294430", new Object[]{this, context});
        }
        if (context == null) {
            return null;
        }
        try {
            ArrayList<com.aliexpress.anc.adapter.multitype.c<T, ?>> arrayList = new ArrayList<>();
            if (za.b.f17439a.b()) {
                arrayList.add(new r8.b(context, this.f7518b));
            }
            return arrayList;
        } catch (Exception unused) {
            tb.a.f16105a.a();
            return null;
        }
    }

    @Nullable
    public final i i(@Nullable Context context, @Nullable ke.f fVar, @Nullable lb.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967117238")) {
            return (i) iSurgeon.surgeon$dispatch("1967117238", new Object[]{this, context, "appJustForYouNew", fVar, Boolean.TRUE, aVar});
        }
        na.a.f14878a.a();
        this.f7518b = aVar != null ? aVar.g() : null;
        return e().k(context, (KRHomeFragmentV5) fVar, aVar);
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-283750111") ? ((Boolean) iSurgeon.surgeon$dispatch("-283750111", new Object[]{this})).booleanValue() : e().n();
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010696")) {
            iSurgeon.surgeon$dispatch("-2010696", new Object[]{this});
        } else {
            e().e();
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1630392250")) {
            iSurgeon.surgeon$dispatch("1630392250", new Object[]{this});
        } else {
            e().o();
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373593345")) {
            iSurgeon.surgeon$dispatch("-1373593345", new Object[]{this});
        } else {
            e().i();
        }
    }

    public final void n(@NotNull p<? super RcmdResultState, ? super List<? extends List<? extends n>>, l> pVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818321174")) {
            iSurgeon.surgeon$dispatch("1818321174", new Object[]{this, pVar});
        } else {
            e().j(pVar);
        }
    }

    public final void o(@NotNull q<? super RcmdResultState, ? super List<? extends List<? extends n>>, ? super Boolean, l> qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1106020355")) {
            iSurgeon.surgeon$dispatch("-1106020355", new Object[]{this, qVar});
        } else {
            e().m(qVar);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void onDisplayPosChanged(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1518430960")) {
            iSurgeon.surgeon$dispatch("1518430960", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            b.a.d(this, i10, i11);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1026995642")) {
            iSurgeon.surgeon$dispatch("-1026995642", new Object[]{this});
        } else {
            b.a.f(this);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void q(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782220354")) {
            iSurgeon.surgeon$dispatch("1782220354", new Object[]{this, str, str2});
        } else {
            b.a.a(this, str, str2);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    public final void r(@Nullable String str, @Nullable ANCContainerView aNCContainerView, @Nullable Lifecycle lifecycle, @Nullable pt.b bVar, @Nullable AEBasicFragment aEBasicFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283115197")) {
            iSurgeon.surgeon$dispatch("283115197", new Object[]{this, str, aNCContainerView, lifecycle, bVar, aEBasicFragment, Boolean.TRUE});
        } else {
            b.a.b(this, str, aNCContainerView, lifecycle, bVar, (AIProductDetailFragment) aEBasicFragment);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.recommend.service.b
    @Nullable
    public final ANCContainerView s(@Nullable AEBasicActivity aEBasicActivity, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-848495684") ? (ANCContainerView) iSurgeon.surgeon$dispatch("-848495684", new Object[]{this, "appShoppingCartRecommend", aEBasicActivity, Boolean.TRUE}) : b.a.c(this, aEBasicActivity);
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233337993")) {
            iSurgeon.surgeon$dispatch("233337993", new Object[]{this, Boolean.TRUE});
        } else {
            e().l();
        }
    }
}
