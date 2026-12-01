package com.aliexpress.android.aesearch.service.recommend;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import lz.e;
import lz.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/aesearch/service/recommend/IRecommendModuleService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", InitSecurityBridge.BLANK_STRING, "bizType", "Llz/f;", "hostCallback", "Llz/e;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Ljava/lang/String;Llz/f;)Llz/e;", "spmUrl", InitSecurityBridge.BLANK_STRING, "Lcom/alibaba/fastjson/JSONObject;", "buildInitialRequestParams", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Landroid/content/Context;", "context", InitSecurityBridge.BLANK_STRING, "Lcom/aliexpress/anc/core/container/pojo/IAncItemModel;", "loadSnapshotData", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class IRecommendModuleService extends c {
    public static /* synthetic */ Map buildInitialRequestParams$default(IRecommendModuleService iRecommendModuleService, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildInitialRequestParams");
        }
        if ((i & 2) != 0) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        return iRecommendModuleService.buildInitialRequestParams(str, str2);
    }

    @NotNull
    public abstract Map<String, JSONObject> buildInitialRequestParams(@NotNull String bizType, @NotNull String spmUrl);

    @NotNull
    public abstract e createBridge(@NotNull AEBasicFragment fragment, @NotNull String bizType, @NotNull f hostCallback);

    @NotNull
    public abstract List<IAncItemModel> loadSnapshotData(@NotNull Context context, @NotNull String bizType);
}
