package com.google.android.play.core.appupdate;

import android.app.Activity;
import android.content.IntentSender;
import androidx.annotation.NonNull;
import com.google.android.play.core.install.model.AppUpdateType;
import xi1.b0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface b {
    void a(@NonNull n51.a.a aVar);

    @Deprecated
    boolean b(@NonNull a aVar, @AppUpdateType int i, @NonNull Activity activity) throws IntentSender.SendIntentException;

    @NonNull
    b0 c();

    @NonNull
    b0 d();

    void e(@NonNull n51.a.a aVar);
}
