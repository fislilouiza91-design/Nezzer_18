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
    public static final C0680a f57727e = new C0680a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f57728a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f57729b = new ArrayList(64);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57730c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57731d = 1048576;

    /* JADX INFO: renamed from: kf.a$a, reason: collision with other inner class name */
    public class C0680a implements Comparator<byte[]> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.util.Comparator
        public final int compare(byte[] bArr, byte[] bArr2) {
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "842934774") ? ((Integer) iSurgeon.surgeon$dispatch("842934774", new Object[]{this, bArr3, bArr4})).intValue() : bArr3.length - bArr4.length;
        }
    }

    public final synchronized byte[] a(int i12) {
        synchronized (this) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-328613542")) {
                return (byte[]) iSurgeon.surgeon$dispatch("-328613542", new Object[]{this, Integer.valueOf(i12)});
            }
            for (int i13 = 0; i13 < this.f57729b.size(); i13++) {
                byte[] bArr = (byte[]) this.f57729b.get(i13);
                if (bArr.length >= i12) {
                    this.f57730c -= bArr.length;
                    this.f57729b.remove(i13);
                    this.f57728a.remove(bArr);
                    return bArr;
                }
            }
            return new byte[i12];
        }
    }

    public final synchronized void b(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738198863")) {
            iSurgeon.surgeon$dispatch("-738198863", new Object[]{this, bArr});
            return;
        }
        if (bArr != null && bArr.length <= this.f57731d) {
            this.f57728a.add(bArr);
            int iBinarySearch = Collections.binarySearch(this.f57729b, bArr, f57727e);
            if (iBinarySearch < 0) {
                iBinarySearch = (-iBinarySearch) - 1;
            }
            this.f57729b.add(iBinarySearch, bArr);
            this.f57730c += bArr.length;
            c();
        }
    }

    public final synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055838747")) {
            iSurgeon.surgeon$dispatch("1055838747", new Object[]{this});
            return;
        }
        while (this.f57730c > this.f57731d) {
            byte[] bArr = (byte[]) this.f57728a.remove(0);
            this.f57729b.remove(bArr);
            this.f57730c -= bArr.length;
        }
    }
}
