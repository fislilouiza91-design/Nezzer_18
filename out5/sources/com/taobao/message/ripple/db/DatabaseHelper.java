package com.taobao.message.ripple.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.taobao.windvane.embed.a;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.provider.UTTrackProvider;
import com.taobao.message.kit.util.KVStore;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.MsgMonitor;
import com.taobao.message.orm_common.model.DaoMaster;
import com.taobao.message.orm_common.model.MessageModelDao;
import com.taobao.message.orm_common.model.MixInboxModelDao;
import com.taobao.message.orm_common.model.OfficialMessageModelDao;
import com.taobao.message.orm_common.model.OfficialTabModelDao;
import com.taobao.message.orm_common.model.SessionModelDao;
import com.taobao.message.ripple.constant.DBConstants;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import com.taobao.message.ripple.db.dbmonitor.DBErrorHandler;
import com.taobao.message.ripple.db.utils.DBUpgradeHelper;
import com.taobao.message.ripple.listener.RippleDatabaseChangeListener;
import com.taobao.message.sync.statis.ReachClientUtils;
import java.util.HashMap;
import kz1.b;
import kz1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DatabaseHelper extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String TAG;
    private String identifier;
    private RippleDatabaseChangeListener listener;

    public DatabaseHelper(Context context, RippleDatabaseChangeListener rippleDatabaseChangeListener, String str) {
        super(context, a.c("RippleDB_", str), null, 10, new DBErrorHandler());
        this.TAG = "ripple_sdk:DatabaseHelper";
        this.listener = rippleDatabaseChangeListener;
        this.identifier = str;
        MessageLog.d("ripple_sdk:DatabaseHelper", "MsgCenterDatabaseHelper init:" + rippleDatabaseChangeListener);
    }

    private void dropAllTablesAndRecreate(kz1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401782315")) {
            iSurgeon.surgeon$dispatch("-401782315", new Object[]{this, aVar});
        } else {
            DaoMaster.dropAllTables(aVar, true);
            DaoMaster.createAllTables(aVar, true);
        }
    }

    public static boolean isNeedDropSyncId(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876334738")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-876334738", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return i < 9 && i2 >= 9;
    }

    private void trackDBUpgrade(int i, int i2, boolean z, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "255966818")) {
            iSurgeon.surgeon$dispatch("255966818", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), str});
            return;
        }
        UTTrackProvider utTrackProvider = ConfigManager.getInstance().getUtTrackProvider();
        HashMap map = new HashMap();
        if (utTrackProvider != null) {
            map.put("identifier", this.identifier);
            map.put("success", String.valueOf(z));
            map.put(ReachClientUtils.KEY_TYPE_MSG, str);
            map.put("oldVer", String.valueOf(i));
            map.put("newVer", String.valueOf(i2));
            utTrackProvider.commitCustomEvent("im_client_db_upgrade", map);
        }
    }

    private void upgradeToVersion10(kz1.a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "19331165")) {
            iSurgeon.surgeon$dispatch("19331165", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        aVar.b("ALTER TABLE session ADD COLUMN " + SessionModelDao.Properties.MergedAccount.e + " INTEGER NOT NULL DEFAULT 0");
        o.a(new StringBuilder("ALTER TABLE session ADD COLUMN "), SessionModelDao.Properties.ParentSessionId.e, " TEXT", aVar);
        OfficialTabModelDao.createTable(aVar, true);
        OfficialMessageModelDao.dropTable(aVar, true);
        OfficialMessageModelDao.createTable(aVar, true);
    }

    private void upgradeToVersion9(kz1.a aVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865569969")) {
            iSurgeon.surgeon$dispatch("865569969", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        MessageModelDao.dropTable(aVar, true);
        MixInboxModelDao.dropTable(aVar, true);
        MessageModelDao.createTable(aVar, true);
        MixInboxModelDao.createTable(aVar, true);
    }

    @Override // kz1.b, android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055889325")) {
            iSurgeon.surgeon$dispatch("1055889325", new Object[]{this, sQLiteDatabase});
            return;
        }
        MessageLog.d(this.TAG, "Creating tables for schema version 10");
        DaoMaster.createAllTables(new d(sQLiteDatabase), false);
        RippleDatabaseChangeListener rippleDatabaseChangeListener = this.listener;
        if (rippleDatabaseChangeListener != null) {
            rippleDatabaseChangeListener.onCreate(sQLiteDatabase);
        }
    }

    @Override // kz1.b, android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1723809943")) {
            iSurgeon.surgeon$dispatch("1723809943", new Object[]{this, sQLiteDatabase, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        MessageLog.d(this.TAG, "onUpgrade  oldVersion: " + i + " newVersion: " + i2);
        long jNanoTime = System.nanoTime();
        try {
            KVStore.addStringKV(DBConstants.KEY_DATABASE_OLD_VERSION + this.identifier, String.valueOf(i));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (i < 8) {
                DBUpgradeHelper.tableUpgradeAuto(sQLiteDatabase);
            } else {
                super.onUpgrade(sQLiteDatabase, i, i2);
            }
            trackDBUpgrade(i, i2, true, "success");
        } catch (Exception e2) {
            e2.printStackTrace();
            trackDBUpgrade(i, i2, false, e2.getMessage());
        }
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
        MessageLog.d(this.TAG, "onUpgrade timeConsume: " + jNanoTime2);
        MsgMonitor.commitCount("im", RippleMonitorConstants.DB_UPGRADE_TIME, "" + jNanoTime2, 1.0d);
        RippleDatabaseChangeListener rippleDatabaseChangeListener = this.listener;
        if (rippleDatabaseChangeListener != null) {
            rippleDatabaseChangeListener.onDrop(sQLiteDatabase, i, i2);
        }
        RippleDatabaseChangeListener rippleDatabaseChangeListener2 = this.listener;
        if (rippleDatabaseChangeListener2 != null) {
            rippleDatabaseChangeListener2.onChange(sQLiteDatabase, i, i2, false);
        }
    }

    @Override // kz1.b
    public void onUpgrade(kz1.a aVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1936684425")) {
            iSurgeon.surgeon$dispatch("-1936684425", new Object[]{this, aVar, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (i == 8) {
            upgradeToVersion9(aVar, i);
        } else if (i != 9) {
            dropAllTablesAndRecreate(aVar);
            return;
        }
        upgradeToVersion10(aVar, i);
    }
}
