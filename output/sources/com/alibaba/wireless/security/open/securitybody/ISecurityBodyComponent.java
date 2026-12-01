package com.alibaba.wireless.security.open.securitybody;

import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.IComponent;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@InterfacePluginInfo(pluginName = "securitybody")
@Deprecated
public interface ISecurityBodyComponent extends IComponent {
    boolean enterRiskScene(int i12, HashMap<String, Object> map) throws SecException;

    String getSecurityBodyDataEx(String str, String str2, String str3, HashMap<String, String> map, int i12, int i13) throws SecException;

    String getSecurityBodyDataEx(String str, HashMap<String, String> map, int i12, int i13) throws SecException;

    boolean leaveRiskScene(int i12) throws SecException;
}
