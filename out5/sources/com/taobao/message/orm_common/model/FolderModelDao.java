package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.tree.FolderModelKey;
import com.taobao.message.orm_common.convert.MapConvert;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FolderModelDao extends a<FolderModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "folder";
    private final MapConvert localDataConverter;
    private final MapConvert viewDataConverter;

    public static class Properties {
        public static final e CreateTime;
        public static final e ModifyTime;
        public static final e ServerTime;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e FolderId = new e(1, String.class, FolderModelKey.FOLDER_ID, false, "FOLDER_ID");
        public static final e ViewType = new e(2, Integer.TYPE, FolderModelKey.VIEW_TYPE, false, "VIEW_TYPE");
        public static final e ViewData = new e(3, String.class, FolderModelKey.VIEW_DATA, false, "VIEW_DATA");
        public static final e LocalData = new e(4, String.class, "localData", false, "LOCAL_DATA");

        static {
            Class cls = Long.TYPE;
            CreateTime = new e(5, cls, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(6, cls, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(7, cls, "serverTime", false, "SERVER_TIME");
        }
    }

    public FolderModelDao(mz1.a aVar) {
        super(aVar);
        this.viewDataConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1528997885")) {
            iSurgeon.surgeon$dispatch("-1528997885", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"folder\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"FOLDER_ID\" TEXT NOT NULL ,\"VIEW_TYPE\" INTEGER NOT NULL ,\"VIEW_DATA\" TEXT,\"LOCAL_DATA\" TEXT,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL );");
        aVar.b("CREATE INDEX " + str + "folder_folder_id_idx ON \"folder\" (\"FOLDER_ID\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_folder ON \"folder\" (\"FOLDER_ID\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127061834")) {
            iSurgeon.surgeon$dispatch("-1127061834", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"folder\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-773988920")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-773988920", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(FolderModel folderModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1320071232")) {
            return (Long) iSurgeon.surgeon$dispatch("1320071232", new Object[]{this, folderModel});
        }
        if (folderModel != null) {
            return folderModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(FolderModel folderModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780885387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1780885387", new Object[]{this, folderModel})).booleanValue();
        }
        return folderModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276662756")) {
            return (Long) iSurgeon.surgeon$dispatch("-276662756", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(FolderModel folderModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913543452")) {
            return (Long) iSurgeon.surgeon$dispatch("913543452", new Object[]{this, folderModel, Long.valueOf(j)});
        }
        folderModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, FolderModel folderModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1207204449")) {
            iSurgeon.surgeon$dispatch("-1207204449", new Object[]{this, cVar, folderModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = folderModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, folderModel.getFolderId());
        eVar.a(3, folderModel.getViewType());
        Map<String, String> viewData = folderModel.getViewData();
        if (viewData != null) {
            eVar.b(4, this.viewDataConverter.convertToDatabaseValue(viewData));
        }
        Map<String, String> localData = folderModel.getLocalData();
        if (localData != null) {
            eVar.b(5, this.localDataConverter.convertToDatabaseValue(localData));
        }
        eVar.a(6, folderModel.getCreateTime());
        eVar.a(7, folderModel.getModifyTime());
        eVar.a(8, folderModel.getServerTime());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public FolderModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123087497")) {
            return (FolderModel) iSurgeon.surgeon$dispatch("-2123087497", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        int i2 = 3 + i;
        int i3 = i + 4;
        return new FolderModel(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)), cursor.getString(1 + i), cursor.getInt(2 + i), cursor.isNull(i2) ? null : this.viewDataConverter.convertToEntityProperty(cursor.getString(i2)), cursor.isNull(i3) ? null : this.localDataConverter.convertToEntityProperty(cursor.getString(i3)), cursor.getLong(i + 5), cursor.getLong(i + 6), cursor.getLong(i + 7));
    }

    public FolderModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.viewDataConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, FolderModel folderModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459669697")) {
            iSurgeon.surgeon$dispatch("-1459669697", new Object[]{this, cursor, folderModel, Integer.valueOf(i)});
            return;
        }
        folderModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        folderModel.setFolderId(cursor.getString(1 + i));
        folderModel.setViewType(cursor.getInt(2 + i));
        int i2 = 3 + i;
        folderModel.setViewData(cursor.isNull(i2) ? null : this.viewDataConverter.convertToEntityProperty(cursor.getString(i2)));
        int i3 = 4 + i;
        folderModel.setLocalData(cursor.isNull(i3) ? null : this.localDataConverter.convertToEntityProperty(cursor.getString(i3)));
        folderModel.setCreateTime(cursor.getLong(i + 5));
        folderModel.setModifyTime(cursor.getLong(i + 6));
        folderModel.setServerTime(cursor.getLong(i + 7));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, FolderModel folderModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "203110280")) {
            iSurgeon.surgeon$dispatch("203110280", new Object[]{this, sQLiteStatement, folderModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = folderModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, folderModel.getFolderId());
        sQLiteStatement.bindLong(3, folderModel.getViewType());
        Map<String, String> viewData = folderModel.getViewData();
        if (viewData != null) {
            sQLiteStatement.bindString(4, this.viewDataConverter.convertToDatabaseValue(viewData));
        }
        Map<String, String> localData = folderModel.getLocalData();
        if (localData != null) {
            sQLiteStatement.bindString(5, this.localDataConverter.convertToDatabaseValue(localData));
        }
        sQLiteStatement.bindLong(6, folderModel.getCreateTime());
        sQLiteStatement.bindLong(7, folderModel.getModifyTime());
        sQLiteStatement.bindLong(8, folderModel.getServerTime());
    }
}
