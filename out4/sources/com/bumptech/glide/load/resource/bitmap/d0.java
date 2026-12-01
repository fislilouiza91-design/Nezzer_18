package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(21)
public final class d0 implements ef1.g<ParcelFileDescriptor, Bitmap> {
    public final u a;

    public d0(u uVar) {
        this.a = uVar;
    }

    @Override // ef1.g
    public final boolean a(@NonNull ParcelFileDescriptor parcelFileDescriptor, @NonNull ef1.f fVar) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
        String str = Build.MANUFACTURER;
        return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor2.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // ef1.g
    @Nullable
    public final com.bumptech.glide.load.engine.s<Bitmap> b(@NonNull ParcelFileDescriptor parcelFileDescriptor, int i, int i2, @NonNull ef1.f fVar) throws IOException {
        u uVar = this.a;
        return uVar.a(new a0.c(parcelFileDescriptor, uVar.d, uVar.c), i, i2, fVar, u.k);
    }
}
