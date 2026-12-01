package lq;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.error.ADCErrorType;
import com.aliexpress.adc.utils.i;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import or.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61322a = a.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public JSONObject f61323b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONArray f61324c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f61325d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<String> f61326e = Arrays.asList("https://g.alicdn.com/appworks/", "https://dev.g.alicdn.com/appworks/", "https://g.alicdn.com/??appworks/", "https://dev.g.alicdn.com/??appworks/");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f61327f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f61328g = false;

    /* JADX INFO: renamed from: lq.a$a, reason: collision with other inner class name */
    public class RunnableC0749a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0749a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1878808890")) {
                iSurgeon.surgeon$dispatch("1878808890", new Object[]{this});
                return;
            }
            a aVar = a.this;
            aVar.f61327f = aVar.h("PHADevToolsJS");
            aVar.k(aVar.f61327f != null);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f61331b;

        /* JADX INFO: renamed from: lq.a$b$a, reason: collision with other inner class name */
        public class C0750a implements com.aliexpress.adc.bridge.handlers.b.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0750a() {
            }

            @Override // com.aliexpress.adc.bridge.handlers.b.a
            public final void a(ADCErrorType aDCErrorType, @NonNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-756211774")) {
                    iSurgeon.surgeon$dispatch("-756211774", new Object[]{this, aDCErrorType, str});
                    return;
                }
                com.aliexpress.adc.utils.d.i(a.this.f61322a, "AppDevTools Logger connection failed: " + str);
            }

            @Override // com.aliexpress.adc.bridge.handlers.b.a
            public final void onSuccess(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "192059585")) {
                    iSurgeon.surgeon$dispatch("192059585", new Object[]{this, jSONObject});
                    return;
                }
                b bVar = b.this;
                com.aliexpress.adc.utils.d.i(a.this.f61322a, "AppDevTools Logger connection Success ");
                a.a(a.this);
            }
        }

        public b(String str, String str2) {
            this.f61330a = str;
            this.f61331b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71354427")) {
                iSurgeon.surgeon$dispatch("71354427", new Object[]{this});
                return;
            }
            lq.b bVarF = ir.c.a().f();
            if (bVarF != null) {
                bVarF.a(this.f61330a, this.f61331b, new C0750a());
            } else {
                a.a(a.this);
            }
        }
    }

    public class c implements Callable<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ File f61334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ File f61335b;

        public c(File file, File file2) {
            this.f61334a = file;
            this.f61335b = file2;
        }

        @Override // java.util.concurrent.Callable
        public final Boolean call() throws Exception {
            boolean z12 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-867131742")) {
                return (Boolean) iSurgeon.surgeon$dispatch("-867131742", new Object[]{this});
            }
            lq.b bVarF = ir.c.a().f();
            if (bVarF != null) {
                bVarF.closeConnection();
            }
            if (this.f61334a.delete() && this.f61335b.delete()) {
                z12 = true;
            }
            return Boolean.valueOf(z12);
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f61336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ JSONObject f61337b;

        public d(boolean z12, JSONObject jSONObject) {
            this.f61336a = z12;
            this.f61337b = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "751412797")) {
                iSurgeon.surgeon$dispatch("751412797", new Object[]{this});
                return;
            }
            boolean z12 = this.f61336a;
            a aVar = a.this;
            if (z12) {
                String strDecode = Uri.decode(this.f61337b.getString("injectScriptUrl"));
                String strA = aVar.g(strDecode) ? h.a(strDecode) : null;
                if (strA != null) {
                    aVar.f61327f = strA;
                    aVar.l(strA, "PHADevToolsJS");
                }
            }
            aVar.l(aVar.f61323b.toJSONString(), "PHADevToolsConfig");
        }
    }

    public a() {
        iq.c.c(new RunnableC0749a());
    }

    public static void a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183238955")) {
            iSurgeon.surgeon$dispatch("183238955", new Object[]{aVar});
            return;
        }
        String strA = aVar.g(aVar.f61325d) ? h.a(aVar.f61325d) : null;
        aVar.f61327f = strA;
        if (strA == null) {
            com.aliexpress.adc.utils.d.i(aVar.f61322a, "BackEndJs download failed or forbidden js url!");
            return;
        }
        aVar.k(true);
        aVar.l(aVar.f61323b.toJSONString(), "PHADevToolsConfig");
        aVar.l(aVar.f61327f, "PHADevToolsJS");
    }

    public final Future<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018450550")) {
            return (Future) iSurgeon.surgeon$dispatch("1018450550", new Object[]{this});
        }
        k(false);
        this.f61323b = null;
        this.f61327f = null;
        this.f61324c = null;
        File filesDir = ir.c.b().getFilesDir();
        return iq.c.b(new c(new File(filesDir, "PHADevToolsConfig"), new File(filesDir, "PHADevToolsJS")));
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169515477") ? (String) iSurgeon.surgeon$dispatch("1169515477", new Object[]{this}) : this.f61327f;
    }

    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812460992")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-812460992", new Object[]{this});
        }
        JSONObject jSONObject = this.f61323b;
        if (jSONObject == null || jSONObject.isEmpty()) {
            this.f61323b = i.s(h("PHADevToolsConfig"));
        }
        return this.f61323b;
    }

    public final Map<String, JSONArray> e() {
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1377882935")) {
            return (Map) iSurgeon.surgeon$dispatch("-1377882935", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "659147678")) {
            jSONArray = (JSONArray) iSurgeon2.surgeon$dispatch("659147678", new Object[]{this});
        } else {
            if (d() != null && this.f61324c == null) {
                this.f61324c = d().getJSONArray("proxySettings");
            }
            jSONArray = this.f61324c;
        }
        if (jSONArray == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i12 = 0; i12 < this.f61324c.size(); i12++) {
            JSONObject jSONObject = this.f61324c.getJSONObject(i12);
            String string = jSONObject.getString("from");
            if (string != null) {
                map.put(string, jSONObject.getJSONArray("to"));
            }
        }
        return map;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020665635") ? ((Boolean) iSurgeon.surgeon$dispatch("2020665635", new Object[]{this})).booleanValue() : this.f61328g;
    }

    public final boolean g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708633172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1708633172", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            Iterator<String> it = this.f61326e.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.StringBuilder] */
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
    public final String h(String str) {
        String str2 = this.f61322a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898921818")) {
            return (String) iSurgeon.surgeon$dispatch("-1898921818", new Object[]{this, str});
        }
        try {
            ?? Exists = new File(ir.c.b().getFilesDir(), str).exists();
            if (Exists == 0) {
                return null;
            }
            try {
                Exists = new InputStreamReader(ir.c.b().openFileInput(str), StandardCharsets.UTF_8);
                str = new StringBuilder();
                try {
                    BufferedReader bufferedReader = new BufferedReader(Exists);
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            str.append(line);
                            str.append('\n');
                        }
                        bufferedReader.close();
                        Exists.close();
                        return str.toString();
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (IOException e12) {
                    com.aliexpress.adc.utils.d.i(str2, "devtools file read error: " + e12.getMessage());
                    Exists.close();
                }
            } catch (Throwable th4) {
                Exists.close();
                str.toString();
                throw th4;
            }
        } catch (IOException | SecurityException e13) {
            com.aliexpress.adc.utils.d.i(str2, e13.getMessage());
            return null;
        }
    }

    public final void i(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "727943112")) {
            iSurgeon.surgeon$dispatch("727943112", new Object[]{this, jSONObject});
            return;
        }
        String string = jSONObject.getString("debugId");
        String string2 = jSONObject.getString("appWsUrl");
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return;
        }
        this.f61323b = jSONObject;
        this.f61325d = jSONObject.getString("injectScriptUrl");
        iq.c.c(new b(string2, string));
    }

    public final boolean j(JSONObject jSONObject) {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050127392")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1050127392", new Object[]{this, jSONObject})).booleanValue();
        }
        if (jSONObject.isEmpty()) {
            return false;
        }
        for (String str : jSONObject.keySet()) {
            String string = jSONObject.getString(str);
            if ("injectScriptUrl".equals(str) && !TextUtils.isEmpty(string) && !Uri.decode(string).equals(this.f61325d)) {
                z12 = true;
            }
        }
        this.f61323b = jSONObject;
        iq.c.c(new d(z12, jSONObject));
        return true;
    }

    public final void k(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510419097")) {
            iSurgeon.surgeon$dispatch("-1510419097", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f61328g = z12;
        }
    }

    public final void l(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-952491035")) {
            iSurgeon.surgeon$dispatch("-952491035", new Object[]{this, str, str2});
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = ir.c.b().openFileOutput(str2, 0);
            try {
                fileOutputStreamOpenFileOutput.write(str.getBytes(StandardCharsets.UTF_8));
                fileOutputStreamOpenFileOutput.close();
            } catch (Throwable th2) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }
}
