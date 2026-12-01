package org.greenrobot.greendao;

import androidx.p004lifecycle.r0;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import nz1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class c {

    /* JADX INFO: renamed from: db, reason: collision with root package name */
    private final kz1.a f65052db;
    private final Map<Class<?>, a<?, ?>> entityToDao = new HashMap();

    public c(kz1.a aVar) {
        this.f65052db = aVar;
    }

    public <V> V callInTx(Callable<V> callable) throws Exception {
        this.f65052db.a();
        try {
            V vCall = callable.call();
            this.f65052db.e();
            return vCall;
        } finally {
            this.f65052db.g();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.f65052db.a();
        try {
            try {
                V vCall = callable.call();
                this.f65052db.e();
                this.f65052db.g();
                return vCall;
            } catch (Exception e12) {
                throw new DaoException("Callable failed", e12);
            }
        } catch (Throwable th2) {
            this.f65052db.g();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t7) {
        getDao(t7.getClass()).delete(t7);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    public Collection<a<?, ?>> getAllDaos() {
        return Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public a<?, ?> getDao(Class<? extends Object> cls) {
        a<?, ?> aVar = this.entityToDao.get(cls);
        if (aVar != null) {
            return aVar;
        }
        throw new DaoException(r0.a(cls, "No DAO registered for "));
    }

    public kz1.a getDatabase() {
        return this.f65052db;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t7) {
        return getDao(t7.getClass()).insert(t7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t7) {
        return getDao(t7.getClass()).insertOrReplace(t7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T, K> T load(Class<T> cls, K k12) {
        return (T) getDao(cls).load(k12);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return (List<T>) getDao(cls).loadAll();
    }

    public <T> g<T> queryBuilder(Class<T> cls) {
        return (g<T>) getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return (List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t7) {
        getDao(t7.getClass()).refresh(t7);
    }

    public <T> void registerDao(Class<T> cls, a<T, ?> aVar) {
        this.entityToDao.put(cls, aVar);
    }

    public void runInTx(Runnable runnable) {
        this.f65052db.a();
        try {
            runnable.run();
            this.f65052db.e();
        } finally {
            this.f65052db.g();
        }
    }

    public org.greenrobot.greendao.async.b startAsyncSession() {
        org.greenrobot.greendao.async.b bVar = new org.greenrobot.greendao.async.b();
        new org.greenrobot.greendao.async.a();
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t7) {
        getDao(t7.getClass()).update(t7);
    }
}
