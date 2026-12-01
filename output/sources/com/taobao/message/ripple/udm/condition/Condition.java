package com.taobao.message.ripple.udm.condition;

import androidx.annotation.NonNull;
import nz1.g;
import nz1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Condition {
    void addCondition(@NonNull Condition... conditionArr);

    i transfer(@NonNull g gVar);
}
