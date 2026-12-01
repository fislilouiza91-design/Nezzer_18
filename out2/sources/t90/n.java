package t90;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.utils.u;
import kotlin.Result;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;

    @Nullable
    public static String c;
    public static boolean e;

    @NotNull
    public static final n a = new n();
    public static long d = System.currentTimeMillis();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1614199797")) {
            ((Boolean) iSurgeon.surgeon$dispatch("1614199797", new Object[]{this})).getClass();
            return;
        }
        if (d()) {
            System.out.println("UCChildProcessOptimize processAppAttached cost time:" + (System.currentTimeMillis() - d) + ", " + c);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-772696883")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-772696883", new Object[]{this})).getClass();
            return;
        }
        if (d()) {
            System.out.println("UCChildProcessOptimize processedAppCreate cost time:" + (System.currentTimeMillis() - d) + ", " + c);
            d = System.currentTimeMillis();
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
    public final void c(@NotNull AEApp aEApp) {
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "211454366")) {
            iSurgeon.surgeon$dispatch("211454366", new Object[]{this, aEApp});
            return;
        }
        if (e) {
            return;
        }
        e = true;
        try {
            String strC = u.c(aEApp);
            if (!strC.equals("com.alibaba.aliexpresshd:gpu_process") && !t.t(strC, "com.alibaba.aliexpresshd:sandboxed_privilege_process", false)) {
                z = false;
            }
            b = z;
            c = strC;
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        System.out.println("UCChildProcessOptimize init cost time:" + (System.currentTimeMillis() - d) + ", " + c);
        d = System.currentTimeMillis();
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1742458387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1742458387", new Object[]{this})).booleanValue();
        }
        return b && AdcConfigManager.a.e("enable_uc_child_process_opt", true);
    }
}
