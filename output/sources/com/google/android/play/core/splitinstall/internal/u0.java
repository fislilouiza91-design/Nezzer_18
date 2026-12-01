package com.google.android.play.core.splitinstall.internal;

import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u0 extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f46306b;

    public u0(int i12, long j12) {
        this.f46305a = i12;
        this.f46306b = j12;
    }

    @Override // com.google.android.play.core.splitinstall.internal.v0
    public final int a() {
        return this.f46305a;
    }

    @Override // com.google.android.play.core.splitinstall.internal.v0
    public final long b() {
        return this.f46306b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f46305a == v0Var.a() && this.f46306b == v0Var.b();
    }

    public final int hashCode() {
        int i12 = this.f46305a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f46306b;
        return (i12 * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j12 ^ (j12 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventRecord{eventType=");
        sb2.append(this.f46305a);
        sb2.append(", eventTimestamp=");
        return a50.a.d(sb2, this.f46306b, "}");
    }
}
