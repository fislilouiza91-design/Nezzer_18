package com.taobao.message.orm_common.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.constant.MessageModelKey;
import com.taobao.message.orm_common.convert.MapConvert;
import com.taobao.message.orm_common.convert.MessageBodyConvert;
import com.taobao.message.ripple.constant.ChannelConstants;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.Map;
import kz1.c;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageModelDao extends a<MessageModel, Long> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TABLENAME = "message";
    private final MessageBodyConvert bodyConverter;
    private final MapConvert extConverter;
    private final MapConvert localDataConverter;

    public static class Properties {
        public static final e Body;
        public static final e Burnable;
        public static final e CardType;
        public static final e ClientCode;
        public static final e CreateTime;
        public static final e Desc;
        public static final e Ext;
        public static final e GenerateFromLocal;
        public static final e LocalData;
        public static final e ModifyTime;
        public static final e ReceiverAccountType;
        public static final e ReceiverId;
        public static final e SendTime;
        public static final e SenderAccountType;
        public static final e SenderId;
        public static final e ServerId;
        public static final e ServerTime;
        public static final e Status;
        public static final e Summary;
        public static final e TemplateType;
        public static final e Type;
        public static final e Id = new e(0, Long.class, "id", true, "_id");
        public static final e MessageId = new e(1, String.class, "messageId", false, "MESSAGE_ID");
        public static final e SessionId = new e(2, String.class, "sessionId", false, "SESSION_ID");

        static {
            Class cls = Integer.TYPE;
            SenderAccountType = new e(3, cls, "senderAccountType", false, "SENDER_ACCOUNT_TYPE");
            SenderId = new e(4, String.class, "senderId", false, "SENDER_ID");
            ReceiverAccountType = new e(5, cls, "receiverAccountType", false, "RECEIVER_ACCOUNT_TYPE");
            ReceiverId = new e(6, String.class, "receiverId", false, "RECEIVER_ID");
            Class cls2 = Long.TYPE;
            SendTime = new e(7, cls2, ChannelConstants.SEND_TIME, false, "SEND_TIME");
            ClientCode = new e(8, String.class, "clientCode", false, "CLIENT_CODE");
            ServerId = new e(9, cls2, "serverId", false, "SERVER_ID");
            Status = new e(10, cls, "status", false, "STATUS");
            Summary = new e(11, String.class, "summary", false, "SUMMARY");
            Type = new e(12, cls, "type", false, "TYPE");
            Body = new e(13, String.class, "body", false, "BODY");
            Ext = new e(14, String.class, "ext", false, SecureSignatureDefine.SG_KEY_SIGN_EXT);
            CreateTime = new e(15, cls2, "createTime", false, "CREATE_TIME");
            ModifyTime = new e(16, cls2, "modifyTime", false, "MODIFY_TIME");
            ServerTime = new e(17, cls2, "serverTime", false, "SERVER_TIME");
            TemplateType = new e(18, cls, "templateType", false, "TEMPLATE_TYPE");
            CardType = new e(19, cls, "cardType", false, "CARD_TYPE");
            Desc = new e(20, String.class, "desc", false, "DESC");
            LocalData = new e(21, String.class, "localData", false, "LOCAL_DATA");
            GenerateFromLocal = new e(22, Boolean.TYPE, "generateFromLocal", false, "GENERATE_FROM_LOCAL");
            Burnable = new e(23, cls, MessageModelKey.BURNABLE, false, "BURNABLE");
        }
    }

    public MessageModelDao(mz1.a aVar) {
        super(aVar);
        this.bodyConverter = new MessageBodyConvert();
        this.extConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    public static void createTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1474945334")) {
            iSurgeon.surgeon$dispatch("-1474945334", new Object[]{aVar, Boolean.valueOf(z)});
            return;
        }
        String str = z ? "IF NOT EXISTS " : "";
        aVar.b("CREATE TABLE " + str + "\"message\" (\"_id\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"MESSAGE_ID\" TEXT NOT NULL ,\"SESSION_ID\" TEXT NOT NULL ,\"SENDER_ACCOUNT_TYPE\" INTEGER NOT NULL ,\"SENDER_ID\" TEXT,\"RECEIVER_ACCOUNT_TYPE\" INTEGER NOT NULL ,\"RECEIVER_ID\" TEXT,\"SEND_TIME\" INTEGER NOT NULL ,\"CLIENT_CODE\" TEXT NOT NULL ,\"SERVER_ID\" INTEGER NOT NULL ,\"STATUS\" INTEGER NOT NULL ,\"SUMMARY\" TEXT,\"TYPE\" INTEGER NOT NULL ,\"BODY\" TEXT,\"EXT\" TEXT,\"CREATE_TIME\" INTEGER NOT NULL ,\"MODIFY_TIME\" INTEGER NOT NULL ,\"SERVER_TIME\" INTEGER NOT NULL ,\"TEMPLATE_TYPE\" INTEGER NOT NULL ,\"CARD_TYPE\" INTEGER NOT NULL ,\"DESC\" TEXT,\"LOCAL_DATA\" TEXT,\"GENERATE_FROM_LOCAL\" INTEGER NOT NULL ,\"BURNABLE\" INTEGER NOT NULL );");
        aVar.b("CREATE INDEX " + str + "msg_message_id_idx ON \"message\" (\"MESSAGE_ID\" ASC);");
        aVar.b("CREATE INDEX " + str + "msg_session_id_idx ON \"message\" (\"SESSION_ID\" ASC);");
        o.a(new StringBuilder("CREATE INDEX "), str, "msg_send_time_idx ON \"message\" (\"SEND_TIME\" ASC);", aVar);
    }

    public static void dropTable(kz1.a aVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2001482557")) {
            iSurgeon.surgeon$dispatch("2001482557", new Object[]{aVar, Boolean.valueOf(z)});
        } else {
            o.a(new StringBuilder("DROP TABLE "), z ? "IF EXISTS " : "", "\"message\"", aVar);
        }
    }

    @Override // org.greenrobot.greendao.a
    public final boolean isEntityUpdateable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670817119")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1670817119", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(MessageModel messageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516961182")) {
            return (Long) iSurgeon.surgeon$dispatch("516961182", new Object[]{this, messageModel});
        }
        if (messageModel != null) {
            return messageModel.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(MessageModel messageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337947169")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1337947169", new Object[]{this, messageModel})).booleanValue();
        }
        return messageModel.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864282421")) {
            return (Long) iSurgeon.surgeon$dispatch("1864282421", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(MessageModel messageModel, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-107054510")) {
            return (Long) iSurgeon.surgeon$dispatch("-107054510", new Object[]{this, messageModel, Long.valueOf(j)});
        }
        messageModel.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(c cVar, MessageModel messageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933534355")) {
            iSurgeon.surgeon$dispatch("-933534355", new Object[]{this, cVar, messageModel});
            return;
        }
        kz1.e eVar = (kz1.e) cVar;
        eVar.c();
        Long id = messageModel.getId();
        if (id != null) {
            eVar.a(1, id.longValue());
        }
        eVar.b(2, messageModel.getMessageId());
        eVar.b(3, messageModel.getSessionId());
        eVar.a(4, messageModel.getSenderAccountType());
        String senderId = messageModel.getSenderId();
        if (senderId != null) {
            eVar.b(5, senderId);
        }
        eVar.a(6, messageModel.getReceiverAccountType());
        String receiverId = messageModel.getReceiverId();
        if (receiverId != null) {
            eVar.b(7, receiverId);
        }
        eVar.a(8, messageModel.getSendTime());
        eVar.b(9, messageModel.getClientCode());
        eVar.a(10, messageModel.getServerId());
        eVar.a(11, messageModel.getStatus());
        String summary = messageModel.getSummary();
        if (summary != null) {
            eVar.b(12, summary);
        }
        eVar.a(13, messageModel.getType());
        ChatMessageBody body = messageModel.getBody();
        if (body != null) {
            eVar.b(14, this.bodyConverter.convertToDatabaseValue(body));
        }
        Map<String, String> ext = messageModel.getExt();
        if (ext != null) {
            eVar.b(15, this.extConverter.convertToDatabaseValue(ext));
        }
        eVar.a(16, messageModel.getCreateTime());
        eVar.a(17, messageModel.getModifyTime());
        eVar.a(18, messageModel.getServerTime());
        eVar.a(19, messageModel.getTemplateType());
        eVar.a(20, messageModel.getCardType());
        String desc = messageModel.getDesc();
        if (desc != null) {
            eVar.b(21, desc);
        }
        Map<String, String> localData = messageModel.getLocalData();
        if (localData != null) {
            eVar.b(22, this.localDataConverter.convertToDatabaseValue(localData));
        }
        eVar.a(23, messageModel.getGenerateFromLocal() ? 1L : 0L);
        eVar.a(24, messageModel.getBurnable());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public MessageModel readEntity(Cursor cursor, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432124745")) {
            return (MessageModel) iSurgeon.surgeon$dispatch("432124745", new Object[]{this, cursor, Integer.valueOf(i)});
        }
        Long lValueOf = cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i));
        String string = cursor.getString(i + 1);
        String string2 = cursor.getString(i + 2);
        int i2 = cursor.getInt(i + 3);
        int i3 = i + 4;
        String string3 = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = cursor.getInt(i + 5);
        int i5 = i + 6;
        String string4 = cursor.isNull(i5) ? null : cursor.getString(i5);
        long j = cursor.getLong(i + 7);
        String string5 = cursor.getString(i + 8);
        long j2 = cursor.getLong(i + 9);
        int i6 = cursor.getInt(i + 10);
        int i7 = i + 11;
        String string6 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = cursor.getInt(i + 12);
        int i9 = i + 13;
        ChatMessageBody chatMessageBodyConvertToEntityProperty = cursor.isNull(i9) ? null : this.bodyConverter.convertToEntityProperty(cursor.getString(i9));
        int i10 = i + 14;
        Map<String, String> mapConvertToEntityProperty = cursor.isNull(i10) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i10));
        long j3 = cursor.getLong(i + 15);
        long j4 = cursor.getLong(i + 16);
        long j5 = cursor.getLong(i + 17);
        int i11 = cursor.getInt(i + 18);
        Map<String, String> map = mapConvertToEntityProperty;
        int i12 = cursor.getInt(i + 19);
        int i13 = i + 20;
        String string7 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i + 21;
        return new MessageModel(lValueOf, string, string2, i2, string3, i4, string4, j, string5, j2, i6, string6, i8, chatMessageBodyConvertToEntityProperty, map, j3, j4, j5, i11, i12, string7, cursor.isNull(i14) ? null : this.localDataConverter.convertToEntityProperty(cursor.getString(i14)), cursor.getShort(i + 22) != 0, cursor.getInt(i + 23));
    }

    public MessageModelDao(mz1.a aVar, DaoSession daoSession) {
        super(aVar, daoSession);
        this.bodyConverter = new MessageBodyConvert();
        this.extConverter = new MapConvert();
        this.localDataConverter = new MapConvert();
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, MessageModel messageModel, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-193767699")) {
            iSurgeon.surgeon$dispatch("-193767699", new Object[]{this, cursor, messageModel, Integer.valueOf(i)});
            return;
        }
        messageModel.setId(cursor.isNull(i) ? null : Long.valueOf(cursor.getLong(i)));
        messageModel.setMessageId(cursor.getString(i + 1));
        messageModel.setSessionId(cursor.getString(2 + i));
        messageModel.setSenderAccountType(cursor.getInt(3 + i));
        int i2 = 4 + i;
        messageModel.setSenderId(cursor.isNull(i2) ? null : cursor.getString(i2));
        messageModel.setReceiverAccountType(cursor.getInt(i + 5));
        int i3 = i + 6;
        messageModel.setReceiverId(cursor.isNull(i3) ? null : cursor.getString(i3));
        messageModel.setSendTime(cursor.getLong(i + 7));
        messageModel.setClientCode(cursor.getString(i + 8));
        messageModel.setServerId(cursor.getLong(i + 9));
        messageModel.setStatus(cursor.getInt(i + 10));
        int i4 = i + 11;
        messageModel.setSummary(cursor.isNull(i4) ? null : cursor.getString(i4));
        messageModel.setType(cursor.getInt(i + 12));
        int i5 = i + 13;
        messageModel.setBody(cursor.isNull(i5) ? null : this.bodyConverter.convertToEntityProperty(cursor.getString(i5)));
        int i6 = i + 14;
        messageModel.setExt(cursor.isNull(i6) ? null : this.extConverter.convertToEntityProperty(cursor.getString(i6)));
        messageModel.setCreateTime(cursor.getLong(i + 15));
        messageModel.setModifyTime(cursor.getLong(i + 16));
        messageModel.setServerTime(cursor.getLong(i + 17));
        messageModel.setTemplateType(cursor.getInt(i + 18));
        messageModel.setCardType(cursor.getInt(i + 19));
        int i7 = i + 20;
        messageModel.setDesc(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 21;
        messageModel.setLocalData(cursor.isNull(i8) ? null : this.localDataConverter.convertToEntityProperty(cursor.getString(i8)));
        messageModel.setGenerateFromLocal(cursor.getShort(i + 22) != 0);
        messageModel.setBurnable(cursor.getInt(i + 23));
    }

    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, MessageModel messageModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1962082286")) {
            iSurgeon.surgeon$dispatch("-1962082286", new Object[]{this, sQLiteStatement, messageModel});
            return;
        }
        sQLiteStatement.clearBindings();
        Long id = messageModel.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        sQLiteStatement.bindString(2, messageModel.getMessageId());
        sQLiteStatement.bindString(3, messageModel.getSessionId());
        sQLiteStatement.bindLong(4, messageModel.getSenderAccountType());
        String senderId = messageModel.getSenderId();
        if (senderId != null) {
            sQLiteStatement.bindString(5, senderId);
        }
        sQLiteStatement.bindLong(6, messageModel.getReceiverAccountType());
        String receiverId = messageModel.getReceiverId();
        if (receiverId != null) {
            sQLiteStatement.bindString(7, receiverId);
        }
        sQLiteStatement.bindLong(8, messageModel.getSendTime());
        sQLiteStatement.bindString(9, messageModel.getClientCode());
        sQLiteStatement.bindLong(10, messageModel.getServerId());
        sQLiteStatement.bindLong(11, messageModel.getStatus());
        String summary = messageModel.getSummary();
        if (summary != null) {
            sQLiteStatement.bindString(12, summary);
        }
        sQLiteStatement.bindLong(13, messageModel.getType());
        ChatMessageBody body = messageModel.getBody();
        if (body != null) {
            sQLiteStatement.bindString(14, this.bodyConverter.convertToDatabaseValue(body));
        }
        Map<String, String> ext = messageModel.getExt();
        if (ext != null) {
            sQLiteStatement.bindString(15, this.extConverter.convertToDatabaseValue(ext));
        }
        sQLiteStatement.bindLong(16, messageModel.getCreateTime());
        sQLiteStatement.bindLong(17, messageModel.getModifyTime());
        sQLiteStatement.bindLong(18, messageModel.getServerTime());
        sQLiteStatement.bindLong(19, messageModel.getTemplateType());
        sQLiteStatement.bindLong(20, messageModel.getCardType());
        String desc = messageModel.getDesc();
        if (desc != null) {
            sQLiteStatement.bindString(21, desc);
        }
        Map<String, String> localData = messageModel.getLocalData();
        if (localData != null) {
            sQLiteStatement.bindString(22, this.localDataConverter.convertToDatabaseValue(localData));
        }
        sQLiteStatement.bindLong(23, messageModel.getGenerateFromLocal() ? 1L : 0L);
        sQLiteStatement.bindLong(24, messageModel.getBurnable());
    }
}
