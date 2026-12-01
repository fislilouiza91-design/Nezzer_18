package com.taobao.phenix.chain;

import com.taobao.phenix.builder.SchedulerBuilder;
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
        this(null, 3, 6, 8, 5, SchedulerBuilder.DEFAULT_PATIENCE_CAPACITY, 3, 5, 2, -1);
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
    public synchronized void onNetworkQualityChanged(boolean z) {
        try {
            if (this.mIsLastSpeedSlow == z) {
                UnitedLog.i("Network", "network speed not changed, still %s", z ? "SLOW" : "FAST");
                return;
            }
            if (z) {
                UnitedLog.i("Network", "network speed changed from FAST to SLOW", new Object[0]);
                this.mNetworkScheduler.setMaxRunningCount(this.mMaxNetworkRunningAtSlow);
            } else {
                UnitedLog.i("Network", "network speed changed from SLOW to FAST", new Object[0]);
                this.mNetworkScheduler.setMaxRunningCount(this.mMaxNetworkRunningAtFast);
            }
            this.mIsLastSpeedSlow = z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this(scheduler, i, i2, i3, i4, i5, i6, i7, i8, -1);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this(scheduler, i, i2, i3, i4, i5, i6, i7, i8, i9, false);
    }

    public DefaultSchedulerSupplier(Scheduler scheduler, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        if (scheduler != null && !z) {
            this.mCentralScheduler = new MasterThrottlingScheduler(scheduler, i2, i4, i5);
        } else {
            this.mCentralScheduler = new CentralWorkScheduler("Phenix-Scheduler", i, i2, i3, i4, i5);
        }
        if (z) {
            this.mNewCentralScheduler = new CentralWorkScheduler("Phenix-Scheduler-producer", i, i2, i3, i4, i5);
        }
        this.mMaxNetworkRunningAtFast = i7;
        this.mMaxNetworkRunningAtSlow = i8;
        if (i9 > 0) {
            this.mNetworkScheduler = new PairingThrottlingScheduler(this.mCentralScheduler, i7, i9);
        } else {
            this.mNetworkScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i7);
        }
        this.mDecodeScheduler = new BranchThrottlingScheduler(this.mCentralScheduler, i6);
    }
}
