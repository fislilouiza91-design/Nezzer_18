package com.aliexpress.adc.cache.upr.config;

import com.aliexpress.adc.cache.upr.pojo.JSServiceResult;
import com.aliexpress.adc.cache.upr.pojo.PageCSSConfig;
import com.aliexpress.adc.cache.upr.pojo.PageConfigResult;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    @Nullable
    PageConfigResult a(@NotNull c cVar, @NotNull List<String> list, @NotNull List<String> list2, boolean z);

    @Nullable
    JSServiceResult b(@NotNull c cVar);

    @Nullable
    PageCSSConfig c(@NotNull c cVar);

    void init();
}
