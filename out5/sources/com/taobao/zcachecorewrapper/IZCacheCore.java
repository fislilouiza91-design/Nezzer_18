package com.taobao.zcachecorewrapper;

import com.taobao.zcachecorewrapper.model.AppInfo;
import com.taobao.zcachecorewrapper.model.Error;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public interface IZCacheCore {

    public interface AppInfoCallback {
        void onReceive(AppInfo appInfo, Error error);
    }

    public interface UpdateCallback {
        void finish(String str, Error error);
    }
}
