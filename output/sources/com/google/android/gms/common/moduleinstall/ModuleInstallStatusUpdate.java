package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ci1.f;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "ModuleInstallStatusUpdateCreator")
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new f();

    @SafeParcelable.Field(getter = "getSessionId", id = 1)
    private final int zaa;

    @InstallState
    @SafeParcelable.Field(getter = "getInstallState", id = 2)
    private final int zab;

    @Nullable
    @SafeParcelable.Field(getter = "getBytesDownloaded", id = 3)
    private final Long zac;

    @Nullable
    @SafeParcelable.Field(getter = "getTotalBytesToDownload", id = 4)
    private final Long zad;

    @SafeParcelable.Field(getter = "getErrorCode", id = 5)
    private final int zae;

    @Nullable
    private final a zaf;

    @Retention(RetentionPolicy.CLASS)
    public @interface InstallState {
        public static final int STATE_CANCELED = 3;
        public static final int STATE_COMPLETED = 4;
        public static final int STATE_DOWNLOADING = 2;
        public static final int STATE_DOWNLOAD_PAUSED = 7;
        public static final int STATE_FAILED = 5;
        public static final int STATE_INSTALLING = 6;
        public static final int STATE_PENDING = 1;
        public static final int STATE_UNKNOWN = 0;
    }

    public static class a {
    }

    @SafeParcelable.Constructor
    @KeepForSdk
    public ModuleInstallStatusUpdate(@SafeParcelable.Param(id = 1) int i12, @SafeParcelable.Param(id = 2) @InstallState int i13, @Nullable @SafeParcelable.Param(id = 3) Long l12, @Nullable @SafeParcelable.Param(id = 4) Long l13, @SafeParcelable.Param(id = 5) int i14) {
        this.zaa = i12;
        this.zab = i13;
        this.zac = l12;
        this.zad = l13;
        this.zae = i14;
        if (l12 == null || l13 == null || l13.longValue() == 0) {
            this.zaf = null;
            return;
        }
        long jLongValue = l13.longValue();
        a aVar = new a();
        if (jLongValue == 0) {
            throw new IllegalArgumentException("Given Long is zero");
        }
        this.zaf = aVar;
    }

    public int getErrorCode() {
        return this.zae;
    }

    @InstallState
    public int getInstallState() {
        return this.zab;
    }

    @Nullable
    public a getProgressInfo() {
        return this.zaf;
    }

    public int getSessionId() {
        return this.zaa;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int sessionId = getSessionId();
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(sessionId);
        int installState = getInstallState();
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(installState);
        ai1.a.i(parcel, 3, this.zac);
        ai1.a.i(parcel, 4, this.zad);
        int errorCode = getErrorCode();
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(errorCode);
        ai1.a.q(parcel, iP);
    }
}
