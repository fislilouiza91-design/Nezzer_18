package com.aliexpress.aepageflash.cache;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.IPageFlash;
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
@DebugMetadata(c = "com.aliexpress.aepageflash.cache.DiskCacheTool$getLocalDataFromDisk$2", f = "DiskCacheTool.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DiskCacheTool$getLocalDataFromDisk$2 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super CacheItem>, Object> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $key;
    final /* synthetic */ IPageFlash $pageFlash;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskCacheTool$getLocalDataFromDisk$2(IPageFlash iPageFlash, Context context, String str, kotlin.coroutines.e eVar) {
        super(2, eVar);
        this.$pageFlash = iPageFlash;
        this.$context = context;
        this.$key = str;
    }

    @NotNull
    public final kotlin.coroutines.e<l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-642548807")) {
            return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("-642548807", new Object[]{this, obj, eVar});
        }
        i.f(eVar, "completion");
        return new DiskCacheTool$getLocalDataFromDisk$2(this.$pageFlash, this.$context, this.$key, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-125296843") ? iSurgeon.surgeon$dispatch("-125296843", new Object[]{this, obj, obj2}) : create(obj, (kotlin.coroutines.e) obj2).invokeSuspend(l.a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        f lruDiskCacheWrapper;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684968013")) {
            return iSurgeon.surgeon$dispatch("1684968013", new Object[]{this, obj});
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        try {
            IPageFlash iPageFlash = this.$pageFlash;
            File fileB = (iPageFlash == null || (lruDiskCacheWrapper = iPageFlash.getLruDiskCacheWrapper(this.$context)) == null) ? null : lruDiskCacheWrapper.b(this.$key);
            if (fileB != null && fileB.exists()) {
                FileInputStream fileInputStream = new FileInputStream(fileB);
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                Object object = objectInputStream.readObject();
                if (!(object instanceof CacheItem)) {
                    object = null;
                }
                CacheItem cacheItem = (CacheItem) object;
                objectInputStream.close();
                fileInputStream.close();
                return cacheItem;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }
}
