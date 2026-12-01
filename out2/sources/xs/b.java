package xs;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.droid.ripper.c;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.alg.uniapi.subscribe.pojo.SubscribePushConfig;
import com.aliexpress.alg.uniapi.subscribe.pojo.SubscribePushInfo;
import com.aliexpress.alg.uniapi.subscribe.pojo.SubscribePushUiConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.jscore.uniapi.device.AHEUniAPIDevice;
import com.aliexpress.component.ahe.jscore.uniapi.ui.AHEUniAPIUI;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.module.push.service.INotificationService;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.service.utils.l;
import com.facebook.m;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();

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
    public final void a(String str, String str2, AHEUniAPIUtil.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1051538221")) {
            iSurgeon.surgeon$dispatch("1051538221", new Object[]{this, str, str2, cVar});
            return;
        }
        l.c("SubScribeUtil", m.c("handleSubscribePushCallbackError errorCode:", str, ",errorMsg:", str2), new Object[0]);
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject.put("pushErrorCode", str);
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        jSONObject.put("pushErrorMsg", str2);
        cVar.a(jSONObject);
    }

    public final void b(@Nullable Context context, @Nullable AHEUniAPIDevice.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-688596756")) {
            iSurgeon.surgeon$dispatch("-688596756", new Object[]{this, context, bVar});
        } else if (!(context instanceof Activity)) {
            bVar.a(null);
        } else {
            INotificationService serviceInstance = c.getServiceInstance(INotificationService.class);
            bVar.b(Boolean.valueOf(serviceInstance != null ? serviceInstance.isSystemPushEnabled(context) : false));
        }
    }

    public final void c(@Nullable Context context, @Nullable AHEUniAPIUI.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2003563887")) {
            iSurgeon.surgeon$dispatch("2003563887", new Object[]{this, context, bVar});
            return;
        }
        if (!(context instanceof Activity)) {
            bVar.onStatusGet(false);
            return;
        }
        INotificationService serviceInstance = c.getServiceInstance(INotificationService.class);
        if (i.a(serviceInstance != null ? Boolean.valueOf(serviceInstance.isSystemPushEnabled(context)) : null, Boolean.TRUE)) {
            bVar.onStatusGet(true);
        } else if (serviceInstance != null) {
            INotificationService.showNotificationEnableGuide$default(serviceInstance, (Activity) context, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, bVar, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public final void d(@Nullable Context context, @Nullable String str, @Nullable AHEUniAPIUtil.c cVar) {
        boolean z;
        Object obj;
        Throwable th;
        boolean z2 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200779628")) {
            iSurgeon.surgeon$dispatch("1200779628", new Object[]{this, context, str, cVar});
            return;
        }
        if (context == null) {
            a(null, "context is null", cVar);
            return;
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                SubscribePushInfo subscribePushInfo = (SubscribePushInfo) JSON.parseObject(str, SubscribePushInfo.class);
                SubscribePushConfig subscribeConfig = subscribePushInfo.getSubscribeConfig();
                if (subscribeConfig == null) {
                    z = true;
                } else {
                    SubscribePushUiConfig uiConfig = subscribePushInfo.getUiConfig();
                    try {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1995311810")) {
                            iSurgeon2.surgeon$dispatch("-1995311810", new Object[]{a, context, subscribeConfig, uiConfig, cVar});
                        } else {
                            IPushService serviceInstance = c.getServiceInstance(IPushService.class);
                            if (serviceInstance != null) {
                                serviceInstance.subscribe(context, subscribeConfig.convertToPushConfigModel(), uiConfig != null ? uiConfig.convertToDialogConfig() : null, new a(cVar));
                            }
                        }
                        z = false;
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                        obj = Result.constructor-impl(g.a(th));
                        th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            l.c("SubScribeUtil", String.valueOf(th), new Object[0]);
                        } else {
                            z2 = z;
                        }
                        if (z2) {
                            a("INVALID_PARAMS", null, cVar);
                        }
                    }
                }
                try {
                    obj = Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    th = th3;
                    obj = Result.constructor-impl(g.a(th));
                }
            } catch (Throwable th4) {
                th = th4;
            }
            th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                l.c("SubScribeUtil", String.valueOf(th), new Object[0]);
            } else {
                z2 = z;
            }
        }
        if (z2) {
            a("INVALID_PARAMS", null, cVar);
        }
    }
}
