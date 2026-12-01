package com.aliexpress.component.ahe.jscore.modules;

import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserLinearGradient;
import com.ahe.android.hybridengine.expression.eventhandler.AHEInjectDataEventHandler;
import com.ahe.android.hybridengine.expression.eventhandler.AHESetDataEventHandler;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeABTest;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeGetDesignToken;
import com.aliexpress.component.ahe.dataparser.AHEDataParserAeUserInfo;
import com.aliexpress.component.ahe.dataparser.AHEDataParserFormatTime;
import com.aliexpress.component.ahe.dataparser.AHEDataParserLocalString;
import com.aliexpress.component.ahe.event.AHEAeBackEventHandler;
import com.aliexpress.component.ahe.event.AHEAeCopyEventHandler;
import com.aliexpress.component.ahe.event.AHEAeShareCommandEventHandler;
import com.aliexpress.component.ahe.event.AHEAeUTEventHandler;
import com.aliexpress.component.ahe.event.AHEBindSpmEventHandler;
import com.aliexpress.component.ahe.event.AHEExposureEventHandler;
import com.aliexpress.component.ahe.event.AHEHTapEventHandler;
import com.aliexpress.component.ahe.event.AHEUpdateNextPageUtparamEventHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;
import wb0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u0010\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u000bJ/\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u000bJ/\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u000bJ)\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ'\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u000bJ)\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u000eJ)\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001a\u0010\u000eJ)\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u000eJ)\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u000eJ)\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001d\u0010\u000eJ)\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u000eJ)\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001f\u0010\u000eJ'\u0010 \u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/modules/AHEEventHandlerForJS;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "<init>", "()V", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", "ahejsContext", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lkotlin/l;", "hTap", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;[Ljava/lang/Object;)V", "context", "getData", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;[Ljava/lang/Object;)Ljava/lang/Object;", "setData", "injectData", "Lcom/alibaba/fastjson/JSONObject;", "aeUserInfo", "(Lcom/ahe/jscore/sdk/context/AHEJSContext;[Ljava/lang/Object;)Lcom/alibaba/fastjson/JSONObject;", "aeUT", "exposure", "bindSpm", "aeABTest", "updateNextPageUtparam", "localString", "getDesignToken", "formatTime", "linearGradient", "aeShareCommand", "aeCopy", "caniuse", "aeBack", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.AHE_CALL, name = "native", priority = 99)
public final class AHEEventHandlerForJS extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSExport
    @Nullable
    public final Object aeABTest(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1947555217")) {
            return iSurgeon.surgeon$dispatch("1947555217", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHEDataParserAeABTest.aheEvalWitchArgs(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport
    public final void aeBack(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-657774835")) {
            iSurgeon.surgeon$dispatch("-657774835", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null && (attachEngineRuntimeContext instanceof AHERuntimeContext)) {
            AHEAeBackEventHandler.back((AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport
    @Nullable
    public final Object aeCopy(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "408005203")) {
            return iSurgeon.surgeon$dispatch("408005203", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
        }
        AHEAeCopyEventHandler.aheHandleEvent(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        return l.a;
    }

    @JSExport
    @Nullable
    public final Object aeShareCommand(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "338705738")) {
            return iSurgeon.surgeon$dispatch("338705738", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
        }
        AHEAeShareCommandEventHandler.aheHandleEvent(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        return l.a;
    }

    @JSExport
    public final void aeUT(@NotNull AHEJSContext ahejsContext, @NotNull Object... args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073997045")) {
            iSurgeon.surgeon$dispatch("1073997045", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        i.f(args, "args");
        if (ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) {
            Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
            }
            AHEAeUTEventHandler.aheHandleEvent(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport
    @Nullable
    public final JSONObject aeUserInfo(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183832389")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-183832389", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        return AHEDataParserAeUserInfo.getUserInfo();
    }

    @JSExport
    public final void bindSpm(@NotNull AHEJSContext ahejsContext, @NotNull Object... args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-762585047")) {
            iSurgeon.surgeon$dispatch("-762585047", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        i.f(args, "args");
        if (ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) {
            Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
            }
            AHEBindSpmEventHandler.aheHandleEvent(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport
    @Nullable
    public final Object caniuse(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481999940")) {
            return iSurgeon.surgeon$dispatch("481999940", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHECanIUseDataParser.aheEvalWithArgs(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport
    public final void exposure(@NotNull AHEJSContext ahejsContext, @NotNull Object... args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906513457")) {
            iSurgeon.surgeon$dispatch("1906513457", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        i.f(args, "args");
        if (ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) {
            Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
            }
            AHEExposureEventHandler.aheHandleEvent(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport
    @Nullable
    public final Object formatTime(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142306558")) {
            return iSurgeon.surgeon$dispatch("2142306558", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHEDataParserFormatTime.aheEvalWithArgs(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport
    @Nullable
    public final Object getData(@Nullable AHEJSContext context, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1813841942")) {
            return iSurgeon.surgeon$dispatch("1813841942", new Object[]{this, context, args});
        }
        AHERuntimeContext aHERuntimeContextA = b.a.a(context);
        if (aHERuntimeContextA == null) {
            return null;
        }
        return aHERuntimeContextA.t();
    }

    @JSExport
    @Nullable
    public final Object getDesignToken(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-712861633")) {
            return iSurgeon.surgeon$dispatch("-712861633", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHEDataParserAeGetDesignToken.INSTANCE.a(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport
    public final void hTap(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1396946531")) {
            iSurgeon.surgeon$dispatch("-1396946531", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        if (ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext) {
            Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
            }
            AHEHTapEventHandler.INSTANCE.a(new c(18903999933159L), args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport(UIThread = true)
    public final void injectData(@Nullable AHEJSContext context, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424456099")) {
            iSurgeon.surgeon$dispatch("-424456099", new Object[]{this, context, args});
            return;
        }
        if ((context == null ? null : context.getAttachEngineRuntimeContext()) instanceof AHERuntimeContext) {
            Object attachEngineRuntimeContext = context.getAttachEngineRuntimeContext();
            if (attachEngineRuntimeContext == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
            }
            AHEInjectDataEventHandler.aheHandleEvent((c) null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }

    @JSExport
    @Nullable
    public final Object linearGradient(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842446863")) {
            return iSurgeon.surgeon$dispatch("842446863", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHEDataParserLinearGradient.aheEvalWithArgs(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport
    @Nullable
    public final Object localString(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-321785774")) {
            return iSurgeon.surgeon$dispatch("-321785774", new Object[]{this, ahejsContext, args});
        }
        i.f(ahejsContext, "ahejsContext");
        if (!(ahejsContext.getAttachEngineRuntimeContext() instanceof AHERuntimeContext)) {
            return null;
        }
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext != null) {
            return AHEDataParserLocalString.aheEvalWithArgs(args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ahe.android.hybridengine.AHERuntimeContext");
    }

    @JSExport(UIThread = true)
    public final void setData(@Nullable AHEJSContext context, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "530293264")) {
            iSurgeon.surgeon$dispatch("530293264", new Object[]{this, context, args});
            return;
        }
        AHERuntimeContext aHERuntimeContextA = b.a.a(context);
        if (aHERuntimeContextA == null) {
            return;
        }
        Object obj = args == null ? null : args[0];
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return;
        }
        AHESetDataEventHandler.setData(jSONObject, aHERuntimeContextA);
    }

    @JSExport
    public final void updateNextPageUtparam(@NotNull AHEJSContext ahejsContext, @Nullable Object[] args) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "711726105")) {
            iSurgeon.surgeon$dispatch("711726105", new Object[]{this, ahejsContext, args});
            return;
        }
        i.f(ahejsContext, "ahejsContext");
        Object attachEngineRuntimeContext = ahejsContext.getAttachEngineRuntimeContext();
        if (attachEngineRuntimeContext instanceof AHERuntimeContext) {
            AHEUpdateNextPageUtparamEventHandler.INSTANCE.a(null, args, (AHERuntimeContext) attachEngineRuntimeContext);
        }
    }
}
