package com.taobao.android.launcher;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.job.core.DAGScheduler;
import com.taobao.android.job.core.DAGSchedulerConfig;
import com.taobao.android.job.core.DAGSchedulers;
import com.taobao.android.job.core.DAGStage;
import com.taobao.android.job.core.SchedulePolicy;
import com.taobao.android.job.core.task.ExecutionResults;
import com.taobao.android.job.core.task.ExecutionSummary;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.runtime.ILaunchRuntime;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.config.Generator;
import com.taobao.android.launcher.schedulers.ChannelScheduler;
import com.taobao.android.launcher.schedulers.EmptyScheduler;
import com.taobao.android.launcher.schedulers.MainScheduler;
import com.taobao.android.launcher.schedulers.SafeModeScheduler;
import com.taobao.android.launcher.schedulers.UCScheduler;
import com.taobao.android.launcher.schedulers.WindmillScheduler;
import com.taobao.android.launcher.statistics.trace.DAGTraceX;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class LaunchScheduler {

    @Nullable
    private final DAGScheduler<String, Void> activityScheduler;
    private final Configuration configuration;

    @Nullable
    private final DAGScheduler<String, Void> demandScheduler;
    public final Generator<String> generator;
    public final ILaunchRuntime launchRuntime;

    @Nullable
    private final DAGScheduler<String, Void> scheduler;
    private final AtomicReference<ScheduledExecutorService> scheduledRef = new AtomicReference<>(null);
    private final AtomicReference<ScheduledExecutorService> scheduledDemandRef = new AtomicReference<>(null);

    public LaunchScheduler(Configuration configuration, ILaunchRuntime iLaunchRuntime) {
        this.configuration = configuration;
        this.launchRuntime = iLaunchRuntime;
        this.generator = configuration.generator;
        DAGSchedulerConfig<String, Void> dAGSchedulerConfigCreateConfig = createConfig();
        if (dAGSchedulerConfigCreateConfig != null) {
            this.scheduler = DAGSchedulers.with(dAGSchedulerConfigCreateConfig);
        } else {
            this.scheduler = null;
        }
        DAGSchedulerConfig<String, Void> dAGSchedulerConfigCreateDemandConfig = createDemandConfig();
        if (dAGSchedulerConfigCreateDemandConfig != null) {
            this.demandScheduler = DAGSchedulers.with(dAGSchedulerConfigCreateDemandConfig);
        } else {
            this.demandScheduler = null;
        }
        DAGSchedulerConfig<String, Void> dAGSchedulerConfigCreateActivityConfig = createActivityConfig();
        if (dAGSchedulerConfigCreateActivityConfig != null) {
            this.activityScheduler = DAGSchedulers.with(dAGSchedulerConfigCreateActivityConfig);
        } else {
            this.activityScheduler = null;
        }
    }

    public static LaunchScheduler create(String str, Configuration configuration) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("processName invalid");
        }
        ILaunchRuntime launchRuntime = LaunchRuntimeProvider.getInstance().getLaunchRuntime();
        if ("com.taobao.taobao".equals(str)) {
            return new MainScheduler(configuration, launchRuntime);
        }
        if ("com.taobao.taobao:channel".equals(str)) {
            return new ChannelScheduler(configuration, launchRuntime);
        }
        if (ILaunchRuntime.PROCESS_SAFEMODE.equals(str)) {
            return new SafeModeScheduler(configuration, launchRuntime);
        }
        if (str.contains(ILaunchRuntime.PROCESS_WINDMILL_SUFFIX)) {
            return new WindmillScheduler(configuration, launchRuntime);
        }
        return str.contains(ILaunchRuntime.PROCESS_UC_SUFFIX) ? new UCScheduler(configuration, launchRuntime) : new EmptyScheduler(configuration, launchRuntime);
    }

    public abstract OnDemandReceiver asReceiver();

    public abstract DAGSchedulerConfig<String, Void> createActivityConfig();

    public DAGStage<String, Void> createActivityStage(String str) {
        DAGScheduler<String, Void> dAGScheduler = this.activityScheduler;
        if (dAGScheduler == null) {
            return null;
        }
        Configuration configuration = this.configuration;
        return dAGScheduler.createStage(str, configuration.provider, configuration.factory);
    }

    public abstract DAGSchedulerConfig<String, Void> createConfig();

    public abstract DAGSchedulerConfig<String, Void> createDemandConfig();

    public DAGStage<String, Void> createDemandStage(String str) {
        DAGScheduler<String, Void> dAGScheduler = this.demandScheduler;
        if (dAGScheduler == null) {
            return null;
        }
        Configuration configuration = this.configuration;
        return dAGScheduler.createStage(str, configuration.provider, configuration.factory);
    }

    public DAGStage<String, Void> createStage(String str) {
        DAGScheduler<String, Void> dAGScheduler = this.scheduler;
        if (dAGScheduler == null) {
            return null;
        }
        Configuration configuration = this.configuration;
        return dAGScheduler.createStage(str, configuration.provider, configuration.factory);
    }

    public Context getContext() {
        return this.launchRuntime.getContext();
    }

    public Future<Pair<ExecutionResults<String, Void>, ExecutionSummary>> schedule(DAGStage<String, Void> dAGStage, long j, TimeUnit timeUnit) {
        return schedule(dAGStage, j, timeUnit, null);
    }

    public abstract void schedule();

    public Future<Pair<ExecutionResults<String, Void>, ExecutionSummary>> scheduleDemand(DAGStage<String, Void> dAGStage, long j, TimeUnit timeUnit) {
        return scheduleDemand(dAGStage, j, timeUnit, null);
    }

    public Future<Pair<ExecutionResults<String, Void>, ExecutionSummary>> schedule(DAGStage<String, Void> dAGStage, long j, TimeUnit timeUnit, @Nullable StageRunnable<String, Void> stageRunnable) {
        if (this.scheduler == null) {
            return null;
        }
        AtomicReference<ScheduledExecutorService> atomicReference = this.scheduledRef;
        ScheduledExecutorService scheduledExecutorServiceCreateSingleScheduled = DAGExecutors.createSingleScheduled("launcher");
        while (!atomicReference.compareAndSet(null, scheduledExecutorServiceCreateSingleScheduled) && atomicReference.get() == null) {
        }
        return schedule(this.scheduledRef.get(), this.scheduler, dAGStage, j, timeUnit, stageRunnable);
    }

    public Future<Pair<ExecutionResults<String, Void>, ExecutionSummary>> scheduleDemand(DAGStage<String, Void> dAGStage, long j, TimeUnit timeUnit, @Nullable StageRunnable<String, Void> stageRunnable) {
        if (this.demandScheduler == null) {
            return null;
        }
        AtomicReference<ScheduledExecutorService> atomicReference = this.scheduledDemandRef;
        ScheduledExecutorService scheduledExecutorServiceCreateSingleScheduled = DAGExecutors.createSingleScheduled("launcher-onDemand");
        while (!atomicReference.compareAndSet(null, scheduledExecutorServiceCreateSingleScheduled) && atomicReference.get() == null) {
        }
        return schedule(this.scheduledDemandRef.get(), this.demandScheduler, dAGStage, j, timeUnit, stageRunnable);
    }

    private Future<Pair<ExecutionResults<String, Void>, ExecutionSummary>> schedule(@NonNull ScheduledExecutorService scheduledExecutorService, @NonNull final DAGScheduler<String, Void> dAGScheduler, final DAGStage<String, Void> dAGStage, long j, TimeUnit timeUnit, @Nullable final StageRunnable<String, Void> stageRunnable) {
        return scheduledExecutorService.schedule(new Callable<Pair<ExecutionResults<String, Void>, ExecutionSummary>>() { // from class: com.taobao.android.launcher.LaunchScheduler.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Pair<ExecutionResults<String, Void>, ExecutionSummary> call() {
                Pair<ExecutionResults<String, Void>, ExecutionSummary> pairSchedule = dAGScheduler.schedule(SchedulePolicy.IMMEDIATE_NON_TERMINATING, dAGStage);
                StageRunnable stageRunnable2 = stageRunnable;
                if (stageRunnable2 != null) {
                    stageRunnable2.onComplete(dAGStage, (ExecutionSummary) pairSchedule.second);
                }
                return pairSchedule;
            }
        }, j, timeUnit);
    }

    public Pair<ExecutionResults<String, Void>, ExecutionSummary> schedule(DAGStage<String, Void> dAGStage) {
        return schedule(dAGStage, null);
    }

    public Pair<ExecutionResults<String, Void>, ExecutionSummary> schedule(DAGStage<String, Void> dAGStage, @Nullable StageRunnable<String, Void> stageRunnable) {
        if (this.scheduler == null) {
            return null;
        }
        DAGTraceX.beginSection(dAGStage.getName());
        Pair<ExecutionResults<String, Void>, ExecutionSummary> pairSchedule = this.scheduler.schedule(SchedulePolicy.IMMEDIATE_NON_TERMINATING, dAGStage);
        if (stageRunnable != null) {
            stageRunnable.onComplete(dAGStage, (ExecutionSummary) pairSchedule.second);
        }
        DAGTraceX.end();
        return pairSchedule;
    }
}
