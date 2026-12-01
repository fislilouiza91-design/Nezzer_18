package eq;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.f1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.j;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@SourceDebugExtension({"SMAP\nOrangeConfigSwitcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrangeConfigSwitcher.kt\ncom/aliexpress/adc/cache/orange/OrangeConfigSwitcher\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,76:1\n215#2,2:77\n*S KotlinDebug\n*F\n+ 1 OrangeConfigSwitcher.kt\ncom/aliexpress/adc/cache/orange/OrangeConfigSwitcher\n*L\n41#1:77,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String a;

    @Nullable
    public ab0.c b;

    @NotNull
    public String c = InitSecurityBridge.BLANK_STRING;

    public interface a {
        void a(@NotNull Map<String, String> map);
    }

    public c(@NotNull String str) {
        this.a = str;
    }

    public static void a(c cVar, eq.a aVar, String str, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45432893")) {
            iSurgeon.surgeon$dispatch("45432893", new Object[]{cVar, aVar, str, map});
            return;
        }
        i.f(cVar, "this$0");
        if (cVar.a.equals(str)) {
            String jSONString = JSON.toJSONString(map);
            j.a aVar2 = j.a;
            i.e(jSONString, AHEWrapperView.DATA);
            String strB = aVar2.b(jSONString);
            if (TextUtils.equals(strB, cVar.c)) {
                return;
            }
            cVar.c = strB;
            ab0.c cVar2 = cVar.b;
            if (cVar2 != null) {
                cVar2.putString(str, jSONString);
            }
            try {
                i.e(map, "configMap");
                aVar.a(map);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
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
    public final void b(@NotNull eq.a aVar) {
        Object obj;
        Object obj2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1528798652")) {
            iSurgeon.surgeon$dispatch("1528798652", new Object[]{this, aVar});
            return;
        }
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        String str = this.a;
        ab0.c cVar = new ab0.c(baseInitApplication, str);
        this.b = cVar;
        String string = cVar.getString(str, null);
        if (string != null) {
            try {
                String strB = j.a.b(string);
                if (!TextUtils.equals(strB, this.c)) {
                    this.c = strB;
                    JSONObject object = JSON.parseObject(string);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    i.e(object, AHEWrapperView.DATA);
                    for (Map.Entry entry : object.entrySet()) {
                        if (entry.getValue() instanceof String) {
                            Object key = entry.getKey();
                            i.e(key, "it.key");
                            Object value = entry.getValue();
                            i.d(value, "null cannot be cast to non-null type kotlin.String");
                            linkedHashMap.put(key, (String) value);
                        }
                    }
                    try {
                        aVar.a(linkedHashMap);
                        obj2 = Result.constructor-impl(l.a);
                    } catch (Throwable th) {
                        obj2 = Result.constructor-impl(g.a(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        com.aliexpress.service.utils.l.c("OrangeConfigSwitcher", str + ": " + th2, new Object[0]);
                    }
                }
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th3) {
                obj = Result.constructor-impl(g.a(th3));
            }
            Result.box-impl(obj);
        }
        zg0.a.c(str, new f1(this, aVar));
    }
}
