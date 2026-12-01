package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.SessionModelKey;
import com.taobao.message.orm_common.convert.MapConvert;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionModelDao extends a<SessionModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "session";
    private final MapConvert extConverter;
    private final MapConvert localDataConverter;
    private final MapConvert sessionDataConverter;
    private final MapConvert targetConverter;

    public static class Properties {
        public static final e CreateTime;
        public static final e EntityId;
        public static final e Ext;
        public static final e LocalData;
        public static final e MergeTag;
        public static final e MergedAccount;
        public static final e ModifyTime;
        public static final e ParentSessionId;
        public static final e ServerTime;
        public static final e SessionData;
        public static final e SessionExt;
        public static final e SessionTag;
        public static final e SortTime;
        public static final e Status;
        public static final e Target;
        public static final e TargetAccountId;
        public static final e TargetAccountType;
        public static final e Type;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e SessionId = new e(1, String.class, "sessionId", false, "SESSION_ID");

        static {
            Class cls = Integer.TYPE;
            Type = new e(2, cls, "type", false, "TYPE");
            Status = new e(3, cls, "status", false, "STATUS");
            EntityId = new e(4, String.class, SessionModelKey.ENTITY_ID, false, "ENTITY_ID");
            SessionData = new e(5, String.class, SessionModelKey.SESSION_DATA, false, "SESSION_DATA");
            MergeTag = new e(6, String.class, SessionModelKey.MERGE_TAG, false, "MERGE_TAG");
            Ext = new e(7, String.class, "ext", false, SecureSignatureDefine.SG_KEY_SIGN_EXT);
            Class cls2 = Long.TYPE;
            CreateTime = new e(8, cls2, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(9, cls2, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(10, cls2, "serverTime", false, "SERVER_TIME");
            TargetAccountId = new e(11, String.class, SessionModelKey.TARGET_ACCOUNT_ID, false, "TARGET_ACCOUNT_ID");
            TargetAccountType = new e(12, cls, SessionModelKey.TARGET_ACCOUNT_TYPE, false, "TARGET_ACCOUNT_TYPE");
            Target = new e(13, String.class, "target", false, "TARGET");
            LocalData = new e(14, String.class, "localData", false, "LOCAL_DATA");
            SortTime = new e(15, Long.class, SessionModelKey.SORT_TIME, false, "SORT_TIME");
            SessionTag = new e(16, String.class, "sessionTag", false, "SESSION_TAG");
            SessionExt = new e(17, String.class, "sessionExt", false, "SESSION_EXT");
            MergedAccount = new e(18, cls, SessionModelKey.MERGED_ACCOUNT, false, "MERGED_ACCOUNT");
            ParentSessionId = new e(19, String.class, "parentSessionId", false, "PARENT_SESSION_ID");
        }
    }

    public SessionModelDao(mz1.a aVar) {
        super(aVar);
        this.sessionDataConverter = new MapConvert();
        this.extConverter = new MapConvert();
        this.targetConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980011481")) {
            iSurgeon.surgeon$dispatch("980011481", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"session\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"SESSION_ID\" TEXT NOT NULL ,\"TYPE\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL ,\"ENTITY_ID\" TEXT NOT NULL ,\"SESSION_DATA\" TEXT,\"MERGE_TAG\" TEXT,\"EXT\" TEXT,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL ,\"TARGET_ACCOUNT_ID\" TEXT,\"TARGET_ACCOUNT_TYPE\" INTEGER NOT NULL ,\"TARGET\" TEXT,\"LOCAL_DATA\" TEXT,\"SORT_TIME\" INTEGER,\"SESSION_TAG\" TEXT,\"SESSION_EXT\" TEXT,\"MERGED_ACCOUNT\" INTEGER NOT NULL ,\"PARENT_SESSION_ID\" TEXT);");
        aVar.b("CREATE INDEX " + str + "session_session_id_idx ON \"session\" (\"SESSION_ID\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_session ON \"session\" (\"SESSION_ID\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230853644")) {
            iSurgeon.surgeon$dispatch("1230853644", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"session\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2050537934")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2050537934", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-322376386")) {
            return (Long) iSurgeon.surgeon$dispatch("-322376386", new Object[]{this, sessionModel});
        }
        if (sessionModel != null) {
            return sessionModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "56608319")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("56608319", new Object[]{this, sessionModel})).booleanValue();
        }
        return sessionModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546780922")) {
            return (Long) iSurgeon.surgeon$dispatch("-546780922", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(SessionModel sessionModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "249803506")) {
            return (Long) iSurgeon.surgeon$dispatch("249803506", new Object[]{this, sessionModel, Long.valueOf(j)});
        }
        sessionModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "817625293")) {
            iSurgeon.surgeon$dispatch("817625293", new Object[]{this, cVar, sessionModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = sessionModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, sessionModel.getSessionId());
        eVar.a(3, sessionModel.getType());
        eVar.a(4, sessionModel.getStatus());
        eVar.b(5, sessionModel.getEntityId());
        Map<String, String> sessionData = sessionModel.getSessionData();
        if (sessionData != null) {
            eVar.b(6, this.sessionDataConverter.convertToDatabaseValue(sessionData));
        }
        String mergeTag = sessionModel.getMergeTag();
        if (mergeTag != null) {
            eVar.b(7, mergeTag);
        }
        Map<String, String> ext = sessionModel.getExt();
        if (ext != null) {
            eVar.b(8, this.extConverter.convertToDatabaseValue(ext));
        }
        eVar.a(9, sessionModel.getCreateTime());
        eVar.a(10, sessionModel.getModifyTime());
        eVar.a(11, sessionModel.getServerTime());
        String targetAccountId = sessionModel.getTargetAccountId();
        if (targetAccountId != null) {
            eVar.b(12, targetAccountId);
        }
        eVar.a(13, sessionModel.getTargetAccountType());
        Map<String, String> target = sessionModel.getTarget();
        if (target != null) {
            eVar.b(14, this.targetConverter.convertToDatabaseValue(target));
        }
        Map<String, String> localData = sessionModel.getLocalData();
        if (localData != null) {
            eVar.b(15, this.localDataConverter.convertToDatabaseValue(localData));
        }
        Long sortTime = sessionModel.getSortTime();
        if (sortTime != null) {
            eVar.a(16, sortTime.longValue());
        }
        String sessionTag = sessionModel.getSessionTag();
        if (sessionTag != null) {
            eVar.b(17, sessionTag);
        }
        String sessionExt = sessionModel.getSessionExt();
        if (sessionExt != null) {
            eVar.b(18, sessionExt);
        }
        eVar.a(19, sessionModel.getMergedAccount());
        String parentSessionId = sessionModel.getParentSessionId();
        if (parentSessionId != null) {
            eVar.b(20, parentSessionId);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 ??, still in use, count: 1, list:
          (r2v1 ?? I:??[OBJECT, ARRAY]) from 0x0161: RETURN (r2v1 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // org.greenrobot.greendao.a
    public com.taobao.message.orm_common.model.SessionModel readEntity(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 ??, still in use, count: 1, list:
          (r2v1 ?? I:??[OBJECT, ARRAY]) from 0x0161: RETURN (r2v1 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public SessionModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.sessionDataConverter = new MapConvert();
        this.extConverter = new MapConvert();
        this.targetConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, SessionModel sessionModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772736945")) {
            iSurgeon.surgeon$dispatch("-772736945", new Object[]{this, cursor, sessionModel, Integer.valueOf(i)});
            return;
        }
        sessionModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        sessionModel.setSessionId(cursor.getString(1 + i));
        sessionModel.setType(cursor.getInt(2 + i));
        sessionModel.setStatus(cursor.getInt(3 + i));
        sessionModel.setEntityId(cursor.getString(4 + i));
        int i2 = i + 5;
        sessionModel.setSessionData(cursor.isNull(i2) ? null : this.sessionDataConverter.convertToEntityProperty(cursor.getString(i2)));
        int i3 = i + 6;
        sessionModel.setMergeTag(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 7;
        sessionModel.setExt(cursor.isNull(i4) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i4)));
        sessionModel.setCreateTime(cursor.getLong(i + 8));
        sessionModel.setModifyTime(cursor.getLong(i + 9));
        sessionModel.setServerTime(cursor.getLong(i + 10));
        int i5 = i + 11;
        sessionModel.setTargetAccountId(cursor.isNull(i5) ? null : cursor.getString(i5));
        sessionModel.setTargetAccountType(cursor.getInt(i + 12));
        int i6 = i + 13;
        sessionModel.setTarget(cursor.isNull(i6) ? null : this.targetConverter.convertToEntityProperty(cursor.getString(i6)));
        int i7 = i + 14;
        sessionModel.setLocalData(cursor.isNull(i7) ? null : this.localDataConverter.convertToEntityProperty(cursor.getString(i7)));
        int i8 = i + 15;
        sessionModel.setSortTime(cursor.isNull(i8) ? null : Long.valueOf(cursor.getLong(i8)));
        int i9 = i + 16;
        sessionModel.setSessionTag(cursor.isNull(i9) ? null : cursor.getString(i9));
        int i10 = i + 17;
        sessionModel.setSessionExt(cursor.isNull(i10) ? null : cursor.getString(i10));
        sessionModel.setMergedAccount(cursor.getInt(i + 18));
        int i11 = i + 19;
        sessionModel.setParentSessionId(cursor.isNull(i11) ? null : cursor.getString(i11));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416492656")) {
            iSurgeon.surgeon$dispatch("416492656", new Object[]{this, sQLiteStatement, sessionModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = sessionModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, sessionModel.getSessionId());
        sQLiteStatement.bindLong(3, sessionModel.getType());
        sQLiteStatement.bindLong(4, sessionModel.getStatus());
        sQLiteStatement.bindString(5, sessionModel.getEntityId());
        Map<String, String> sessionData = sessionModel.getSessionData();
        if (sessionData != null) {
            sQLiteStatement.bindString(6, this.sessionDataConverter.convertToDatabaseValue(sessionData));
        }
        String mergeTag = sessionModel.getMergeTag();
        if (mergeTag != null) {
            sQLiteStatement.bindString(7, mergeTag);
        }
        Map<String, String> ext = sessionModel.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(8, this.extConverter.convertToDatabaseValue(ext));
        }
        sQLiteStatement.bindLong(9, sessionModel.getCreateTime());
        sQLiteStatement.bindLong(10, sessionModel.getModifyTime());
        sQLiteStatement.bindLong(11, sessionModel.getServerTime());
        String targetAccountId = sessionModel.getTargetAccountId();
        if (targetAccountId != null) {
            sQLiteStatement.bindString(12, targetAccountId);
        }
        sQLiteStatement.bindLong(13, sessionModel.getTargetAccountType());
        Map<String, String> target = sessionModel.getTarget();
        if (target != null) {
            sQLiteStatement.bindString(14, this.targetConverter.convertToDatabaseValue(target));
        }
        Map<String, String> localData = sessionModel.getLocalData();
        if (localData != null) {
            sQLiteStatement.bindString(15, this.localDataConverter.convertToDatabaseValue(localData));
        }
        Long sortTime = sessionModel.getSortTime();
        if (sortTime != null) {
            sQLiteStatement.bindLong(16, sortTime.longValue());
        }
        String sessionTag = sessionModel.getSessionTag();
        if (sessionTag != null) {
            sQLiteStatement.bindString(17, sessionTag);
        }
        String sessionExt = sessionModel.getSessionExt();
        if (sessionExt != null) {
            sQLiteStatement.bindString(18, sessionExt);
        }
        sQLiteStatement.bindLong(19, sessionModel.getMergedAccount());
        String parentSessionId = sessionModel.getParentSessionId();
        if (parentSessionId != null) {
            sQLiteStatement.bindString(20, parentSessionId);
        }
    }
}
