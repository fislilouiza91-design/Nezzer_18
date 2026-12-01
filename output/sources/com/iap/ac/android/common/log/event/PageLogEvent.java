package com.iap.ac.android.common.log.event;

import androidx.annotation.NonNull;
import aq0.a0;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PageLogEvent extends BaseLogEvent {

    @NonNull
    public PageEvent event;

    @NonNull
    public Object page;

    @NonNull
    public String pageId;

    public enum PageEvent {
        START,
        END,
        DESTORY
    }

    public PageLogEvent(String str, PageEvent pageEvent, Object obj, Map<String, String> map) {
        this.pageId = str;
        this.event = pageEvent;
        this.page = obj;
        this.params = map;
    }

    @Override // com.iap.ac.android.common.log.event.BaseLogEvent
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PageLogEvent{page=");
        sb2.append(this.page);
        sb2.append(", event=");
        sb2.append(this.event);
        sb2.append(", pageId='");
        sb2.append(this.pageId);
        sb2.append("', params=");
        sb2.append(this.params);
        sb2.append(", bizCode='");
        return a0.b(sb2, this.bizCode, "'}");
    }
}
