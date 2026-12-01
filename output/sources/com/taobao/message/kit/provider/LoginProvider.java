package com.taobao.message.kit.provider;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface LoginProvider {
    boolean checkSessionValid(String str);

    @NonNull
    int getAccountType(String str);

    String getIdentifier();

    String getMasterUserId(String str);

    String getNick(String str);

    String getSellerId(String str);

    String getUserId(String str);

    boolean isLogin(String str);

    void login(boolean z12);
}
