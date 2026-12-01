package com.aliexpress.module.push.service.subscribe;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/aliexpress/module/push/service/subscribe/AheSubscribeViewCallback;", "Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;", "Landroid/view/View;", "result", "Lkotlin/l;", "onSuc", "(Landroid/view/View;)V", "", "errorCode", "errorMsg", "onFailed", "(Ljava/lang/String;Ljava/lang/String;)V", "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AheSubscribeViewCallback extends CallbackHolder {
    void onFailed(@NotNull String errorCode, @Nullable String errorMsg);

    void onSuc(@Nullable View result);
}
