package com.aliexpress.module.push.service.subscribe;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/module/push/service/subscribe/SubscribeCallback;", "Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;", "", "result", "Lkotlin/l;", "onSuc", "(Ljava/lang/String;)V", "errorCode", "errorMsg", "onFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface SubscribeCallback extends CallbackHolder {
    void onFailed(@NotNull String errorCode, @Nullable String errorMsg);

    void onSuc(@NotNull String result);
}
