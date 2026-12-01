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
    public final String a = a.class.getSimpleName();
    public JSONObject b = null;
    public JSONArray c = null;
    public String d = null;
    public final List<String> e = Arrays.asList("https://g.alicdn.com/appworks/", "https://dev.g.alicdn.com/appworks/", "https://g.alicdn.com/??appworks/", "https://dev.g.alicdn.com/??appworks/");
    public String f = null;
    public boolean g = false;

    /* JADX INFO: renamed from: lq.a$a, reason: collision with other inner class name */
    public class RunnableC0160a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0160a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1878808890")) {
                iSurgeon.surgeon$dispatch("1878808890", new Object[]{this});
                return;
            }
            a aVar = a.this;
            aVar.f = aVar.h("PHADevToolsJS");
            aVar.k(aVar.f != null);
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: lq.a$b$a, reason: collision with other inner class name */
        public class C0161a implements com.aliexpress.adc.bridge.handlers.b.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0161a() {
            }

            @Override // com.aliexpress.adc.bridge.handlers.b.a
            public final void a(ADCErrorType aDCErrorType, @NonNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-756211774")) {
                    iSurgeon.surgeon$dispatch("-756211774", new Object[]{this, aDCErrorType, str});
                    return;
                }
                com.aliexpress.adc.utils.d.i(a.this.a, "AppDevTools Logger connection failed: " + str);
            }

            @Override // com.aliexpress.adc.bridge.handlers.b.a
            public final void onSuccess(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "192059585")) {
                    iSurgeon.surgeon$dispatch("192059585", new Object[]{this, jSONObject});
                    return;
                }
                b bVar = b.this;
                com.aliexpress.adc.utils.d.i(a.this.a, "AppDevTools Logger connection Success ");
                a.a(a.this);
            }
        }

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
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
                bVarF.a(this.a, this.b, new C0161a());
            } else {
                a.a(a.this);
            }
        }
    }

    public class c implements Callable<Boolean> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ File a;
        public final /* synthetic */ File b;

        public c(File file, File file2) {
            this.a = file;
            this.b = file2;
        }

        @Override // java.util.concurrent.Callable
        public final Boolean call() throws Exception {
            boolean z = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-867131742")) {
                return (Boolean) iSurgeon.surgeon$dispatch("-867131742", new Object[]{this});
            }
            lq.b bVarF = ir.c.a().f();
            if (bVarF != null) {
                bVarF.closeConnection();
            }
            if (this.a.delete() && this.b.delete()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public class d implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ boolean a;
        public final /* synthetic */ JSONObject b;

        public d(boolean z, JSONObject jSONObject) {
            this.a = z;
            this.b = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "751412797")) {
                iSurgeon.surgeon$dispatch("751412797", new Object[]{this});
                return;
            }
            boolean z = this.a;
            a aVar = a.this;
            if (z) {
                String strDecode = Uri.decode(this.b.getString("injectScriptUrl"));
                String strA = aVar.g(strDecode) ? h.a(strDecode) : null;
                if (strA != null) {
                    aVar.f = strA;
                    aVar.l(strA, "PHADevToolsJS");
                }
            }
            aVar.l(aVar.b.toJSONString(), "PHADevToolsConfig");
        }
    }

    public a() {
        iq.c.c(new RunnableC0160a());
    }

    public static void a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "183238955")) {
            iSurgeon.surgeon$dispatch("183238955", new Object[]{aVar});
            return;
        }
        String strA = aVar.g(aVar.d) ? h.a(aVar.d) : null;
        aVar.f = strA;
        if (strA == null) {
            com.aliexpress.adc.utils.d.i(aVar.a, "BackEndJs download failed or forbidden js url!");
            return;
        }
        aVar.k(true);
        aVar.l(aVar.b.toJSONString(), "PHADevToolsConfig");
        aVar.l(aVar.f, "PHADevToolsJS");
    }

    public final Future<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018450550")) {
            return (Future) iSurgeon.surgeon$dispatch("1018450550", new Object[]{this});
        }
        k(false);
        this.b = null;
        this.f = null;
        this.c = null;
        File filesDir = ir.c.b().getFilesDir();
        return iq.c.b(new c(new File(filesDir, "PHADevToolsConfig"), new File(filesDir, "PHADevToolsJS")));
    }

    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169515477") ? (String) iSurgeon.surgeon$dispatch("1169515477", new Object[]{this}) : this.f;
    }

    public final JSONObject d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-812460992")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-812460992", new Object[]{this});
        }
        JSONObject jSONObject = this.b;
        if (jSONObject == null || jSONObject.isEmpty()) {
            this.b = i.s(h("PHADevToolsConfig"));
        }
        return this.b;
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
            if (d() != null && this.c == null) {
                this.c = d().getJSONArray("proxySettings");
            }
            jSONArray = this.c;
        }
        if (jSONArray == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < this.c.size(); i++) {
            JSONObject jSONObject = this.c.getJSONObject(i);
            String string = jSONObject.getString("from");
            if (string != null) {
                map.put(string, jSONObject.getJSONArray("to"));
            }
        }
        return map;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2020665635") ? ((Boolean) iSurgeon.surgeon$dispatch("2020665635", new Object[]{this})).booleanValue() : this.g;
    }

    public final boolean g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708633172")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1708633172", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            Iterator<String> it = this.e.iterator();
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
        String str2 = this.a;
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
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    com.aliexpress.adc.utils.d.i(str2, "devtools file read error: " + e.getMessage());
                    Exists.close();
                }
            } catch (Throwable th3) {
                Exists.close();
                str.toString();
                throw th3;
            }
        } catch (IOException | SecurityException e2) {
            com.aliexpress.adc.utils.d.i(str2, e2.getMessage());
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
        this.b = jSONObject;
        this.d = jSONObject.getString("injectScriptUrl");
        iq.c.c(new b(string2, string));
    }

    public final boolean j(JSONObject jSONObject) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050127392")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1050127392", new Object[]{this, jSONObject})).booleanValue();
        }
        if (jSONObject.isEmpty()) {
            return false;
        }
        for (String str : jSONObject.keySet()) {
            String string = jSONObject.getString(str);
            if ("injectScriptUrl".equals(str) && !TextUtils.isEmpty(string) && !Uri.decode(string).equals(this.d)) {
                z = true;
            }
        }
        this.b = jSONObject;
        iq.c.c(new d(z, jSONObject));
        return true;
    }

    public final void k(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1510419097")) {
            iSurgeon.surgeon$dispatch("-1510419097", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.g = z;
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
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
