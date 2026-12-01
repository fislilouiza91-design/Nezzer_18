package com.aliexpress.component.ship.service;

import android.content.Context;
import androidx.annotation.MainThread;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import he0.a;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001a2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/component/ship/service/IShippingService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "bizScene", "Lhe0/a;", "shippingCallback", "Lhe0/b;", "getShippingViewEngine", "(Landroid/content/Context;ILhe0/a;)Lhe0/b;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "renderParams", "Lb61/b;", "cb", "Lkotlin/l;", "calculateFreightV2", "(Ljava/util/Map;Lb61/b;)V", "Lcom/alibaba/fastjson/JSONObject;", "rawJson", "Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", "parseSelectedShipping", "(Lcom/alibaba/fastjson/JSONObject;)Lcom/aliexpress/component/ship/service/pojo/SelectedShippingInfo;", InitSecurityBridge.BLANK_STRING, "parseShippingDataList", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/util/List;", "parseSelectedShippingCode", "(Lcom/alibaba/fastjson/JSONObject;)Ljava/lang/String;", "component-ship_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@MainThread
public abstract class IShippingService extends c {
    public abstract void calculateFreightV2(@NotNull Map<String, String> renderParams, @NotNull b cb);

    @NotNull
    public abstract he0.b getShippingViewEngine(@NotNull Context context, int bizScene, @NotNull a shippingCallback);

    @Nullable
    public abstract SelectedShippingInfo parseSelectedShipping(@Nullable JSONObject rawJson);

    @Nullable
    public abstract String parseSelectedShippingCode(@Nullable JSONObject rawJson);

    @NotNull
    public abstract List<SelectedShippingInfo> parseShippingDataList(@Nullable JSONObject rawJson);
}
