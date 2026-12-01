package ye;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends FilterInputStream {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.b f17317a;

    public e(ve.a aVar, ef.b bVar) {
        super(aVar);
        this.f17317a = bVar;
    }

    public final int f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "389742050")) {
            return ((Integer) iSurgeon.surgeon$dispatch("389742050", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        if (i10 < 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ef.b bVar = this.f17317a;
            bVar.f13179e = jCurrentTimeMillis;
            if (com.alibaba.aliexpress.painter.util.c.d()) {
                String str = bVar.f13188n;
                System.currentTimeMillis();
                long j10 = bVar.f13178d;
            }
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1619729112") ? ((Integer) iSurgeon.surgeon$dispatch("1619729112", new Object[]{this, bArr})).intValue() : read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782470136")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1782470136", new Object[]{this, bArr, Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        ef.b bVar = this.f17317a;
        if (bVar.f13176b > 0) {
            return f(super.read(bArr, i10, i11));
        }
        int i13 = super.read(bArr, i10, 1);
        bVar.f13176b = System.currentTimeMillis();
        if (i13 > 0 && (i12 = super.read(bArr, i10 + 1, i11 - 1)) > 0) {
            i13 += i12;
        }
        return f(i13);
    }
}
