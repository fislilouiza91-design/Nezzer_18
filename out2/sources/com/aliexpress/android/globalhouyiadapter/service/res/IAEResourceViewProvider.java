package com.aliexpress.android.globalhouyiadapter.service.res;

import android.app.Activity;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/globalhouyiadapter/service/res/IAEResourceViewProvider;", InitSecurityBridge.BLANK_STRING, "Landroid/app/Activity;", "activity", InitSecurityBridge.BLANK_STRING, "forceUpdate", "Lcom/aliexpress/android/globalhouyiadapter/service/res/IFetchResourceCallback;", "callback", "Lkotlin/l;", "fetchResourcePositionViewForClass", "(Landroid/app/Activity;ZLcom/aliexpress/android/globalhouyiadapter/service/res/IFetchResourceCallback;)V", "isShow", "toggleResourcePositionViewStatus", "(Z)V", "Lcom/alibaba/fastjson/JSONObject;", "params", "isSameResourcePositionView", "(Lcom/alibaba/fastjson/JSONObject;)Z", "global-houyi-adapter-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface IAEResourceViewProvider {
    void fetchResourcePositionViewForClass(@NotNull Activity activity, boolean forceUpdate, @Nullable IFetchResourceCallback callback);

    boolean isSameResourcePositionView(@Nullable JSONObject params);

    void toggleResourcePositionViewStatus(boolean isShow);
}
