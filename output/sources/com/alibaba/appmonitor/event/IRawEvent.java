package com.alibaba.appmonitor.event;

import com.alibaba.appmonitor.pool.Reusable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Deprecated
public interface IRawEvent extends Reusable {
    UTEvent dumpToUTEvent();
}
