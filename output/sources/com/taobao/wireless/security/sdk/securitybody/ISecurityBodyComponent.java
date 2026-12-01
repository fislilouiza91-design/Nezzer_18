package com.taobao.wireless.security.sdk.securitybody;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "securitybody")
@Deprecated
public interface ISecurityBodyComponent extends IComponent {
    String getSecurityBodyData(String str);

    String getSecurityBodyData(String str, String str2);

    String getSecurityBodyDataEx(String str, String str2, int i12);

    boolean initSecurityBody(String str);

    boolean putUserActionRecord(String str, String str2, float f12, float f13);

    boolean putUserTrackRecord(String str);

    void setSecurityBodyServer(int i12);
}
