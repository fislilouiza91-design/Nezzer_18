package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.AccountModelKey;
import com.taobao.message.orm_common.convert.MapConvert;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountModelDao extends a<AccountModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "account";
    private final MapConvert extConverter;

    public static class Properties {
        public static final e AccountType;
        public static final e CreateTime;
        public static final e Data;
        public static final e Ext;
        public static final e ModifyTime;
        public static final e ServerTime;
        public static final e SubType;
        public static final e Type;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e AccountId = new e(1, String.class, AccountModelKey.ACCOUNT_ID, false, "ACCOUNT_ID");

        static {
            Class cls = Integer.TYPE;
            AccountType = new e(2, cls, "accountType", false, "ACCOUNT_TYPE");
            Type = new e(3, cls, "type", false, "TYPE");
            SubType = new e(4, cls, "subType", false, "SUB_TYPE");
            Data = new e(5, String.class, "data", false, "DATA");
            Ext = new e(6, String.class, "ext", false, SecureSignatureDefine.SG_KEY_SIGN_EXT);
            Class cls2 = Long.TYPE;
            CreateTime = new e(7, cls2, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(8, cls2, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(9, cls2, "serverTime", false, "SERVER_TIME");
        }
    }

    public AccountModelDao(mz1.a aVar) {
        super(aVar);
        this.extConverter = new MapConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-25889296")) {
            iSurgeon.surgeon$dispatch("-25889296", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"account\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"ACCOUNT_ID\" TEXT NOT NULL ,\"ACCOUNT_TYPE\" INTEGER NOT NULL ,\"TYPE\" INTEGER NOT NULL ,\"SUB_TYPE\" INTEGER NOT NULL ,\"DATA\" TEXT,\"EXT\" TEXT,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL );");
        aVar.b("CREATE INDEX " + str + "account_account_id_idx ON \"account\" (\"ACCOUNT_ID\" ASC);");
        aVar.b("CREATE INDEX " + str + "account_account_type_idx ON \"account\" (\"ACCOUNT_TYPE\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_account ON \"account\" (\"ACCOUNT_ID\" ASC,\"ACCOUNT_TYPE\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "161651683")) {
            iSurgeon.surgeon$dispatch("161651683", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"account\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941165499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("941165499", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(AccountModel accountModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718312994")) {
            return (Long) iSurgeon.surgeon$dispatch("-718312994", new Object[]{this, accountModel});
        }
        if (accountModel != null) {
            return accountModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(AccountModel accountModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614702495")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("614702495", new Object[]{this, accountModel})).booleanValue();
        }
        return accountModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062799153")) {
            return (Long) iSurgeon.surgeon$dispatch("-1062799153", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(AccountModel accountModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98842258")) {
            return (Long) iSurgeon.surgeon$dispatch("98842258", new Object[]{this, accountModel, Long.valueOf(j)});
        }
        accountModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public AccountModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.extConverter = new MapConvert();
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, AccountModel accountModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203707603")) {
            iSurgeon.surgeon$dispatch("-1203707603", new Object[]{this, cVar, accountModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = accountModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, accountModel.getAccountId());
        eVar.a(3, accountModel.getAccountType());
        eVar.a(4, accountModel.getType());
        eVar.a(5, accountModel.getSubType());
        String data = accountModel.getData();
        if (data != null) {
            eVar.b(6, data);
        }
        Map<String, String> ext = accountModel.getExt();
        if (ext != null) {
            eVar.b(7, this.extConverter.convertToDatabaseValue(ext));
        }
        eVar.a(8, accountModel.getCreateTime());
        eVar.a(9, accountModel.getModifyTime());
        eVar.a(10, accountModel.getServerTime());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public AccountModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "996268437")) {
            return (AccountModel) iSurgeon.surgeon$dispatch("996268437", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        int i2 = i + 5;
        int i3 = i + 6;
        return new AccountModel(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)), cursor.getString(i + 1), cursor.getInt(i + 2), cursor.getInt(i + 3), cursor.getInt(i + 4), cursor.isNull(i2) ? null : cursor.getString(i2), cursor.isNull(i3) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i3)), cursor.getLong(i + 7), cursor.getLong(i + 8), cursor.getLong(i + 9));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, AccountModel accountModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-316892255")) {
            iSurgeon.surgeon$dispatch("-316892255", new Object[]{this, cursor, accountModel, Integer.valueOf(i)});
            return;
        }
        accountModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        accountModel.setAccountId(cursor.getString(1 + i));
        accountModel.setAccountType(cursor.getInt(2 + i));
        accountModel.setType(cursor.getInt(3 + i));
        accountModel.setSubType(cursor.getInt(4 + i));
        int i2 = i + 5;
        accountModel.setData(cursor.isNull(i2) ? null : cursor.getString(i2));
        int i3 = i + 6;
        accountModel.setExt(cursor.isNull(i3) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i3)));
        accountModel.setCreateTime(cursor.getLong(i + 7));
        accountModel.setModifyTime(cursor.getLong(i + 8));
        accountModel.setServerTime(cursor.getLong(i + 9));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, AccountModel accountModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913931998")) {
            iSurgeon.surgeon$dispatch("1913931998", new Object[]{this, sQLiteStatement, accountModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = accountModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, accountModel.getAccountId());
        sQLiteStatement.bindLong(3, accountModel.getAccountType());
        sQLiteStatement.bindLong(4, accountModel.getType());
        sQLiteStatement.bindLong(5, accountModel.getSubType());
        String data = accountModel.getData();
        if (data != null) {
            sQLiteStatement.bindString(6, data);
        }
        Map<String, String> ext = accountModel.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(7, this.extConverter.convertToDatabaseValue(ext));
        }
        sQLiteStatement.bindLong(8, accountModel.getCreateTime());
        sQLiteStatement.bindLong(9, accountModel.getModifyTime());
        sQLiteStatement.bindLong(10, accountModel.getServerTime());
    }
}
