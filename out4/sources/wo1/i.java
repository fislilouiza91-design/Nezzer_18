package wo1;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.dp.http.ResCode;
import com.taobao.message.kit.network.Cancelable;
import com.taobao.message.kit.network.JsonObjectConvert;
import com.taobao.message.kit.network.JsonObjectConvert2;
import com.taobao.message.kit.util.MessageLog;
import java.lang.reflect.Type;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class i<T> extends va0.a<Object> implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final Type a;
    public final JsonObjectConvert<T> b;

    @NonNull
    public final ec.g c;
    public boolean d;
    public final boolean e;
    public h f;
    public f g;

    public i(@NonNull String str, @NonNull String str2, @Nullable ec.g gVar) {
        this(Object.class, null, str, str2, gVar);
    }

    public static JSONArray c(com.alibaba.fastjson.JSONArray jSONArray) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1301645381")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("1301645381", new Object[]{jSONArray});
        }
        if (jSONArray == null) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.size(); i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                jSONArray2.put(d((JSONObject) obj));
            } else if (obj instanceof com.alibaba.fastjson.JSONArray) {
                jSONArray2.put(c((com.alibaba.fastjson.JSONArray) obj));
            } else {
                jSONArray2.put(obj);
            }
        }
        return jSONArray2;
    }

    public static org.json.JSONObject d(JSONObject jSONObject) throws JSONException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1784084571")) {
            return (org.json.JSONObject) iSurgeon.surgeon$dispatch("1784084571", new Object[]{jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        org.json.JSONObject jSONObject2 = new org.json.JSONObject();
        for (Map.Entry entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                jSONObject2.put((String) entry.getKey(), d((JSONObject) value));
            } else if (value instanceof com.alibaba.fastjson.JSONArray) {
                jSONObject2.put((String) entry.getKey(), c((com.alibaba.fastjson.JSONArray) value));
            } else {
                jSONObject2.put((String) entry.getKey(), value);
            }
        }
        return jSONObject2;
    }

    @Override // wo1.c
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546409629")) {
            iSurgeon.surgeon$dispatch("-546409629", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void asyncRequest(b61.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1512241644")) {
            iSurgeon.surgeon$dispatch("1512241644", new Object[]{this, bVar});
        } else {
            e();
            super/*com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene*/.asyncRequest(this.g.g(bVar));
        }
    }

    public final Cancelable b(@Nullable com.aliexpress.module.imsdk.connection.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591733414")) {
            return (Cancelable) iSurgeon.surgeon$dispatch("-1591733414", new Object[]{this, dVar});
        }
        e();
        b61.b bVarG = this.g.g(dVar);
        b bVar = new b();
        bVar.a = bVarG;
        hc.e eVarF = hc.f.d().k(this).h(bVar, true).f();
        bVar.a(eVarF);
        eVarF.u();
        return bVar;
    }

    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116701699")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-116701699", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1621918488")) {
            iSurgeon.surgeon$dispatch("1621918488", new Object[]{this});
            return;
        }
        this.f = null;
        h hVarC = h.c(this);
        this.f = hVarC;
        this.g = f.a(this, hVarC);
    }

    public final ec.g getExtraHeaders() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "963833954")) {
            return (ec.g) iSurgeon.surgeon$dispatch("963833954", new Object[]{this});
        }
        h hVar = this.f;
        return hVar == null ? this.c : hVar.b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getResponse() throws GdmRequestException {
        Object objA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1545884345")) {
            return iSurgeon.surgeon$dispatch("1545884345", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1091874538")) {
            objA = iSurgeon2.surgeon$dispatch("-1091874538", new Object[]{this});
        } else {
            f fVar = this.g;
            Type type = this.a;
            JsonObjectConvert2 jsonObjectConvert2 = this.b;
            if (fVar != null) {
                fVar.f("TypeNetScene.getResponse", jsonObjectConvert2 != null ? jsonObjectConvert2.getClass().getName() : String.valueOf(type));
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1844204630")) {
                iSurgeon3.surgeon$dispatch("1844204630", new Object[]{this});
            } else if (getDeserializerFactory() != null) {
                va0.d deserializerFactory = getDeserializerFactory();
                for (Class cls : deserializerFactory.b()) {
                    if (!ParserConfig.getGlobalInstance().containsKey(cls)) {
                        ParserConfig.getGlobalInstance().putDeserializer(cls, deserializerFactory.a());
                    }
                }
            }
            Object obj = ((com.alibaba.aliexpress.gundam.ocean.netscene.e) this).rr.b.a;
            if (obj == null || !(obj instanceof GdmOceanParam2Result)) {
                objA = null;
            } else {
                GdmOceanParam2Result gdmOceanParam2Result = (GdmOceanParam2Result) obj;
                try {
                    JSONObject jSONObject = gdmOceanParam2Result.body;
                    if (jSONObject == null) {
                        objA = null;
                    } else if (jsonObjectConvert2 instanceof JsonObjectConvert2) {
                        objA = jsonObjectConvert2.convert(jSONObject);
                    } else if (jsonObjectConvert2 != null) {
                        try {
                            objA = g.a(jsonObjectConvert2, d(jSONObject), this.f);
                        } catch (JSONException e) {
                            MessageLog.e("TypeNetScene", e.toString());
                            throw new GdmRequestException(ResCode.URL_REQUEST_SVS_ERROR, e.getMessage(), e, gdmOceanParam2Result.body.toString());
                        }
                    } else {
                        if (!(type instanceof Class)) {
                            throw new GdmRequestException(ResCode.URL_REQUEST_SVS_ERROR, "type is not class", new Exception("ype is not class"), gdmOceanParam2Result.body.toString());
                        }
                        objA = gdmOceanParam2Result.getBody((Class) type);
                    }
                } catch (Exception e2) {
                    f fVar2 = this.g;
                    if (fVar2 != null) {
                        fVar2.d(e2);
                    }
                    if (e2 instanceof GdmRequestException) {
                        throw e2;
                    }
                    throw new GdmRequestException(ResCode.URL_REQUEST_SVS_ERROR, e2.getMessage(), e2, gdmOceanParam2Result.body.toString());
                }
            }
        }
        Object objB = g.b(objA, this.f);
        f fVar3 = this.g;
        return fVar3 == 0 ? objB : fVar3.e(objB);
    }

    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "127975199") ? ((Boolean) iSurgeon.surgeon$dispatch("127975199", new Object[]{this})).booleanValue() : this.d;
    }

    public final boolean needToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1090704495") ? ((Boolean) iSurgeon.surgeon$dispatch("-1090704495", new Object[]{this})).booleanValue() : this.e;
    }

    public i(@Nullable Type type, @Nullable JsonObjectConvert jsonObjectConvert, @NonNull String str, @NonNull String str2, @Nullable ec.g gVar) {
        super(str, str, str2, "POST");
        this.d = false;
        this.e = true;
        this.a = type;
        this.b = jsonObjectConvert;
        if (gVar == null) {
            this.c = new ec.g.a().a("x-i18n-language", tg0.i.e().getAppLanguage()).c();
        } else if (TextUtils.isEmpty(gVar.a("x-i18n-language"))) {
            this.c = gVar.d().a("x-i18n-language", tg0.i.e().getAppLanguage()).c();
        } else {
            this.c = gVar;
        }
    }
}
