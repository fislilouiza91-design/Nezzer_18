package com.alibaba.aliexpresshd.notification.headsup.scene;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.NonNull;
import com.alibaba.aliexpresshd.receiver.SystemBroadcastReceiver;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.base.loader.f;
import java.util.HashMap;
import java.util.Iterator;
import tu1.j;
import zf.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8588a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SystemBroadcastReceiver f8589b = new SystemBroadcastReceiver();

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-184408817")) {
                iSurgeon.surgeon$dispatch("-184408817", new Object[]{this});
            } else {
                i.a();
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8590a = new c();
    }

    public static c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1647616328") ? (c) iSurgeon.surgeon$dispatch("-1647616328", new Object[0]) : b.f8590a;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35144647")) {
            iSurgeon.surgeon$dispatch("-35144647", new Object[]{this});
        } else if (kg.a.a()) {
            uf.a.a(new a());
        }
    }

    public final void c(@NonNull ScenesEvent scenesEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1111439357")) {
            iSurgeon.surgeon$dispatch("-1111439357", new Object[]{this, scenesEvent});
        } else {
            tu1.c.b().e(scenesEvent);
        }
    }

    public final void d(@NonNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025382564")) {
            iSurgeon.surgeon$dispatch("-2025382564", new Object[]{this, application});
            return;
        }
        if (kg.a.a()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1723242832")) {
                iSurgeon2.surgeon$dispatch("-1723242832", new Object[]{this});
            } else {
                this.f8588a.put(ScenesEvent.TYPE.DEVICE_UN_LOCK, new com.alibaba.aliexpresshd.notification.headsup.scene.b(new ng.a(), new og.b()));
            }
            tu1.c cVarB = tu1.c.b();
            synchronized (cVarB) {
                Iterator it = cVarB.g.a(c.class).iterator();
                while (it.hasNext()) {
                    cVarB.i(this, (j) it.next());
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-655094023")) {
                iSurgeon3.surgeon$dispatch("-655094023", new Object[]{this, application});
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 23) {
                intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
            }
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
            intentFilter.addAction("android.intent.action.BATTERY_LOW");
            intentFilter.addAction("android.intent.action.BATTERY_OKAY");
            intentFilter.addAction("android.intent.action.HEADSET_PLUG");
            intentFilter.addAction("android.intent.action.INPUT_METHOD_CHANGED");
            intentFilter.addAction("android.intent.action.ASSIST");
            SystemBroadcastReceiver systemBroadcastReceiver = this.f8589b;
            if (i10 >= 26) {
                f.b(application, systemBroadcastReceiver, intentFilter);
            } else {
                application.registerReceiver(systemBroadcastReceiver, intentFilter);
            }
        }
    }

    public void onEvent(ScenesEvent scenesEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355066460")) {
            iSurgeon.surgeon$dispatch("-1355066460", new Object[]{this, scenesEvent});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-445383319")) {
            iSurgeon2.surgeon$dispatch("-445383319", new Object[]{this, scenesEvent});
            return;
        }
        com.alibaba.aliexpresshd.notification.headsup.scene.a aVar = (com.alibaba.aliexpresshd.notification.headsup.scene.a) this.f8588a.get(scenesEvent.a());
        if (aVar != null) {
            aVar.g();
        }
    }
}
