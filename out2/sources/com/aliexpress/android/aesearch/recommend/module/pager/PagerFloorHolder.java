package com.aliexpress.android.aesearch.recommend.module.pager;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.y;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.recommend.types.TabSelectSource;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.module.home.v4.viewholder.ANCVenueWarmUpEntranceViewHolderSimple;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.flow.p1;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/pager/PagerFloorHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/aesearch/recommend/module/pager/d;", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PagerFloorHolder extends ANCHolder<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final PagerWaterfallView a;

    @NotNull
    public final e b;

    @NotNull
    public final com.aliexpress.android.aesearch.recommend.page.b c;

    @NotNull
    public final Handler d;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$2", f = "PagerFloorHolder.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$2$1", f = "PagerFloorHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements p<l, kotlin.coroutines.e<? super l>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            int label;
            final /* synthetic */ PagerFloorHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PagerFloorHolder pagerFloorHolder, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = pagerFloorHolder;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
            public static final void m427invokeSuspend$lambda0(PagerFloorHolder pagerFloorHolder) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-307602207")) {
                    iSurgeon.surgeon$dispatch("-307602207", new Object[]{pagerFloorHolder});
                } else {
                    pagerFloorHolder.a.getViewPager().requestLayout();
                }
            }

            @NotNull
            public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2135813289") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2135813289", new Object[]{this, obj, eVar}) : new AnonymousClass1(this.this$0, eVar);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                int i = 1;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "580947805")) {
                    return iSurgeon.surgeon$dispatch("580947805", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                int size = ((List) this.this$0.c.n1().getValue()).size();
                this.this$0.a.getViewPager().setCurrentItem(0, false);
                this.this$0.b.x(size);
                PagerFloorHolder pagerFloorHolder = this.this$0;
                pagerFloorHolder.d.post(new com.aliexpress.android.aeflash.monitor.b(pagerFloorHolder, i));
                return l.a;
            }

            @Nullable
            public final Object invoke(@NotNull l lVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-852789594") ? iSurgeon.surgeon$dispatch("-852789594", new Object[]{this, lVar, eVar}) : create(lVar, eVar).invokeSuspend(l.a);
            }
        }

        public AnonymousClass2(kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "637513756") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("637513756", new Object[]{this, obj, eVar}) : PagerFloorHolder.this.new AnonymousClass2(eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1981180746")) {
                return iSurgeon.surgeon$dispatch("1981180746", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                g.b(obj);
                p1<l> p1VarI1 = PagerFloorHolder.this.c.i1();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PagerFloorHolder.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.b(p1VarI1, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "569188953") ? iSurgeon.surgeon$dispatch("569188953", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$3", f = "PagerFloorHolder.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        int label;

        /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {InitSecurityBridge.BLANK_STRING, "index", "Lkotlin/l;", "<anonymous>", "(I)V"}, k = 3, mv = {1, 7, 1})
        @DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.pager.PagerFloorHolder$3$1", f = "PagerFloorHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements p<Integer, kotlin.coroutines.e<? super l>, Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ PagerFloorHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PagerFloorHolder pagerFloorHolder, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.this$0 = pagerFloorHolder;
            }

            @NotNull
            public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1483461398")) {
                    return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1483461398", new Object[]{this, obj, eVar});
                }
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, eVar);
                anonymousClass1.I$0 = ((Number) obj).intValue();
                return anonymousClass1;
            }

            @Nullable
            public final Object invoke(int i, @Nullable kotlin.coroutines.e<? super l> eVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                boolean zSupport = InstrumentAPI.support(iSurgeon, "1498740881");
                Integer numValueOf = Integer.valueOf(i);
                return zSupport ? iSurgeon.surgeon$dispatch("1498740881", new Object[]{this, numValueOf, eVar}) : create(numValueOf, eVar).invokeSuspend(l.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "601285180")) {
                    return iSurgeon.surgeon$dispatch("601285180", new Object[]{this, obj});
                }
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
                int i = this.I$0;
                if (this.this$0.a.getViewPager().getCurrentItem() != i) {
                    this.this$0.a.getViewPager().setCurrentItem(i, true);
                }
                return l.a;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (kotlin.coroutines.e<? super l>) obj2);
            }
        }

        public AnonymousClass3(kotlin.coroutines.e<? super AnonymousClass3> eVar) {
            super(2, eVar);
        }

        @NotNull
        public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "195759261") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("195759261", new Object[]{this, obj, eVar}) : PagerFloorHolder.this.new AnonymousClass3(eVar);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1875777047")) {
                return iSurgeon.surgeon$dispatch("-1875777047", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                g.b(obj);
                w1<Integer> w1VarF1 = PagerFloorHolder.this.c.f1();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(PagerFloorHolder.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.e.b(w1VarF1, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
            return l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "40823352") ? iSurgeon.surgeon$dispatch("40823352", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
        }
    }

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public static void a(PagerFloorHolder pagerFloorHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-82825520")) {
                iSurgeon.surgeon$dispatch("-82825520", new Object[]{pagerFloorHolder});
            } else {
                i.f(pagerFloorHolder, "this$0");
                pagerFloorHolder.a.getViewPager().requestLayout();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "359550794")) {
                iSurgeon.surgeon$dispatch("359550794", new Object[]{this, view});
                return;
            }
            i.f(view, "v");
            PagerFloorHolder pagerFloorHolder = PagerFloorHolder.this;
            pagerFloorHolder.d.post(new c(pagerFloorHolder, i));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2054433095")) {
                iSurgeon.surgeon$dispatch("2054433095", new Object[]{this, view});
            } else {
                i.f(view, "v");
            }
        }
    }

    public static final class b extends ViewPager2.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1311133556")) {
                iSurgeon.surgeon$dispatch("1311133556", new Object[]{this, Integer.valueOf(i)});
            } else {
                PagerFloorHolder.this.c.A1(i, TabSelectSource.PAGER_SWIPE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerFloorHolder(@NotNull PagerWaterfallView pagerWaterfallView, @NotNull AEBasicFragment aEBasicFragment, @NotNull x0 x0Var) {
        super(pagerWaterfallView);
        i.f(aEBasicFragment, "hostFragment");
        i.f(x0Var, "aheEngineRouter");
        this.a = pagerWaterfallView;
        FragmentManager childFragmentManager = aEBasicFragment.getChildFragmentManager();
        i.e(childFragmentManager, "hostFragment.childFragmentManager");
        Lifecycle lifecycle = aEBasicFragment.getLifecycle();
        i.e(lifecycle, "hostFragment.lifecycle");
        e eVar = new e(childFragmentManager, lifecycle, x0Var);
        this.b = eVar;
        com.aliexpress.android.aesearch.recommend.page.b bVar = (com.aliexpress.android.aesearch.recommend.page.b) new z0(aEBasicFragment).a(com.aliexpress.android.aesearch.recommend.page.b.class);
        this.c = bVar;
        this.d = new Handler(Looper.getMainLooper());
        pagerWaterfallView.getViewPager().setAdapter(eVar);
        pagerWaterfallView.getViewPager().setOffscreenPageLimit(3);
        pagerWaterfallView.addOnAttachStateChangeListener(new a());
        f.a(y.a(aEBasicFragment), (z) null, (CoroutineStart) null, new AnonymousClass2(null), 3);
        List list = (List) bVar.n1().getValue();
        if (!list.isEmpty()) {
            eVar.x(list.size());
        }
        f.a(y.a(aEBasicFragment), (z) null, (CoroutineStart) null, new AnonymousClass3(null), 3);
        pagerWaterfallView.getViewPager().registerOnPageChangeCallback(new b());
    }

    public static void S(PagerFloorHolder pagerFloorHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746163723")) {
            iSurgeon.surgeon$dispatch("-746163723", new Object[]{pagerFloorHolder});
            return;
        }
        ViewPager2 viewPager = pagerFloorHolder.a.getViewPager();
        if (viewPager.isAttachedToWindow()) {
            RecyclerView childAt = viewPager.getChildAt(0);
            RecyclerView recyclerView = childAt instanceof RecyclerView ? childAt : null;
            if (recyclerView != null && recyclerView.getChildCount() == 0) {
                e eVar = pagerFloorHolder.b;
                if (eVar.getItemCount() > 0) {
                    qx.a.a.a(pagerFloorHolder.c.c1(), "80003", "ViewPager2 blank after onBind, adapterCount=" + eVar.getItemCount() + ", vpWidth=" + viewPager.getWidth() + ", vpHeight=" + viewPager.getHeight() + ", attached=" + viewPager.isAttachedToWindow(), null);
                }
            }
        }
    }

    public static void T(PagerFloorHolder pagerFloorHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759696524")) {
            iSurgeon.surgeon$dispatch("-759696524", new Object[]{pagerFloorHolder});
            return;
        }
        int iIntValue = ((Number) pagerFloorHolder.c.f1().getValue()).intValue();
        PagerWaterfallView pagerWaterfallView = pagerFloorHolder.a;
        if (pagerWaterfallView.getViewPager().getCurrentItem() != iIntValue) {
            pagerWaterfallView.getViewPager().setCurrentItem(iIntValue, false);
        }
        pagerWaterfallView.getViewPager().requestLayout();
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final boolean isExposureAlways() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360548628")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1360548628", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        final int i = 0;
        d dVar = (d) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "8427528")) {
            iSurgeon.surgeon$dispatch("8427528", new Object[]{this, dVar});
            return;
        }
        if (dVar == null) {
            return;
        }
        String strX0 = dVar.X0();
        com.aliexpress.android.aesearch.recommend.page.b bVar = this.c;
        bVar.C1(strX0);
        bVar.F1(dVar.Y0());
        bVar.E1(dVar.V0());
        bVar.B1(dVar.T0());
        bVar.G1(dVar.U0());
        Handler handler = this.d;
        handler.post(new com.aliexpress.android.aeaicart.ui.e(this, 1));
        handler.postDelayed(new Runnable() { // from class: com.aliexpress.android.aesearch.recommend.module.pager.b
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        PagerFloorHolder.S((PagerFloorHolder) this);
                        break;
                    case 1:
                        ANCVenueWarmUpEntranceViewHolderSimple.n0((ANCVenueWarmUpEntranceViewHolderSimple) this);
                        break;
                    default:
                        SkyCreatePasskeyActivity.w((SkyCreatePasskeyActivity) this);
                        break;
                }
            }
        }, 100L);
    }

    @Override // com.aliexpress.anc.adapter.multitype.BaseViewHolder, com.aliexpress.anc.adapter.base.AbstractANCViewHolder, com.aliexpress.anc.adapter.base.AbstractVH
    public final void onVisibleChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "870192717")) {
            iSurgeon.surgeon$dispatch("870192717", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super.onVisibleChanged(z);
            this.c.T0(z);
        }
    }
}
