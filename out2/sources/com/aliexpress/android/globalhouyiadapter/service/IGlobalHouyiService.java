package com.aliexpress.android.globalhouyiadapter.service;

import android.app.Activity;
import android.app.Application;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.aliexpress.android.globalhouyiadapter.service.pojo.PopxListResult;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class IGlobalHouyiService extends c {

    public static final class Constant {
        public static final String TYPE_AHE = "ahe";
        public static final String TYPE_DINAMICX = "dinamicx";
        public static final String TYPE_WEBVIEW = "webview";
    }

    public abstract void clearFatigueInDebugMode();

    public abstract void clearFragmentPopTrace(@NonNull AEBasicFragment aEBasicFragment, @NonNull String str);

    @Nullable
    public abstract Activity getCurrentActivity();

    public abstract void getPopPureView(Activity activity, String str, double d, Map<String, String> map, AEPopLayerPureViewCallback aEPopLayerPureViewCallback);

    public abstract void getPopPureView(Activity activity, String str, double d, Map<String, String> map, String str2, AEPopLayerPureViewCallback aEPopLayerPureViewCallback);

    public abstract void initialize(Application application);

    public abstract boolean instanceOfPopLayerWebView(ViewParent viewParent);

    public abstract boolean isPoplayerShowing();

    public abstract void popxListUpdateRequest(Activity activity, Map<String, String> map);

    public abstract void processDataAndTriggerImmediately(PopxListResult popxListResult);

    public abstract com.alibaba.aliexpress.masonry.track.visibility.c requestPopLayerFragmentVisibilityCallBack();

    public abstract void runtimePullRequest(Activity activity, Map<String, String> map);

    public abstract void showFloatNotice(String str);

    public abstract void showHomePoplayer(Activity activity, boolean z);

    public abstract void showPopLayer(Activity activity, String str);

    public abstract void showPopLayer(Activity activity, Map<String, String> map);

    public abstract void showPopLayer(AEBasicFragment aEBasicFragment, String str, String str2, boolean z);

    public abstract void showPopLayerByData(Activity activity, String str, IFetchResourceCallback iFetchResourceCallback);

    public abstract void showPopLayerByUri(Activity activity, String str);

    public abstract void showPopLayerDirectly(Activity activity, String str, String str2);

    public abstract void showWebPopLayer(Activity activity, Map<String, String> map);

    public abstract void showWebPopLayer(Activity activity, Map<String, String> map, String str);

    public abstract void syncPopLayerRule(b bVar);

    public abstract void syncPopLayerRule(b bVar, boolean z);

    public abstract void triggerShakeAndWin();
}
