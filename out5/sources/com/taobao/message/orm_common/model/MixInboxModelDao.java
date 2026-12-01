package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxModelDao extends a<MixInboxModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "mixinbox";

    public static class Properties {
        public static final e CreateTime;
        public static final e ModifyTime;
        public static final e ServerTime;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e Key = new e(1, String.class, "key", false, "KEY");
        public static final e Data = new e(2, String.class, "data", false, "DATA");

        static {
            Class cls = Long.TYPE;
            CreateTime = new e(3, cls, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(4, cls, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(5, cls, "serverTime", false, "SERVER_TIME");
        }
    }

    public MixInboxModelDao(mz1.a aVar) {
        super(aVar);
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1879602977")) {
            iSurgeon.surgeon$dispatch("-1879602977", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"mixinbox\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"KEY\" TEXT NOT NULL ,\"DATA\" TEXT,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL );");
        aVar.b("CREATE INDEX " + str + "mixinbox_key_idx ON \"mixinbox\" (\"KEY\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_mixinbox ON \"mixinbox\" (\"KEY\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623515502")) {
            iSurgeon.surgeon$dispatch("-1623515502", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"mixinbox\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1233593196")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1233593196", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public MixInboxModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(MixInboxModel mixInboxModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358730312")) {
            return (Long) iSurgeon.surgeon$dispatch("1358730312", new Object[]{this, mixInboxModel});
        }
        if (mixInboxModel != null) {
            return mixInboxModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(MixInboxModel mixInboxModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500545939")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-500545939", new Object[]{this, mixInboxModel})).booleanValue();
        }
        return mixInboxModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089108672")) {
            return (Long) iSurgeon.surgeon$dispatch("2089108672", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(MixInboxModel mixInboxModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1612435348")) {
            return (Long) iSurgeon.surgeon$dispatch("1612435348", new Object[]{this, mixInboxModel, Long.valueOf(j)});
        }
        mixInboxModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, MixInboxModel mixInboxModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445520919")) {
            iSurgeon.surgeon$dispatch("445520919", new Object[]{this, cVar, mixInboxModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = mixInboxModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, mixInboxModel.getKey());
        String data = mixInboxModel.getData();
        if (data != null) {
            eVar.b(3, data);
        }
        eVar.a(4, mixInboxModel.getCreateTime());
        eVar.a(5, mixInboxModel.getModifyTime());
        eVar.a(6, mixInboxModel.getServerTime());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public MixInboxModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313621879")) {
            return (MixInboxModel) iSurgeon.surgeon$dispatch("1313621879", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        int i2 = 2 + i;
        return new MixInboxModel(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)), cursor.getString(1 + i), cursor.isNull(i2) ? null : cursor.getString(i2), cursor.getLong(3 + i), cursor.getLong(i + 4), cursor.getLong(i + 5));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, MixInboxModel mixInboxModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-194017729")) {
            iSurgeon.surgeon$dispatch("-194017729", new Object[]{this, cursor, mixInboxModel, Integer.valueOf(i)});
            return;
        }
        mixInboxModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        mixInboxModel.setKey(cursor.getString(1 + i));
        int i2 = 2 + i;
        mixInboxModel.setData(cursor.isNull(i2) ? null : cursor.getString(i2));
        mixInboxModel.setCreateTime(cursor.getLong(3 + i));
        mixInboxModel.setModifyTime(cursor.getLong(4 + i));
        mixInboxModel.setServerTime(cursor.getLong(i + 5));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, MixInboxModel mixInboxModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "241286536")) {
            iSurgeon.surgeon$dispatch("241286536", new Object[]{this, sQLiteStatement, mixInboxModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = mixInboxModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, mixInboxModel.getKey());
        String data = mixInboxModel.getData();
        if (data != null) {
            sQLiteStatement.bindString(3, data);
        }
        sQLiteStatement.bindLong(4, mixInboxModel.getCreateTime());
        sQLiteStatement.bindLong(5, mixInboxModel.getModifyTime());
        sQLiteStatement.bindLong(6, mixInboxModel.getServerTime());
    }
}
