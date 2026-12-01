package x40;

import ag0.i;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final g a = new g();

    public static void b(String str, String str2, String str3) {
        g gVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "884458206")) {
            iSurgeon.surgeon$dispatch("884458206", new Object[]{gVar, "homepage", "api", str, str2, str3, null});
            return;
        }
        if (w.E("homepage")) {
            return;
        }
        LinkedHashMap linkedHashMapD = i.d("actionPage", "homepage", "actionName", "api");
        linkedHashMapD.put("code", str);
        linkedHashMapD.put("message", str2);
        linkedHashMapD.put("traceId", str3);
        linkedHashMapD.put("extraInfo", null);
        gVar.e(linkedHashMapD);
        linkedHashMapD.put("pageName", gVar.a());
        ke.i.u("Page_GeneralUserAction_Failure", linkedHashMapD);
    }

    public static void c(long j, String str, String str2) {
        g gVar = a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023668849")) {
            iSurgeon.surgeon$dispatch("-2023668849", new Object[]{gVar, "homepage", "api", Long.valueOf(j), str, str2, null});
            return;
        }
        if (w.E("homepage")) {
            return;
        }
        LinkedHashMap linkedHashMapD = i.d("actionPage", "homepage", "actionName", "api");
        if (j == 0) {
            j = 1;
        }
        linkedHashMapD.put("costTime", String.valueOf(j));
        linkedHashMapD.put("traceId", str2);
        linkedHashMapD.put("extraInfo", null);
        linkedHashMapD.put("message", str);
        gVar.e(linkedHashMapD);
        linkedHashMapD.put("pageName", gVar.a());
        ke.i.u("Page_GeneralUserAction_Success", linkedHashMapD);
    }

    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-636417322")) {
            return (String) iSurgeon.surgeon$dispatch("-636417322", new Object[]{this, "Page_GeneralUserAction"});
        }
        return !t.t("Page_GeneralUserAction", "Page_", false) ? kotlin.jvm.internal.i.l("Page_GeneralUserAction", "Page_") : "Page_GeneralUserAction";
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
    @NotNull
    public final String d(@Nullable Exception exc) {
        String message;
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "448832094")) {
            return (String) iSurgeon.surgeon$dispatch("448832094", new Object[]{this, exc});
        }
        if (exc instanceof AkServerStatusException) {
            return String.valueOf(((AkServerStatusException) exc).code);
        }
        if (exc instanceof AeResultException) {
            String str = ((AeResultException) exc).code;
            return (str == null || (string2 = str.toString()) == null) ? InitSecurityBridge.BLANK_STRING : string2;
        }
        if (exc instanceof GdmOceanServerHeaderException) {
            String str2 = ((GdmOceanServerHeaderException) exc).code;
            return (str2 == null || (string = str2.toString()) == null) ? InitSecurityBridge.BLANK_STRING : string;
        }
        if (exc instanceof GdmServerStatusException) {
            return String.valueOf(((GdmServerStatusException) exc).code);
        }
        if (exc instanceof GdmRequestException) {
            return String.valueOf(((GdmRequestException) exc).code);
        }
        if (exc instanceof AkInvokeException) {
            return String.valueOf(((AkInvokeException) exc).code);
        }
        return (exc == 0 || (message = exc.getMessage()) == null) ? InitSecurityBridge.BLANK_STRING : message;
    }

    public final void e(LinkedHashMap linkedHashMap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891894874")) {
            iSurgeon.surgeon$dispatch("891894874", new Object[]{this, linkedHashMap});
        } else {
            linkedHashMap.put("pageId", (String) ke.i.b.peek());
            linkedHashMap.put("actionId", UUID.randomUUID().toString());
        }
    }
}
