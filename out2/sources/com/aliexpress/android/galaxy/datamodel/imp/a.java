package com.aliexpress.android.galaxy.datamodel.imp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.GalaxyTemplate;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.ISubmitModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements t20.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public JSONObject b;
    public JSONObject c;
    public JSONObject d;
    public JSONObject e;
    public JSONObject f;
    public JSONObject g;
    public List<IGalaxyComponent> i;
    public ArrayList j;
    public f p;

    @Nullable
    public u20.a q;
    public String h = InitSecurityBridge.BLANK_STRING;
    public final ConcurrentHashMap k = new ConcurrentHashMap();
    public final ConcurrentHashMap l = new ConcurrentHashMap();
    public final HashMap m = new HashMap();
    public final ConcurrentHashMap<String, JSONObject> n = new ConcurrentHashMap<>();
    public b a = new b(true);
    public final boolean o = true;

    public final void A(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1625226096")) {
            iSurgeon.surgeon$dispatch("-1625226096", new Object[]{this, jSONObject});
        } else {
            this.g = jSONObject;
        }
    }

    public final void B(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "413584824")) {
            iSurgeon.surgeon$dispatch("413584824", new Object[]{this, jSONObject});
        } else {
            this.d = jSONObject;
        }
    }

    public final void C(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467547151")) {
            iSurgeon.surgeon$dispatch("-1467547151", new Object[]{this, "PlaceOrder", Boolean.valueOf(z)});
        } else {
            this.q = new u20.a(z);
        }
    }

    public final void D(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189135590")) {
            iSurgeon.surgeon$dispatch("-189135590", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }

    public final void E(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583241103")) {
            iSurgeon.surgeon$dispatch("-1583241103", new Object[]{this, jSONObject});
        } else {
            this.e = jSONObject;
        }
    }

    public final void F(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954844131")) {
            iSurgeon.surgeon$dispatch("-1954844131", new Object[]{this, jSONObject});
        } else {
            this.b = jSONObject;
        }
    }

    public final void G(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-200436398")) {
            iSurgeon.surgeon$dispatch("-200436398", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void H(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846040325")) {
            iSurgeon.surgeon$dispatch("-1846040325", new Object[]{this, jSONObject});
        } else {
            this.c = jSONObject;
        }
    }

    public final void I(List<GalaxyTemplate> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "427567323")) {
            iSurgeon.surgeon$dispatch("427567323", new Object[]{this, list});
        } else {
            this.j = (ArrayList) list;
        }
    }

    @Override // t20.a
    @NonNull
    public final String a(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352521978")) {
            return (String) iSurgeon.surgeon$dispatch("-352521978", new Object[]{this, iGalaxyComponent});
        }
        b bVarK = k();
        return bVarK != null ? bVarK.a(this, iGalaxyComponent) : InitSecurityBridge.BLANK_STRING;
    }

    @Override // t20.a
    @Nullable
    public final List<GalaxyTemplate> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "52642065") ? (List) iSurgeon.surgeon$dispatch("52642065", new Object[]{this}) : this.j;
    }

    @Override // t20.a
    @Nullable
    public final List<IGalaxyComponent> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-457026657") ? (List) iSurgeon.surgeon$dispatch("-457026657", new Object[]{this}) : this.i;
    }

    @Nullable
    public final u20.a d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "111533200") ? (u20.a) iSurgeon.surgeon$dispatch("111533200", new Object[]{this}) : this.q;
    }

    @NonNull
    public final JSONObject e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-334573344") ? (JSONObject) iSurgeon.surgeon$dispatch("-334573344", new Object[]{this}) : this.f;
    }

    @NonNull
    public final ConcurrentHashMap<String, JSONObject> f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710045300") ? (ConcurrentHashMap) iSurgeon.surgeon$dispatch("-1710045300", new Object[]{this}) : this.n;
    }

    public final Map<String, GalaxyComponent> g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1344012764") ? (Map) iSurgeon.surgeon$dispatch("-1344012764", new Object[]{this}) : this.k;
    }

    public final String getBizName() {
        w20.b.a();
        return InitSecurityBridge.BLANK_STRING;
    }

    public final String getChildBizName() {
        w20.b.a();
        return InitSecurityBridge.BLANK_STRING;
    }

    @Nullable
    public final IDMComponent getComponentByName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-504704486") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-504704486", new Object[]{this, str}) : (IGalaxyComponent) this.k.get(str);
    }

    @Nullable
    public final List<IDMComponent> getComponents() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1287774767") ? (List) iSurgeon.surgeon$dispatch("1287774767", new Object[]{this}) : this.i;
    }

    @Nullable
    public final List<IDMComponent> getComponentsByRoot(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "280027358") ? (List) iSurgeon.surgeon$dispatch("280027358", new Object[]{this, str}) : this.a.b(str, this);
    }

    public final List getDynamicTemplateList() {
        w20.b.b("getGalaxyTemplateList()");
        return new ArrayList(b());
    }

    @Nullable
    public final JSONObject getGlobal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1522394869") ? (JSONObject) iSurgeon.surgeon$dispatch("-1522394869", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String getProtocolVersion() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-15556444") ? (String) iSurgeon.surgeon$dispatch("-15556444", new Object[]{this}) : this.h;
    }

    @Nullable
    public final IDMComponent getRootComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1215834252") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("-1215834252", new Object[]{this}) : this.a.c();
    }

    public final JSONObject h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1939391220") ? (JSONObject) iSurgeon.surgeon$dispatch("-1939391220", new Object[]{this}) : this.g;
    }

    public final JSONObject i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-834264604") ? (JSONObject) iSurgeon.surgeon$dispatch("-834264604", new Object[]{this}) : this.d;
    }

    public final boolean isCacheData() {
        w20.b.a();
        return false;
    }

    public final Map<String, DynamicBlock> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1935683658") ? (Map) iSurgeon.surgeon$dispatch("-1935683658", new Object[]{this}) : this.m;
    }

    public final b k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "545464356") ? (b) iSurgeon.surgeon$dispatch("545464356", new Object[]{this}) : this.a;
    }

    public final JSONObject l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197713119") ? (JSONObject) iSurgeon.surgeon$dispatch("197713119", new Object[]{this}) : this.b;
    }

    @Nullable
    public final JSONArray m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398804043")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("-1398804043", new Object[]{this});
        }
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getJSONArray("payloads");
    }

    public final Map<String, GalaxyComponent> n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2031559314") ? (Map) iSurgeon.surgeon$dispatch("-2031559314", new Object[]{this}) : this.l;
    }

    public final JSONObject o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1453327529") ? (JSONObject) iSurgeon.surgeon$dispatch("1453327529", new Object[]{this}) : this.c;
    }

    @Nullable
    public final JSONArray p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634942283")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1634942283", new Object[]{this});
        }
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.getJSONArray("triggers");
    }

    public final void q(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-791921198")) {
            iSurgeon.surgeon$dispatch("-791921198", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = this.f;
        if (jSONObject2 == null) {
            this.f = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
    }

    public final void r(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16971942")) {
            iSurgeon.surgeon$dispatch("16971942", new Object[]{this, jSONObject});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = this.g;
        if (jSONObject2 == null) {
            this.g = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
    }

    public final JSONObject s(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055258734")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("2055258734", new Object[]{this, jSONObject});
        }
        JSONObject jSONObject2 = this.d;
        if (jSONObject2 == null) {
            this.d = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
        return this.d;
    }

    public final void setBizName(String str) {
        w20.b.a();
    }

    public final void setChildBizName(String str) {
        w20.b.a();
    }

    public final void setComponents(List list) {
        w20.b.a();
    }

    public final void setSubmitModule(ISubmitModule iSubmitModule) {
        w20.b.a();
    }

    public final void t(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1773687711")) {
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 == null) {
            this.c = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
    }

    public final void u(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51800999")) {
            return;
        }
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = this.e;
        if (jSONObject2 == null) {
            this.e = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
    }

    public final void v(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011337427")) {
            return;
        }
        JSONObject jSONObject2 = this.b;
        if (jSONObject2 == null) {
            this.b = jSONObject;
        } else {
            jSONObject2.putAll(jSONObject);
        }
    }

    @NonNull
    public final ValidateResult validate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042669478")) {
            return (o20.a) iSurgeon.surgeon$dispatch("-1042669478", new Object[]{this});
        }
        if (this.p == null) {
            this.p = new f(this);
        }
        return this.p.a();
    }

    public final JSONObject w(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379660731")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-1379660731", new Object[]{this, jSONObject});
        }
        Set setKeySet = this.m.keySet();
        if (setKeySet == null || setKeySet.isEmpty()) {
            this.c = jSONObject;
            return jSONObject;
        }
        for (Map.Entry entry : jSONObject.entrySet()) {
            if (entry != null) {
                String str = (String) entry.getKey();
                if (setKeySet.contains(str)) {
                    Object value = entry.getValue();
                    Object obj = this.c.get(str);
                    if (obj == null) {
                        this.c.put(str, value);
                    }
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "356930614")) {
                        iSurgeon2.surgeon$dispatch("356930614", new Object[]{this, value, obj});
                    } else if ((value instanceof JSONArray) && (obj instanceof JSONArray)) {
                        int i = 0;
                        while (true) {
                            JSONArray jSONArray = (JSONArray) value;
                            if (i < jSONArray.size()) {
                                Object obj2 = jSONArray.get(i);
                                JSONArray jSONArray2 = (JSONArray) obj;
                                if (!jSONArray2.contains(obj2)) {
                                    jSONArray2.add(obj2);
                                }
                                i++;
                            }
                        }
                    }
                } else {
                    this.c.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        return this.c;
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716784885")) {
            iSurgeon.surgeon$dispatch("1716784885", new Object[]{this});
            return;
        }
        this.g = null;
        this.b = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.d = null;
        this.k.clear();
        this.n.clear();
        this.l.clear();
        this.m.clear();
    }

    public final void y(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "526922300")) {
            iSurgeon.surgeon$dispatch("526922300", new Object[]{this, jSONObject});
        } else {
            this.f = jSONObject;
        }
    }

    public final void z(List<IGalaxyComponent> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1176147774")) {
            iSurgeon.surgeon$dispatch("1176147774", new Object[]{this, list});
        } else {
            this.i = list;
        }
    }
}
