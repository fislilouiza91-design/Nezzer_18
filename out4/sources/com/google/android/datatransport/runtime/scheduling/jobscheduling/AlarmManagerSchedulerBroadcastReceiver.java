package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.facebook.internal.f0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import nh1.j;
import nh1.s;
import nh1.v;
import sh1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(RemoteMessageConst.Notification.PRIORITY)).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        v.b(context);
        j.a aVarA = s.a();
        aVarA.b(queryParameter);
        aVarA.c = wh1.a.b(iIntValue);
        if (queryParameter2 != null) {
            aVarA.b = Base64.decode(queryParameter2, 0);
        }
        f fVar = v.a().d;
        j jVarA = aVarA.a();
        f0 f0Var = new f0(1);
        fVar.getClass();
        fVar.e.execute(new mc.f(fVar, jVarA, i, f0Var, 1));
    }
}
