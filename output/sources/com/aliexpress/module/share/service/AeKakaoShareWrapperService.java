package com.aliexpress.module.share.service;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0015Jo\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/module/share/service/AeKakaoShareWrapperService;", "", "Landroid/content/Context;", "context", "", "imageUrl", "shareTitle", "productPrice", "currencyUnit", "currencyUnitPosition", "shareTip", "buttonName", "url", "Lcom/aliexpress/module/share/service/AeKakaoShareWrapperService$KakaoShareCallback;", "callback", "Lkotlin/l;", FirebaseAnalytics.Event.SHARE, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/share/service/AeKakaoShareWrapperService$KakaoShareCallback;)V", "appKey", "initApplication", "(Landroid/content/Context;Ljava/lang/String;)V", "KakaoShareCallback", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AeKakaoShareWrapperService {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/share/service/AeKakaoShareWrapperService$KakaoShareCallback;", "", "Lkotlin/l;", "onSuccess", "()V", "onFailure", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface KakaoShareCallback {
        void onFailure();

        void onSuccess();
    }

    void initApplication(@NotNull Context context, @NotNull String appKey);

    void share(@NotNull Context context, @Nullable String imageUrl, @Nullable String shareTitle, @Nullable String productPrice, @Nullable String currencyUnit, @Nullable String currencyUnitPosition, @Nullable String shareTip, @Nullable String buttonName, @Nullable String url, @NotNull KakaoShareCallback callback);
}
