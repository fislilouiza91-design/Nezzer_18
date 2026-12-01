package qe;

import androidx.room.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "639781986")) {
            return (String) iSurgeon.surgeon$dispatch("639781986", new Object[]{str});
        }
        int length = str.length() / 2;
        StringBuilder sbA = m0.b.a(String.valueOf(str.substring(0, length).hashCode()));
        sbA.append(String.valueOf(str.substring(length).hashCode()));
        return sbA.toString();
    }

    public static int b(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "208097072")) {
            return ((Integer) iSurgeon.surgeon$dispatch("208097072", new Object[]{inputStream})).intValue();
        }
        int i10 = inputStream.read();
        if (i10 != -1) {
            return i10;
        }
        throw new EOFException();
    }

    public static int c(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1478439841") ? ((Integer) iSurgeon.surgeon$dispatch("1478439841", new Object[]{inputStream})).intValue() : (b(inputStream) << 24) | b(inputStream) | (b(inputStream) << 8) | (b(inputStream) << 16);
    }

    public static long d(InputStream inputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1713643955") ? ((Long) iSurgeon.surgeon$dispatch("-1713643955", new Object[]{inputStream})).longValue() : (((long) b(inputStream)) & 255) | ((((long) b(inputStream)) & 255) << 8) | ((((long) b(inputStream)) & 255) << 16) | ((((long) b(inputStream)) & 255) << 24) | ((((long) b(inputStream)) & 255) << 32) | ((((long) b(inputStream)) & 255) << 40) | ((((long) b(inputStream)) & 255) << 48) | ((255 & ((long) b(inputStream))) << 56);
    }

    public static String e(InputStream inputStream) throws IOException {
        byte[] bArr;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-900998862")) {
            return (String) iSurgeon.surgeon$dispatch("-900998862", new Object[]{inputStream});
        }
        int iD = (int) d(inputStream);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-450845953")) {
            bArr = (byte[]) iSurgeon2.surgeon$dispatch("-450845953", new Object[]{inputStream, Integer.valueOf(iD)});
        } else {
            if (iD <= 0) {
                throw new IOException("length must more than 0 byte");
            }
            byte[] bArr2 = new byte[iD];
            while (i10 < iD) {
                int i11 = inputStream.read(bArr2, i10, iD - i10);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            if (i10 != iD) {
                throw new IOException(j.d(iD, "Expected ", i10, " bytes, read ", " bytes"));
            }
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    public static void f(BufferedOutputStream bufferedOutputStream) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "436601461")) {
            iSurgeon.surgeon$dispatch("436601461", new Object[]{bufferedOutputStream, 538051845});
            return;
        }
        bufferedOutputStream.write(5);
        bufferedOutputStream.write(5);
        bufferedOutputStream.write(18);
        bufferedOutputStream.write(32);
    }

    public static void g(BufferedOutputStream bufferedOutputStream, long j10) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192212049")) {
            iSurgeon.surgeon$dispatch("-1192212049", new Object[]{bufferedOutputStream, Long.valueOf(j10)});
            return;
        }
        bufferedOutputStream.write((byte) j10);
        bufferedOutputStream.write((byte) (j10 >>> 8));
        bufferedOutputStream.write((byte) (j10 >>> 16));
        bufferedOutputStream.write((byte) (j10 >>> 24));
        bufferedOutputStream.write((byte) (j10 >>> 32));
        bufferedOutputStream.write((byte) (j10 >>> 40));
        bufferedOutputStream.write((byte) (j10 >>> 48));
        bufferedOutputStream.write((byte) (j10 >>> 56));
    }

    public static void h(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "282872586")) {
            iSurgeon.surgeon$dispatch("282872586", new Object[]{bufferedOutputStream, str});
            return;
        }
        byte[] bytes = str.getBytes("UTF-8");
        g(bufferedOutputStream, bytes.length);
        bufferedOutputStream.write(bytes, 0, bytes.length);
    }
}
