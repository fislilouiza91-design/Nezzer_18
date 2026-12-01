package com.aliexpress.android.globalhouyiadapter.service;

import android.app.Activity;
import android.app.Application;
import android.view.View;
import android.view.ViewParent;
import b61.b;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.globalhouyiadapter.service.customized.ISearchService;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.globalhouyiadapter.service.res.IAEResourceViewProvider;
import com.aliexpress.android.globalhouyiadapter.service.res.IFetchResourceCallback;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class IGlobalHouyiFacadeService extends c {
    public abstract void asyncFetchData(b bVar);

    public abstract void clearFatigueInDebugMode();

    public abstract boolean enableGlobalHouyiSDK();

    public abstract IAEResourceViewProvider fetchResourcePositionViewForClass(Activity activity, boolean z, IFetchResourceCallback iFetchResourceCallback);

    public abstract void forbiddenAllPopInDebugMode(boolean z);

    public abstract com.alibaba.aliexpress.masonry.track.visibility.c getFragmentVisibilityObserver();

    public abstract void getPopPureView(Activity activity, String str, double d, Map<String, String> map, AEPopLayerPureViewCallback aEPopLayerPureViewCallback);

    public abstract void getPopPureView(Activity activity, String str, double d, Map<String, String> map, String str2, AEPopLayerPureViewCallback aEPopLayerPureViewCallback);

    public abstract void getRebateCodeActivity(IGlobalHouyiSearchImgResultCallback iGlobalHouyiSearchImgResultCallback);

    public abstract View getSearchSnackbarImmediately();

    public abstract void initialize(Application application);

    public abstract boolean instanceOfPopLayerWebView(ViewParent viewParent);

    public abstract boolean isForbiddenAllPopInDebugMode();

    public abstract boolean isPoplayerShowing();

    public abstract void log(String str, String str2, Object... objArr);

    public abstract void onSearchDestroyed();

    public abstract void openDebugTool();

    public abstract void popxListUpdateRequest(Activity activity, Map<String, String> map);

    public abstract void printTrace(String str, Throwable th);

    public abstract void processDataAndTriggerImmediatelyForSOG(BusinessResult businessResult);

    public abstract void processIncrementActivitiesAndTriggerImmediately(JSONObject jSONObject);

    public abstract void processIncrementActivitiesAndTriggerImmediatelyForSearch(JSONObject jSONObject, ISearchService.IAddonViewListener iAddonViewListener);

    public abstract void runtimePullRequest(Activity activity, Map<String, String> map);

    public abstract void showFloatNotice(String str);

    public abstract void showPop(Activity activity, Map<String, String> map);

    public abstract void showPop(AEBasicFragment aEBasicFragment, String str, String str2, boolean z);

    @Deprecated
    public abstract void showPopByCacheServiceKey(Activity activity, String str);

    public abstract void showPopLayerByData(Activity activity, String str, IFetchResourceCallback iFetchResourceCallback);

    @Deprecated
    public abstract boolean showPopLayerByData(Activity activity, String str);

    public abstract void showWebPop(Activity activity, Map<String, String> map);

    public abstract void showWebPop(Activity activity, Map<String, String> map, String str);
}
