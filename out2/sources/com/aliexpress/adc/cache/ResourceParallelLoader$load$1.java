package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.e0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/aliexpress/adc/cache/pojo/UrlResourceResponse;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lcom/aliexpress/adc/cache/pojo/UrlResourceResponse;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aliexpress.adc.cache.ResourceParallelLoader$load$1", f = "ResourceParallelLoader.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
public final class ResourceParallelLoader$load$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super UrlResourceResponse>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ List<c> $list;
    final /* synthetic */ UrlResourceRequest $request;
    int label;
    final /* synthetic */ ResourceParallelLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResourceParallelLoader$load$1(ResourceParallelLoader resourceParallelLoader, UrlResourceRequest urlResourceRequest, List<? extends c> list, kotlin.coroutines.e<? super ResourceParallelLoader$load$1> eVar) {
        super(2, eVar);
        this.this$0 = resourceParallelLoader;
        this.$request = urlResourceRequest;
        this.$list = list;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-695878952") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-695878952", new Object[]{this, obj, eVar}) : new ResourceParallelLoader$load$1(this.this$0, this.$request, this.$list, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651454962")) {
            return iSurgeon.surgeon$dispatch("-1651454962", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return obj;
        }
        kotlin.g.b(obj);
        ResourceParallelLoader resourceParallelLoader = this.this$0;
        UrlResourceRequest urlResourceRequest = this.$request;
        List<c> list = this.$list;
        this.label = 1;
        Object objB = ResourceParallelLoader.b(resourceParallelLoader, urlResourceRequest, list, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super UrlResourceResponse> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619545629") ? iSurgeon.surgeon$dispatch("1619545629", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
