package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class f<T> extends o {
    public f(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void bind(o2.f fVar, T t7);

    public final void insert(T t7) {
        o2.f fVarAcquire = acquire();
        try {
            bind(fVarAcquire, t7);
            fVarAcquire.L();
        } finally {
            release(fVarAcquire);
        }
    }

    public final long insertAndReturnId(T t7) {
        o2.f fVarAcquire = acquire();
        try {
            bind(fVarAcquire, t7);
            return fVarAcquire.L();
        } finally {
            release(fVarAcquire);
        }
    }

    public final long[] insertAndReturnIdsArray(Collection<? extends T> collection) {
        o2.f fVarAcquire = acquire();
        try {
            long[] jArr = new long[collection.size()];
            Iterator<? extends T> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(fVarAcquire, it.next());
                jArr[i10] = fVarAcquire.L();
                i10++;
            }
            release(fVarAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection<? extends T> collection) {
        o2.f fVarAcquire = acquire();
        try {
            Long[] lArr = new Long[collection.size()];
            Iterator<? extends T> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(fVarAcquire, it.next());
                lArr[i10] = Long.valueOf(fVarAcquire.L());
                i10++;
            }
            release(fVarAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(T[] tArr) {
        o2.f fVarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(tArr.length);
            int i10 = 0;
            for (T t7 : tArr) {
                bind(fVarAcquire, t7);
                arrayList.add(i10, Long.valueOf(fVarAcquire.L()));
                i10++;
            }
            release(fVarAcquire);
            return arrayList;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final void insert(T[] tArr) {
        o2.f fVarAcquire = acquire();
        try {
            for (T t7 : tArr) {
                bind(fVarAcquire, t7);
                fVarAcquire.L();
            }
            release(fVarAcquire);
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final long[] insertAndReturnIdsArray(T[] tArr) {
        o2.f fVarAcquire = acquire();
        try {
            long[] jArr = new long[tArr.length];
            int i10 = 0;
            for (T t7 : tArr) {
                bind(fVarAcquire, t7);
                jArr[i10] = fVarAcquire.L();
                i10++;
            }
            release(fVarAcquire);
            return jArr;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final Long[] insertAndReturnIdsArrayBox(T[] tArr) {
        o2.f fVarAcquire = acquire();
        try {
            Long[] lArr = new Long[tArr.length];
            int i10 = 0;
            for (T t7 : tArr) {
                bind(fVarAcquire, t7);
                lArr[i10] = Long.valueOf(fVarAcquire.L());
                i10++;
            }
            release(fVarAcquire);
            return lArr;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final List<Long> insertAndReturnIdsList(Collection<? extends T> collection) {
        o2.f fVarAcquire = acquire();
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<? extends T> it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bind(fVarAcquire, it.next());
                arrayList.add(i10, Long.valueOf(fVarAcquire.L()));
                i10++;
            }
            release(fVarAcquire);
            return arrayList;
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }

    public final void insert(Iterable<? extends T> iterable) {
        o2.f fVarAcquire = acquire();
        try {
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                bind(fVarAcquire, it.next());
                fVarAcquire.L();
            }
            release(fVarAcquire);
        } catch (Throwable th2) {
            release(fVarAcquire);
            throw th2;
        }
    }
}
