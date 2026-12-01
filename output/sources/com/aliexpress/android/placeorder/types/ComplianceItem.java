package com.aliexpress.android.placeorder.types;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ComplianceItem implements Serializable {
    public boolean checked;

    @Nullable
    public String content;

    public ComplianceItem() {
    }

    public ComplianceItem(boolean z12, @Nullable String str) {
        this.checked = z12;
        this.content = str;
    }
}
