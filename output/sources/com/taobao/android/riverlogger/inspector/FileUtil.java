package com.taobao.android.riverlogger.inspector;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class FileUtil {
    public static void pipeStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i12 = inputStream.read(bArr);
            if (i12 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i12);
            }
        }
    }

    public static byte[] readFile(File file, boolean z12) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] stream = readStream(fileInputStream, z12);
                fileInputStream.close();
                return stream;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static byte[] readStream(InputStream inputStream, boolean z12) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z12) {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                pipeStream(inputStream, gZIPOutputStream);
                gZIPOutputStream.close();
            } catch (Throwable th2) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } else {
            pipeStream(inputStream, byteArrayOutputStream);
        }
        return byteArrayOutputStream.toByteArray();
    }
}
