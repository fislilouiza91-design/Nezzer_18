package w90;

import android.util.SparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> extends SparseArray<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Object a;

    public b() {
        super(5);
        this.a = new Object();
    }

    @Override // android.util.SparseArray
    public final T get(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229113245")) {
            return (T) iSurgeon.surgeon$dispatch("1229113245", new Object[]{this, Integer.valueOf(i)});
        }
        try {
            return (T) super.get(i);
        } catch (Throwable th) {
            synchronized (this.a) {
                try {
                    try {
                        return (T) super.get(i);
                    } catch (Throwable th2) {
                        e.a.c1("get::" + th.getMessage());
                        th2.printStackTrace();
                        return null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // android.util.SparseArray
    public final void put(int i, T t) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28962762")) {
            iSurgeon.surgeon$dispatch("28962762", new Object[]{this, Integer.valueOf(i), t});
            return;
        }
        try {
            super.put(i, t);
        } catch (Throwable th) {
            synchronized (this.a) {
                try {
                    super.put(i, t);
                } catch (Throwable th2) {
                    e.a.c1("put::" + th.getMessage());
                    th2.printStackTrace();
                }
            }
        }
    }
}
