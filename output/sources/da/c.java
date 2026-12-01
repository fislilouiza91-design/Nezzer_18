package da;

import ca.h;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class c extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public c() {
        ba.a aVar = new ba.a();
        aVar.f5710a = null;
        this.f51129a = aVar;
        aVar.b(new ca.e());
    }

    @Override // da.b
    public final h c(Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-517442392")) {
            return (h) iSurgeon.surgeon$dispatch("-517442392", new Object[]{this, map});
        }
        h hVar = new h();
        hVar.f5711a = e(map);
        HashMap map2 = new HashMap();
        hVar.f5712b = map2;
        map2.putAll(map);
        h.b bVar = new h.b();
        hVar.f5713c = bVar;
        bVar.f6583a = true;
        return hVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // da.b
    public final JSONObject d(ba.d dVar, ba.b bVar, ia.b bVar2) {
        String errorMsg;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2069449226")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2069449226", new Object[]{this, dVar, bVar, bVar2});
        }
        try {
            System.currentTimeMillis();
            jSONObject = bVar.b(ba.d.c(dVar));
            System.currentTimeMillis();
        } catch (ResultException e12) {
            JSONObject jSONObject2 = new JSONObject();
            if (e12.getError() != null) {
                errorMsg = e12.getError().getErrorMsg();
                if (e12.getError().isNetError()) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("netMsg", (Object) e12);
                    jSONObject3.put("netCode", (Object) Integer.valueOf(e12.getError().getErrorCode()));
                    jSONObject3.put("netMtopCode", (Object) e12.getError().getMtopCode());
                    jSONObject2.put("extraError", (Object) jSONObject3);
                } else if (!e12.getError().getExtraError().isEmpty()) {
                    jSONObject2.put("extraError", (Object) e12.getError().getExtraError());
                }
            } else {
                errorMsg = "unknown";
            }
            jSONObject2.put("requestErrorMsg", (Object) errorMsg);
            jSONObject = jSONObject2;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        f(dVar, jSONObject);
        return jSONObject;
    }

    public abstract h.a e(Map<String, String> map);

    public void f(ba.d dVar, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "17456564")) {
            iSurgeon.surgeon$dispatch("17456564", new Object[]{this, dVar, jSONObject});
        }
    }
}
