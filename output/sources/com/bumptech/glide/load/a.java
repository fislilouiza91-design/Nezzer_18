package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static int a(@NonNull ArrayList arrayList, @Nullable InputStream inputStream, @NonNull b bVar) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    int iD = ((ImageHeaderParser) arrayList.get(i12)).d(inputStream, bVar);
                    inputStream.reset();
                    if (iD != -1) {
                        return iD;
                    }
                } catch (Throwable th2) {
                    inputStream.reset();
                    throw th2;
                }
            }
        }
        return -1;
    }

    @NonNull
    public static ImageHeaderParser.ImageType b(@NonNull ArrayList arrayList, @Nullable InputStream inputStream, @NonNull b bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            try {
                ImageHeaderParser.ImageType imageTypeC = ((ImageHeaderParser) arrayList.get(i12)).c(inputStream);
                inputStream.reset();
                if (imageTypeC != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeC;
                }
            } catch (Throwable th2) {
                inputStream.reset();
                throw th2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @NonNull
    public static ImageHeaderParser.ImageType c(@NonNull ArrayList arrayList, @Nullable ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            try {
                ImageHeaderParser.ImageType imageTypeA = ((ImageHeaderParser) arrayList.get(i12)).a(byteBuffer);
                AtomicReference<byte[]> atomicReference = uf1.a.f70594a;
                if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                    return imageTypeA;
                }
            } catch (Throwable th2) {
                AtomicReference<byte[]> atomicReference2 = uf1.a.f70594a;
                throw th2;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
