package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        u2.c cVarM = remoteActionCompat.f1686a;
        if (versionedParcel.h(1)) {
            cVarM = versionedParcel.m();
        }
        remoteActionCompat.f1686a = (IconCompat) cVarM;
        CharSequence charSequenceG = remoteActionCompat.f1687b;
        if (versionedParcel.h(2)) {
            charSequenceG = versionedParcel.g();
        }
        remoteActionCompat.f1687b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f1688c;
        if (versionedParcel.h(3)) {
            charSequenceG2 = versionedParcel.g();
        }
        remoteActionCompat.f1688c = charSequenceG2;
        Parcelable parcelableK = remoteActionCompat.f1689d;
        if (versionedParcel.h(4)) {
            parcelableK = versionedParcel.k();
        }
        remoteActionCompat.f1689d = (PendingIntent) parcelableK;
        boolean zE = remoteActionCompat.f1690e;
        if (versionedParcel.h(5)) {
            zE = versionedParcel.e();
        }
        remoteActionCompat.f1690e = zE;
        boolean zE2 = remoteActionCompat.f1691f;
        if (versionedParcel.h(6)) {
            zE2 = versionedParcel.e();
        }
        remoteActionCompat.f1691f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        IconCompat iconCompat = remoteActionCompat.f1686a;
        versionedParcel.n(1);
        versionedParcel.v(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1687b;
        versionedParcel.n(2);
        versionedParcel.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f1688c;
        versionedParcel.n(3);
        versionedParcel.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f1689d;
        versionedParcel.n(4);
        versionedParcel.t(pendingIntent);
        boolean z10 = remoteActionCompat.f1690e;
        versionedParcel.n(5);
        versionedParcel.o(z10);
        boolean z11 = remoteActionCompat.f1691f;
        versionedParcel.n(6);
        versionedParcel.o(z11);
    }
}
