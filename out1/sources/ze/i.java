package ze;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends gf1.e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static gf1.a c(File file, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1560486668") ? (gf1.a) iSurgeon.surgeon$dispatch("-1560486668", new Object[]{file, Long.valueOf(j10)}) : new i(file, j10);
    }

    public final File a(ef1.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962722008")) {
            return (File) iSurgeon.surgeon$dispatch("-1962722008", new Object[]{this, cVar});
        }
        File fileA = super.a(cVar);
        boolean z10 = fileA != null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "500765258")) {
            iSurgeon2.surgeon$dispatch("500765258", new Object[]{this, cVar, Boolean.valueOf(z10)});
            return fileA;
        }
        if (ph0.c.i) {
            ph0.a.a aVarC = ph0.a.b().c();
            aVarC.g();
            String string = cVar.toString();
            if (z10) {
                aVarC.f();
            }
            d("subDiskCacheLog ----> \n key: " + string + ",\n isHit: " + z10 + ", count: " + aVarC.e() + ", hit: " + aVarC.b() + ", rate: " + aVarC.c());
        }
        return fileA;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600092992")) {
            iSurgeon.surgeon$dispatch("-1600092992", new Object[]{this, str});
        } else if (ph0.c.i) {
            System.out.println("disk_opt_tag : " + str);
        }
    }

    public final synchronized cf1.b getDiskCache() throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2020258743")) {
            return (cf1.b) iSurgeon.surgeon$dispatch("2020258743", new Object[]{this});
        }
        if (((gf1.e) this).e == null) {
            d("subCacheInit-------------->");
            ((gf1.e) this).e = h.y(((gf1.e) this).b, ((gf1.e) this).c);
        }
        return ((gf1.e) this).e;
    }
}
