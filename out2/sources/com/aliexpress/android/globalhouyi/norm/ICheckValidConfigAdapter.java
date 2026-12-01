package com.aliexpress.android.globalhouyi.norm;

import com.aliexpress.android.globalhouyi.layermanager.PopRequest;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface ICheckValidConfigAdapter {
    void onCheckFailed(PopRequest popRequest, String str);

    void onCheckFailed(PopRequest popRequest, String str, Map<String, String> map);

    void onCheckFailed(BaseConfigItem baseConfigItem, String str);

    void onCheckPassed(BaseConfigItem baseConfigItem);
}
