package hu;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.scene.CartScene;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.utils.l;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.b;
import tg0.e;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashMap a = new LinkedHashMap();

    @Nullable
    public final Map<String, Object> a(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1908899243")) {
            return (Map) iSurgeon.surgeon$dispatch("1908899243", new Object[]{this, cartScene});
        }
        i.f(cartScene, "scene");
        if (cartScene.getRawValue().length() != 0) {
            String strC = c();
            Map<String, Object> map = (Map) this.a.get(cartScene);
            if (map != null) {
                Object obj = map.get("identityStr");
                String str = obj instanceof String ? (String) obj : null;
                boolean z = !map.isEmpty() && i.a(str, strC);
                if (!z) {
                    l.a("CartDataCenter", "acquireData miss scene=" + cartScene + " cachedIdentity=" + str + " currentIdentity=" + strC, new Object[0]);
                }
                if (z) {
                    return map;
                }
            }
        }
        return null;
    }

    @NotNull
    public final List<CartScene> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237733498") ? (List) iSurgeon.surgeon$dispatch("-237733498", new Object[]{this}) : y.i0(this.a.keySet());
    }

    @NotNull
    public final String c() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1590788779")) {
            return (String) iSurgeon.surgeon$dispatch("1590788779", new Object[]{this});
        }
        try {
            LoginInfo loginInfoC = j61.a.b().c();
            obj = Result.constructor-impl(loginInfoC != null ? loginInfoC.adminSeq : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        String strG = e.q().g();
        Province provinceB = k.a().b();
        String str3 = provinceB != null ? provinceB.code : null;
        if (str3 == null) {
            str3 = InitSecurityBridge.BLANK_STRING;
        }
        City cityA = b.c().a();
        String str4 = cityA != null ? cityA.code : null;
        if (str4 != null) {
            str2 = str4;
        }
        String appCurrencyCode = bb0.b.j().getAppCurrencyCode();
        String appLanguage = tg0.i.e().getAppLanguage();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_");
        sb.append(strG);
        sb.append("_");
        sb.append(str3);
        com.lazada.msg.ui.component.translationpanel.i.b(sb, "_", str2, "_", appCurrencyCode);
        sb.append("_");
        sb.append(appLanguage);
        String string = sb.toString();
        i.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void d(@NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750387506")) {
            iSurgeon.surgeon$dispatch("1750387506", new Object[]{this, cartScene});
            return;
        }
        i.f(cartScene, "scene");
        if (cartScene.getRawValue().length() > 0) {
            this.a.remove(cartScene);
        }
    }

    public final void e(@NotNull LinkedHashMap linkedHashMap, @NotNull CartScene cartScene) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561587202")) {
            iSurgeon.surgeon$dispatch("-561587202", new Object[]{this, linkedHashMap, cartScene});
            return;
        }
        i.f(cartScene, "scene");
        if (cartScene.getRawValue().length() <= 0 || linkedHashMap.isEmpty()) {
            return;
        }
        this.a.put(cartScene, linkedHashMap);
    }
}
