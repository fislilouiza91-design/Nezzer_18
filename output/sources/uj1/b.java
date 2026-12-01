package uj1;

import aq0.a0;
import com.google.android.play.core.install.InstallState;
import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.InstallStatus;
import com.lazada.msg.ui.data.model.CardType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends InstallState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f70701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70702e;

    public b(String str, long j12, long j13, int i12, int i13) {
        this.f70698a = i12;
        this.f70699b = j12;
        this.f70700c = j13;
        this.f70701d = i13;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f70702e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f70699b;
    }

    @Override // com.google.android.play.core.install.InstallState
    @InstallErrorCode
    public final int b() {
        return this.f70701d;
    }

    @Override // com.google.android.play.core.install.InstallState
    @InstallStatus
    public final int c() {
        return this.f70698a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f70702e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f70700c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallState)) {
            return false;
        }
        InstallState installState = (InstallState) obj;
        return this.f70698a == installState.c() && this.f70699b == installState.a() && this.f70700c == installState.e() && this.f70701d == installState.b() && this.f70702e.equals(installState.d());
    }

    public final int hashCode() {
        int i12 = this.f70698a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        long j12 = this.f70699b;
        long j13 = this.f70700c;
        int i13 = (((((i12 * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j12 ^ (j12 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) (j13 ^ (j13 >>> 32)))) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f70701d;
        return (i13 * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f70702e.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallState{installStatus=");
        sb2.append(this.f70698a);
        sb2.append(", bytesDownloaded=");
        sb2.append(this.f70699b);
        sb2.append(", totalBytesToDownload=");
        sb2.append(this.f70700c);
        sb2.append(", installErrorCode=");
        sb2.append(this.f70701d);
        sb2.append(", packageName=");
        return a0.b(sb2, this.f70702e, "}");
    }
}
