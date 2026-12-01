package androidx.profileinstaller;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(19)
public final class f {
    public static byte[] a(@NonNull byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    @NonNull
    public static byte[] b(@NonNull InputStream inputStream, int i12) throws IOException {
        byte[] bArr = new byte[i12];
        int i13 = 0;
        while (i13 < i12) {
            int i14 = inputStream.read(bArr, i13, i12 - i13);
            if (i14 < 0) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i12, "Not enough bytes to read: "));
            }
            i13 += i14;
        }
        return bArr;
    }

    @NonNull
    public static byte[] c(@NonNull FileInputStream fileInputStream, int i12, int i13) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i13];
            byte[] bArr2 = new byte[2048];
            int i14 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i14 < i12) {
                int i15 = fileInputStream.read(bArr2);
                if (i15 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i12 + " bytes");
                }
                inflater.setInput(bArr2, 0, i15);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i13 - iInflate);
                    i14 += i15;
                } catch (DataFormatException e12) {
                    throw new IllegalStateException(e12.getMessage());
                }
            }
            if (i14 == i12) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i12 + " actual=" + i14);
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    public static long d(@NonNull InputStream inputStream, int i12) throws IOException {
        byte[] bArrB = b(inputStream, i12);
        long j12 = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            j12 += ((long) (bArrB[i13] & Draft_75.END_OF_FRAME)) << (i13 * 8);
        }
        return j12;
    }

    public static void e(@NonNull ByteArrayOutputStream byteArrayOutputStream, long j12, int i12) throws IOException {
        byte[] bArr = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[i13] = (byte) ((j12 >> (i13 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void f(@NonNull ByteArrayOutputStream byteArrayOutputStream, int i12) throws IOException {
        e(byteArrayOutputStream, i12, 2);
    }
}
