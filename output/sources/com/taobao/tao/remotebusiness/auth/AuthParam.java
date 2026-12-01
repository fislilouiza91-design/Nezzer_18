package com.taobao.tao.remotebusiness.auth;

import androidx.fragment.app.a;
import aq0.a0;
import com.braintreepayments.api.c3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AuthParam {
    public String apiInfo;
    public String bizParam;
    public String failInfo;
    public String openAppKey;
    public boolean showAuthUI;

    public AuthParam(String str, String str2, boolean z12) {
        this.openAppKey = "DEFAULT_AUTH";
        if (c3.e(str)) {
            this.openAppKey = str;
        }
        this.bizParam = str2;
        this.showAuthUI = z12;
    }

    public String toString() {
        StringBuilder sbA = a.a(64, "AuthParam{ openAppKey=");
        sbA.append(this.openAppKey);
        sbA.append(", bizParam=");
        sbA.append(this.bizParam);
        sbA.append(", showAuthUI=");
        sbA.append(this.showAuthUI);
        sbA.append(", apiInfo=");
        sbA.append(this.apiInfo);
        sbA.append(", failInfo=");
        return a0.b(sbA, this.failInfo, "}");
    }
}
