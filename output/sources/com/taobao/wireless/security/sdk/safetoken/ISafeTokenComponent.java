package com.taobao.wireless.security.sdk.safetoken;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "main")
public interface ISafeTokenComponent extends IComponent {
    byte[] decryptWithToken(String str, byte[] bArr, int i12);

    byte[] encryptWithToken(String str, byte[] bArr, int i12);

    byte[] getOtp(String str, int i12, String[] strArr, byte[][] bArr);

    boolean isTokenExisted(String str);

    void removeToken(String str);

    boolean saveToken(String str, String str2, String str3, int i12);

    String signWithToken(String str, byte[] bArr, int i12);
}
