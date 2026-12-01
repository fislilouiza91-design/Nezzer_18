package com.aidc.immortal.work;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.p004work.ListenableWorker;
import androidx.p004work.Worker;
import androidx.p004work.WorkerParameters;
import com.aidc.immortal.ProcessStateService;
import com.aidc.immortal.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PullUpWork extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Intent f6294a = new Intent();

    public PullUpWork(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.p004work.Worker
    @NonNull
    @RequiresApi(api = 26)
    public final ListenableWorker.Result doWork() {
        Intent intent = f6294a;
        if (intent.getComponent() == null) {
            intent.setComponent(new ComponentName(getApplicationContext(), ProcessStateService.class.getName()));
        }
        if (!getApplicationContext().stopService(intent)) {
            getApplicationContext().getContentResolver().getType(b.f6257g);
        }
        return ListenableWorker.Result.success();
    }
}
