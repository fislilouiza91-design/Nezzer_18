package com.google.android.gms.wallet.callback;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CallbackInputCreator")
public class CallbackInput extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CallbackInput> CREATOR = new g();

    @SafeParcelable.Field(id = 1)
    int zzex;

    @SafeParcelable.Field(id = 2)
    byte[] zzey;

    public final class a {
    }

    @SafeParcelable.Constructor
    public CallbackInput(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) byte[] bArr) {
        this.zzex = i12;
        this.zzey = bArr;
    }

    public static a newBuilder() {
        new CallbackInput();
        return new a();
    }

    public <T extends AbstractSafeParcelable> T deserializeRequest(Parcelable.Creator<T> creator) {
        byte[] bArr = this.zzey;
        if (bArr == null) {
            return null;
        }
        return (T) ai1.b.a(bArr, creator);
    }

    public int getCallbackType() {
        return this.zzex;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.zzex;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        ai1.a.b(parcel, 2, this.zzey, false);
        ai1.a.q(parcel, iP);
    }

    private CallbackInput() {
    }
}
