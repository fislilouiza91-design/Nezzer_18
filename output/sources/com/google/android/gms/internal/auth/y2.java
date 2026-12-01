package com.google.android.gms.internal.auth;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y2 extends f3 {
    @Override // com.google.android.gms.internal.auth.f3
    public final void a() {
        if (!this.f43642d) {
            for (int i12 = 0; i12 < this.f43640b.size(); i12++) {
                Map.Entry entry = (Map.Entry) this.f43640b.get(i12);
                if (((m1) entry.getKey()).zzc()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : this.f43641c.isEmpty() ? b3.f43608b : this.f43641c.entrySet()) {
                if (((m1) entry2.getKey()).zzc()) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        super.a();
    }
}
