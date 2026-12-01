package com.aliexpress.app.optimize.startup.abtest;

import aa0.x0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.abtest.UTABTest;
import com.aliexpress.android.global.experiment.AEGlobalExperimentSDK;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.app.util.e;
import com.aliexpress.service.utils.u;
import com.taobao.android.launcher.common.api.switches.LocalSwitches;
import com.taobao.orange.util.OrangeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import lv.i;
import qr0.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class StartupAB implements l {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Boolean A;
    public String B;
    public String C;
    public String D;
    public Boolean E;
    public Boolean F;
    public Boolean G;
    public Boolean H;
    public ArrayList I;
    public Boolean J;
    public String[] K;
    public Boolean L;
    public Boolean M;
    public Boolean N;
    public Boolean O;
    public Boolean P;
    public Boolean Q;
    public Boolean R;
    public Boolean S;
    public Boolean T;
    public Boolean U;
    public Boolean V;
    public Boolean W;
    public Boolean X;
    public Boolean Y;
    public Boolean Z;
    public final SharedPreferences a;
    public Boolean a0;
    public final boolean b;
    public Integer b0;
    public Boolean c;
    public Boolean c0;
    public Boolean d;
    public Boolean d0;
    public String e;
    public Boolean e0;
    public Boolean f;
    public Boolean f0;
    public Boolean g;
    public Boolean g0;
    public Boolean h;
    public Boolean h0 = null;
    public Boolean i;
    public Boolean j;
    public String k;
    public Boolean l;
    public Boolean m;
    public Boolean n;
    public Boolean o;
    public Boolean p;
    public Boolean q;
    public Boolean r;
    public Boolean s;
    public Boolean t;
    public Boolean u;
    public Boolean v;
    public Boolean w;
    public Boolean x;
    public Boolean y;
    public Boolean z;

    public static class a {
        public static final StartupAB a = new StartupAB();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.aliexpress.app.AEApp] */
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
    public StartupAB() {
        boolean zA;
        ?? r2 = com.aidc.immortal.a.a;
        if (r2 != 0) {
            zA = u.a((Context) r2);
            if (zA) {
                l2.a.b((Context) r2).c(new BroadcastReceiver() { // from class: com.aliexpress.app.optimize.startup.abtest.StartupAB.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "665704877")) {
                            iSurgeon.surgeon$dispatch("665704877", new Object[]{this, context, intent});
                            return;
                        }
                        l2.a.b(context).e(this);
                        try {
                            String valueAsString = vf0.c.d().b("ae_orange_sdk_upgrade", "diff_index").getVariation("open").getValueAsString("false");
                            com.aliexpress.module.launcher.monitor.util.a.b("StartupAB", "abtest sdk loaded, ae_orange_sdk_upgrade diff_index open: %s", new Object[]{valueAsString});
                            StartupAB.this.p("enable_orange_sdk_diff_index", valueAsString);
                        } catch (Throwable th) {
                            com.aliexpress.module.launcher.monitor.util.a.c("StartupAB", "abtest sdk loaded, get ae_orange_sdk_upgrade diff_index error: %s", new Object[]{th});
                        }
                    }
                }, new IntentFilter(UTABTest.ACTION_INITIALIZE_COMPLETE));
            }
        } else {
            zA = false;
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496577123")) {
            iSurgeon.surgeon$dispatch("-496577123", new Object[]{this, r2});
        } else {
            try {
                if (this.a == null) {
                    this.a = r2.getSharedPreferences("ae_enable_startup_optimize_sp", 0);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        ke.c.d = H(1, "keepMonitorTrackMode");
        fd0.a.a.c();
        if (zA) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "46653552") ? ((Boolean) iSurgeon2.surgeon$dispatch("46653552", new Object[]{this})).booleanValue() : R("enable_startup_optimize", true);
            com.aliexpress.module.launcher.monitor.util.a.d("StartupAB", androidx.work.impl.utils.d.a("constructor, config enable: ", zBooleanValue), new Object[0]);
            if (com.aliexpress.module.launcher.monitor.util.a.a && !zBooleanValue) {
                zBooleanValue = LocalSwitches.isSwitchOn(".ae_startup_optimize_on");
                com.aliexpress.module.launcher.monitor.util.a.d("StartupAB", androidx.work.impl.utils.d.a("constructor, local switches enable: ", zBooleanValue), new Object[0]);
            }
            this.b = zBooleanValue;
            return;
        }
        this.b = false;
        Boolean bool = Boolean.FALSE;
        this.c = bool;
        this.d = bool;
        this.f = bool;
        this.g = bool;
        this.h = bool;
        this.e = InitSecurityBridge.BLANK_STRING;
        com.aliexpress.module.launcher.monitor.util.a.d("StartupAB", "constructor, not main process, process: %s", new Object[]{u.c((Context) r2)});
    }

    public static StartupAB G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1031445640") ? (StartupAB) iSurgeon.surgeon$dispatch("-1031445640", new Object[0]) : a.a;
    }

    public final boolean A() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1768968058")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1768968058", new Object[]{this})).booleanValue();
        }
        if (this.Z == null) {
            this.Z = Boolean.valueOf(R("enable_search_sp_optimize", false));
        }
        return this.Z.booleanValue();
    }

    public final boolean B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1511745605")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1511745605", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean C() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314175231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1314175231", new Object[]{this})).booleanValue();
        }
        if (this.i == null) {
            this.i = Boolean.valueOf(R("fix_anr_for_init_cookie_manager", false));
        }
        return Build.VERSION.SDK_INT <= 25 && this.i.booleanValue() && !Log.isLoggable("CookieANR", 2);
    }

    public final String D() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988506852")) {
            return (String) iSurgeon.surgeon$dispatch("-1988506852", new Object[]{this});
        }
        if (this.e == null) {
            this.e = s0("accs_init_backup_activity");
        }
        com.aliexpress.module.launcher.monitor.util.a.b("StartupAB", "getAccsInitBackupValue: %s", new Object[]{this.e});
        return this.e;
    }

    public final String[] E() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758108665")) {
            return (String[]) iSurgeon.surgeon$dispatch("-758108665", new Object[]{this});
        }
        if (this.K == null) {
            this.K = M("apm_page_ping_pong_use_front", InitSecurityBridge.BLANK_STRING).split("\\|");
        }
        return this.K;
    }

    public final boolean F(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1466083074") ? ((Boolean) iSurgeon.surgeon$dispatch("-1466083074", new Object[]{this, str, Boolean.FALSE})).booleanValue() : R(str, false);
    }

    public final int H(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1361406219")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1361406219", new Object[]{this, str, Integer.valueOf(i)})).intValue();
        }
        try {
            String string = L().getString(str, null);
            if (string != null) {
                return Integer.parseInt(string);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    public final String I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218155000")) {
            return (String) iSurgeon.surgeon$dispatch("-1218155000", new Object[]{this});
        }
        if (this.D == null) {
            this.D = M("kotlinCoroutinesIoLimit", String.valueOf(Runtime.getRuntime().availableProcessors()));
        }
        return this.D;
    }

    public final List<LaunchScene> J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088493805")) {
            return (List) iSurgeon.surgeon$dispatch("1088493805", new Object[]{this});
        }
        if (this.I == null) {
            this.I = d.a.g(M("launch_scene_for_new_launch_list", InitSecurityBridge.BLANK_STRING));
        }
        return this.I;
    }

    public final int K() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117324960")) {
            return ((Integer) iSurgeon.surgeon$dispatch("117324960", new Object[]{this})).intValue();
        }
        if (this.b0 == null) {
            this.b0 = Integer.valueOf(H(SecExceptionCode.SEC_ERROR_ATLAS_ENC, "new_launch_traffic_config"));
        }
        return this.b0.intValue();
    }

    public final SharedPreferences L() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396636528")) {
            return (SharedPreferences) iSurgeon.surgeon$dispatch("396636528", new Object[]{this});
        }
        SharedPreferences sharedPreferences = this.a;
        return sharedPreferences != null ? sharedPreferences : com.aidc.immortal.a.a.getSharedPreferences("ae_enable_startup_optimize_sp", 0);
    }

    public final String M(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390313019")) {
            return (String) iSurgeon.surgeon$dispatch("1390313019", new Object[]{this, str, str2});
        }
        try {
            return L().getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public final String N() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359031820")) {
            return (String) iSurgeon.surgeon$dispatch("-359031820", new Object[]{this});
        }
        if (this.B == null) {
            this.B = M("turtle_optimize_switch", "1|1|0|1|1|0");
        }
        return this.B;
    }

    public final String O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296761823")) {
            return (String) iSurgeon.surgeon$dispatch("-1296761823", new Object[]{this});
        }
        if (this.C == null) {
            this.C = M("turtle_strategy_manager_switch", "0|1|1|1|1|1|1|0|0|1|1|1");
        }
        return this.C;
    }

    public final boolean P() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1598813666")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1598813666", new Object[]{this})).booleanValue();
        }
        if (this.O == null) {
            this.O = Boolean.valueOf(R("is_async_init_aliyun_video_sdk_so", true));
        }
        return this.O.booleanValue();
    }

    public final boolean Q() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-228926778")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-228926778", new Object[]{this})).booleanValue();
        }
        if (this.g == null) {
            if (this.b && R("is_async_init_sdk_when_first_activity", true)) {
                z = true;
            }
            this.g = Boolean.valueOf(z);
        }
        return this.g.booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean R(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            r0 = 2
            r1 = 1
            r2 = 3
            r3 = 0
            java.lang.String r4 = "StartupAB"
            com.alibaba.surgeon.bridge.ISurgeon r5 = com.aliexpress.app.optimize.startup.abtest.StartupAB.$surgeonFlag
            java.lang.String r6 = "143072905"
            boolean r7 = com.alibaba.surgeon.instrument.InstrumentAPI.support(r5, r6)
            if (r7 == 0) goto L28
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r3] = r8
            r2[r1] = r9
            r2[r0] = r10
            java.lang.Object r9 = r5.surgeon$dispatch(r6, r2)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            return r9
        L28:
            android.content.SharedPreferences r5 = r8.L()     // Catch: java.lang.Exception -> L41
            java.lang.String r6 = java.lang.String.valueOf(r10)     // Catch: java.lang.Exception -> L41
            java.lang.String r5 = r5.getString(r9, r6)     // Catch: java.lang.Exception -> L41
            if (r10 == 0) goto L43
            java.lang.String r6 = "false"
            boolean r5 = r6.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L41
            if (r5 == 0) goto L57
            r5 = 0
            goto L58
        L41:
            r5 = move-exception
            goto L4b
        L43:
            java.lang.String r6 = "true"
            boolean r5 = r6.equalsIgnoreCase(r5)     // Catch: java.lang.Exception -> L41
            goto L58
        L4b:
            java.lang.String r6 = "isConfigOpen occur error, "
            java.lang.String r5 = a8.a.a(r6, r5)
            java.lang.Object[] r6 = new java.lang.Object[r3]
            com.aliexpress.module.launcher.monitor.util.a.c(r4, r5, r6)
        L57:
            r5 = r10
        L58:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r3] = r9
            r2[r1] = r10
            r2[r0] = r6
            java.lang.String r9 = "isConfigOpen, spKey: %s, defVal: %s, result: %s"
            com.aliexpress.module.launcher.monitor.util.a.d(r4, r9, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.optimize.startup.abtest.StartupAB.R(java.lang.String, boolean):boolean");
    }

    public final boolean S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "542499790")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("542499790", new Object[]{this})).booleanValue();
        }
        if (this.z == null) {
            this.z = Boolean.valueOf(R("is_enable_delay_init_surgeon_p_on_low_device_level", true));
        }
        return this.z.booleanValue();
    }

    public final boolean T() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "480173007")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("480173007", new Object[]{this})).booleanValue();
        }
        if (this.S == null) {
            this.S = Boolean.valueOf(R("is_detail_screenshot_uri_resolver_enabled", true));
        }
        return this.S.booleanValue();
    }

    public final boolean U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "510804338") ? ((Boolean) iSurgeon.surgeon$dispatch("510804338", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean V() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055656453")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2055656453", new Object[]{this})).booleanValue();
        }
        if (this.X == null) {
            this.X = Boolean.valueOf(R("enable_ahe_optimize", false));
        }
        return this.X.booleanValue();
    }

    public final boolean W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "747565912") ? ((Boolean) iSurgeon.surgeon$dispatch("747565912", new Object[]{this})).booleanValue() : R("enable_accs_back_manager_init", false);
    }

    public final boolean X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1532408941")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1532408941", new Object[]{this})).booleanValue();
        }
        if (this.J == null) {
            this.J = Boolean.valueOf(R("enable_apm_global_ping_pong_use_front", false));
        }
        return this.J.booleanValue();
    }

    public final boolean Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "571080168")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("571080168", new Object[]{this})).booleanValue();
        }
        if (this.W == null) {
            if (Log.isLoggable("mainBigCore", 2)) {
                this.W = Boolean.TRUE;
                return true;
            }
            try {
                this.W = Boolean.valueOf(OrangeUtils.hash(ne.a.c(com.aidc.immortal.a.a)) % 100 < ((long) H(0, "main_thread_bind_big_core_config")));
            } catch (Exception unused) {
                this.W = Boolean.FALSE;
            }
        }
        return this.W.booleanValue();
    }

    public final boolean Z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1918555885")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1918555885", new Object[]{this})).booleanValue();
        }
        if (this.c0 == null) {
            this.c0 = Boolean.valueOf(R("enable_facebook_appevent", false));
        }
        return this.c0.booleanValue();
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223397036")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1223397036", new Object[]{this})).booleanValue();
        }
        if (this.k == null) {
            this.k = s0("fix_crash_for_ap_security_sdk_device_list");
        }
        return x90.b.a.d(this.k);
    }

    public final boolean a0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772156479")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("772156479", new Object[]{this})).booleanValue();
        }
        if (this.g0 == null) {
            this.g0 = Boolean.valueOf(R("isNewHome2026", false));
        }
        return this.g0.booleanValue();
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371690251")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("371690251", new Object[]{this})).booleanValue();
        }
        if (this.d0 == null) {
            this.d0 = Boolean.valueOf(R("disable_low_device_ai", true));
        }
        return this.d0.booleanValue();
    }

    public final boolean b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "648835671")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("648835671", new Object[]{this})).booleanValue();
        }
        if (this.V == null) {
            this.V = Boolean.valueOf(R("enable_new_houyi_optimize", true));
        }
        return this.V.booleanValue();
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106740551")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1106740551", new Object[]{this})).booleanValue();
        }
        if (this.F == null) {
            this.F = Boolean.valueOf(R("is_report_user_screenshot_ut_event", true));
        }
        com.aliexpress.module.launcher.monitor.util.a.b("StartupAB", "isReportUserScreenshotUtEvent: %s", new Object[]{this.F});
        return this.F.booleanValue();
    }

    public final boolean c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "502302577")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("502302577", new Object[]{this})).booleanValue();
        }
        if (this.r == null) {
            this.r = Boolean.valueOf(R("enable_orange_sdk_diff_index", false));
        }
        return this.r.booleanValue();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736840723")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1736840723", new Object[]{this})).booleanValue();
        }
        if (this.q == null) {
            this.q = Boolean.valueOf(R("enable_add_init_dai_sdk_crash_ut_event", true));
        }
        return this.q.booleanValue();
    }

    public final boolean d0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94705984")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-94705984", new Object[]{this})).booleanValue();
        }
        if (this.o == null) {
            boolean zR = R("enable_pre_init_uc_core", true);
            boolean zD = x0.a.d();
            Boolean boolValueOf = Boolean.valueOf(zR && !zD);
            this.o = boolValueOf;
            com.aliexpress.module.launcher.monitor.util.a.c("StartupAB", "constructor, enablePreInitUcCoreFinalValue: %s, enablePreInitUcCore: %s, ucInstalled: %s", new Object[]{boolValueOf, Boolean.valueOf(zR), Boolean.valueOf(zD)});
        }
        return this.o.booleanValue();
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446840835")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1446840835", new Object[]{this})).booleanValue();
        }
        if (this.w == null) {
            this.w = Boolean.valueOf(R("isEnableApmPerformanceOptimize", true));
        }
        return this.w.booleanValue();
    }

    public final boolean e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430930634")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1430930634", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final boolean f() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321422409")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-321422409", new Object[]{this})).booleanValue();
        }
        if (this.n == null) {
            if (R("is_remote_login_enable", true) && u.a(com.aidc.immortal.a.a)) {
                z = true;
            }
            this.n = Boolean.valueOf(z);
        }
        return this.n.booleanValue();
    }

    public final boolean f0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "945310145")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("945310145", new Object[]{this})).booleanValue();
        }
        if (this.N == null) {
            this.N = Boolean.valueOf(R("enable_upload_url_convert_log", false));
        }
        return this.N.booleanValue();
    }

    public final boolean g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931702379")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1931702379", new Object[]{this})).booleanValue();
        }
        if (this.H == null) {
            this.H = Boolean.valueOf(R("is_wait_for_network_sdk_finished", false));
        }
        return this.H.booleanValue();
    }

    public final boolean g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684849457")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("684849457", new Object[]{this})).booleanValue();
        }
        if (this.M == null) {
            this.M = Boolean.valueOf(R("enable_url_convert_optimize", false));
        }
        return this.M.booleanValue();
    }

    public final void h(@NonNull HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676622870")) {
            iSurgeon.surgeon$dispatch("676622870", new Object[]{this, map});
            return;
        }
        try {
            map.put("memTotal", String.valueOf(e.a.a()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean h0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-721516838")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-721516838", new Object[]{this})).booleanValue();
        }
        if (this.y == null) {
            this.y = Boolean.valueOf(R("isEnableZCacheLaunchOptimize", true));
        }
        return this.y.booleanValue();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313611422")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("313611422", new Object[]{this})).booleanValue();
        }
        if (this.Y == null) {
            this.Y = Boolean.FALSE;
            boolean zR = R("need_disable_cookie_manager", false);
            if (Log.isLoggable("disableCookie", 2)) {
                zR = true;
            }
            if (zR) {
                this.Y = Boolean.valueOf(!x90.b.a.f());
            }
        }
        return this.Y.booleanValue();
    }

    public final boolean i0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "913976170")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("913976170", new Object[]{this})).booleanValue();
        }
        if (this.G == null) {
            this.G = Boolean.valueOf(R("is_fix_ugc_profile_activity_crash_in_aab", true));
        }
        com.aliexpress.module.launcher.monitor.util.a.b("StartupAB", "isFixUGCProfileActivityCrash: %s", new Object[]{this.G});
        return this.G.booleanValue();
    }

    public final boolean j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020101526")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1020101526", new Object[]{this})).booleanValue();
        }
        if (this.j == null) {
            this.j = Boolean.valueOf(R("is_network_config_sync_v2", false));
        }
        return this.j.booleanValue();
    }

    public final boolean j0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "444892017")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("444892017", new Object[]{this})).booleanValue();
        }
        if (this.Q == null) {
            this.Q = Boolean.valueOf(R("fix_work_manager_force_stop_runnable_crash", true));
        }
        return this.Q.booleanValue();
    }

    public final boolean k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009918295")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1009918295", new Object[]{this})).booleanValue();
        }
        if (this.E == null) {
            this.E = Boolean.valueOf(R("enable_orange_api_service_and_remove_old_logic", true));
        }
        com.aliexpress.module.launcher.monitor.util.a.b("StartupAB", "enableOrangeApiServiceAndRemoveOldLogic: %s", new Object[]{this.E});
        return this.E.booleanValue();
    }

    public final boolean k0() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246379637")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1246379637", new Object[]{this})).booleanValue();
        }
        if (this.f == null) {
            if (this.b && R("optimize_uc_core_init_when_first_activity", false)) {
                z = true;
            }
            this.f = Boolean.valueOf(z);
        }
        return this.f.booleanValue();
    }

    public final boolean l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1034710451")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1034710451", new Object[]{this})).booleanValue();
        }
        if (this.t == null) {
            this.t = Boolean.valueOf(R("is_open_apm_func_with_metrickit", false));
        }
        return this.t.booleanValue();
    }

    public final boolean l0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-690067884")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-690067884", new Object[]{this})).booleanValue();
        }
        if (this.P == null) {
            this.P = Boolean.valueOf(R("is_open_ae_lspass_in_android_16", true));
        }
        return this.P.booleanValue();
    }

    public final long m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "838655853")) {
            return ((Long) iSurgeon.surgeon$dispatch("838655853", new Object[]{this})).longValue();
        }
        try {
            return Long.parseLong(L().getString("painter_init_low_memory_threshold", InitSecurityBridge.BLANK_STRING));
        } catch (Exception unused) {
            return 4194L;
        }
    }

    public final boolean m0() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1022383759")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1022383759", new Object[]{this})).booleanValue();
        }
        if (this.c == null) {
            boolean zR = R("optimize_detail_deeplink", true);
            if (com.aliexpress.module.launcher.monitor.util.a.a && !zR) {
                zR = LocalSwitches.isSwitchOn(".ae_startup_optimize_detail_deeplink");
                com.aliexpress.module.launcher.monitor.util.a.d("StartupAB", "constructor, local switches tempOptimizeDetailDeeplink: %s", new Object[]{Boolean.valueOf(zR)});
            }
            if (this.b && zR) {
                z = true;
            }
            this.c = Boolean.valueOf(z);
        }
        return this.c.booleanValue();
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752020883")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1752020883", new Object[]{this})).booleanValue();
        }
        if (this.U == null) {
            this.U = Boolean.valueOf(R("is_network_sdk_init_with_params", true));
        }
        return this.U.booleanValue();
    }

    public final boolean n0() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597130515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("597130515", new Object[]{this})).booleanValue();
        }
        if (this.d == null) {
            boolean zR = R("optimize_page_load_backup_logic", true);
            if (this.b && zR) {
                z = true;
            }
            this.d = Boolean.valueOf(z);
        }
        return this.d.booleanValue();
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1875331529")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1875331529", new Object[]{this})).booleanValue();
        }
        if (this.p == null) {
            this.p = Boolean.valueOf(R("enable_optimize_init_dai_sdk", true));
        }
        return this.p.booleanValue();
    }

    public final boolean o0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-984258601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-984258601", new Object[]{this})).booleanValue();
        }
        if (this.T == null) {
            this.T = Boolean.valueOf(R("is_report_ahe_get_identifier_ut_event", true));
        }
        return this.T.booleanValue();
    }

    public final void p(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-112968687")) {
            iSurgeon.surgeon$dispatch("-112968687", new Object[]{this, str, str2});
            return;
        }
        com.aliexpress.module.launcher.monitor.util.a.c("StartupAB", "saveConfigValue, key: %s, value: %s", new Object[]{str, str2});
        if (str == null || str2 == null) {
            return;
        }
        L().edit().putString(str, str2).apply();
    }

    public final boolean p0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1083280715")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1083280715", new Object[]{this})).booleanValue();
        }
        if (this.m == null) {
            this.m = Boolean.valueOf(R("enable_rta_touch_trace", true));
        }
        return this.m.booleanValue();
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-283157244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-283157244", new Object[]{this})).booleanValue();
        }
        if (this.x == null) {
            this.x = Boolean.valueOf(R("isAwcnLaunchOptimize", false));
        }
        return this.x.booleanValue();
    }

    public final boolean q0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62424340")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-62424340", new Object[]{this})).booleanValue();
        }
        if (Log.isLoggable("enableNewScreenshot", 2)) {
            return true;
        }
        Boolean bool = this.h0;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zEquals = Objects.equals(AEGlobalExperimentSDK.a.A("imgsearch_screenshot_bucket"), "1");
        this.h0 = Boolean.valueOf(zEquals);
        return zEquals;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136155895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("136155895", new Object[]{this})).booleanValue();
        }
        if (this.u == null) {
            this.u = Boolean.valueOf(R("is_enable_mtop_device_id_cache", false));
        }
        return this.u.booleanValue();
    }

    public final boolean r0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600191421")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("600191421", new Object[]{this})).booleanValue();
        }
        if (this.R == null) {
            this.R = Boolean.valueOf(R("is_set_daemon_debug_mode_4_tshell", false));
        }
        return this.R.booleanValue();
    }

    public final boolean s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "366625098")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("366625098", new Object[]{this})).booleanValue();
        }
        if (this.A == null) {
            this.A = Boolean.valueOf(i.a.k(com.aidc.immortal.a.a));
        }
        return this.A.booleanValue();
    }

    public final String s0(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "306933187")) {
            return (String) iSurgeon.surgeon$dispatch("306933187", new Object[]{this, str});
        }
        try {
            return L().getString(str, InitSecurityBridge.BLANK_STRING);
        } catch (Exception unused) {
            return InitSecurityBridge.BLANK_STRING;
        }
    }

    public final boolean t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1181812537")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1181812537", new Object[]{this})).booleanValue();
        }
        if (this.s == null) {
            this.s = Boolean.valueOf(R("is_enable_apm_fps", false));
        }
        return this.s.booleanValue();
    }

    public final boolean t0() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1121020500")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1121020500", new Object[]{this})).booleanValue();
        }
        if (this.h == null) {
            if (this.b && R("skip_on_create_stage_task_for_first_activity", true)) {
                z = true;
            }
            this.h = Boolean.valueOf(z);
        }
        return this.h.booleanValue();
    }

    public final boolean u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703682274")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("703682274", new Object[]{this})).booleanValue();
        }
        if (this.l == null) {
            this.l = Boolean.valueOf(R("is_fix_canary_webview_crash", true));
        }
        return this.l.booleanValue();
    }

    public final boolean v() {
        long jLongValue;
        boolean zBooleanValue;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144400079")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("144400079", new Object[]{this})).booleanValue();
        }
        if (this.v == null) {
            boolean zR = R("enable_device_info_track", true);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1309884974")) {
                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("-1309884974", new Object[]{this, "device_info_sampling_rate", 0L})).longValue();
            } else {
                try {
                    String string = L().getString("device_info_sampling_rate", null);
                    jLongValue = string != null ? Long.parseLong(string) : 0L;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                com.aliexpress.module.launcher.monitor.util.a.d("StartupAB", "isConfigOpen, spKey: %s, defVal: %s, result: %s", new Object[]{"device_info_sampling_rate", 0L, Long.valueOf(jLongValue)});
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1323749539")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1323749539", new Object[]{this, Long.valueOf(jLongValue)})).booleanValue();
            } else {
                try {
                    zBooleanValue = ((long) Math.abs(ne.a.c(com.aidc.immortal.a.a).hashCode())) % 100 < jLongValue;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (zR && zBooleanValue) {
                z = true;
            }
            this.v = Boolean.valueOf(z);
        }
        return this.v.booleanValue();
    }

    public final boolean w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-978543777")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-978543777", new Object[]{this})).booleanValue();
        }
        if (this.f0 == null) {
            this.f0 = Boolean.valueOf(R("enable_lazy_init_crash_report", false));
        }
        return this.f0.booleanValue();
    }

    public final boolean x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "809793955")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("809793955", new Object[]{this})).booleanValue();
        }
        if (this.a0 == null) {
            this.a0 = Boolean.valueOf(R("enable_home_multi_tab_optimize_2", false));
        }
        return this.a0.booleanValue();
    }

    public final boolean y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-24319301")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-24319301", new Object[]{this})).booleanValue();
        }
        if (this.e0 == null) {
            this.e0 = Boolean.valueOf(R("enable_nav_unify_override_transition", false));
            if (Log.isLoggable("animOpt", 2)) {
                return true;
            }
        }
        return this.e0.booleanValue();
    }

    public final boolean z() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1935398114")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1935398114", new Object[]{this})).booleanValue();
        }
        if (this.L == null) {
            this.L = Boolean.valueOf(R("enable_pre_init_security_manager", true));
        }
        return this.L.booleanValue();
    }
}
