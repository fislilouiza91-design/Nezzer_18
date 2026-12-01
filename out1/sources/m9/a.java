package m9;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import ia.d;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import ka.c;
import lb0.b;
import q0.q;
import tg0.e;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends ia.a<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f14689r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f14690s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public HashMap f14691t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public HashMap f14692u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public FixedSizeBlockingDeque<b> f14693v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public FixedSizeBlockingDeque<ja.a> f14694w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<String, String> f14695x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f14696y;

    @Override // ia.a
    public final void M(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038247957")) {
            iSurgeon.surgeon$dispatch("1038247957", new Object[]{this, map});
            return;
        }
        super.M(map);
        map.putAll(zd0.a.a());
        map.put("appId", z9.a.a());
        HashMap map2 = this.f14692u;
        if (map2 != null) {
            map.putAll(map2);
        }
    }

    @Override // ia.a
    public final void N(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1823307878")) {
            iSurgeon.surgeon$dispatch("1823307878", new Object[]{this, map});
            return;
        }
        super.N(map);
        map.putAll(zd0.a.a());
        if (j61.a.b().k()) {
            try {
                map.put("userId", String.valueOf(j61.a.b().c().memberSeq));
            } catch (SkyNeedLoginException e10) {
                e10.printStackTrace();
            }
        }
        map.put("_city", c.d());
        Province provinceB = k.a().b();
        map.put("_state", provinceB != null ? provinceB.code : CodeInputView.EMPTY_TEXT);
        map.put("shipToCountry", e.q().g());
        map.put("locale", Env.findLocale());
        map.put("currency", sc.a.a());
        map.put("visitorId", ne.a.c(com.aidc.immortal.a.f6247a));
        String str = this.f14689r;
        map.put("scenario", str);
        map.put("supportNJ", "true");
        map.put("hyperspaceBucketId", c.f());
        Map<String, String> mapB = c.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1735922920")) {
            iSurgeon2.surgeon$dispatch("1735922920", new Object[]{this, mapB});
        } else {
            try {
                if (this.f14694w != null && this.f14693v != null) {
                    String strT = T();
                    if (strT != null) {
                        mapB.put("prePageClickProducts", strT);
                    }
                    String strU = U();
                    if (strU != null) {
                        mapB.put("prePageExposureProducts", strU);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        map.put("extraConfig", bu.a.b(mapB));
        c cVar = c.f14400a;
        if (cVar.a(str)) {
            map.put("pageSize", String.valueOf(cVar.g()));
        } else {
            map.put("pageSize", q.NOT_INSTALL_FAILED);
        }
        map.put("cardCount", (o() != null ? o().getCellsAllData().size() : 0) + CodeInputView.EMPTY_TEXT);
        HashMap map2 = this.f14691t;
        if (map2 != null) {
            map.putAll(map2);
        }
        Map<String, String> map3 = this.f14695x;
        if (map3 != null) {
            map.putAll(map3);
        }
        map.put("edgeCache", "true");
        String str2 = this.f14690s;
        if (str2 != null) {
            map.put("unExposureProducts", str2);
        }
    }

    @Override // ia.a
    public final void O(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77213040")) {
            iSurgeon.surgeon$dispatch("77213040", new Object[]{this, map});
        } else {
            map.put("page", String.valueOf(this.f14696y + 1));
            map.put("pageSize", String.valueOf(r()));
        }
    }

    public final void Q(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681165558")) {
            iSurgeon.surgeon$dispatch("1681165558", new Object[]{this, str, str2});
            return;
        }
        if (this.f14692u == null) {
            this.f14692u = new HashMap();
        }
        this.f14692u.put(str, str2);
    }

    public final void R(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "964306650")) {
            iSurgeon.surgeon$dispatch("964306650", new Object[]{this, str, str2});
            return;
        }
        if (this.f14691t == null) {
            this.f14691t = new HashMap();
        }
        this.f14691t.put(str, str2);
    }

    @Override // y9.b
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final d o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-571594495")) {
            return (d) iSurgeon.surgeon$dispatch("-571594495", new Object[]{this});
        }
        return null;
    }

    public final String T() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1120888728")) {
            return (String) iSurgeon.surgeon$dispatch("1120888728", new Object[]{this});
        }
        try {
            FixedSizeBlockingDeque<b> fixedSizeBlockingDeque = this.f14693v;
            if (fixedSizeBlockingDeque != null && !fixedSizeBlockingDeque.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque((Collection) this.f14693v);
                while (true) {
                    b bVar = (b) linkedBlockingDeque.pollFirst();
                    if (bVar == null) {
                        return sb2.toString();
                    }
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(bVar.a);
                    sb2.append(",");
                    sb2.append(bVar.b);
                    sb2.append(",");
                    sb2.append(bVar.c);
                    z10 = false;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String U() {
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1894035672")) {
            return (String) iSurgeon.surgeon$dispatch("1894035672", new Object[]{this});
        }
        try {
            FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque = this.f14694w;
            if (fixedSizeBlockingDeque != null && !fixedSizeBlockingDeque.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque((Collection) this.f14694w);
                while (true) {
                    ja.a aVar = (ja.a) linkedBlockingDeque.pollFirst();
                    if (aVar == null) {
                        return sb2.toString();
                    }
                    if (!z10) {
                        sb2.append(";");
                    }
                    sb2.append(aVar.c());
                    sb2.append(",");
                    sb2.append(aVar.a());
                    sb2.append(",");
                    sb2.append(aVar.b());
                    z10 = false;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void V(Map<String, String> map, int i10, FixedSizeBlockingDeque<b> fixedSizeBlockingDeque, FixedSizeBlockingDeque<ja.a> fixedSizeBlockingDeque2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1681569254")) {
            iSurgeon.surgeon$dispatch("1681569254", new Object[]{this, map, Integer.valueOf(i10), fixedSizeBlockingDeque, fixedSizeBlockingDeque2, str});
            return;
        }
        this.f14695x = map;
        this.f14696y = i10;
        this.f14693v = fixedSizeBlockingDeque;
        this.f14694w = fixedSizeBlockingDeque2;
        this.f14690s = null;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f14690s = str;
    }

    @Override // y9.b
    @NonNull
    public final da.d x() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793574298") ? (ia.e) iSurgeon.surgeon$dispatch("-1793574298", new Object[]{this}) : new ia.e();
    }
}
