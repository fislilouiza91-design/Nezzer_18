package com.taobao.android.launcher.schedulers;

import com.taobao.android.job.core.DAGSchedulerConfig;
import com.taobao.android.launcher.DefaultOnDemandReceiver;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.config.Configuration;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EmptyScheduler extends LaunchScheduler {

    public static class Lazy {
        private static final OnDemandReceiver receiver = new DefaultOnDemandReceiver();

        private Lazy() {
        }
    }

    public EmptyScheduler(Configuration configuration, ILaunchRuntime iLaunchRuntime) {
        super(configuration, iLaunchRuntime);
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public OnDemandReceiver asReceiver() {
        return Lazy.receiver;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createActivityConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public DAGSchedulerConfig<String, Void> createDemandConfig() {
        return null;
    }

    @Override // com.taobao.android.launcher.LaunchScheduler
    public void schedule() {
    }
}
