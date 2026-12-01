package com.taobao.android.job.core.task;

import com.taobao.android.job.core.base.Log;
import com.taobao.android.job.core.helper.TimeHelpers;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class LoggerTask<T, R> extends DelegateTask<T, R> implements Serializable {
    private static final String TAG = "LoggerTask";

    public LoggerTask(Task<T, R> task) {
        super(task);
    }

    @Override // com.taobao.android.job.core.task.Task
    public R execute() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = TAG;
        Log.v(str, "Executing Node # %s", getId());
        R rExecute = getTargetTask().execute();
        Log.v(str, "Executed Node # %s, Execution Done with result=%s, cost=%d ms", getId(), rExecute, Long.valueOf(TimeHelpers.since(jCurrentTimeMillis)));
        return rExecute;
    }
}
