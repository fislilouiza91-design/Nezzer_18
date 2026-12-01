package u4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-532067721") ? ((Integer) iSurgeon.surgeon$dispatch("-532067721", new Object[]{bArr, Integer.valueOf(i12)})).intValue() : bArr[i12] & Draft_75.END_OF_FRAME;
    }

    public static int b(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-728581226") ? ((Integer) iSurgeon.surgeon$dispatch("-728581226", new Object[]{bArr, Integer.valueOf(i12)})).intValue() : (bArr[i12] & Draft_75.END_OF_FRAME) | ((bArr[1 + i12] & Draft_75.END_OF_FRAME) << 8);
    }

    public static int c(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-925094731") ? ((Integer) iSurgeon.surgeon$dispatch("-925094731", new Object[]{bArr, Integer.valueOf(i12)})).intValue() : (bArr[i12] & Draft_75.END_OF_FRAME) | ((bArr[1 + i12] & Draft_75.END_OF_FRAME) << 8) | ((bArr[2 + i12] & Draft_75.END_OF_FRAME) << 16);
    }

    public static int d(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1121608236") ? ((Integer) iSurgeon.surgeon$dispatch("-1121608236", new Object[]{bArr, Integer.valueOf(i12)})).intValue() : (bArr[i12] & Draft_75.END_OF_FRAME) | ((bArr[1 + i12] & Draft_75.END_OF_FRAME) << 8) | ((bArr[2 + i12] & Draft_75.END_OF_FRAME) << 16) | ((bArr[i12 + 3] & Draft_75.END_OF_FRAME) << 24);
    }

    public static double e(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2050213370") ? ((Double) iSurgeon.surgeon$dispatch("-2050213370", new Object[]{bArr, Integer.valueOf(i12)})).doubleValue() : Double.longBitsToDouble(f(i12, bArr));
    }

    public static long f(int i12, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1907662255") ? ((Long) iSurgeon.surgeon$dispatch("-1907662255", new Object[]{bArr, Integer.valueOf(i12)})).longValue() : ((long) (bArr[i12] & Draft_75.END_OF_FRAME)) | (((long) (bArr[1 + i12] & Draft_75.END_OF_FRAME)) << 8) | (((long) (bArr[i12 + 7] & Draft_75.END_OF_FRAME)) << 56) | (((long) (bArr[i12 + 6] & Draft_75.END_OF_FRAME)) << 48) | (((long) (bArr[i12 + 5] & Draft_75.END_OF_FRAME)) << 40) | (((long) (bArr[i12 + 4] & Draft_75.END_OF_FRAME)) << 32) | (((long) (bArr[i12 + 3] & Draft_75.END_OF_FRAME)) << 24) | (((long) (bArr[2 + i12] & Draft_75.END_OF_FRAME)) << 16);
    }
}
