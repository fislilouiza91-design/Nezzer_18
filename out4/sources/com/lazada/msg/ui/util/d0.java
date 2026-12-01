package com.lazada.msg.ui.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.network.Cancelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;
    public int c;
    public T[] d;

    public static int c(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1615323689")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1615323689", new Object[]{Integer.valueOf(i)})).intValue();
        }
        int i2 = i * (-1640531527);
        return i2 ^ (i2 >>> 16);
    }

    public final void a(Cancelable cancelable) {
        T t;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813377512")) {
            ((Boolean) iSurgeon.surgeon$dispatch("813377512", new Object[]{this, cancelable})).getClass();
            return;
        }
        Object[] objArr = this.d;
        int i = this.a;
        int iC = c(cancelable.hashCode()) & i;
        Object obj2 = objArr[iC];
        if (obj2 != null) {
            if (obj2.equals(cancelable)) {
                return;
            }
            do {
                iC = (iC + 1) & i;
                obj = objArr[iC];
                if (obj == null) {
                }
            } while (!obj.equals(cancelable));
            return;
        }
        objArr[iC] = cancelable;
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 < this.c) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-923401536")) {
            iSurgeon2.surgeon$dispatch("-923401536", new Object[]{this});
            return;
        }
        T[] tArr = this.d;
        int length = tArr.length;
        int i3 = length << 1;
        int i4 = i3 - 1;
        T[] tArr2 = (T[]) new Object[i3];
        int i5 = this.b;
        while (true) {
            int i6 = i5 - 1;
            if (i5 == 0) {
                this.a = i4;
                this.c = (int) (i3 * 0.75f);
                this.d = tArr2;
                return;
            }
            do {
                length--;
                t = tArr[length];
            } while (t == null);
            int iC2 = c(t.hashCode()) & i4;
            if (tArr2[iC2] != null) {
                do {
                    iC2 = (iC2 + 1) & i4;
                } while (tArr2[iC2] != null);
            }
            tArr2[iC2] = tArr[length];
            i5 = i6;
        }
    }

    public final Object[] b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-942554674") ? (Object[]) iSurgeon.surgeon$dispatch("-942554674", new Object[]{this}) : this.d;
    }

    public final boolean d(Cancelable cancelable) {
        T t;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693219261")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693219261", new Object[]{this, cancelable})).booleanValue();
        }
        T[] tArr = this.d;
        int i = this.a;
        int iC = c(cancelable.hashCode()) & i;
        T t2 = tArr[iC];
        if (t2 != null) {
            if (t2.equals(cancelable)) {
                return e(iC, i, tArr);
            }
            do {
                iC = (iC + 1) & i;
                t = tArr[iC];
                if (t == null) {
                }
            } while (!t.equals(cancelable));
            return e(iC, i, tArr);
        }
        return false;
    }

    public final boolean e(int i, int i2, Object[] objArr) {
        int i3;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-495582434")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-495582434", new Object[]{this, Integer.valueOf(i), objArr, Integer.valueOf(i2)})).booleanValue();
        }
        this.b--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                obj = objArr[i3];
                if (obj != null) {
                    int iC = c(obj.hashCode()) & i2;
                    if (i > i3) {
                        if (i >= iC && iC > i3) {
                            break;
                        }
                        i4 = i3 + 1;
                    } else {
                        if (i >= iC || iC > i3) {
                            break;
                        }
                        i4 = i3 + 1;
                    }
                } else {
                    objArr[i] = null;
                    return true;
                }
            }
            objArr[i] = obj;
            i = i3;
        }
    }
}
