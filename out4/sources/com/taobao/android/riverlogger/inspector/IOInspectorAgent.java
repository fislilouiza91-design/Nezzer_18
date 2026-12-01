package com.taobao.android.riverlogger.inspector;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IOInspectorAgent {
    @Nullable
    public String addStream(@NonNull byte[] bArr) {
        if (!Inspector.connected() || bArr == null) {
            return null;
        }
        return InspectorNativeAgent.addStream(bArr);
    }
}
