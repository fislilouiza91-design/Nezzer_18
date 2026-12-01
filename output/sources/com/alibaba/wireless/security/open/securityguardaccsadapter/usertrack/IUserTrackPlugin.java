package com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface IUserTrackPlugin {
    int[] getAttentionEventIds();

    String getPluginName();

    Map<String, String> onEventDispatch(String str, int i12, String str2, String str3, String str4);

    Map<String, String> onEventDispatchExt(String str, int i12, String str2, String str3, String str4, Map<String, String> map);
}
