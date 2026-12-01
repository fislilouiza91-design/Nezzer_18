package com.aliexpress.android.aesearch.recommend.page;

import aa0.z0;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.credentials.d1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabViewModel;
import com.aliexpress.android.aesearch.recommend.module.tabbar.g;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.photopicker.m;
import com.aliexpress.framework.base.AEBasicFragment;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.ut.mini.UTAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.j;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.coroutines.h;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kv1.p;
import lz.e;
import lz.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/RecommendCoordinator;", "Landroidx/lifecycle/i;", "Llz/e;", "a", "b", "c", "d", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RecommendCoordinator implements i, e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicFragment a;

    @NotNull
    public final String b;

    @NotNull
    public final f c;

    @NotNull
    public final e0 d;

    @NotNull
    public final a e;

    @NotNull
    public final Lifecycle f;

    @NotNull
    public final SearchEventBus g;

    @Nullable
    public com.aliexpress.android.aesearch.recommend.page.b h;

    @NotNull
    public final ArrayList i;

    @NotNull
    public final x0 j;
    public boolean k;

    @Nullable
    public JSONObject l;

    @Nullable
    public c m;

    @NotNull
    public final g n;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkz/c;", "it", "Lkotlin/l;", "<anonymous>", "(Lkz/c;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$4", f = "RecommendCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass4 extends SuspendLambda implements p<kz.c, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(kotlin.coroutines.e<? super AnonymousClass4> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "591650703")) {
                return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("591650703", new Object[]{this, obj, eVar});
            }
            AnonymousClass4 anonymousClass4 = RecommendCoordinator.this.new AnonymousClass4(eVar);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-856990921")) {
                return iSurgeon.surgeon$dispatch("-856990921", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            RecommendCoordinator.this.c.b(((kz.c) this.L$0).a());
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull kz.c cVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "768168648") ? iSurgeon.surgeon$dispatch("768168648", new Object[]{this, cVar, eVar}) : create(cVar, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/a;", "it", "Lkotlin/l;", "<anonymous>", "(Lcom/aliexpress/android/aesearch/recommend/page/a;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$5", f = "RecommendCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass5 extends SuspendLambda implements p<com.aliexpress.android.aesearch.recommend.page.a, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass5(kotlin.coroutines.e<? super AnonymousClass5> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "149896208")) {
                return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("149896208", new Object[]{this, obj, eVar});
            }
            AnonymousClass5 anonymousClass5 = RecommendCoordinator.this.new AnonymousClass5(eVar);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Nullable
        public final Object invoke(@NotNull com.aliexpress.android.aesearch.recommend.page.a aVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1896898055") ? iSurgeon.surgeon$dispatch("-1896898055", new Object[]{this, aVar, eVar}) : create(aVar, eVar).invokeSuspend(l.a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-418981418")) {
                return iSurgeon.surgeon$dispatch("-418981418", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            com.aliexpress.android.aesearch.recommend.page.a aVar = (com.aliexpress.android.aesearch.recommend.page.a) this.L$0;
            RecommendCoordinator.this.c.a(aVar.b(), aVar.a());
            return l.a;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/a;", "it", "Lkotlin/l;", "<anonymous>", "(Lcom/aliexpress/android/aesearch/recommend/page/a;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$6", f = "RecommendCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class AnonymousClass6 extends SuspendLambda implements p<com.aliexpress.android.aesearch.recommend.page.a, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass6(kotlin.coroutines.e<? super AnonymousClass6> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-291858287")) {
                return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-291858287", new Object[]{this, obj, eVar});
            }
            AnonymousClass6 anonymousClass6 = RecommendCoordinator.this.new AnonymousClass6(eVar);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Nullable
        public final Object invoke(@NotNull com.aliexpress.android.aesearch.recommend.page.a aVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2111727208") ? iSurgeon.surgeon$dispatch("-2111727208", new Object[]{this, aVar, eVar}) : create(aVar, eVar).invokeSuspend(l.a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "19028085")) {
                return iSurgeon.surgeon$dispatch("19028085", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            com.aliexpress.android.aesearch.recommend.page.a aVar = (com.aliexpress.android.aesearch.recommend.page.a) this.L$0;
            RecommendCoordinator.this.c.c(aVar.b(), aVar.a());
            return l.a;
        }
    }

    public interface a {
        @NotNull
        HomeCategoryTabBarView create(@NotNull Context context);
    }

    public static final class b implements a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final b a = new b();

        @Override // com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator.a
        @NotNull
        public final HomeCategoryTabBarView create(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1431787317") ? (HomeCategoryTabBarView) iSurgeon.surgeon$dispatch("1431787317", new Object[]{this, context}) : new HomeCategoryTabBarView(context, null, 0, 6, null);
        }
    }

    public static final class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HomeCategoryTabBarView a;

        @NotNull
        public final HomeCategoryTabViewModel b;
        public final int c;
        public final int d;

        public c(@NotNull HomeCategoryTabBarView homeCategoryTabBarView, @NotNull HomeCategoryTabViewModel homeCategoryTabViewModel, int i, int i2) {
            this.a = homeCategoryTabBarView;
            this.b = homeCategoryTabViewModel;
            this.c = i;
            this.d = i2;
        }

        @NotNull
        public final HomeCategoryTabBarView a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1207205985") ? (HomeCategoryTabBarView) iSurgeon.surgeon$dispatch("1207205985", new Object[]{this}) : this.a;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1589462412") ? ((Integer) iSurgeon.surgeon$dispatch("-1589462412", new Object[]{this})).intValue() : this.d;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "566172653") ? ((Integer) iSurgeon.surgeon$dispatch("566172653", new Object[]{this})).intValue() : this.c;
        }

        @NotNull
        public final HomeCategoryTabViewModel d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1482175521") ? (HomeCategoryTabViewModel) iSurgeon.surgeon$dispatch("1482175521", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-139586957")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-139586957", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.i.a(this.a, cVar.a) && kotlin.jvm.internal.i.a(this.b, cVar.b) && this.c == cVar.c && this.d == cVar.d;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-509916118") ? ((Integer) iSurgeon.surgeon$dispatch("-509916118", new Object[]{this})).intValue() : ((((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) + this.c) * 31) + this.d;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1079447834")) {
                return (String) iSurgeon.surgeon$dispatch("1079447834", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("HomeTabState(barView=");
            sb.append(this.a);
            sb.append(", viewModel=");
            sb.append(this.b);
            sb.append(", recommendTabHeightPx=");
            sb.append(this.c);
            sb.append(", homeCategoryTabHeightPx=");
            return android.taobao.windvane.webview.c.a(sb, this.d, ')');
        }
    }

    public static final class d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        @NotNull
        public final String c;

        public d(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2129245164") ? (String) iSurgeon.surgeon$dispatch("-2129245164", new Object[]{this}) : this.c;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1317136788") ? (String) iSurgeon.surgeon$dispatch("-1317136788", new Object[]{this}) : this.a;
        }

        @NotNull
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1148027079") ? (String) iSurgeon.surgeon$dispatch("-1148027079", new Object[]{this}) : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1237454159")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1237454159", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.i.a(this.a, dVar.a) && kotlin.jvm.internal.i.a(this.b, dVar.b) && kotlin.jvm.internal.i.a(this.c, dVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-833061114") ? ((Integer) iSurgeon.surgeon$dispatch("-833061114", new Object[]{this})).intValue() : this.c.hashCode() + d1.a(this.a.hashCode() * 31, 31, this.b);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "818049470")) {
                return (String) iSurgeon.surgeon$dispatch("818049470", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SpmContext(spmB=");
            sb.append(this.a);
            sb.append(", spmUrl=");
            sb.append(this.b);
            sb.append(", pageName=");
            return z0.b(sb, this.c, ')');
        }
    }

    public RecommendCoordinator() {
        throw null;
    }

    public RecommendCoordinator(AEBasicFragment aEBasicFragment, String str, f fVar) {
        String pageSpmUrl;
        d dVar;
        a2 a2VarA = am1.d.a();
        ax1.b bVar = q0.a;
        kotlinx.coroutines.internal.f fVarA = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        AnonymousClass1 anonymousClass1 = new kv1.a<x0>() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x0 m465invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "481766175") ? (x0) iSurgeon.surgeon$dispatch("481766175", new Object[]{this}) : kx.d.a(OrderSearchActivity.CLICK_CONTROL_SPM, null, null, 14);
            }
        };
        b bVar2 = b.a;
        kotlin.jvm.internal.i.f(anonymousClass1, "aheEngineFactory");
        this.a = aEBasicFragment;
        this.b = str;
        this.c = fVar;
        this.d = fVarA;
        this.e = bVar2;
        Lifecycle lifecycle = aEBasicFragment.getLifecycle();
        kotlin.jvm.internal.i.e(lifecycle, "fragment.lifecycle");
        this.f = lifecycle;
        this.g = new SearchEventBus();
        this.h = (com.aliexpress.android.aesearch.recommend.page.b) new androidx.lifecycle.z0(aEBasicFragment, new com.aliexpress.android.aesearch.recommend.page.b.a(str)).a(com.aliexpress.android.aesearch.recommend.page.b.class);
        this.i = new ArrayList();
        this.j = (x0) anonymousClass1.invoke();
        this.n = new g(aEBasicFragment);
        com.aliexpress.android.aesearch.recommend.page.b bVar3 = this.h;
        if (bVar3 == null) {
            throw new IllegalStateException("pageViewModel should be initialized in field initializer");
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "873956103")) {
            dVar = (d) iSurgeon.surgeon$dispatch("873956103", new Object[]{this});
        } else {
            String str2 = InitSecurityBridge.BLANK_STRING;
            String spm_b = aEBasicFragment.getSPM_B();
            try {
                pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(aEBasicFragment.getHostActivity());
                pageSpmUrl = pageSpmUrl == null ? InitSecurityBridge.BLANK_STRING : pageSpmUrl;
            } catch (Throwable unused) {
            }
            String page = aEBasicFragment.getPage();
            str2 = page != null ? page : str2;
            kotlin.jvm.internal.i.e(spm_b, "spmB");
            dVar = new d(spm_b, pageSpmUrl, str2);
        }
        bVar3.J1(dVar.b());
        bVar3.K1(dVar.c());
        bVar3.H1(dVar.a());
        bVar3.p1();
        com.aliexpress.android.aesearch.recommend.module.pager.a aVar = new com.aliexpress.android.aesearch.recommend.module.pager.a(this.a, this.j);
        qy.a aVar2 = new qy.a(this.a, this.j);
        this.i.add(this.n);
        this.i.add(aVar);
        this.i.add(aVar2);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((ly.d) it.next()).d(this.g, this.f);
        }
        this.c.d("recommendTab", this.n);
        this.c.d("recommendPager", aVar);
        this.c.d("recommendFallbackPager", aVar2);
        final p1<kz.c> p1VarM1 = bVar3.m1();
        kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new kotlinx.coroutines.flow.c<kz.c>() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$special$$inlined$filter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$special$$inlined$filter$1$2, reason: invalid class name */
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2,2:223\n*E\n"})
            public static final class AnonymousClass2<T> implements d {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public final /* synthetic */ d a;

                /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$special$$inlined$filter$1$2", f = "RecommendCoordinator.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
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
                        if (InstrumentAPI.support(iSurgeon, "1345608953")) {
                            return iSurgeon.surgeon$dispatch("1345608953", new Object[]{this, obj});
                        }
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(d dVar) {
                    this.a = dVar;
                }

                /* JADX WARN: Code duplicated, block: B:11:0x002e  */
                @Nullable
                public final Object emit(Object obj, @NotNull kotlin.coroutines.e eVar) {
                    AnonymousClass1 anonymousClass1;
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1218927009")) {
                        return iSurgeon.surgeon$dispatch("1218927009", new Object[]{this, obj, eVar});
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
                        if (((kz.c) obj).b() == TabSelectSource.TAB_CLICK) {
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
                    return l.a;
                }
            }

            @Nullable
            public final Object d(@NotNull d dVar2, @NotNull kotlin.coroutines.e eVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-424892459")) {
                    return iSurgeon2.surgeon$dispatch("-424892459", new Object[]{this, dVar2, eVar});
                }
                Object objD = p1VarM1.d(new AnonymousClass2(dVar2), eVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : l.a;
            }
        }, new AnonymousClass4(null)), this.d);
        kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(bVar3.b1(), new AnonymousClass5(null)), this.d);
        kotlinx.coroutines.flow.e.d(new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(bVar3.a1(), new AnonymousClass6(null)), this.d);
        this.f.a(this);
    }

    public static final void h(RecommendCoordinator recommendCoordinator, int i) {
        com.aliexpress.android.aesearch.recommend.page.b bVar;
        w1<List<kz.b>> w1VarN1;
        List list;
        int i2 = 0;
        recommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681239269")) {
            iSurgeon.surgeon$dispatch("-1681239269", new Object[]{recommendCoordinator, Integer.valueOf(i)});
            return;
        }
        c cVar = recommendCoordinator.m;
        if (cVar == null || (bVar = recommendCoordinator.h) == null || (w1VarN1 = bVar.n1()) == null || (list = (List) w1VarN1.getValue()) == null || i < 0 || i >= list.size()) {
            return;
        }
        String strD = ((kz.b) list.get(i)).d();
        Iterator<kz.b> it = cVar.d().O0().iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (kotlin.jvm.internal.i.a(it.next().d(), strD)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            HomeCategoryTabViewModel homeCategoryTabViewModelD = cVar.d();
            Context context = cVar.a().getContext();
            kotlin.jvm.internal.i.e(context, "state.barView.context");
            homeCategoryTabViewModelD.P0(i2, context);
        }
    }

    public static final void i(RecommendCoordinator recommendCoordinator, int i) {
        kz.b bVar;
        com.aliexpress.android.aesearch.recommend.page.b bVar2;
        w1<List<kz.b>> w1VarN1;
        List list;
        com.aliexpress.android.aesearch.recommend.page.b bVar3;
        int i2 = 0;
        recommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1751049061")) {
            iSurgeon.surgeon$dispatch("-1751049061", new Object[]{recommendCoordinator, Integer.valueOf(i)});
            return;
        }
        c cVar = recommendCoordinator.m;
        if (cVar == null || (bVar = (kz.b) y.J(i, cVar.d().O0())) == null || (bVar2 = recommendCoordinator.h) == null || (w1VarN1 = bVar2.n1()) == null || (list = (List) w1VarN1.getValue()) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (kotlin.jvm.internal.i.a(((kz.b) it.next()).d(), bVar.d())) {
                break;
            } else {
                i2++;
            }
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("RcmdCoordinator"));
            sb.append(": ");
            sb.append("syncToRecommendTab: homePos=" + i + ", pageIndex=" + i2);
            System.out.println((Object) sb.toString());
        }
        if (i2 < 0 || (bVar3 = recommendCoordinator.h) == null) {
            return;
        }
        bVar3.A1(i2, TabSelectSource.HOME_TAB_CLICK);
    }

    @Override // lz.e
    @Nullable
    public final e.a a(@NotNull final Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365721079")) {
            return (e.a) iSurgeon.surgeon$dispatch("-365721079", new Object[]{this, context});
        }
        if (!this.k) {
            c cVar = this.m;
            if (cVar != null) {
                return new e.a(cVar.a(), cVar.c(), cVar.b(), true);
            }
            com.aliexpress.android.aesearch.recommend.module.home.c cVarC = HomeCategoryTabViewModel.f.c(this);
            if (cVarC != null && cVarC.b().size() > 1) {
                final HomeCategoryTabViewModel homeCategoryTabViewModel = new HomeCategoryTabViewModel(cVarC.a(), cVarC.b());
                final HomeCategoryTabBarView homeCategoryTabBarViewCreate = this.e.create(context);
                com.aliexpress.android.aesearch.recommend.page.b bVar = this.h;
                String strC1 = bVar != null ? bVar.c1() : null;
                if (strC1 == null) {
                    strC1 = InitSecurityBridge.BLANK_STRING;
                }
                homeCategoryTabBarViewCreate.setPageName(strC1);
                homeCategoryTabBarViewCreate.setTabs(cVarC.b(), cVarC.a());
                homeCategoryTabBarViewCreate.setOnTabClick(new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$obtainHomeCategoryTabView$barView$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return l.a;
                    }

                    public final void invoke(int i) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1609691610")) {
                            iSurgeon2.surgeon$dispatch("-1609691610", new Object[]{this, Integer.valueOf(i)});
                        } else {
                            homeCategoryTabViewModel.P0(i, context);
                            RecommendCoordinator.i(this, i);
                        }
                    }
                });
                int iS = this.n.s();
                Integer numValueOf = iS > 0 ? Integer.valueOf(iS) : null;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : com.aliexpress.service.utils.a.a(context, 91.0f);
                int iA = com.aliexpress.service.utils.a.a(context, 42.0f);
                this.m = new c(homeCategoryTabBarViewCreate, homeCategoryTabViewModel, iIntValue, iA);
                a2 a2VarA = am1.d.a();
                ax1.b bVar2 = q0.a;
                final kotlinx.coroutines.internal.f fVarA = f0.a(h.a.a.b(u.a.m0(), a2VarA));
                homeCategoryTabBarViewCreate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$obtainHomeCategoryTabView$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(@NotNull View view) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-920265456")) {
                            iSurgeon2.surgeon$dispatch("-920265456", new Object[]{this, view});
                            return;
                        }
                        kotlin.jvm.internal.i.f(view, "v");
                        RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1 recommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1 = new RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1(homeCategoryTabViewModel, homeCategoryTabBarViewCreate, null);
                        kotlinx.coroutines.internal.f fVar = fVarA;
                        kotlinx.coroutines.f.a(fVar, (z) null, (CoroutineStart) null, recommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1, 3);
                        kotlinx.coroutines.f.a(fVar, (z) null, (CoroutineStart) null, new RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$2(this, null), 3);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(@NotNull View view) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "511663501")) {
                            iSurgeon2.surgeon$dispatch("511663501", new Object[]{this, view});
                            return;
                        }
                        kotlin.jvm.internal.i.f(view, "v");
                        f0.b(fVarA);
                        this.m = null;
                    }
                });
                return new e.a(homeCategoryTabBarViewCreate, iIntValue, iA, cVarC.b().size() > 1);
            }
        }
        return null;
    }

    @Override // lz.e
    @Nullable
    public final e.b b(int i, int i2) {
        Object next;
        RecyclerView recyclerViewC3;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        View view;
        Rect rectM;
        Rect rect;
        Rect rectM2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293349385")) {
            return (e.b) iSurgeon.surgeon$dispatch("-293349385", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        Rect rect2 = null;
        if (!this.k) {
            List listF = this.a.getChildFragmentManager().c.f();
            kotlin.jvm.internal.i.e(listF, "fragment.childFragmentManager.fragments");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof RcmdTabPageFragment) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                RcmdTabPageFragment rcmdTabPageFragment = (RcmdTabPageFragment) next;
                if (rcmdTabPageFragment.isAdded() && rcmdTabPageFragment.a3() == i) {
                    break;
                }
            }
            RcmdTabPageFragment rcmdTabPageFragment2 = (RcmdTabPageFragment) next;
            if (rcmdTabPageFragment2 != null && (recyclerViewC3 = rcmdTabPageFragment2.c3()) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerViewC3.findViewHolderForAdapterPosition(i2)) != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null && (rectM = m(view)) != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "675099296")) {
                    rect = (Rect) iSurgeon2.surgeon$dispatch("675099296", new Object[]{this, view});
                } else {
                    j jVar = new j();
                    jVar.addLast(view);
                    long j = 0;
                    while (!jVar.isEmpty()) {
                        View view2 = (View) jVar.removeLast();
                        if (view2.getVisibility() == 0) {
                            if ((view2 instanceof ImageView) && (rectM2 = m(view2)) != null) {
                                long jWidth = ((long) rectM2.width()) * ((long) rectM2.height());
                                if (jWidth > j) {
                                    rect2 = rectM2;
                                    j = jWidth;
                                }
                            }
                            if (view2 instanceof ViewGroup) {
                                ViewGroup viewGroup = (ViewGroup) view2;
                                int childCount = viewGroup.getChildCount();
                                for (int i3 = 0; i3 < childCount; i3++) {
                                    View childAt = viewGroup.getChildAt(i3);
                                    kotlin.jvm.internal.i.e(childAt, "v.getChildAt(i)");
                                    jVar.addLast(childAt);
                                }
                            }
                        }
                    }
                    rect = rect2;
                }
                if (rect == null) {
                    rect = rectM;
                }
                return new e.b(rectM, rect, rcmdTabPageFragment2.X2(i2));
            }
        }
        return null;
    }

    @Override // lz.e
    public final void c(int i, @Nullable JSONObject jSONObject, @Nullable String str, boolean z) {
        com.aliexpress.android.aesearch.recommend.page.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2034568684")) {
            iSurgeon.surgeon$dispatch("-2034568684", new Object[]{this, Integer.valueOf(i), jSONObject, Boolean.valueOf(z), str});
        } else {
            if (this.k || (bVar = this.h) == null) {
                return;
            }
            bVar.U0(new com.aliexpress.android.aesearch.recommend.page.c(i, jSONObject, str, z));
        }
    }

    @Override // lz.e
    @NotNull
    public final List<IAncItemModel> d(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2007640907")) {
            return (List) iSurgeon.surgeon$dispatch("2007640907", new Object[]{this, jSONArray});
        }
        kotlin.jvm.internal.i.f(jSONArray, "componentsJson");
        if (this.k) {
            return EmptyList.INSTANCE;
        }
        try {
            return j(jSONArray);
        } catch (Exception e) {
            qx.a aVar = qx.a.a;
            com.aliexpress.android.aesearch.recommend.page.b bVar = this.h;
            String strC1 = bVar != null ? bVar.c1() : null;
            if (strC1 == null) {
                strC1 = InitSecurityBridge.BLANK_STRING;
            }
            String message = e.getMessage();
            if (message == null) {
                message = "unknown render error";
            }
            aVar.a(strC1, "30001", message, i0.i(new Pair[]{new Pair("renderType", "loadData"), new Pair("renderOperate", "refresh"), new Pair("scenario", this.b)}));
            return EmptyList.INSTANCE;
        }
    }

    @Override // lz.e
    @NotNull
    public final List<IAncItemModel> e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "673283298")) {
            return (List) iSurgeon.surgeon$dispatch("673283298", new Object[]{this});
        }
        if (this.k) {
            return EmptyList.INSTANCE;
        }
        com.aliexpress.android.aesearch.recommend.page.b bVar = this.h;
        if (bVar == null) {
            return EmptyList.INSTANCE;
        }
        if (!bVar.q1()) {
            return EmptyList.INSTANCE;
        }
        Context context = this.a.getContext();
        if (context == null) {
            return EmptyList.INSTANCE;
        }
        try {
            List<IAncItemModel> list = (List) kotlinx.coroutines.f.b(new RecommendCoordinator$loadCachedFloorData$floors$1(bVar, context, null));
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof com.aliexpress.android.aesearch.recommend.module.tabbar.h) {
                    arrayList.add(obj);
                }
            }
            com.aliexpress.android.aesearch.recommend.module.tabbar.h hVar = (com.aliexpress.android.aesearch.recommend.module.tabbar.h) y.I(arrayList);
            if (hVar != null) {
                this.l = hVar.y0();
            }
            return list;
        } catch (Exception e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "814455618")) {
                iSurgeon2.surgeon$dispatch("814455618", new Object[]{this, e});
            } else {
                qx.a aVar = qx.a.a;
                com.aliexpress.android.aesearch.recommend.page.b bVar2 = this.h;
                String strC1 = bVar2 != null ? bVar2.c1() : null;
                if (strC1 == null) {
                    strC1 = InitSecurityBridge.BLANK_STRING;
                }
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown cache render error";
                }
                aVar.a(strC1, "30001", message, i0.i(new Pair[]{new Pair("renderType", "loadData"), new Pair("renderOperate", "cacheRender"), new Pair("scenario", this.b)}));
            }
            return EmptyList.INSTANCE;
        }
    }

    @Override // lz.e
    public final void f() {
        com.aliexpress.android.aesearch.recommend.page.b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-717858932")) {
            iSurgeon.surgeon$dispatch("-717858932", new Object[]{this});
        } else {
            if (this.k || (bVar = this.h) == null) {
                return;
            }
            bVar.z1();
        }
    }

    @Override // lz.e
    public final void g(@Nullable nt.f fVar) throws Throwable {
        com.aliexpress.android.aesearch.recommend.page.b bVar;
        nt.f fVarE;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074105534")) {
            iSurgeon.surgeon$dispatch("-2074105534", new Object[]{this, fVar});
            return;
        }
        if (this.k || !ez.d.a.a() || (bVar = this.h) == null) {
            return;
        }
        if (fVar == null) {
            try {
                fVarE = AncSnapshotManager.e(AncSnapshotManager.a, OrderSearchActivity.CLICK_CONTROL_SPM);
                if (fVarE == null) {
                    bVar.I1(EmptyList.INSTANCE, i0.e());
                    return;
                }
            } catch (Exception e) {
                if (ky.b.a.b()) {
                    StringBuilder sb = new StringBuilder();
                    System.out.println((Object) m.a(e, com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdCoordinator", ": ", "preloadSnapshotData failed: ", sb), sb));
                }
                bVar.I1(EmptyList.INSTANCE, i0.e());
                return;
            }
        } else {
            fVarE = fVar;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<IDMComponent> it = fVarE.b().iterator();
        while (it.hasNext()) {
            JSONObject data = it.next().getData();
            if (data != null && kotlin.jvm.internal.i.a(data.getBoolean("isAHESP"), Boolean.TRUE) && (string = data.getString("productId")) != null && string.length() != 0) {
                map.put(string, data);
                com.aliexpress.android.aesearch.common.floor.product.d dVar = new com.aliexpress.android.aesearch.common.floor.product.d();
                dVar.v1(string);
                String string2 = data.getString("tItemType");
                if (string2 == null) {
                    string2 = InitSecurityBridge.BLANK_STRING;
                }
                dVar.setTItemType(string2);
                arrayList.add(dVar);
            }
        }
        bVar.I1(arrayList, map);
        if (ky.b.a.b()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ky.b.a("RcmdCoordinator"));
            sb2.append(": ");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("preloadSnapshotData: ");
            sb3.append(arrayList.size());
            sb3.append(" items preloaded source=");
            sb3.append(fVar != null ? "precomputed" : "disk");
            sb2.append(sb3.toString());
            System.out.println((Object) sb2.toString());
        }
    }

    public final List<IAncItemModel> j(JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1737689994")) {
            return (List) iSurgeon.surgeon$dispatch("-1737689994", new Object[]{this, jSONArray});
        }
        com.aliexpress.android.aesearch.recommend.page.b bVar = this.h;
        List<wx.a> listV1 = bVar != null ? bVar.v1(jSONArray) : null;
        if (listV1 == null) {
            listV1 = EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2103917979")) {
            iSurgeon2.surgeon$dispatch("2103917979", new Object[]{this, jSONArray});
        } else {
            com.aliexpress.android.aesearch.recommend.page.b bVar2 = this.h;
            if (bVar2 != null && bVar2.q1()) {
                Context context = this.a.getContext();
                Context applicationContext = context != null ? context.getApplicationContext() : null;
                if (applicationContext != null) {
                    kotlinx.coroutines.f.a(this.d, (z) null, (CoroutineStart) null, new RecommendCoordinator$cacheComponentsAsync$1(bVar2, applicationContext, jSONArray, null), 3);
                }
            }
        }
        List<wx.a> list = listV1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof com.aliexpress.android.aesearch.recommend.module.tabbar.h) {
                arrayList.add(obj);
            }
        }
        com.aliexpress.android.aesearch.recommend.module.tabbar.h hVar = (com.aliexpress.android.aesearch.recommend.module.tabbar.h) y.I(arrayList);
        if (hVar != null) {
            this.l = hVar.y0();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof com.aliexpress.android.aesearch.recommend.module.tabbar.h) {
                arrayList2.add(obj2);
            }
        }
        com.aliexpress.android.aesearch.recommend.module.tabbar.h hVar2 = (com.aliexpress.android.aesearch.recommend.module.tabbar.h) y.I(arrayList2);
        if (hVar2 == null || hVar2.U0().isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof com.aliexpress.android.aesearch.recommend.module.pager.d) {
                    arrayList3.add(obj3);
                }
            }
            com.aliexpress.android.aesearch.recommend.module.pager.d dVar = (com.aliexpress.android.aesearch.recommend.module.pager.d) y.I(arrayList3);
            qy.c cVar = new qy.c();
            if (dVar != null) {
                cVar.C(dVar.y0());
            }
            com.aliexpress.android.aesearch.recommend.page.b bVar3 = this.h;
            if (bVar3 != null) {
                bVar3.S0();
            }
            l();
            return q.b(cVar);
        }
        l();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            if (obj4 instanceof com.aliexpress.android.aesearch.recommend.module.pager.d) {
                arrayList4.add(obj4);
            }
        }
        com.aliexpress.android.aesearch.recommend.module.pager.d dVar2 = (com.aliexpress.android.aesearch.recommend.module.pager.d) y.I(arrayList4);
        if (dVar2 != null && dVar2.W0()) {
            com.aliexpress.android.aesearch.recommend.page.b bVar4 = this.h;
            if (bVar4 != null) {
                bVar4.E1(null);
            }
            com.aliexpress.android.aesearch.recommend.page.b bVar5 = this.h;
            if (bVar5 != null) {
                bVar5.S0();
            }
        }
        kotlin.jvm.internal.i.d(listV1, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>");
        return listV1;
    }

    @Nullable
    public final JSONObject k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-168198330")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-168198330", new Object[]{this});
        }
        if (this.k) {
            return null;
        }
        return this.l;
    }

    public final void l() {
        com.aliexpress.android.aesearch.recommend.module.home.c cVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1025195898")) {
            iSurgeon.surgeon$dispatch("1025195898", new Object[]{this});
            return;
        }
        c cVar = this.m;
        if (cVar == null || (cVarC = HomeCategoryTabViewModel.f.c(this)) == null) {
            return;
        }
        cVar.d().S0(cVarC.a(), cVarC.b());
        cVar.a().setTabs(cVarC.b(), cVarC.a());
    }

    public final Rect m(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526030261")) {
            return (Rect) iSurgeon.surgeon$dispatch("1526030261", new Object[]{this, view});
        }
        if (view.getWidth() <= 0 || view.getHeight() <= 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
    }

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9971665")) {
            iSurgeon.surgeon$dispatch("9971665", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1339848011")) {
            iSurgeon.surgeon$dispatch("-1339848011", new Object[]{this, xVar});
            return;
        }
        if (this.k) {
            return;
        }
        this.k = true;
        f0.b(this.d);
        ArrayList arrayList = this.i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ly.d) it.next()).l();
        }
        arrayList.clear();
        this.m = null;
        this.h = null;
    }

    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2092865649")) {
            iSurgeon.surgeon$dispatch("2092865649", new Object[]{this, xVar});
        }
    }

    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900046270")) {
            iSurgeon.surgeon$dispatch("-900046270", new Object[]{this, xVar});
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "745735645")) {
            iSurgeon.surgeon$dispatch("745735645", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "912956823")) {
            iSurgeon.surgeon$dispatch("912956823", new Object[]{this, xVar});
        }
    }
}
