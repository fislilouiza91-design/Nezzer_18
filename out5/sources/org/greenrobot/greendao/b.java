package org.greenrobot.greendao;

import java.util.HashMap;
import java.util.Map;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class b {
    protected final Map<Class<? extends a<?, ?>>, mz1.a> daoConfigMap = new HashMap();
    protected final kz1.a db;
    protected final int schemaVersion;

    public b(kz1.a aVar, int i) {
        this.db = aVar;
        this.schemaVersion = i;
    }

    public kz1.a getDatabase() {
        return this.db;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public abstract c newSession();

    public abstract c newSession(IdentityScopeType identityScopeType);

    public void registerDaoClass(Class<? extends a<?, ?>> cls) {
        this.daoConfigMap.put(cls, new mz1.a(this.db, cls));
    }
}
