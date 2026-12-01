package com.aliexpress.android.placeorder.viewmodel;

import android.app.Activity;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.placeorder.types.PageConfig;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface g {
    @NotNull
    d80.h a();

    @NotNull
    d80.g b();

    @NotNull
    PageConfig c();

    @NotNull
    Map<String, Object> d();

    @Nullable
    ke.f e();

    @Nullable
    JSONObject f();

    @Nullable
    Activity getActivity();
}
