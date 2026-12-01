package com.taobao.message.ripple.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.extra.uc.v;
import aq0.a0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdPolicy;
import com.taobao.message.orm_common.model.OfficialMessageModelDao;
import com.taobao.tao.powermsg.outter.PowerMsg4WW;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SessionIdStore {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String IO = "im_sessionid_io";
    private static final String STATE = "im_sessionid_state";
    public static final List<String> TABLES = Collections.unmodifiableList(Arrays.asList("session", "message", OfficialMessageModelDao.TABLENAME));
    private Database database;
    private final String identifier;

    public interface Database {
        void begin() throws Exception;

        void end() throws Exception;

        void exec(String str, Object... objArr) throws Exception;

        List<String[]> query(String str, String... strArr) throws Exception;

        void success() throws Exception;
    }

    public static final class State {
        public int schema = 2;
        public String generation = "";
        public String mode = "PLAIN";
        public String requestKey = "";
        public String requestValue = "";
        public boolean initialized = true;
        public Map<String, String> archives = new LinkedHashMap();
    }

    public SessionIdStore(String str) {
        this.identifier = str;
    }

    private Database db() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277039047")) {
            return (Database) iSurgeon.surgeon$dispatch("-277039047", new Object[]{this});
        }
        if (this.database == null) {
            final SQLiteDatabase db = DatabaseManager.getInstance(this.identifier).getDb();
            if (db == null) {
                return null;
            }
            this.database = new Database() { // from class: com.taobao.message.ripple.db.SessionIdStore.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.ripple.db.SessionIdStore.Database
                public void begin() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "424213222")) {
                        iSurgeon2.surgeon$dispatch("424213222", new Object[]{this});
                    } else {
                        db.beginTransaction();
                    }
                }

                @Override // com.taobao.message.ripple.db.SessionIdStore.Database
                public void end() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1940294644")) {
                        iSurgeon2.surgeon$dispatch("1940294644", new Object[]{this});
                    } else {
                        db.endTransaction();
                    }
                }

                @Override // com.taobao.message.ripple.db.SessionIdStore.Database
                public void exec(String str, Object... objArr) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-38271459")) {
                        iSurgeon2.surgeon$dispatch("-38271459", new Object[]{this, str, objArr});
                    } else {
                        db.execSQL(str, objArr);
                    }
                }

                @Override // com.taobao.message.ripple.db.SessionIdStore.Database
                public List<String[]> query(String str, String... strArr) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1852776583")) {
                        return (List) iSurgeon2.surgeon$dispatch("-1852776583", new Object[]{this, str, strArr});
                    }
                    Cursor cursorRawQuery = db.rawQuery(str, strArr);
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorRawQuery.moveToNext()) {
                            int columnCount = cursorRawQuery.getColumnCount();
                            String[] strArr2 = new String[columnCount];
                            for (int i = 0; i < columnCount; i++) {
                                strArr2[i] = cursorRawQuery.isNull(i) ? null : cursorRawQuery.getString(i);
                            }
                            arrayList.add(strArr2);
                        }
                        return arrayList;
                    } finally {
                        cursorRawQuery.close();
                    }
                }

                @Override // com.taobao.message.ripple.db.SessionIdStore.Database
                public void success() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2145814836")) {
                        iSurgeon2.surgeon$dispatch("-2145814836", new Object[]{this});
                    } else {
                        db.setTransactionSuccessful();
                    }
                }
            };
        }
        return this.database;
    }

    private Map<String, List<String[]>> definitions() throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150252457")) {
            return (Map) iSurgeon.surgeon$dispatch("-1150252457", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : TABLES) {
            if (!exists(str)) {
                return null;
            }
            List<String[]> listQuery = db().query("SELECT type,name,sql FROM sqlite_master WHERE tbl_name=? AND type IN ('table','index','trigger')", str);
            Iterator<String[]> it = listQuery.iterator();
            while (it.hasNext()) {
                if ("trigger".equals(it.next()[0])) {
                    return null;
                }
            }
            linkedHashMap.put(str, listQuery);
        }
        for (String[] strArr : db().query("SELECT type,name,sql FROM sqlite_master WHERE type IN ('table','view','trigger')", new String[0])) {
            if ("table".equals(strArr[0])) {
                for (String[] strArr2 : db().query(a0.b(new StringBuilder("PRAGMA foreign_key_list("), quote(strArr[1]), ")"), new String[0])) {
                    List<String> list = TABLES;
                    if (list.contains(strArr[1]) || list.contains(strArr2[2])) {
                        return null;
                    }
                }
            } else {
                for (String str2 : TABLES) {
                    String str3 = strArr[2];
                    if (str3 != null) {
                        if (str3.toLowerCase(Locale.US).matches("(?s).*\\b" + str2 + "\\b.*")) {
                            return null;
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private boolean exists(String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-693409126") ? ((Boolean) iSurgeon.surgeon$dispatch("-693409126", new Object[]{this, str})).booleanValue() : !db().query("SELECT name FROM sqlite_master WHERE type='table' AND name=?", str).isEmpty();
    }

    private static State failed(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157640956")) {
            return (State) iSurgeon.surgeon$dispatch("157640956", new Object[]{str});
        }
        SessionIdDiagnostics.record(str, "ERROR");
        return null;
    }

    private boolean matches(State state, SessionIdPolicy sessionIdPolicy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686499594")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1686499594", new Object[]{this, state, sessionIdPolicy})).booleanValue();
        }
        return sessionIdPolicy.mode.name().equals(state.mode) && sessionIdPolicy.requestKey.equals(state.requestKey) && sessionIdPolicy.requestValue.equals(state.requestValue);
    }

    private void preserveUserData(String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1912269777")) {
            iSurgeon.surgeon$dispatch("1912269777", new Object[]{this, str});
            return;
        }
        db().exec("CREATE TABLE IF NOT EXISTS im_sessionid_drafts (target_id TEXT NOT NULL,target_type INTEGER NOT NULL,session_type INTEGER NOT NULL,draft TEXT,PRIMARY KEY(target_id,target_type,session_type))", new Object[0]);
        for (String[] strArr : db().query("SELECT TARGET_ACCOUNT_ID,TARGET_ACCOUNT_TYPE,TYPE,LOCAL_DATA FROM session WHERE LOCAL_DATA IS NOT NULL", new String[0])) {
            Map map = (Map) JSON.parseObject(strArr[3], Map.class);
            Object obj = map == null ? null : map.get("localDraft");
            String str2 = strArr[0];
            if (str2 != null && str2.length() > 0 && (obj instanceof String)) {
                db().exec("INSERT OR REPLACE INTO im_sessionid_drafts VALUES (?,?,?,?)", strArr[0], strArr[1], strArr[2], obj);
            }
        }
        db().exec("CREATE TABLE IF NOT EXISTS im_sessionid_pending_messages AS SELECT '' AS origin_generation,message.* FROM message WHERE 0", new Object[0]);
        db().exec("CREATE UNIQUE INDEX IF NOT EXISTS im_sessionid_pending_unique ON im_sessionid_pending_messages(origin_generation,_id)", new Object[0]);
        db().exec("INSERT OR IGNORE INTO im_sessionid_pending_messages SELECT ?,message.* FROM message WHERE STATUS IN (11,12,13)", str);
    }

    private static String quote(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-6424720")) {
            return (String) iSurgeon.surgeon$dispatch("-6424720", new Object[]{str});
        }
        return "\"" + str.replace("\"", "\"\"") + "\"";
    }

    private State read() throws Exception {
        JSONObject object;
        State state;
        String str;
        Map<String, String> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-623291527")) {
            return (State) iSurgeon.surgeon$dispatch("-623291527", new Object[]{this});
        }
        if (!exists(STATE)) {
            return new State();
        }
        List<String[]> listQuery = db().query("SELECT payload FROM im_sessionid_state WHERE id=1", new String[0]);
        if (listQuery.size() == 1 && (object = JSON.parseObject(listQuery.get(0)[0])) != null && object.containsKey("schema") && object.containsKey("initialized") && (object.get("initialized") instanceof Boolean) && (state = (State) object.toJavaObject(State.class)) != null && state.schema == 2 && (str = state.generation) != null && str.matches("[a-zA-Z0-9-]{1,64}") && (map = state.archives) != null) {
            int size = map.size();
            List<String> list = TABLES;
            if (size == list.size() && ("PLAIN".equals(state.mode) || "CIPHER".equals(state.mode))) {
                HashMap map2 = new HashMap();
                map2.put("requestKey_ae_v2", state.requestKey);
                map2.put("requestValue_ae_v2", state.requestValue);
                SessionIdPolicy sessionIdPolicyFromOrange = SessionIdPolicy.fromOrange(map2);
                if (sessionIdPolicyFromOrange.status == SessionIdPolicy.Status.AVAILABLE && sessionIdPolicyFromOrange.mode.name().equals(state.mode)) {
                    for (String str2 : list) {
                        String str3 = state.archives.get(str2);
                        if (str3 != null) {
                            StringBuilder sbB = v.b(str2, "_legacy_(plain|cipher)_");
                            sbB.append(state.generation.replace("-", ""));
                            if (!str3.matches(sbB.toString()) || !exists(str2) || !exists(str3)) {
                            }
                        }
                        return null;
                    }
                    return state;
                }
            }
        }
        return null;
    }

    private void restoreUserDrafts() throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1984753591")) {
            iSurgeon.surgeon$dispatch("1984753591", new Object[]{this});
            return;
        }
        for (String[] strArr : db().query("SELECT s.SESSION_ID,s.LOCAL_DATA,d.draft,d.target_id,d.target_type,d.session_type FROM session s JOIN im_sessionid_drafts d ON s.TARGET_ACCOUNT_ID=d.target_id AND s.TARGET_ACCOUNT_TYPE=d.target_type AND s.TYPE=d.session_type", new String[0])) {
            String str = strArr[1];
            Map map = str == null ? new HashMap() : (Map) JSON.parseObject(str, Map.class);
            if (map == null) {
                map = new HashMap();
            }
            if (!map.containsKey("localDraft")) {
                map.put("localDraft", strArr[2]);
                db().exec("UPDATE session SET LOCAL_DATA=? WHERE SESSION_ID=?", JSON.toJSONString(map), strArr[0]);
            }
            db().exec("DELETE FROM im_sessionid_drafts WHERE target_id=? AND target_type=? AND session_type=?", strArr[3], strArr[4], strArr[5]);
        }
    }

    private void write(State state) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "74175156")) {
            iSurgeon.surgeon$dispatch("74175156", new Object[]{this, state});
        } else {
            db().exec("INSERT OR REPLACE INTO im_sessionid_state (id,payload) VALUES (1,?)", JSON.toJSONString(state));
        }
    }

    public State inspect() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803679349")) {
            return (State) iSurgeon.surgeon$dispatch("803679349", new Object[]{this});
        }
        try {
            String str = this.identifier;
            if (str != null && str.length() != 0 && db() != null) {
                State state = read();
                return state == null ? failed("store_inspect") : state;
            }
            return failed("store_inspect");
        } catch (Exception e) {
            SessionIdDiagnostics.exception("store_inspect", e, true);
            return null;
        }
    }

    public boolean markInitialized(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2067465353")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2067465353", new Object[]{this, str})).booleanValue();
        }
        try {
            State stateInspect = inspect();
            if (stateInspect != null && str != null && str.length() != 0 && str.equals(stateInspect.generation)) {
                db().begin();
                try {
                    restoreUserDrafts();
                    stateInspect.initialized = true;
                    write(stateInspect);
                    db().success();
                    db().end();
                    SessionIdDiagnostics.record("store_complete", "SUCCESS");
                    return true;
                } catch (Throwable th) {
                    db().end();
                    throw th;
                }
            }
            failed("store_complete_identity");
            return false;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("store_complete", e, true);
            return false;
        }
    }

    public State prepare(SessionIdPolicy sessionIdPolicy, List<String> list) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541636241")) {
            return (State) iSurgeon.surgeon$dispatch("541636241", new Object[]{this, sessionIdPolicy, list});
        }
        if (sessionIdPolicy != null && sessionIdPolicy.status == SessionIdPolicy.Status.AVAILABLE && list != null) {
            Object obj = null;
            if (!list.contains(null)) {
                State stateInspect = inspect();
                if (stateInspect == null) {
                    return null;
                }
                if (matches(stateInspect, sessionIdPolicy)) {
                    SessionIdDiagnostics.detail("table_reuse", "SUCCESS", "复用现有数据表，不重复重建", new Object[]{"datasetMode", stateInspect.mode, "initialized", Boolean.valueOf(stateInspect.initialized), "tables", TABLES});
                    return stateInspect;
                }
                State state = new State();
                state.generation = UUID.randomUUID().toString();
                state.mode = sessionIdPolicy.mode.name();
                state.requestKey = sessionIdPolicy.requestKey;
                state.requestValue = sessionIdPolicy.requestValue;
                state.initialized = false;
                try {
                    Map<String, List<String[]>> mapDefinitions = definitions();
                    if (mapDefinitions == null) {
                        try {
                            return failed("store_schema_unsupported");
                        } catch (Exception e) {
                            e = e;
                        }
                    } else {
                        try {
                            db().begin();
                            try {
                                preserveUserData(state.generation);
                                for (String str : TABLES) {
                                    for (String[] strArr : db().query("SELECT DISTINCT SESSION_ID FROM " + quote(str), new String[0])) {
                                        if (strArr[0] != null) {
                                            db().exec("DELETE FROM mixinbox WHERE \"KEY\"=?", strArr[0]);
                                        }
                                    }
                                }
                                Iterator<String> it = list.iterator();
                                while (it.hasNext()) {
                                    db().exec("DELETE FROM mixinbox WHERE \"KEY\"=?", it.next());
                                }
                                for (String str2 : TABLES) {
                                    String str3 = str2 + "_legacy_" + stateInspect.mode.toLowerCase(Locale.US) + "_" + state.generation.replace("-", "");
                                    state.archives.put(str2, str3);
                                    List<String[]> list2 = mapDefinitions.get(str2);
                                    for (String[] strArr2 : list2) {
                                        Object obj2 = obj;
                                        try {
                                            if (PowerMsg4WW.KEY_INDEX.equals(strArr2[0]) && strArr2[2] != null) {
                                                Database databaseDb = db();
                                                StringBuilder sb = new StringBuilder();
                                                try {
                                                    sb.append("DROP INDEX ");
                                                    sb.append(quote(strArr2[1]));
                                                    databaseDb.exec(sb.toString(), new Object[0]);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    db().end();
                                                    throw th;
                                                }
                                            }
                                            obj = obj2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            db().end();
                                            throw th;
                                        }
                                    }
                                    Object obj3 = obj;
                                    db().exec("ALTER TABLE " + quote(str2) + " RENAME TO " + quote(str3), new Object[0]);
                                    for (String[] strArr3 : list2) {
                                        if ("table".equals(strArr3[0])) {
                                            db().exec(strArr3[2], new Object[0]);
                                        }
                                    }
                                    for (String[] strArr4 : list2) {
                                        if (PowerMsg4WW.KEY_INDEX.equals(strArr4[0]) && strArr4[2] != null) {
                                            db().exec(strArr4[2], new Object[0]);
                                        }
                                    }
                                    obj = obj3;
                                }
                                db().exec("CREATE TABLE IF NOT EXISTS im_sessionid_state (id INTEGER PRIMARY KEY,payload TEXT NOT NULL)", new Object[0]);
                                db().exec("CREATE TABLE IF NOT EXISTS im_sessionid_io (table_name TEXT PRIMARY KEY,write_ok INTEGER NOT NULL DEFAULT 0,read_ok INTEGER NOT NULL DEFAULT 0)", new Object[0]);
                                db().exec("DELETE FROM im_sessionid_io", new Object[0]);
                                write(state);
                                db().success();
                                db().end();
                                SessionIdDiagnostics.record("table_prepare", "SUCCESS");
                                SessionIdDiagnostics.detail("table_switch_committed", "SUCCESS", "换表事务完成，旧表保留归档，新表继续使用原表名", new Object[]{"oldMode", stateInspect.mode, "newMode", state.mode, "generation", state.generation, "activeTables", TABLES, "archives", state.archives});
                                return state;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                SessionIdDiagnostics.exception("table_prepare", e, true);
                return 0;
            }
        }
        return failed("store_prepare_argument");
    }

    public void probeReads(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1935262139")) {
            iSurgeon.surgeon$dispatch("-1935262139", new Object[]{this, str});
            return;
        }
        for (String str2 : TABLES) {
            try {
                db().query("SELECT SESSION_ID FROM " + quote(str2) + " LIMIT 1", new String[0]);
                recordIo(str, str2, false);
            } catch (Exception e) {
                SessionIdDiagnostics.exception("store_read_probe", e, false);
            }
        }
    }

    public boolean recordIo(String str, String str2, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1213213005")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1213213005", new Object[]{this, str, str2, Boolean.valueOf(z)})).booleanValue();
        }
        try {
            State stateInspect = inspect();
            if (stateInspect != null && str != null && str.length() != 0 && str.equals(stateInspect.generation) && TABLES.contains(str2)) {
                db().exec("INSERT OR IGNORE INTO im_sessionid_io (table_name) VALUES (?)", str2);
                Database databaseDb = db();
                StringBuilder sb = new StringBuilder("UPDATE im_sessionid_io SET ");
                sb.append(z ? "write_ok" : "read_ok");
                sb.append("=1 WHERE table_name=?");
                databaseDb.exec(sb.toString(), str2);
                return true;
            }
            return false;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("store_io_record", e, false);
            return false;
        }
    }

    public boolean recordWrite(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1299625250")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1299625250", new Object[]{this, str})).booleanValue();
        }
        State stateInspect = inspect();
        return stateInspect != null && stateInspect.generation.length() > 0 && recordIo(stateInspect.generation, str, true);
    }

    public SessionIdStore(String str, Database database) {
        this.identifier = str;
        this.database = database;
    }
}
