package q5;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f15406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15408c;

    public final byte[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2075972766") ? (byte[]) iSurgeon.surgeon$dispatch("2075972766", new Object[]{this}) : this.f15406a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-943295316") ? ((Integer) iSurgeon.surgeon$dispatch("-943295316", new Object[]{this})).intValue() : this.f15408c;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "745676797") ? ((Integer) iSurgeon.surgeon$dispatch("745676797", new Object[]{this})).intValue() : this.f15407b;
    }

    public final byte d() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483359382")) {
            return ((Byte) iSurgeon.surgeon$dispatch("483359382", new Object[]{this})).byteValue();
        }
        byte[] bArr = this.f15406a;
        if (bArr == null || (i10 = this.f15407b) >= this.f15408c) {
            return (byte) -1;
        }
        this.f15407b = 1 + i10;
        return bArr[i10];
    }

    public final double e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1949901807") ? ((Double) iSurgeon.surgeon$dispatch("1949901807", new Object[]{this})).doubleValue() : Double.longBitsToDouble(g());
    }

    public final int f() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "205779004")) {
            return ((Integer) iSurgeon.surgeon$dispatch("205779004", new Object[]{this})).intValue();
        }
        byte[] bArr = this.f15406a;
        if (bArr == null || (i10 = this.f15407b) >= this.f15408c - 3) {
            return -1;
        }
        int i11 = 1 + i10;
        this.f15407b = i11;
        int i12 = (bArr[i10] & 255) << 24;
        int i13 = i10 + 2;
        this.f15407b = i13;
        int i14 = ((bArr[i11] & 255) << 16) | i12;
        int i15 = i10 + 3;
        this.f15407b = i15;
        int i16 = i14 | ((bArr[i13] & 255) << 8);
        this.f15407b = i10 + 4;
        return i16 | (bArr[i15] & 255);
    }

    public final long g() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476688554")) {
            return ((Long) iSurgeon.surgeon$dispatch("476688554", new Object[]{this})).longValue();
        }
        byte[] bArr = this.f15406a;
        if (bArr == null || (i10 = this.f15407b) >= this.f15408c - 7) {
            return -1L;
        }
        int i11 = 1 + i10;
        this.f15407b = i11;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i12 = i10 + 2;
        this.f15407b = i12;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i13 = i10 + 3;
        this.f15407b = i13;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i14 = i10 + 4;
        this.f15407b = i14;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i15 = i10 + 5;
        this.f15407b = i15;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i16 = i10 + 6;
        this.f15407b = i16;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i17 = i10 + 7;
        this.f15407b = i17;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        this.f15407b = i10 + 8;
        return (((long) bArr[i17]) & 255) | j16;
    }

    public final short h() {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669294631")) {
            return ((Short) iSurgeon.surgeon$dispatch("-669294631", new Object[]{this})).shortValue();
        }
        byte[] bArr = this.f15406a;
        if (bArr == null || (i10 = this.f15407b) >= this.f15408c - 1) {
            return (short) -1;
        }
        int i11 = 1 + i10;
        this.f15407b = i11;
        int i12 = (bArr[i10] & 255) << 8;
        this.f15407b = i10 + 2;
        return (short) ((bArr[i11] & 255) | i12);
    }

    public final boolean i(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-805168681")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-805168681", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        int i11 = this.f15408c;
        if (i10 > i11) {
            this.f15407b = i11;
            return false;
        }
        if (i10 < 0) {
            this.f15407b = 0;
            return false;
        }
        this.f15407b = i10;
        return true;
    }

    public final boolean j(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "115653006") ? ((Boolean) iSurgeon.surgeon$dispatch("115653006", new Object[]{this, Integer.valueOf(i10)})).booleanValue() : i(this.f15407b + i10);
    }

    public final void k(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1481103770")) {
            iSurgeon.surgeon$dispatch("1481103770", new Object[]{this, bArr});
            return;
        }
        this.f15406a = bArr;
        this.f15408c = bArr.length;
        this.f15407b = 0;
    }

    public final void l(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1155701937")) {
            iSurgeon.surgeon$dispatch("1155701937", new Object[]{this, Integer.valueOf(i10)});
        }
    }
}
