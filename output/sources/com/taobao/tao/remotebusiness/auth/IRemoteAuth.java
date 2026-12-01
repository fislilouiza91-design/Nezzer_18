package com.taobao.tao.remotebusiness.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IRemoteAuth {
    void authorize(String str, String str2, String str3, boolean z12, AuthListener authListener);

    String getAuthToken();

    boolean isAuthInfoValid();

    boolean isAuthorizing();
}
