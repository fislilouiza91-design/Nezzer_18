package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import com.lazada.msg.ui.data.model.CardType;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends d {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final List f;
    public final List g;
    public final PendingIntent h;
    public final List i;

    public f(int i, int i2, int i3, long j, long j2, @Nullable List list, @Nullable List list2, @Nullable PendingIntent pendingIntent, @Nullable List list3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = list;
        this.g = list2;
        this.h = pendingIntent;
        this.i = list3;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final long a() {
        return this.d;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @SplitInstallErrorCode
    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.a != dVar.g() || this.b != dVar.h() || this.c != dVar.c() || this.d != dVar.a() || this.e != dVar.i()) {
            return false;
        }
        List list = this.f;
        if (list == null) {
            if (dVar.k() != null) {
                return false;
            }
        } else if (!list.equals(dVar.k())) {
            return false;
        }
        List list2 = this.g;
        if (list2 == null) {
            if (dVar.j() != null) {
                return false;
            }
        } else if (!list2.equals(dVar.j())) {
            return false;
        }
        PendingIntent pendingIntent = this.h;
        if (pendingIntent == null) {
            if (dVar.f() != null) {
                return false;
            }
        } else if (!pendingIntent.equals(dVar.f())) {
            return false;
        }
        List list3 = this.i;
        if (list3 == null) {
            return dVar.l() == null;
        }
        return list3.equals(dVar.l());
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    @Deprecated
    public final PendingIntent f() {
        return this.h;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final int g() {
        return this.a;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @SplitInstallSessionStatus
    public final int h() {
        return this.b;
    }

    public final int hashCode() {
        int i = ((((this.a ^ CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.b) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ this.c;
        long j = this.d;
        long j2 = j ^ (j >>> 32);
        long j3 = this.e;
        long j4 = j3 ^ (j3 >>> 32);
        List list = this.f;
        int iHashCode = ((((((i * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) j2)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ ((int) j4)) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM) ^ (list == null ? 0 : list.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        List list2 = this.g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        PendingIntent pendingIntent = this.h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * CardType.OFFICIAL_MESSAGE_DETAIL_ITEM;
        List list3 = this.i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final long i() {
        return this.e;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List j() {
        return this.g;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List k() {
        return this.f;
    }

    @Override // com.google.android.play.core.splitinstall.d
    @Nullable
    public final List l() {
        return this.i;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f);
        String strValueOf2 = String.valueOf(this.g);
        String strValueOf3 = String.valueOf(this.h);
        String strValueOf4 = String.valueOf(this.i);
        StringBuilder sb = new StringBuilder("SplitInstallSessionState{sessionId=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", errorCode=");
        sb.append(this.c);
        sb.append(", bytesDownloaded=");
        sb.append(this.d);
        sb.append(", totalBytesToDownload=");
        sb.append(this.e);
        sb.append(", moduleNamesNullable=");
        sb.append(strValueOf);
        com.lazada.msg.ui.component.translationpanel.i.b(sb, ", languagesNullable=", strValueOf2, ", resolutionIntent=", strValueOf3);
        return b.b.a(", splitFileIntents=", strValueOf4, "}", sb);
    }
}
