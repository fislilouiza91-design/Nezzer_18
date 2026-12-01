package t51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f68949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f68950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68952d;

    public final int a(byte[] bArr) throws IOException {
        int i12;
        int i13;
        byte b12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043597527")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1043597527", new Object[]{this, bArr})).intValue();
        }
        int i14 = this.f68951c;
        int i15 = this.f68952d;
        byte[] bArr2 = this.f68949a;
        if (i14 >= i15) {
            this.f68952d = this.f68950b.read(bArr2);
            this.f68951c = 0;
        }
        int i16 = 0;
        while (true) {
            i12 = this.f68952d;
            if (i12 == -1 || i16 >= bArr.length || (b12 = bArr2[(i13 = this.f68951c)]) == 10) {
                break;
            }
            bArr[i16] = b12;
            int i17 = i13 + 1;
            this.f68951c = i17;
            if (i17 >= i12) {
                this.f68952d = this.f68950b.read(bArr2);
                this.f68951c = 0;
            }
            i16++;
        }
        this.f68951c++;
        if (i12 == -1) {
            return -1;
        }
        return i16;
    }

    public final void b(FileInputStream fileInputStream) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1439510710")) {
            iSurgeon.surgeon$dispatch("-1439510710", new Object[]{this, fileInputStream});
            return;
        }
        this.f68950b = fileInputStream;
        this.f68952d = 0;
        this.f68951c = 0;
    }

    public final void c() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2062752940")) {
            iSurgeon.surgeon$dispatch("-2062752940", new Object[]{this});
            return;
        }
        int i12 = this.f68951c;
        int i13 = this.f68952d;
        byte[] bArr = this.f68949a;
        if (i12 >= i13) {
            this.f68952d = this.f68950b.read(bArr);
            this.f68951c = 0;
        }
        while (true) {
            int i14 = this.f68952d;
            if (i14 == -1) {
                break;
            }
            int i15 = this.f68951c;
            if (bArr[i15] == 10) {
                break;
            }
            int i16 = i15 + 1;
            this.f68951c = i16;
            if (i16 >= i14) {
                this.f68952d = this.f68950b.read(bArr);
                this.f68951c = 0;
            }
        }
        this.f68951c++;
    }
}
