package com.alibaba.aliexpresshd;

import aj1.j;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.g0;
import androidx.p004work.Data;
import androidx.p004work.ExistingWorkPolicy;
import androidx.p004work.ListenableWorker;
import androidx.p004work.OneTimeWorkRequest;
import androidx.p004work.WorkManager;
import androidx.p004work.WorkerParameters;
import androidx.p004work.impl.WorkManagerImpl;
import androidx.p004work.impl.utils.CancelWorkRunnable;
import androidx.p004work.multiprocess.RemoteCoroutineWorker;
import androidx.p004work.multiprocess.RemoteListenableWorker;
import androidx.p004work.multiprocess.RemoteWorkerService;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.s;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.u;
import dh.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wf.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpresshd/PushPullUpWorker;", "Landroidx/work/multiprocess/RemoteCoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "a", "module-push_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PushPullUpWorker extends RemoteCoroutineWorker {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f8129a = new a();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @SuppressLint({"RestrictedApi"})
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2121020194")) {
                iSurgeon.surgeon$dispatch("-2121020194", new Object[]{this});
                return;
            }
            try {
                l.a("PushPullUpWorker", "PushPullUpWorker cancelPushWork", new Object[0]);
                WorkManagerImpl workManagerImpl = (WorkManagerImpl) WorkManager.getInstance(com.aidc.immortal.a.f6247a);
                workManagerImpl.getWorkTaskExecutor().executeOnBackgroundThread(CancelWorkRunnable.forName("PushPullUpWorker", workManagerImpl, false));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(g.a(th2));
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1991309074")) {
                iSurgeon.surgeon$dispatch("-1991309074", new Object[]{this});
                return;
            }
            try {
                a();
                e eVar = e.f16805a;
                if (!eVar.b() && eVar.f()) {
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    ComponentName componentName = new ComponentName(com.aidc.immortal.a.f6247a.getPackageName(), RemoteWorkerService.class.getName());
                    long jE = eVar.e();
                    Data dataBuild = new Data.Builder().putString(RemoteListenableWorker.ARGUMENT_PACKAGE_NAME, componentName.getPackageName()).putString(RemoteListenableWorker.ARGUMENT_CLASS_NAME, componentName.getClassName()).putInt("workTimes", 0).putString("startTimestamp", strValueOf).putLong("durationSet", jE).build();
                    i.e(dataBuild, "Builder()\n              …                 .build()");
                    OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(PushPullUpWorker.class).setInputData(dataBuild).setInitialDelay(jE, TimeUnit.MINUTES).build();
                    i.e(oneTimeWorkRequestBuild, "Builder(PushPullUpWorker…                 .build()");
                    WorkManager.getInstance(com.aidc.immortal.a.f6247a).enqueueUniqueWork("PushPullUpWorker", ExistingWorkPolicy.REPLACE, oneTimeWorkRequestBuild);
                    HashMap map = new HashMap();
                    map.put("startTimestamp", strValueOf);
                    map.put("duration", String.valueOf(jE));
                    j.e("StartPushWork", map);
                }
            } catch (Exception e10) {
                eu0.i.a("PushPullUpWorker_enqueueWork", e10);
            }
        }

        public final Pair c(AEApp aEApp) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-260591578")) {
                return (Pair) iSurgeon.surgeon$dispatch("-260591578", new Object[]{this, aEApp});
            }
            Object systemService = aEApp.getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return new Pair(Boolean.FALSE, -1);
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (i.a(runningAppProcessInfo.processName, aEApp.getPackageName())) {
                    return new Pair(Boolean.valueOf(runningAppProcessInfo.importance != 100), Integer.valueOf(runningAppProcessInfo.importance));
                }
            }
            return new Pair(Boolean.FALSE, -1);
        }

        public final boolean d(@NotNull String str) {
            String string;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-780167809")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-780167809", new Object[]{this, str})).booleanValue();
            }
            try {
                boolean zB = k.b();
                HashMap map = new HashMap();
                map.put("abTest", String.valueOf(zB));
                j.e("PushPullUpBeforeBackground", map);
                if (zB) {
                    AEApp aEApp = com.aidc.immortal.a.f6247a;
                    if (g0.b(aEApp)) {
                        i.e(aEApp, "getContext()");
                        Pair pairC = c(aEApp);
                        map.put("url", str);
                        Integer num = (Integer) pairC.getSecond();
                        String str2 = CodeInputView.EMPTY_TEXT;
                        if (num != null && (string = num.toString()) != null) {
                            str2 = string;
                        }
                        map.put("processImportance", str2);
                        if (((Boolean) pairC.getFirst()).booleanValue()) {
                            j.e("PushPullUpStart", map);
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(s.b(str, "isPushPullUp", "true")));
                            intent.addFlags(268435456);
                            intent.putExtra("processImportance", str2);
                            com.aidc.immortal.a.f6247a.startActivity(intent);
                            return true;
                        }
                        j.e("PushPullUpCancel", map);
                    }
                }
            } catch (Exception e10) {
                eu0.i.a("openPushUrlIfBackground", e10);
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPullUpWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        i.f(context, "appContext");
        i.f(workerParameters, "workerParams");
    }

    public final void a() {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "149063727")) {
            iSurgeon.surgeon$dispatch("149063727", new Object[]{this});
            return;
        }
        l.a("PushPullUpWorker", "PushPullUpWorker start", new Object[0]);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = getInputData().getString("startTimestamp");
        String str = CodeInputView.EMPTY_TEXT;
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        String strValueOf = String.valueOf(getInputData().getLong("durationSet", 0L));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1193735694")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1193735694", new Object[]{this})).booleanValue();
        } else {
            try {
                Object systemService = getApplicationContext().getSystemService("activity");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
                }
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ActivityManager.RunningAppProcessInfo next = it.next();
                            if (i.a(next.processName, getApplicationContext().getPackageName())) {
                                int i10 = next.importance;
                                if (i10 != 100 && i10 != 200 && i10 != 300 && i10 != 400) {
                                    break;
                                }
                                break;
                                break;
                                break;
                                break;
                            }
                        }
                        zBooleanValue = false;
                        break;
                    }
                }
                zBooleanValue = false;
                break;
            } catch (Exception unused) {
                j.g("isMainProcessAlive", (Map) null);
            }
        }
        linkedHashMap.put("startTimestamp", string);
        linkedHashMap.put("durationSet", strValueOf);
        linkedHashMap.put("workTimestamp", String.valueOf(jCurrentTimeMillis));
        if (string.length() > 0) {
            linkedHashMap.put("duration", String.valueOf((jCurrentTimeMillis - Long.parseLong(string)) / ((long) 1000)));
        }
        linkedHashMap.put("isMainProcessAlive", String.valueOf(zBooleanValue));
        String strC = u.c(getApplicationContext());
        l.a("PushPullUpWorker", i.l(strC, "当前进程: "), new Object[0]);
        if (strC != null) {
            str = strC;
        }
        linkedHashMap.put("processName", str);
        j.e("PushPullUpWorker", linkedHashMap);
    }

    @Override // androidx.p004work.multiprocess.RemoteCoroutineWorker
    @Nullable
    public final Object doRemoteWork(@NotNull kotlin.coroutines.e<? super ListenableWorker.Result> eVar) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-205326729")) {
            return iSurgeon.surgeon$dispatch("-205326729", new Object[]{this, eVar});
        }
        try {
            e eVar2 = e.f16805a;
            if (!eVar2.b() && eVar2.f()) {
                a();
                int i10 = getInputData().getInt("workTimes", -1);
                if (i10 > 0 && i10 < eVar2.g() - 1) {
                    long j10 = getInputData().getLong("durationSet", eVar2.e());
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    ComponentName componentName = new ComponentName(com.aidc.immortal.a.f6247a.getPackageName(), RemoteWorkerService.class.getName());
                    Data dataBuild = new Data.Builder().putString(RemoteListenableWorker.ARGUMENT_PACKAGE_NAME, componentName.getPackageName()).putString(RemoteListenableWorker.ARGUMENT_CLASS_NAME, componentName.getClassName()).putInt("workTimes", i10 + 1).putString("startTimestamp", strValueOf).putLong("durationSet", j10).build();
                    i.e(dataBuild, "Builder()\n              …                 .build()");
                    OneTimeWorkRequest oneTimeWorkRequestBuild = new OneTimeWorkRequest.Builder(PushPullUpWorker.class).setInputData(dataBuild).setInitialDelay(j10, TimeUnit.MINUTES).build();
                    i.e(oneTimeWorkRequestBuild, "Builder(PushPullUpWorker…                 .build()");
                    WorkManager.getInstance(com.aidc.immortal.a.f6247a).enqueueUniqueWork("PushPullUpWorker", ExistingWorkPolicy.REPLACE, oneTimeWorkRequestBuild);
                }
                ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
                i.e(resultSuccess, "success()");
                return resultSuccess;
            }
            f8129a.a();
            ListenableWorker.Result resultSuccess2 = ListenableWorker.Result.success();
            i.e(resultSuccess2, "success()");
            return resultSuccess2;
        } catch (Exception e10) {
            eu0.i.a("PushPullUpWorker_doWork", e10);
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            i.e(resultFailure, "failure()");
            return resultFailure;
        }
    }
}
