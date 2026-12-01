package lv;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.safemode.detector.RepeatNativeCrashDetector$registerSilentBroadcast$broadcastReciver$1;
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.u;
import com.bumptech.glide.load.engine.bitmap_recycle.j;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import lv.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @Nullable
    public static f b = null;

    @Nullable
    public static Handler c = null;

    @Nullable
    public static SharedPreferences d = null;
    public static boolean e = true;
    public static int f = 3;
    public static boolean j;
    public static boolean p;
    public static boolean u;
    public static boolean w;

    @Nullable
    public static StartupContext x;

    @NotNull
    public static final i a = new i();

    @NotNull
    public static List<String> g = new ArrayList();
    public static long h = 10000;
    public static boolean i = true;
    public static int k = 5;
    public static boolean l = true;
    public static boolean m = true;
    public static boolean n = true;
    public static boolean o = true;

    @NotNull
    public static List<String> q = new ArrayList();
    public static int r = 2;
    public static boolean s = true;
    public static int t = 2;
    public static int v = 9;
    public static final int y = -1;

    @Nullable
    public static final String z = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public static final LinkedHashMap A = new LinkedHashMap();

    public static void a(Application application) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509559820")) {
            iSurgeon.surgeon$dispatch("509559820", new Object[]{application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "$context");
        try {
            Context applicationContext = application.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            lg0.d.c((Application) applicationContext);
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074391658")) {
            iSurgeon.surgeon$dispatch("-1074391658", new Object[0]);
            return;
        }
        i iVar = a;
        iVar.u();
        iVar.w(new LinkedHashMap(), "CrashDetector_Delay_Reset");
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835302508")) {
            iSurgeon.surgeon$dispatch("-835302508", new Object[0]);
            return;
        }
        LinkedHashMap linkedHashMap = A;
        linkedHashMap.put("firstMsgWhat", String.valueOf(y));
        String str = z;
        if (str == null) {
            str = "null";
        }
        linkedHashMap.put("firstMsg", str);
        a.w(new LinkedHashMap(), "CrashDetector_Init");
    }

    public final void d(@NotNull Application application) {
        boolean zP;
        boolean zR;
        f fVar;
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724202436")) {
            iSurgeon.surgeon$dispatch("-1724202436", new Object[]{this, application});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        try {
            i iVar = a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1371546524")) {
                zP = ((Boolean) iSurgeon2.surgeon$dispatch("-1371546524", new Object[]{iVar, application})).booleanValue();
            } else {
                SharedPreferences sharedPreferences = application.getSharedPreferences("safemode_native", 0);
                kotlin.jvm.internal.i.e(sharedPreferences, "sp");
                zP = iVar.p(sharedPreferences);
            }
            e = zP;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "944307877")) {
                zR = ((Boolean) iSurgeon3.surgeon$dispatch("944307877", new Object[]{iVar, application})).booleanValue();
            } else {
                SharedPreferences sharedPreferences2 = application.getSharedPreferences("safemode_native", 0);
                kotlin.jvm.internal.i.e(sharedPreferences2, "sp");
                zR = iVar.r(sharedPreferences2);
            }
            m = zR;
            if (iVar.t(application)) {
                int iMyPid = Process.myPid();
                f fVar2 = b;
                if (fVar2 != null) {
                    fVar2.h();
                }
                A.put("newKillTime", String.valueOf(System.currentTimeMillis()));
                iVar.w(i0.k(new Pair[]{new Pair("pid", String.valueOf(iMyPid))}), "CrashDetector_Kill");
                Process.killProcess(iMyPid);
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-265652180")) {
                iSurgeon4.surgeon$dispatch("-265652180", new Object[]{iVar, application});
            } else if (e && u.a(application) && iVar.n() && (fVar = b) != null) {
                fVar.i();
            }
            long j2 = h;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-76479271")) {
                iSurgeon5.surgeon$dispatch("-76479271", new Object[]{iVar, application, Long.valueOf(j2)});
            } else if (u.a(application) && (handler = c) != null) {
                handler.postDelayed(new g(), j2);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789833905") ? ((Integer) iSurgeon.surgeon$dispatch("-789833905", new Object[]{this})).intValue() : y;
    }

    public final List<String> f(SharedPreferences sharedPreferences) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "387070128")) {
            return (List) iSurgeon.surgeon$dispatch("387070128", new Object[]{this, sharedPreferences});
        }
        String string = sharedPreferences.getString("repeatNativeCrashSourceFilter", "com.taobao.orange.service.OrangeApiService");
        if (string == null) {
            arrayList = null;
        } else {
            List listM = w.M(string, new String[]{"|"}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    public final List<String> g(SharedPreferences sharedPreferences) {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1570426353")) {
            return (List) iSurgeon.surgeon$dispatch("-1570426353", new Object[]{this, sharedPreferences});
        }
        String string = sharedPreferences.getString("realModeSourceFilter", "com.taobao.orange.service.OrangeApiService|androidx.work.impl.background.systemjob.SystemJobService|com.taobao.accs.data.MsgDistributeService|anetwork.channel.aidl.NetworkService|com.taobao.process.interaction.service.RemoteCallService");
        if (string == null) {
            arrayList = null;
        } else {
            List listM = w.M(string, new String[]{"|"}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listM) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? EmptyList.INSTANCE : arrayList;
    }

    public final int h(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "482979712")) {
            return ((Integer) iSurgeon.surgeon$dispatch("482979712", new Object[]{this, sharedPreferences})).intValue();
        }
        String string = sharedPreferences.getString("silentModeCrashLimit", null);
        if (string == null) {
            return 2;
        }
        return Integer.parseInt(string);
    }

    public final void i(@NotNull Application application) {
        Object obj;
        long jLongValue;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue;
        boolean zBooleanValue3;
        int iIntValue2;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        int iIntValue3;
        String string;
        String str;
        String string2;
        String strA;
        String string3;
        String strB;
        String string4;
        String string5;
        String string6;
        int iIntValue4 = 3;
        boolean zBooleanValue6 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866225823")) {
            iSurgeon.surgeon$dispatch("866225823", new Object[]{this, application, Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(application, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "513299425")) {
            iSurgeon2.surgeon$dispatch("513299425", new Object[]{this, application, null, Boolean.FALSE});
            return;
        }
        try {
            boolean zA = u.a(application);
            i iVar = a;
            if (!zA) {
                iVar.j(application);
                return;
            }
            c = new Handler(Looper.getMainLooper());
            SystemClock.uptimeMillis();
            SharedPreferences sharedPreferences = application.getSharedPreferences("safemode_native", 0);
            d = sharedPreferences;
            kotlin.jvm.internal.i.e(sharedPreferences, "sp");
            e = iVar.p(sharedPreferences);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-646094264")) {
                iIntValue4 = ((Integer) iSurgeon3.surgeon$dispatch("-646094264", new Object[]{iVar, sharedPreferences})).intValue();
            } else {
                String string7 = sharedPreferences.getString("repeatNativeCrashLimit", null);
                if (string7 != null) {
                    iIntValue4 = Integer.parseInt(string7);
                }
            }
            f = iIntValue4;
            g = iVar.f(sharedPreferences);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-118585501")) {
                jLongValue = ((Long) iSurgeon4.surgeon$dispatch("-118585501", new Object[]{iVar, sharedPreferences})).longValue();
            } else {
                String string8 = sharedPreferences.getString("repeatNativeCrashStartupThreshold", null);
                jLongValue = string8 == null ? 10000L : Long.parseLong(string8);
            }
            h = jLongValue;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1322249400")) {
                zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("-1322249400", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string9 = sharedPreferences.getString("repeatNativeCrashOneDayMode", null);
                zBooleanValue = string9 == null ? true : Boolean.parseBoolean(string9);
            }
            i = zBooleanValue;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1151068573")) {
                zBooleanValue2 = ((Boolean) iSurgeon6.surgeon$dispatch("-1151068573", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string10 = sharedPreferences.getString("repeatNativeCrashForceKillMode", null);
                zBooleanValue2 = string10 == null ? false : Boolean.parseBoolean(string10);
            }
            j = zBooleanValue2;
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1818158119")) {
                iIntValue = ((Integer) iSurgeon7.surgeon$dispatch("1818158119", new Object[]{iVar, sharedPreferences})).intValue();
            } else {
                String string11 = sharedPreferences.getString("repeatNativeCrashExactlyMinutes", null);
                iIntValue = string11 == null ? 5 : Integer.parseInt(string11);
            }
            k = iIntValue;
            m = iVar.r(sharedPreferences);
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "1451983267")) {
                zBooleanValue3 = ((Boolean) iSurgeon8.surgeon$dispatch("1451983267", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string12 = sharedPreferences.getString("realMode24hours", null);
                zBooleanValue3 = string12 == null ? true : Boolean.parseBoolean(string12);
            }
            n = zBooleanValue3;
            q = iVar.g(sharedPreferences);
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-1185324282")) {
                iIntValue2 = ((Integer) iSurgeon9.surgeon$dispatch("-1185324282", new Object[]{iVar, sharedPreferences})).intValue();
            } else {
                String string13 = sharedPreferences.getString("realModeCrashLimit", null);
                iIntValue2 = string13 == null ? 2 : Integer.parseInt(string13);
            }
            r = iIntValue2;
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-176522268")) {
                zBooleanValue4 = ((Boolean) iSurgeon10.surgeon$dispatch("-176522268", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string14 = sharedPreferences.getString("enableRealModeHP", null);
                zBooleanValue4 = string14 == null ? true : Boolean.parseBoolean(string14);
            }
            o = zBooleanValue4;
            s = iVar.s(sharedPreferences);
            t = iVar.h(sharedPreferences);
            w = iVar.o(sharedPreferences);
            ISurgeon iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-2141122210")) {
                zBooleanValue5 = ((Boolean) iSurgeon11.surgeon$dispatch("-2141122210", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string15 = sharedPreferences.getString("enableTooMuchMode", null);
                Boolean boolValueOf = string15 == null ? null : Boolean.valueOf(Boolean.parseBoolean(string15));
                zBooleanValue5 = boolValueOf == null ? u : boolValueOf.booleanValue();
            }
            u = zBooleanValue5;
            ISurgeon iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "941271176")) {
                iIntValue3 = ((Integer) iSurgeon12.surgeon$dispatch("941271176", new Object[]{iVar, sharedPreferences})).intValue();
            } else {
                String string16 = sharedPreferences.getString("tooMuchModeCrashLimit", null);
                iIntValue3 = string16 == null ? 9 : Integer.parseInt(string16);
            }
            v = iIntValue3;
            p = iVar.q(sharedPreferences);
            ISurgeon iSurgeon13 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon13, "-1341050753")) {
                zBooleanValue6 = ((Boolean) iSurgeon13.surgeon$dispatch("-1341050753", new Object[]{iVar, sharedPreferences})).booleanValue();
            } else {
                String string17 = sharedPreferences.getString("trackOptimize", null);
                if (string17 != null) {
                    zBooleanValue6 = Boolean.parseBoolean(string17);
                }
            }
            l = zBooleanValue6;
            if (e) {
                b = new f(application);
                if (kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                    x = ov.a.c();
                }
                if (x == null) {
                    kv.f fVar = kv.f.a;
                    if (fVar.j() != null) {
                        x = fVar.j();
                    }
                }
                LinkedHashMap linkedHashMap = A;
                linkedHashMap.put("start_timestamp", String.valueOf(System.currentTimeMillis()));
                linkedHashMap.put("crashCountLimit", String.valueOf(f));
                linkedHashMap.put("sourceFilterList", y.N(g, "|", (String) null, (String) null, (kv1.l) null, 62));
                linkedHashMap.put("rmFilterList", y.N(q, "|", (String) null, (String) null, (kv1.l) null, 62));
                linkedHashMap.put("startupThreshold", String.valueOf(h));
                linkedHashMap.put("isOneDayMode", String.valueOf(i));
                linkedHashMap.put("isLaunchFromService", String.valueOf(iVar.n()));
                String str2 = "null";
                linkedHashMap.put("startupContext", x == null ? "null" : "has");
                StartupContext startupContext = x;
                if (startupContext == null || (string = startupContext.toString()) == null) {
                    string = "null";
                }
                linkedHashMap.put("contextString", string);
                StartupContext startupContext2 = x;
                if (startupContext2 != null && (str = startupContext2.launchSource) != null && (string2 = str.toString()) != null) {
                    str2 = string2;
                }
                linkedHashMap.put("launchSource", str2);
                f fVar2 = b;
                String str3 = "0";
                if (fVar2 == null || (strA = fVar2.a()) == null) {
                    strA = "0";
                }
                linkedHashMap.put("lastCrashTime", strA);
                f fVar3 = b;
                if (fVar3 == null || (string3 = Integer.valueOf(fVar3.d()).toString()) == null) {
                    string3 = "0";
                }
                linkedHashMap.put("crashCount", string3);
                f fVar4 = b;
                if (fVar4 == null || (strB = fVar4.b()) == null) {
                    strB = "0";
                }
                linkedHashMap.put("lastKillTime", strB);
                f fVar5 = b;
                if (fVar5 == null || (string4 = Integer.valueOf(fVar5.e()).toString()) == null) {
                    string4 = "0";
                }
                linkedHashMap.put("killCount", string4);
                linkedHashMap.put("realMode", String.valueOf(m));
                linkedHashMap.put("rmHighPriority", String.valueOf(o));
                f fVar6 = b;
                if (fVar6 == null || (string5 = Integer.valueOf(fVar6.c()).toString()) == null) {
                    string5 = "0";
                }
                linkedHashMap.put("rmKillCount", string5);
                linkedHashMap.put("silentMode", String.valueOf(s));
                linkedHashMap.put("tmMode", String.valueOf(u));
                f fVar7 = b;
                if (fVar7 != null && (string6 = Integer.valueOf(fVar7.f()).toString()) != null) {
                    str3 = string6;
                }
                linkedHashMap.put("tmmKillCount", str3);
                linkedHashMap.put("multiProcessMode", String.valueOf(w));
                linkedHashMap.put("beforeTask", String.valueOf(p));
                Handler handler = c;
                if (handler != null) {
                    handler.post(new h());
                }
            }
            obj = Result.constructor-impl(l.a);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.BroadcastReceiver, com.aliexpress.android.aeflash.safemode.detector.RepeatNativeCrashDetector$registerSilentBroadcast$broadcastReciver$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j(Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132246521")) {
            iSurgeon.surgeon$dispatch("-1132246521", new Object[]{this, application, Boolean.FALSE});
            return;
        }
        SharedPreferences sharedPreferences = application.getSharedPreferences("safemode_native", 0);
        d = sharedPreferences;
        kotlin.jvm.internal.i.e(sharedPreferences, "sp");
        e = p(sharedPreferences);
        s = s(sharedPreferences);
        t = h(sharedPreferences);
        w = o(sharedPreferences);
        if (e && s) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1899806762")) {
                iSurgeon2.surgeon$dispatch("1899806762", new Object[]{this, application});
            } else {
                ?? r0 = new BroadcastReceiver() { // from class: com.aliexpress.android.aeflash.safemode.detector.RepeatNativeCrashDetector$registerSilentBroadcast$broadcastReciver$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1137599793")) {
                            iSurgeon3.surgeon$dispatch("-1137599793", new Object[]{this, context, intent});
                            return;
                        }
                        String action = intent == null ? null : intent.getAction();
                        if (action == null || !action.equals("com.aliexpress.android.action.slient.close")) {
                            return;
                        }
                        int iMyPid = Process.myPid();
                        i.a.w(i0.k(new Pair[]{new Pair("pid", String.valueOf(iMyPid))}), "CrashDetector_Kill_Other");
                        Process.killProcess(iMyPid);
                    }
                };
                IntentFilter intentFilter = new IntentFilter("com.aliexpress.android.action.slient.close");
                if (Build.VERSION.SDK_INT >= 33) {
                    j.c(application, (RepeatNativeCrashDetector$registerSilentBroadcast$broadcastReciver$1) r0, intentFilter);
                } else {
                    application.registerReceiver(r0, intentFilter);
                }
            }
        }
        if (w) {
            Thread thread = new Thread((Runnable) new androidx.activity.i(application, 9));
            thread.setPriority(10);
            thread.setName("health-proc");
            thread.start();
        }
    }

    public final boolean k(@NotNull AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192906291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1192906291", new Object[]{this, aEApp, "isInitUTWithMultiProcess", Boolean.FALSE})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aEApp, "context");
        try {
            SharedPreferences sharedPreferences = d;
            if (sharedPreferences == null) {
                sharedPreferences = aEApp.getSharedPreferences("safemode_native", 0);
            }
            String string = sharedPreferences.getString("isInitUTWithMultiProcess", null);
            if (string != null) {
                return Boolean.parseBoolean(string);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public final boolean l(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114207335")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1114207335", new Object[]{this, application})).booleanValue();
        }
        kotlin.jvm.internal.i.f(application, "context");
        SharedPreferences sharedPreferences = application.getSharedPreferences("safemode_native", 0);
        kotlin.jvm.internal.i.e(sharedPreferences, "sp");
        return q(sharedPreferences);
    }

    public final boolean m(@NotNull SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388823974")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1388823974", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("isInitUTWithMultiProcess", null);
        if (string == null) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1759180515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1759180515", new Object[]{this})).booleanValue();
        }
        StartupContext startupContext = x;
        if (startupContext == null) {
            return false;
        }
        return !startupContext.isLaunchFromActivity();
    }

    public final boolean o(@NotNull SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-169433717")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-169433717", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("enableMultiProcessMode", null);
        if (string == null) {
            return false;
        }
        return Boolean.parseBoolean(string);
    }

    public final boolean p(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "658735488")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("658735488", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("enableRepeatNativeCrashDetector", null);
        if (string == null) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    public final boolean q(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961753976")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-961753976", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("beforeTasks", null);
        Boolean boolValueOf = string != null ? Boolean.valueOf(Boolean.parseBoolean(string)) : null;
        return boolValueOf == null ? p : boolValueOf.booleanValue();
    }

    public final boolean r(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1478785407")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1478785407", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("enableRealMode", null);
        if (string == null) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    public final boolean s(SharedPreferences sharedPreferences) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396357960")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1396357960", new Object[]{this, sharedPreferences})).booleanValue();
        }
        String string = sharedPreferences.getString("enableSilentMode", null);
        if (string == null) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x0251  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:93:0x0189  */
    public final boolean t(Application application) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Object obj;
        String str;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        int size;
        boolean zBooleanValue5;
        String str2;
        String str3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126260027")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("126260027", new Object[]{this, application})).booleanValue();
        }
        if (e && u.a(application) && n()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2132326370")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2132326370", new Object[]{this, application})).booleanValue();
            } else if (j) {
                zBooleanValue = true;
            } else {
                f fVar = b;
                if ((fVar == null ? 0 : fVar.d()) > f) {
                    if (i) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "119889989")) {
                            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("119889989", new Object[]{this})).booleanValue();
                        } else {
                            int i2 = k;
                            if (i2 == 0) {
                                zBooleanValue2 = false;
                            } else {
                                long jC = pm0.b.c();
                                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                                gregorianCalendar.setTimeInMillis(jC);
                                if (gregorianCalendar.get(12) >= 60 - i2 || gregorianCalendar.get(12) <= i2) {
                                    zBooleanValue2 = true;
                                } else {
                                    zBooleanValue2 = false;
                                }
                            }
                        }
                        if (!zBooleanValue2) {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1083694665")) {
                                zBooleanValue3 = ((Boolean) iSurgeon4.surgeon$dispatch("-1083694665", new Object[]{this})).booleanValue();
                            } else {
                                f fVar2 = b;
                                String strA = fVar2 == null ? null : fVar2.a();
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "-348977222")) {
                                    str = (String) iSurgeon5.surgeon$dispatch("-348977222", new Object[]{this});
                                } else {
                                    try {
                                        obj = Result.constructor-impl(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()));
                                    } catch (Throwable th) {
                                        obj = Result.constructor-impl(kotlin.g.a(th));
                                    }
                                    str = (String) (Result.isFailure-impl(obj) ? null : obj);
                                }
                                if (str == null) {
                                    str = "1970-01-01";
                                }
                                zBooleanValue3 = strA != null && strA.length() > 0 && t.t(strA, str, false);
                            }
                            if (!zBooleanValue3) {
                                u();
                                w(new LinkedHashMap(), "CrashDetector_DayChange_Reset");
                            }
                        }
                    }
                    zBooleanValue = true;
                }
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                List<String> list = g;
                StartupContext startupContext = x;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if ((startupContext == null || (str3 = startupContext.launchSource) == null || !w.u(str3, (String) it.next(), false)) ? false : true) {
                        kotlin.jvm.internal.i.l(startupContext.launchSource, "meet launch abort condition ");
                        return true;
                    }
                }
            }
            boolean z2 = m;
            LinkedHashMap linkedHashMap = A;
            e eVar = e.a;
            if (z2) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1495378907")) {
                    zBooleanValue5 = ((Boolean) iSurgeon6.surgeon$dispatch("-1495378907", new Object[]{this, application})).booleanValue();
                } else if (Build.VERSION.SDK_INT < 30) {
                    zBooleanValue5 = false;
                } else {
                    List listB = eVar.b(application, false);
                    long jCurrentTimeMillis = n ? System.currentTimeMillis() - TimeUnit.HOURS.toMillis(24L) : 0L;
                    if (listB == null) {
                        size = 0;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : listB) {
                            if (androidx.work.impl.utils.b.a(obj2).getTimestamp() > jCurrentTimeMillis) {
                                arrayList.add(obj2);
                            }
                        }
                        size = arrayList.size();
                    }
                    if (s && size > t) {
                        application.sendBroadcast(new Intent("com.aliexpress.android.action.slient.close"));
                    }
                    linkedHashMap.put("rmCrashCount", String.valueOf(size));
                    if (size > r) {
                        f fVar3 = b;
                        if (fVar3 != null) {
                            fVar3.g();
                        }
                        zBooleanValue5 = true;
                    } else {
                        zBooleanValue5 = false;
                    }
                }
                if (zBooleanValue5) {
                    List<String> list2 = q;
                    StartupContext startupContext2 = x;
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if ((startupContext2 == null || (str2 = startupContext2.launchSource) == null || !w.u(str2, (String) it2.next(), false)) ? false : true) {
                            kotlin.jvm.internal.i.l(startupContext2.launchSource, "real mode meet launch abort condition ");
                            return true;
                        }
                    }
                }
            }
            if (u) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "259682422")) {
                    zBooleanValue4 = ((Boolean) iSurgeon7.surgeon$dispatch("259682422", new Object[]{this, application})).booleanValue();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    List listB2 = eVar.b(application, false);
                    int size2 = listB2 == null ? 0 : listB2.size();
                    linkedHashMap.put("tooCrashCount", String.valueOf(size2));
                    if (size2 > v) {
                        f fVar4 = b;
                        if (fVar4 != null) {
                            fVar4.j();
                        }
                        zBooleanValue4 = true;
                    } else {
                        zBooleanValue4 = false;
                    }
                } else {
                    zBooleanValue4 = false;
                }
                if (zBooleanValue4 && n()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031185112")) {
            iSurgeon.surgeon$dispatch("2031185112", new Object[]{this});
            return;
        }
        f fVar = b;
        if (fVar != null) {
            fVar.n();
        }
        f fVar2 = b;
        if (fVar2 != null) {
            fVar2.k();
        }
        f fVar3 = b;
        if (fVar3 != null) {
            fVar3.m();
        }
        f fVar4 = b;
        if (fVar4 != null) {
            fVar4.l();
        }
        f fVar5 = b;
        if (fVar5 == null) {
            return;
        }
        fVar5.o();
    }

    public final void v(@Nullable String str, @Nullable String str2) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1842796169")) {
            iSurgeon.surgeon$dispatch("1842796169", new Object[]{this, str, str2});
            return;
        }
        if (str == null || str2 == null || (sharedPreferences = d) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(str, str2)) == null) {
            return;
        }
        editorPutString.apply();
    }

    public final void w(LinkedHashMap linkedHashMap, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1331749921")) {
            iSurgeon.surgeon$dispatch("-1331749921", new Object[]{this, str, linkedHashMap});
            return;
        }
        linkedHashMap.putAll(A);
        try {
            if (!l || !kotlin.jvm.internal.i.a(linkedHashMap.get("rmCrashCount"), "0") || !kotlin.jvm.internal.i.a(linkedHashMap.get("killCount"), "0") || !kotlin.jvm.internal.i.a(linkedHashMap.get("rmKillCount"), "0")) {
                ke.i.u(str, linkedHashMap);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }
}
