package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import com.lazada.msg.ui.data.model.CardType;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f46207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f46208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f46209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f46210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PendingIntent f46211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f46212i;

    public f(int i12, int i13, int i14, long j12, long j13, @Nullable List list, @Nullable List list2, @Nullable PendingIntent pendingIntent, @Nullable List list3) {
        this.f46204a = i12;
        this.f46205b = i13;
        this.f46206c = i14;
        this.f46207d = j12;
        this.f46208e = j13;
        this.f46209f = list;
        this.f46210g = list2;
        this.f46211h = pendingIntent;
        this.f46212i = list3;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final long a() {
        return this.f46207d;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @SplitInstallErrorCode
    public final int c() {
        return this.f46206c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f46204a != dVar.g() || this.f46205b != dVar.h() || this.f46206c != dVar.c() || this.f46207d != dVar.a() || this.f46208e != dVar.i()) {
            return false;
        }
        List list = this.f46209f;
        if (list == null) {
            if (dVar.k() != null) {
                return false;
            }
        } else if (!list.equals(dVar.k())) {
            return false;
        }
        List list2 = this.f46210g;
        if (list2 == null) {
            if (dVar.j() != null) {
                return false;
            }
        } else if (!list2.equals(dVar.j())) {
            return false;
        }
        PendingIntent pendingIntent = this.f46211h;
        if (pendingIntent == null) {
            if (dVar.f() != null) {
                return false;
            }
        } else if (!pendingIntent.equals(dVar.f())) {
            return false;
        }
        List list3 = this.f46212i;
        if (list3 == null) {
            return dVar.l() == null;
        }
        return list3.equals(dVar.l());
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    @Deprecated
    public final PendingIntent f() {
        return this.f46211h;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final int g() {
        return this.f46204a;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @SplitInstallSessionStatus
    public final int h() {
        return this.f46205b;
    }

    public final int hashCode() {
        int i12 = ((((this.f46204a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f46205b) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.f46206c;
        long j12 = this.f46207d;
        long j13 = j12 ^ (j12 >>> 32);
        long j14 = this.f46208e;
        long j15 = j14 ^ (j14 >>> 32);
        List list = this.f46209f;
        int iHashCode = ((((((i12 * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) j13)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) j15)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ (list == null ? 0 : list.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        List list2 = this.f46210g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        PendingIntent pendingIntent = this.f46211h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        List list3 = this.f46212i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final long i() {
        return this.f46208e;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List j() {
        return this.f46210g;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List k() {
        return this.f46209f;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List l() {
        return this.f46212i;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f46209f);
        String strValueOf2 = String.valueOf(this.f46210g);
        String strValueOf3 = String.valueOf(this.f46211h);
        String strValueOf4 = String.valueOf(this.f46212i);
        StringBuilder sb2 = new StringBuilder("SplitInstallSessionState{sessionId=");
        sb2.append(this.f46204a);
        sb2.append(", status=");
        sb2.append(this.f46205b);
        sb2.append(", errorCode=");
        sb2.append(this.f46206c);
        sb2.append(", bytesDownloaded=");
        sb2.append(this.f46207d);
        sb2.append(", totalBytesToDownload=");
        sb2.append(this.f46208e);
        sb2.append(", moduleNamesNullable=");
        sb2.append(strValueOf);
        com.lazada.msg.ui.component.translationpanel.i.b(sb2, ", languagesNullable=", strValueOf2, ", resolutionIntent=", strValueOf3);
        return b.b.a(", splitFileIntents=", strValueOf4, "}", sb2);
    }
}
