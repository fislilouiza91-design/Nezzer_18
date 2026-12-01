package k50;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.exception.AeBusinessException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.i;
import kotlin.Result;
import kotlin.g;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    public final void a(@Nullable BusinessResult businessResult, @Nullable String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-57746904")) {
            iSurgeon.surgeon$dispatch("-57746904", new Object[]{this, "DetailService", businessResult, str});
            return;
        }
        try {
            String strC = a.c(businessResult.getException());
            Exception exception = businessResult.getException();
            String localizedMessage = exception != null ? exception.getLocalizedMessage() : null;
            String str2 = InitSecurityBridge.BLANK_STRING;
            if (localizedMessage == null) {
                localizedMessage = InitSecurityBridge.BLANK_STRING;
            }
            AppMonitor.Alarm.commitFail("GOPDetail", "DetailService", str, strC, localizedMessage);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("apiName", str);
            linkedHashMap.put(INoCaptchaComponent.errorCode, strC);
            linkedHashMap.put("errorMsg", localizedMessage);
            Map requestParams = businessResult.getRequestParams();
            if (requestParams != null && (string = requestParams.toString()) != null) {
                str2 = string;
            }
            linkedHashMap.put("requestParams", str2);
            i.u("GOPDetailServiceErr", linkedHashMap);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1949903250")) {
            iSurgeon.surgeon$dispatch("-1949903250", new Object[]{this, "DetailService", str});
            return;
        }
        try {
            AppMonitor.Alarm.commitSuccess("GOPDetail", "DetailService", str);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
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
    public final String c(Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-675531191")) {
            return (String) iSurgeon.surgeon$dispatch("-675531191", new Object[]{this, exc});
        }
        if (exc instanceof AkInvokeException) {
            return String.valueOf(((AkInvokeException) exc).code);
        }
        if (exc instanceof AkServerStatusException) {
            return String.valueOf(((AkServerStatusException) exc).code);
        }
        if (exc instanceof AeResultException) {
            String str = ((AeResultException) exc).serverErrorCode;
            kotlin.jvm.internal.i.e(str, "e.serverErrorCode");
            return str;
        }
        if (!(exc instanceof AeBusinessException)) {
            String localizedMessage = exc != 0 ? exc.getLocalizedMessage() : null;
            return localizedMessage == null ? InitSecurityBridge.BLANK_STRING : localizedMessage;
        }
        return "AeBusinessException_" + ((AeBusinessException) exc).getLocalizedMessage();
    }
}
