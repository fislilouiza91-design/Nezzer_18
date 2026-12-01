package com.aliexpress.aepageflash.cache;

import com.aliexpress.aepageflash.track.PageFlashTrackUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface d {
    void a(@NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason);

    void b(@NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason);

    void c(double d);

    void d(@NotNull String str, @NotNull CacheItem cacheItem);

    void e(@NotNull String str, @NotNull PageFlashTrackUtil.DeleteCacheReason deleteCacheReason);

    @Nullable
    CacheItem get(@NotNull String str);

    int getCurrentSize();
}
