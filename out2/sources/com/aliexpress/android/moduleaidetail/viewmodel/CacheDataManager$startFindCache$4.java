package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaidetail.types.RenderDataType;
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
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$4", f = "CacheDataManager.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_MIDDLE_TIER_ERROR}, m = "invokeSuspend", n = {}, s = {})
public final class CacheDataManager$startFindCache$4 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ CacheDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDataManager$startFindCache$4(CacheDataManager cacheDataManager, kotlin.coroutines.e<? super CacheDataManager$startFindCache$4> eVar) {
        super(2, eVar);
        this.this$0 = cacheDataManager;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1728985977") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1728985977", new Object[]{this, obj, eVar}) : new CacheDataManager$startFindCache$4(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-92095169")) {
            return iSurgeon.surgeon$dispatch("-92095169", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.g.b(obj);
            CacheDataManager cacheDataManager = this.this$0;
            kotlin.coroutines.h hVar = cacheDataManager.d;
            CacheDataManager$startFindCache$4$batchDiskJson$1 cacheDataManager$startFindCache$4$batchDiskJson$1 = new CacheDataManager$startFindCache$4$batchDiskJson$1(cacheDataManager, null);
            this.label = 1;
            obj = kotlinx.coroutines.f.c(hVar, cacheDataManager$startFindCache$4$batchDiskJson$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
        }
        if (this.this$0.j(RenderDataType.BATCH_PRE_REQUEST_CACHE, (String) obj)) {
            return l.a;
        }
        this.this$0.i(FindCacheState.BATCH_PRE_REQUEST_CACHE_DISK);
        return l.a;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super l> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063806990") ? iSurgeon.surgeon$dispatch("2063806990", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
