package dh0;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f51313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f51314b = new b();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691396672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-691396672", new Object[]{this})).booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(c());
        f51313a = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public final boolean b(String str, String str2) {
        Object objM197constructorimpl;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1222410993")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1222410993", new Object[]{this, str, str2})).booleanValue();
        }
        try {
            SharedPreferences sharedPreferencesA = c.f51320c.a();
            objM197constructorimpl = Result.m197constructorimpl(sharedPreferencesA != null ? sharedPreferencesA.getString(str, null) : null);
        } catch (Throwable th2) {
            objM197constructorimpl = Result.m197constructorimpl(kotlin.g.a(th2));
        }
        String str3 = (String) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        if (str3 != null) {
            Iterator it = kotlin.text.w.M(str3, new String[]{"|"}, 0, 6).iterator();
            while (it.hasNext()) {
                if (kotlin.text.t.m((String) it.next(), str2, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:6:0x0021, B:8:0x0038, B:10:0x0041, B:12:0x004a, B:17:0x0056, B:20:0x005d, B:22:0x0079, B:24:0x0081, B:27:0x008a, B:32:0x009e, B:35:0x00af), top: B:40:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af A[Catch: Exception -> 0x0054, TRY_LEAVE, TryCatch #0 {Exception -> 0x0054, blocks: (B:6:0x0021, B:8:0x0038, B:10:0x0041, B:12:0x004a, B:17:0x0056, B:20:0x005d, B:22:0x0079, B:24:0x0081, B:27:0x008a, B:32:0x009e, B:35:0x00af), top: B:40:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca A[RETURN] */
    public final boolean c() {
        String countryCode;
        int i12;
        String lowerCase;
        String lowerCase2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1313995613")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1313995613", new Object[]{this})).booleanValue();
        }
        try {
            String str = Build.BRAND;
            kotlin.jvm.internal.i.e(str, "Build.BRAND");
            Locale locale = Locale.ROOT;
            kotlin.jvm.internal.i.e(locale, "Locale.ROOT");
            String lowerCase3 = str.toLowerCase(locale);
            kotlin.jvm.internal.i.e(lowerCase3, "(this as java.lang.String).toLowerCase(locale)");
            if (TextUtils.isEmpty(lowerCase3) || !(kotlin.text.t.t(lowerCase3, "redmi", false) || kotlin.text.t.t(lowerCase3, "xiaomi", false) || kotlin.text.t.t(lowerCase3, "poco", false))) {
                tg0.e eVarQ = tg0.e.q();
                kotlin.jvm.internal.i.e(eVarQ, "CountryManager.getInstance()");
                countryCode = eVarQ.g();
                kotlin.jvm.internal.i.e(countryCode, "countryCode");
                if (!b("county_code_black_list", countryCode) && !"KR".equalsIgnoreCase(countryCode) && !"JP".equalsIgnoreCase(countryCode)) {
                    i12 = Build.VERSION.SDK_INT;
                    if (!b("system_api_black_list", String.valueOf(i12)) && i12 > 33) {
                        lowerCase = str.toLowerCase(locale);
                        kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        if (b("brand_black_list", lowerCase)) {
                            String str2 = Build.MODEL;
                            kotlin.jvm.internal.i.e(str2, "Build.MODEL");
                            lowerCase2 = str2.toLowerCase(locale);
                            kotlin.jvm.internal.i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                            if (b("device_mode_black_list", lowerCase2)) {
                                return false;
                            }
                        }
                    }
                }
            } else if (Build.VERSION.SDK_INT != 34) {
                tg0.e eVarQ2 = tg0.e.q();
                kotlin.jvm.internal.i.e(eVarQ2, "CountryManager.getInstance()");
                countryCode = eVarQ2.g();
                kotlin.jvm.internal.i.e(countryCode, "countryCode");
                if (!b("county_code_black_list", countryCode)) {
                    i12 = Build.VERSION.SDK_INT;
                    if (!b("system_api_black_list", String.valueOf(i12))) {
                        lowerCase = str.toLowerCase(locale);
                        kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        if (b("brand_black_list", lowerCase)) {
                            String str3 = Build.MODEL;
                            kotlin.jvm.internal.i.e(str3, "Build.MODEL");
                            lowerCase2 = str3.toLowerCase(locale);
                            kotlin.jvm.internal.i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                            if (b("device_mode_black_list", lowerCase2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535829706")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-535829706", new Object[]{this})).booleanValue();
        }
        Boolean bool = f51313a;
        if (bool != null) {
            kotlin.jvm.internal.i.c(bool);
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(c());
        f51313a = boolValueOf;
        return boolValueOf.booleanValue();
    }
}
