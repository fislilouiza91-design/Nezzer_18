package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.o0;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.etao.feimagesearch.result.l f46322a;

    public k(com.etao.feimagesearch.result.l lVar) {
        this.f46322a = lVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    @Nullable
    public final Object zza() {
        String string;
        Context context = ((i) this.f46322a.f42012a).f46227a;
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(context.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
