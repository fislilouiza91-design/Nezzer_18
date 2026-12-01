package com.aliexpress.android.moduleaidetail.types;

import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/types/RenderDataType;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "isClientCache", InitSecurityBridge.BLANK_STRING, "()Z", "isRealData", "REPEAT_CACHE", "BATCH_PRE_REQUEST_CACHE", "LOCAL_FAKE", "SERVER_CACHE", "REAL_DATA", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RenderDataType {
    REPEAT_CACHE,
    BATCH_PRE_REQUEST_CACHE,
    LOCAL_FAKE,
    SERVER_CACHE,
    REAL_DATA;

    public final boolean isClientCache() {
        return this == REPEAT_CACHE || this == BATCH_PRE_REQUEST_CACHE || this == LOCAL_FAKE;
    }

    public final boolean isRealData() {
        return this == REAL_DATA;
    }
}
