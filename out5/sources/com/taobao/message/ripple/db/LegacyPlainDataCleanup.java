package com.taobao.message.ripple.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.extra.uc.i;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdMigrationTracker;
import com.taobao.message.orm_common.model.OfficialMessageModelDao;
import com.taobao.message.orm_common.model.OfficialTabModelDao;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class LegacyPlainDataCleanup {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int CLEANED = 1;
    public static final int DONE = 3;
    public static final int NONE = 0;
    public static final int PREPARED = 2;
    private static final String STATE = "im_legacy_plain_recovery";
    private final Database db;

    public interface Database {
        void begin() throws Exception;

        void end() throws Exception;

        void exec(String str) throws Exception;

        List<String[]> query(String str) throws Exception;

        void success() throws Exception;
    }

    public LegacyPlainDataCleanup(String str) {
        final SQLiteDatabase db = DatabaseManager.getInstance(str).getDb();
        this.db = new Database() { // from class: com.taobao.message.ripple.db.LegacyPlainDataCleanup.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.message.ripple.db.LegacyPlainDataCleanup.Database
            public void begin() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1878691409")) {
                    iSurgeon.surgeon$dispatch("-1878691409", new Object[]{this});
                } else {
                    db.beginTransaction();
                }
            }

            @Override // com.taobao.message.ripple.db.LegacyPlainDataCleanup.Database
            public void end() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1485561603")) {
                    iSurgeon.surgeon$dispatch("-1485561603", new Object[]{this});
                } else {
                    db.endTransaction();
                }
            }

            @Override // com.taobao.message.ripple.db.LegacyPlainDataCleanup.Database
            public void exec(String str2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "986859755")) {
                    iSurgeon.surgeon$dispatch("986859755", new Object[]{this, str2});
                } else {
                    db.execSQL(str2);
                }
            }

            @Override // com.taobao.message.ripple.db.LegacyPlainDataCleanup.Database
            public List<String[]> query(String str2) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "151230477")) {
                    return (List) iSurgeon.surgeon$dispatch("151230477", new Object[]{this, str2});
                }
                Cursor cursorRawQuery = db.rawQuery(str2, null);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        int columnCount = cursorRawQuery.getColumnCount();
                        String[] strArr = new String[columnCount];
                        for (int i = 0; i < columnCount; i++) {
                            strArr[i] = cursorRawQuery.getString(i);
                        }
                        arrayList.add(strArr);
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            }

            @Override // com.taobao.message.ripple.db.LegacyPlainDataCleanup.Database
            public void success() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "965959509")) {
                    iSurgeon.surgeon$dispatch("965959509", new Object[]{this});
                } else {
                    db.setTransactionSuccessful();
                }
            }
        };
    }

    private void cleanExistingTablesInTransaction() throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370733247")) {
            iSurgeon.surgeon$dispatch("1370733247", new Object[]{this});
            return;
        }
        this.db.begin();
        try {
            if (exists("session")) {
                this.db.exec("CREATE TABLE im_legacy_plain_session_backup AS SELECT * FROM session WHERE LOCAL_DATA IS NOT NULL");
            }
            if (exists("message")) {
                this.db.exec("CREATE TABLE im_legacy_plain_pending_backup AS SELECT * FROM message WHERE STATUS IN (11,12,13)");
            }
            String[] strArr = {OfficialMessageModelDao.TABLENAME, OfficialTabModelDao.TABLENAME, "message", "session"};
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (exists(str)) {
                    this.db.exec("DELETE FROM " + str);
                }
            }
            this.db.exec("CREATE TABLE im_legacy_plain_recovery (id INTEGER PRIMARY KEY,phase INTEGER NOT NULL)");
            this.db.exec("INSERT INTO im_legacy_plain_recovery VALUES (1,1)");
            this.db.success();
        } finally {
            this.db.end();
        }
    }

    private boolean exists(String str) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1003208975") ? ((Boolean) iSurgeon.surgeon$dispatch("-1003208975", new Object[]{this, str})).booleanValue() : !this.db.query(i.b("SELECT name FROM sqlite_master WHERE type='table' AND name='", str, "'")).isEmpty();
    }

    private void logTableCounts(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023077307")) {
            iSurgeon.surgeon$dispatch("1023077307", new Object[]{this, str});
            return;
        }
        try {
            if (Log.isLoggable("IMFlowLog", 3)) {
                String[] strArr = {"session", "message", OfficialMessageModelDao.TABLENAME, OfficialTabModelDao.TABLENAME};
                for (int i = 0; i < 4; i++) {
                    String str2 = strArr[i];
                    List<String[]> listQuery = this.db.query("SELECT COUNT(*) FROM " + str2);
                    SessionIdDiagnostics.detail("legacy_plain_table_rows", "OBSERVED", "活动表清理前后行数；不包含 legacy 归档表和草稿备份", new Object[]{TLogEventConst.PARAM_UPLOAD_STAGE, str, "table", str2, "rows", listQuery.isEmpty() ? "UNKNOWN" : listQuery.get(0)[0]});
                }
            }
        } catch (Exception e) {
            SessionIdDiagnostics.exception("legacy_plain_table_rows", e, false);
        }
    }

    public boolean clean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "799945990") ? ((Boolean) iSurgeon.surgeon$dispatch("799945990", new Object[]{this})).booleanValue() : clean(null);
    }

    public boolean mark(int i) {
        JSONObject object;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254934773")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("254934773", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        try {
            int iPhase = phase();
            if (iPhase != i && iPhase != 3) {
                if ((iPhase == 1 && i == 2) || (iPhase == 2 && i == 3)) {
                    this.db.begin();
                    if (i == 3) {
                        try {
                            if (!this.db.query("SELECT name FROM sqlite_master WHERE type='table' AND name='im_sessionid_state'").isEmpty()) {
                                List<String[]> listQuery = this.db.query("SELECT payload FROM im_sessionid_state WHERE id=1");
                                if (listQuery.size() != 1 || (object = JSON.parseObject(listQuery.get(0)[0])) == null) {
                                    Database database = this.db;
                                    database.end();
                                    return false;
                                }
                                object.put("mode", "PLAIN");
                                object.put("initialized", Boolean.TRUE);
                                object.put("requestKey", "");
                                object.put("requestValue", "");
                                this.db.exec("UPDATE im_sessionid_state SET payload='" + object.toJSONString().replace("'", "''") + "' WHERE id=1");
                            }
                        } catch (Throwable th) {
                            this.db.end();
                            throw th;
                        }
                    }
                    this.db.exec("UPDATE im_legacy_plain_recovery SET phase=" + i + " WHERE id=1 AND phase=" + iPhase);
                    this.db.success();
                    this.db.end();
                    return phase() == i;
                }
                return false;
            }
            return true;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("legacy_plain_checkpoint", e, true);
            return false;
        }
    }

    public int phase() {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1666532221")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1666532221", new Object[]{this})).intValue();
        }
        try {
            if (this.db.query("SELECT name FROM sqlite_master WHERE type='table' AND name='im_legacy_plain_recovery'").isEmpty()) {
                return 0;
            }
            List<String[]> listQuery = this.db.query("SELECT phase FROM im_legacy_plain_recovery WHERE id=1");
            if (listQuery.size() == 1 && (i = Integer.parseInt(listQuery.get(0)[0])) >= 1 && i <= 3) {
                return i;
            }
            return -1;
        } catch (Exception e) {
            SessionIdDiagnostics.exception("legacy_plain_inspect", e, true);
            return -1;
        }
    }

    public boolean clean(SessionIdMigrationTracker sessionIdMigrationTracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1599936148")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1599936148", new Object[]{this, sessionIdMigrationTracker})).booleanValue();
        }
        int iPhase = phase();
        SessionIdDiagnostics.detail("legacy_plain_clean_admission", "CHECK", "检查是否执行清表；已有检查点时不重复清理", new Object[]{"phase", Integer.valueOf(iPhase)});
        if (iPhase < 0) {
            return false;
        }
        if (iPhase != 0) {
            SessionIdDiagnostics.detail("legacy_plain_clean_admission", "SKIPPED", "已清理或已完成，保留后续重新拉取的数据", new Object[]{"phase", Integer.valueOf(iPhase)});
            return true;
        }
        logTableCounts("BEFORE_DELETE");
        try {
            this.db.begin();
            try {
                this.db.exec("CREATE TABLE im_legacy_plain_session_backup AS SELECT * FROM session WHERE LOCAL_DATA IS NOT NULL");
                this.db.exec("CREATE TABLE im_legacy_plain_pending_backup AS SELECT * FROM message WHERE STATUS IN (11,12,13)");
                this.db.exec("DELETE FROM official_message");
                this.db.exec("DELETE FROM official_tab");
                this.db.exec("DELETE FROM message");
                this.db.exec("DELETE FROM session");
                this.db.exec("CREATE TABLE im_legacy_plain_recovery (id INTEGER PRIMARY KEY,phase INTEGER NOT NULL)");
                this.db.exec("INSERT INTO im_legacy_plain_recovery VALUES (1,1)");
                this.db.success();
                this.db.end();
            } catch (Throwable th) {
                this.db.end();
                throw th;
            }
        } catch (Exception e) {
            SessionIdDiagnostics.exception("legacy_plain_clean", e, true);
            SessionIdDiagnostics.detail("legacy_plain_clean_error", "ERROR", "清表事务失败的异常信息", new Object[]{"exceptionType", e.getClass().getName(), TLogEventConst.PARAM_UPLOAD_REASON, String.valueOf(e.getMessage())});
            try {
                cleanExistingTablesInTransaction();
                SessionIdDiagnostics.record("legacy_plain_clean_guarded", "SUCCESS");
            } catch (Exception e2) {
                SessionIdDiagnostics.exception("legacy_plain_clean_guarded", e2, true);
                SessionIdDiagnostics.detail("legacy_plain_clean_guarded_error", "ERROR", "跳过缺失表重试仍失败的异常信息", new Object[]{"exceptionType", e2.getClass().getName(), TLogEventConst.PARAM_UPLOAD_REASON, String.valueOf(e2.getMessage())});
                if (sessionIdMigrationTracker != null) {
                    sessionIdMigrationTracker.cleanup(false, e2);
                }
                return false;
            }
        }
        SessionIdDiagnostics.record("legacy_plain_clean", "SUCCESS");
        logTableCounts("AFTER_COMMIT");
        if (sessionIdMigrationTracker != null) {
            sessionIdMigrationTracker.cleanup(true, (Exception) null);
        }
        return true;
    }

    public LegacyPlainDataCleanup(Database database) {
        this.db = database;
    }
}
