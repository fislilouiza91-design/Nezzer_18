package com.iap.ac.android.common.account;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IOAuthService {
    boolean isAuthorized();

    void notifyOAuthLogin(String str, IOAuthLoginCallback iOAuthLoginCallback);

    void notifyOAuthLogout();

    void registerOAuthEventObserver(OAuthObserver oAuthObserver);

    void unregisterAllOAuthEventObservers();

    void unregisterOAuthEventObserver(OAuthObserver oAuthObserver);
}
