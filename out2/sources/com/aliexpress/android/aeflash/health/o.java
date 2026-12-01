package com.aliexpress.android.aeflash.health;

import android.app.Application;
import android.app.ApplicationExitInfo;
import android.app.ApplicationStartInfo;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.core.app.a0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public SharedPreferences a;

    @Nullable
    public ScheduledThreadPoolExecutor b;

    public static final class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Application a;

        @NotNull
        public final SharedPreferences b;
        public final boolean c;

        public a(@NotNull Application application, @NotNull SharedPreferences sharedPreferences, boolean z) {
            kotlin.jvm.internal.i.f(sharedPreferences, "sharedPreferences");
            this.a = application;
            this.b = sharedPreferences;
            this.c = z;
        }

        public final void a(LinkedHashMap linkedHashMap, String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-578610810")) {
                iSurgeon.surgeon$dispatch("-578610810", new Object[]{this, str, linkedHashMap});
                return;
            }
            try {
                ke.i.u(str, linkedHashMap);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            if (HealthWatcher.a.t()) {
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    arrayList.add(((String) entry.getKey()) + '=' + ((String) entry.getValue()));
                }
                kotlin.collections.y.N(arrayList, ",", (String) null, (String) null, (kv1.l) null, 62);
            }
        }

        public final void b(SharedPreferences sharedPreferences, long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-72662847")) {
                iSurgeon.surgeon$dispatch("-72662847", new Object[]{this, sharedPreferences, Long.valueOf(j)});
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong("crashReportTime", j);
            editorEdit.commit();
        }

        /* JADX WARN: Code duplicated, block: B:47:0x019b  */
        @Override // java.lang.Runnable
        @RequiresApi(30)
        public final void run() {
            boolean zBooleanValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1300420373")) {
                iSurgeon.surgeon$dispatch("1300420373", new Object[]{this});
                return;
            }
            SharedPreferences sharedPreferences = this.b;
            long j = sharedPreferences.getLong("crashReportTime", 0L);
            if (j == 0) {
                b(sharedPreferences, System.currentTimeMillis());
                return;
            }
            lv.e eVar = lv.e.a;
            Application application = this.a;
            List listA = this.c ? eVar.a(application, HealthWatcher.a.t()) : eVar.b(application, HealthWatcher.a.t());
            ApplicationStartInfo applicationStartInfoC = eVar.c(application, HealthWatcher.a.t());
            if (listA != null) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoA = androidx.work.impl.utils.b.a(it.next());
                    if (applicationExitInfoA.getTimestamp() > j) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        p.b(application, linkedHashMap);
                        linkedHashMap.put("crash_time", String.valueOf(applicationExitInfoA.getTimestamp()));
                        linkedHashMap.put("crash_reason", String.valueOf(androidx.work.impl.utils.c.a(applicationExitInfoA)));
                        String description = applicationExitInfoA.getDescription();
                        if (description == null) {
                            description = "unknown";
                        }
                        linkedHashMap.put("crash_description", description);
                        linkedHashMap.put("crash_importance", String.valueOf(applicationExitInfoA.getImportance()));
                        String string = applicationExitInfoA.toString();
                        kotlin.jvm.internal.i.e(string, "applicationExitInfo.toString()");
                        linkedHashMap.put("crash_string", string);
                        linkedHashMap.put("crash_count", String.valueOf(listA.size()));
                        linkedHashMap.put("crash_rss", String.valueOf(applicationExitInfoA.getRss()));
                        linkedHashMap.put("crash_pss", String.valueOf(applicationExitInfoA.getPss()));
                        HealthWatcher healthWatcher = HealthWatcher.a;
                        linkedHashMap.putAll(healthWatcher.r());
                        String strU = healthWatcher.u();
                        if (strU != null) {
                            linkedHashMap.put("page_url", strU);
                        }
                        String strV = healthWatcher.v();
                        if (strV != null) {
                            linkedHashMap.put("exit_launch", strV);
                        }
                        linkedHashMap.put("first_msg_what", String.valueOf(lv.i.a.e()));
                        if (applicationStartInfoC != null && Build.VERSION.SDK_INT >= 35) {
                            linkedHashMap.put("start_reason", String.valueOf(applicationStartInfoC.getReason()));
                            linkedHashMap.put("start_intent", String.valueOf(applicationStartInfoC.getIntent()));
                            linkedHashMap.put("start_mode", String.valueOf(applicationStartInfoC.getLaunchMode()));
                            linkedHashMap.put("start_type", String.valueOf(applicationStartInfoC.getStartType()));
                            linkedHashMap.put("start_force", String.valueOf(applicationStartInfoC.wasForceStopped()));
                        }
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-185003224")) {
                            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-185003224", new Object[]{this, applicationExitInfoA})).booleanValue();
                        } else if (androidx.work.impl.utils.c.a(applicationExitInfoA) == 4 || androidx.work.impl.utils.c.a(applicationExitInfoA) == 5) {
                            String description2 = applicationExitInfoA.getDescription();
                            if (androidx.work.impl.utils.c.a(applicationExitInfoA) != 4 || description2 == null || description2.length() <= 0 || !a0.c(description2, "(this as java.lang.String).toLowerCase()", "schedulecrash", false)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            a(linkedHashMap, "PerfHealth_crash");
                        } else {
                            a(linkedHashMap, "PerfHealth_exit");
                        }
                    }
                }
            }
            b(sharedPreferences, System.currentTimeMillis());
        }
    }

    public final void a(@NotNull Application application, @NotNull ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, @NotNull SharedPreferences sharedPreferences, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1664177365")) {
            iSurgeon.surgeon$dispatch("-1664177365", new Object[]{this, application, scheduledThreadPoolExecutor, sharedPreferences, Boolean.valueOf(z)});
            return;
        }
        kotlin.jvm.internal.i.f(scheduledThreadPoolExecutor, "executor");
        this.b = scheduledThreadPoolExecutor;
        this.a = sharedPreferences;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-616296222")) {
            iSurgeon2.surgeon$dispatch("-616296222", new Object[]{this, application, Boolean.valueOf(z)});
            return;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = this.b;
        if (scheduledThreadPoolExecutor2 == null) {
            return;
        }
        SharedPreferences sharedPreferences2 = this.a;
        kotlin.jvm.internal.i.c(sharedPreferences2);
        scheduledThreadPoolExecutor2.execute(new a(application, sharedPreferences2, z));
    }
}
