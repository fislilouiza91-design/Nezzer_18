package f20;

import android.content.Context;
import android.content.ContextWrapper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final HashMap<Context, c> a = new HashMap<>();

    public static c a(ContextWrapper contextWrapper) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310256788")) {
            return (c) iSurgeon.surgeon$dispatch("310256788", new Object[]{contextWrapper});
        }
        HashMap<Context, c> map = a;
        synchronized (map) {
            cVar = map.get(contextWrapper);
        }
        return cVar == null ? new c(contextWrapper) : cVar;
    }

    public static c b(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2111441889") ? (c) iSurgeon.surgeon$dispatch("2111441889", new Object[]{aEApp}) : c(aEApp, new b());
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
    public static c c(AEApp aEApp, b bVar) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014675987")) {
            return (c) iSurgeon.surgeon$dispatch("-2014675987", new Object[]{aEApp, bVar});
        }
        HashMap<Context, c> map = a;
        synchronized (map) {
            try {
                if (map.containsKey(aEApp)) {
                    cVar = map.get(aEApp);
                } else {
                    cVar = new c(aEApp);
                    cVar.f(bVar);
                    map.put(aEApp, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static void d(ContextWrapper contextWrapper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114973869")) {
            iSurgeon.surgeon$dispatch("114973869", new Object[]{contextWrapper});
            return;
        }
        HashMap<Context, c> map = a;
        synchronized (map) {
            map.remove(contextWrapper);
        }
    }
}
