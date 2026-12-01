package q5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f66223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66225c;

    public final byte[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2075972766") ? (byte[]) iSurgeon.surgeon$dispatch("2075972766", new Object[]{this}) : this.f66223a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-943295316") ? ((Integer) iSurgeon.surgeon$dispatch("-943295316", new Object[]{this})).intValue() : this.f66225c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745676797") ? ((Integer) iSurgeon.surgeon$dispatch("745676797", new Object[]{this})).intValue() : this.f66224b;
    }

    public final byte d() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483359382")) {
            return ((Byte) iSurgeon.surgeon$dispatch("483359382", new Object[]{this})).byteValue();
        }
        byte[] bArr = this.f66223a;
        if (bArr == null || (i12 = this.f66224b) >= this.f66225c) {
            return (byte) -1;
        }
        this.f66224b = 1 + i12;
        return bArr[i12];
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1949901807") ? ((Double) iSurgeon.surgeon$dispatch("1949901807", new Object[]{this})).doubleValue() : Double.longBitsToDouble(g());
    }

    public final int f() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205779004")) {
            return ((Integer) iSurgeon.surgeon$dispatch("205779004", new Object[]{this})).intValue();
        }
        byte[] bArr = this.f66223a;
        if (bArr == null || (i12 = this.f66224b) >= this.f66225c - 3) {
            return -1;
        }
        int i13 = 1 + i12;
        this.f66224b = i13;
        int i14 = (bArr[i12] & Draft_75.END_OF_FRAME) << 24;
        int i15 = i12 + 2;
        this.f66224b = i15;
        int i16 = ((bArr[i13] & Draft_75.END_OF_FRAME) << 16) | i14;
        int i17 = i12 + 3;
        this.f66224b = i17;
        int i18 = i16 | ((bArr[i15] & Draft_75.END_OF_FRAME) << 8);
        this.f66224b = i12 + 4;
        return i18 | (bArr[i17] & Draft_75.END_OF_FRAME);
    }

    public final long g() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476688554")) {
            return ((Long) iSurgeon.surgeon$dispatch("476688554", new Object[]{this})).longValue();
        }
        byte[] bArr = this.f66223a;
        if (bArr == null || (i12 = this.f66224b) >= this.f66225c - 7) {
            return -1L;
        }
        int i13 = 1 + i12;
        this.f66224b = i13;
        long j12 = (((long) bArr[i12]) & 255) << 56;
        int i14 = i12 + 2;
        this.f66224b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 48);
        int i15 = i12 + 3;
        this.f66224b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 40);
        int i16 = i12 + 4;
        this.f66224b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 32);
        int i17 = i12 + 5;
        this.f66224b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 24);
        int i18 = i12 + 6;
        this.f66224b = i18;
        long j17 = j16 | ((((long) bArr[i17]) & 255) << 16);
        int i19 = i12 + 7;
        this.f66224b = i19;
        long j18 = j17 | ((((long) bArr[i18]) & 255) << 8);
        this.f66224b = i12 + 8;
        return (((long) bArr[i19]) & 255) | j18;
    }

    public final short h() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669294631")) {
            return ((Short) iSurgeon.surgeon$dispatch("-669294631", new Object[]{this})).shortValue();
        }
        byte[] bArr = this.f66223a;
        if (bArr == null || (i12 = this.f66224b) >= this.f66225c - 1) {
            return (short) -1;
        }
        int i13 = 1 + i12;
        this.f66224b = i13;
        int i14 = (bArr[i12] & Draft_75.END_OF_FRAME) << 8;
        this.f66224b = i12 + 2;
        return (short) ((bArr[i13] & Draft_75.END_OF_FRAME) | i14);
    }

    public final boolean i(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805168681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-805168681", new Object[]{this, Integer.valueOf(i12)})).booleanValue();
        }
        int i13 = this.f66225c;
        if (i12 > i13) {
            this.f66224b = i13;
            return false;
        }
        if (i12 < 0) {
            this.f66224b = 0;
            return false;
        }
        this.f66224b = i12;
        return true;
    }

    public final boolean j(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "115653006") ? ((Boolean) iSurgeon.surgeon$dispatch("115653006", new Object[]{this, Integer.valueOf(i12)})).booleanValue() : i(this.f66224b + i12);
    }

    public final void k(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481103770")) {
            iSurgeon.surgeon$dispatch("1481103770", new Object[]{this, bArr});
            return;
        }
        this.f66223a = bArr;
        this.f66225c = bArr.length;
        this.f66224b = 0;
    }

    public final void l(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155701937")) {
            iSurgeon.surgeon$dispatch("1155701937", new Object[]{this, Integer.valueOf(i12)});
        }
    }
}
