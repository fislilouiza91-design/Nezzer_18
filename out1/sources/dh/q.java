package dh;

import android.app.NotificationChannel;
import android.content.Context;
import android.text.TextUtils;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpresshd.TaobaoIntentService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.abtest.Variation;
import com.aliexpress.android.abtest.VariationSet;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final q f12942a = new q();

    @JvmStatic
    public static final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2098636514")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2098636514", new Object[0])).booleanValue();
        }
        if (!g.c()) {
            return false;
        }
        lf.b bVar = lf.b.f14604a;
        if (!lf.b.b()) {
            sf.a.b("RingManager", "enableSetCustomPushRing:false,push module is not installed");
            return false;
        }
        String strE = xf.b.e("push_ring", "none");
        boolean z10 = kotlin.jvm.internal.i.a(strE, "sound1") || kotlin.jvm.internal.i.a(strE, "sound2");
        sf.a.a("RingManager", "enableSetCustomPushRing:" + z10 + ",ring:" + ((Object) strE));
        return z10;
    }

    @JvmStatic
    public static final boolean c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-96426873") ? ((Boolean) iSurgeon.surgeon$dispatch("-96426873", new Object[]{str})).booleanValue() : TaobaoIntentService.PUSH_CUSTOM_AUDIO2.equals(str);
    }

    @JvmStatic
    public static final boolean d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "887780822")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("887780822", new Object[]{str})).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TaobaoIntentService.PUSH_CUSTOM_AUDIO.equals(str) || TaobaoIntentService.PUSH_CUSTOM_AUDIO2.equals(str);
    }

    @JvmStatic
    public static final void e(@NotNull Context context, @Nullable androidx.core.app.v vVar, @Nullable NotificationChannel notificationChannel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1038402734")) {
            iSurgeon.surgeon$dispatch("-1038402734", new Object[]{context, vVar, notificationChannel});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        sf.a.a("RingManager", "setCustomSound,context" + context + ",nativeBuilder:" + vVar + ",channel:" + notificationChannel);
        lf.a aVarA = lf.b.f14604a.a();
        if (aVarA == null) {
            return;
        }
        aVarA.setCustomSound(context, vVar, notificationChannel);
    }

    public final void b() {
        Object obj;
        Variation variation;
        String valueAsString;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994885982")) {
            iSurgeon.surgeon$dispatch("-994885982", new Object[]{this});
            return;
        }
        try {
            VariationSet variationSetB = vf0.c.d().b("push@53", "1765965666456");
            if (variationSetB == null || (variation = variationSetB.getVariation("notice")) == null || (valueAsString = variation.getValueAsString("notice")) == null) {
                valueAsString = "none";
            } else {
                if (TextUtils.isEmpty(valueAsString)) {
                    valueAsString = null;
                }
                if (valueAsString == null) {
                    valueAsString = "none";
                }
            }
            xf.b.i("push_ring", valueAsString);
            sf.a.a("RingManager", kotlin.jvm.internal.i.l(valueAsString, "RingManager initialize ring:"));
            aj1.j.d("Page_Push", "RingManager_Init", h0.b(new Pair("ring", valueAsString)));
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            xf.b.i("push_ring", "none");
            sf.a.b("RingManager", "RingManager_Init_Error");
            aj1.j.f("Page_Push", "RingManager_Init_Error", h0.b(new Pair(AHESnapshotModel.KEY_ERROR_MSG, th3.getMessage())));
        }
    }
}
