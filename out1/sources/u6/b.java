package u6;

import androidx.annotation.RequiresApi;
import androidx.p004work.Configuration;
import androidx.p004work.Constraints;
import androidx.p004work.ExistingPeriodicWorkPolicy;
import androidx.p004work.ListenableWorker;
import androidx.p004work.OutOfQuotaPolicy;
import androidx.p004work.PeriodicWorkRequest;
import androidx.p004work.WorkManager;
import com.aidc.immortal.KLog;
import com.aidc.immortal.k;
import com.aidc.immortal.work.PullUpWork;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f16415a = 0;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16416a = new b();
    }

    public static void a(BaseInitApplication baseInitApplication, boolean z10) {
        try {
            if (b(baseInitApplication)) {
                if (z10) {
                    WorkManager.getInstance(baseInitApplication).cancelAllWork();
                } else {
                    WorkManager.getInstance(baseInitApplication).cancelUniqueWork("b");
                }
            }
        } catch (Exception e10) {
            KLog.e("b", e10.getMessage(), new Object[0]);
        }
    }

    public static boolean b(BaseInitApplication baseInitApplication) {
        if (!WorkManager.isInitialized()) {
            try {
                WorkManager.initialize(baseInitApplication, new Configuration.Builder().setMinimumLoggingLevel(4).setInitializationExceptionHandler(new u6.a()).setDefaultProcessName(k.a()).build());
            } catch (Exception e10) {
                KLog.e("b", e10.getMessage(), new Object[0]);
            }
        }
        return WorkManager.isInitialized();
    }

    @RequiresApi(api = 24)
    public static void c(BaseInitApplication baseInitApplication, long j10) {
        try {
            if (b(baseInitApplication)) {
                WorkManager workManager = WorkManager.getInstance(baseInitApplication);
                ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.CANCEL_AND_REENQUEUE;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                workManager.enqueueUniquePeriodicWork("b", existingPeriodicWorkPolicy, new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) PullUpWork.class, j10, timeUnit).setConstraints(new Constraints.Builder().setRequiresBatteryNotLow(true).setTriggerContentMaxDelay(j10, timeUnit).build()).setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST).build());
            }
        } catch (Exception e10) {
            KLog.e("b", e10.getMessage(), new Object[0]);
        }
    }
}
