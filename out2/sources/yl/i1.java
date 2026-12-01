package yl;

import android.util.Log;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorCheckResult;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorList;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nAeValidatorApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AeValidatorApi.kt\ncom/alibaba/sky/auth/user/api/AeValidatorApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1855#2,2:173\n1855#2,2:175\n1#3:177\n*S KotlinDebug\n*F\n+ 1 AeValidatorApi.kt\ncom/alibaba/sky/auth/user/api/AeValidatorApi\n*L\n91#1:173,2\n111#1:175,2\n*E\n"})
public final class i1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public static i1 c;

    @Nullable
    public RegisterValidatorList a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final synchronized i1 a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1954797036")) {
                return (i1) iSurgeon.surgeon$dispatch("1954797036", new Object[]{this});
            }
            if (i1.c == null) {
                i1.c = new i1();
            }
            return i1.c;
        }
    }

    /* JADX WARN: Type inference failed for: r6v7, types: [android.content.Context, com.aliexpress.app.AEApp] */
    public static Object a(String str, i1 i1Var, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310115352")) {
            return iSurgeon.surgeon$dispatch("1310115352", new Object[]{str, i1Var, eVar});
        }
        kotlin.jvm.internal.i.f(str, "$countryCode");
        kotlin.jvm.internal.i.f(i1Var, "this$0");
        bm.i0 i0Var = new bm.i0();
        i0Var.b(str);
        i0Var.c();
        try {
            RegisterValidatorList registerValidatorList = (RegisterValidatorList) i0Var.request();
            if (registerValidatorList == null) {
                return null;
            }
            i1Var.a = registerValidatorList;
            String strB = com.alibaba.sky.util.d.b(registerValidatorList);
            ?? r6 = com.aidc.immortal.a.a;
            return r6.getSharedPreferences(r6.getPackageName(), 0).edit().putString("RegisterValidatorList", strB);
        } catch (Exception e) {
            dm.j.a("refreshValidatorList", e);
            String message = e.getMessage();
            if (message != null) {
                return Integer.valueOf(Log.e("AeValidatorApi", message));
            }
            return null;
        }
    }

    public static kotlin.l b(String str, String str2, com.aliexpress.sky.user.ui.newloginandregister.view.o0 o0Var, i1 i1Var, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "965210612")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("965210612", new Object[]{str, str2, o0Var, i1Var, eVar});
        }
        kotlin.jvm.internal.i.f(i1Var, "this$0");
        bm.h0 h0Var = new bm.h0();
        h0Var.b(str);
        h0Var.c(str2);
        try {
            RegisterValidatorCheckResult registerValidatorCheckResult = (RegisterValidatorCheckResult) h0Var.request();
            if (registerValidatorCheckResult == null) {
                return null;
            }
            if (kotlin.jvm.internal.i.a(registerValidatorCheckResult.getSuccess(), Boolean.TRUE)) {
                o0Var.onSuccess(registerValidatorCheckResult);
                return kotlin.l.a;
            }
            Integer code = registerValidatorCheckResult.getCode();
            o0Var.onFailed(code != null ? code.intValue() : 9999, registerValidatorCheckResult.getReturnObject());
            return kotlin.l.a;
        } catch (Exception e) {
            dm.j.a("isPasswordValid", e);
            e.getMessage();
            o0Var.onFailed(9999, com.aidc.immortal.a.a.getString(2131890958));
            return kotlin.l.a;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.aliexpress.app.AEApp] */
    @Nullable
    public final RegisterValidatorList c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1880863606")) {
            return (RegisterValidatorList) iSurgeon.surgeon$dispatch("1880863606", new Object[]{this});
        }
        if (this.a == null) {
            ?? r1 = com.aidc.immortal.a.a;
            try {
                this.a = (RegisterValidatorList) com.alibaba.sky.util.d.a(RegisterValidatorList.class, r1.getSharedPreferences(r1.getPackageName(), 0).getString("RegisterValidatorList", InitSecurityBridge.BLANK_STRING));
            } catch (Exception e) {
                dm.j.a("validator_json_parse_failed", e);
            }
        }
        return this.a;
    }

    public final void d(@NotNull final String str, @Nullable final String str2, @Nullable final com.aliexpress.sky.user.ui.newloginandregister.view.o0 o0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668132744")) {
            iSurgeon.surgeon$dispatch("1668132744", new Object[]{this, str, str2, o0Var});
        } else {
            d61.e.b().b(new d61.f.a() { // from class: yl.h1
                public final Object run(d61.f.b bVar) {
                    return i1.b(str, str2, o0Var, this, (d61.f.e) bVar);
                }
            });
        }
    }

    public final boolean e(int i, @Nullable String str) {
        List<RegisterValidatorList.ReturnObjectBean> returnObject;
        RegisterValidatorList.ReturnObjectBean returnObjectBean;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1167803370")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1167803370", new Object[]{this, str, Integer.valueOf(i)})).booleanValue();
        }
        RegisterValidatorList registerValidatorListC = c();
        if (registerValidatorListC != null) {
            if (com.aliexpress.service.utils.x.c(str)) {
                return false;
            }
            List<RegisterValidatorList.ReturnObjectBean> returnObject2 = registerValidatorListC.getReturnObject();
            if (returnObject2 == null || i >= returnObject2.size()) {
                return true;
            }
            RegisterValidatorList registerValidatorListC2 = c();
            return Pattern.matches(String.valueOf((registerValidatorListC2 == null || (returnObject = registerValidatorListC2.getReturnObject()) == null || (returnObjectBean = returnObject.get(i)) == null) ? null : returnObjectBean.getRegExp()), str);
        }
        return true;
    }

    public final void f(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293205424")) {
            iSurgeon.surgeon$dispatch("-1293205424", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "countryCode");
            d61.e.b().b(new com.aliexpress.module.home.debug.e(str, this, 1));
        }
    }
}
