package com.alibaba.wireless.security.open.lbsrisk;

import android.location.Location;
import com.alibaba.wireless.security.framework.InterfacePluginInfo;
import com.alibaba.wireless.security.open.SecException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@InterfacePluginInfo(pluginName = "securitybody")
@Deprecated
public interface ILBSRiskComponent {
    boolean clearLocationData() throws SecException;

    String getLocationData(int i12) throws SecException;

    boolean initLBSManager(HashMap<String, Object> map) throws SecException;

    boolean putLocationData(Location location) throws SecException;
}
