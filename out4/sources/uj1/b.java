package uj1;

import aq0.a0;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.InstallStatus;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends InstallState {
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final String e;

    public b(String str, long j, long j2, int i, int i2) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = i2;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.b;
    }

    @Override // com.google.android.play.core.install.InstallState
    @InstallErrorCode
    public final int b() {
        return this.d;
    }

    @Override // com.google.android.play.core.install.InstallState
    @InstallStatus
    public final int c() {
        return this.a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallState)) {
            return false;
        }
        InstallState installState = (InstallState) obj;
        return this.a == installState.c() && this.b == installState.a() && this.c == installState.e() && this.d == installState.b() && this.e.equals(installState.d());
    }

    public final int hashCode() {
        int i = this.a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j = this.b;
        long j2 = this.c;
        int i2 = (((((i * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j ^ (j >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j2 ^ (j2 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.d;
        return (i2 * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.e.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallState{installStatus=");
        sb.append(this.a);
        sb.append(", bytesDownloaded=");
        sb.append(this.b);
        sb.append(", totalBytesToDownload=");
        sb.append(this.c);
        sb.append(", installErrorCode=");
        sb.append(this.d);
        sb.append(", packageName=");
        return a0.b(sb, this.e, "}");
    }
}
