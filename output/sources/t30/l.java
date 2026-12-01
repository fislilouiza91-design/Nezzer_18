package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l implements Comparable<l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68856a;

    public l(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Version can not be null");
        }
        if (!str.matches("[0-9]+(\\.[0-9]+)*")) {
            throw new IllegalArgumentException("Invalid version format");
        }
        this.f68856a = str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467162133")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-467162133", new Object[]{this, lVar})).intValue();
        }
        if (lVar != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            String[] strArrSplit = (InstrumentAPI.support(iSurgeon2, "-2068693060") ? (String) iSurgeon2.surgeon$dispatch("-2068693060", new Object[]{this}) : this.f68856a).split("\\.");
            ISurgeon iSurgeon3 = $surgeonFlag;
            String[] strArrSplit2 = (InstrumentAPI.support(iSurgeon3, "-2068693060") ? (String) iSurgeon3.surgeon$dispatch("-2068693060", new Object[]{lVar}) : lVar.f68856a).split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            int i12 = 0;
            while (i12 < iMax) {
                int i13 = i12 < strArrSplit.length ? Integer.parseInt(strArrSplit[i12]) : 0;
                int i14 = i12 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i12]) : 0;
                if (i13 < i14) {
                    return -1;
                }
                if (i13 <= i14) {
                    i12++;
                }
            }
            return 0;
        }
        return 1;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728757713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("728757713", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return obj != null && l.class == obj.getClass() && compareTo((l) obj) == 0;
    }
}
