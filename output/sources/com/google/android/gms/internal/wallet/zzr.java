package com.google.android.gms.internal.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ShowFirstParty
@SafeParcelable.Class(creator = "GetSaveInstrumentDetailsResponseCreator")
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new g();

    @SafeParcelable.Field(id = 1)
    private String[] zzfi;

    @SafeParcelable.Field(id = 2)
    private int[] zzfj;

    @SafeParcelable.Field(id = 3)
    private RemoteViews zzfk;

    @SafeParcelable.Field(id = 4)
    private byte[] zzfl;

    @SafeParcelable.Constructor
    public zzr(@SafeParcelable.Param(id = 1) String[] strArr, @SafeParcelable.Param(id = 2) int[] iArr, @SafeParcelable.Param(id = 3) RemoteViews remoteViews, @SafeParcelable.Param(id = 4) byte[] bArr) {
        this.zzfi = strArr;
        this.zzfj = iArr;
        this.zzfk = remoteViews;
        this.zzfl = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.l(parcel, 1, this.zzfi, false);
        ai1.a.f(parcel, 2, this.zzfj, false);
        ai1.a.j(parcel, 3, this.zzfk, i12, false);
        ai1.a.b(parcel, 4, this.zzfl, false);
        ai1.a.q(parcel, iP);
    }

    private zzr() {
    }
}
