package com.taobao.wireless.security.sdk.datacollection;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "main")
@Deprecated
public interface IDataCollectionComponent extends IComponent {
    @Deprecated
    String getEncryptedDevAndEnvInfo(int i12, String str);

    String getNick();

    String getNickEx(int i12);

    boolean setNick(String str);

    boolean setNickEx(int i12, String str);
}
