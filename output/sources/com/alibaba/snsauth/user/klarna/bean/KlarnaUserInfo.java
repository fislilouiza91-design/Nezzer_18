package com.alibaba.snsauth.user.klarna.bean;

import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class KlarnaUserInfo extends BaseSnsUserInfo implements Serializable {
    private static final long serialVersionUID = -890367139742078890L;
    public String codeVerifier;
    public String oidcAuthorizationCode;
    public String oidcRedirectUri;
    public String oidcState;
}
