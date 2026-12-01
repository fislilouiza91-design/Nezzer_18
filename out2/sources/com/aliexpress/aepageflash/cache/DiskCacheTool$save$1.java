package com.aliexpress.aepageflash.cache;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(c = "com.aliexpress.aepageflash.cache.DiskCacheTool$save$1", f = "DiskCacheTool.kt", i = {0}, l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR}, m = "invokeSuspend", n = {"$this$withLock$iv"}, s = {"L$0"})
public final class DiskCacheTool$save$1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super l>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $bizCode;
    final /* synthetic */ Context $context;
    final /* synthetic */ CacheItem $item;
    final /* synthetic */ String $key;
    final /* synthetic */ int $maxFileCount;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskCacheTool$save$1(Context context, String str, int i, String str2, CacheItem cacheItem, kotlin.coroutines.e eVar) {
        super(2, eVar);
        this.$context = context;
        this.$bizCode = str;
        this.$maxFileCount = i;
        this.$key = str2;
        this.$item = cacheItem;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-86133777")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-86133777", new Object[]{this, obj, eVar});
        }
        i.f(eVar, "completion");
        return new DiskCacheTool$save$1(this.$context, this.$bizCode, this.$maxFileCount, this.$key, this.$item, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1868454805") ? iSurgeon.surgeon$dispatch("-1868454805", new Object[]{this, obj, obj2}) : create(obj, (kotlin.coroutines.e) obj2).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlinx.coroutines.sync.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139735767")) {
            return iSurgeon.surgeon$dispatch("139735767", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                g.b(obj);
                kotlinx.coroutines.sync.a aVar2 = c.a;
                this.L$0 = aVar2;
                this.label = 1;
                if (aVar2.a(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = aVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (kotlinx.coroutines.sync.a) this.L$0;
                g.b(obj);
            }
            try {
                kotlinx.coroutines.sync.b bVar = c.a;
                c.a(this.$context, this.$maxFileCount, this.$bizCode);
                File file = new File(this.$context.getCacheDir(), "page_flash_cache" + this.$bizCode);
                if (!file.exists()) {
                    file.mkdir();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, this.$key));
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(this.$item);
                objectOutputStream.close();
                fileOutputStream.close();
                l lVar = l.a;
                aVar.b((Object) null);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                aVar.b((Object) null);
                throw th;
            }
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
        return l.a;
    }
}
