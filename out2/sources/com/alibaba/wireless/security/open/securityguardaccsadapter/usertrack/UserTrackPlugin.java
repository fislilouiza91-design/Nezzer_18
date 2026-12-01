package com.alibaba.wireless.security.open.securityguardaccsadapter.usertrack;

import com.ut.mini.module.plugin.UTPlugin;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UserTrackPlugin extends UTPlugin {
    private static final boolean DEBUG = false;
    private static final String TAG = "UserTrackPlugin";
    private final IUserTrackPlugin mUserTrackPlugin;

    public UserTrackPlugin(IUserTrackPlugin iUserTrackPlugin) {
        this.mUserTrackPlugin = iUserTrackPlugin;
    }

    public int[] getAttentionEventIds() {
        return this.mUserTrackPlugin.getAttentionEventIds();
    }

    public String getPluginName() {
        return this.mUserTrackPlugin.getPluginName();
    }

    public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4) {
        return this.mUserTrackPlugin.onEventDispatch(str, i, str2, str3, str4);
    }

    public Map<String, String> onEventDispatch(String str, int i, String str2, String str3, String str4, Map<String, String> map) {
        return this.mUserTrackPlugin.onEventDispatchExt(str, i, str2, str3, str4, map);
    }
}
