package com.aliexpress.adc.module.service;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import as.g;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0015\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\"\u0010#J%\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b'\u0010(J%\u0010+\u001a\u00020\u00112\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010\u0014\u001a\u00020\u0004H&¢\u0006\u0004\b+\u0010,J%\u0010.\u001a\u00020\u00112\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010-\u001a\u00020\u0004H&¢\u0006\u0004\b.\u0010,J?\u00103\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0006H'¢\u0006\u0004\b7\u00108J#\u0010<\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b<\u0010=J#\u0010>\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b>\u0010=J#\u0010?\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010;\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b?\u0010=¨\u0006@"}, d2 = {"Lcom/aliexpress/adc/module/service/IAdcService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, DialogData.ActionBtn.ACTION_URL, InitSecurityBridge.BLANK_STRING, "isAdcContainer", "(Ljava/lang/String;)Z", "Landroidx/fragment/app/Fragment;", "fragment", "getCurrentUrl", "(Landroidx/fragment/app/Fragment;)Ljava/lang/String;", "reload", "(Landroidx/fragment/app/Fragment;)Z", InitSecurityBridge.BLANK_STRING, "param", "Lkotlin/l;", "setPreloadForHomeTab", "(Ljava/lang/String;Ljava/util/Map;)V", "sceneType", "startPreRender", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", InitSecurityBridge.BLANK_STRING, "expireTime", "dataPrefetchStart", "(Ljava/lang/String;Ljava/lang/Long;)V", "dataPrefetchClear", "(Ljava/lang/String;)V", "Lcom/alibaba/fastjson/JSONObject;", "extraParams", "getFragment", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Landroidx/fragment/app/Fragment;", CategoryAheDispatchEventHandler.KEY_EVENT_NAME, "postGlobalEvent", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "getAdcActivityIntent", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", InitSecurityBridge.BLANK_STRING, "urlList", "startPrefetchPages", "(Ljava/util/List;Ljava/lang/String;)V", "bizName", "startDownloadResource", InitSecurityBridge.BLANK_STRING, "heightRatio", "showTitle", "showClose", "openBottomSheet", "(Landroid/content/Context;Ljava/lang/String;FLjava/lang/Boolean;Ljava/lang/Boolean;)V", "key", "defaultValue", "getConfig", "(Ljava/lang/String;Z)Z", "Las/g;", "webView", "obj", "sendClickTrack", "(Las/g;Lcom/alibaba/fastjson/JSONObject;)V", "sendPageEnterTrack", "sendExposeTrack", "module-adc-service_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class IAdcService extends c {
    public static /* synthetic */ void dataPrefetchStart$default(IAdcService iAdcService, String str, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dataPrefetchStart");
        }
        if ((i & 2) != 0) {
            l = 0L;
        }
        iAdcService.dataPrefetchStart(str, l);
    }

    public static /* synthetic */ void openBottomSheet$default(IAdcService iAdcService, Context context, String str, float f, Boolean bool, Boolean bool2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openBottomSheet");
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        iAdcService.openBottomSheet(context, str, f, bool, bool2);
    }

    public abstract void dataPrefetchClear(@NotNull String url);

    public abstract void dataPrefetchStart(@NotNull String url, @Nullable Long expireTime);

    @Nullable
    public abstract Intent getAdcActivityIntent(@Nullable Context context, @Nullable String url);

    @Deprecated(message = "临时方法，后续会移除")
    public abstract boolean getConfig(@NotNull String key, boolean defaultValue);

    @Nullable
    public abstract String getCurrentUrl(@NotNull Fragment fragment);

    @NotNull
    public abstract Fragment getFragment(@NotNull String url, @Nullable JSONObject extraParams);

    public abstract boolean isAdcContainer(@NotNull String url);

    public abstract void openBottomSheet(@NotNull Context context, @NotNull String url, float heightRatio, @Nullable Boolean showTitle, @Nullable Boolean showClose);

    public abstract void postGlobalEvent(@NotNull String eventName, @Nullable JSONObject param);

    public abstract boolean reload(@NotNull Fragment fragment);

    public abstract void sendClickTrack(@Nullable g webView, @Nullable JSONObject obj);

    public abstract void sendExposeTrack(@Nullable g webView, @Nullable JSONObject obj);

    public abstract void sendPageEnterTrack(@Nullable g webView, @Nullable JSONObject obj);

    public abstract void setPreloadForHomeTab(@Nullable String url, @Nullable Map<String, String> param);

    public abstract void startDownloadResource(@NotNull List<String> urlList, @NotNull String bizName);

    public abstract void startPreRender(@Nullable String url, @Nullable String sceneType, @Nullable Map<String, String> param);

    public abstract void startPrefetchPages(@NotNull List<String> urlList, @NotNull String sceneType);
}
