package com.aliexpress.aepageflash.cache;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lcom/aliexpress/aepageflash/cache/CacheItem;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(c = "com.aliexpress.aepageflash.cache.DiskCacheTool$getDiskCache$2", f = "DiskCacheTool.kt", i = {0}, l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR}, m = "invokeSuspend", n = {"$this$withLock$iv"}, s = {"L$0"})
public final class DiskCacheTool$getDiskCache$2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super CacheItem>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ String $bizCode;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $key;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskCacheTool$getDiskCache$2(Context context, String str, String str2, kotlin.coroutines.e eVar) {
        super(2, eVar);
        this.$context = context;
        this.$bizCode = str;
        this.$key = str2;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1534552670")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-1534552670", new Object[]{this, obj, eVar});
        }
        i.f(eVar, "completion");
        return new DiskCacheTool$getDiskCache$2(this.$context, this.$bizCode, this.$key, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "809762974") ? iSurgeon.surgeon$dispatch("809762974", new Object[]{this, obj, obj2}) : create(obj, (kotlin.coroutines.e) obj2).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        kotlinx.coroutines.sync.a aVar;
        CacheItem cacheItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093761156")) {
            return iSurgeon.surgeon$dispatch("1093761156", new Object[]{this, obj});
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
                File file = new File(new File(this.$context.getCacheDir(), "page_flash_cache" + this.$bizCode), this.$key);
                if (file.exists()) {
                    file.setLastModified(System.currentTimeMillis());
                    FileInputStream fileInputStream = new FileInputStream(file);
                    ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                    Object object = objectInputStream.readObject();
                    if (!(object instanceof CacheItem)) {
                        object = null;
                    }
                    cacheItem = (CacheItem) object;
                    objectInputStream.close();
                    fileInputStream.close();
                    if (cacheItem != null) {
                        cacheItem.toString();
                    }
                } else {
                    cacheItem = null;
                }
                return cacheItem;
            } finally {
                aVar.b((Object) null);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
