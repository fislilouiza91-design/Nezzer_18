package com.aliexpress.android.placeorder.ui.ahe;

import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.g;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import o6.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p4.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/ahe/AHEPoPageRefreshEventHandler;", "Lcom/ahe/android/hybridengine/AHEAbsEventHandler;", "<init>", "()V", "Lp4/c;", "event", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "args", "Lcom/ahe/android/hybridengine/AHERuntimeContext;", "runtimeContext", "Lkotlin/l;", "handleEvent", "(Lp4/c;[Ljava/lang/Object;Lcom/ahe/android/hybridengine/AHERuntimeContext;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AHEPoPageRefreshEventHandler extends AHEAbsEventHandler {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHE_EVENT_PAGE_REFRESH = 596685058997605181L;
    private static final int ARG_FIRST_KEY_PATH = 1;
    private static final int ARG_REFRESH_FLAG = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private static final String REFRESH_TRUE = "true";

    /* JADX INFO: renamed from: com.aliexpress.android.placeorder.ui.ahe.AHEPoPageRefreshEventHandler$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
        public final void a(@NotNull JSONObject jSONObject, @Nullable Object obj, @NotNull String str) {
            Object obj2;
            int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "830565871")) {
                iSurgeon.surgeon$dispatch("830565871", new Object[]{this, jSONObject, str, obj});
                return;
            }
            List listM = w.M(str, new String[]{"."}, 0, 6);
            int size = listM.size();
            while (i < size) {
                String str2 = (String) listM.get(i);
                if (!(obj2 instanceof JSONObject)) {
                    obj2 = jSONObject;
                    return;
                }
                if (i == r.f(listM)) {
                    obj2 = jSONObject;
                    ((Map) obj2).put(str2, obj);
                } else {
                    Object jSONObject2 = ((JSONObject) obj2).get(str2);
                    if (!(jSONObject2 instanceof JSONObject)) {
                        obj2 = jSONObject;
                        jSONObject2 = new JSONObject();
                        ((Map) obj2).put(str2, jSONObject2);
                    }
                    obj2 = jSONObject;
                    obj2 = jSONObject2;
                }
                i++;
                obj2 = obj2;
            }
            obj2 = jSONObject;
        }
    }

    public void handleEvent(@Nullable c event, @Nullable Object[] args, @Nullable AHERuntimeContext runtimeContext) {
        g gVarV;
        AHERootView aHERootViewT;
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342231328")) {
            iSurgeon.surgeon$dispatch("1342231328", new Object[]{this, event, args, runtimeContext});
            return;
        }
        if (args == null || args.length < 3) {
            return;
        }
        Object obj2 = args[0];
        if (i.a(obj2 instanceof String ? (String) obj2 : null, REFRESH_TRUE)) {
            JSONObject jSONObjectT = runtimeContext != null ? runtimeContext.t() : null;
            if (jSONObjectT == null || (gVarV = runtimeContext.v()) == null || (aHERootViewT = runtimeContext.T()) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(jSONObjectT.getInnerMap());
            int i = 1;
            while (true) {
                int i2 = i + 1;
                if (i2 >= args.length) {
                    break;
                }
                Object obj3 = args[i];
                String str = obj3 instanceof String ? (String) obj3 : null;
                if (str == null || (obj = args[i2]) == null || str.length() == 0) {
                    break;
                }
                INSTANCE.a(jSONObject, obj, str);
                i += 2;
            }
            gVarV.e().c0();
            gVarV.e().X(aHERootViewT.getContext(), aHERootViewT, aHERootViewT.getAHETemplateItem(), jSONObject, -1, new AHERenderOptions.a().k(d.f()).c(d.e()).j(runtimeContext.a0()).a());
        }
    }
}
