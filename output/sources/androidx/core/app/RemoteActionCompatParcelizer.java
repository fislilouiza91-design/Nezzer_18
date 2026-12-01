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
        u2.c cVarM = remoteActionCompat.f2214a;
        if (versionedParcel.h(1)) {
            cVarM = versionedParcel.m();
        }
        remoteActionCompat.f2214a = (IconCompat) cVarM;
        CharSequence charSequenceG = remoteActionCompat.f2215b;
        if (versionedParcel.h(2)) {
            charSequenceG = versionedParcel.g();
        }
        remoteActionCompat.f2215b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f2216c;
        if (versionedParcel.h(3)) {
            charSequenceG2 = versionedParcel.g();
        }
        remoteActionCompat.f2216c = charSequenceG2;
        Parcelable parcelableK = remoteActionCompat.f2217d;
        if (versionedParcel.h(4)) {
            parcelableK = versionedParcel.k();
        }
        remoteActionCompat.f2217d = (PendingIntent) parcelableK;
        boolean zE = remoteActionCompat.f2218e;
        if (versionedParcel.h(5)) {
            zE = versionedParcel.e();
        }
        remoteActionCompat.f2218e = zE;
        boolean zE2 = remoteActionCompat.f2219f;
        if (versionedParcel.h(6)) {
            zE2 = versionedParcel.e();
        }
        remoteActionCompat.f2219f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) {
        versionedParcel.getClass();
        IconCompat iconCompat = remoteActionCompat.f2214a;
        versionedParcel.n(1);
        versionedParcel.v(iconCompat);
        CharSequence charSequence = remoteActionCompat.f2215b;
        versionedParcel.n(2);
        versionedParcel.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f2216c;
        versionedParcel.n(3);
        versionedParcel.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f2217d;
        versionedParcel.n(4);
        versionedParcel.t(pendingIntent);
        boolean z12 = remoteActionCompat.f2218e;
        versionedParcel.n(5);
        versionedParcel.o(z12);
        boolean z13 = remoteActionCompat.f2219f;
        versionedParcel.n(6);
        versionedParcel.o(z13);
    }
}
