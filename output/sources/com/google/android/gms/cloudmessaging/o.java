package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import com.taobao.accs.utl.BaseMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o extends p<Void> {
    @Override // com.google.android.gms.cloudmessaging.p
    public final void a(Bundle bundle) {
        if (bundle.getBoolean(BaseMonitor.COUNT_ACK, false)) {
            d(null);
        } else {
            c(new zzq(4, "Invalid response to one way request", null));
        }
    }

    @Override // com.google.android.gms.cloudmessaging.p
    public final boolean b() {
        return true;
    }
}
