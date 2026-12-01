package com.taobao.phenix.chain;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.loader.network.NetworkQualityListener;
import com.taobao.rxm.schedule.BranchThrottlingScheduler;
import com.taobao.rxm.schedule.CentralWorkScheduler;
import com.taobao.rxm.schedule.MasterThrottlingScheduler;
import com.taobao.rxm.schedule.PairingThrottlingScheduler;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.rxm.schedule.SchedulerSupplier;
import com.taobao.rxm.schedule.ThrottlingScheduler;
import com.taobao.rxm.schedule.UiThreadScheduler;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultSchedulerSupplier implements SchedulerSupplier, NetworkQualityListener {
    private final Scheduler mCentralScheduler;
    private Scheduler mDecodeScheduler;
    private boolean mIsLastSpeedSlow;
    private final int mMaxNetworkRunningAtFast;
    private final int mMaxNetworkRunningAtSlow;
    private ThrottlingScheduler mNetworkScheduler;
    private Scheduler mNewCentralScheduler;
    private Scheduler mUiThreadScheduler;

    public DefaultSchedulerSupplier() {
        this(null, 3, 6, 8, 5, 1500, 3, 5, 2, -1);
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forCpuBound() {
        Scheduler scheduler = this.mNewCentralScheduler;
        return scheduler != null ? scheduler : this.mCentralScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forDecode() {
        return this.mDecodeScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forIoBound() {
        Scheduler scheduler = this.mNewCentralScheduler;
        return scheduler != null ? scheduler : this.mCentralScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forNetwork() {
        return this.mNetworkScheduler;
    }

    @Override // com.taobao.rxm.schedule.SchedulerSupplier
    public Scheduler forUiThread() {
        if (this.mUiThreadScheduler == null) {
            this.mUiThreadScheduler = new UiThreadScheduler();
        }
        return this.mUiThreadScheduler;
    }

    public boolean isUseNewThreadModel() {
        return this.mNewCentralScheduler != null;
    }

    @Override // com.taobao.phenix.loader.network.NetworkQualityListener
    public synchronized void onNetworkQualityChanged(boolean z12) {
        try {
            if (this.mIsLastSpeedSlow == z12) {
                UnitedLog.i("Network", "network speed not changed, still %s", z12 ? "SLOW" : "FAST");
                return;
            }
            if (z12) {
                UnitedLog.i("Network", "network speed changed from FAST to SLOW", new Object[0]);
                this.mNetworkScheduler.setMaxRunningCount(this.mMaxNetworkRunningAtSlow);
            } else {
                UnitedLog.i("Network", "network speed changed from SLOW to FAST", new Object[0]);
                this.mNetworkScheduler.setMaxRunningCount(this.mMaxNetworkRunningAtFast);
            }
            this.mIsLastSpeedSlow = z12;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this(scheduler, i12, i13, i14, i15, i16, i17, i18, i19, -1);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i22) {
        this(scheduler, i12, i13, i14, i15, i16, i17, i18, i19, i22, false);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i22, boolean z12) {
        if (scheduler != null && !z12) {
            this.mCentralScheduler = new MasterThrottlingScheduler(scheduler, i13, i15, i16);
        } else {
            this.mCentralScheduler = new CentralWorkScheduler("Phenix-Scheduler", i12, i13, i14, i15, i16);
        }
        if (z12) {
            this.mNewCentralScheduler = new CentralWorkScheduler("Phenix-Scheduler-producer", i12, i13, i14, i15, i16);
        }
        this.mMaxNetworkRunningAtFast = i18;
        this.mMaxNetworkRunningAtSlow = i19;
        if (i22 > 0) {
            this.mNetworkScheduler = new PairingThrottlingScheduler(this.mCentralScheduler, i18, i22);
        } else {
            this.mNetworkScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i18);
        }
        this.mDecodeScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i17);
    }
}
