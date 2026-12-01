package com.alibaba.snsauth.user.pojo;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SnsVerifyResult implements Serializable {
    public String bizToken;
    public String channel;
    public String channelType;
    public ExtensionMap extensionMap;
    public String identityResult;

    public static class ExtensionMap implements Serializable {
        public String oauthEmail;
        public String oauthUserId;
    }
}
