package com.huawei.hms.common.api;

import com.alibaba.wireless.security.SecExceptionCode;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BooleanResult extends Result {
    private final Status myStatus;
    private final boolean resultValue;

    public BooleanResult(Status status, boolean z12) {
        Preconditions.checkNotNull(status, "status cannot be null");
        this.myStatus = status;
        this.resultValue = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BooleanResult) {
            BooleanResult booleanResult = (BooleanResult) obj;
            if (this.resultValue == booleanResult.getValue() && this.myStatus.equals(booleanResult.getStatus())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.huawei.hms.support.api.client.Result
    public Status getStatus() {
        return this.myStatus;
    }

    public boolean getValue() {
        return this.resultValue;
    }

    public final int hashCode() {
        return ((this.myStatus.hashCode() + SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR) * 77) + (this.resultValue ? 1 : 0);
    }
}
