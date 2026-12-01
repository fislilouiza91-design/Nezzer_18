package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements ef1.h<Bitmap> {
    public static final ef1.e<Integer> b = ef1.e.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final ef1.e<Bitmap.CompressFormat> c = new ef1.e<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, ef1.e.e);

    @Nullable
    public final com.bumptech.glide.load.engine.bitmap_recycle.b a;

    public c(@NonNull com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.a = bVar;
    }

    @Override // ef1.h
    @NonNull
    public final EncodeStrategy a(@NonNull ef1.f fVar) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // ef1.b
    public final boolean encode(@NonNull Object obj, @NonNull File file, @NonNull ef1.f fVar) throws Throwable {
        boolean z;
        Bitmap bitmap = (Bitmap) ((com.bumptech.glide.load.engine.s) obj).get();
        ef1.e<Bitmap.CompressFormat> eVar = c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) fVar.b(eVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i = uf1.h.a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) fVar.b(b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    cVar = new com.bumptech.glide.load.data.c(fileOutputStream, this.a);
                    bitmap.compress(compressFormat, iIntValue, cVar);
                    cVar.close();
                    try {
                        cVar.close();
                    } catch (IOException unused) {
                    }
                    z = true;
                } catch (IOException unused2) {
                    cVar = fileOutputStream;
                    if (cVar != null) {
                        try {
                            cVar.close();
                        } catch (IOException unused3) {
                        }
                    }
                    z = false;
                } catch (Throwable th) {
                    th = th;
                    cVar = fileOutputStream;
                    if (cVar != null) {
                        try {
                            cVar.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
        if (Log.isLoggable("BitmapEncoder", 2)) {
            Objects.toString(compressFormat);
            uf1.m.c(bitmap);
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(fVar.b(eVar));
            bitmap.hasAlpha();
        }
        return z;
    }
}
