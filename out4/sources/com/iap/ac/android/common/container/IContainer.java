package com.iap.ac.android.common.container;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iap.ac.android.common.container.auth.IContainerAuth;
import com.iap.ac.android.common.container.event.IContainerListener;
import com.iap.ac.android.common.container.interceptor.BridgeInterceptor;
import com.iap.ac.android.common.container.js.plugin.BaseJSPlugin;
import com.iap.ac.android.common.container.model.ContainerParams;
import com.iap.ac.android.common.container.plugin.BaseContainerPlugin;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IContainer {
    IContainerAuth getContainerAuth();

    boolean isJSAPIRegistered(@NonNull String str);

    boolean isMiniProgram(@NonNull String str);

    void registerJSAPIInterceptor(@NonNull String str, @NonNull BridgeInterceptor bridgeInterceptor);

    void registerJSAPIPlugin(BaseJSPlugin baseJSPlugin);

    boolean registerPlugin(BaseContainerPlugin baseContainerPlugin);

    void setProvider(String str, Object obj);

    void startContainer(Context context, ContainerParams containerParams);

    void startContainer(Context context, ContainerParams containerParams, IContainerListener iContainerListener);

    void startContainer(Context context, String str);

    void startContainer(Context context, String str, IContainerListener iContainerListener);

    void unregisterJSAPIInterceptor(@NonNull String str);

    void unregisterJSAPIPlugin(BaseJSPlugin baseJSPlugin);

    void unregisterPlugin(BaseContainerPlugin baseContainerPlugin);
}
