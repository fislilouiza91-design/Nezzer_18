package xs;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.module.push.service.subscribe.SubscribeCallback;
import com.aliexpress.service.utils.l;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements SubscribeCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AHEUniAPIUtil.c a;

    public a(AHEUniAPIUtil.c cVar) {
        this.a = cVar;
    }

    public final void onFailed(@NotNull String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1227788311")) {
            iSurgeon.surgeon$dispatch("-1227788311", new Object[]{this, str, str2});
        } else {
            i.f(str, INoCaptchaComponent.errorCode);
            b.a.a(str, str2, this.a);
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
    public final void onSuc(@NotNull String str) {
        Object obj;
        AHEUniAPIUtil.c cVar = this.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "238081409")) {
            iSurgeon.surgeon$dispatch("238081409", new Object[]{this, str});
            return;
        }
        i.f(str, "result");
        l.e("SubScribeUtil", "handleSubscribePush suc, result: ".concat(str), new Object[0]);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", str);
            cVar.b(jSONObject);
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            b.a.a(null, String.valueOf(th2), cVar);
        }
    }
}
