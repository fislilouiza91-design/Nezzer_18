package com.aliexpress.android.aehome.modules.recommend;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlinx.coroutines.e0;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/e0;", InitSecurityBridge.BLANK_STRING, "<anonymous>", "(Lkotlinx/coroutines/e0;)Ljava/util/List;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.aehome.modules.recommend.RecommendCacheLoadGate$loadAndApply$values$1$1", f = "RecommendCacheLoadGate.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
public final class RecommendCacheLoadGate$loadAndApply$values$1$1 extends SuspendLambda implements p<e0, e<? super List<Object>>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ l<e<? super List<Object>>, Object> $loader;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCacheLoadGate$loadAndApply$values$1$1(l<? super e<? super List<Object>>, ? extends Object> lVar, e<? super RecommendCacheLoadGate$loadAndApply$values$1$1> eVar) {
        super(2, eVar);
        this.$loader = lVar;
    }

    @NotNull
    public final e<kotlin.l> create(@Nullable Object obj, @NotNull e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-845369346") ? (e) iSurgeon.surgeon$dispatch("-845369346", new Object[]{this, obj, eVar}) : new RecommendCacheLoadGate$loadAndApply$values$1$1(this.$loader, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742970280")) {
            return iSurgeon.surgeon$dispatch("1742970280", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
            return obj;
        }
        g.b(obj);
        l<e<? super List<Object>>, Object> lVar = this.$loader;
        this.label = 1;
        Object objInvoke = lVar.invoke(this);
        return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable e<? super List<Object>> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2032303927") ? iSurgeon.surgeon$dispatch("2032303927", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
