package com.taobao.accs.net;

import android.content.ComponentName;
import android.content.Context;
import com.taobao.accs.internal.AccsJobService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class HeartbeatManager {
    private static final int DEFAULT_HB_TIME = 80;
    private static final String TAG = "HeartbeatManager";
    private static final long UPGRADE_TIME = 7199000;
    protected static volatile HeartbeatManager sInstance;
    private static final int[] values = {80, 360, 480};
    protected Context mContext;
    private boolean mSmartHbEnabled;
    private int nowLevel;
    private long setLevelTime;
    private boolean justUpgrade = false;
    private int[] upgradeFailTimes = {0, 0, 0};

    public HeartbeatManager(Context context) {
        this.mSmartHbEnabled = true;
        try {
            this.mContext = context;
            this.nowLevel = 0;
            this.setLevelTime = System.currentTimeMillis();
            this.mSmartHbEnabled = OrangeAdapter.isSmartHb();
        } catch (Throwable th2) {
            ALog.e(TAG, TAG, th2, new Object[0]);
        }
    }

    public static HeartbeatManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (HeartbeatManager.class) {
                try {
                    if (sInstance == null) {
                        if (isJobServiceExist(context)) {
                            ALog.i(TAG, "hb use job", new Object[0]);
                            sInstance = new JobHeartBeatMgt(context);
                        } else {
                            ALog.i(TAG, "hb use alarm", new Object[0]);
                            sInstance = new AlarmHeartBeatMgr(context);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    private static boolean isJobServiceExist(Context context) {
        try {
            return context.getPackageManager().getServiceInfo(new ComponentName(context.getPackageName(), AccsJobService.class.getName()), 0).isEnabled();
        } catch (Throwable th2) {
            ALog.e(TAG, "isJobServiceExist", th2, new Object[0]);
            return false;
        }
    }

    public int getInterval() {
        int i12 = this.mSmartHbEnabled ? values[this.nowLevel] : 80;
        this.mSmartHbEnabled = OrangeAdapter.isSmartHb();
        return i12;
    }

    public void onHeartbeatSucc() {
        ALog.d(TAG, "onHeartbeatSucc", new Object[0]);
        if (System.currentTimeMillis() - this.setLevelTime <= UPGRADE_TIME) {
            this.justUpgrade = false;
            this.upgradeFailTimes[this.nowLevel] = 0;
            return;
        }
        int i12 = this.nowLevel;
        if (i12 >= values.length - 1 || this.upgradeFailTimes[i12] > 2) {
            return;
        }
        ALog.d(TAG, "upgrade", new Object[0]);
        this.nowLevel++;
        this.justUpgrade = true;
        this.setLevelTime = System.currentTimeMillis();
    }

    public void onNetworkFail() {
        this.setLevelTime = -1L;
        ALog.d(TAG, "onNetworkFail", new Object[0]);
    }

    public void onNetworkTimeout() {
        this.setLevelTime = -1L;
        if (this.justUpgrade) {
            int[] iArr = this.upgradeFailTimes;
            int i12 = this.nowLevel;
            iArr[i12] = iArr[i12] + 1;
        }
        int i13 = this.nowLevel;
        this.nowLevel = i13 > 0 ? i13 - 1 : 0;
        ALog.d(TAG, "onNetworkTimeout", new Object[0]);
    }

    public void resetLevel() {
        this.nowLevel = 0;
        this.setLevelTime = System.currentTimeMillis();
        ALog.d(TAG, "resetLevel", new Object[0]);
    }

    public synchronized void set() {
        try {
            if (this.setLevelTime < 0) {
                this.setLevelTime = System.currentTimeMillis();
            }
            int interval = getInterval();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(TAG, "set " + interval, new Object[0]);
            }
            setInner(interval);
        } catch (Throwable th2) {
            ALog.e(TAG, "set", th2, new Object[0]);
        }
    }

    public abstract void setInner(int i12);
}
