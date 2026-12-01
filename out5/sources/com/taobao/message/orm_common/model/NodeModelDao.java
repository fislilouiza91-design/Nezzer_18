package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.tree.NodeModelKey;
import com.taobao.message.orm_common.convert.MapObjectConvert;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeModelDao extends a<NodeModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "node";
    private final MapObjectConvert extConverter;

    public static class Properties {
        public static final e ChildSortType;
        public static final e CreateTime;
        public static final e Data;
        public static final e DataId;
        public static final e Ext;
        public static final e IsVirtual;
        public static final e ModifyTime;
        public static final e NeedInit;
        public static final e NoMeans;
        public static final e ServerTime;
        public static final e SortType;
        public static final e Status;
        public static final e SyncMode;
        public static final e Tag;
        public static final e Type;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e NodeId = new e(1, String.class, "nodeId", false, "NODE_ID");
        public static final e ParentId = new e(2, String.class, NodeModelKey.PARENT_ID, false, "PARENT_ID");
        public static final e Version = new e(3, String.class, "version", false, "VERSION");

        static {
            Class cls = Integer.TYPE;
            Type = new e(4, cls, "type", false, "TYPE");
            IsVirtual = new e(5, Boolean.TYPE, NodeModelKey.IS_VIRTUAL, false, "IS_VIRTUAL");
            SyncMode = new e(6, cls, NodeModelKey.SYNC_MODE, false, "SYNC_MODE");
            SortType = new e(7, cls, NodeModelKey.SORT_TYPE, false, "SORT_TYPE");
            Data = new e(8, String.class, "data", false, "DATA");
            ChildSortType = new e(9, cls, NodeModelKey.CHILD_SORT_TYPE, false, "CHILD_SORT_TYPE");
            Status = new e(10, cls, "status", false, "STATUS");
            Tag = new e(11, String.class, "tag", false, "TAG");
            DataId = new e(12, String.class, NodeModelKey.DATA_ID, false, "DATA_ID");
            Class cls2 = Long.TYPE;
            CreateTime = new e(13, cls2, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(14, cls2, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(15, cls2, "serverTime", false, "SERVER_TIME");
            Ext = new e(16, String.class, "ext", false, SecureSignatureDefine.SG_KEY_SIGN_EXT);
            NeedInit = new e(17, Boolean.class, NodeModelKey.NEED_INIT, false, "NEED_INIT");
            NoMeans = new e(18, String.class, NodeModelKey.NO_MEANS, false, "NO_MEANS");
        }
    }

    public NodeModelDao(mz1.a aVar) {
        super(aVar);
        this.extConverter = new MapObjectConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634466263")) {
            iSurgeon.surgeon$dispatch("1634466263", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"node\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"NODE_ID\" TEXT NOT NULL ,\"PARENT_ID\" TEXT NOT NULL ,\"VERSION\" TEXT,\"TYPE\" INTEGER NOT NULL ,\"IS_VIRTUAL\" INTEGER NOT NULL ,\"SYNC_MODE\" INTEGER NOT NULL ,\"SORT_TYPE\" INTEGER NOT NULL ,\"DATA\" TEXT,\"CHILD_SORT_TYPE\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL ,\"TAG\" TEXT,\"DATA_ID\" TEXT NOT NULL ,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL ,\"EXT\" TEXT,\"NEED_INIT\" INTEGER,\"NO_MEANS\" TEXT);");
        aVar.b("CREATE INDEX " + str + "node_node_id_idx ON \"node\" (\"NODE_ID\" ASC);");
        aVar.b("CREATE INDEX " + str + "node_version_idx ON \"node\" (\"VERSION\" ASC);");
        o.a(new StringBuilder("CREATE UNIQUE INDEX "), str, "uq_node ON \"node\" (\"NODE_ID\" ASC,\"VERSION\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310865290")) {
            iSurgeon.surgeon$dispatch("310865290", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"node\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089476468")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1089476468", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(NodeModel nodeModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-875969320")) {
            return (Long) iSurgeon.surgeon$dispatch("-875969320", new Object[]{this, nodeModel});
        }
        if (nodeModel != null) {
            return nodeModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(NodeModel nodeModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-471988771")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-471988771", new Object[]{this, nodeModel})).booleanValue();
        }
        return nodeModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "336689864")) {
            return (Long) iSurgeon.surgeon$dispatch("336689864", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(NodeModel nodeModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1457248772")) {
            return (Long) iSurgeon.surgeon$dispatch("1457248772", new Object[]{this, nodeModel, Long.valueOf(j)});
        }
        nodeModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    public NodeModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.extConverter = new MapObjectConvert();
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, NodeModel nodeModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81618297")) {
            iSurgeon.surgeon$dispatch("-81618297", new Object[]{this, cVar, nodeModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = nodeModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, nodeModel.getNodeId());
        eVar.b(3, nodeModel.getParentId());
        String version = nodeModel.getVersion();
        if (version != null) {
            eVar.b(4, version);
        }
        eVar.a(5, nodeModel.getType());
        eVar.a(6, nodeModel.getIsVirtual() ? 1L : 0L);
        eVar.a(7, nodeModel.getSyncMode());
        eVar.a(8, nodeModel.getSortType());
        String data = nodeModel.getData();
        if (data != null) {
            eVar.b(9, data);
        }
        eVar.a(10, nodeModel.getChildSortType());
        eVar.a(11, nodeModel.getStatus());
        String tag = nodeModel.getTag();
        if (tag != null) {
            eVar.b(12, tag);
        }
        eVar.b(13, nodeModel.getDataId());
        eVar.a(14, nodeModel.getCreateTime());
        eVar.a(15, nodeModel.getModifyTime());
        eVar.a(16, nodeModel.getServerTime());
        Map<String, Object> ext = nodeModel.getExt();
        if (ext != null) {
            eVar.b(17, this.extConverter.convertToDatabaseValue(ext));
        }
        eVar.a(18, nodeModel.getNeedInit() ? 1L : 0L);
        String noMeans = nodeModel.getNoMeans();
        if (noMeans != null) {
            eVar.b(19, noMeans);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 ??, still in use, count: 1, list:
          (r2v1 ?? I:??[OBJECT, ARRAY]) from 0x012d: RETURN (r2v1 ?? I:??[OBJECT, ARRAY])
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
    public com.taobao.message.orm_common.model.NodeModel readEntity(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v1 ??, still in use, count: 1, list:
          (r2v1 ?? I:??[OBJECT, ARRAY]) from 0x012d: RETURN (r2v1 ?? I:??[OBJECT, ARRAY])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r29v0 ??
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

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, NodeModel nodeModel, int i) {
        Boolean boolValueOf;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445264447")) {
            iSurgeon.surgeon$dispatch("1445264447", new Object[]{this, cursor, nodeModel, Integer.valueOf(i)});
            return;
        }
        nodeModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        nodeModel.setNodeId(cursor.getString(i + 1));
        nodeModel.setParentId(cursor.getString(2 + i));
        int i2 = 3 + i;
        nodeModel.setVersion(cursor.isNull(i2) ? null : cursor.getString(i2));
        nodeModel.setType(cursor.getInt(4 + i));
        nodeModel.setIsVirtual(cursor.getShort(i + 5) != 0);
        nodeModel.setSyncMode(cursor.getInt(i + 6));
        nodeModel.setSortType(cursor.getInt(i + 7));
        int i3 = i + 8;
        nodeModel.setData(cursor.isNull(i3) ? null : cursor.getString(i3));
        nodeModel.setChildSortType(cursor.getInt(i + 9));
        nodeModel.setStatus(cursor.getInt(i + 10));
        int i4 = i + 11;
        nodeModel.setTag(cursor.isNull(i4) ? null : cursor.getString(i4));
        nodeModel.setDataId(cursor.getString(i + 12));
        nodeModel.setCreateTime(cursor.getLong(i + 13));
        nodeModel.setModifyTime(cursor.getLong(i + 14));
        nodeModel.setServerTime(cursor.getLong(i + 15));
        int i5 = i + 16;
        nodeModel.setExt(cursor.isNull(i5) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i5)));
        int i6 = i + 17;
        if (cursor.isNull(i6)) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(cursor.getShort(i6) != 0);
        }
        nodeModel.setNeedInit(boolValueOf);
        int i7 = i + 18;
        nodeModel.setNoMeans(cursor.isNull(i7) ? null : cursor.getString(i7));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, NodeModel nodeModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085064824")) {
            iSurgeon.surgeon$dispatch("-1085064824", new Object[]{this, sQLiteStatement, nodeModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = nodeModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, nodeModel.getNodeId());
        sQLiteStatement.bindString(3, nodeModel.getParentId());
        String version = nodeModel.getVersion();
        if (version != null) {
            sQLiteStatement.bindString(4, version);
        }
        sQLiteStatement.bindLong(5, nodeModel.getType());
        sQLiteStatement.bindLong(6, nodeModel.getIsVirtual() ? 1L : 0L);
        sQLiteStatement.bindLong(7, nodeModel.getSyncMode());
        sQLiteStatement.bindLong(8, nodeModel.getSortType());
        String data = nodeModel.getData();
        if (data != null) {
            sQLiteStatement.bindString(9, data);
        }
        sQLiteStatement.bindLong(10, nodeModel.getChildSortType());
        sQLiteStatement.bindLong(11, nodeModel.getStatus());
        String tag = nodeModel.getTag();
        if (tag != null) {
            sQLiteStatement.bindString(12, tag);
        }
        sQLiteStatement.bindString(13, nodeModel.getDataId());
        sQLiteStatement.bindLong(14, nodeModel.getCreateTime());
        sQLiteStatement.bindLong(15, nodeModel.getModifyTime());
        sQLiteStatement.bindLong(16, nodeModel.getServerTime());
        Map<String, Object> ext = nodeModel.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(17, this.extConverter.convertToDatabaseValue(ext));
        }
        sQLiteStatement.bindLong(18, nodeModel.getNeedInit() ? 1L : 0L);
        String noMeans = nodeModel.getNoMeans();
        if (noMeans != null) {
            sQLiteStatement.bindString(19, noMeans);
        }
    }
}
