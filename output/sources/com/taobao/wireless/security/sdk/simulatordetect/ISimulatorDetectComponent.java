package com.taobao.wireless.security.sdk.simulatordetect;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.taobao.wireless.security.sdk.IComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@InterfacePluginInfo(pluginName = "securitybody")
@Deprecated
public interface ISimulatorDetectComponent extends IComponent {
    boolean isSimulator();
}
