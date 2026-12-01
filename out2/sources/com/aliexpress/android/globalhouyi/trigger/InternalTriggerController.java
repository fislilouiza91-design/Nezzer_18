package com.aliexpress.android.globalhouyi.trigger;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.utils.Monitor;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Monitor.TargetClass
public final class InternalTriggerController implements Application.ActivityLifecycleCallbacks {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Monitor.TargetField
    public static final o30.a b = o30.b.c();
    public volatile WeakReference<Activity> a;

    public class FragmentSwitchBroadcastReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final InternalTriggerController a;

        public FragmentSwitchBroadcastReceiver(InternalTriggerController internalTriggerController) {
            this.a = internalTriggerController;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303155931")) {
                iSurgeon.surgeon$dispatch("303155931", new Object[]{this, context, intent});
                return;
            }
            try {
                String stringExtra = intent.getStringExtra("fragment_name");
                String stringExtra2 = intent.getStringExtra("fragment_param");
                String stringExtra3 = intent.getStringExtra("extra_params");
                boolean booleanExtra = intent.getBooleanExtra("fragment_need_activity_param", false);
                if (TextUtils.isEmpty(stringExtra)) {
                    t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "FragmentSwitchBroadcastReceiver.onReceive?fragmentName is empty", new Object[0]);
                    return;
                }
                if (stringExtra2 == null) {
                    stringExtra2 = InitSecurityBridge.BLANK_STRING;
                }
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "FragmentSwitchBroadcastReceiver.onReceive.fragmentName=%s,param=%s,needAcParam=%s", stringExtra, stringExtra2, Boolean.valueOf(booleanExtra));
                if (TextUtils.isEmpty(stringExtra3) || !stringExtra3.contains("clean")) {
                    InternalTriggerController.a(this.a, stringExtra, stringExtra2, booleanExtra);
                } else {
                    String curActivityKeyCode = InternalTriggerController.b.getCurActivityKeyCode();
                    r30.c.L().v(InternalTriggerController.j(curActivityKeyCode, stringExtra), curActivityKeyCode, false, false);
                }
            } catch (Throwable th) {
                t30.f.h("FragmentSwitchBroadcastReceiver.onReceive.fail", th);
            }
        }
    }

    public class InternalBroadcastReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public InternalBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str = InitSecurityBridge.BLANK_STRING;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-628920076")) {
                iSurgeon.surgeon$dispatch("-628920076", new Object[]{this, context, intent});
                return;
            }
            try {
                String stringExtra = intent.getStringExtra("event");
                String stringExtra2 = intent.getStringExtra("param");
                String stringExtra3 = intent.getStringExtra("extra_params");
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "InternalBroadcastReceiver.onReceive?uri=%s&param=%s", stringExtra, stringExtra2);
                if (TextUtils.isEmpty(stringExtra)) {
                    return;
                }
                if (InternalTriggerController.this.h() == null) {
                    t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, "InternalBroadcastReceiver.onReceive curActivity is empty.", new Object[0]);
                    return;
                }
                if (stringExtra2 != null) {
                    str = stringExtra2;
                }
                if (!stringExtra.startsWith("poplayer://") && !TextUtils.isEmpty(stringExtra3) && stringExtra3.contains("clean")) {
                    String curActivityKeyCode = InternalTriggerController.b.getCurActivityKeyCode();
                    r30.c.L().v(curActivityKeyCode, curActivityKeyCode, true, false);
                }
                r30.c.L().J(stringExtra, str, "Broadcast_ACTION_POP");
            } catch (Throwable th) {
                t30.f.h("InternalBroadcastReceiver.onReceive.fail", th);
            }
        }
    }

    public InternalTriggerController(Application application) {
        application.registerActivityLifecycleCallbacks(this);
        l2.a.b(application).c(new InternalBroadcastReceiver(), new IntentFilter("com.alibaba.poplayer.PopLayer.action.POP"));
        l2.a.b(application).c(new FragmentSwitchBroadcastReceiver(this), new IntentFilter("com.alibaba.poplayer.PopLayer.action.FRAGMENT_SWITCH"));
    }

    public static void a(InternalTriggerController internalTriggerController, String str, String str2, boolean z) {
        internalTriggerController.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-282905630")) {
            iSurgeon.surgeon$dispatch("-282905630", new Object[]{internalTriggerController, str, str2, Boolean.valueOf(z)});
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            internalTriggerController.o(internalTriggerController.h(), str, str2, z);
        } catch (Throwable th) {
            t30.f.h("EventManager.onFragmentResumed.fail.", th);
        }
    }

    public static String c(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1286048879") ? (String) iSurgeon.surgeon$dispatch("-1286048879", new Object[]{activity}) : i(activity, null);
    }

    public static String d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "752260291") ? (String) iSurgeon.surgeon$dispatch("752260291", new Object[0]) : b.getCurActivityInfo();
    }

    public static String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "374841133") ? (String) iSurgeon.surgeon$dispatch("374841133", new Object[0]) : b.getCurActivityKeyCode();
    }

    public static String f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1097068732") ? (String) iSurgeon.surgeon$dispatch("1097068732", new Object[0]) : b.getCurKeyCode();
    }

    public static String g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1406023748") ? (String) iSurgeon.surgeon$dispatch("-1406023748", new Object[0]) : b.getCurUri();
    }

    public static String i(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-157628074")) {
            return (String) iSurgeon.surgeon$dispatch("-157628074", new Object[]{activity, str});
        }
        if (activity == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(activity.getClass().getName());
        sb.append("@");
        sb.append(Integer.toHexString(activity.hashCode()));
        if (!TextUtils.isEmpty(str)) {
            sb.append("_frg_");
            sb.append(str);
        }
        return sb.toString();
    }

    public static String j(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959773918")) {
            return (String) iSurgeon.surgeon$dispatch("959773918", new Object[]{str, str2});
        }
        if (TextUtils.isEmpty(str)) {
            return InitSecurityBridge.BLANK_STRING;
        }
        StringBuilder sbA = m0.b.a(str);
        if (!TextUtils.isEmpty(str2)) {
            sbA.append("_frg_");
            sbA.append(str2);
        }
        return sbA.toString();
    }

    public static boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-16727241") ? ((Boolean) iSurgeon.surgeon$dispatch("-16727241", new Object[0])).booleanValue() : b.isCurActivityMainProcess();
    }

    public static boolean l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1308823742")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1308823742", new Object[]{str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && str.contains("_frg_");
    }

    public final String b(Activity activity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2045692569")) {
            return (String) iSurgeon.surgeon$dispatch("-2045692569", new Object[]{this, activity, str});
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String strGenerateUri = PopLayer.m().o() != null ? PopLayer.m().o().generateUri(activity, str) : null;
        if (!TextUtils.isEmpty(strGenerateUri)) {
            return strGenerateUri;
        }
        if (zIsEmpty) {
            return activity.getClass().getName();
        }
        return activity.getClass().getName() + "." + str;
    }

    public final Activity h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-45496010") ? (Activity) iSurgeon.surgeon$dispatch("-45496010", new Object[]{this}) : (Activity) t30.k.d(this.a);
    }

    public final boolean m(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "187475840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("187475840", new Object[]{this, activity})).booleanValue();
        }
        boolean zIsAnnotationPresent = activity.getClass().isAnnotationPresent(PopLayer.PopupOnlyManually.class);
        boolean zY = PopLayer.m().y(activity.getClass().getName());
        t30.f.f("EventManager.isManualPopup?contains=%s&isAnnotationPresent=%s", Boolean.valueOf(zY), Boolean.valueOf(zIsAnnotationPresent));
        return zY || zIsAnnotationPresent;
    }

    public final boolean n(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1479208643")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1479208643", new Object[]{this, str, str2})).booleanValue();
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return str.equals(str2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:27:0x0099 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a3 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c1 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00df A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0118 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0134 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0164 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0175 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:64:0x019d A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b6 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01f2 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:6:0x003f, B:9:0x0047, B:11:0x004d, B:13:0x0057, B:17:0x0069, B:19:0x006f, B:25:0x0089, B:27:0x0099, B:30:0x00a3, B:32:0x00ad, B:35:0x00cd, B:33:0x00c1, B:37:0x00d5, B:39:0x00df, B:41:0x00e7, B:43:0x0118, B:52:0x014d, B:56:0x0164, B:57:0x016b, B:60:0x0175, B:62:0x0184, B:64:0x019d, B:73:0x01cb, B:75:0x01d9, B:84:0x0207, B:87:0x0229, B:89:0x0233, B:76:0x01f2, B:78:0x01f8, B:80:0x01fe, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:44:0x0134, B:46:0x013e, B:48:0x0144), top: B:93:0x003f }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0206  */
    public final void o(Activity activity, String str, String str2, boolean z) {
        String strGenerateActivityInfo;
        String str3;
        String str4;
        String str5;
        boolean zM;
        String curFragmentName;
        String strI;
        boolean zN;
        ISurgeon iSurgeon;
        String str6;
        String str7;
        boolean zBooleanValue;
        boolean z2;
        String strB;
        String curUri;
        ISurgeon iSurgeon2;
        boolean zBooleanValue2;
        String curKeyCode;
        ISurgeon iSurgeon3;
        boolean zBooleanValue3;
        ISurgeon iSurgeon4;
        boolean zIsAnnotationPresent;
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2082689591")) {
            iSurgeon5.surgeon$dispatch("2082689591", new Object[]{this, activity, str, str2, Boolean.valueOf(z)});
            return;
        }
        try {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (z && TextUtils.isEmpty(str2)) {
                strGenerateActivityInfo = PopLayer.m().o() != null ? PopLayer.m().o().generateActivityInfo(activity) : str2;
                if (TextUtils.isEmpty(strGenerateActivityInfo)) {
                    strGenerateActivityInfo = PopLayer.m().b(activity);
                    str3 = strGenerateActivityInfo;
                }
                if (zIsEmpty) {
                    str4 = InitSecurityBridge.BLANK_STRING;
                } else {
                    str4 = "[isFragmentResume:true]";
                }
                str5 = strGenerateActivityInfo;
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, str4.concat("ActivityResumedTrigger."), new Object[0]);
                if (activity == null) {
                    t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.activity is null"));
                    return;
                }
                if (!zIsEmpty) {
                    iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-198639846")) {
                        zIsAnnotationPresent = ((Boolean) iSurgeon4.surgeon$dispatch("-198639846", new Object[]{this, activity})).booleanValue();
                    } else {
                        zIsAnnotationPresent = activity.getClass().isAnnotationPresent(PopLayer.PopupAllowedFromFragment.class);
                    }
                    if (!zIsAnnotationPresent) {
                        t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.sAllowedPopupFromFragmentNotice=false"));
                        return;
                    }
                }
                if (!PopLayer.m().C(activity)) {
                    t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.is not validActivity."));
                    return;
                }
                zM = m(activity);
                o30.a aVar = b;
                String curKeyCode2 = aVar.getCurKeyCode();
                String curActivityKeyCode = aVar.getCurActivityKeyCode();
                curFragmentName = aVar.getCurFragmentName();
                String strC = c(activity);
                strI = i(activity, str);
                zN = n(curActivityKeyCode, strC);
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-25985587")) {
                    str6 = "ActivityResumedTrigger.posttoService{uri:%s,param:%s}";
                    str7 = "ActivityResumedTrigger.isManualPopup.";
                    zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-25985587", new Object[]{this, curFragmentName, str})).booleanValue();
                } else {
                    str6 = "ActivityResumedTrigger.posttoService{uri:%s,param:%s}";
                    str7 = "ActivityResumedTrigger.isManualPopup.";
                    if (TextUtils.isEmpty(curFragmentName) && !TextUtils.isEmpty(str) && curFragmentName.equals(str)) {
                        zBooleanValue = true;
                    } else {
                        zBooleanValue = false;
                    }
                }
                c30.b.a().onJumpPageResume(strI);
                z2 = zBooleanValue;
                strB = b(activity, str);
                h30.a.c(activity, strB, str3);
                if (zN) {
                    if (zIsEmpty) {
                        if (!zM) {
                            r30.c.L().x();
                        }
                        t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.isSameActivity."));
                        return;
                    } else if (z2) {
                        r30.c.L().x();
                        t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.isSameActivity and isSameFragment."));
                        return;
                    }
                }
                boolean zIsPreActivityFinishing = aVar.isPreActivityFinishing();
                r30.c.L().v(curKeyCode2, curActivityKeyCode, zIsPreActivityFinishing, zIsPreActivityFinishing);
                curUri = aVar.getCurUri();
                iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1737822558")) {
                    zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1737822558", new Object[]{this, curUri, strB})).booleanValue();
                } else if (TextUtils.isEmpty(curUri) && !TextUtils.isEmpty(strB) && curUri.equals(strB)) {
                    zBooleanValue2 = true;
                } else {
                    zBooleanValue2 = false;
                }
                curKeyCode = aVar.getCurKeyCode();
                iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1700307618")) {
                    zBooleanValue3 = ((Boolean) iSurgeon3.surgeon$dispatch("1700307618", new Object[]{this, curKeyCode, strI})).booleanValue();
                } else if (TextUtils.isEmpty(curKeyCode) && !TextUtils.isEmpty(strI) && curKeyCode.equals(strI)) {
                    zBooleanValue3 = true;
                } else {
                    zBooleanValue3 = false;
                }
                this.a = new WeakReference<>(activity);
                aVar.updateCurPageInfo(strC, str, strI, strB, str5, activity.isFinishing());
                com.aliexpress.android.globalhouyi.layermanager.d.f().l(activity, zBooleanValue3, zBooleanValue2, zN);
                if (!zM && zIsEmpty) {
                    t30.f.e("triggerEvent", str4.concat(str7));
                    return;
                }
                PopLayer.m().L(curKeyCode2, strI);
                r30.c.L().M();
                r30.c.L().y();
                t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, str4.concat(str6), strB, str5);
                c30.b.a().updateJumpInfo(strB, str5, strI);
            }
            strGenerateActivityInfo = str2;
            str3 = InitSecurityBridge.BLANK_STRING;
            if (zIsEmpty) {
                str4 = "[isFragmentResume:true]";
            } else {
                str4 = InitSecurityBridge.BLANK_STRING;
            }
            str5 = strGenerateActivityInfo;
            t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, str4.concat("ActivityResumedTrigger."), new Object[0]);
            if (activity == null) {
                t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.activity is null"));
                return;
            }
            if (!zIsEmpty) {
                iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-198639846")) {
                    zIsAnnotationPresent = ((Boolean) iSurgeon4.surgeon$dispatch("-198639846", new Object[]{this, activity})).booleanValue();
                } else {
                    zIsAnnotationPresent = activity.getClass().isAnnotationPresent(PopLayer.PopupAllowedFromFragment.class);
                }
                if (!zIsAnnotationPresent) {
                    t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.sAllowedPopupFromFragmentNotice=false"));
                    return;
                }
            }
            if (!PopLayer.m().C(activity)) {
                t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.is not validActivity."));
                return;
            }
            zM = m(activity);
            o30.a aVar2 = b;
            String curKeyCode3 = aVar2.getCurKeyCode();
            String curActivityKeyCode2 = aVar2.getCurActivityKeyCode();
            curFragmentName = aVar2.getCurFragmentName();
            String strC2 = c(activity);
            strI = i(activity, str);
            zN = n(curActivityKeyCode2, strC2);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-25985587")) {
                str6 = "ActivityResumedTrigger.posttoService{uri:%s,param:%s}";
                str7 = "ActivityResumedTrigger.isManualPopup.";
                zBooleanValue = ((Boolean) iSurgeon.surgeon$dispatch("-25985587", new Object[]{this, curFragmentName, str})).booleanValue();
            } else {
                str6 = "ActivityResumedTrigger.posttoService{uri:%s,param:%s}";
                str7 = "ActivityResumedTrigger.isManualPopup.";
                if (TextUtils.isEmpty(curFragmentName)) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = false;
                }
            }
            c30.b.a().onJumpPageResume(strI);
            z2 = zBooleanValue;
            strB = b(activity, str);
            h30.a.c(activity, strB, str3);
            if (zN) {
                if (zIsEmpty) {
                    if (!zM) {
                        r30.c.L().x();
                    }
                    t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.isSameActivity."));
                    return;
                } else if (z2) {
                    r30.c.L().x();
                    t30.f.e("triggerEvent", str4.concat("ActivityResumedTrigger.isSameActivity and isSameFragment."));
                    return;
                }
            }
            boolean zIsPreActivityFinishing2 = aVar2.isPreActivityFinishing();
            r30.c.L().v(curKeyCode3, curActivityKeyCode2, zIsPreActivityFinishing2, zIsPreActivityFinishing2);
            curUri = aVar2.getCurUri();
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1737822558")) {
                zBooleanValue2 = ((Boolean) iSurgeon2.surgeon$dispatch("-1737822558", new Object[]{this, curUri, strB})).booleanValue();
            } else if (TextUtils.isEmpty(curUri)) {
                zBooleanValue2 = false;
            } else {
                zBooleanValue2 = false;
            }
            curKeyCode = aVar2.getCurKeyCode();
            iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1700307618")) {
                zBooleanValue3 = ((Boolean) iSurgeon3.surgeon$dispatch("1700307618", new Object[]{this, curKeyCode, strI})).booleanValue();
            } else if (TextUtils.isEmpty(curKeyCode)) {
                zBooleanValue3 = false;
            } else {
                zBooleanValue3 = false;
            }
            this.a = new WeakReference<>(activity);
            aVar2.updateCurPageInfo(strC2, str, strI, strB, str5, activity.isFinishing());
            com.aliexpress.android.globalhouyi.layermanager.d.f().l(activity, zBooleanValue3, zBooleanValue2, zN);
            if (!zM) {
            }
            PopLayer.m().L(curKeyCode3, strI);
            r30.c.L().M();
            r30.c.L().y();
            t30.f.g("triggerEvent", InitSecurityBridge.BLANK_STRING, str4.concat(str6), strB, str5);
            c30.b.a().updateJumpInfo(strB, str5, strI);
        } catch (Throwable th) {
            t30.f.h("EventManager.onActivityOrInnerViewResumed.fail.", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392735062")) {
            iSurgeon.surgeon$dispatch("1392735062", new Object[]{this, activity, bundle});
            return;
        }
        try {
            t30.f.f("EventManager.onActivityCreated.activity{%s}.withParam{%s}", activity.getClass().getName(), activity.getIntent() == null ? null : activity.getIntent().getDataString());
        } catch (Throwable th) {
            t30.f.h("EventManager.onActivityCreated.error", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String name;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1703760621")) {
            iSurgeon.surgeon$dispatch("1703760621", new Object[]{this, activity});
            return;
        }
        if (activity != null) {
            try {
                name = activity.getClass().getName();
            } catch (Throwable th) {
                t30.f.h("EventManager.onActivityDestroyed.clean.error.", th);
                return;
            }
        } else {
            name = InitSecurityBridge.BLANK_STRING;
        }
        t30.f.f("EventManager.onActivityDestroyed.activity{%s}", name);
        if (activity != null) {
            String strC = c(activity);
            o30.a aVar = b;
            r30.c.L().w(activity, i(activity, aVar.getPreFragmentName(strC)));
            com.aliexpress.android.globalhouyi.layermanager.d.f().b(strC);
            PopLayer.m().J(activity);
            aVar.clearKeyCodeMap(strC);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String name;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1489373722")) {
            iSurgeon.surgeon$dispatch("1489373722", new Object[]{this, activity});
            return;
        }
        if (activity != null) {
            try {
                name = activity.getClass().getName();
            } catch (Throwable th) {
                t30.f.h("EventManager.onActivityPaused.clean.error.", th);
                return;
            }
        } else {
            name = InitSecurityBridge.BLANK_STRING;
        }
        t30.f.f("EventManager.onActivityPaused.activity{%s}", name);
        r30.c.L().D();
        r30.c.L().t(activity);
        if (activity != null) {
            String strC = c(activity);
            o30.a aVar = b;
            String strI = i(activity, aVar.getCurFragmentName());
            boolean zIsFinishing = activity.isFinishing();
            aVar.updateIsPreActivityFinishing(zIsFinishing);
            if (zIsFinishing) {
                r30.c.L().v(strI, strC, true, true);
                com.aliexpress.android.globalhouyi.layermanager.d.f().b(strC);
                PopLayer.m().J(activity);
                aVar.clearKeyCodeMap(strC);
            }
            c30.b.a().onJumpPagePause(strI);
            h30.a.d(activity, b(activity, aVar.getCurFragmentName()), PopLayer.m().b(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462556497")) {
            iSurgeon.surgeon$dispatch("-1462556497", new Object[]{this, activity});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1745777076")) {
            iSurgeon2.surgeon$dispatch("-1745777076", new Object[]{this, activity});
        } else {
            try {
                b.updateIsCurActivityMainProcess(PopLayer.m().x());
                o(activity, null, null, true);
                r30.c.L().u(activity);
                t30.c.a().c();
            } catch (Throwable th) {
                t30.f.h("onActivityResumed error", th);
            }
        }
        t30.f.f("EventManager.onActivityResumed.activity{%s}", activity != null ? activity.getClass().getName() : InitSecurityBridge.BLANK_STRING);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957008083")) {
            iSurgeon.surgeon$dispatch("-957008083", new Object[]{this, activity, bundle});
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018154821")) {
            iSurgeon.surgeon$dispatch("2018154821", new Object[]{this, activity});
        } else {
            t30.f.f("EventManager.onActivityStarted.activity{%s}", activity.getClass().getName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        String name;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1809323385")) {
            iSurgeon.surgeon$dispatch("1809323385", new Object[]{this, activity});
            return;
        }
        if (activity != null) {
            try {
                name = activity.getClass().getName();
            } catch (Throwable th) {
                t30.f.h("EventManager.onActivityPaused.clean.error.", th);
                return;
            }
        } else {
            name = InitSecurityBridge.BLANK_STRING;
        }
        t30.f.f("EventManager.onActivityStopped.activity{%s}", name);
        if (activity != null) {
            o30.a aVar = b;
            String curActivityKeyCode = aVar.getCurActivityKeyCode();
            String strC = c(activity);
            String strJ = j(strC, aVar.getPreFragmentName(strC));
            boolean zN = n(strC, curActivityKeyCode);
            boolean zIsFinishing = activity.isFinishing();
            if (!zN) {
                r30.c.L().v(strJ, strC, zIsFinishing, zIsFinishing);
            }
            if (zIsFinishing) {
                com.aliexpress.android.globalhouyi.layermanager.d.f().b(strC);
                PopLayer.m().J(activity);
                aVar.clearKeyCodeMap(strC);
            }
        }
    }
}
