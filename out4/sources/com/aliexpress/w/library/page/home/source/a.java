package com.aliexpress.w.library.page.home.source;

import androidx.lifecycle.LiveData;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface a extends com.aliexpress.w.library.page.base.e {
    @NotNull
    LiveData<yd1.a<lt.c>> a(@NotNull Map<String, String> map);

    @NotNull
    LiveData<yd1.a<lt.c>> b(@NotNull IDMComponent iDMComponent, @NotNull Map<String, String> map);
}
