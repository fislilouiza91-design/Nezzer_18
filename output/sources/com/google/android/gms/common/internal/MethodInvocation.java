package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.errorprone.annotations.InlineMe;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
@SafeParcelable.Class(creator = "MethodInvocationCreator")
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new u();

    @SafeParcelable.Field(getter = "getMethodKey", id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getResultStatusCode", id = 2)
    private final int zab;

    @SafeParcelable.Field(getter = "getConnectionResultStatusCode", id = 3)
    private final int zac;

    @SafeParcelable.Field(getter = "getStartTimeMillis", id = 4)
    private final long zad;

    @SafeParcelable.Field(getter = "getEndTimeMillis", id = 5)
    private final long zae;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingModuleId", id = 6)
    private final String zaf;

    @Nullable
    @SafeParcelable.Field(getter = "getCallingEntryPoint", id = 7)
    private final String zag;

    @SafeParcelable.Field(defaultValue = "0", getter = "getServiceId", id = 8)
    private final int zah;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLatencyMillis", id = 9)
    private final int zai;

    @InlineMe(replacement = "this(methodKey, resultStatusCode, connectionResultStatusCode, startTimeMillis, endTimeMillis, callingModuleId, callingEntryPoint, serviceId, -1)")
    @KeepForSdk
    @Deprecated
    public MethodInvocation(int i12, int i13, int i14, long j12, long j13, @Nullable String str, @Nullable String str2, int i15) {
        this(i12, i13, i14, j12, j13, str, str2, i15, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i12) {
        int i13 = this.zaa;
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        int i14 = this.zab;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(i14);
        int i15 = this.zac;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i15);
        long j12 = this.zad;
        ai1.a.r(parcel, 4, 8);
        parcel.writeLong(j12);
        long j13 = this.zae;
        ai1.a.r(parcel, 5, 8);
        parcel.writeLong(j13);
        ai1.a.k(parcel, 6, this.zaf, false);
        ai1.a.k(parcel, 7, this.zag, false);
        int i16 = this.zah;
        ai1.a.r(parcel, 8, 4);
        parcel.writeInt(i16);
        int i17 = this.zai;
        ai1.a.r(parcel, 9, 4);
        parcel.writeInt(i17);
        ai1.a.q(parcel, iP);
    }

    @SafeParcelable.Constructor
    public MethodInvocation(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) int i13, @SafeParcelable.Param(id = 3) int i14, @SafeParcelable.Param(id = 4) long j12, @SafeParcelable.Param(id = 5) long j13, @Nullable @SafeParcelable.Param(id = 6) String str, @Nullable @SafeParcelable.Param(id = 7) String str2, @SafeParcelable.Param(id = 8) int i15, @SafeParcelable.Param(id = 9) int i16) {
        this.zaa = i12;
        this.zab = i13;
        this.zac = i14;
        this.zad = j12;
        this.zae = j13;
        this.zaf = str;
        this.zag = str2;
        this.zah = i15;
        this.zai = i16;
    }
}
