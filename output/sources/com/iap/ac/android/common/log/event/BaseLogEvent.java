package com.iap.ac.android.common.log.event;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import aq0.a0;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BaseLogEvent implements Serializable {

    @Nullable
    public String bizCode;

    @NonNull
    public Map<String, String> params = new HashMap();

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BaseLogEvent{params=");
        sb2.append(this.params);
        sb2.append(", bizCode='");
        return a0.b(sb2, this.bizCode, "'}");
    }
}
