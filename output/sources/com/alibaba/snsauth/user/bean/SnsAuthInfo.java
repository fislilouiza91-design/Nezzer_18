package com.alibaba.snsauth.user.bean;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SnsAuthInfo implements Serializable {
    public String accessToken;
    public String email;
    public Map<String, String> extra;
    public String firstName;
    public String from;
    public String gender;
    public String lastName;
    public String snsTokenSecret;
    public String userId;
}
