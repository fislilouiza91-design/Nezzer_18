package com.aliexpress.module.widget.api;

import com.alibaba.droid.ripper.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class IWidgetService extends c {

    public interface a {
        void a(boolean z12);

        void onFailed(int i12, String str);
    }

    public abstract boolean isInstallSupport(String str);

    public abstract void isInstallSupportWithAB(String str, String str2, a aVar);

    public abstract boolean isWidgetCodeInstalled();

    public abstract boolean isWidgetInstalled(String str);
}
