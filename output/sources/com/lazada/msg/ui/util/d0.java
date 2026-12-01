package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.Cancelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f48197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f48198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T[] f48199d;

    public static int c(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615323689")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1615323689", new Object[]{Integer.valueOf(i12)})).intValue();
        }
        int i13 = i12 * (-1640531527);
        return i13 ^ (i13 >>> 16);
    }

    public final void a(Cancelable cancelable) {
        T t7;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813377512")) {
            ((Boolean) iSurgeon.surgeon$dispatch("813377512", new Object[]{this, cancelable})).getClass();
            return;
        }
        Object[] objArr = this.f48199d;
        int i12 = this.f48196a;
        int iC = c(cancelable.hashCode()) & i12;
        Object obj2 = objArr[iC];
        if (obj2 != null) {
            if (obj2.equals(cancelable)) {
                return;
            }
            do {
                iC = (iC + 1) & i12;
                obj = objArr[iC];
                if (obj == null) {
                }
            } while (!obj.equals(cancelable));
            return;
        }
        objArr[iC] = cancelable;
        int i13 = this.f48197b + 1;
        this.f48197b = i13;
        if (i13 < this.f48198c) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-923401536")) {
            iSurgeon2.surgeon$dispatch("-923401536", new Object[]{this});
            return;
        }
        T[] tArr = this.f48199d;
        int length = tArr.length;
        int i14 = length << 1;
        int i15 = i14 - 1;
        T[] tArr2 = (T[]) new Object[i14];
        int i16 = this.f48197b;
        while (true) {
            int i17 = i16 - 1;
            if (i16 == 0) {
                this.f48196a = i15;
                this.f48198c = (int) (i14 * 0.75f);
                this.f48199d = tArr2;
                return;
            }
            do {
                length--;
                t7 = tArr[length];
            } while (t7 == null);
            int iC2 = c(t7.hashCode()) & i15;
            if (tArr2[iC2] != null) {
                do {
                    iC2 = (iC2 + 1) & i15;
                } while (tArr2[iC2] != null);
            }
            tArr2[iC2] = tArr[length];
            i16 = i17;
        }
    }

    public final Object[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-942554674") ? (Object[]) iSurgeon.surgeon$dispatch("-942554674", new Object[]{this}) : this.f48199d;
    }

    public final boolean d(Cancelable cancelable) {
        T t7;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693219261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693219261", new Object[]{this, cancelable})).booleanValue();
        }
        T[] tArr = this.f48199d;
        int i12 = this.f48196a;
        int iC = c(cancelable.hashCode()) & i12;
        T t12 = tArr[iC];
        if (t12 != null) {
            if (t12.equals(cancelable)) {
                return e(iC, i12, tArr);
            }
            do {
                iC = (iC + 1) & i12;
                t7 = tArr[iC];
                if (t7 == null) {
                }
            } while (!t7.equals(cancelable));
            return e(iC, i12, tArr);
        }
        return false;
    }

    public final boolean e(int i12, int i13, Object[] objArr) {
        int i14;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495582434")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-495582434", new Object[]{this, Integer.valueOf(i12), objArr, Integer.valueOf(i13)})).booleanValue();
        }
        this.f48197b--;
        while (true) {
            int i15 = i12 + 1;
            while (true) {
                i14 = i15 & i13;
                obj = objArr[i14];
                if (obj != null) {
                    int iC = c(obj.hashCode()) & i13;
                    if (i12 > i14) {
                        if (i12 >= iC && iC > i14) {
                            break;
                        }
                        i15 = i14 + 1;
                    } else {
                        if (i12 >= iC || iC > i14) {
                            break;
                        }
                        i15 = i14 + 1;
                    }
                } else {
                    objArr[i12] = null;
                    return true;
                }
            }
            objArr[i12] = obj;
            i12 = i14;
        }
    }
}
