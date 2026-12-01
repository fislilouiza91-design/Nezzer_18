package com.iap.ac.android.common.container.plugin;

import com.iap.ac.android.common.container.event.ContainerEvent;
import com.iap.ac.android.common.container.event.ContainerEventFilter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IContainerPlugin {
    boolean handleEvent(ContainerEvent containerEvent);

    boolean interceptorEvent(ContainerEvent containerEvent);

    ContainerEventFilter onPrepare(ContainerEventFilter containerEventFilter);
}
