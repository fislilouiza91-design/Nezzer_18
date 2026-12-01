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
import com.aliexpress.android.aeflash.safemode.startup.StartupContext;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.u;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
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

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static f f61410b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Handler f61411c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static SharedPreferences f61412d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f61413e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f61414f = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f61418j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f61424p;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f61429u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f61431w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public static StartupContext f61432x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f61409a = new i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static List<String> f61415g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f61416h = 10000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f61417i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f61419k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f61420l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f61421m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f61422n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f61423o = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static List<String> f61425q = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f61426r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f61427s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f61428t = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f61430v = 9;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f61433y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public static final String f61434z = "";

    @NotNull
    public static final LinkedHashMap A = new LinkedHashMap();

    public static void a(Application context) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "509559820")) {
            iSurgeon.surgeon$dispatch("509559820", new Object[]{context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "$context");
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
            }
            lg0.d.c((Application) applicationContext);
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
            if (thM200exceptionOrNullimpl != null) {
                thM200exceptionOrNullimpl.printStackTrace();
            }
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074391658")) {
            iSurgeon.surgeon$dispatch("-1074391658", new Object[0]);
            return;
        }
        i iVar = f61409a;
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
        linkedHashMap.put("firstMsgWhat", String.valueOf(f61433y));
        String str = f61434z;
        if (str == null) {
            str = "null";
        }
        linkedHashMap.put("firstMsg", str);
        f61409a.w(new LinkedHashMap(), "CrashDetector_Init");
    }

    public final void d(@NotNull Application context) {
        boolean zP;
        boolean zR;
        f fVar;
        Handler handler;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724202436")) {
            iSurgeon.surgeon$dispatch("-1724202436", new Object[]{this, context});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        try {
            i iVar = f61409a;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1371546524")) {
                zP = ((Boolean) iSurgeon2.surgeon$dispatch("-1371546524", new Object[]{iVar, context})).booleanValue();
            } else {
                SharedPreferences sp2 = context.getSharedPreferences("safemode_native", 0);
                kotlin.jvm.internal.i.e(sp2, "sp");
                zP = iVar.p(sp2);
            }
            f61413e = zP;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "944307877")) {
                zR = ((Boolean) iSurgeon3.surgeon$dispatch("944307877", new Object[]{iVar, context})).booleanValue();
            } else {
                SharedPreferences sp3 = context.getSharedPreferences("safemode_native", 0);
                kotlin.jvm.internal.i.e(sp3, "sp");
                zR = iVar.r(sp3);
            }
            f61421m = zR;
            if (iVar.t(context)) {
                int iMyPid = Process.myPid();
                f fVar2 = f61410b;
                if (fVar2 != null) {
                    fVar2.h();
                }
                A.put("newKillTime", String.valueOf(System.currentTimeMillis()));
                iVar.w(i0.k(new Pair(IpcMessageConstants.EXTRA_PID, String.valueOf(iMyPid))), "CrashDetector_Kill");
                Process.killProcess(iMyPid);
                return;
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-265652180")) {
                iSurgeon4.surgeon$dispatch("-265652180", new Object[]{iVar, context});
            } else if (f61413e && u.a(context) && iVar.n() && (fVar = f61410b) != null) {
                fVar.i();
            }
            long j12 = f61416h;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-76479271")) {
                iSurgeon5.surgeon$dispatch("-76479271", new Object[]{iVar, context, Long.valueOf(j12)});
            } else if (u.a(context) && (handler = f61411c) != null) {
                handler.postDelayed(new g(), j12);
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }

    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-789833905") ? ((Integer) iSurgeon.surgeon$dispatch("-789833905", new Object[]{this})).intValue() : f61433y;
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

    public final void i(@NotNull Application context) {
        Object objM197constructorimpl;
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
            iSurgeon.surgeon$dispatch("866225823", new Object[]{this, context, Boolean.FALSE});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "513299425")) {
            iSurgeon2.surgeon$dispatch("513299425", new Object[]{this, context, null, Boolean.FALSE});
            return;
        }
        try {
            boolean zA = u.a(context);
            i iVar = f61409a;
            if (!zA) {
                iVar.j(context);
                return;
            }
            f61411c = new Handler(Looper.getMainLooper());
            SystemClock.uptimeMillis();
            SharedPreferences sp2 = context.getSharedPreferences("safemode_native", 0);
            f61412d = sp2;
            kotlin.jvm.internal.i.e(sp2, "sp");
            f61413e = iVar.p(sp2);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-646094264")) {
                iIntValue4 = ((Integer) iSurgeon3.surgeon$dispatch("-646094264", new Object[]{iVar, sp2})).intValue();
            } else {
                String string7 = sp2.getString("repeatNativeCrashLimit", null);
                if (string7 != null) {
                    iIntValue4 = Integer.parseInt(string7);
                }
            }
            f61414f = iIntValue4;
            f61415g = iVar.f(sp2);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-118585501")) {
                jLongValue = ((Long) iSurgeon4.surgeon$dispatch("-118585501", new Object[]{iVar, sp2})).longValue();
            } else {
                String string8 = sp2.getString("repeatNativeCrashStartupThreshold", null);
                jLongValue = string8 == null ? 10000L : Long.parseLong(string8);
            }
            f61416h = jLongValue;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-1322249400")) {
                zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("-1322249400", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string9 = sp2.getString("repeatNativeCrashOneDayMode", null);
                zBooleanValue = string9 == null ? true : Boolean.parseBoolean(string9);
            }
            f61417i = zBooleanValue;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-1151068573")) {
                zBooleanValue2 = ((Boolean) iSurgeon6.surgeon$dispatch("-1151068573", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string10 = sp2.getString("repeatNativeCrashForceKillMode", null);
                zBooleanValue2 = string10 == null ? false : Boolean.parseBoolean(string10);
            }
            f61418j = zBooleanValue2;
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1818158119")) {
                iIntValue = ((Integer) iSurgeon7.surgeon$dispatch("1818158119", new Object[]{iVar, sp2})).intValue();
            } else {
                String string11 = sp2.getString("repeatNativeCrashExactlyMinutes", null);
                iIntValue = string11 == null ? 5 : Integer.parseInt(string11);
            }
            f61419k = iIntValue;
            f61421m = iVar.r(sp2);
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "1451983267")) {
                zBooleanValue3 = ((Boolean) iSurgeon8.surgeon$dispatch("1451983267", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string12 = sp2.getString("realMode24hours", null);
                zBooleanValue3 = string12 == null ? true : Boolean.parseBoolean(string12);
            }
            f61422n = zBooleanValue3;
            f61425q = iVar.g(sp2);
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-1185324282")) {
                iIntValue2 = ((Integer) iSurgeon9.surgeon$dispatch("-1185324282", new Object[]{iVar, sp2})).intValue();
            } else {
                String string13 = sp2.getString("realModeCrashLimit", null);
                iIntValue2 = string13 == null ? 2 : Integer.parseInt(string13);
            }
            f61426r = iIntValue2;
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-176522268")) {
                zBooleanValue4 = ((Boolean) iSurgeon10.surgeon$dispatch("-176522268", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string14 = sp2.getString("enableRealModeHP", null);
                zBooleanValue4 = string14 == null ? true : Boolean.parseBoolean(string14);
            }
            f61423o = zBooleanValue4;
            f61427s = iVar.s(sp2);
            f61428t = iVar.h(sp2);
            f61431w = iVar.o(sp2);
            ISurgeon iSurgeon11 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon11, "-2141122210")) {
                zBooleanValue5 = ((Boolean) iSurgeon11.surgeon$dispatch("-2141122210", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string15 = sp2.getString("enableTooMuchMode", null);
                Boolean boolValueOf = string15 == null ? null : Boolean.valueOf(Boolean.parseBoolean(string15));
                zBooleanValue5 = boolValueOf == null ? f61429u : boolValueOf.booleanValue();
            }
            f61429u = zBooleanValue5;
            ISurgeon iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "941271176")) {
                iIntValue3 = ((Integer) iSurgeon12.surgeon$dispatch("941271176", new Object[]{iVar, sp2})).intValue();
            } else {
                String string16 = sp2.getString("tooMuchModeCrashLimit", null);
                iIntValue3 = string16 == null ? 9 : Integer.parseInt(string16);
            }
            f61430v = iIntValue3;
            f61424p = iVar.q(sp2);
            ISurgeon iSurgeon13 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon13, "-1341050753")) {
                zBooleanValue6 = ((Boolean) iSurgeon13.surgeon$dispatch("-1341050753", new Object[]{iVar, sp2})).booleanValue();
            } else {
                String string17 = sp2.getString("trackOptimize", null);
                if (string17 != null) {
                    zBooleanValue6 = Boolean.parseBoolean(string17);
                }
            }
            f61420l = zBooleanValue6;
            if (f61413e) {
                f61410b = new f(context);
                if (kotlin.jvm.internal.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                    f61432x = ov.a.c();
                }
                if (f61432x == null) {
                    kv.f fVar = kv.f.f60338a;
                    if (fVar.j() != null) {
                        f61432x = fVar.j();
                    }
                }
                LinkedHashMap linkedHashMap = A;
                linkedHashMap.put("start_timestamp", String.valueOf(System.currentTimeMillis()));
                linkedHashMap.put("crashCountLimit", String.valueOf(f61414f));
                linkedHashMap.put("sourceFilterList", y.N(f61415g, "|", null, null, null, 62));
                linkedHashMap.put("rmFilterList", y.N(f61425q, "|", null, null, null, 62));
                linkedHashMap.put("startupThreshold", String.valueOf(f61416h));
                linkedHashMap.put("isOneDayMode", String.valueOf(f61417i));
                linkedHashMap.put("isLaunchFromService", String.valueOf(iVar.n()));
                String str2 = "null";
                linkedHashMap.put("startupContext", f61432x == null ? "null" : "has");
                StartupContext startupContext = f61432x;
                if (startupContext == null || (string = startupContext.toString()) == null) {
                    string = "null";
                }
                linkedHashMap.put("contextString", string);
                StartupContext startupContext2 = f61432x;
                if (startupContext2 != null && (str = startupContext2.launchSource) != null && (string2 = str.toString()) != null) {
                    str2 = string2;
                }
                linkedHashMap.put("launchSource", str2);
                f fVar2 = f61410b;
                String str3 = "0";
                if (fVar2 == null || (strA = fVar2.a()) == null) {
                    strA = "0";
                }
                linkedHashMap.put("lastCrashTime", strA);
                f fVar3 = f61410b;
                if (fVar3 == null || (string3 = Integer.valueOf(fVar3.d()).toString()) == null) {
                    string3 = "0";
                }
                linkedHashMap.put("crashCount", string3);
                f fVar4 = f61410b;
                if (fVar4 == null || (strB = fVar4.b()) == null) {
                    strB = "0";
                }
                linkedHashMap.put("lastKillTime", strB);
                f fVar5 = f61410b;
                if (fVar5 == null || (string4 = Integer.valueOf(fVar5.e()).toString()) == null) {
                    string4 = "0";
                }
                linkedHashMap.put("killCount", string4);
                linkedHashMap.put("realMode", String.valueOf(f61421m));
                linkedHashMap.put("rmHighPriority", String.valueOf(f61423o));
                f fVar6 = f61410b;
                if (fVar6 == null || (string5 = Integer.valueOf(fVar6.c()).toString()) == null) {
                    string5 = "0";
                }
                linkedHashMap.put("rmKillCount", string5);
                linkedHashMap.put("silentMode", String.valueOf(f61427s));
                linkedHashMap.put("tmMode", String.valueOf(f61429u));
                f fVar7 = f61410b;
                if (fVar7 != null && (string6 = Integer.valueOf(fVar7.f()).toString()) != null) {
                    str3 = string6;
                }
                linkedHashMap.put("tmmKillCount", str3);
                linkedHashMap.put("multiProcessMode", String.valueOf(f61431w));
                linkedHashMap.put("beforeTask", String.valueOf(f61424p));
                Handler handler = f61411c;
                if (handler != null) {
                    handler.post(new h());
                }
            }
            objM197constructorimpl = Result.m197constructorimpl(l.f58020a);
            Throwable thM200exceptionOrNullimpl = Result.m200exceptionOrNullimpl(objM197constructorimpl);
            if (thM200exceptionOrNullimpl != null) {
                thM200exceptionOrNullimpl.printStackTrace();
            }
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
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
        SharedPreferences sp2 = application.getSharedPreferences("safemode_native", 0);
        f61412d = sp2;
        kotlin.jvm.internal.i.e(sp2, "sp");
        f61413e = p(sp2);
        f61427s = s(sp2);
        f61428t = h(sp2);
        f61431w = o(sp2);
        if (f61413e && f61427s) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1899806762")) {
                iSurgeon2.surgeon$dispatch("1899806762", new Object[]{this, application});
            } else {
                ?? r1 = new BroadcastReceiver() { // from class: com.aliexpress.android.aeflash.safemode.detector.RepeatNativeCrashDetector$registerSilentBroadcast$broadcastReciver$1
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
                        i.f61409a.w(i0.k(new Pair(IpcMessageConstants.EXTRA_PID, String.valueOf(iMyPid))), "CrashDetector_Kill_Other");
                        Process.killProcess(iMyPid);
                    }
                };
                IntentFilter intentFilter = new IntentFilter("com.aliexpress.android.action.slient.close");
                if (Build.VERSION.SDK_INT >= 33) {
                    application.registerReceiver(r1, intentFilter, 2);
                } else {
                    application.registerReceiver(r1, intentFilter);
                }
            }
        }
        if (f61431w) {
            Thread thread = new Thread(new androidx.p003activity.i(application, 9));
            thread.setPriority(10);
            thread.setName("health-proc");
            thread.start();
        }
    }

    public final boolean k(@NotNull AEApp context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192906291")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1192906291", new Object[]{this, context, "isInitUTWithMultiProcess", Boolean.FALSE})).booleanValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        try {
            SharedPreferences sharedPreferences = f61412d;
            if (sharedPreferences == null) {
                sharedPreferences = context.getSharedPreferences("safemode_native", 0);
            }
            String string = sharedPreferences.getString("isInitUTWithMultiProcess", null);
            if (string != null) {
                return Boolean.parseBoolean(string);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        return false;
    }

    public final boolean l(@NotNull Application context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1114207335")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1114207335", new Object[]{this, context})).booleanValue();
        }
        kotlin.jvm.internal.i.f(context, "context");
        SharedPreferences sp2 = context.getSharedPreferences("safemode_native", 0);
        kotlin.jvm.internal.i.e(sp2, "sp");
        return q(sp2);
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
        StartupContext startupContext = f61432x;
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
        return boolValueOf == null ? f61424p : boolValueOf.booleanValue();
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
        Object objM197constructorimpl;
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
        if (f61413e && u.a(application) && n()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2132326370")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("2132326370", new Object[]{this, application})).booleanValue();
            } else if (f61418j) {
                zBooleanValue = true;
            } else {
                f fVar = f61410b;
                if ((fVar == null ? 0 : fVar.d()) > f61414f) {
                    if (f61417i) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "119889989")) {
                            zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("119889989", new Object[]{this})).booleanValue();
                        } else {
                            int i12 = f61419k;
                            if (i12 == 0) {
                                zBooleanValue2 = false;
                            } else {
                                long jC = pm0.b.c();
                                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                                gregorianCalendar.setTimeInMillis(jC);
                                if (gregorianCalendar.get(12) >= 60 - i12 || gregorianCalendar.get(12) <= i12) {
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
                                f fVar2 = f61410b;
                                String strA = fVar2 == null ? null : fVar2.a();
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "-348977222")) {
                                    str = (String) iSurgeon5.surgeon$dispatch("-348977222", new Object[]{this});
                                } else {
                                    try {
                                        objM197constructorimpl = Result.m197constructorimpl(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()));
                                    } catch (Throwable th2) {
                                        objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
                                    }
                                    str = (String) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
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
                List<String> list = f61415g;
                StartupContext startupContext = f61432x;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if ((startupContext == null || (str3 = startupContext.launchSource) == null || !w.u(str3, (String) it.next(), false)) ? false : true) {
                        kotlin.jvm.internal.i.l(startupContext.launchSource, "meet launch abort condition ");
                        return true;
                    }
                }
            }
            boolean z12 = f61421m;
            LinkedHashMap linkedHashMap = A;
            e eVar = e.f61403a;
            if (z12) {
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "-1495378907")) {
                    zBooleanValue5 = ((Boolean) iSurgeon6.surgeon$dispatch("-1495378907", new Object[]{this, application})).booleanValue();
                } else if (Build.VERSION.SDK_INT < 30) {
                    zBooleanValue5 = false;
                } else {
                    List listB = eVar.b(application, false);
                    long jCurrentTimeMillis = f61422n ? System.currentTimeMillis() - TimeUnit.HOURS.toMillis(24L) : 0L;
                    if (listB == null) {
                        size = 0;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listB) {
                            if (androidx.work.impl.utils.b.a(obj).getTimestamp() > jCurrentTimeMillis) {
                                arrayList.add(obj);
                            }
                        }
                        size = arrayList.size();
                    }
                    if (f61427s && size > f61428t) {
                        application.sendBroadcast(new Intent("com.aliexpress.android.action.slient.close"));
                    }
                    linkedHashMap.put("rmCrashCount", String.valueOf(size));
                    if (size > f61426r) {
                        f fVar3 = f61410b;
                        if (fVar3 != null) {
                            fVar3.g();
                        }
                        zBooleanValue5 = true;
                    } else {
                        zBooleanValue5 = false;
                    }
                }
                if (zBooleanValue5) {
                    List<String> list2 = f61425q;
                    StartupContext startupContext2 = f61432x;
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if ((startupContext2 == null || (str2 = startupContext2.launchSource) == null || !w.u(str2, (String) it2.next(), false)) ? false : true) {
                            kotlin.jvm.internal.i.l(startupContext2.launchSource, "real mode meet launch abort condition ");
                            return true;
                        }
                    }
                }
            }
            if (f61429u) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "259682422")) {
                    zBooleanValue4 = ((Boolean) iSurgeon7.surgeon$dispatch("259682422", new Object[]{this, application})).booleanValue();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    List listB2 = eVar.b(application, false);
                    int size2 = listB2 == null ? 0 : listB2.size();
                    linkedHashMap.put("tooCrashCount", String.valueOf(size2));
                    if (size2 > f61430v) {
                        f fVar4 = f61410b;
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
        f fVar = f61410b;
        if (fVar != null) {
            fVar.n();
        }
        f fVar2 = f61410b;
        if (fVar2 != null) {
            fVar2.k();
        }
        f fVar3 = f61410b;
        if (fVar3 != null) {
            fVar3.m();
        }
        f fVar4 = f61410b;
        if (fVar4 != null) {
            fVar4.l();
        }
        f fVar5 = f61410b;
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
        if (str == null || str2 == null || (sharedPreferences = f61412d) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutString = editorEdit.putString(str, str2)) == null) {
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
            if (!f61420l || !kotlin.jvm.internal.i.a(linkedHashMap.get("rmCrashCount"), "0") || !kotlin.jvm.internal.i.a(linkedHashMap.get("killCount"), "0") || !kotlin.jvm.internal.i.a(linkedHashMap.get("rmKillCount"), "0")) {
                ke.i.u(str, linkedHashMap);
            }
            Result.m197constructorimpl(l.f58020a);
        } catch (Throwable th2) {
            Result.m197constructorimpl(kotlin.g.a(th2));
        }
    }
}
