package com.taobao.wireless.security.sdk.staticdatastore;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "main")
public interface IStaticDataStoreComponent extends IComponent {
    String getAppKeyByIndex(int i12);

    String getExtraData(String str);

    int getKeyType(String str);
}
