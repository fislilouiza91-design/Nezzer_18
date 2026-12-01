package com.google.android.play.core.splitinstall.internal;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 extends v0 {
    public final int a;
    public final long b;

    public u0(int i, long j) {
        this.a = i;
        this.b = j;
    }

    @Override // com.google.android.play.core.splitinstall.internal.v0
    public final int a() {
        return this.a;
    }

    @Override // com.google.android.play.core.splitinstall.internal.v0
    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.a == v0Var.a() && this.b == v0Var.b();
    }

    public final int hashCode() {
        int i = this.a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j = this.b;
        return (i * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventRecord{eventType=");
        sb.append(this.a);
        sb.append(", eventTimestamp=");
        return a50.a.d(sb, this.b, "}");
    }
}
