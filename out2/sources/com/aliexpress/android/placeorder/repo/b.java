package com.aliexpress.android.placeorder.repo;

import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.placeorder.types.AsyncRefreshParams;
import com.aliexpress.android.placeorder.types.RenderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderParams;
import com.aliexpress.android.placeorder.types.SubmitOrderResult;
import com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleAddrInfoFilled$2;
import com.aliexpress.android.placeorder.usecase.DialogLifecycleManager$handleCpfContinue$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$handleAsyncRefreshStream$3;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageNormal$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$1;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$2;
import com.aliexpress.android.placeorder.viewmodel.PlaceOrderViewModel$loadPageStream$3;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    void a(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageNormal$1 placeOrderViewModel$loadPageNormal$1);

    void b(@NotNull SubmitOrderParams submitOrderParams, @NotNull kv1.l<? super Result<? extends SubmitOrderResult>, kotlin.l> lVar);

    void c(@NotNull RenderParams renderParams, @NotNull PlaceOrderViewModel$loadPageStream$1 placeOrderViewModel$loadPageStream$1, @NotNull PlaceOrderViewModel$loadPageStream$2 placeOrderViewModel$loadPageStream$2, @NotNull PlaceOrderViewModel$loadPageStream$3 placeOrderViewModel$loadPageStream$3);

    void d(long j, @NotNull String str, @NotNull DialogLifecycleManager$handleCpfContinue$2 dialogLifecycleManager$handleCpfContinue$2);

    void e(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$1 placeOrderViewModel$handleAsyncRefreshStream$1, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$2 placeOrderViewModel$handleAsyncRefreshStream$2, @NotNull PlaceOrderViewModel$handleAsyncRefreshStream$3 placeOrderViewModel$handleAsyncRefreshStream$3);

    void f(@NotNull AsyncRefreshParams asyncRefreshParams, @NotNull kv1.l<? super Result<j<JSONObject>>, kotlin.l> lVar);

    void g(@Nullable Long l, @Nullable String str, @NotNull String str2, @NotNull DialogLifecycleManager$handleAddrInfoFilled$2 dialogLifecycleManager$handleAddrInfoFilled$2);
}
