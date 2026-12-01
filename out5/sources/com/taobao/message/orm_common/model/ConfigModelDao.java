package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.ConfigModelKey;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ConfigModelDao extends a<ConfigModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "mconfig";

    public static class Properties {
        public static final e CacheTime;
        public static final e Content;
        public static final e Country;
        public static final e UpdateVersion;
        public static final e Version;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e SettingType = new e(1, String.class, ConfigModelKey.SETTING_TYPE, false, "SETTING_TYPE");
        public static final e Type = new e(2, String.class, "type", false, "TYPE");
        public static final e SubType = new e(3, String.class, "subType", false, "SUB_TYPE");

        static {
            Class cls = Integer.TYPE;
            Version = new e(4, cls, "version", false, "VERSION");
            UpdateVersion = new e(5, cls, ConfigModelKey.UPDATEVERSION, false, "UPDATE_VERSION");
            Content = new e(6, String.class, "content", false, "CONTENT");
            CacheTime = new e(7, Long.TYPE, ConfigModelKey.CACHETIME, false, "CACHE_TIME");
            Country = new e(8, String.class, ConfigModelKey.COUNTRY, false, "COUNTRY");
        }
    }

    public ConfigModelDao(mz1.a aVar) {
        super(aVar);
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518889769")) {
            iSurgeon.surgeon$dispatch("-1518889769", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"mconfig\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"SETTING_TYPE\" TEXT NOT NULL ,\"TYPE\" TEXT NOT NULL ,\"SUB_TYPE\" TEXT NOT NULL ,\"VERSION\" INTEGER NOT NULL ,\"UPDATE_VERSION\" INTEGER NOT NULL ,\"CONTENT\" TEXT,\"CACHE_TIME\" INTEGER NOT NULL ,\"COUNTRY\" TEXT);");
        aVar.b("CREATE INDEX " + str + "config_type_idx ON \"mconfig\" (\"TYPE\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_mconfig ON \"mconfig\" (\"SETTING_TYPE\" ASC,\"VERSION\" ASC,\"UPDATE_VERSION\" ASC,\"SUB_TYPE\" ASC,\"TYPE\" ASC,\"COUNTRY\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967273846")) {
            iSurgeon.surgeon$dispatch("-1967273846", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"mconfig\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-64775052")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-64775052", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public ConfigModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-88745064")) {
            return (Long) iSurgeon.surgeon$dispatch("-88745064", new Object[]{this, configModel});
        }
        if (configModel != null) {
            return configModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1673762787")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1673762787", new Object[]{this, configModel})).booleanValue();
        }
        return configModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678655432")) {
            return (Long) iSurgeon.surgeon$dispatch("1678655432", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(ConfigModel configModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953339332")) {
            return (Long) iSurgeon.surgeon$dispatch("953339332", new Object[]{this, configModel, Long.valueOf(j)});
        }
        configModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115242681")) {
            iSurgeon.surgeon$dispatch("-115242681", new Object[]{this, cVar, configModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = configModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, configModel.getSettingType());
        eVar.b(3, configModel.getType());
        eVar.b(4, configModel.getSubType());
        eVar.a(5, configModel.getVersion());
        eVar.a(6, configModel.getUpdateVersion());
        String content = configModel.getContent();
        if (content != null) {
            eVar.b(7, content);
        }
        eVar.a(8, configModel.getCacheTime());
        String country = configModel.getCountry();
        if (country != null) {
            eVar.b(9, country);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public ConfigModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "435723511")) {
            return (ConfigModel) iSurgeon.surgeon$dispatch("435723511", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        int i2 = i + 6;
        int i3 = i + 8;
        return new ConfigModel(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)), cursor.getString(i + 1), cursor.getString(i + 2), cursor.getString(i + 3), cursor.getInt(i + 4), cursor.getInt(i + 5), cursor.isNull(i2) ? null : cursor.getString(i2), cursor.getLong(i + 7), cursor.isNull(i3) ? null : cursor.getString(i3));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, ConfigModel configModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290776897")) {
            iSurgeon.surgeon$dispatch("-1290776897", new Object[]{this, cursor, configModel, Integer.valueOf(i)});
            return;
        }
        configModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        configModel.setSettingType(cursor.getString(1 + i));
        configModel.setType(cursor.getString(2 + i));
        configModel.setSubType(cursor.getString(3 + i));
        configModel.setVersion(cursor.getInt(4 + i));
        configModel.setUpdateVersion(cursor.getInt(i + 5));
        int i2 = i + 6;
        configModel.setContent(cursor.isNull(i2) ? null : cursor.getString(i2));
        configModel.setCacheTime(cursor.getLong(i + 7));
        int i3 = i + 8;
        configModel.setCountry(cursor.isNull(i3) ? null : cursor.getString(i3));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, ConfigModel configModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-541321720")) {
            iSurgeon.surgeon$dispatch("-541321720", new Object[]{this, sQLiteStatement, configModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = configModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, configModel.getSettingType());
        sQLiteStatement.bindString(3, configModel.getType());
        sQLiteStatement.bindString(4, configModel.getSubType());
        sQLiteStatement.bindLong(5, configModel.getVersion());
        sQLiteStatement.bindLong(6, configModel.getUpdateVersion());
        String content = configModel.getContent();
        if (content != null) {
            sQLiteStatement.bindString(7, content);
        }
        sQLiteStatement.bindLong(8, configModel.getCacheTime());
        String country = configModel.getCountry();
        if (country != null) {
            sQLiteStatement.bindString(9, country);
        }
    }
}
