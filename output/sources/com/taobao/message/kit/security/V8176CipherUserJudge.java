package com.taobao.message.kit.security;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class V8176CipherUserJudge {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String CHECK_TABLE = "legacy_cipher_check_v1";

    private V8176CipherUserJudge() {
    }

    private static int countSessionTables(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472700747")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1472700747", new Object[]{sQLiteDatabase})).intValue();
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type='table' AND name LIKE 'session%'", null);
                int i12 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
                try {
                    cursorRawQuery.close();
                    return i12;
                } catch (Exception e12) {
                    SessionIdDiagnostics.exception("legacy_cipher_cursor_close", e12, false);
                    return i12;
                }
            } catch (Throwable th2) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception e13) {
                        SessionIdDiagnostics.exception("legacy_cipher_cursor_close", e13, false);
                    }
                }
                throw th2;
            }
        } catch (Exception e14) {
            SessionIdDiagnostics.exception("legacy_cipher_tables", e14, false);
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e15) {
                    SessionIdDiagnostics.exception("legacy_cipher_cursor_close", e15, false);
                }
            }
            return 0;
        }
    }

    private static boolean exists(SQLiteDatabase sQLiteDatabase, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096756096")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2096756096", new Object[]{sQLiteDatabase, str})).booleanValue();
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
            boolean zMoveToFirst = cursorRawQuery.moveToFirst();
            try {
                cursorRawQuery.close();
                return zMoveToFirst;
            } catch (Exception e12) {
                SessionIdDiagnostics.exception("legacy_cipher_cursor_close", e12, false);
                return zMoveToFirst;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception e13) {
                    SessionIdDiagnostics.exception("legacy_cipher_cursor_close", e13, false);
                }
            }
            throw th2;
        }
    }

    public static boolean isCipherUser(SQLiteDatabase sQLiteDatabase) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "233690322")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("233690322", new Object[]{sQLiteDatabase})).booleanValue();
        }
        if (sQLiteDatabase == null) {
            SessionIdDiagnostics.detail("legacy_cipher_judge", "SKIPPED", "旧密文识别缺少账号数据库", new Object[0]);
            return false;
        }
        try {
            if (exists(sQLiteDatabase, "SELECT 1 FROM sqlite_master WHERE type='table' AND name='legacy_cipher_check_v1' LIMIT 1") && exists(sQLiteDatabase, "SELECT 1 FROM legacy_cipher_check_v1 WHERE id=1 LIMIT 1")) {
                SessionIdDiagnostics.detail("legacy_cipher_judge", "SKIPPED", "该账号旧密文检查已成功完成，无需重复扫描", "basis", "CHECK_COMPLETED");
                return false;
            }
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("legacy_cipher_check_read", e12, false);
        }
        int iCountSessionTables = countSessionTables(sQLiteDatabase);
        boolean zExists = iCountSessionTables > 1;
        long jNanoTime = System.nanoTime();
        if (iCountSessionTables == 1) {
            try {
                if (exists(sQLiteDatabase, "SELECT 1 FROM sqlite_master WHERE type='table' AND (name GLOB 'im_sessionid_*' OR name GLOB 'im_legacy_plain_*') LIMIT 1")) {
                    str = "NEW_CHAIN_TABLE_PRESENT";
                } else if (exists(sQLiteDatabase, "SELECT 1 FROM sqlite_master WHERE type='table' AND name='session' LIMIT 1")) {
                    zExists = exists(sQLiteDatabase, "SELECT 1 FROM session WHERE SESSION_ID IS NOT NULL AND SESSION_ID <> '' AND instr(SESSION_ID, '#') = 0 LIMIT 1");
                    str = "ACTIVE_SESSION_ID";
                } else {
                    str = "NO_ACTIVE_SESSION_TABLE";
                }
            } catch (Exception e13) {
                SessionIdDiagnostics.exception("legacy_cipher_content", e13, false);
                str = "CONTENT_CHECK_ERROR";
                zExists = false;
            }
        } else {
            str = "TABLE_COUNT";
        }
        SessionIdDiagnostics.detail("legacy_cipher_judge", zExists ? "MATCHED" : "NOT_MATCHED", "优先表数量，单表且无新链路表时按活动 ID 兜底", "sessionTables", Integer.valueOf(iCountSessionTables), "basis", str, "fallbackDurationMs", Long.valueOf((System.nanoTime() - jNanoTime) / 1000000));
        if (!zExists && ("ACTIVE_SESSION_ID".equals(str) || "NEW_CHAIN_TABLE_PRESENT".equals(str))) {
            markCheckCompleted(sQLiteDatabase);
        }
        return zExists;
    }

    private static void markCheckCompleted(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260466110")) {
            iSurgeon.surgeon$dispatch("260466110", new Object[]{sQLiteDatabase});
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS legacy_cipher_check_v1 (id INTEGER PRIMARY KEY)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO legacy_cipher_check_v1 (id) VALUES (1)");
            SessionIdDiagnostics.detail("legacy_cipher_check_mark", "SUCCESS", "已保存账号旧密文检查完成标记", new Object[0]);
        } catch (Exception e12) {
            SessionIdDiagnostics.exception("legacy_cipher_check_mark", e12, false);
        }
    }
}
