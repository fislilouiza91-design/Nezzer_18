package u4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532067721") ? ((Integer) iSurgeon.surgeon$dispatch("-532067721", new Object[]{bArr, Integer.valueOf(i10)})).intValue() : bArr[i10] & 255;
    }

    public static int b(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728581226") ? ((Integer) iSurgeon.surgeon$dispatch("-728581226", new Object[]{bArr, Integer.valueOf(i10)})).intValue() : (bArr[i10] & 255) | ((bArr[1 + i10] & 255) << 8);
    }

    public static int c(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925094731") ? ((Integer) iSurgeon.surgeon$dispatch("-925094731", new Object[]{bArr, Integer.valueOf(i10)})).intValue() : (bArr[i10] & 255) | ((bArr[1 + i10] & 255) << 8) | ((bArr[2 + i10] & 255) << 16);
    }

    public static int d(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121608236") ? ((Integer) iSurgeon.surgeon$dispatch("-1121608236", new Object[]{bArr, Integer.valueOf(i10)})).intValue() : (bArr[i10] & 255) | ((bArr[1 + i10] & 255) << 8) | ((bArr[2 + i10] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
    }

    public static double e(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2050213370") ? ((Double) iSurgeon.surgeon$dispatch("-2050213370", new Object[]{bArr, Integer.valueOf(i10)})).doubleValue() : Double.longBitsToDouble(f(i10, bArr));
    }

    public static long f(int i10, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907662255") ? ((Long) iSurgeon.surgeon$dispatch("-1907662255", new Object[]{bArr, Integer.valueOf(i10)})).longValue() : ((long) (bArr[i10] & 255)) | (((long) (bArr[1 + i10] & 255)) << 8) | (((long) (bArr[i10 + 7] & 255)) << 56) | (((long) (bArr[i10 + 6] & 255)) << 48) | (((long) (bArr[i10 + 5] & 255)) << 40) | (((long) (bArr[i10 + 4] & 255)) << 32) | (((long) (bArr[i10 + 3] & 255)) << 24) | (((long) (bArr[2 + i10] & 255)) << 16);
    }
}
