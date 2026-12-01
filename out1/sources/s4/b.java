package s4;

import android.text.TextUtils;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserLength;
import com.ahe.android.hybridengine.expression.eventhandler.AHEComboEventHandlerEventHandler;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f15752b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, c> f15753a = new ConcurrentHashMap<>();

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f15754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f15755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f15756c;

        public a(boolean z10, String str, d dVar) {
            this.f15754a = z10;
            this.f15755b = str;
            this.f15756c = dVar;
        }

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "177502368")) {
                return (String) iSurgeon.surgeon$dispatch("177502368", new Object[]{this});
            }
            return "EngineResult{success=" + this.f15754a + ", errorMsg='" + this.f15755b + "', result=" + this.f15756c + '}';
        }
    }

    static {
        e("parseInt", new t4.f());
        e("parseFloat", new t4.e());
        e("substring", new t4.g());
        e("slice", new t4.a());
        e("length", new AHEDataParserLength());
        t4.d dVar = new t4.d();
        d("Math", "abs", new t4.b(dVar, "abs"));
        d("Math", "ceil", new t4.b(dVar, "ceil"));
        d("Math", "exp", new t4.b(dVar, "exp"));
        d("Math", "floor", new t4.b(dVar, "floor"));
        d("Math", "max", new t4.b(dVar, "max"));
        d("Math", "min", new t4.b(dVar, "min"));
        d("Math", "round", new t4.b(dVar, "round"));
        t4.c cVar = new t4.c();
        d("JSON", "parse", new t4.b(cVar, "parse"));
        d("JSON", "stringify", new t4.b(cVar, "stringify"));
        e("comboEventHandler", new AHEComboEventHandlerEventHandler());
    }

    public static d c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "537317709") ? (d) iSurgeon.surgeon$dispatch("537317709", new Object[]{str}) : (d) f15752b.get(str);
    }

    public static void d(String str, String str2, t4.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1880356538")) {
            iSurgeon.surgeon$dispatch("-1880356538", new Object[]{str, str2, bVar});
            return;
        }
        HashMap map = f15752b;
        d dVarD = (d) map.get(str);
        if (dVarD == null) {
            dVarD = d.D(new e());
            map.put(str, dVarD);
        }
        if (!dVarD.t()) {
            throw new IllegalStateException("objectName is not a builtin obj");
        }
        dVarD.i().b(str2, d.F(bVar));
    }

    public static void e(String str, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-436850948")) {
            iSurgeon.surgeon$dispatch("-436850948", new Object[]{str, gVar});
        } else {
            f15752b.put(str, d.F(gVar));
        }
    }

    public final boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641251709")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-641251709", new Object[]{this, str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && this.f15753a.containsKey(str);
    }

    public final void b(String str, byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718353406")) {
            return;
        }
        ConcurrentHashMap<String, c> concurrentHashMap = this.f15753a;
        concurrentHashMap.remove(str);
        c cVar = new c();
        cVar.i(this);
        try {
            cVar.a(bArr);
            concurrentHashMap.put(str, cVar);
        } catch (Throwable th2) {
            th2.printStackTrace();
            th2.getMessage();
        }
    }

    public final a f(AHERuntimeContext aHERuntimeContext, p4.c cVar, String str, int i10, JSONObject jSONObject, HashMap map, com.ahe.android.hybridengine.i iVar, com.ahe.android.hybridengine.i iVar2, com.ahe.android.hybridengine.i iVar3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362524960")) {
            return (a) iSurgeon.surgeon$dispatch("1362524960", new Object[]{this, aHERuntimeContext, cVar, str, Integer.valueOf(i10), jSONObject, null, null, map, iVar, iVar2, iVar3});
        }
        c cVar2 = this.f15753a.get(str);
        if (cVar2 == null) {
            return new a(false, android.taobao.windvane.embed.a.c("template engine not exist: ", str), null);
        }
        try {
            HashMap map2 = new HashMap();
            if (jSONObject != null) {
                map2.put(AHEScrollableLayout.MSG_PROPERTY_data, d.I(jSONObject));
            }
            if (aHERuntimeContext.X() instanceof JSONObject) {
                map2.put("subdata", d.I((JSONObject) aHERuntimeContext.X()));
            }
            map2.putAll(map);
            return new a(true, null, cVar2.g(aHERuntimeContext, cVar, i10, map2, iVar, iVar2, iVar3));
        } catch (Throwable th2) {
            n4.a.b(th2);
            return new a(false, th2.getMessage(), null);
        }
    }
}
