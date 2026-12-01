package com.alibaba.aliexpresshd.android;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import au0.b;
import com.alibaba.aliexpresshd.receiver.AppBroadcastReceiver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class PushAppLifeCycleManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10241a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f10242b = new Handler(Looper.getMainLooper());

    @Retention(RetentionPolicy.SOURCE)
    public @interface AppLifeCycleState {
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final PushAppLifeCycleManager f10243a = new PushAppLifeCycleManager();
    }

    public static PushAppLifeCycleManager a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "339643094") ? (PushAppLifeCycleManager) iSurgeon.surgeon$dispatch("339643094", new Object[0]) : a.f10243a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296074790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-296074790", new Object[]{this})).booleanValue();
        }
        return this.f10241a == 1;
    }

    public final void c(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1107607043")) {
            iSurgeon.surgeon$dispatch("1107607043", new Object[]{this, application});
        } else if (u.a(application)) {
            e(application, AppBroadcastReceiver.ACTION_APP_SWITCH_TO_BACKGROUND);
        }
    }

    public final void d(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092391064")) {
            iSurgeon.surgeon$dispatch("1092391064", new Object[]{this, application});
            return;
        }
        l.a("updatePushPermissionStatus", "onApplicationEnterForeground", new Object[0]);
        if (u.a(application)) {
            e(application, AppBroadcastReceiver.ACTION_APP_SWITCH_TO_FOREGROUND);
            this.f10242b.postDelayed(new b(application, 3), 2000L);
        }
    }

    public final void e(@NonNull Application application, @NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "153876075")) {
            iSurgeon.surgeon$dispatch("153876075", new Object[]{this, application, str});
            return;
        }
        Intent intent = new Intent(str);
        intent.setClass(application, AppBroadcastReceiver.class);
        application.sendBroadcast(intent);
    }

    public final void f(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767582546")) {
            iSurgeon.surgeon$dispatch("767582546", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f10241a = i12;
        }
    }
}
