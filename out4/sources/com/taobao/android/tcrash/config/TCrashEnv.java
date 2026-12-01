package com.taobao.android.tcrash.config;

import android.app.Application;
import android.text.TextUtils;
import com.taobao.android.tcrash.utils.RuntimeUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashEnv extends Properties {
    private final Application mContext;

    public TCrashEnv(Application application) {
        this.mContext = application;
    }

    public String appVersion() {
        String string = getString(Constants.APP_VERSION, "");
        return TextUtils.isEmpty(string) ? RuntimeUtils.appVersion(this.mContext) : string;
    }

    public Application context() {
        return this.mContext;
    }

    public String processName() {
        String string = getString(Constants.PROCESS_NAME, "");
        return TextUtils.isEmpty(string) ? RuntimeUtils.processName(this.mContext) : string;
    }
}
