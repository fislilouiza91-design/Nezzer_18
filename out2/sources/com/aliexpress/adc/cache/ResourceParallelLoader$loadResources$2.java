package com.aliexpress.adc.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.securitybody.SecurityBodyDefine;
import com.aliexpress.adc.cache.pojo.UrlResourceRequest;
import com.aliexpress.adc.cache.pojo.UrlResourceResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.i1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.q1;
import kotlinx.coroutines.v1;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/aliexpress/adc/cache/pojo/UrlResourceResponse;", "<anonymous>", "(Lkotlinx/coroutines/e0;)Lcom/aliexpress/adc/cache/pojo/UrlResourceResponse;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.aliexpress.adc.cache.ResourceParallelLoader$loadResources$2", f = "ResourceParallelLoader.kt", i = {0}, l = {SecurityBodyDefine.OPEN_SECURITYBODY_FLAG_FORMAT_YOUKU}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nResourceParallelLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceParallelLoader.kt\ncom/aliexpress/adc/cache/ResourceParallelLoader$loadResources$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,47:1\n1549#2:48\n1620#2,3:49\n*S KotlinDebug\n*F\n+ 1 ResourceParallelLoader.kt\ncom/aliexpress/adc/cache/ResourceParallelLoader$loadResources$2\n*L\n22#1:48\n22#1:49,3\n*E\n"})
public final class ResourceParallelLoader$loadResources$2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super UrlResourceResponse>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ List<c> $cacheLoaders;
    final /* synthetic */ UrlResourceRequest $request;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ResourceParallelLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ResourceParallelLoader$loadResources$2(UrlResourceRequest urlResourceRequest, ResourceParallelLoader resourceParallelLoader, List<? extends c> list, kotlin.coroutines.e<? super ResourceParallelLoader$loadResources$2> eVar) {
        super(2, eVar);
        this.$request = urlResourceRequest;
        this.this$0 = resourceParallelLoader;
        this.$cacheLoaders = list;
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1575616436")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1575616436", new Object[]{this, obj, eVar});
        }
        ResourceParallelLoader$loadResources$2 resourceParallelLoader$loadResources$2 = new ResourceParallelLoader$loadResources$2(this.$request, this.this$0, this.$cacheLoaders, eVar);
        resourceParallelLoader$loadResources$2.L$0 = obj;
        return resourceParallelLoader$loadResources$2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objP;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1500499686")) {
            return iSurgeon.surgeon$dispatch("-1500499686", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            UrlResourceResponse urlResourceResponse = (UrlResourceResponse) this.L$0;
            kotlin.g.b(obj);
            return urlResourceResponse;
        }
        kotlin.g.b(obj);
        e0 e0Var = (e0) this.L$0;
        UrlResourceResponse urlResourceResponse2 = new UrlResourceResponse(this.$request);
        List<String> reqUrlList = this.$request.getReqUrlList();
        ResourceParallelLoader resourceParallelLoader = this.this$0;
        List<c> list = this.$cacheLoaders;
        ArrayList arrayList = new ArrayList(s.m(reqUrlList));
        for (String str : reqUrlList) {
            z zVar = resourceParallelLoader.a;
            ResourceParallelLoader$loadResources$2$loadJobs$1$1 resourceParallelLoader$loadResources$2$loadJobs$1$1 = new ResourceParallelLoader$loadResources$2$loadJobs$1$1(resourceParallelLoader, list, str, urlResourceResponse2, null);
            CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
            kotlin.coroutines.h hVarC = CoroutineContextKt.c(e0Var, zVar);
            q1 q1Var = coroutineStart.isLazy() ? new q1(hVarC, resourceParallelLoader$loadResources$2$loadJobs$1$1) : new k0(hVarC, true);
            coroutineStart.invoke(resourceParallelLoader$loadResources$2$loadJobs$1$1, q1Var, q1Var);
            arrayList.add(q1Var);
        }
        this.L$0 = urlResourceResponse2;
        this.label = 1;
        if (arrayList.isEmpty()) {
            objP = EmptyList.INSTANCE;
        } else {
            i1[] i1VarArr = (j0[]) arrayList.toArray(new j0[0]);
            kotlinx.coroutines.c cVar = new kotlinx.coroutines.c(i1VarArr);
            kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(this));
            jVar.r();
            int length = i1VarArr.length;
            kotlinx.coroutines.c.a[] aVarArr = new kotlinx.coroutines.c.a[length];
            for (int i2 = 0; i2 < length; i2++) {
                i1 i1Var = i1VarArr[i2];
                i1Var.start();
                kotlinx.coroutines.c.a aVar = new kotlinx.coroutines.c.a(cVar, jVar);
                aVar.f = i1Var.y(aVar);
                kotlin.l lVar = kotlin.l.a;
                aVarArr[i2] = aVar;
            }
            kotlinx.coroutines.c.b bVar = new kotlinx.coroutines.c.b(aVarArr);
            for (int i3 = 0; i3 < length; i3++) {
                kotlinx.coroutines.c.a aVar2 = aVarArr[i3];
                aVar2.getClass();
                kotlinx.coroutines.c.a.h.set(aVar2, bVar);
            }
            if (kotlinx.coroutines.j.g.get(jVar) instanceof v1) {
                jVar.t(bVar);
            } else {
                bVar.f();
            }
            objP = jVar.p();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return objP == coroutineSingletons ? coroutineSingletons : urlResourceResponse2;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super UrlResourceResponse> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1250599977") ? iSurgeon.surgeon$dispatch("1250599977", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
    }
}
