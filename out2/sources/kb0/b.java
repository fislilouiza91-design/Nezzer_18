package kb0;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import dh0.t;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.o;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static boolean b;

    @NotNull
    public static final b c = new b();
    public static final String[] a = {"PageRenderStatistics", "PageRenderStatistics_V2", "ete_full_link_time_statistic"};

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
    @Nullable
    public final Map<String, String> a() {
        int iIntValue = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627352855")) {
            return (Map) iSurgeon.surgeon$dispatch("-627352855", new Object[]{this});
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
            long jB = t.b(baseInitApplication);
            long jA = t.a(baseInitApplication);
            linkedHashMap.put("total_memory", String.valueOf(jB));
            linkedHashMap.put("avail_memory", String.valueOf(jA));
            b bVar = c;
            kotlin.jvm.internal.i.e(baseInitApplication, "context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            Intent intentRegisterReceiver = InstrumentAPI.support(iSurgeon2, "-1083935829") ? (Intent) iSurgeon2.surgeon$dispatch("-1083935829", new Object[]{bVar, baseInitApplication}) : baseInitApplication.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return linkedHashMap;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            linkedHashMap.put("battery_level", String.valueOf(InstrumentAPI.support(iSurgeon3, "-575091612") ? ((Integer) iSurgeon3.surgeon$dispatch("-575091612", new Object[]{bVar, intentRegisterReceiver})).intValue() : (int) ((intentRegisterReceiver.getIntExtra("level", -1) / intentRegisterReceiver.getIntExtra("scale", -1)) * 100)));
            ISurgeon iSurgeon4 = $surgeonFlag;
            linkedHashMap.put("battery_temperature", String.valueOf(InstrumentAPI.support(iSurgeon4, "1359736373") ? ((Float) iSurgeon4.surgeon$dispatch("1359736373", new Object[]{bVar, intentRegisterReceiver})).floatValue() : (float) (((double) intentRegisterReceiver.getIntExtra("temperature", 0)) / 10.0d)));
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1149986786")) {
                iIntValue = ((Integer) iSurgeon5.surgeon$dispatch("1149986786", new Object[]{bVar, intentRegisterReceiver})).intValue();
            } else if (intentRegisterReceiver.getIntExtra("health", 0) == 2) {
                iIntValue = 1;
            }
            linkedHashMap.put("battery_health", String.valueOf(iIntValue));
            return linkedHashMap;
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA != null) {
                thA.printStackTrace();
            }
            return null;
        }
    }

    public final boolean b(@Nullable String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26940866")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-26940866", new Object[]{this, str})).booleanValue();
        }
        try {
            if (b && !TextUtils.isEmpty(str)) {
                if (o.k(str, a)) {
                    return true;
                }
                obj = Result.constructor-impl(l.a);
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        return false;
    }

    public final void c(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567796441")) {
            iSurgeon.surgeon$dispatch("1567796441", new Object[]{this, Boolean.valueOf(z)});
        } else {
            b = z;
        }
    }
}
