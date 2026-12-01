package com.alibaba.wireless.security.open.datacollection;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@InterfacePluginInfo(pluginName = "main")
@Deprecated
public interface IDataCollectionComponent extends IComponent {
    String getNick();

    boolean setNick(String str);
}
