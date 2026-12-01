package com.google.android.gms.internal.measurement;

import android.os.Build;
import com.uc.webview.export.extension.UCExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzbs {
    public static final int zza;

    static {
        zza = Build.VERSION.SDK_INT >= 31 ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }
}
