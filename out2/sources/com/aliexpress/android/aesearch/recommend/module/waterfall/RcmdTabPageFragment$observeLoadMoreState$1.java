package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.types.LoadMoreState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/module/waterfall/types/LoadMoreState;", "state", "Lkotlin/l;", "<anonymous>", "(Lcom/aliexpress/android/aesearch/recommend/module/waterfall/types/LoadMoreState;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeLoadMoreState$1", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeLoadMoreState$1 extends SuspendLambda implements p<LoadMoreState, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeLoadMoreState$1(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeLoadMoreState$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1126635799")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1126635799", new Object[]{this, obj, eVar});
        }
        RcmdTabPageFragment$observeLoadMoreState$1 rcmdTabPageFragment$observeLoadMoreState$1 = new RcmdTabPageFragment$observeLoadMoreState$1(this.this$0, eVar);
        rcmdTabPageFragment$observeLoadMoreState$1.L$0 = obj;
        return rcmdTabPageFragment$observeLoadMoreState$1;
    }

    @Nullable
    public final Object invoke(@NotNull LoadMoreState loadMoreState, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "881445091") ? iSurgeon.surgeon$dispatch("881445091", new Object[]{this, loadMoreState, eVar}) : create(loadMoreState, eVar).invokeSuspend(l.a);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524261603")) {
            return iSurgeon.surgeon$dispatch("-1524261603", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        RcmdTabPageFragment.I2(this.this$0, (LoadMoreState) this.L$0);
        return l.a;
    }
}
