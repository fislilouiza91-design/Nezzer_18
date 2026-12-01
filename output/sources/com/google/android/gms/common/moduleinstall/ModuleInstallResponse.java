package com.google.android.gms.common.moduleinstall;

import ai1.a;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import ci1.e;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "ModuleInstallResponseCreator")
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new e();

    @SafeParcelable.Field(getter = "getSessionId", id = 1)
    private final int zaa;

    @SafeParcelable.Field(defaultValue = "false", getter = "getShouldUnregisterListener", id = 2)
    private final boolean zab;

    @KeepForSdk
    public ModuleInstallResponse(int i12) {
        this(i12, false);
    }

    public boolean areModulesAlreadyInstalled() {
        return this.zaa == 0;
    }

    public int getSessionId() {
        return this.zaa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        int sessionId = getSessionId();
        a.r(parcel, 1, 4);
        parcel.writeInt(sessionId);
        boolean z12 = this.zab;
        a.r(parcel, 2, 4);
        parcel.writeInt(z12 ? 1 : 0);
        a.q(parcel, iP);
    }

    public final boolean zaa() {
        return this.zab;
    }

    @SafeParcelable.Constructor
    public ModuleInstallResponse(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) boolean z12) {
        this.zaa = i12;
        this.zab = z12;
    }
}
