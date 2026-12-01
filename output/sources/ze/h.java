package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends cf1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static cf1.b y(File file, long j12) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773622025")) {
            return (cf1.b) iSurgeon.surgeon$dispatch("773622025", new Object[]{file, 1, 1, Long.valueOf(j12)});
        }
        if (j12 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                cf1.b.E(file2, file3, false);
            }
        }
        h hVar = new h(file, j12);
        if (hVar.f6692b.exists()) {
            try {
                hVar.A();
                hVar.z();
                return hVar;
            } catch (IOException e12) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e12.getMessage() + ", removing");
                hVar.close();
                cf1.d.a(hVar.f6691a);
            }
        }
        file.mkdirs();
        h hVar2 = new h(file, j12);
        hVar2.C();
        return hVar2;
    }

    @Override // cf1.b
    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754662868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-754662868", new Object[]{this})).booleanValue();
        }
        int i12 = ph0.c.f65723g;
        int i13 = this.f6701k;
        return i13 >= i12 && i13 >= this.f6700j.size();
    }
}
