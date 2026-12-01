package com.aliexpress.android.globalhouyi.layermanager;

import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends PopRequest.a {
    public final int e;

    public b(PopRequest.a aVar, ConfigItem configItem) {
        if (aVar != null) {
            this.b = aVar.b;
            this.c = aVar.c;
            this.a = aVar.a;
        } else {
            this.b = configItem.enqueue;
            this.c = configItem.forcePopRespectingPriority;
            this.a = configItem.priority;
        }
        this.e = configItem.level;
    }
}
