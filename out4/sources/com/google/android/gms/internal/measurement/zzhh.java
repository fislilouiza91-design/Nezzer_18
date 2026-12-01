package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.h;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzhh {
    private final h zza;

    public zzhh(h hVar) {
        this.zza = hVar;
    }

    @Nullable
    public final String zza(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        h hVar;
        if (uri != null) {
            hVar = (h) this.zza.get(uri.toString());
        } else {
            hVar = null;
        }
        if (hVar == null) {
            return null;
        }
        return (String) hVar.get("".concat(str3));
    }
}
