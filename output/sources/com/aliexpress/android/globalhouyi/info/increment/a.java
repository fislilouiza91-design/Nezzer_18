package com.aliexpress.android.globalhouyi.info.increment;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    void a();

    long getIncrementMaxEffectTime();

    boolean isIncrementEnable();

    void putIncrementalConfigs(List<BaseConfigItem> list);
}
