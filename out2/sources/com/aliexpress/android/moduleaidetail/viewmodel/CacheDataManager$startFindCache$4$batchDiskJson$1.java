package com.aliexpress.android.moduleaidetail.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", InitSecurityBridge.BLANK_STRING, "<anonymous>", "(Lkotlinx/coroutines/e0;)Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.aliexpress.android.moduleaidetail.viewmodel.CacheDataManager$startFindCache$4$batchDiskJson$1", f = "CacheDataManager.kt", i = {}, l = {SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_INIT_CONFIG_MODIFY_ERROR}, m = "invokeSuspend", n = {}, s = {})
public final class CacheDataManager$startFindCache$4$batchDiskJson$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super String>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    int label;
    final /* synthetic */ CacheDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDataManager$startFindCache$4$batchDiskJson$1(CacheDataManager cacheDataManager, kotlin.coroutines.e<? super CacheDataManager$startFindCache$4$batchDiskJson$1> eVar) {
        super(2, eVar);
        this.this$0 = cacheDataManager;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1769014225") ? (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1769014225", new Object[]{this, obj, eVar}) : new CacheDataManager$startFindCache$4$batchDiskJson$1(this.this$0, eVar);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1621708137")) {
            return iSurgeon.surgeon$dispatch("-1621708137", new Object[]{this, obj});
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
        d dVarB = this.this$0.b();
        c cVar = this.this$0.i;
        if (cVar == null) {
            return null;
        }
        this.label = 1;
        Object objB = dVarB.b(cVar, this);
        return objB == coroutineSingletons ? coroutineSingletons : objB;
    }

    @Nullable
    public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super String> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-711788186") ? iSurgeon.surgeon$dispatch("-711788186", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(l.a);
    }
}
