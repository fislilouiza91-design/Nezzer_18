package tr;

import android.content.Context;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import kotlin.Result;
import kotlin.Triple;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements f0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final k0.g a;
    public final boolean b = f.d();

    public d(@Nullable k0.g gVar) {
        this.a = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.aliexpress.app.AEApp] */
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
    public final void a(@Nullable Context context, @NotNull String str, @Nullable String str2, @Nullable Map map, @Nullable f0.a.a aVar) {
        Object obj;
        String str3;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775451600")) {
            iSurgeon.surgeon$dispatch("1775451600", new Object[]{this, context, str, str2, map, aVar});
            return;
        }
        i.f(str, "imageUrl");
        Triple<Integer, Integer, Integer> tripleB = f.b(str);
        try {
            k0.g gVar = this.a;
            Object obj2 = (gVar == null || (jSONObject = gVar.a) == null) ? null : jSONObject.get("image_host_web_url");
            obj = Result.constructor-impl(obj2 instanceof String ? (String) obj2 : null);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str4 = (String) obj;
        if (str4 == null || str4.length() == 0) {
            str3 = map != null ? (String) map.get("Referer") : null;
        } else {
            str3 = str4;
        }
        RequestParams requestParamsF0 = RequestParams.p().f().a().z0().O0(str).i0(str3).m().S0(((Number) tripleB.getFirst()).intValue()).P(((Number) tripleB.getSecond()).intValue()).f0();
        if (this.b) {
            a.a.c(str);
        }
        if (context == 0) {
            context = com.aidc.immortal.a.a;
        }
        te.g.h((Context) context).q(new c(aVar, this, str3, tripleB, str), requestParamsF0);
    }
}
