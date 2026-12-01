package com.aliexpress.android.globalhouyi.layermanager;

import com.aliexpress.android.globalhouyi.layermanager.config.ConfigItem;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends PopRequest.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20421e;

    public b(PopRequest.a aVar, ConfigItem configItem) {
        if (aVar != null) {
            this.f20416b = aVar.f20416b;
            this.f20417c = aVar.f20417c;
            this.f20415a = aVar.f20415a;
        } else {
            this.f20416b = configItem.enqueue;
            this.f20417c = configItem.forcePopRespectingPriority;
            this.f20415a = configItem.priority;
        }
        this.f20421e = configItem.level;
    }
}
