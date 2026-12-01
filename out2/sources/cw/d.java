package cw;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.page.l;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.home.kr.tab.n;
import d61.e;
import d61.f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import o40.h;
import o40.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public l a;

    public static kotlin.l a(d dVar, f.e eVar) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1895334164")) {
            return (kotlin.l) iSurgeon.surgeon$dispatch("-1895334164", new Object[]{Boolean.TRUE, dVar, eVar});
        }
        i.f(dVar, "this$0");
        JSONObject jSONObject = new JSONObject();
        com.aliexpress.android.home.base.debug.f fVar = com.aliexpress.android.home.base.debug.f.a;
        jSONObject.put("result", Boolean.valueOf(fVar.j().b()));
        jSONObject.put("info", fVar.j().toString());
        jSONObject.put("environment", fVar.i());
        jSONObject.put("language", tg0.i.e().getAppLanguage());
        jSONObject.put("mockTime", fVar.k());
        jSONObject.put("pageId", fVar.l());
        jSONObject.put("traceId", j.a.N());
        String jSONString = jSONObject.toJSONString();
        AEApp aEApp = com.aidc.immortal.a.a;
        i.e(aEApp, "getContext()");
        i.e(jSONString, "jsonString");
        String strF = dVar.f(aEApp, jSONString, "GopAutoTestEnv.json");
        try {
            String strB = h.a.b();
            com.aliexpress.android.home.base.debug.b.a.c("HomeFlowLog content before writing: " + strB);
            AEApp aEApp2 = com.aidc.immortal.a.a;
            i.e(aEApp2, "getContext()");
            dVar.f(aEApp2, strB, "homeFlowLog.txt");
        } catch (Throwable th) {
            com.aliexpress.service.utils.l.d("HomeFlowLog", th, new Object[0]);
        }
        com.aliexpress.android.home.base.debug.b bVar = com.aliexpress.android.home.base.debug.b.a;
        StringBuilder sbA = androidx.appcompat.view.a.a("GopAutoTestEnv LogPath is ", strF, ", data: ");
        sbA.append(jSONObject.toJSONString());
        bVar.c(sbA.toString());
        return kotlin.l.a;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42938659")) {
            iSurgeon.surgeon$dispatch("-42938659", new Object[]{this});
        } else {
            this.a.e();
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998189306")) {
            iSurgeon.surgeon$dispatch("998189306", new Object[]{this});
        } else {
            this.a.e();
        }
    }

    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-965225677")) {
            iSurgeon.surgeon$dispatch("-965225677", new Object[]{this, str, Boolean.TRUE});
        } else {
            if (str == null || !w.u(str, "aliexpress://home", false)) {
                return;
            }
            com.aliexpress.android.home.base.debug.f.a.r(str, new c(this));
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon, "-412353131")) {
            e.b().b(new n(this));
        } else {
            Boolean bool = Boolean.TRUE;
            iSurgeon.surgeon$dispatch("-412353131", new Object[]{this, bool, bool});
        }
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
    public final String f(AEApp aEApp, String str, String str2) throws IOException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623965642")) {
            return (String) iSurgeon.surgeon$dispatch("-1623965642", new Object[]{this, aEApp, str, str2});
        }
        File file = new File(aEApp.getExternalFilesDir(null), str2);
        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
        try {
            byte[] bytes = str.getBytes(kotlin.text.d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            kotlin.l lVar = kotlin.l.a;
            fileOutputStream.close();
            String absolutePath = file.getAbsolutePath();
            i.e(absolutePath, "file.absolutePath");
            return absolutePath;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
