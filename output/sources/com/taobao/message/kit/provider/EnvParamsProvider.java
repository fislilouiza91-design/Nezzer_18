package com.taobao.message.kit.provider;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface EnvParamsProvider {
    String getAppKey();

    Application getApplication();

    @NonNull
    String getAusBizType();

    long getBizCode();

    String getCountryCode();

    Context getLocalContext();

    String getMtopAccessKey();

    String getMtopAccessToken();

    @NonNull
    int getNamespace(String str);

    @NonNull
    Map<String, String> getRemoteApis();

    String getTTID();

    boolean isAppBackGround();

    boolean isDebug();

    boolean isDebuggerConnected();

    boolean isSeller();

    int pageSize();

    void setApplication(Application application);
}
