package com.aliexpress.android.aeaicart.service;

import b61.b;
import com.alibaba.droid.ripper.c;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.task.task.async.a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b\u0014\u0010\u0006¨\u0006\u0017"}, d2 = {"Lcom/aliexpress/android/aeaicart/service/IAiCartDIService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "shouldHandle", "()Z", InitSecurityBridge.BLANK_STRING, "getShopCartCache", "()I", "count", "Lkotlin/l;", "setShopCartCache", "(I)V", "Lcom/aliexpress/service/task/task/async/a;", "taskManager", "Lb61/b;", "callback", "getShopcartCount", "(Lcom/aliexpress/service/task/task/async/a;Lb61/b;)V", "addToCartNeedLogin", "Companion", "a", "ae-ai-cart-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class IAiCartDIService extends c {

    @NotNull
    public static final String ADB_PROP_KEY = "debug.cart.new_repo";

    @NotNull
    public static final String EXPERIMENT_NAMESPACE = "ae_android_cart_config_2023";

    @NotNull
    public static final String KEY_USE_NEW_CART = "useNewCartRepo";

    public abstract boolean addToCartNeedLogin();

    public abstract int getShopCartCache();

    public abstract void getShopcartCount(@Nullable a taskManager, @Nullable b callback);

    public abstract void setShopCartCache(int count);

    public abstract boolean shouldHandle();
}
