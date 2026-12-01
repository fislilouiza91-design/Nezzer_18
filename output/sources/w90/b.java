package w90;

import android.util.SparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import x40.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b<T> extends SparseArray<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f71949a;

    public b() {
        super(5);
        this.f71949a = new Object();
    }

    @Override // android.util.SparseArray
    public final T get(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229113245")) {
            return (T) iSurgeon.surgeon$dispatch("1229113245", new Object[]{this, Integer.valueOf(i12)});
        }
        try {
            return (T) super.get(i12);
        } catch (Throwable th2) {
            synchronized (this.f71949a) {
                try {
                    try {
                        return (T) super.get(i12);
                    } catch (Throwable th3) {
                        e.f72767a.c1("get::" + th2.getMessage());
                        th3.printStackTrace();
                        return null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
    }

    @Override // android.util.SparseArray
    public final void put(int i12, T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "28962762")) {
            iSurgeon.surgeon$dispatch("28962762", new Object[]{this, Integer.valueOf(i12), t7});
            return;
        }
        try {
            super.put(i12, t7);
        } catch (Throwable th2) {
            synchronized (this.f71949a) {
                try {
                    super.put(i12, t7);
                } catch (Throwable th3) {
                    e.f72767a.c1("put::" + th2.getMessage());
                    th3.printStackTrace();
                }
            }
        }
    }
}
