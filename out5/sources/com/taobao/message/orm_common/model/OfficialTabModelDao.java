package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.message.orm_common.convert.MapConvert;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OfficialTabModelDao extends a<OfficialTabModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "official_tab";
    private final MapConvert extConverter;

    public static class Properties {
        public static final e AccountType;
        public static final e DbCodeId;
        public static final e Ext;
        public static final e Icon;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e Name;
        public static final e Namespace;
        public static final e Order;
        public static final e ParentSessionId;
        public static final e PublicAccountId;
        public static final e SessionId;
        public static final e SessionType;
        public static final e Status;
        public static final e SubscribeBindPush;
        public static final e SubscribeLevel;

        static {
            Class cls = Integer.TYPE;
            Namespace = new e(1, cls, OfficialTabModelKey.NAMESPACE, false, "NAMESPACE");
            SessionId = new e(2, String.class, "sessionId", false, "SESSION_ID");
            SessionType = new e(3, cls, OfficialTabModelKey.SESSION_TYPE, false, "SESSION_TYPE");
            ParentSessionId = new e(4, String.class, "parentSessionId", false, "PARENT_SESSION_ID");
            DbCodeId = new e(5, String.class, "dbCodeId", false, "DB_CODE_ID");
            Name = new e(6, String.class, OfficialTabModelKey.NAME, false, "NAME");
            Icon = new e(7, String.class, OfficialTabModelKey.ICON, false, "ICON");
            PublicAccountId = new e(8, String.class, OfficialTabModelKey.PUBLIC_ACCOUNT_ID, false, "PUBLIC_ACCOUNT_ID");
            AccountType = new e(9, cls, "accountType", false, "ACCOUNT_TYPE");
            SubscribeLevel = new e(10, String.class, OfficialTabModelKey.SUBSCRIBE_LEVEL, false, "SUBSCRIBE_LEVEL");
            SubscribeBindPush = new e(11, cls, OfficialTabModelKey.SUBSCRIBE_BIND_PUSH, false, "SUBSCRIBE_BIND_PUSH");
            Ext = new e(12, String.class, "ext", false, SecureSignatureDefine.SG_KEY_SIGN_EXT);
            Order = new e(13, cls, "order", false, "ORDER");
            Status = new e(14, cls, "status", false, "STATUS");
        }
    }

    public OfficialTabModelDao(mz1.a aVar) {
        super(aVar);
        this.extConverter = new MapConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689432685")) {
            iSurgeon.surgeon$dispatch("1689432685", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"official_tab\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"NAMESPACE\" INTEGER NOT NULL ,\"SESSION_ID\" TEXT NOT NULL ,\"SESSION_TYPE\" INTEGER NOT NULL ,\"PARENT_SESSION_ID\" TEXT,\"DB_CODE_ID\" TEXT NOT NULL ,\"NAME\" TEXT,\"ICON\" TEXT,\"PUBLIC_ACCOUNT_ID\" TEXT,\"ACCOUNT_TYPE\" INTEGER NOT NULL ,\"SUBSCRIBE_LEVEL\" TEXT,\"SUBSCRIBE_BIND_PUSH\" INTEGER NOT NULL ,\"EXT\" TEXT,\"ORDER\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL );");
        aVar.b("CREATE INDEX " + str + "official_tab_db_code_idx ON \"official_tab\" (\"DB_CODE_ID\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_official_tab ON \"official_tab\" (\"DB_CODE_ID\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-533769312")) {
            iSurgeon.surgeon$dispatch("-533769312", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"official_tab\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-464322274")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-464322274", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(OfficialTabModel officialTabModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814953922")) {
            return (Long) iSurgeon.surgeon$dispatch("-1814953922", new Object[]{this, officialTabModel});
        }
        if (officialTabModel != null) {
            return officialTabModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(OfficialTabModel officialTabModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1550176575")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1550176575", new Object[]{this, officialTabModel})).booleanValue();
        }
        return officialTabModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523526414")) {
            return (Long) iSurgeon.surgeon$dispatch("-523526414", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(OfficialTabModel officialTabModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052741106")) {
            return (Long) iSurgeon.surgeon$dispatch("1052741106", new Object[]{this, officialTabModel, Long.valueOf(j)});
        }
        officialTabModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public OfficialTabModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.extConverter = new MapConvert();
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, OfficialTabModel officialTabModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "616937165")) {
            iSurgeon.surgeon$dispatch("616937165", new Object[]{this, cVar, officialTabModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = officialTabModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.a(2, officialTabModel.getNamespace());
        eVar.b(3, officialTabModel.getSessionId());
        eVar.a(4, officialTabModel.getSessionType());
        String parentSessionId = officialTabModel.getParentSessionId();
        if (parentSessionId != null) {
            eVar.b(5, parentSessionId);
        }
        eVar.b(6, officialTabModel.getDbCodeId());
        String name = officialTabModel.getName();
        if (name != null) {
            eVar.b(7, name);
        }
        String icon = officialTabModel.getIcon();
        if (icon != null) {
            eVar.b(8, icon);
        }
        String publicAccountId = officialTabModel.getPublicAccountId();
        if (publicAccountId != null) {
            eVar.b(9, publicAccountId);
        }
        eVar.a(10, officialTabModel.getAccountType());
        String subscribeLevel = officialTabModel.getSubscribeLevel();
        if (subscribeLevel != null) {
            eVar.b(11, subscribeLevel);
        }
        eVar.a(12, officialTabModel.getSubscribeBindPush());
        Map<String, String> ext = officialTabModel.getExt();
        if (ext != null) {
            eVar.b(13, this.extConverter.convertToDatabaseValue(ext));
        }
        eVar.a(14, officialTabModel.getOrder());
        eVar.a(15, officialTabModel.getStatus());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public OfficialTabModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1507393679")) {
            return (OfficialTabModel) iSurgeon.surgeon$dispatch("1507393679", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        int i2 = i + 4;
        int i3 = i + 6;
        int i4 = i + 7;
        int i5 = i + 8;
        int i6 = i + 10;
        int i7 = i + 12;
        return new OfficialTabModel(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)), cursor.getInt(i + 1), cursor.getString(i + 2), cursor.getInt(i + 3), cursor.isNull(i2) ? null : cursor.getString(i2), cursor.getString(i + 5), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5), cursor.getInt(i + 9), cursor.isNull(i6) ? null : cursor.getString(i6), cursor.getInt(i + 11), cursor.isNull(i7) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i7)), cursor.getInt(i + 13), cursor.getInt(i + 14));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, OfficialTabModel officialTabModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1112185049")) {
            iSurgeon.surgeon$dispatch("-1112185049", new Object[]{this, cursor, officialTabModel, Integer.valueOf(i)});
            return;
        }
        officialTabModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        officialTabModel.setNamespace(cursor.getInt(1 + i));
        officialTabModel.setSessionId(cursor.getString(2 + i));
        officialTabModel.setSessionType(cursor.getInt(3 + i));
        int i2 = 4 + i;
        officialTabModel.setParentSessionId(cursor.isNull(i2) ? null : cursor.getString(i2));
        officialTabModel.setDbCodeId(cursor.getString(i + 5));
        int i3 = i + 6;
        officialTabModel.setName(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 7;
        officialTabModel.setIcon(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 8;
        officialTabModel.setPublicAccountId(cursor.isNull(i5) ? null : cursor.getString(i5));
        officialTabModel.setAccountType(cursor.getInt(i + 9));
        int i6 = i + 10;
        officialTabModel.setSubscribeLevel(cursor.isNull(i6) ? null : cursor.getString(i6));
        officialTabModel.setSubscribeBindPush(cursor.getInt(i + 11));
        int i7 = i + 12;
        officialTabModel.setExt(cursor.isNull(i7) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i7)));
        officialTabModel.setOrder(cursor.getInt(i + 13));
        officialTabModel.setStatus(cursor.getInt(i + 14));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, OfficialTabModel officialTabModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1689771160")) {
            iSurgeon.surgeon$dispatch("1689771160", new Object[]{this, sQLiteStatement, officialTabModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = officialTabModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindLong(2, officialTabModel.getNamespace());
        sQLiteStatement.bindString(3, officialTabModel.getSessionId());
        sQLiteStatement.bindLong(4, officialTabModel.getSessionType());
        String parentSessionId = officialTabModel.getParentSessionId();
        if (parentSessionId != null) {
            sQLiteStatement.bindString(5, parentSessionId);
        }
        sQLiteStatement.bindString(6, officialTabModel.getDbCodeId());
        String name = officialTabModel.getName();
        if (name != null) {
            sQLiteStatement.bindString(7, name);
        }
        String icon = officialTabModel.getIcon();
        if (icon != null) {
            sQLiteStatement.bindString(8, icon);
        }
        String publicAccountId = officialTabModel.getPublicAccountId();
        if (publicAccountId != null) {
            sQLiteStatement.bindString(9, publicAccountId);
        }
        sQLiteStatement.bindLong(10, officialTabModel.getAccountType());
        String subscribeLevel = officialTabModel.getSubscribeLevel();
        if (subscribeLevel != null) {
            sQLiteStatement.bindString(11, subscribeLevel);
        }
        sQLiteStatement.bindLong(12, officialTabModel.getSubscribeBindPush());
        Map<String, String> ext = officialTabModel.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(13, this.extConverter.convertToDatabaseValue(ext));
        }
        sQLiteStatement.bindLong(14, officialTabModel.getOrder());
        sQLiteStatement.bindLong(15, officialTabModel.getStatus());
    }
}
