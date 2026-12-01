package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.aliexpress.res.widget.rounded.RoundedImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.optimize.startup.abtest.StartupAB;
import com.aliexpress.component.monitor.PLogger;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.update.service.IUpdateService;
import com.taobao.application.common.ApmManager;
import com.taobao.monitor.adapter.SimpleApmInitiator;
import com.taobao.monitor.adapter.test.H5ProcedureGetterBridge;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.extension.ProcessExtensionManager;
import com.taobao.monitor.impl.extension.ViewProcessExtension;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t`\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J+\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0010\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0017\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042&\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u0001`\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitApm;", "Lcom/aliexpress/module/launcher/task/AeTaggedTask;", "<init>", "()V", "Landroid/app/Application;", "application", InitSecurityBridge.BLANK_STRING, "deviceId", "Ljava/util/HashMap;", InitSecurityBridge.BLANK_STRING, "Lkotlin/collections/HashMap;", "getApmMap", "(Landroid/app/Application;Ljava/lang/String;)Ljava/util/HashMap;", "Lkotlin/l;", "publishBizInfo", "publishStartupAB", "message", InitSecurityBridge.BLANK_STRING, "obj", "getMsgImpl", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "app", "params", "onExcute", "(Landroid/app/Application;Ljava/util/HashMap;)V", InitSecurityBridge.BLANK_STRING, "needRecordInitCost", "()Z", "Companion", "a", "ApmCountryReceiver", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InitApm extends AeTaggedTask {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TAG = "InitApm";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/app/init/tasks/InitApm$ApmCountryReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/l;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ApmCountryReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1487633788")) {
                iSurgeon.surgeon$dispatch("-1487633788", new Object[]{this, context, intent});
                return;
            }
            kotlin.jvm.internal.i.f(context, "context");
            kotlin.jvm.internal.i.f(intent, "intent");
            bl.b.m.h = tg0.e.q().g();
        }
    }

    public static final class b extends ViewProcessExtension {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int getViewCalculateType(Page page, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1423702418")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1423702418", new Object[]{this, page, view})).intValue();
            }
            kotlin.jvm.internal.i.f(view, "v");
            return ((view instanceof RoundedImageView) && (((RoundedImageView) view).getDrawable() instanceof com.alibaba.aliexpress.res.widget.rounded.b)) ? 1 : 0;
        }
    }

    public InitApm() {
        super(TAG);
        shouldRunImmediately(false);
    }

    private final HashMap<String, Object> getApmMap(Application application, String deviceId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-975471922")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-975471922", new Object[]{this, application, deviceId});
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("deviceId", deviceId);
        map.put("onlineAppKey", um.a.a);
        map.put("appVersion", wa0.b.c());
        map.put("process", com.aliexpress.service.utils.u.c(application));
        map.put("ttid", wa0.a.b());
        map.put("channel", wa0.a.a());
        kotlin.jvm.internal.i.d(application, "null cannot be cast to non-null type com.aliexpress.module.launcher.BaseInitApplication");
        map.put("launchStartTime", Long.valueOf(((BaseInitApplication) application).getApplicationInitTimeForAPM()));
        map.put("country", tg0.e.q().g());
        return map;
    }

    private final String getMsgImpl(String message, Object[] obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1602973594")) {
            return (String) iSurgeon.surgeon$dispatch("-1602973594", new Object[]{this, message, obj});
        }
        StringBuilder sb = new StringBuilder();
        if (obj.length == 0) {
            sb.append(message);
        } else if (message == null || message.length() == 0 || !kotlin.text.w.u(message, "%", false)) {
            sb.append(message);
            for (Object obj2 : obj) {
                sb.append(" ");
                sb.append(obj2);
            }
            kotlin.l lVar = kotlin.l.a;
        } else {
            try {
                Object[] objArrCopyOf = Arrays.copyOf(obj, obj.length);
                message = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            } catch (Throwable unused) {
            }
            sb.append(message);
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "toString(...)");
        return string;
    }

    private final void publishBizInfo() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-28247130")) {
            iSurgeon.surgeon$dispatch("-28247130", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        IUpdateService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IUpdateService.class);
        if (serviceInstance != null) {
            map.put("newDeviceLevel", String.valueOf(serviceInstance.getDeviceLevel()));
        }
        if (serviceInstance != null) {
            int deviceScore = serviceInstance.getDeviceScore();
            map.put("newDeviceScore", String.valueOf(deviceScore));
            com.aliexpress.module.launcher.monitor.util.a.b(TAG, "new deviceScore: %s", new Object[]{Integer.valueOf(deviceScore)});
        }
        x90.b bVar = x90.b.a;
        String strC = bVar.c();
        if (!TextUtils.isEmpty(strC)) {
            map.put("startupUrl", strC);
        }
        String strB = bVar.b();
        if (!TextUtils.isEmpty(strB)) {
            map.put("startupReferrer", strB);
        }
        com.aliexpress.app.optimize.startup.abtest.d dVar = com.aliexpress.app.optimize.startup.abtest.d.a;
        map.put("enableNewGenerator", String.valueOf(dVar.a()));
        map.put("launchStrategy", dVar.b());
        m7.a aVar = m7.b.a.a.a;
        if (aVar == null) {
            return;
        }
        if (m7.c.a) {
            try {
                map = new HashMap(map);
            } catch (Exception unused) {
                map = new HashMap();
            }
        }
        aVar.pub("custom_biz_info", map);
    }

    private final void publishStartupAB() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105803529")) {
            iSurgeon.surgeon$dispatch("105803529", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put("isEnable", String.valueOf(StartupAB.G().U()));
        m7.a aVar = m7.b.a.a.a;
        if (aVar == null) {
            return;
        }
        if (m7.c.a) {
            try {
                map = new HashMap(map);
            } catch (Exception unused) {
                map = new HashMap();
            }
        }
        aVar.pubAB("StartupAB", map);
    }

    public boolean needRecordInitCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903253352")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-903253352", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onExcute(@Nullable Application app, @Nullable HashMap<String, Object> params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733159689")) {
            iSurgeon.surgeon$dispatch("-733159689", new Object[]{this, app, params});
            return;
        }
        String strC = ne.a.c(app);
        kotlin.jvm.internal.i.c(strC);
        HashMap<String, Object> apmMap = getApmMap(app, strC);
        DynamicConstants.needFragment = true;
        if (StartupAB.G().l()) {
            DynamicConstants.needFrameData = true;
        }
        Global.instance().setTtid(wa0.a.b());
        new SimpleApmInitiator().init(app, apmMap);
        try {
            ProcessExtensionManager.getInstance().setViewProcessExtension(new b());
            WVPluginManager.registerPlugin("H5ProcedureGetterBridge", H5ProcedureGetterBridge.class, false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        publishBizInfo();
        publishStartupAB();
        s90.b.a();
        if (cd0.j.a.a()) {
            Logger.setDebug(true);
            DataLoggerUtils.setDataLogger(PLogger.a);
        } else {
            Logger.setDebug(false);
        }
        if (com.aliexpress.module.launcher.monitor.util.a.a) {
            Logger.setDebug(true);
        }
        bl.b.m.h = tg0.e.q().g();
        if (app != null) {
            l2.a.b(app).c(new ApmCountryReceiver(), new IntentFilter("country_changed_broadcast_event"));
        }
        ApmManager.addPageListener(new cd0.b());
        ApmManager.addApmEventListener(cd0.a.a);
    }
}
