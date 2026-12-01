package com.google.android.gms.maps.model;

import ai1.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.f;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CapCreator")
@SafeParcelable.Reserved({1})
public class Cap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new zzb();
    private static final String TAG = "Cap";

    @Nullable
    @SafeParcelable.Field(getter = "getWrappedBitmapDescriptorImplBinder", id = 3, type = "android.os.IBinder")
    private final BitmapDescriptor bitmapDescriptor;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int type;

    @Nullable
    @SafeParcelable.Field(getter = "getBitmapRefWidth", id = 4)
    private final Float zzcn;

    private Cap(int i12, @Nullable BitmapDescriptor bitmapDescriptor, @Nullable Float f12) {
        boolean z12 = false;
        boolean z13 = f12 != null && f12.floatValue() > 0.0f;
        if (i12 != 3 || (bitmapDescriptor != null && z13)) {
            z12 = true;
        }
        g.a("Invalid Cap: type=" + i12 + " bitmapDescriptor=" + bitmapDescriptor + " bitmapRefWidth=" + f12, z12);
        this.type = i12;
        this.bitmapDescriptor = bitmapDescriptor;
        this.zzcn = f12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.type == cap.type && f.a(this.bitmapDescriptor, cap.bitmapDescriptor) && f.a(this.zzcn, cap.zzcn);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.type), this.bitmapDescriptor, this.zzcn});
    }

    public String toString() {
        int i12 = this.type;
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("[Cap: type=");
        sb2.append(i12);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        int i13 = this.type;
        a.r(parcel, 2, 4);
        parcel.writeInt(i13);
        BitmapDescriptor bitmapDescriptor = this.bitmapDescriptor;
        a.e(parcel, 3, bitmapDescriptor == null ? null : bitmapDescriptor.zzb().asBinder());
        a.d(parcel, 4, this.zzcn);
        a.q(parcel, iP);
    }

    public final Cap zzh() {
        int i12 = this.type;
        if (i12 == 0) {
            return new ButtCap();
        }
        if (i12 == 1) {
            return new SquareCap();
        }
        if (i12 != 2) {
            return i12 != 3 ? this : new CustomCap(this.bitmapDescriptor, this.zzcn.floatValue());
        }
        return new RoundCap();
    }

    @SafeParcelable.Constructor
    public Cap(@SafeParcelable.Param(id = 2) int i12, @Nullable @SafeParcelable.Param(id = 3) IBinder iBinder, @Nullable @SafeParcelable.Param(id = 4) Float f12) {
        this(i12, iBinder == null ? null : new BitmapDescriptor(IObjectWrapper.Stub.asInterface(iBinder)), f12);
    }

    public Cap(@NonNull BitmapDescriptor bitmapDescriptor, float f12) {
        this(3, bitmapDescriptor, Float.valueOf(f12));
    }

    public Cap(int i12) {
        this(i12, (BitmapDescriptor) null, (Float) null);
    }
}
