package com.aliexpress.w.library.page.open.source;

import androidx.lifecycle.LiveData;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.bean.SmsResp;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface d {
    @NotNull
    LiveData<com.alibaba.arch.c<OpenWalletData>> b(@NotNull Map<String, String> map);

    @NotNull
    LiveData<com.alibaba.arch.c<SmsResp>> e(@NotNull Map<String, String> map);
}
