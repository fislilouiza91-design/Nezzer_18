package com.aliexpress.android.aesearch.recommend.page;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabBarView;
import com.aliexpress.android.aesearch.recommend.module.home.HomeCategoryTabViewModel;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Ref;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.FlowKt__LimitKt;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.w1;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1", f = "RecommendCoordinator.kt", i = {}, l = {418}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1 extends SuspendLambda implements p<e0, e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ HomeCategoryTabBarView $barView;
    final /* synthetic */ HomeCategoryTabViewModel $vm;
    int label;

    public static final class a<T> implements d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ HomeCategoryTabBarView a;

        public a(HomeCategoryTabBarView homeCategoryTabBarView) {
            this.a = homeCategoryTabBarView;
        }

        public final Object emit(Object obj, e eVar) {
            int iIntValue = ((Number) obj).intValue();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-855029940")) {
                return iSurgeon.surgeon$dispatch("-855029940", new Object[]{this, Integer.valueOf(iIntValue), eVar});
            }
            this.a.setSelected(iIntValue);
            return l.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1(HomeCategoryTabViewModel homeCategoryTabViewModel, HomeCategoryTabBarView homeCategoryTabBarView, e<? super RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1> eVar) {
        super(2, eVar);
        this.$vm = homeCategoryTabViewModel;
        this.$barView = homeCategoryTabBarView;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-335294361") ? (e) iSurgeon.surgeon$dispatch("-335294361", new Object[]{this, obj, eVar}) : new RecommendCoordinator$obtainHomeCategoryTabView$2$onViewAttachedToWindow$1(this.$vm, this.$barView, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-184758945")) {
            return iSurgeon.surgeon$dispatch("-184758945", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            g.b(obj);
            w1<Integer> w1VarN0 = this.$vm.N0();
            a aVar = new a(this.$barView);
            this.label = 1;
            Object objD = w1VarN0.d(new FlowKt__LimitKt.drop.2.1(new Ref.IntRef(), aVar), this);
            if (objD != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objD = l.a;
            }
            if (objD == coroutineSingletons) {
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
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2081888814") ? iSurgeon.surgeon$dispatch("2081888814", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
