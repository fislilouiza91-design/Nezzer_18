package org.android.agoo.message;

import ag0.i;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteClosable;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.taobao.windvane.extra.uc.m;
import android.text.TextUtils;
import androidx.appcompat.view.a;
import aq0.a0;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UTMini;
import d8.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageService {
    private static final String ACCS_SPACE_NAME = "accs_message";
    private static final String ADD_MESSAGE = "accs.add_agoo_message";
    private static final String BODY_CODE = "body_code";
    private static final String CREATE_TIME = "create_time";
    private static final String DATABASE_NAME = "message_accs_db";
    private static final int DATABASE_VERSION = 3;
    private static final String DEAL_MESSAGE = "accs.dealMessage";
    private static final String ID = "id";
    private static final String MESSAGE = "message";
    private static final String MESSAGE_TARGET_TIME = "target_time";
    private static final String MESSAGE_TARGET_TIME_INTERVAL = "interval";
    public static final String MSG_ACCS_NOTIFY_CLICK = "8";
    public static final String MSG_ACCS_NOTIFY_DISMISS = "9";
    public static final String MSG_ACCS_READY_REPORT = "4";
    public static final String MSG_DB_COMPLETE = "100";
    public static final String MSG_DB_NOTIFY_CLICK = "2";
    public static final String MSG_DB_NOTIFY_DISMISS = "3";
    public static final String MSG_DB_NOTIFY_REACHED = "1";
    public static final String MSG_DB_READY_REPORT = "0";
    private static final int NOTICE = 1;
    private static final String NOTIFY = "notify";
    private static final String REPORT = "report";
    private static final String SPACE_NAME = "message";
    private static final String STATE = "state";
    private static final String TAG = "MessageService";
    private static final String TYPE = "type";
    private static Context mContext;
    private static Map<String, Integer> messageStores;
    private volatile SQLiteOpenHelper sqliteOpenHelper = null;

    public static class MessageDBHelper extends SQLiteOpenHelper {
        public MessageDBHelper(Context context) {
            super(context, MessageService.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 3);
        }

        private String createmMessageTableSQL() {
            return "create table accs_message(id text UNIQUE not null,state text,message text,create_time date);";
        }

        private String getCreateBodyCodeIndexSQL() {
            return "CREATE INDEX body_code_index ON message(body_code)";
        }

        private String getCreateIdIndexSQL() {
            return "CREATE INDEX id_index ON message(id)";
        }

        private String getCreateTableSQL() {
            return "create table message(id text UNIQUE not null,state integer,body_code integer,report long,target_time long,interval integer,type text,message text,notify integer,create_time date);";
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), 102400)) {
                return super.getWritableDatabase();
            }
            return null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL(getCreateTableSQL());
                    sQLiteDatabase.execSQL(getCreateIdIndexSQL());
                    sQLiteDatabase.execSQL(getCreateBodyCodeIndexSQL());
                    sQLiteDatabase.execSQL(createmMessageTableSQL());
                } catch (Throwable th) {
                    ALog.e(MessageService.TAG, "messagedbhelper create", th, new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                } catch (Throwable th) {
                    try {
                        ALog.e(MessageService.TAG, "messagedbhelper create", th, new Object[0]);
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(createmMessageTableSQL());
                            return;
                        } catch (Throwable th2) {
                            ALog.e(MessageService.TAG, "MessageService onUpgrade is error", th2, new Object[0]);
                            return;
                        }
                    } catch (Throwable th3) {
                        try {
                            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                            sQLiteDatabase.execSQL(createmMessageTableSQL());
                        } catch (Throwable th4) {
                            ALog.e(MessageService.TAG, "MessageService onUpgrade is error", th4, new Object[0]);
                        }
                        throw th3;
                    }
                }
            }
            try {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                sQLiteDatabase.execSQL(createmMessageTableSQL());
            } catch (Throwable th5) {
                ALog.e(MessageService.TAG, "MessageService onUpgrade is error", th5, new Object[0]);
            }
        }
    }

    public static final boolean checkPackage(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(str, 0) != null;
        } catch (Throwable unused) {
        }
    }

    private MsgDO createMsg(String str, String str2) {
        boolean z;
        ALog.Level level = ALog.Level.I;
        if (ALog.isPrintLog(level)) {
            StringBuilder sbA = a.a("msgRecevie,message--->[", str, "],utdid=");
            sbA.append(AdapterUtilityImpl.getDeviceId(mContext));
            ALog.i(TAG, sbA.toString(), new Object[0]);
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "message==null");
            if (ALog.isPrintLog(level)) {
                ALog.i(TAG, "handleMessage message==null,utdid=" + AdapterUtilityImpl.getDeviceId(mContext), new Object[0]);
            }
            return null;
        }
        MsgDO msgDO = new MsgDO();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            new Bundle();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String string2 = jSONObject.getString("p");
                    String string3 = jSONObject.getString("i");
                    String string4 = jSONObject.getString("b");
                    long j = jSONObject.getLong("f");
                    if (!jSONObject.isNull("ext")) {
                        string = jSONObject.getString("ext");
                    }
                    msgDO.msgIds = string3;
                    msgDO.extData = string;
                    msgDO.messageSource = AgooConstants.MESSAGE_SOURCE_ACCS;
                    msgDO.type = "cache";
                    if (TextUtils.isEmpty(string4)) {
                        msgDO.errorCode = AgooConstants.ACK_BODY_NULL;
                    } else if (TextUtils.isEmpty(string2)) {
                        msgDO.errorCode = AgooConstants.ACK_PACK_NULL;
                    } else if (j == -1) {
                        msgDO.errorCode = AgooConstants.ACK_FLAG_NULL;
                    } else if (checkPackage(mContext, string2)) {
                        String string5 = getFlag(j, msgDO).getString(AgooConstants.MESSAGE_ENCRYPTED);
                        if (!mContext.getPackageName().equals(string2)) {
                            z = true;
                        } else if (TextUtils.equals(Integer.toString(0), string5) || TextUtils.equals(Integer.toString(4), string5)) {
                            z = false;
                        } else {
                            msgDO.errorCode = AgooConstants.ACK_PACK_ERROR;
                            ALog.e(TAG, "error encrypted: " + string5, new Object[0]);
                        }
                        msgDO.agooFlag = z;
                        if (!TextUtils.isEmpty(str2)) {
                            msgDO.msgStatus = str2;
                        }
                    } else {
                        ALog.d(TAG, "ondata checkpackage is del,pack=" + string2, new Object[0]);
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "deletePack", string2);
                        msgDO.removePacks = string2;
                    }
                }
            }
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e(TAG, b.a("createMsg is error,e: ", th), new Object[0]);
            }
        }
        return msgDO;
    }

    private static Bundle getFlag(long j, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb = new StringBuilder("");
                    sb.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb.toString());
                    if (charArray[6] == '1') {
                        bundle.putString("report", "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString("notify", "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt(AgooConstants.MESSAGE_POPUP, 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    private String getStackMsg(Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stringBuffer.append(stackTraceElement.toString());
                stringBuffer.append("\n");
            }
        }
        return stringBuffer.toString();
    }

    public void addAccsMessage(String str, String str2, String str3) {
        Throwable th;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(TAG, a0.b(i.c("addAccsMessage sqlite3--->[", str, ",message=", str2, ",state="), str3, "]"), new Object[0]);
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                        return;
                    }
                    return;
                }
                try {
                    Cursor cursorRawQuery = writableDatabase.rawQuery("select count(1) from accs_message where id = ?", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > 0) {
                        cursorRawQuery.close();
                        cursorRawQuery.close();
                        writableDatabase.close();
                    } else {
                        writableDatabase.execSQL("INSERT INTO accs_message VALUES(?,?,?,date('now'))", new Object[]{str, str3, str2});
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        writableDatabase.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, "addAccsMessage error,e--->[" + th + "],ex=" + getStackMsg(th), new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addAccsMessageFailed", th.toString());
                    } finally {
                        if (sQLiteDatabase != 0) {
                            sQLiteDatabase.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void addMessage(String str, String str2, String str3, int i) {
        addMessage(str, str2, str3, 1, -1L, -1, i);
    }

    public void deleteCacheMessage() {
        SQLiteClosable sQLiteClosable = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } else {
                    writableDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                    writableDatabase.execSQL("delete from accs_message where create_time< date('now','-1 day') ");
                    writableDatabase.close();
                }
            } catch (Throwable th) {
                try {
                    ALog.e(TAG, "deleteCacheMessage sql Throwable", th, new Object[0]);
                    if (0 != 0) {
                        sQLiteClosable.close();
                    }
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            sQLiteClosable.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0141 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #4 {all -> 0x0159, blocks: (B:67:0x0139, B:69:0x0141), top: B:103:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0164 A[DONT_GENERATE, DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0166 A[Catch: all -> 0x0162, DONT_GENERATE, TRY_LEAVE, TryCatch #0 {all -> 0x0162, blocks: (B:74:0x015e, B:78:0x0166), top: B:95:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:95:0x015e A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0141, please report this as an issue */
    public ArrayList<MsgDO> getUnReportMsg() {
        Cursor cursor;
        ArrayList<MsgDO> arrayList;
        SQLiteDatabase sQLiteDatabase;
        boolean zIsPrintLog;
        Cursor cursor2;
        String str;
        try {
            SQLiteDatabase readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
            if (readableDatabase == null) {
                if (readableDatabase != null) {
                    try {
                        readableDatabase.close();
                        return null;
                    } catch (Throwable th) {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, b.a("getUnReportMsg close cursor or db, e: ", th), new Object[0]);
                        }
                    }
                }
                return null;
            }
            try {
                arrayList = new ArrayList<>();
                try {
                    Cursor cursorRawQuery = readableDatabase.rawQuery("select * from accs_message where state = ? or state = ? or state = ?", new String[]{"0", "2", MSG_DB_NOTIFY_DISMISS});
                    if (cursorRawQuery != null) {
                        try {
                            int columnIndex = cursorRawQuery.getColumnIndex("id");
                            int columnIndex2 = cursorRawQuery.getColumnIndex(STATE);
                            int columnIndex3 = cursorRawQuery.getColumnIndex("message");
                            int columnIndex4 = cursorRawQuery.getColumnIndex("create_time");
                            while (cursorRawQuery.moveToNext() && !TextUtils.isEmpty(cursorRawQuery.getString(columnIndex3))) {
                                String string = cursorRawQuery.getString(columnIndex2);
                                String string2 = cursorRawQuery.getString(columnIndex3);
                                if (ALog.isPrintLog(ALog.Level.I)) {
                                    StringBuilder sb = new StringBuilder();
                                    sQLiteDatabase = readableDatabase;
                                    try {
                                        sb.append("state: ");
                                        sb.append(string);
                                        sb.append(" ,cursor.message:");
                                        sb.append(string2);
                                        sb.append(" ,cursor.id:");
                                        sb.append(cursorRawQuery.getString(columnIndex));
                                        sb.append(" ,cursor.time:");
                                        sb.append(cursorRawQuery.getString(columnIndex4));
                                        cursor2 = cursorRawQuery;
                                        try {
                                            ALog.i(TAG, sb.toString(), new Object[0]);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor = cursor2;
                                            try {
                                                if (ALog.isPrintLog(ALog.Level.E)) {
                                                    ALog.e(TAG, "getUnReportMsg, e: " + th, new Object[0]);
                                                }
                                                if (cursor != null) {
                                                    try {
                                                    } catch (Throwable th3) {
                                                        if (zIsPrintLog) {
                                                            ALog.e(TAG, b.a("getUnReportMsg close cursor or db, e: ", th3), new Object[0]);
                                                        }
                                                    }
                                                }
                                                return arrayList;
                                            } finally {
                                                if (cursor != null) {
                                                    try {
                                                        cursor.close();
                                                    } catch (Throwable th4) {
                                                        if (ALog.isPrintLog(ALog.Level.E)) {
                                                            ALog.e(TAG, b.a("getUnReportMsg close cursor or db, e: ", th4), new Object[0]);
                                                        }
                                                    }
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        cursor2 = cursorRawQuery;
                                        cursor = cursor2;
                                        if (ALog.isPrintLog(ALog.Level.E)) {
                                            ALog.e(TAG, "getUnReportMsg, e: " + th, new Object[0]);
                                        }
                                        return arrayList;
                                    }
                                } else {
                                    sQLiteDatabase = readableDatabase;
                                    cursor2 = cursorRawQuery;
                                }
                                if (TextUtils.equals("0", string)) {
                                    str = MSG_ACCS_READY_REPORT;
                                } else if (TextUtils.equals("2", string)) {
                                    str = MSG_ACCS_NOTIFY_CLICK;
                                } else {
                                    str = TextUtils.equals(MSG_DB_NOTIFY_DISMISS, string) ? MSG_ACCS_NOTIFY_DISMISS : null;
                                }
                                new MsgDO();
                                if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(str)) {
                                    MsgDO msgDOCreateMsg = createMsg(string2, str);
                                    msgDOCreateMsg.messageSource = "cache";
                                    arrayList.add(msgDOCreateMsg);
                                }
                                readableDatabase = sQLiteDatabase;
                                cursorRawQuery = cursor2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            sQLiteDatabase = readableDatabase;
                        }
                    }
                    SQLiteDatabase sQLiteDatabase2 = readableDatabase;
                    Cursor cursor3 = cursorRawQuery;
                    if (cursor3 != null) {
                        try {
                            cursor3.close();
                        } catch (Throwable th7) {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.e(TAG, b.a("getUnReportMsg close cursor or db, e: ", th7), new Object[0]);
                            }
                        }
                    }
                    sQLiteDatabase2.close();
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteDatabase = readableDatabase;
                    cursor = null;
                }
            } catch (Throwable th9) {
                th = th9;
                sQLiteDatabase = readableDatabase;
                cursor = null;
                arrayList = null;
            }
            return arrayList;
        } catch (Throwable th10) {
            th = th10;
            cursor = null;
            arrayList = null;
            sQLiteDatabase = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:33:0x0068, B:35:0x006d), top: B:41:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean hasMessageDuplicate(String str) {
        SQLiteDatabase readableDatabase;
        boolean z;
        Cursor cursorRawQuery = null;
        boolean z2 = false;
        try {
            if (messageStores.containsKey(str)) {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e(TAG, "hasMessageDuplicate,msgid=" + str, new Object[0]);
                }
                z = true;
            } else {
                z = false;
            }
            try {
                readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
                if (readableDatabase == null) {
                    if (readableDatabase != null) {
                        try {
                            readableDatabase.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return z;
                }
                try {
                    cursorRawQuery = readableDatabase.rawQuery("select count(1) from message where id = ?", new String[]{str});
                    boolean z3 = (cursorRawQuery == null || !cursorRawQuery.moveToFirst() || cursorRawQuery.getInt(0) <= 0) ? z : true;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable unused2) {
                            return z3;
                        }
                    }
                    readableDatabase.close();
                    return z3;
                } catch (Throwable unused3) {
                    z2 = z;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            if (readableDatabase != null) {
                                readableDatabase.close();
                            }
                        } catch (Throwable unused4) {
                            return z2;
                        }
                    } else if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                    return z2;
                }
            } catch (Throwable unused5) {
                z2 = z;
                readableDatabase = null;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                } else if (readableDatabase != null) {
                    readableDatabase.close();
                }
                return z2;
            }
        } catch (Throwable unused6) {
        }
    }

    public void init(Context context) {
        messageStores = new HashMap();
        mContext = context;
        this.sqliteOpenHelper = new MessageDBHelper(context);
    }

    public void updateAccsMessage(String str, String str2) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(TAG, m.a("updateAccsMessage sqlite3--->[", str, ",state=", str2, "]"), new Object[0]);
        }
        SQLiteClosable sQLiteClosable = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                } else {
                    if (TextUtils.equals(str2, "1")) {
                        writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ? and state = ?", new Object[]{str2, str, "0"});
                    } else {
                        writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ?", new Object[]{str2, str});
                    }
                    writableDatabase.close();
                }
            }
        } catch (Throwable th) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e(TAG, "updateAccsMessage error,e--->[" + th + "],ex=" + th.getStackTrace().toString(), new Object[0]);
                }
                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "updateAccsMessageFailed", th.toString());
            } finally {
                if (0 != 0) {
                    sQLiteClosable.close();
                }
            }
        }
    }

    private void addMessage(String str, String str2, String str3, int i, long j, int i2, int i3) {
        int iHashCode;
        String str4;
        ALog.d(TAG, android.taobao.windvane.extra.uc.i.b("add sqlite3--->[", str, "]"), new Object[0]);
        SQLiteClosable sQLiteClosable = null;
        try {
            String str5 = "";
            if (TextUtils.isEmpty(str2)) {
                str4 = "";
                iHashCode = -1;
            } else {
                iHashCode = str2.hashCode();
                str4 = str2;
            }
            if (!TextUtils.isEmpty(str3)) {
                str5 = str3;
            }
            if (!messageStores.containsKey(str)) {
                messageStores.put(str, Integer.valueOf(iHashCode));
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i(TAG, "addMessage,messageId=" + str + ",messageStores＝" + messageStores.toString(), new Object[0]);
                }
            }
            try {
                SQLiteDatabase writableDatabase = this.sqliteOpenHelper.getWritableDatabase();
                if (writableDatabase != null) {
                    writableDatabase.execSQL("INSERT INTO message VALUES(?,?,?,?,?,?,?,?,?,date('now'))", new Object[]{str, Integer.valueOf(i), Integer.valueOf(iHashCode), 0, Long.valueOf(j), Integer.valueOf(i2), str5, str4, Integer.valueOf(i3)});
                    try {
                        writableDatabase.close();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                    }
                } else {
                    if (writableDatabase == null) {
                        return;
                    }
                    try {
                        writableDatabase.close();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.e(TAG, "addMessage error,e--->[" + th + "]", new Object[0]);
                    }
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageFailed", th.toString());
                    if (0 == 0) {
                        return;
                    }
                    try {
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e(TAG, "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                    }
                } finally {
                    if (0 != 0) {
                        try {
                            sQLiteClosable.close();
                        } catch (Throwable th5) {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.e(TAG, "addMessage,db.close(),error,e--->[" + th5 + "]", new Object[0]);
                            }
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ADD_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "addMessageDBcloseFailed", th5.toString());
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        UTMini uTMini = UTMini.getInstance();
        String deviceId = AdapterUtilityImpl.getDeviceId(mContext);
        String str6 = "addMessageDBcloseFailed";
        String string = th.toString();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0087 A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #2 {all -> 0x008a, blocks: (B:35:0x0082, B:37:0x0087), top: B:47:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean hasMessageDuplicate(String str, int i) {
        SQLiteDatabase readableDatabase;
        boolean z;
        Cursor cursorRawQuery = null;
        boolean z2 = false;
        try {
            if (messageStores.containsKey(str) && messageStores.containsValue(Integer.valueOf(i))) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i(TAG, "addMessage,messageStores hasMessageDuplicate,msgid=" + str, new Object[0]);
                }
                z = true;
            } else {
                z = false;
            }
            try {
                readableDatabase = this.sqliteOpenHelper.getReadableDatabase();
                if (readableDatabase == null) {
                    if (readableDatabase != null) {
                        try {
                            readableDatabase.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return z;
                }
                try {
                    cursorRawQuery = readableDatabase.rawQuery("select count(1) from message where id = ? and body_code=? create_time< date('now','-1 day')", new String[]{str, "" + i});
                    boolean z3 = (cursorRawQuery == null || !cursorRawQuery.moveToFirst() || cursorRawQuery.getInt(0) <= 0) ? z : true;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable unused2) {
                            return z3;
                        }
                    }
                    readableDatabase.close();
                    return z3;
                } catch (Throwable unused3) {
                    z2 = z;
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                            if (readableDatabase != null) {
                                readableDatabase.close();
                            }
                        } catch (Throwable unused4) {
                            return z2;
                        }
                    } else if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                    return z2;
                }
            } catch (Throwable unused5) {
                z2 = z;
                readableDatabase = null;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                } else if (readableDatabase != null) {
                    readableDatabase.close();
                }
                return z2;
            }
        } catch (Throwable unused6) {
        }
    }
}
