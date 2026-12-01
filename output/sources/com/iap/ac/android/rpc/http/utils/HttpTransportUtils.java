package com.iap.ac.android.rpc.http.utils;

import android.taobao.windvane.embed.a;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.rpc.http.error.HttpError;
import com.iap.ac.android.rpc.http.error.HttpException;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpTransportUtils {
    private static final String TAG = logTag("HttpTransportUtils");

    public static void close(@Nullable Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException e12) {
            ACLog.w(TAG, "Take it easy, just cannot close stream.", e12);
        }
    }

    public static Exception createException(@NonNull HttpError httpError, String str) {
        return new HttpException(httpError.getErrorCode(), str);
    }

    @NonNull
    public static String getLanguage() {
        return Locale.getDefault().toString();
    }

    @NonNull
    public static String logTag(@NonNull String str) {
        return a.c("HttpTransport-", str);
    }

    @Nullable
    public static byte[] readBytes(@Nullable InputStream inputStream) {
        return readBytes(inputStream, true);
    }

    public static Exception createException(@NonNull String str, String str2) {
        return new HttpException(str, str2);
    }

    @Nullable
    public static byte[] readBytes(@Nullable InputStream inputStream, boolean z12) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i12 = inputStream.read(bArr);
                if (i12 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i12);
            } catch (Exception e12) {
                ACLog.e(TAG, "readBytes exception", e12);
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (z12) {
            close(inputStream);
        }
        return byteArray;
    }
}
