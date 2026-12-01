package y9;

import androidx.annotation.NonNull;
import com.alibaba.aliexpress.featuremanager.t;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import java.util.HashMap;
import java.util.Map;
import tg0.k;
import xa.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class e extends b<la.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894816682")) {
            iSurgeon.surgeon$dispatch("-894816682", new Object[]{this});
        }
    }

    @Override // y9.b
    public final boolean C(b.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1901995653")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1901995653", new Object[]{this, cVar})).booleanValue();
        }
        System.currentTimeMillis();
        return super.C(cVar);
    }

    public void M() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191472064")) {
            iSurgeon.surgeon$dispatch("191472064", new Object[]{this});
            return;
        }
        this.f17262m.put("n", t.f7700a + CodeInputView.EMPTY_TEXT);
    }

    public void N() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1903165550")) {
            iSurgeon.surgeon$dispatch("1903165550", new Object[]{this});
            return;
        }
        M();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1043757597");
        HashMap map = this.f17262m;
        String str2 = CodeInputView.EMPTY_TEXT;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1043757597", new Object[]{this});
        } else {
            map.put("shpt_co", tg0.e.q().g());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1710027992")) {
                str = (String) iSurgeon3.surgeon$dispatch("1710027992", new Object[]{this});
            } else {
                ISurgeon iSurgeon4 = $surgeonFlag;
                str = InstrumentAPI.support(iSurgeon4, "-514991925") ? (String) iSurgeon4.surgeon$dispatch("-514991925", new Object[]{this, CodeInputView.EMPTY_TEXT}) : CodeInputView.EMPTY_TEXT;
            }
            map.put("style", str);
            Province provinceB = k.a().b();
            map.put("_state", provinceB != null ? provinceB.code : CodeInputView.EMPTY_TEXT);
            if (g.g()) {
                map.put("apiversion", "104");
            } else {
                map.put("apiversion", "103");
            }
            String strG = ya.a.f17282a.g();
            if (strG != null) {
                map.put("sversion", strG);
            } else {
                map.put("sversion", xa.e.a());
            }
            map.putAll(zd0.a.a());
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-469824613")) {
            iSurgeon5.surgeon$dispatch("-469824613", new Object[]{this});
            return;
        }
        map.put("locale", Env.findLocale());
        Province provinceB2 = k.a().b();
        map.put("_state", provinceB2 != null ? provinceB2.code : CodeInputView.EMPTY_TEXT);
        City cityA = tg0.b.c().a();
        if (cityA != null) {
            str2 = cityA.code;
        }
        map.put("_city", str2);
        map.put("_lang", sc.c.a());
        map.put("_currency", sc.a.a());
    }

    @Override // y9.b
    @NonNull
    public Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1072739718")) {
            return (Map) iSurgeon.surgeon$dispatch("1072739718", new Object[]{this});
        }
        HashMap map = new HashMap();
        N();
        HashMap map2 = this.f17262m;
        if (map2 != null) {
            map.putAll(map2);
        }
        da.d dVar = this.f17250a;
        if (dVar instanceof da.e) {
            da.e eVar = (da.e) dVar;
            eVar.g(v() ? "search.store" : "search.main");
            eVar.h(v() ? "101" : "102");
        }
        return map;
    }

    @Override // y9.b
    public final w9.b o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026133264")) {
            return (la.a) iSurgeon.surgeon$dispatch("1026133264", new Object[]{this});
        }
        return null;
    }

    @Override // y9.b
    @NonNull
    public da.d x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1846055020")) {
            return (da.d) iSurgeon.surgeon$dispatch("1846055020", new Object[]{this});
        }
        return null;
    }
}
