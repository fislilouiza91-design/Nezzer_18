package ny;

import android.content.Context;
import android.os.Build;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.ut.device.UTDevice;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.builders.MapBuilder;
import org.jetbrains.annotations.NotNull;
import oy.i;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    public d(@NotNull Context context) {
        this.a = context;
    }

    @Override // oy.i
    @NotNull
    public final oy.h a() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        String str;
        LoginInfo loginInfoC;
        Object obj8;
        Map mapBuild;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719517399")) {
            return (oy.h) iSurgeon.surgeon$dispatch("1719517399", new Object[]{this});
        }
        String str2 = Build.VERSION.RELEASE;
        String str3 = str2 == null ? InitSecurityBridge.BLANK_STRING : str2;
        String strC = wa0.b.c();
        String str4 = strC == null ? InitSecurityBridge.BLANK_STRING : strC;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1099820912");
        Context context = this.a;
        if (zSupport) {
            mapBuild = (Map) iSurgeon2.surgeon$dispatch("1099820912", new Object[]{this, str3, str4});
        } else {
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("os_version", str3);
            mapBuilder.put("app_client_v", str4);
            mapBuilder.put("isAENSearch", "true");
            try {
                City cityA = tg0.b.c().a();
                String str5 = cityA != null ? cityA.code : null;
                if (str5 == null) {
                    str5 = InitSecurityBridge.BLANK_STRING;
                }
                obj = Result.constructor-impl(str5);
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("_city", obj);
            try {
                Province provinceB = k.a().b();
                String str6 = provinceB != null ? provinceB.code : null;
                if (str6 == null) {
                    str6 = InitSecurityBridge.BLANK_STRING;
                }
                obj2 = Result.constructor-impl(str6);
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("_state", obj2);
            try {
                String strG = tg0.e.q().g();
                if (strG == null) {
                    strG = InitSecurityBridge.BLANK_STRING;
                }
                obj3 = Result.constructor-impl(strG);
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(kotlin.g.a(th3));
            }
            if (Result.isFailure-impl(obj3)) {
                obj3 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("shipToCountry", obj3);
            try {
                String strFindLocale = Env.findLocale();
                if (strFindLocale == null) {
                    strFindLocale = InitSecurityBridge.BLANK_STRING;
                }
                obj4 = Result.constructor-impl(strFindLocale);
            } catch (Throwable th4) {
                obj4 = Result.constructor-impl(kotlin.g.a(th4));
            }
            if (Result.isFailure-impl(obj4)) {
                obj4 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("locale", obj4);
            try {
                String strA = sc.a.a();
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                obj5 = Result.constructor-impl(strA);
            } catch (Throwable th5) {
                obj5 = Result.constructor-impl(kotlin.g.a(th5));
            }
            if (Result.isFailure-impl(obj5)) {
                obj5 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("currency", obj5);
            try {
                String strC2 = ne.a.c(context);
                if (strC2 == null) {
                    strC2 = InitSecurityBridge.BLANK_STRING;
                }
                obj6 = Result.constructor-impl(strC2);
            } catch (Throwable th6) {
                obj6 = Result.constructor-impl(kotlin.g.a(th6));
            }
            if (Result.isFailure-impl(obj6)) {
                obj6 = InitSecurityBridge.BLANK_STRING;
            }
            mapBuilder.put("visitorId", obj6);
            mapBuilder.put("hyperspaceBucketId", "0");
            mapBuilder.put("supportNJ", "true");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "589388858")) {
                str = (String) iSurgeon3.surgeon$dispatch("589388858", new Object[]{this});
            } else {
                try {
                    j61.a aVarB = j61.a.b();
                    if (!aVarB.k()) {
                        aVarB = null;
                    }
                    obj7 = Result.constructor-impl((aVarB == null || (loginInfoC = aVarB.c()) == null) ? null : Long.valueOf(loginInfoC.memberSeq).toString());
                } catch (Throwable th7) {
                    obj7 = Result.constructor-impl(kotlin.g.a(th7));
                }
                if (Result.isFailure-impl(obj7)) {
                    obj7 = null;
                }
                str = (String) obj7;
            }
            if (str != null) {
                mapBuilder.put(InitSecurityBridge.ARGS_USER_ID, str);
            }
            try {
                obj8 = Result.constructor-impl(jy.a.a.c());
            } catch (Throwable th8) {
                obj8 = Result.constructor-impl(kotlin.g.a(th8));
            }
            if (Result.isFailure-impl(obj8)) {
                obj8 = InitSecurityBridge.BLANK_STRING;
            }
            String str7 = (String) (((String) obj8).length() > 0 ? obj8 : null);
            if (str7 != null) {
                mapBuilder.put("userid_algo", str7);
            }
            mapBuild = mapBuilder.build();
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        Map<String, String> mapB = InstrumentAPI.support(iSurgeon4, "1485245227") ? (Map) iSurgeon4.surgeon$dispatch("1485245227", new Object[]{this}) : ry.b.a.b();
        String strB = wa0.a.b();
        String str8 = strB == null ? InitSecurityBridge.BLANK_STRING : strB;
        String utdid = UTDevice.getUtdid(context);
        return new oy.h(str8, utdid == null ? InitSecurityBridge.BLANK_STRING : utdid, str3, str4, mapBuild, mapB);
    }
}
