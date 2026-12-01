package com.aliexpress.adc.cache;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aliexpress.adc.cache.ResourceParallelLoader$loadResources$2$loadJobs$1$1", f = "ResourceParallelLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ResourceParallelLoader$loadResources$2$loadJobs$1$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ List<c> $cacheLoaders;
    final /* synthetic */ UrlResourceResponse $result;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ ResourceParallelLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResourceParallelLoader$loadResources$2$loadJobs$1$1(ResourceParallelLoader resourceParallelLoader, List<? extends c> list, String str, UrlResourceResponse urlResourceResponse, kotlin.coroutines.e<? super ResourceParallelLoader$loadResources$2$loadJobs$1$1> eVar) {
        super(2, eVar);
        this.this$0 = resourceParallelLoader;
        this.$cacheLoaders = list;
        this.$url = str;
        this.$result = urlResourceResponse;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-770225038") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-770225038", new Object[]{this, obj, eVar}) : new ResourceParallelLoader$loadResources$2$loadJobs$1$1(this.this$0, this.$cacheLoaders, this.$url, this.$result, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-12547148")) {
            return iSurgeon.surgeon$dispatch("-12547148", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.g.b(obj);
        String strA = ResourceParallelLoader.a(this.this$0, this.$cacheLoaders, this.$url);
        if (strA == null || TextUtils.isEmpty(strA)) {
            this.$result.addInvalidUrl(this.$url);
        } else {
            this.$result.addComboContent(this.$url, strA);
        }
        return kotlin.l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1316544957") ? iSurgeon.surgeon$dispatch("-1316544957", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
