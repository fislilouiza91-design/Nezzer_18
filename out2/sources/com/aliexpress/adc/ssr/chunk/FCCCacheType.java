package com.aliexpress.adc.ssr.chunk;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/aliexpress/adc/ssr/chunk/FCCCacheType;", InitSecurityBridge.BLANK_STRING, "type", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;II)V", "getType", "()I", "TYPE_UN_KNOWN", "NO_CACHE", "DISK_CACHE", "DISK_CACHE_NOT_MATCH", "CDN_SNAPSHOT", "UPDATE_SNAPSHOT", "PRERENDER_SNAPSHOT", "PRERENDER_SNAPSHOT_NOT_MATCH", "CDN_SNAPSHOT_NOT_MATCH", "UPDATE_SNAPSHOT_NOT_MATCH", "adc-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum FCCCacheType {
    TYPE_UN_KNOWN(-1),
    NO_CACHE(0),
    DISK_CACHE(1),
    DISK_CACHE_NOT_MATCH(3),
    CDN_SNAPSHOT(5),
    UPDATE_SNAPSHOT(6),
    PRERENDER_SNAPSHOT(9),
    PRERENDER_SNAPSHOT_NOT_MATCH(10),
    CDN_SNAPSHOT_NOT_MATCH(7),
    UPDATE_SNAPSHOT_NOT_MATCH(8);

    private final int type;

    FCCCacheType(int i) {
        this.type = i;
    }

    public final int getType() {
        return this.type;
    }
}
