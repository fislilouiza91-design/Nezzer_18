package kf;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0151a f14443e = new C0151a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f14444a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f14445b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14446c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14447d = 1048576;

    /* JADX INFO: renamed from: kf.a$a, reason: collision with other inner class name */
    public class C0151a implements Comparator<byte[]> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "842934774") ? ((Integer) iSurgeon.surgeon$dispatch("842934774", new Object[]{this, bArr3, bArr4})).intValue() : bArr3.length - bArr4.length;
        }
    }

    public final synchronized byte[] a(int i10) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-328613542")) {
                return (byte[]) iSurgeon.surgeon$dispatch("-328613542", new Object[]{this, Integer.valueOf(i10)});
            }
            for (int i11 = 0; i11 < this.f14445b.size(); i11++) {
                byte[] bArr = (byte[]) this.f14445b.get(i11);
                if (bArr.length >= i10) {
                    this.f14446c -= bArr.length;
                    this.f14445b.remove(i11);
                    this.f14444a.remove(bArr);
                    return bArr;
                }
            }
            return new byte[i10];
        }
    }

    public final synchronized void b(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738198863")) {
            iSurgeon.surgeon$dispatch("-738198863", new Object[]{this, bArr});
            return;
        }
        if (bArr != null && bArr.length <= this.f14447d) {
            this.f14444a.add(bArr);
            int iBinarySearch = Collections.binarySearch(this.f14445b, bArr, f14443e);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 1;
            }
            this.f14445b.add(iBinarySearch, bArr);
            this.f14446c += bArr.length;
            c();
        }
    }

    public final synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055838747")) {
            iSurgeon.surgeon$dispatch("1055838747", new Object[]{this});
            return;
        }
        while (this.f14446c > this.f14447d) {
            byte[] bArr = (byte[]) this.f14444a.remove(0);
            this.f14445b.remove(bArr);
            this.f14446c -= bArr.length;
        }
    }
}
