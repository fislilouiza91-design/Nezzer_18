package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h extends cf1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static cf1.b y(File file, long j10) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "773622025")) {
            return (cf1.b) iSurgeon.surgeon$dispatch("773622025", new Object[]{file, 1, 1, Long.valueOf(j10)});
        }
        if (j10 <= 0) {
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
        h hVar = new h(file, j10);
        if (((cf1.b) hVar).b.exists()) {
            try {
                hVar.A();
                hVar.z();
                return hVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                hVar.close();
                cf1.d.a(((cf1.b) hVar).a);
            }
        }
        file.mkdirs();
        h hVar2 = new h(file, j10);
        hVar2.C();
        return hVar2;
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754662868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-754662868", new Object[]{this})).booleanValue();
        }
        int i10 = ph0.c.g;
        int i11 = ((cf1.b) this).k;
        return i11 >= i10 && i11 >= ((cf1.b) this).j.size();
    }
}
