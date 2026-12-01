package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.huawei.hms.push.constant.RemoteMessageConst;
import e8.d;
import nh1.j;
import nh1.s;
import nh1.v;
import sh1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RequiresApi(api = 21)
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int a = 0;

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt(RemoteMessageConst.Notification.PRIORITY);
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        v.b(getApplicationContext());
        j.a aVarA = s.a();
        aVarA.b(string);
        aVarA.c = wh1.a.b(i);
        if (string2 != null) {
            aVarA.b = Base64.decode(string2, 0);
        }
        f fVar = v.a().d;
        j jVarA = aVarA.a();
        d dVar = new d(this, jobParameters, 1);
        fVar.getClass();
        fVar.e.execute(new mc.f(fVar, jVarA, i2, dVar, 1));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
