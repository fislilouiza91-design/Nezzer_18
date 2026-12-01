package com.iap.ac.android.common.account;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IUserInfoManager {
    String getOpenId();

    ACUserInfo getUserInfo();

    boolean setUserInfo(ACUserInfo aCUserInfo);
}
