package cr;

import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.controller.AppController;
import com.aliexpress.adc.manifest.model.ManifestModel;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ManifestModel a;

    @NotNull
    public final h b;

    @Nullable
    public final e c;

    public b(@NotNull AppController appController, @NotNull Uri uri, @NotNull ManifestModel manifestModel) {
        h hVar;
        i.f(appController, "appController");
        i.f(uri, "manifestUri");
        i.f(manifestModel, "manifestModel");
        this.a = manifestModel;
        this.c = ir.c.a().c();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1910549811")) {
            hVar = (h) iSurgeon.surgeon$dispatch("1910549811", new Object[]{this, uri, manifestModel});
        } else {
            h hVar2 = new h(ir.c.a().d().a(uri, xp.a.b(appController), manifestModel.customDataSource));
            JSONArray jSONArray = manifestModel.customDataSource;
            if (jSONArray != null && !jSONArray.isEmpty()) {
                for (Object obj : manifestModel.customDataSource) {
                    if (obj instanceof JSONObject) {
                        hVar2.a(((JSONObject) obj).getString("key"));
                    }
                }
            }
            hVar = hVar2;
        }
        this.b = hVar;
    }

    @Nullable
    public final JSONArray a(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1454802237") ? (JSONArray) iSurgeon.surgeon$dispatch("1454802237", new Object[]{this, jSONArray}) : this.b.d(jSONArray);
    }

    @NotNull
    public final h b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1243139803") ? (h) iSurgeon.surgeon$dispatch("1243139803", new Object[]{this}) : this.b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c() {
        JSONArray jSONArrayD;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1739076659")) {
            iSurgeon.surgeon$dispatch("-1739076659", new Object[]{this});
            return;
        }
        if (this.c == null) {
            com.aliexpress.adc.utils.d.f("failed to set DataPrefetch!");
            return;
        }
        com.aliexpress.adc.utils.d.f("startPrefetch");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1654137928");
        ManifestModel manifestModel = this.a;
        if (zSupport) {
            jSONArrayD = (JSONArray) iSurgeon2.surgeon$dispatch("-1654137928", new Object[]{this, manifestModel});
        } else {
            jSONArrayD = null;
            try {
                JSONArray realDataPrefetches = manifestModel.getFirstPage().getRealDataPrefetches();
                h hVar = this.b;
                jSONArrayD = realDataPrefetches != null ? hVar.d(realDataPrefetches) : null;
                if (jSONArrayD == null) {
                    JSON json = manifestModel.dataPrefetch;
                    if (json instanceof JSONArray) {
                        i.d(json, "null cannot be cast to non-null type com.alibaba.fastjson.JSONArray");
                        jSONArrayD = hVar.d((JSONArray) json);
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        if (jSONArrayD == null) {
            com.aliexpress.adc.utils.d.f("modifiedDataPrefetch = null");
            return;
        }
        e eVarC = ir.c.a().c();
        if (eVarC != null) {
            eVarC.b(jSONArrayD);
        }
    }
}
