package com.uc.webview.export;

import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public abstract class ServiceWorkerWebSettings {
    public abstract boolean getAllowContentAccess();

    public abstract boolean getAllowFileAccess();

    public abstract boolean getBlockNetworkLoads();

    public abstract int getCacheMode();

    public abstract void setAllowContentAccess(boolean z12);

    public abstract void setAllowFileAccess(boolean z12);

    public abstract void setBlockNetworkLoads(boolean z12);

    public abstract void setCacheMode(int i12);
}
