package com.aliexpress.component.ahe.jscore.modules.aheHandler;

import android.util.Pair;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.jscore.jni.JSExport;
import com.ahe.jscore.sdk.api.AHEApiInfo;
import com.ahe.jscore.sdk.api.AHEModule;
import com.ahe.jscore.sdk.api.AHEModuleInfo;
import com.ahe.jscore.sdk.api.ModuleType;
import com.ahe.jscore.sdk.context.AHEJSContext;
import com.ahe.jscore.sdk.module.BaseProperty;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J0\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¨\u0006\r"}, d2 = {"Lcom/aliexpress/component/ahe/jscore/modules/aheHandler/AHEHandler;", "Lcom/ahe/jscore/sdk/module/BaseProperty;", "()V", "call", InitSecurityBridge.BLANK_STRING, "context", "Lcom/ahe/jscore/sdk/context/AHEJSContext;", AHEWrapperView.MODULE_NAME, InitSecurityBridge.BLANK_STRING, "methodName", "params", "Lcom/alibaba/fastjson/JSONArray;", "onNativeCall", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@AHEModule(moduleType = ModuleType.NORMAL, name = "aheHandler", priority = SecExceptionCode.SEC_ERROR_UMID_UNKNOWN_ERR)
public final class AHEHandler extends BaseProperty {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private final Object onNativeCall(AHEJSContext context, String moduleName, String methodName, JSONArray params) {
        AHEModuleInfo aHEModuleInfoFindModule;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-770692135")) {
            return iSurgeon.surgeon$dispatch("-770692135", new Object[]{this, context, moduleName, methodName, params});
        }
        if (moduleName == null || methodName == null || (aHEModuleInfoFindModule = context.getAHEModuleEntry().findModule(moduleName)) == null) {
            return null;
        }
        BaseProperty module = aHEModuleInfoFindModule.getModule();
        AHEApiInfo aHEApiInfo = (AHEApiInfo) aHEModuleInfoFindModule.getClassInfo().getMethods().get(methodName);
        if (aHEApiInfo == null) {
            return null;
        }
        try {
            return aHEApiInfo.getMethod().invoke(module, context, params == null ? null : params.toArray());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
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
    @JSExport
    @Nullable
    public final Object call(@NotNull AHEJSContext context, @Nullable String moduleName, @Nullable String methodName, @Nullable JSONArray params) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029786383")) {
            return iSurgeon.surgeon$dispatch("1029786383", new Object[]{this, context, moduleName, methodName, params});
        }
        i.f(context, "context");
        Object attachEngineRuntimeContext = context.getAttachEngineRuntimeContext();
        if ((attachEngineRuntimeContext instanceof AHERuntimeContext) && "native".equals(moduleName)) {
            Map mapG = ((AHERuntimeContext) attachEngineRuntimeContext).G();
            Pair pair = mapG == null ? null : (Pair) mapG.get(i.l(methodName, "native."));
            if (pair != null) {
                moduleName = pair.first;
                methodName = pair.second;
            }
        }
        return onNativeCall(context, (String) moduleName, (String) methodName, params);
    }
}
