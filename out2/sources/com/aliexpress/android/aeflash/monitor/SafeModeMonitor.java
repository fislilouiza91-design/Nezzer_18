package com.aliexpress.android.aeflash.monitor;

import android.app.Application;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.AESreFlash;
import com.aliexpress.android.aeflash.error.SreErrorType;
import com.aliexpress.android.aeflash.utils.SREExecutor$postTaskSafe$1;
import com.aliexpress.android.aeflash.utils.e;
import com.aliexpress.android.aeflash.utils.h;
import com.aliexpress.android.aeflash.utils.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.File;
import java.util.HashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SafeModeMonitor {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final SafeModeMonitor a = new SafeModeMonitor();

    @Nullable
    public static File b;

    @Nullable
    public static File c;

    @Nullable
    public static File d;
    public static int e;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public String a = InitSecurityBridge.BLANK_STRING;

        @Nullable
        public Integer b = 0;

        @Nullable
        public String c = InitSecurityBridge.BLANK_STRING;

        @Nullable
        public String d = InitSecurityBridge.BLANK_STRING;

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1309570558") ? (String) iSurgeon.surgeon$dispatch("-1309570558", new Object[]{this}) : this.d;
        }

        @Nullable
        public final Integer b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "372405271") ? (Integer) iSurgeon.surgeon$dispatch("372405271", new Object[]{this}) : this.b;
        }

        @Nullable
        public final String c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1577540387") ? (String) iSurgeon.surgeon$dispatch("-1577540387", new Object[]{this}) : this.c;
        }

        @Nullable
        public final String d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1391420158") ? (String) iSurgeon.surgeon$dispatch("-1391420158", new Object[]{this}) : this.a;
        }

        public final void e(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "53034420")) {
                iSurgeon.surgeon$dispatch("53034420", new Object[]{this, str});
            } else {
                this.d = str;
            }
        }

        public final void f(@Nullable Integer num) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-161170693")) {
                iSurgeon.surgeon$dispatch("-161170693", new Object[]{this, num});
            } else {
                this.b = num;
            }
        }

        public final void g(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1701118303")) {
                iSurgeon.surgeon$dispatch("-1701118303", new Object[]{this, str});
            } else {
                this.c = str;
            }
        }

        public final void h(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "213529116")) {
                iSurgeon.surgeon$dispatch("213529116", new Object[]{this, str});
            } else {
                this.a = str;
            }
        }
    }

    static {
        h hVar = h.a;
        h.a.e(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.SafeModeMonitor.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke() {
                m171invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m171invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1573974471")) {
                    iSurgeon.surgeon$dispatch("-1573974471", new Object[]{this});
                } else {
                    SafeModeMonitor.a.c();
                }
            }
        }, SREExecutor$postTaskSafe$1.INSTANCE);
    }

    public static final a a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1643058303")) {
            return (a) iSurgeon.surgeon$dispatch("-1643058303", new Object[]{a});
        }
        File file = c;
        if (file != null && file.exists()) {
            String strB = kotlin.io.d.b(file);
            if (strB.length() != 0) {
                try {
                    obj = Result.constructor-impl((a) JSON.parseObject(strB, a.class));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(g.a(th));
                }
                return (a) (Result.isFailure-impl(obj) ? null : obj);
            }
        }
        return null;
    }

    public final void b(final int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-758488851")) {
            iSurgeon.surgeon$dispatch("-758488851", new Object[]{this, Integer.valueOf(i)});
        } else {
            h hVar = h.a;
            h.a.e(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.SafeModeMonitor$createSafeModeFile$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m172invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m172invoke() {
                    String strA;
                    String packageName;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "77891033")) {
                        iSurgeon2.surgeon$dispatch("77891033", new Object[]{this});
                        return;
                    }
                    SafeModeMonitor.a.c();
                    if (SafeModeMonitor.b == null) {
                        return;
                    }
                    if (SafeModeMonitor.c == null) {
                        SafeModeMonitor.c = new File(SafeModeMonitor.b, "safeMode.json");
                    }
                    if (SafeModeMonitor.c == null) {
                        return;
                    }
                    SafeModeMonitor.a aVarA = SafeModeMonitor.a();
                    if (aVarA == null) {
                        aVarA = new SafeModeMonitor.a();
                    }
                    SafeModeMonitor.a aVar = new SafeModeMonitor.a();
                    int i2 = i;
                    Integer numB = aVarA.b();
                    aVar.f(Integer.valueOf((numB != null ? numB.intValue() : 0) + 1));
                    aVar.h(((Object) aVarA.d()) + " | " + i.a.b());
                    aVar.g(((Object) aVarA.c()) + " | " + i2);
                    if (TextUtils.isEmpty(aVarA.a())) {
                        Application applicationD = AESreFlash.f.a().d();
                        strA = InitSecurityBridge.BLANK_STRING;
                        if (applicationD != null && (packageName = applicationD.getPackageName()) != null) {
                            strA = packageName;
                        }
                    } else {
                        strA = aVarA.a();
                    }
                    aVar.e(strA);
                    File file = SafeModeMonitor.c;
                    kotlin.jvm.internal.i.c(file);
                    String jSONString = JSON.toJSONString(aVar);
                    kotlin.jvm.internal.i.e(jSONString, "toJSONString(this)");
                    kotlin.io.d.c(file, jSONString);
                }
            }, SREExecutor$postTaskSafe$1.INSTANCE);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1170536563")) {
            iSurgeon.surgeon$dispatch("-1170536563", new Object[]{this});
            return;
        }
        if (b == null) {
            File fileC = com.aliexpress.android.aeflash.utils.c.c();
            File parentFile = fileC == null ? null : fileC.getParentFile();
            if (parentFile == null) {
                return;
            }
            File file = new File(parentFile, "safeMode");
            b = file;
            if (file.exists()) {
                return;
            }
            File file2 = b;
            kotlin.jvm.internal.i.c(file2);
            file2.mkdirs();
        }
    }

    public final void d(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-795522465")) {
            iSurgeon.surgeon$dispatch("-795522465", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        AESreFlash.f.a().a();
        e = i;
        b(i);
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1997277360")) {
            iSurgeon.surgeon$dispatch("-1997277360", new Object[]{this});
            return;
        }
        AESreFlash.f.a().b();
        if (c == null) {
            b(e);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445317571")) {
            iSurgeon.surgeon$dispatch("-1445317571", new Object[]{this});
            return;
        }
        if (!com.aliexpress.android.aeflash.utils.a.a.b(AESreFlash.f.a().d())) {
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.SafeModeMonitor$nothingHappen$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public /* bridge */ /* synthetic */ Object invoke() {
                    m173invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m173invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "405674734")) {
                        iSurgeon2.surgeon$dispatch("405674734", new Object[]{this});
                    } else {
                        e.a.b("SafeModeMonitor", "nothingHappen is running and not mainProcess");
                    }
                }
            });
            return;
        }
        c();
        if (c == null) {
            c = new File(b, "safeMode.json");
        }
        final File file = c;
        if (file != null && file.exists()) {
            h hVar = h.a;
            h.a.e(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.SafeModeMonitor$nothingHappen$2$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m174invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m174invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1739186848")) {
                        iSurgeon2.surgeon$dispatch("-1739186848", new Object[]{this});
                        return;
                    }
                    String strB = kotlin.io.d.b(file);
                    com.aliexpress.android.aeflash.ability.wrapper.a aVar = com.aliexpress.android.aeflash.ability.wrapper.a.a;
                    cv.b bVar = new cv.b(SreErrorType.SAFE_MODE);
                    HashMap mapB = k.b("safeModeContent", strB);
                    l lVar = l.a;
                    aVar.c(bVar, mapB, false);
                    com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.SafeModeMonitor$nothingHappen$2$1.2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m175invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m175invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-732223726")) {
                                iSurgeon3.surgeon$dispatch("-732223726", new Object[]{this});
                            } else {
                                e.a.b("SafeModeMonitor", "deleteSelf ut files");
                            }
                        }
                    });
                    com.aliexpress.android.aeflash.utils.c.b(null, file);
                    if (file.exists()) {
                        kotlin.io.d.c(file, InitSecurityBridge.BLANK_STRING);
                        if (SafeModeMonitor.d == null) {
                            SafeModeMonitor.a.c();
                            SafeModeMonitor.d = new File(SafeModeMonitor.b, "safeMode_fake.json");
                        }
                        File file2 = SafeModeMonitor.d;
                        if (file2 != null) {
                            file.renameTo(file2);
                        }
                    }
                }
            }, SREExecutor$postTaskSafe$1.INSTANCE);
        }
    }
}
