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
    protected final kz1.a db;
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
    private void deleteByKeyInsideSynchronized(K k, kz1.c cVar) {
        if (k instanceof Long) {
            ((kz1.e) cVar).a(1, ((Long) k).longValue());
        } else {
            if (k == 0) {
                throw new DaoException("Cannot delete entity, key is null");
            }
            ((kz1.e) cVar).b(1, k.toString());
        }
        ((kz1.e) cVar).a.execute();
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
        this.db.a();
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
                            for (K k : iterable2) {
                                deleteByKeyInsideSynchronized(k, cVarA);
                                if (arrayList != null) {
                                    arrayList.add(k);
                                }
                            }
                        }
                        aVar = this.identityScope;
                        if (aVar != null) {
                            aVar.unlock();
                        }
                    } catch (Throwable th) {
                        lz1.a<K, T> aVar4 = this.identityScope;
                        if (aVar4 != null) {
                            aVar4.unlock();
                        }
                        throw th;
                    }
                } else {
                    if (iterable2 != null) {
                        while (r4.hasNext()) {
                            deleteByKeyInsideSynchronized(k, cVarA);
                            if (arrayList != null) {
                                arrayList.add(k);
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
            this.db.e();
            if (arrayList != null && (aVar2 = this.identityScope) != null) {
                aVar2.e(arrayList);
            }
            this.db.g();
        } catch (Throwable th2) {
            this.db.g();
            throw th2;
        }
    }

    private long executeInsert(T t, kz1.c cVar, boolean z) {
        long jInsertInsideTx;
        if (this.db.m()) {
            jInsertInsideTx = insertInsideTx(t, cVar);
        } else {
            this.db.a();
            try {
                jInsertInsideTx = insertInsideTx(t, cVar);
                this.db.e();
                this.db.g();
            } catch (Throwable th) {
                this.db.g();
                throw th;
            }
        }
        if (z) {
            updateKeyAfterInsertAndAttach(t, jInsertInsideTx, true);
        }
        return jInsertInsideTx;
    }

    private void executeInsertInTx(kz1.c cVar, Iterable<T> iterable, boolean z) {
        this.db.a();
        try {
            synchronized (cVar) {
                try {
                    lz1.a<K, T> aVar = this.identityScope;
                    if (aVar != null) {
                        aVar.lock();
                    }
                    try {
                        if (this.isStandardSQLite) {
                            SQLiteStatement sQLiteStatement = ((kz1.e) cVar).a;
                            for (T t : iterable) {
                                bindValues(sQLiteStatement, t);
                                if (z) {
                                    updateKeyAfterInsertAndAttach(t, sQLiteStatement.executeInsert(), false);
                                } else {
                                    sQLiteStatement.execute();
                                }
                            }
                        } else {
                            for (T t2 : iterable) {
                                bindValues(cVar, t2);
                                if (z) {
                                    updateKeyAfterInsertAndAttach(t2, ((kz1.e) cVar).a.executeInsert(), false);
                                } else {
                                    ((kz1.e) cVar).a.execute();
                                }
                            }
                        }
                        lz1.a<K, T> aVar2 = this.identityScope;
                        if (aVar2 != null) {
                            aVar2.unlock();
                        }
                    } catch (Throwable th) {
                        lz1.a<K, T> aVar3 = this.identityScope;
                        if (aVar3 != null) {
                            aVar3.unlock();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.db.e();
            this.db.g();
        } catch (Throwable th3) {
            this.db.g();
            throw th3;
        }
    }

    private long insertInsideTx(T t, kz1.c cVar) {
        synchronized (cVar) {
            try {
                if (!this.isStandardSQLite) {
                    bindValues(cVar, t);
                    return ((kz1.e) cVar).a.executeInsert();
                }
                SQLiteStatement sQLiteStatement = ((kz1.e) cVar).a;
                bindValues(sQLiteStatement, t);
                return sQLiteStatement.executeInsert();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void loadAllUnlockOnWindowBounds(Cursor cursor, CursorWindow cursorWindow, List<T> list) {
        int numRows = cursorWindow.getNumRows() + cursorWindow.getStartPosition();
        int i = 0;
        while (true) {
            list.add(loadCurrent(cursor, 0, false));
            if (i + 1 >= numRows) {
                CursorWindow cursorWindowMoveToNextUnlocked = moveToNextUnlocked(cursor);
                if (cursorWindowMoveToNextUnlocked == null) {
                    return;
                }
                numRows = cursorWindowMoveToNextUnlocked.getNumRows() + cursorWindowMoveToNextUnlocked.getStartPosition();
            } else if (!cursor.moveToNext()) {
                return;
            }
            i += 2;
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
        if (this.config.e.length == 1) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" (");
        throw new DaoException(a0.b(sb, this.config.b, ") does not have a single-column primary key"));
    }

    public void attachEntity(T t) {
    }

    public abstract void bindValues(SQLiteStatement sQLiteStatement, T t);

    public abstract void bindValues(kz1.c cVar, T t);

    public long count() {
        mz1.e eVar = this.statements;
        if (eVar.i == null) {
            int i = mz1.d.a;
            eVar.i = eVar.a.j(z0.b(new StringBuilder("SELECT COUNT(*) FROM \""), eVar.b, '\"'));
        }
        return ((kz1.e) eVar.i).a.simpleQueryForLong();
    }

    public void delete(T t) {
        assertSinglePk();
        deleteByKey(getKeyVerified(t));
    }

    public void deleteAll() {
        o.a(new StringBuilder("DELETE FROM '"), this.config.b, "'", this.db);
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public void deleteByKey(K k) {
        assertSinglePk();
        kz1.c cVarA = this.statements.a();
        if (this.db.m()) {
            synchronized (cVarA) {
                deleteByKeyInsideSynchronized(k, cVarA);
            }
        } else {
            this.db.a();
            try {
                synchronized (cVarA) {
                    deleteByKeyInsideSynchronized(k, cVarA);
                }
                this.db.e();
                this.db.g();
            } catch (Throwable th) {
                this.db.g();
                throw th;
            }
        }
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.remove(k);
        }
    }

    public void deleteByKeyInTx(Iterable<K> iterable) {
        deleteInTxInternal(null, iterable);
    }

    public void deleteInTx(Iterable<T> iterable) {
        deleteInTxInternal(iterable, null);
    }

    public boolean detach(T t) {
        if (this.identityScope == null) {
            return false;
        }
        return this.identityScope.d(getKeyVerified(t), t);
    }

    public void detachAll() {
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public String[] getAllColumns() {
        return this.config.d;
    }

    public kz1.a getDatabase() {
        return this.db;
    }

    public abstract K getKey(T t);

    public K getKeyVerified(T t) {
        K key = getKey(t);
        if (key != null) {
            return key;
        }
        if (t == null) {
            throw new NullPointerException("Entity may not be null");
        }
        throw new DaoException("Entity has no key");
    }

    public String[] getNonPkColumns() {
        return this.config.f;
    }

    public String[] getPkColumns() {
        return this.config.e;
    }

    public e getPkProperty() {
        return this.config.g;
    }

    public e[] getProperties() {
        return this.config.c;
    }

    public c getSession() {
        return this.session;
    }

    public mz1.e getStatements() {
        return this.config.i;
    }

    public String getTablename() {
        return this.config.b;
    }

    public abstract boolean hasKey(T t);

    public long insert(T t) {
        return executeInsert(t, this.statements.c(), true);
    }

    public void insertInTx(Iterable<T> iterable) {
        insertInTx(iterable, isEntityUpdateable());
    }

    public long insertOrReplace(T t) {
        return executeInsert(t, this.statements.b(), true);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.b(), iterable, z);
    }

    public long insertWithoutSettingPk(T t) {
        return executeInsert(t, this.statements.b(), false);
    }

    public abstract boolean isEntityUpdateable();

    public T load(K k) {
        T t;
        assertSinglePk();
        if (k == null) {
            return null;
        }
        lz1.a<K, T> aVar = this.identityScope;
        return (aVar == null || (t = aVar.get(k)) == null) ? loadUniqueAndCloseCursor(this.db.n(this.statements.e(), new String[]{k.toString()})) : t;
    }

    public List<T> loadAll() {
        return loadAllAndCloseCursor(this.db.n(this.statements.d(), null));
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
        boolean z;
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
                    z = true;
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
                if (!z || window == null) {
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
        z = false;
        if (cursor.moveToFirst()) {
            aVar = this.identityScope;
            if (aVar != null) {
                aVar.lock();
                this.identityScope.c(count);
            }
            if (z) {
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

    public T loadByRowId(long j) {
        String[] strArr = {Long.toString(j)};
        kz1.a aVar = this.db;
        mz1.e eVar = this.statements;
        if (eVar.l == null) {
            eVar.l = eVar.d() + "WHERE ROWID=?";
        }
        return loadUniqueAndCloseCursor(aVar.n(eVar.l, strArr));
    }

    public final T loadCurrent(Cursor cursor, int i, boolean z) {
        T tF;
        if (this.identityScopeLong != null) {
            if (i == 0 || !cursor.isNull(this.pkOrdinal + i)) {
                long j = cursor.getLong(this.pkOrdinal + i);
                lz1.b<T> bVar = this.identityScopeLong;
                if (z) {
                    tF = bVar.f(j);
                } else {
                    Reference<T> referenceA = bVar.a.a(j);
                    tF = referenceA != null ? referenceA.get() : null;
                }
                if (tF != null) {
                    return tF;
                }
                T entity = readEntity(cursor, i);
                attachEntity(entity);
                if (z) {
                    this.identityScopeLong.g(j, entity);
                    return entity;
                }
                lz1.b<T> bVar2 = this.identityScopeLong;
                bVar2.getClass();
                bVar2.a.b(j, new WeakReference(entity));
                return entity;
            }
        } else if (this.identityScope != null) {
            K key = readKey(cursor, i);
            if (i == 0 || key != null) {
                lz1.a<K, T> aVar = this.identityScope;
                T tB = z ? aVar.get(key) : aVar.b(key);
                if (tB != null) {
                    return tB;
                }
                T entity2 = readEntity(cursor, i);
                attachEntity(key, entity2, z);
                return entity2;
            }
        } else if (i == 0 || readKey(cursor, i) != null) {
            T entity3 = readEntity(cursor, i);
            attachEntity(entity3);
            return entity3;
        }
        return null;
    }

    public final <O> O loadCurrentOther(a<O, ?> aVar, Cursor cursor, int i) {
        return aVar.loadCurrent(cursor, i, true);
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
        return loadAllAndCloseCursor(this.db.n(this.statements.d() + str, strArr));
    }

    public f<T> queryRawCreate(String str, Object... objArr) {
        return queryRawCreateListArgs(str, Arrays.asList(objArr));
    }

    public f<T> queryRawCreateListArgs(String str, Collection<Object> collection) {
        String str2 = this.statements.d() + str;
        Object[] array = collection.toArray();
        int length = array.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            if (obj != null) {
                strArr[i] = obj.toString();
            } else {
                strArr[i] = null;
            }
        }
        return (f) new f.a(this, str2, strArr, -1).b();
    }

    public abstract T readEntity(Cursor cursor, int i);

    public abstract void readEntity(Cursor cursor, T t, int i);

    public abstract K readKey(Cursor cursor, int i);

    public void refresh(T t) {
        assertSinglePk();
        K keyVerified = getKeyVerified(t);
        Cursor cursorN = this.db.n(this.statements.e(), new String[]{keyVerified.toString()});
        try {
            if (!cursorN.moveToFirst()) {
                throw new DaoException("Entity does not exist in the database anymore: " + t.getClass() + " with key " + keyVerified);
            }
            if (!cursorN.isLast()) {
                throw new DaoException("Expected unique result, but count was " + cursorN.getCount());
            }
            readEntity(cursorN, t, 0);
            attachEntity(keyVerified, t, true);
            cursorN.close();
        } catch (Throwable th) {
            cursorN.close();
            throw th;
        }
    }

    public void save(T t) {
        if (hasKey(t)) {
            update(t);
        } else {
            insert(t);
        }
    }

    public void saveInTx(T... tArr) {
        saveInTx(Arrays.asList(tArr));
    }

    public void update(T t) {
        assertSinglePk();
        kz1.c cVarF = this.statements.f();
        if (this.db.m()) {
            synchronized (cVarF) {
                try {
                    if (this.isStandardSQLite) {
                        updateInsideSynchronized((Object) t, ((kz1.e) cVarF).a, true);
                    } else {
                        updateInsideSynchronized((Object) t, cVarF, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        this.db.a();
        try {
            synchronized (cVarF) {
                updateInsideSynchronized((Object) t, cVarF, true);
            }
            this.db.e();
            this.db.g();
        } catch (Throwable th2) {
            this.db.g();
            throw th2;
        }
    }

    public void updateInTx(Iterable<T> iterable) {
        kz1.c cVarF = this.statements.f();
        this.db.a();
        try {
            synchronized (cVarF) {
                lz1.a<K, T> aVar = this.identityScope;
                if (aVar != null) {
                    aVar.lock();
                }
                try {
                    if (this.isStandardSQLite) {
                        SQLiteStatement sQLiteStatement = ((kz1.e) cVarF).a;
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
                } catch (Throwable th) {
                    lz1.a<K, T> aVar3 = this.identityScope;
                    if (aVar3 != null) {
                        aVar3.unlock();
                    }
                    throw th;
                }
            }
            this.db.e();
            this.db.g();
            e = null;
        } catch (RuntimeException e) {
            e = e;
            try {
                this.db.g();
            } catch (RuntimeException unused) {
                throw e;
            }
        } catch (Throwable th2) {
            this.db.g();
            throw th2;
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t, kz1.c cVar, boolean z) {
        bindValues(cVar, t);
        int length = this.config.d.length + 1;
        Object key = getKey(t);
        if (key instanceof Long) {
            ((kz1.e) cVar).a(length, ((Long) key).longValue());
        } else {
            if (key == null) {
                throw new DaoException("Cannot update entity without key - was it inserted before?");
            }
            ((kz1.e) cVar).b(length, key.toString());
        }
        ((kz1.e) cVar).a.execute();
        attachEntity(key, t, z);
    }

    public abstract K updateKeyAfterInsert(T t, long j);

    public void updateKeyAfterInsertAndAttach(T t, long j, boolean z) {
        if (j != -1) {
            attachEntity(updateKeyAfterInsert(t, j), t, z);
        }
    }

    public a(mz1.a aVar, c cVar) {
        this.config = aVar;
        this.session = cVar;
        kz1.a aVar2 = aVar.a;
        this.db = aVar2;
        this.isStandardSQLite = g0.b(aVar2.k());
        lz1.b<T> bVar = (lz1.a<K, T>) aVar.j;
        this.identityScope = bVar;
        if (bVar instanceof lz1.b) {
            this.identityScopeLong = bVar;
        } else {
            this.identityScopeLong = null;
        }
        this.statements = aVar.i;
        e eVar = aVar.g;
        this.pkOrdinal = eVar != null ? eVar.a : -1;
    }

    public final void attachEntity(K k, T t, boolean z) {
        attachEntity(t);
        lz1.a<K, T> aVar = this.identityScope;
        if (aVar == null || k == null) {
            return;
        }
        if (z) {
            aVar.put(k, t);
        } else {
            aVar.a(k, t);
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
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (hasKey(it.next())) {
                i++;
            } else {
                i2++;
            }
        }
        if (i <= 0 || i2 <= 0) {
            if (i2 > 0) {
                insertInTx(iterable);
                return;
            } else {
                if (i > 0) {
                    updateInTx(iterable);
                    return;
                }
                return;
            }
        }
        ArrayList arrayList = new ArrayList(i);
        ArrayList arrayList2 = new ArrayList(i2);
        for (T t : iterable) {
            if (hasKey(t)) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        this.db.a();
        try {
            updateInTx(arrayList);
            insertInTx(arrayList2);
            this.db.e();
        } finally {
            this.db.g();
        }
    }

    public void insertInTx(Iterable<T> iterable, boolean z) {
        executeInsertInTx(this.statements.c(), iterable, z);
    }

    public void insertOrReplaceInTx(Iterable<T> iterable) {
        insertOrReplaceInTx(iterable, isEntityUpdateable());
    }

    public void insertOrReplaceInTx(T... tArr) {
        insertOrReplaceInTx(Arrays.asList(tArr), isEntityUpdateable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void updateInsideSynchronized(T t, SQLiteStatement sQLiteStatement, boolean z) {
        bindValues(sQLiteStatement, t);
        int length = this.config.d.length + 1;
        Object key = getKey(t);
        if (key instanceof Long) {
            sQLiteStatement.bindLong(length, ((Long) key).longValue());
        } else if (key != null) {
            sQLiteStatement.bindString(length, key.toString());
        } else {
            throw new DaoException("Cannot update entity without key - was it inserted before?");
        }
        sQLiteStatement.execute();
        attachEntity(key, t, z);
    }

    public void updateInTx(T... tArr) {
        updateInTx(Arrays.asList(tArr));
    }
}
