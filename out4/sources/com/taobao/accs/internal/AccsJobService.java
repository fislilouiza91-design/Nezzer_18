package com.taobao.accs.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@TargetApi(21)
public class AccsJobService extends JobService {
    private static final String TAG = "AccsJobService";

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.getJobExecutor().execute(new Runnable() { // from class: com.taobao.accs.internal.AccsJobService.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        ALog.d(TAG, "onStartJob", new Object[0]);
        ThreadPoolExecutorFactory.getJobExecutor().execute(new Runnable() { // from class: com.taobao.accs.internal.AccsJobService.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String packageName = AccsJobService.this.getPackageName();
                    Intent intent = new Intent();
                    intent.setPackage(packageName);
                    intent.setAction(Constants.ACTION_COMMAND);
                    intent.putExtra(Constants.KEY_COMMAND, 201);
                    intent.setClassName(packageName, AdapterUtilityImpl.channelService);
                    IntentDispatch.dispatchIntent(AccsJobService.this.getApplicationContext(), intent);
                } catch (Throwable th) {
                    ALog.e(AccsJobService.TAG, "onStartJob", th, new Object[0]);
                }
            }
        });
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        ThreadPoolExecutorFactory.getJobExecutor().execute(new Runnable() { // from class: com.taobao.accs.internal.AccsJobService.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent();
                    intent.setPackage(AccsJobService.this.getPackageName());
                    intent.setAction(Constants.ACTION_COMMAND);
                    intent.putExtra(Constants.KEY_COMMAND, 201);
                    intent.setClassName(AccsJobService.this.getPackageName(), AdapterUtilityImpl.channelService);
                    IntentDispatch.dispatchIntent(AccsJobService.this.getApplicationContext(), intent);
                } catch (Throwable th) {
                    ALog.e(AccsJobService.TAG, "onStopJob", th, new Object[0]);
                }
            }
        });
        return false;
    }
}
