package jy;

import ab0.b;
import android.content.SharedPreferences;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();
    public static boolean b;

    public final String a() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1606798617")) {
            return (String) iSurgeon.surgeon$dispatch("-1606798617", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(j61.a.b().k() ? String.valueOf(j61.a.b().c().memberSeq) : InitSecurityBridge.BLANK_STRING);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        return str == null ? InitSecurityBridge.BLANK_STRING : str;
    }

    public final SharedPreferences b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-480016829") ? (SharedPreferences) iSurgeon.surgeon$dispatch("-480016829", new Object[]{this}) : b.c(com.aidc.immortal.a.a.getApplicationContext(), "search_relogin_user_id");
    }

    @NotNull
    public final String c() {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1413095259")) {
            return (String) iSurgeon.surgeon$dispatch("-1413095259", new Object[]{this});
        }
        try {
            obj = Result.constructor-impl(j61.a.b().e());
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String strA = (String) obj;
        String str = InitSecurityBridge.BLANK_STRING;
        if (strA == null) {
            strA = InitSecurityBridge.BLANK_STRING;
        }
        if (strA.length() == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1794980194")) {
                strA = (String) iSurgeon2.surgeon$dispatch("-1794980194", new Object[]{this});
            } else {
                try {
                    String string = b().getString("relogin_user_id", InitSecurityBridge.BLANK_STRING);
                    if (string == null) {
                        string = InitSecurityBridge.BLANK_STRING;
                    }
                    obj2 = Result.constructor-impl(string);
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                String str2 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
                if (str2 != null) {
                    str = str2;
                }
                strA = str;
            }
            if (strA.length() == 0) {
                strA = a();
            }
        }
        if (!b) {
            String strA2 = a();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "607121941")) {
                iSurgeon3.surgeon$dispatch("607121941", new Object[]{this, strA2});
            } else {
                try {
                    b().edit().putString("relogin_user_id", strA2).apply();
                    Result.constructor-impl(l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
            }
            b = true;
        }
        return strA;
    }
}
