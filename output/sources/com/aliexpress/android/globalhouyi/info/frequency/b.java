package com.aliexpress.android.globalhouyi.info.frequency;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface b {
    void a();

    int checkConfigFrequencyInfo(BaseConfigItem baseConfigItem);

    void clearAll();

    void d();

    FrequencyManager.FrequencyInfo getFrequencyInfo(BaseConfigItem baseConfigItem);

    void putFrequencyInfos(List<BaseConfigItem> list, boolean z12);

    boolean updateConfigFrequencyInfo(BaseConfigItem baseConfigItem);
}
