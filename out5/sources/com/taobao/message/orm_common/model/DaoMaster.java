package com.taobao.message.orm_common.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kz1.a;
import kz1.d;
import org.greenrobot.greendao.b;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DaoMaster extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int SCHEMA_VERSION = 10;

    public static class DevOpenHelper extends OpenHelper {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        @Override // kz1.b
        public void onUpgrade(a aVar, int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "355118472")) {
                iSurgeon.surgeon$dispatch("355118472", new Object[]{this, aVar, Integer.valueOf(i), Integer.valueOf(i2)});
            } else {
                DaoMaster.dropAllTables(aVar, true);
                onCreate(aVar);
            }
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }
    }

    public static abstract class OpenHelper extends kz1.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public OpenHelper(Context context, String str) {
            super(context, str, 10);
        }

        @Override // kz1.b
        public void onCreate(a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2080547347")) {
                iSurgeon.surgeon$dispatch("-2080547347", new Object[]{this, aVar});
            } else {
                DaoMaster.createAllTables(aVar, false);
            }
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 10);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new d(sQLiteDatabase));
    }

    public static void createAllTables(a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-605361354")) {
            iSurgeon.surgeon$dispatch("-605361354", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        AccountModelDao.createTable(aVar, z);
        ConfigModelDao.createTable(aVar, z);
        FolderModelDao.createTable(aVar, z);
        MessageModelDao.createTable(aVar, z);
        MixInboxModelDao.createTable(aVar, z);
        NodeModelDao.createTable(aVar, z);
        OfficialMessageModelDao.createTable(aVar, z);
        OfficialTabModelDao.createTable(aVar, z);
        SessionModelDao.createTable(aVar, z);
    }

    public static void dropAllTables(a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166999337")) {
            iSurgeon.surgeon$dispatch("1166999337", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        AccountModelDao.dropTable(aVar, z);
        ConfigModelDao.dropTable(aVar, z);
        FolderModelDao.dropTable(aVar, z);
        MessageModelDao.dropTable(aVar, z);
        MixInboxModelDao.dropTable(aVar, z);
        NodeModelDao.dropTable(aVar, z);
        OfficialMessageModelDao.dropTable(aVar, z);
        OfficialTabModelDao.dropTable(aVar, z);
        SessionModelDao.dropTable(aVar, z);
    }

    public static DaoSession newDevSession(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-335627307") ? (DaoSession) iSurgeon.surgeon$dispatch("-335627307", new Object[]{context, str}) : new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    public DaoMaster(a aVar) {
        super(aVar, 10);
        registerDaoClass(AccountModelDao.class);
        registerDaoClass(ConfigModelDao.class);
        registerDaoClass(FolderModelDao.class);
        registerDaoClass(MessageModelDao.class);
        registerDaoClass(MixInboxModelDao.class);
        registerDaoClass(NodeModelDao.class);
        registerDaoClass(OfficialMessageModelDao.class);
        registerDaoClass(OfficialTabModelDao.class);
        registerDaoClass(SessionModelDao.class);
    }

    @Override // org.greenrobot.greendao.b
    public DaoSession newSession() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1770211732") ? (DaoSession) iSurgeon.surgeon$dispatch("1770211732", new Object[]{this}) : new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    @Override // org.greenrobot.greendao.b
    public DaoSession newSession(IdentityScopeType identityScopeType) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "239659309") ? (DaoSession) iSurgeon.surgeon$dispatch("239659309", new Object[]{this, identityScopeType}) : new DaoSession(this.db, identityScopeType, this.daoConfigMap);
    }
}
