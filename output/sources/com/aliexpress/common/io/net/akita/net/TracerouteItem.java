package com.aliexpress.common.io.net.akita.net;

import com.alibaba.fastjson.serializer.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class TracerouteItem {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    public String f25289ip;
    public String time;
    public int ttl;

    public TracerouteItem(String str, String str2, int i12) {
        this.f25289ip = str;
        this.time = str2;
        this.ttl = i12;
    }

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768681417")) {
            return (String) iSurgeon.surgeon$dispatch("-1768681417", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("[ip:");
        sb2.append(this.f25289ip);
        sb2.append(" - time:");
        sb2.append(this.time);
        sb2.append(" - ttl:");
        return b.c(this.ttl, "]", sb2);
    }
}
