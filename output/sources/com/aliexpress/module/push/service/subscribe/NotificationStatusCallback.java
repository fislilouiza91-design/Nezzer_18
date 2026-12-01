package com.aliexpress.module.push.service.subscribe;

import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/aliexpress/module/push/service/subscribe/NotificationStatusCallback;", "Lcom/aliexpress/module/push/service/subscribe/CallbackHolder;", "", "isEnabled", "Lkotlin/l;", "onStatusGet", "(Z)V", "module-push-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NotificationStatusCallback extends CallbackHolder {
    void onStatusGet(boolean isEnabled);
}
