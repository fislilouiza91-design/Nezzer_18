package com.aliexpress.android.globalhouyi.info.pageControll;

import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface a {
    void a();

    boolean checkPageFreq(BaseConfigItem baseConfigItem, Event event);

    void clearAll();

    void e(CopyOnWriteArrayList<PopPageControlManager.PageControlInfo> copyOnWriteArrayList);

    void updatePageFreq(BaseConfigItem baseConfigItem, Event event);
}
