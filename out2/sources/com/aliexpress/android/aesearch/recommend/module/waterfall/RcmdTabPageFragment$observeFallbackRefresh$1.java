package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/l;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeFallbackRefresh$1", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeFallbackRefresh$1 extends SuspendLambda implements p<l, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeFallbackRefresh$1(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeFallbackRefresh$1> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2042128460") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("2042128460", new Object[]{this, obj, eVar}) : new RcmdTabPageFragment$observeFallbackRefresh$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206386918")) {
            return iSurgeon.surgeon$dispatch("-206386918", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        if (this.this$0.Y2().Y0().getValue() == null) {
            if (ky.b.a.b()) {
                System.out.println((Object) com.aliexpress.android.aesearch.category.module.categorynav.c.a(new StringBuilder(), "RcmdTabPage", ": observeFallbackRefresh: Case B, trigger refresh"));
            }
            RcmdTabPageViewModel.c2(this.this$0.b3());
        }
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull l lVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1126928413") ? iSurgeon.surgeon$dispatch("-1126928413", new Object[]{this, lVar, eVar}) : create(lVar, eVar).invokeSuspend(l.a);
    }
}
