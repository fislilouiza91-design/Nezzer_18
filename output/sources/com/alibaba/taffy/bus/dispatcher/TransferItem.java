package com.alibaba.taffy.bus.dispatcher;

import java.io.Serializable;
import vm.b;
import xm.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TransferItem implements Serializable {
    public a event;
    public b subscriber;

    public TransferItem(a aVar, b bVar) {
        this.event = aVar;
        this.subscriber = bVar;
    }
}
