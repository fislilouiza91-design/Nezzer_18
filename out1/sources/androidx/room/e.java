package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class e<T> extends o {
    public e(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void bind(o2.f fVar, T t7);

    @Override // androidx.room.o
    public abstract String createQuery();

    public final int handle(T t7) {
        o2.f fVarAcquire = acquire();
        try {
            bind(fVarAcquire, t7);
            return fVarAcquire.o();
        } finally {
            release(fVarAcquire);
        }
    }

    public final int handleMultiple(Iterable<? extends T> iterable) {
        o2.f fVarAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            int iO = 0;
            while (it.hasNext()) {
                bind(fVarAcquire, it.next());
                iO += fVarAcquire.o();
            }
            release(fVarAcquire);
            return iO;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final int handleMultiple(T[] tArr) {
        o2.f fVarAcquire = acquire();
        try {
            int iO = 0;
            for (T t7 : tArr) {
                bind(fVarAcquire, t7);
                iO += fVarAcquire.o();
            }
            release(fVarAcquire);
            return iO;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }
}
