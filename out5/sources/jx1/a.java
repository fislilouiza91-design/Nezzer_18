package jx1;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Process;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.IInteractingListener;
import com.taobao.tao.remotebusiness.InteractOption;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.remotebusiness.RequestPoolManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import com.uc.webview.export.extension.UCCore;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements ix1.a {
    /* JADX WARN: Code duplicated, block: B:72:0x01a9  */
    @Override // ix1.a
    public final String a(hx1.a aVar) {
        MtopResponse mtopResponse;
        String str;
        hx1.a aVar2;
        boolean z;
        boolean zD;
        boolean z2;
        MtopResponse mtopResponse2 = aVar.c;
        if (419 != mtopResponse2.getResponseCode()) {
            return "CONTINUE";
        }
        Map<String, List<String>> headerFields = mtopResponse2.getHeaderFields();
        String strA = fx1.a.a("Bx-action", headerFields);
        MtopBuilder mtopBuilder = aVar.n;
        Mtop mtop = aVar.a;
        String str2 = mtopBuilder.mtopProp.userInfo;
        if (InteractOption.LOGIN.equals(strA) && ((z2 = mtopBuilder instanceof MtopBusiness))) {
            MtopBusiness mtopBusiness = (MtopBusiness) mtopBuilder;
            RequestPoolManager.getPool(RequestPoolManager.Type.SESSION).addToRequestPool(mtop, str2, mtopBusiness);
            if (z2) {
                mtopsdk.mtop.common.b bVar = mtopBusiness.listener;
                if (bVar instanceof IInteractingListener) {
                    ((IInteractingListener) bVar).onInteract(InteractOption.LOGIN);
                }
            }
            RemoteLogin.login(mtop, str2, true, mtopBuilder);
            return "STOP";
        }
        String strA2 = fx1.a.a("location", headerFields);
        fx1.a.a("x-location-ext", headerFields);
        tx1.a aVar3 = aVar.a.d;
        ox1.a aVar4 = aVar3.s;
        Context context = aVar3.e;
        if (aVar4 == null || !c3.e(strA2)) {
            mtopResponse = mtopResponse2;
            str = "STOP";
            aVar2 = aVar;
            TBSdkLog.d("mtopsdk.AntiAttackAfterFilter", aVar2.h, "didn't register AntiAttackHandler.");
        } else {
            AtomicInteger atomicInteger = mtopsdk.common.util.c.a;
            if (!tx1.c.r.C) {
                zD = mtopsdk.xstate.b.d();
            } else if (context == null) {
                zD = false;
            } else {
                try {
                    int iMyPid = Process.myPid();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                    if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ActivityManager.RunningAppProcessInfo next = it.next();
                                if (next.pid == iMyPid) {
                                    z = next.importance != 100;
                                    try {
                                        TBSdkLog.d("mtopsdk.MtopUtils", null, "get current process is background succeed, result=" + z);
                                    } catch (Throwable th) {
                                        th = th;
                                        TBSdkLog.d("mtopsdk.MtopUtils", null, "get current process whether background exception, " + th.getMessage());
                                    }
                                    zD = z;
                                }
                            }
                            TBSdkLog.d("mtopsdk.MtopUtils", null, "get current process whether background exception, " + th.getMessage());
                            zD = z;
                        }
                    }
                    zD = false;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
            }
            if (zD) {
                mtopResponse = mtopResponse2;
                str = "STOP";
                aVar2 = aVar;
                TBSdkLog.d("mtopsdk.AntiAttackAfterFilter", aVar2.h, "didn't register AntiAttackHandler.");
            } else {
                ox1.a.RunnableC0144a runnableC0144a = aVar4.e;
                Handler handler = aVar4.c;
                Context context2 = aVar4.d;
                String string = new StringBuilder(strA2).toString();
                boolean zD2 = mtopsdk.xstate.b.d();
                if (TBSdkLog.h(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.g("mtopsdk.AntiAttackHandlerImpl", null, "[handle]execute new 419 Strategy,location=" + string + ", isBackground=" + zD2);
                }
                AtomicBoolean atomicBoolean = aVar4.a;
                if (atomicBoolean.compareAndSet(false, true)) {
                    try {
                        mtopResponse = mtopResponse2;
                        try {
                            long j = tx1.c.r.x;
                            handler.postDelayed(runnableC0144a, j > 0 ? j * 1000 : 20000L);
                            Intent intent = new Intent();
                            intent.setAction("mtopsdk.mtop.antiattack.checkcode.validate.activity_action");
                            intent.setPackage(context2.getPackageName());
                            intent.setFlags(UCCore.VERIFY_POLICY_SO_QUICK);
                            intent.putExtra("Location", string);
                            context2.startActivity(intent);
                            context2.registerReceiver(aVar4.f, aVar4.b);
                        } catch (Exception e) {
                            e = e;
                            atomicBoolean.set(false);
                            handler.removeCallbacks(runnableC0144a);
                            RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).failAllRequest(Mtop.instance("INNER", context2), "", "ANDROID_SYS_API_41X_ANTI_ATTACK", "哎哟喂,被挤爆啦,请稍后重试(419)!");
                            TBSdkLog.j("mtopsdk.AntiAttackHandlerImpl", null, "[handle] execute new 419 Strategy error.", e);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        mtopResponse = mtopResponse2;
                    }
                } else {
                    TBSdkLog.g("mtopsdk.AntiAttackHandlerImpl", null, "isHandling");
                    mtopResponse = mtopResponse2;
                }
                if (mtopBuilder instanceof MtopBusiness) {
                    RequestPoolManager.getPool(RequestPoolManager.Type.ANTI).addToRequestPool(mtop, "", (MtopBusiness) mtopBuilder);
                    return "STOP";
                }
                aVar2 = aVar;
            }
        }
        MtopResponse mtopResponse3 = mtopResponse;
        mtopResponse3.setRetCode("ANDROID_SYS_API_41X_ANTI_ATTACK");
        mtopResponse3.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(419)!");
        if (TBSdkLog.h(TBSdkLog.LogEnable.WarnEnable)) {
            TBSdkLog.i("mtopsdk.AntiAttackAfterFilter", aVar2.h, "[doAfter] execute AntiAttackAfterFilter apiKey=" + aVar2.b.getKey());
        }
        nx1.a.b(aVar2);
        return str;
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.AntiAttackAfterFilter";
    }
}
