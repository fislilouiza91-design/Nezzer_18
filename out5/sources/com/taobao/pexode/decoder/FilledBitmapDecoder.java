package com.taobao.pexode.decoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.PexodeOptions;
import com.taobao.pexode.common.AshmemBitmapFactory;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.pexode.common.NdkCore;
import com.taobao.pexode.entity.RewindableStream;
import com.taobao.pexode.exception.PexodeException;
import com.taobao.tcommon.log.FLog;
import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class FilledBitmapDecoder implements Decoder {
    protected static Field sBitmapBufferField;

    public static long getPixelAddressFromBitmap(@NonNull Bitmap bitmap) {
        long[] jArr = {0};
        try {
            NdkCore.nativePinBitmapWithAddr(bitmap, jArr);
        } catch (Throwable th) {
            FLog.e(Pexode.TAG, "get Bitmap pixels address error=%s", th);
        }
        return jArr[0];
    }

    public static boolean invalidBitmap(Bitmap bitmap, PexodeOptions pexodeOptions, String str) {
        if (bitmap == null) {
            FLog.e(Pexode.TAG, "%s bitmap is null", str);
            return true;
        }
        if (bitmap.getHeight() * bitmap.getWidth() >= pexodeOptions.outWidth * pexodeOptions.outHeight) {
            return false;
        }
        FLog.e(Pexode.TAG, "%s bitmap space not large enough", str);
        return true;
    }

    public static Bitmap newBitmap(PexodeOptions pexodeOptions, boolean z) {
        return z ? AshmemBitmapFactory.instance().newBitmap(pexodeOptions.outWidth, pexodeOptions.outHeight, PexodeOptions.CONFIG) : Bitmap.createBitmap(pexodeOptions.outWidth, pexodeOptions.outHeight, PexodeOptions.CONFIG);
    }

    public abstract Bitmap decodeAshmem(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException;

    public abstract Bitmap decodeInBitmap(RewindableStream rewindableStream, PexodeOptions pexodeOptions, DegradeEventListener degradeEventListener) throws PexodeException, IOException;

    public abstract Bitmap decodeNormal(RewindableStream rewindableStream, PexodeOptions pexodeOptions) throws PexodeException;

    public synchronized boolean ensureBitmapBufferField() {
        if (sBitmapBufferField == null) {
            try {
                Field declaredField = Bitmap.class.getDeclaredField("mBuffer");
                sBitmapBufferField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                FLog.e(Pexode.TAG, "ensure Bitmap buffer field error=%s", e);
                return false;
            }
        }
        return true;
    }

    public byte[] getPixelBufferFromBitmap(Bitmap bitmap) {
        try {
            if (ensureBitmapBufferField()) {
                return (byte[]) sBitmapBufferField.get(bitmap);
            }
            return null;
        } catch (Exception e) {
            FLog.e(Pexode.TAG, "get Bitmap buffer field error=%s", e);
            return null;
        }
    }
}
