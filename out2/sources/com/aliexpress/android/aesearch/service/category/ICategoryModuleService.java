package com.aliexpress.android.aesearch.service.category;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/android/aesearch/service/category/ICategoryModuleService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "pageKey", "selectedTab", "Lkotlin/l;", "categoryPreRequest", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "takePreloadedData", "(Ljava/lang/String;)Lcom/alibaba/fastjson/JSONObject;", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ICategoryModuleService extends c {
    public abstract void categoryPreRequest(@NotNull Context context, @NotNull String pageKey, @NotNull String selectedTab);

    @Nullable
    public abstract JSONObject takePreloadedData(@NotNull String pageKey);
}
