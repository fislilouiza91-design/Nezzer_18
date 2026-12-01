package org.greenrobot.greendao;

import aa0.z0;
import android.database.CrossProcessCursor;
import android.database.Cursor;
import android.database.CursorWindow;
import android.database.sqlite.SQLiteStatement;
import androidx.fragment.app.g0;
import aq0.a0;
import com.alibaba.aliexpresshd.push.o;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import nz1.f;
import nz1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a<T, K> {
    protected final mz1.a config;

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    protected final kz1.a f65046db;
    protected final lz1.a<K, T> identityScope;
    protected final lz1.b<T> identityScopeLong;
    protected final boolean isStandardSQLite;
    protected final int pkOrdinal;
    protected final c session;
    protected final mz1.e statements;

    public a(mz1.a aVar) {
        this(aVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void deleteByKeyInsideSynchronized(K k12, kz1.c cVar) {
        if (k12 instanceof Long) {
            ((kz1.e) cVar).a(1, ((Long) k12).longValue());
        } else {
            if (k12 == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            ((kz1.e) cVar).b(1, k12.toString());
        }
        ((kz1.e) cVar).f60405a.execute();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:51:0x0021, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:51:0x0021, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[Catch: all -> 0x001c, TryCatch #2 {, blocks: (B:4:0x000f, B:6:0x0013, B:32:0x005f, B:34:0x0063, B:35:0x0066, B:28:0x0057, B:30:0x005b, B:31:0x005e, B:12:0x0021, B:13:0x0025, B:15:0x002b, B:17:0x0038, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:26:0x0053), top: B:53:0x000f, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0044 A[SYNTHETIC] */
    private void deleteInTxInternal(Iterable<T> iterable, Iterable<K> iterable2) {
        ArrayList arrayList;
        lz1.a<K, T> aVar;
        lz1.a<K, T> aVar2;
        assertSinglePk();
        kz1.c cVarA = this.statements.a();
        this.f65046db.a();
        try {
            synchronized (cVarA) {
                lz1.a<K, T> aVar3 = this.identityScope;
                if (aVar3 != null) {
                    aVar3.lock();
                    arrayList = new ArrayList();
                } else {
                    arrayList = null;
                }
                if (iterable != null) {
                    try {
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            K keyVerified = getKeyVerified(it.next());
                            deleteByKeyInsideSynchronized(keyVerified, cVarA);
                            if (arrayList != null) {
                                arrayList.add(keyVerified);
                            }
                        }
                        if (iterable2 != null) {
                            for (K k12 : iterable2) {
                                deleteByKeyInsideSynchronized(k12, cVarA);
                                if (arrayList != null) {
                                    arrayList.add(k12);
                                }
                            }
                        }
                        aVar = this.identityScope;
                        if (aVar != null) {
                            aVar.unlock();
                        }
                    } catch (Throwable th2) {
                        lz1.a<K, T> aVar4 = this.identityScope;
                        if (aVar4 != null) {
                            aVar4.unlock();
                        }
                        throw th2;
                    }
                } else {
                    if (iterable2 != null) {
                        while (r4.hasNext()) {
                            deleteByKeyInsideSynchronized(k12, cVarA);
                            if (arrayList != null) {
                                arrayList.add(k12);
                            }
                        }
                    }
                    aVar = this.identityScope;
                    if (aVar != null) {
                        aVar.unlock();
                    }
                }
                throw th;
            }
            this.f65046db.e();
            if (arrayList != null && (aVar2 = this.identityScope) != null) {
                aVar2.e(arrayList);
            }
            this.f65046db.g();
        } catch (Throwable th3) {
            this.f65046db.g();
            throw th3;
        }
    }

    private long executeInsert(T t7, kz1.c cVar, boolean z12) {
        long jInsertInsideTx;
        if (this.f65046db.m()) {
            jInsertInsideTx = insertInsideTx(t7, cVar);
        } else {
            this.f65046db.a();
            try {
                jInsertInsideTx = insertInsideTx(t7, cVar);
                this.f65046db.e();
                this.f65046db.g();
            } catch (Throwable th2) {
                this.f65046db.g();
                throw th2;
            }
        }
        if (z12) {
            updateKeyAfterInsertAndAttach(t7, jInsertInsideTx, true);
        }
        return jInsertInsideTx;
    }

    private void executeInsertInTx(kz1.c cVar, Iterable<T> iterable, boolean z12) {
        this.f65046db.a();
        try {
            synchronized (cVar) {
                try {
                    lz1.a<K, T> aVar = this.identityScope;
                    if (aVar != null) {
                        aVar.lock();
                    }
                    try {
                        if (this.isStandardSQLite) {
                            SQLiteStatement sQLiteStatement = ((kz1.e) cVar).f60405a;
                            for (T t7 : iterable) {
                                bindValues(sQLiteStatement, t7);
                                if (z12) {
                                    updateKeyAfterInsertAndAttach(t7, sQLiteStatement.executeInsert(), false);
                                } else {
                                    sQLiteStatement.execute();
                                }
                            }
                        } else {
                            for (T t12 : iterable) {
                                bindValues(cVar, t12);
                                if (z12) {
                                    updateKeyAfterInsertAndAttach(t12, ((kz1.e) cVar).f60405a.executeInsert(), false);
                                } else {
                                    ((kz1.e) cVar).f60405a.execute();
                                }
                            }
                        }
                        lz1.a<K, T> aVar2 = this.identityScope;
                        if (aVar2 != null) {
                            aVar2.unlock();
                        }
                    } catch (Throwable th2) {
                        lz1.a<K, T> aVar3 = this.identityScope;
                        if (aVar3 != null) {
                            aVar3.unlock();
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.f65046db.e();
            this.f65046db.g();
        } catch (Throwable th4) {
            this.f65046db.g();
            throw th4;
        }
    }

    private long insertInsideTx(T t7, kz1.c cVar) {
        synchronized (cVar) {
            try {
                if (!this.isStandardSQLite) {
                    bindValues(cVar, t7);
                    return ((kz1.e) cVar).f60405a.executeInsert();
                }
                SQLiteStatement sQLiteStatement = ((kz1.e) cVar).f60405a;
                bindValues(sQLiteStatement, t7);
                return sQLiteStatement.executeInsert();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int numRows = cursorWindow.getNumRows() + cursorWindow.getStartPosition();
        int i12 = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            if (i12 + 1 >= numRows) {
                CursorWindow cursorWindowMoveToNextUnlocked = moveToNextUnlocked(cursor);
                if (cursorWindowMoveToNextUnlocked == null) {
                    return;
                }
                numRows = cursorWindowMoveToNextUnlocked.getNumRows() + cursorWindowMoveToNextUnlocked.getStartPosition();
            } else if (!cursor.moveToNext()) {
                return;
            }
            i12 += 2;
        }
    }

    private CursorWindow moveToNextUnlocked(Cursor cursor) {
        this.identityScope.unlock();
        try {
            if (cursor.moveToNext()) {
                return ((CrossProcessCursor) cursor).getWindow();
            }
            return null;
        } finally {
            this.identityScope.lock();
        }
    }

    public void assertSinglePk() {
        if (this.config.f62559e.length == 1) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this);
        sb2.append(" (");
        throw new DaoException(a0.b(sb2, this.config.f62556b, ") does not have a single-column primary key"));
    }

    public void attachEntity(T t7) {
    }

    public abstract void bindValues(SQLiteStatement sQLiteStatement, T t7);

    public abstract void bindValues(kz1.c cVar, T t7);

    public long count() {
        mz1.e eVar = this.statements;
        if (eVar.f62584i == null) {
            int i12 = mz1.d.f62575a;
            eVar.f62584i = eVar.f62576a.j(z0.b(new StringBuilder("SELECT COUNT(*) FROM \""), eVar.f62577b, '\"'));
        }
        return ((kz1.e) eVar.f62584i).f60405a.simpleQueryForLong();
    }

    public void delete(T t7) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t7));
    }

    public void deleteAll() {
        o.a(new StringBuilder("DELETE FROM '"), this.config.f62556b, "'", this.f65046db);
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public void deleteByKey(K k12) {
        assertSinglePk();
        kz1.c cVarA = this.statements.a();
        if (this.f65046db.m()) {
            synchronized (cVarA) {
                deleteByKeyInsideSynchronized(k12, cVarA);
            }
        } else {
            this.f65046db.a();
            try {
                synchronized (cVarA) {
                    deleteByKeyInsideSynchronized(k12, cVarA);
                }
                this.f65046db.e();
                this.f65046db.g();
            } catch (Throwable th2) {
                this.f65046db.g();
                throw th2;
            }
        }
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.remove(k12);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t7) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.d(getKeyVerified(t7), t7);
    }

    public void detachAll() {
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.f62558d;
    }

    public kz1.a getDatabase() {
        return this.f65046db;
    }

    public abstract K getKey(T t7);

    public K getKeyVerified(T t7) {
        K key = getKey(t7);
        if (key != null) {
            return key;
        }
        if (t7 == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.f62560f;
    }

    public String[] getPkColumns() {
        return this.config.f62559e;
    }

    public e getPkProperty() {
        return this.config.f62561g;
    }

    public e[] getProperties() {
        return this.config.f62557c;
    }

    public c getSession() {
        return this.session;
    }

    public mz1.e getStatements() {
        return this.config.f62563i;
    }

    public String getTablename() {
        return this.config.f62556b;
    }

    public abstract boolean hasKey(T t7);

    public long insert(T t7) {
        return executeInsert(t7, this.statements.c(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t7) {
        return executeInsert(t7, this.statements.b(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z12) {
        executeInsertInTx(this.statements.b(), iterable, z12);
    }

    public long insertWithoutSettingPk(T t7) {
        return executeInsert(t7, this.statements.b(), false);
    }

    public abstract boolean isEntityUpdateable();

    public T load(K k12) {
        T t7;
        assertSinglePk();
        if (k12 == null) {
            return null;
        }
        lz1.a<K, T> aVar = this.identityScope;
        return (aVar == null || (t7 = aVar.get(k12)) == null) ? loadUniqueAndCloseCursor(this.f65046db.n(this.statements.e(), new String[]{k12.toString()})) : t7;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.f65046db.n(this.statements.d(), null));
    }

    public List<T> loadAllAndCloseCursor(Cursor cursor) {
        try {
            return loadAllFromCursor(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:42:? A[SYNTHETIC] */
    public List<T> loadAllFromCursor(Cursor cursor) {
        CursorWindow window;
        boolean z12;
        lz1.a<K, T> aVar;
        lz1.a<K, T> aVar2;
        int count = cursor.getCount();
        if (count == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(count);
        if (cursor instanceof CrossProcessCursor) {
            window = ((CrossProcessCursor) cursor).getWindow();
            if (window != null) {
                if (window.getNumRows() == count) {
                    cursor = new mz1.b(window);
                    z12 = true;
                } else {
                    window.getNumRows();
                }
            }
            if (cursor.moveToFirst()) {
                aVar = this.identityScope;
                if (aVar != null) {
                    aVar.lock();
                    this.identityScope.c(count);
                }
                if (!z12 || window == null) {
                    do {
                        arrayList.add(loadCurrent(cursor, 0, false));
                    } while (cursor.moveToNext());
                    if (aVar2 != null) {
                        return arrayList;
                    }
                } else {
                    try {
                        if (this.identityScope != null) {
                            loadAllUnlockOnWindowBounds(cursor, window, arrayList);
                        } else {
                            do {
                                arrayList.add(loadCurrent(cursor, 0, false));
                            } while (cursor.moveToNext());
                        }
                        if (aVar2 != null) {
                            return arrayList;
                        }
                    } finally {
                        aVar2 = this.identityScope;
                        if (aVar2 != null) {
                            aVar2.unlock();
                        }
                    }
                }
            }
            return arrayList;
        }
        window = null;
        z12 = false;
        if (cursor.moveToFirst()) {
            aVar = this.identityScope;
            if (aVar != null) {
                aVar.lock();
                this.identityScope.c(count);
            }
            if (z12) {
                do {
                    arrayList.add(loadCurrent(cursor, 0, false));
                } while (cursor.moveToNext());
                if (aVar2 != null) {
                    return arrayList;
                }
            } else {
                do {
                    arrayList.add(loadCurrent(cursor, 0, false));
                } while (cursor.moveToNext());
                if (aVar2 != null) {
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    public T loadByRowId(long j12) {
        String[] strArr = {Long.toString(j12)};
        kz1.a aVar = this.f65046db;
        mz1.e eVar = this.statements;
        if (eVar.f62587l == null) {
            eVar.f62587l = eVar.d() + "WHERE ROWID=?";
        }
        return loadUniqueAndCloseCursor(aVar.n(eVar.f62587l, strArr));
    }

    public final T loadCurrent(Cursor cursor, int i12, boolean z12) {
        T tF;
        if (this.identityScopeLong != null) {
            if (i12 == 0 || !cursor.isNull(this.pkOrdinal + i12)) {
                long j12 = cursor.getLong(this.pkOrdinal + i12);
                lz1.b<T> bVar = this.identityScopeLong;
                if (z12) {
                    tF = bVar.f(j12);
                } else {
                    Reference<T> referenceA = bVar.f61593a.a(j12);
                    tF = referenceA != null ? referenceA.get() : null;
                }
                if (tF != null) {
                    return tF;
                }
                T entity = readEntity(cursor, i12);
                attachEntity(entity);
                if (z12) {
                    this.identityScopeLong.g(j12, entity);
                    return entity;
                }
                lz1.b<T> bVar2 = this.identityScopeLong;
                bVar2.getClass();
                bVar2.f61593a.b(j12, new WeakReference(entity));
                return entity;
            }
        } else if (this.identityScope != null) {
            K key = readKey(cursor, i12);
            if (i12 == 0 || key != null) {
                lz1.a<K, T> aVar = this.identityScope;
                T tB = z12 ? aVar.get(key) : aVar.b(key);
                if (tB != null) {
                    return tB;
                }
                T entity2 = readEntity(cursor, i12);
                attachEntity(key, entity2, z12);
                return entity2;
            }
        } else if (i12 == 0 || readKey(cursor, i12) != null) {
            T entity3 = readEntity(cursor, i12);
            attachEntity(entity3);
            return entity3;
        }
        return null;
    }

    public final <O> O loadCurrentOther(a<O, ?> aVar, Cursor cursor, int i12) {
        return aVar.loadCurrent(cursor, i12, true);
    }

    public T loadUnique(Cursor cursor) {
        if (!cursor.moveToFirst()) {
            return null;
        }
        if (cursor.isLast()) {
            return loadCurrent(cursor, 0, true);
        }
        throw new DaoException("Expected unique result, but count was " + cursor.getCount());
    }

    public T loadUniqueAndCloseCursor(Cursor cursor) {
        try {
            return loadUnique(cursor);
        } finally {
            cursor.close();
        }
    }

    public g<T> queryBuilder() {
        return new g<>(this);
    }

    public List<T> queryRaw(String str, String... strArr) {
        return loadAllAndCloseCursor(this.f65046db.n(this.statements.d() + str, strArr));
    }

    public f<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public f<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        String str2 = this.statements.d() + str;
        Object[] array = collection.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i12 = 0; i12 < length; i12++) {
            Object obj = array[i12];
            if (obj != null) {
                strArr[i12] = obj.toString();
            } else {
                strArr[i12] = null;
            }
        }
        return (f) new f.a(this, str2, strArr, -1).b();
    }

    public abstract T readEntity(Cursor cursor, int i12);

    public abstract void readEntity(Cursor cursor, T t7, int i12);

    public abstract K readKey(Cursor cursor, int i12);

    public void refresh(T t7) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t7);
        Cursor cursorN = this.f65046db.n(this.statements.e(), new String[]{keyVerified.toString()});
        try {
            if (!cursorN.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t7.getClass() + " with key " + keyVerified);
            }
            if (!cursorN.isLast()) {
                throw new DaoException("Expected unique result, but count was " + cursorN.getCount());
            }
            readEntity(cursorN, t7, 0);
            attachEntity(keyVerified, t7, true);
            cursorN.close();
        } catch (Throwable th2) {
            cursorN.close();
            throw th2;
        }
    }

    public void save(T t7) {
        if (hasKey(t7)) {
            update(t7);
        } else {
            insert(t7);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t7) {
        assertSinglePk();
        kz1.c cVarF = this.statements.f();
        if (this.f65046db.m()) {
            synchronized (cVarF) {
                try {
                    if (this.isStandardSQLite) {
                        updateInsideSynchronized((Object) t7, ((kz1.e) cVarF).f60405a, true);
                    } else {
                        updateInsideSynchronized((Object) t7, cVarF, true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        this.f65046db.a();
        try {
            synchronized (cVarF) {
                updateInsideSynchronized((Object) t7, cVarF, true);
            }
            this.f65046db.e();
            this.f65046db.g();
        } catch (Throwable th3) {
            this.f65046db.g();
            throw th3;
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        kz1.c cVarF = this.statements.f();
        this.f65046db.a();
        try {
            synchronized (cVarF) {
                lz1.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = ((kz1.e) cVarF).f60405a;
                        Iterator<T> it = iterable.iterator();
                        while (it.hasNext()) {
                            updateInsideSynchronized((Object) it.next(), sQLiteStatement, false);
                        }
                    } else {
                        Iterator<T> it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            updateInsideSynchronized((Object) it2.next(), cVarF, false);
                        }
                    }
                    lz1.a<K, T> aVar2 = this.identityScope;
                    if (aVar2 != null) {
                        aVar2.unlock();
                    }
                } catch (Throwable th2) {
                    lz1.a<K, T> aVar3 = this.identityScope;
                    if (aVar3 != null) {
                        aVar3.unlock();
                    }
                    throw th2;
                }
            }
            this.f65046db.e();
            this.f65046db.g();
            e = null;
        } catch (RuntimeException e12) {
            e = e12;
            try {
                this.f65046db.g();
            } catch (RuntimeException unused) {
                throw e;
            }
        } catch (Throwable th3) {
            this.f65046db.g();
            throw th3;
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t7, kz1.c cVar, boolean z12) {
        bindValues(cVar, t7);
        int length = this.config.f62558d.length + 1;
        Object key = getKey(t7);
        if (key instanceof Long) {
            ((kz1.e) cVar).a(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            ((kz1.e) cVar).b(length, key.toString());
        }
        ((kz1.e) cVar).f60405a.execute();
        attachEntity(key, t7, z12);
    }

    public abstract K updateKeyAfterInsert(T t7, long j12);

    public void updateKeyAfterInsertAndAttach(T t7, long j12, boolean z12) {
        if (j12 != -1) {
            attachEntity(updateKeyAfterInsert(t7, j12), t7, z12);
        }
    }

    public a(mz1.a aVar, c cVar) {
        this.config = aVar;
        this.session = cVar;
        kz1.a aVar2 = aVar.f62555a;
        this.f65046db = aVar2;
        this.isStandardSQLite = g0.b(aVar2.k());
        lz1.b<T> bVar = (lz1.a<K, T>) aVar.f62564j;
        this.identityScope = bVar;
        if (bVar instanceof lz1.b) {
            this.identityScopeLong = bVar;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = aVar.f62563i;
        e eVar = aVar.f62561g;
        this.pkOrdinal = eVar != null ? eVar.f65054a : -1;
    }

    public final void attachEntity(K k12, T t7, boolean z12) {
        attachEntity(t7);
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar == null || k12 == null) {
            return;
        }
        if (z12) {
            aVar.put(k12, t7);
        } else {
            aVar.a(k12, t7);
        }
    }

    public void deleteByKeyInTx(K... kArr) {
        deleteInTxInternal(null, Arrays.asList(kArr));
    }

    public void deleteInTx(T... tArr) {
        deleteInTxInternal(Arrays.asList(tArr), null);
    }

    public void insertInTx(T... tArr) {
        insertInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    public void saveInTx(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        int i12 = 0;
        int i13 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i12++;
            } else {
                i13++;
            }
        }
        if (i12 <= 0 || i13 <= 0) {
            if (i13 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i12 > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i12);
        ArrayList arrayList2 = new ArrayList(i13);
        for (T t7 : iterable) {
            if (hasKey(t7)) {
                arrayList.add(t7);
            } else {
                arrayList2.add(t7);
            }
        }
        this.f65046db.a();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.f65046db.e();
        } finally {
            this.f65046db.g();
        }
    }

    public void insertInTx(Iterable<T> iterable, boolean z12) {
        executeInsertInTx(this.statements.c(), iterable, z12);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t7, SQLiteStatement sQLiteStatement, boolean z12) {
        bindValues(sQLiteStatement, t7);
        int length = this.config.f62558d.length + 1;
        Object key = getKey(t7);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t7, z12);
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }
}
