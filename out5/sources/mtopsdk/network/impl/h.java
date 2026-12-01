package mtopsdk.network.impl;

import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class h implements Runnable {
    public final /* synthetic */ byte[] a;
    public final /* synthetic */ g b;

    public h(g gVar, byte[] bArr) {
        this.b = gVar;
        this.a = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iMax;
        int i;
        if (!this.b.t.get()) {
            this.b.s.getAndAdd(1);
        }
        if (this.b.c.get()) {
            return;
        }
        try {
            if (this.b.k <= 0) {
                this.b.k = System.currentTimeMillis();
            }
            g gVar = this.b;
            gVar.v = g.b(gVar, this.a);
            if (this.b.n <= 0) {
                this.b.n = System.currentTimeMillis();
            }
            while (true) {
                g gVar2 = this.b;
                byte[] bArr = gVar2.w;
                int iMax2 = gVar2.j ? Math.max(0, (this.b.v - this.a.length) - 2) : 0;
                int i2 = this.b.v;
                if (bArr != null && bArr.length != 0 && iMax2 <= i2 && i2 <= bArr.length) {
                    iMax = Math.max(iMax2, 0);
                    while (true) {
                        if (iMax >= i2) {
                            iMax = -1;
                            break;
                        } else if (bArr[iMax] == 10 && (i = iMax + 1) < i2 && bArr[i] == 10) {
                            break;
                        } else {
                            iMax++;
                        }
                    }
                } else {
                    iMax = -1;
                    break;
                }
                if (iMax == -1) {
                    return;
                }
                TBSdkLog.d("mtopsdk.StreamNetworkListenerAdapter", this.b.d, "[------findNewlineIndex] index = " + iMax);
                if (this.b.o <= 0 && this.b.n >= 0) {
                    this.b.o = System.currentTimeMillis() - this.b.n;
                }
                g gVar3 = this.b;
                g.a(gVar3, gVar3.w, iMax);
                g gVar4 = this.b;
                byte[] bArr2 = gVar4.w;
                int i3 = iMax + 2;
                int i4 = gVar4.v;
                if (i3 >= i4) {
                    gVar4.v = 0;
                } else {
                    int i5 = i4 - i3;
                    System.arraycopy(bArr2, i3, bArr2, 0, i5);
                    gVar4.v = i5;
                }
            }
        } catch (Throwable th) {
            TBSdkLog.e("mtopsdk.StreamNetworkListenerAdapter", this.b.d, "[parseStreamData1]Read data failed.", th);
            this.b.A = null;
        }
    }
}
