package com.google.android.gms.wallet.callback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CallbackOutputCreator")
public class CallbackOutput extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CallbackOutput> CREATOR = new h();

    @SafeParcelable.Field(id = 1)
    int zzex;

    @SafeParcelable.Field(id = 2)
    int zzfa;

    @SafeParcelable.Field(id = 3)
    byte[] zzfb;

    @SafeParcelable.Field(id = 4)
    String zzfc;

    public final class a {
        public a() {
        }
    }

    @SafeParcelable.Constructor
    public CallbackOutput(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) int i13, @SafeParcelable.Param(id = 3) byte[] bArr, @SafeParcelable.Param(id = 4) String str) {
        this.zzex = i12;
        this.zzfa = i13;
        this.zzfb = bArr;
        this.zzfc = str;
    }

    public static a zze() {
        return new CallbackOutput().new a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzex;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        int i14 = this.zzfa;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i14);
        ai1.a.b(parcel, 3, this.zzfb, false);
        ai1.a.k(parcel, 4, this.zzfc, false);
        ai1.a.q(parcel, iP);
    }

    private CallbackOutput() {
    }
}
