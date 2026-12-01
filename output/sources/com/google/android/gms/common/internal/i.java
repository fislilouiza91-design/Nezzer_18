package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.jscore.sdk.render.common.Constants;
import com.aliexpress.module.feedback.service.R;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f43458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43459b;

    public i(@NonNull Context context) {
        g.i(context);
        Resources resources = context.getResources();
        this.f43458a = resources;
        this.f43459b = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @Nullable
    @KeepForSdk
    public final String a(@NonNull String str) {
        String str2 = this.f43459b;
        Resources resources = this.f43458a;
        int identifier = resources.getIdentifier(str, Constants.DefType.DEF_TYPE_STRING, str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
