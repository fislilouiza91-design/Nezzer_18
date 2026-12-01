package com.taobao.message.ripple.datasource;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.util.KeyGenerator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SyncSessionDataSource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SyncSession";
    private Map<String, Long> syncDataSourceModelMap;

    public static class Holder {
        static SyncSessionDataSource instance = new SyncSessionDataSource();

        private Holder() {
        }
    }

    private boolean checkParamValid(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291070808")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1291070808", new Object[]{this, str})).booleanValue();
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        if (Env.isDebug()) {
            throw new RuntimeException("syncDataType is null");
        }
        return false;
    }

    public static SyncSessionDataSource getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703717195") ? (SyncSessionDataSource) iSurgeon.surgeon$dispatch("-703717195", new Object[0]) : Holder.instance;
    }

    public long getLocalSessionVersion(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399465136")) {
            return ((Long) iSurgeon.surgeon$dispatch("1399465136", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str})).longValue();
        }
        if (checkParamValid(str)) {
            return SharedPreferencesUtil.getLongSharedPreference(KeyGenerator.generate("session", Integer.valueOf(i), Integer.valueOf(i2), str));
        }
        return 0L;
    }

    public long getMemSessionVersion(int i, int i2, String str) {
        Long l;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1315695366")) {
            return ((Long) iSurgeon.surgeon$dispatch("1315695366", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str})).longValue();
        }
        if (checkParamValid(str) && (l = this.syncDataSourceModelMap.get(KeyGenerator.generate("session", Integer.valueOf(i), Integer.valueOf(i2), str))) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public boolean resetForSessionIdSwitch(int i, int i2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2147227964")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2147227964", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str})).booleanValue();
        }
        if (str != null && str.length() != 0) {
            try {
                synchronized (this) {
                    try {
                        String strGenerate = KeyGenerator.generate("session", Integer.valueOf(i), Integer.valueOf(i2), str);
                        if (!SharedPreferencesUtil.addSharedPreferenceByCommit(strGenerate, (String) null)) {
                            return false;
                        }
                        this.syncDataSourceModelMap.remove(strGenerate);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                SessionIdDiagnostics.exception("session_version_reset", e, true);
            }
        }
        return false;
    }

    public void saveLocalSessionVersion(int i, int i2, String str, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896601239")) {
            iSurgeon.surgeon$dispatch("-1896601239", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, Long.valueOf(j)});
        } else if (checkParamValid(str)) {
            String strGenerate = KeyGenerator.generate("session", Integer.valueOf(i), Integer.valueOf(i2), str);
            SharedPreferencesUtil.addLongSharedPreference(strGenerate, j);
            this.syncDataSourceModelMap.put(strGenerate, Long.valueOf(j));
        }
    }

    public synchronized long saveMaxSessionVersion(int i, int i2, String str, List<Session> list) throws Throwable {
        Throwable th;
        try {
            try {
                ISurgeon iSurgeon = $surgeonFlag;
                try {
                    if (InstrumentAPI.support(iSurgeon, "1275495815")) {
                        return ((Long) iSurgeon.surgeon$dispatch("1275495815", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), str, list})).longValue();
                    }
                    long localSessionVersion = getLocalSessionVersion(i, i2, str);
                    Iterator<Session> it = list.iterator();
                    while (true) {
                        long j = localSessionVersion;
                        do {
                            if (!it.hasNext()) {
                                saveLocalSessionVersion(i, i2, str, j);
                                MessageLog.i(TAG, new Object[]{"saveMaxSessionVersion: ", Long.valueOf(j)});
                                return j;
                            }
                            localSessionVersion = ValueUtil.getLong(it.next().getSessionData(), "version");
                        } while (j >= localSessionVersion);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    private SyncSessionDataSource() {
        this.syncDataSourceModelMap = new HashMap();
    }
}
