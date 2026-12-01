package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageViewModel$loadMore$2$1$1", f = "RcmdTabPageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageViewModel$loadMore$2$1$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ int $nextPage;
    final /* synthetic */ hz.c $result;
    int label;
    final /* synthetic */ RcmdTabPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageViewModel$loadMore$2$1$1(hz.c cVar, RcmdTabPageViewModel rcmdTabPageViewModel, int i, kotlin.coroutines.e<? super RcmdTabPageViewModel$loadMore$2$1$1> eVar) {
        super(2, eVar);
        this.$result = cVar;
        this.this$0 = rcmdTabPageViewModel;
        this.$nextPage = i;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1719758201") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("1719758201", new Object[]{this, obj, eVar}) : new RcmdTabPageViewModel$loadMore$2$1$1(this.$result, this.this$0, this.$nextPage, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-774760307")) {
            return iSurgeon.surgeon$dispatch("-774760307", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        if (this.$result.h() && !this.$result.b().isEmpty()) {
            this.this$0.K = this.$nextPage;
        }
        RcmdTabPageViewModel rcmdTabPageViewModel = this.this$0;
        hz.c cVar = this.$result;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPageVM", ": ", "loadMore result: tabId=", sb);
            sbA.append(rcmdTabPageViewModel.g);
            sbA.append(", success=");
            sbA.append(cVar.h());
            sbA.append(", newCells=");
            sbA.append(cVar.b().size());
            sbA.append(", currentPage=");
            sbA.append(rcmdTabPageViewModel.q1());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        RcmdTabPageViewModel.N0(this.this$0, this.$result, false);
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-606041124") ? iSurgeon.surgeon$dispatch("-606041124", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
