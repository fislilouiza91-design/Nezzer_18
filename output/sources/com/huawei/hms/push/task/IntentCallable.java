package com.huawei.hms.push.task;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IntentCallable implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f47555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f47556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47557c;

    public IntentCallable(Context context, Intent intent, String str) {
        this.f47555a = context;
        this.f47556b = intent;
        this.f47557c = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f47555a.sendBroadcast(this.f47556b);
        PushBiUtil.reportExit(this.f47555a, PushNaming.SET_NOTIFY_FLAG, this.f47557c, ErrorEnum.SUCCESS);
        return null;
    }
}
