package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.play.core.splitinstall.internal.o0;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements o0 {
    public final com.etao.feimagesearch.result.l a;

    public k(com.etao.feimagesearch.result.l lVar) {
        this.a = lVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.o0
    @Nullable
    public final Object zza() {
        String string;
        Context context = ((i) this.a.a).a;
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
