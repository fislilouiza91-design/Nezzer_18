package com.aliexpress.android.aehome.page.repo;

import com.alibaba.fastjson.JSONObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface i {
    void a(@NotNull JSONObject jSONObject, @NotNull String str);

    void onError(@NotNull String str, @Nullable String str2);

    void onFinish();
}
