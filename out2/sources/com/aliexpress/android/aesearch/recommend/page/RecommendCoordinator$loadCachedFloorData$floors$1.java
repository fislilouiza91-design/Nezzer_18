package com.aliexpress.android.aesearch.recommend.page;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/e0;", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aesearch.recommend.page.RecommendCoordinator$loadCachedFloorData$floors$1", f = "RecommendCoordinator.kt", i = {}, l = {319}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendCoordinator$loadCachedFloorData$floors$1 extends SuspendLambda implements p<e0, e<? super List<? extends IAncItemModel>>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Context $context;
    final /* synthetic */ b $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCoordinator$loadCachedFloorData$floors$1(b bVar, Context context, e<? super RecommendCoordinator$loadCachedFloorData$floors$1> eVar) {
        super(2, eVar);
        this.$vm = bVar;
        this.$context = context;
    }

    @NotNull
    public final e<l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1266799283") ? (e) iSurgeon.surgeon$dispatch("1266799283", new Object[]{this, obj, eVar}) : new RecommendCoordinator$loadCachedFloorData$floors$1(this.$vm, this.$context, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-581085037")) {
            return iSurgeon.surgeon$dispatch("-581085037", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            g.b(obj);
            b bVar = this.$vm;
            Context context = this.$context;
            this.label = 1;
            obj = bVar.s1(context, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        i.d(obj, "null cannot be cast to non-null type kotlin.collections.List<com.aliexpress.anc.core.container.pojo.IAncItemModel>");
        return (List) obj;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super List<? extends IAncItemModel>> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "82076770") ? iSurgeon.surgeon$dispatch("82076770", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
