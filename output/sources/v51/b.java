package v51;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Comparable<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f71238a = System.currentTimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f71239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71240c;

    public b(String str, String str2) {
        this.f71239b = str;
        this.f71240c = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        b bVar2 = bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-857712950")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-857712950", new Object[]{this, bVar2})).intValue();
        }
        long j12 = this.f71238a;
        long j13 = bVar2.f71238a;
        if (j12 > j13) {
            return 1;
        }
        return j12 < j13 ? -1 : 0;
    }
}
