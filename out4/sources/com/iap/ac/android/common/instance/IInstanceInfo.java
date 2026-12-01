package com.iap.ac.android.common.instance;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IInstanceInfo {
    String getInstanceId(@NonNull Context context);

    String getTid(@NonNull Context context);
}
