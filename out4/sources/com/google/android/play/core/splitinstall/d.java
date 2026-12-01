package com.google.android.play.core.splitinstall;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import com.google.android.play.core.splitinstall.model.SplitInstallSessionStatus;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class d {
    public static f b(int i, @SplitInstallSessionStatus int i2, @SplitInstallErrorCode int i3, long j, long j2, List list, List list2) {
        if (i2 != 8) {
            return new f(i, i2, i3, j, j2, list, list2, null, null);
        }
        throw new IllegalArgumentException("REQUIRES_USER_CONFIRMATION state not supported.");
    }

    public static f m(Bundle bundle) {
        return new f(bundle.getInt("session_id"), bundle.getInt(CommonConstant.KEY_STATUS), bundle.getInt("error_code"), bundle.getLong("bytes_downloaded"), bundle.getLong("total_bytes_to_download"), bundle.getStringArrayList("module_names"), bundle.getStringArrayList("languages"), (PendingIntent) bundle.getParcelable("user_confirmation_intent"), bundle.getParcelableArrayList("split_file_intents"));
    }

    public abstract long a();

    @SplitInstallErrorCode
    public abstract int c();

    @NonNull
    public final ArrayList d() {
        return j() != null ? new ArrayList(j()) : new ArrayList();
    }

    @NonNull
    public final ArrayList e() {
        return k() != null ? new ArrayList(k()) : new ArrayList();
    }

    @Nullable
    @Deprecated
    public abstract PendingIntent f();

    public abstract int g();

    @SplitInstallSessionStatus
    public abstract int h();

    public abstract long i();

    @Nullable
    public abstract List j();

    @Nullable
    public abstract List k();

    @Nullable
    public abstract List l();
}
