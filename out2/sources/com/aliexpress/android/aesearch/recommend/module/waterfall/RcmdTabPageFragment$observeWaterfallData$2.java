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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/page/c;", "event", "Lkotlin/l;", "<anonymous>", "(Lcom/aliexpress/android/aesearch/recommend/page/c;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment$observeWaterfallData$2", f = "RcmdTabPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RcmdTabPageFragment$observeWaterfallData$2 extends SuspendLambda implements p<com.aliexpress.android.aesearch.recommend.page.c, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RcmdTabPageFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcmdTabPageFragment$observeWaterfallData$2(RcmdTabPageFragment rcmdTabPageFragment, kotlin.coroutines.e<? super RcmdTabPageFragment$observeWaterfallData$2> eVar) {
        super(2, eVar);
        this.this$0 = rcmdTabPageFragment;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347248944")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1347248944", new Object[]{this, obj, eVar});
        }
        RcmdTabPageFragment$observeWaterfallData$2 rcmdTabPageFragment$observeWaterfallData$2 = new RcmdTabPageFragment$observeWaterfallData$2(this.this$0, eVar);
        rcmdTabPageFragment$observeWaterfallData$2.L$0 = obj;
        return rcmdTabPageFragment$observeWaterfallData$2;
    }

    @Nullable
    public final Object invoke(@NotNull com.aliexpress.android.aesearch.recommend.page.c cVar, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1873819836") ? iSurgeon.surgeon$dispatch("-1873819836", new Object[]{this, cVar, eVar}) : create(cVar, eVar).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "120049942")) {
            return iSurgeon.surgeon$dispatch("120049942", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        com.aliexpress.android.aesearch.recommend.page.c cVar = (com.aliexpress.android.aesearch.recommend.page.c) this.L$0;
        RcmdTabPageFragment rcmdTabPageFragment = this.this$0;
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("RcmdTabPage", ": ", "observeWaterfallData: position=", sb);
            sbA.append(rcmdTabPageFragment.Z2());
            sbA.append(", isRefresh=");
            sbA.append(cVar.d());
            sbA.append(", dataIsNull=");
            sbA.append(cVar.a() == null);
            sbA.append(", error=");
            sbA.append(cVar.b());
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        this.this$0.b3().U0(cVar.a(), cVar.b(), cVar.d());
        return l.a;
    }
}
