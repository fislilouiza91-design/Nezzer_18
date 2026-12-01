package ye;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends FilterInputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.b f74215a;

    public e(ve.a aVar, ef.b bVar) {
        super(aVar);
        this.f74215a = bVar;
    }

    public final int f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389742050")) {
            return ((Integer) iSurgeon.surgeon$dispatch("389742050", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        if (i12 < 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ef.b bVar = this.f74215a;
            bVar.f52149e = jCurrentTimeMillis;
            if (com.alibaba.aliexpress.painter.util.c.d()) {
                String str = bVar.f52158n;
                System.currentTimeMillis();
                long j12 = bVar.f52148d;
            }
        }
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619729112") ? ((Integer) iSurgeon.surgeon$dispatch("1619729112", new Object[]{this, bArr})).intValue() : read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i12, int i13) throws IOException {
        int i14;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782470136")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1782470136", new Object[]{this, bArr, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        ef.b bVar = this.f74215a;
        if (bVar.f52146b > 0) {
            return f(super.read(bArr, i12, i13));
        }
        int i15 = super.read(bArr, i12, 1);
        bVar.f52146b = System.currentTimeMillis();
        if (i15 > 0 && (i14 = super.read(bArr, i12 + 1, i13 - 1)) > 0) {
            i15 += i14;
        }
        return f(i15);
    }
}
