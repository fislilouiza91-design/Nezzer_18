package va0;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.module.qrcode.view.g;
import com.aliexpress.service.utils.l;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import za0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(@NonNull GdmOceanNetScene gdmOceanNetScene) {
        String strEncode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075737958")) {
            iSurgeon.surgeon$dispatch("-2075737958", new Object[]{gdmOceanNetScene});
            return;
        }
        za0.e eVar = (za0.e) k.d(za0.e.class);
        gdmOceanNetScene.putRequest("locale", Env.findLocale());
        gdmOceanNetScene.putRequest("_state", eVar.getState());
        gdmOceanNetScene.putRequest("_city", eVar.t());
        ISurgeon iSurgeon2 = $surgeonFlag;
        String strEncode2 = null;
        if (InstrumentAPI.support(iSurgeon2, "1405315543")) {
            strEncode = (String) iSurgeon2.surgeon$dispatch("1405315543", new Object[0]);
        } else {
            City cityA = tg0.b.c().a();
            if (cityA != null) {
                try {
                    strEncode = URLEncoder.encode(cityA.name, StandardCharsets.UTF_8.name());
                } catch (Exception unused) {
                    strEncode = cityA.name;
                }
            } else {
                strEncode = null;
            }
        }
        gdmOceanNetScene.putRequest("_cityName", strEncode);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1770443517")) {
            strEncode2 = (String) iSurgeon3.surgeon$dispatch("1770443517", new Object[0]);
        } else {
            Province provinceB = tg0.k.a().b();
            if (provinceB != null) {
                try {
                    strEncode2 = URLEncoder.encode(provinceB.name, StandardCharsets.UTF_8.name());
                } catch (Exception unused2) {
                    strEncode2 = provinceB.name;
                }
            }
        }
        gdmOceanNetScene.putRequest("_stateName", strEncode2);
        String strE = eVar.e();
        if (TextUtils.isEmpty(strE)) {
            return;
        }
        gdmOceanNetScene.putRequest("_zipCode", strE);
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1175336172")) {
            iSurgeon.surgeon$dispatch("-1175336172", new Object[]{str});
            return;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            l.a("ut-ab", "abInfo|" + str, new Object[0]);
            d61.e.b().f(new g(str), d61.d.a.e);
        } catch (Exception e) {
            l.d("ut-ab", e, new Object[0]);
        }
    }

    public static void c(Map<String, List<String>> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1585983877")) {
            iSurgeon.surgeon$dispatch("-1585983877", new Object[]{map});
            return;
        }
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                if (map.get("MTOP-utab") != null && !map.get("MTOP-utab").isEmpty()) {
                    b(map.get("MTOP-utab").get(0));
                } else {
                    if (map.get("mtop-utab") == null || map.get("mtop-utab").isEmpty()) {
                        return;
                    }
                    b(map.get("mtop-utab").get(0));
                }
            } catch (Exception e) {
                l.d("ut-ab", e, new Object[0]);
            }
        }
    }
}
