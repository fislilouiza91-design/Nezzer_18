package com.aliexpress.module.widget.service;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.aliexpress.module.widget.api.windvane.WidgetInfo;
import com.aliexpress.module.widget.service.bean.CoinResponse;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/module/widget/service/AEWidgetWrapperService;", "", "Lkotlin/l;", "initialize", "()V", "", "hasInitialize", "()Z", "recycle", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Lcom/aliexpress/module/widget/api/windvane/WidgetInfo;", "widgetInfo", "handleWidgetUpdateBroadcastEvent", "(Landroid/content/Intent;Lcom/aliexpress/module/widget/api/windvane/WidgetInfo;)V", "Landroid/app/Activity;", "widgetDispatcherActivity", "handleWidgetJumpEvent", "(Landroid/app/Activity;Landroid/content/Intent;)V", "handleWidgetDeletedBroadcastEvent", "(Landroid/content/Intent;)V", "handleWidgetReceiverBroadcastEvent", "requestData", "(Lcom/aliexpress/module/widget/api/windvane/WidgetInfo;)V", "Landroid/content/Context;", "context", "Lcom/aliexpress/module/widget/service/bean/CoinResponse;", "coinResponse", "showCountDownUI", "(Landroid/content/Context;Lcom/aliexpress/module/widget/service/bean/CoinResponse;)V", "widget-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface AEWidgetWrapperService {
    void handleWidgetDeletedBroadcastEvent(@NotNull Intent intent);

    void handleWidgetJumpEvent(@NotNull Activity widgetDispatcherActivity, @Nullable Intent intent);

    void handleWidgetReceiverBroadcastEvent(@NotNull Intent intent);

    void handleWidgetUpdateBroadcastEvent(@NotNull Intent intent, @NotNull WidgetInfo widgetInfo);

    boolean hasInitialize();

    void initialize();

    void recycle();

    void requestData(@NotNull WidgetInfo widgetInfo);

    void showCountDownUI(@Nullable Context context, @Nullable CoinResponse coinResponse);
}
