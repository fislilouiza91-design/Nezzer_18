package com.bumptech.glide.load.model;

import androidx.annotation.NonNull;
import com.taobao.zcache.global.ZCacheGlobal;
import ef1.b;
import ef1.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class StreamEncoder implements b<InputStream> {
    private static final String TAG = "StreamEncoder";
    private final com.bumptech.glide.load.engine.bitmap_recycle.b byteArrayPool;

    public StreamEncoder(com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this.byteArrayPool = bVar;
    }

    @Override // ef1.b
    public boolean encode(@NonNull InputStream inputStream, @NonNull File file, @NonNull f fVar) throws Throwable {
        byte[] bArr = (byte[]) this.byteArrayPool.b(ZCacheGlobal.ZCacheFeatureDisableIncrement, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            while (true) {
                try {
                    int i12 = inputStream.read(bArr);
                    if (i12 == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i12);
                } catch (IOException unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    this.byteArrayPool.put(bArr);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    this.byteArrayPool.put(bArr);
                    throw th;
                }
            }
            fileOutputStream2.close();
            try {
                fileOutputStream2.close();
            } catch (IOException unused4) {
            }
            this.byteArrayPool.put(bArr);
            return true;
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
