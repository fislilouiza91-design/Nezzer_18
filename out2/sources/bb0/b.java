package bb0;

import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.api.pojo.CurrencyDataDTO;
import com.aliexpress.common.api.pojo.CurrencyListResult;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.util.CurrencyConstants;
import com.aliexpress.module.currencyselect.SelectionCurrencyFragment;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.facebook.m;
import d61.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements CurrencyUtil.CurrencyInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final b e = new b();
    public String a;
    public final HashMap<String, ArrayList<CurrencyDataDTO>> b = new HashMap<>();
    public boolean c = true;
    public SelectionCurrencyFragment d;

    public class a implements f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1191888224")) {
                return iSurgeon.surgeon$dispatch("1191888224", new Object[]{this, bVar});
            }
            b bVar2 = b.this;
            b.a(bVar2);
            b.b(bVar2);
            b.c(bVar2);
            return null;
        }
    }

    /* JADX INFO: renamed from: bb0.b$b, reason: collision with other inner class name */
    public class C0007b implements f.a<CurrencyListResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        public C0007b(String str) {
            this.a = str;
        }

        public final Object run(f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1709256809")) {
                return (CurrencyListResult) iSurgeon.surgeon$dispatch("-1709256809", new Object[]{this, bVar});
            }
            try {
                ta0.b bVar2 = new ta0.b();
                bVar2.b(this.a);
                return bVar2.request();
            } catch (Exception e) {
                l.c("CurrencyManager", e.toString(), new Object[0]);
                return null;
            }
        }
    }

    public class c implements d61.b<CurrencyListResult> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;

        public c(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public final void a(d61.a<CurrencyListResult> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "103763941")) {
                iSurgeon.surgeon$dispatch("103763941", new Object[]{this, aVar});
            }
        }

        public final void b(d61.a<CurrencyListResult> aVar) {
            String jSONString;
            SelectionCurrencyFragment selectionCurrencyFragment;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "920436464")) {
                iSurgeon.surgeon$dispatch("920436464", new Object[]{this, aVar});
                return;
            }
            CurrencyListResult currencyListResult = (CurrencyListResult) aVar.get();
            if (currencyListResult != null) {
                try {
                    int i = ie.a.a;
                    jSONString = JSON.toJSONString(currencyListResult);
                } catch (Exception e) {
                    l.d("CurrencyManager", e, new Object[0]);
                    jSONString = null;
                }
                if (x.c(jSONString) || (currencyListResult.getPayCurrencyList() == null && currencyListResult.getPreviewCurrencyList() == null)) {
                    jb0.a.t().k(3, "CURRENCY", "currency_cache_key", InitSecurityBridge.BLANK_STRING);
                    return;
                }
                jb0.a.t().k(3, "CURRENCY", "currency_cache_key", jSONString);
                b bVar = b.this;
                bVar.w(currencyListResult);
                b.d(bVar, currencyListResult, this.a);
                if (!this.b || (selectionCurrencyFragment = bVar.d) == null) {
                    return;
                }
                selectionCurrencyFragment.K2();
            }
        }
    }

    public static void a(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1766201694")) {
            iSurgeon.surgeon$dispatch("1766201694", new Object[]{bVar});
            return;
        }
        String strN = ib0.a.c().n("currency_code_key", null);
        if (strN == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            strN = InstrumentAPI.support(iSurgeon2, "-507302740") ? (String) iSurgeon2.surgeon$dispatch("-507302740", new Object[0]) : "USD";
        }
        bVar.a = strN;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "792307669")) {
            iSurgeon3.surgeon$dispatch("792307669", new Object[]{bVar, strN});
        } else {
            ib0.a.c().A("currency_code_key", strN);
        }
    }

    public static void b(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521990488")) {
            iSurgeon.surgeon$dispatch("-1521990488", new Object[]{bVar});
            return;
        }
        String strC = jb0.a.t().c(3, "CURRENCY", "currency_cache_key");
        if (!x.c(strC)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "423681782")) {
                iSurgeon2.surgeon$dispatch("423681782", new Object[]{bVar, strC});
            } else if (!x.c(strC)) {
                try {
                    int i = ie.a.a;
                    bVar.w((CurrencyListResult) JSON.parseObject(strC, CurrencyListResult.class));
                } catch (Exception e2) {
                    l.d("CurrencyManager", e2, new Object[0]);
                }
            }
        }
        bVar.i(false);
    }

    public static void c(b bVar) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "909051827")) {
            iSurgeon.surgeon$dispatch("909051827", new Object[]{bVar});
            return;
        }
        try {
            bVar.l(zg0.a.c("ae_android_jv_config", new bb0.c(bVar)));
        } catch (Exception e2) {
            l.d("CurrencyManager", e2, new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d A[EDGE_INSN: B:58:0x012d->B:59:0x012e BREAK  A[LOOP:1: B:51:0x0116->B:78:0x0116]] */
    /* JADX WARN: Code duplicated, block: B:75:0x012d A[SYNTHETIC] */
    public static void d(b bVar, CurrencyListResult currencyListResult, String str) {
        String strOptString;
        Iterator<CurrencyDataDTO> it;
        CurrencyDataDTO next;
        boolean zBooleanValue = true;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1138880051")) {
            iSurgeon.surgeon$dispatch("1138880051", new Object[]{bVar, currencyListResult, str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "553147910") ? ((Boolean) iSurgeon2.surgeon$dispatch("553147910", new Object[]{bVar})).booleanValue() : bb0.a.d())) {
            bVar.f();
            o("skip save: switch disabled; pending cleared");
            return;
        }
        String str2 = currencyListResult.recommendCurrency;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "519991833")) {
            strOptString = (String) iSurgeon3.surgeon$dispatch("519991833", new Object[]{bVar, str2});
        } else if (TextUtils.isEmpty(str2)) {
            strOptString = null;
        } else {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                if (jSONArray.length() > 0) {
                    strOptString = jSONArray.optString(0, null);
                } else {
                    strOptString = null;
                }
            } catch (Exception e2) {
                l.c("CurrencyManager", "parse recommendCurrency failed: " + e2.toString(), new Object[0]);
            }
        }
        if (TextUtils.isEmpty(strOptString) || CurrencyConstants.getCurrencyConstantsByValue(strOptString) == null) {
            StringBuilder sbA = androidx.appcompat.view.a.a("skip save: invalid recommend=", strOptString, ", raw=");
            sbA.append(currencyListResult.recommendCurrency);
            o(sbA.toString());
            return;
        }
        String appCurrencyCode = bVar.getAppCurrencyCode();
        if (strOptString.equalsIgnoreCase(appCurrencyCode)) {
            o("skip save: recommend equals current=" + appCurrencyCode);
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon4, "2004677359")) {
            if (!TextUtils.isEmpty(appCurrencyCode)) {
                if (currencyListResult.getPayCurrencyList() == null) {
                    if (currencyListResult.getPreviewCurrencyList() != null) {
                        zBooleanValue = false;
                        break;
                    }
                    it = currencyListResult.getPreviewCurrencyList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            zBooleanValue = false;
                            break;
                        } else {
                            next = it.next();
                            if (next == null) {
                            }
                        }
                    }
                } else {
                    Iterator<CurrencyDataDTO> it2 = currencyListResult.getPayCurrencyList().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            if (currencyListResult.getPreviewCurrencyList() != null) {
                                zBooleanValue = false;
                                break;
                            }
                            it = currencyListResult.getPreviewCurrencyList().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    zBooleanValue = false;
                                    break;
                                }
                                next = it.next();
                                if (next == null && appCurrencyCode.equalsIgnoreCase(next.currencyCode)) {
                                    break;
                                }
                            }
                        } else {
                            CurrencyDataDTO next2 = it2.next();
                            if (next2 == null || !appCurrencyCode.equalsIgnoreCase(next2.currencyCode)) {
                            }
                        }
                    }
                }
            } else {
                zBooleanValue = false;
                break;
            }
        } else {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("2004677359", new Object[]{bVar, appCurrencyCode, currencyListResult})).booleanValue();
        }
        if (zBooleanValue) {
            o("skip save: current currency " + appCurrencyCode + " is already valid for country " + str + ", respect user choice");
            return;
        }
        String strG = e.q().g();
        if (!str.equalsIgnoreCase(strG)) {
            l.e("CurrencyManager", m.c("drop recommend currency because shipTo changed: ", str, " -> ", strG), new Object[0]);
            o("drop save: shipTo changed " + str + " -> " + strG);
            return;
        }
        ib0.a aVarC = ib0.a.c();
        aVarC.A("pending_recommend_currency", strOptString);
        aVarC.A("pending_recommend_country", str);
        l.e("CurrencyManager", b.b.a(strOptString, ", country: ", str, new StringBuilder("save recommend currency for next cold start: ")), new Object[0]);
        o("save pending=" + strOptString + ", country=" + str + ", current=" + appCurrencyCode);
    }

    public static b j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-220959698") ? (b) iSurgeon.surgeon$dispatch("-220959698", new Object[0]) : e;
    }

    public static void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593960574")) {
            iSurgeon.surgeon$dispatch("593960574", new Object[]{str});
        }
    }

    public final synchronized void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1221284354")) {
            iSurgeon.surgeon$dispatch("1221284354", new Object[]{this});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "553147910") ? ((Boolean) iSurgeon2.surgeon$dispatch("553147910", new Object[]{this})).booleanValue() : bb0.a.d())) {
                o("cold start skipped because switch is disabled; clear pending");
                f();
                return;
            }
            String strK = k();
            if (strK != null) {
                o("cold start apply pending=".concat(strK));
                s(strK);
            } else {
                o("cold start has no applicable pending currency");
            }
        } catch (Exception e2) {
            l.c("CurrencyManager", "apply pending recommend currency failed: " + e2.toString(), new Object[0]);
            o("cold start apply failed=" + e2);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920759594")) {
            iSurgeon.surgeon$dispatch("920759594", new Object[]{this});
            return;
        }
        ib0.a aVarC = ib0.a.c();
        aVarC.B("pending_recommend_currency");
        aVarC.B("pending_recommend_country");
    }

    public final boolean g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-256249900")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-256249900", new Object[]{this, str})).booleanValue();
        }
        ib0.a.c().a(str, true);
        return false;
    }

    @Override // com.aliexpress.common.apibase.util.CurrencyUtil.CurrencyInterface
    public final String getAppCurrencyCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997691788")) {
            return (String) iSurgeon.surgeon$dispatch("997691788", new Object[]{this});
        }
        if (this.c && "RU".equalsIgnoreCase(e.q().g())) {
            return "RUB";
        }
        String str = this.a;
        if (str != null) {
            return str;
        }
        String strN = ib0.a.c().n("currency_code_key", null);
        if (strN == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            strN = InstrumentAPI.support(iSurgeon2, "-507302740") ? (String) iSurgeon2.surgeon$dispatch("-507302740", new Object[0]) : "USD";
        }
        this.a = strN;
        return strN;
    }

    public final HashMap<String, ArrayList<CurrencyDataDTO>> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "713430681") ? (HashMap) iSurgeon.surgeon$dispatch("713430681", new Object[]{this}) : this.b;
    }

    public final void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1523206119")) {
            iSurgeon.surgeon$dispatch("-1523206119", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        l.e("CurrencyManager", "currency debug, get currency list from server", new Object[0]);
        d61.e.b().a(new C0007b(LanguageUtil.getAppLanguage()), new c(e.q().g(), z), true);
    }

    public final String k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246089795")) {
            return (String) iSurgeon.surgeon$dispatch("-1246089795", new Object[]{this});
        }
        ib0.a aVarC = ib0.a.c();
        String strN = aVarC.n("pending_recommend_currency", null);
        String strN2 = aVarC.n("pending_recommend_country", null);
        String strG = e.q().g();
        if (TextUtils.isEmpty(strN) || TextUtils.isEmpty(strN2)) {
            o("pending missing currency or country");
            f();
            return null;
        }
        if (!strN2.equalsIgnoreCase(strG) || CurrencyConstants.getCurrencyConstantsByValue(strN) == null) {
            l.e("CurrencyManager", m.c("drop stale recommend currency: ", strN, ", country: ", strN2), new Object[0]);
            o("drop pending=" + strN + ", pendingCountry=" + strN2 + ", currentCountry=" + strG);
            f();
            return null;
        }
        f();
        l.e("CurrencyManager", "apply pending recommend currency: " + strN + ", country: " + strG, new Object[0]);
        o("consume pending=" + strN + ", country=" + strG);
        return strN;
    }

    public final void l(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651671563")) {
            iSurgeon.surgeon$dispatch("-651671563", new Object[]{this, map});
            return;
        }
        if (map == null || !map.containsKey("onlyRubForRu")) {
            return;
        }
        String str = map.get("onlyRubForRu");
        if (TextUtils.isEmpty(str)) {
            this.c = true;
        } else {
            this.c = Boolean.parseBoolean(str);
        }
        l.a("CurrencyManager", "onlyRubForRu: " + this.c, new Object[0]);
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2121967949")) {
            iSurgeon.surgeon$dispatch("2121967949", new Object[]{this});
        } else {
            d61.e.b().b(new a());
        }
    }

    public final boolean n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1543399864") ? ((Boolean) iSurgeon.surgeon$dispatch("-1543399864", new Object[]{this})).booleanValue() : ib0.a.c().a("currency_set_by_user_key", false);
    }

    public final void p(SelectionCurrencyFragment selectionCurrencyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298762346")) {
            iSurgeon.surgeon$dispatch("-298762346", new Object[]{this, selectionCurrencyFragment});
        } else {
            this.d = selectionCurrencyFragment;
        }
    }

    public final void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42659673")) {
            iSurgeon.surgeon$dispatch("-42659673", new Object[]{this});
        } else {
            ib0.a.c().u("currency_set_by_user_key", false);
        }
    }

    public final void r(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412930390")) {
            iSurgeon.surgeon$dispatch("-412930390", new Object[]{this, str, Boolean.FALSE});
        } else {
            ib0.a.c().u(str, false);
        }
    }

    public final synchronized void s(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1145487722")) {
            iSurgeon.surgeon$dispatch("1145487722", new Object[]{this, str});
            return;
        }
        boolean z = str != null ? !str.equalsIgnoreCase(this.a) : false;
        this.a = str;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "792307669")) {
            iSurgeon2.surgeon$dispatch("792307669", new Object[]{this, str});
        } else {
            ib0.a.c().A("currency_code_key", str);
        }
        f();
        if (z) {
            l2.a.b(com.aidc.immortal.a.a).d(new Intent("currency_changed_broadcast_event"));
        }
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626865850")) {
            iSurgeon.surgeon$dispatch("1626865850", new Object[]{this});
        } else {
            ib0.a.c().u("currency_set_by_user_key", true);
        }
    }

    public final void u(SelectionCurrencyFragment selectionCurrencyFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976170173")) {
            iSurgeon.surgeon$dispatch("976170173", new Object[]{this, selectionCurrencyFragment});
        } else {
            this.d = null;
        }
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1416102140")) {
            iSurgeon.surgeon$dispatch("1416102140", new Object[]{this, Boolean.TRUE});
        } else {
            i(true);
        }
    }

    public final synchronized void w(CurrencyListResult currencyListResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-741086359")) {
            iSurgeon.surgeon$dispatch("-741086359", new Object[]{this, currencyListResult});
            return;
        }
        ArrayList<CurrencyDataDTO> arrayList = new ArrayList<>();
        ArrayList<CurrencyDataDTO> arrayList2 = new ArrayList<>();
        if (currencyListResult != null) {
            try {
                if (currencyListResult.getPayCurrencyList() != null) {
                    arrayList.addAll(currencyListResult.getPayCurrencyList());
                }
                if (currencyListResult.getPreviewCurrencyList() != null) {
                    arrayList2.addAll(currencyListResult.getPreviewCurrencyList());
                }
            } catch (Exception e2) {
                l.d("CurrencyManager", e2, new Object[0]);
            }
            this.b.clear();
            this.b.put("payable_currency_type", arrayList);
            this.b.put("preview_currency_type", arrayList2);
        }
    }
}
