package com.alibaba.aliexpresshd.util.sensitivity;

import aj1.j;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.payment.ui.widgets.o0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.u;
import dh.k;
import java.util.HashMap;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class UserSensitivityManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f8845b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final e<UserSensitivityManager> f8846c = f.b(new kv1.a<UserSensitivityManager>() { // from class: com.alibaba.aliexpresshd.util.sensitivity.UserSensitivityManager$Companion$instance$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final UserSensitivityManager m192invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1388301265") ? (UserSensitivityManager) iSurgeon.surgeon$dispatch("-1388301265", new Object[]{this}) : UserSensitivityManager.b.f8848a.a();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8847a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final UserSensitivityManager a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2146422073") ? (UserSensitivityManager) iSurgeon.surgeon$dispatch("2146422073", new Object[]{this}) : (UserSensitivityManager) UserSensitivityManager.f8846c.getValue();
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f8848a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final UserSensitivityManager f8849b = new UserSensitivityManager();

        @NotNull
        public final UserSensitivityManager a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1679983250") ? (UserSensitivityManager) iSurgeon.surgeon$dispatch("-1679983250", new Object[]{this}) : f8849b;
        }
    }

    public static Result a(UserSensitivityManager userSensitivityManager, d61.f.e eVar) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58686845")) {
            return (Result) iSurgeon.surgeon$dispatch("-58686845", new Object[]{userSensitivityManager, eVar});
        }
        i.f(userSensitivityManager, "this$0");
        try {
            HashMap map = new HashMap();
            ISurgeon iSurgeon2 = $surgeonFlag;
            map.put("version", InstrumentAPI.support(iSurgeon2, "1927522193") ? (String) iSurgeon2.surgeon$dispatch("1927522193", new Object[]{userSensitivityManager}) : Log.DEFAULT_PRIORITY);
            int i10 = userSensitivityManager.f8847a + 1;
            userSensitivityManager.f8847a = i10;
            map.put("reportCount", String.valueOf(i10));
            map.putAll(eh.a.a());
            PermissionInfoCollector.a aVar = PermissionInfoCollector.f8833e;
            map.putAll(aVar.a().c());
            DeviceInfoCollector.a aVar2 = DeviceInfoCollector.f8829a;
            map.putAll(aVar2.a().a());
            UserActionCollector.a aVar3 = UserActionCollector.f8841a;
            map.putAll(aVar3.a().a());
            int iB = eh.a.b() + aVar.a().d() + aVar2.a().h() + aVar3.a().d();
            map.put("userSensitivityScore", String.valueOf(iB));
            sf.a.a("UserSensitivityManager", i.l(Integer.valueOf(iB), "reportUserSensitivity userSensitivityScore = "));
            j.d("Page_Push", "UserSensitivity", map);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            sf.a.b("UserSensitivityManager", i.l(th3.getMessage(), "reportUserSensitivity error:"));
            HashMap map2 = new HashMap();
            String message = th3.getMessage();
            if (message == null) {
                message = CodeInputView.EMPTY_TEXT;
            }
            map2.put(AHESnapshotModel.KEY_ERROR_MSG, message);
            j.f("Page_Push", "reportUserSensitivity_Error", map2);
        }
        return Result.box-impl(obj);
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1599911577")) {
            iSurgeon.surgeon$dispatch("1599911577", new Object[]{this});
            return;
        }
        if (k.f12925a.t()) {
            sf.a.a("UserSensitivityManager", "reportUserSensitivity,process:" + ((Object) u.c(com.aidc.immortal.a.f6247a)) + ",thread:" + ((Object) Thread.currentThread().getName()));
            d61.e.b().b(new o0(this));
        }
    }
}
