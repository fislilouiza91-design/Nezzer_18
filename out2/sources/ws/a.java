package ws;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @Nullable
    public final Object a(@Nullable String str, @Nullable String str2) {
        AVFSCache aVFSCacheCacheForModule;
        IAVFSCache fileCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1395273657")) {
            return iSurgeon.surgeon$dispatch("1395273657", new Object[]{this, str, str2});
        }
        if (str == null || str2 == null || (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(str)) == null || (fileCache = aVFSCacheCacheForModule.getFileCache()) == null) {
            return null;
        }
        return fileCache.objectForKey(str2);
    }

    public final void b(@Nullable String str, @Nullable String str2) {
        AVFSCache aVFSCacheCacheForModule;
        IAVFSCache fileCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1838899263")) {
            iSurgeon.surgeon$dispatch("1838899263", new Object[]{this, str, str2});
        } else {
            if (str == null || str2 == null || (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(str)) == null || (fileCache = aVFSCacheCacheForModule.getFileCache()) == null) {
                return;
            }
            fileCache.removeObjectForKey(str2);
        }
    }

    public final void c(@Nullable Object obj, @Nullable String str, @Nullable String str2) {
        AVFSCache aVFSCacheCacheForModule;
        IAVFSCache fileCache;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-361471319")) {
            iSurgeon.surgeon$dispatch("-361471319", new Object[]{this, str, str2, obj});
        } else {
            if (str == null || str2 == null || (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(str)) == null || (fileCache = aVFSCacheCacheForModule.getFileCache()) == null) {
                return;
            }
            fileCache.setObjectForKey(str2, obj);
        }
    }
}
