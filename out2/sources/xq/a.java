package xq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.config.AdcConfigManager;
import com.aliexpress.adc.ui.base.BaseAdcActivity;
import com.aliexpress.adc.ui.impl.AdcActivity;
import com.aliexpress.adc.ui.impl.AdcFragment;
import com.aliexpress.adc.ui.impl.AdcHalfActivity;
import com.aliexpress.adc.ui.impl.AdcTabFragment;
import com.aliexpress.adc.ui.impl.c;
import com.aliexpress.adc.ui.impl.page.AdcPageFragment;
import com.aliexpress.adc.ui.impl.page.AdcTabPageFragment;
import com.aliexpress.adc.utils.d;
import com.aliexpress.adc.utils.v;
import com.aliexpress.android.placeorder.types.DialogData;
import dr.f;
import dr.g;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: xq.a$a, reason: collision with other inner class name */
    public interface InterfaceC0230a {
        void a(@NotNull g gVar);
    }

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095815663") ? ((Boolean) iSurgeon.surgeon$dispatch("-1095815663", new Object[]{this})).booleanValue() : AdcConfigManager.a.e("enable_to_fix_sdk_not_init", true);
    }

    @NotNull
    public final Intent b(@NotNull Context context, @NotNull f fVar, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "551359588")) {
            return (Intent) iSurgeon.surgeon$dispatch("551359588", new Object[]{this, context, fVar, Long.valueOf(j)});
        }
        i.f(context, "context");
        i.f(fVar, "routerResult");
        g gVarD = fVar.d();
        String strF = gVarD.f();
        Intent intent = new Intent(context, (Class<?>) (gVarD.l() ? AdcHalfActivity.class : AdcActivity.class));
        intent.setData(gVarD.e());
        intent.putExtra(DialogData.ActionBtn.ACTION_URL, strF);
        intent.putExtra("manifest_uri_hashcode", fVar.e());
        intent.putExtra("manifestUrl", strF);
        intent.putExtra("AppControllerInstanceId", fVar.a());
        intent.putExtra("ORIGIN_URL", gVarD.d());
        Long lA = v.a();
        i.e(lA, "uptimeMillis()");
        intent.putExtra("pageInit", lA.longValue());
        intent.putExtra("pageEnterTime", j);
        if ((context instanceof BaseAdcActivity) && AdcConfigManager.a.e("enable_add_spm_query", true)) {
            try {
                ke.f fVarG = com.aliexpress.adc.utils.i.g((FragmentActivity) context);
                if (fVarG instanceof ke.f) {
                    ke.g spmTracker = fVarG.getSpmTracker();
                    String strC = spmTracker != null ? spmTracker.c() : null;
                    if (strC != null && strC.length() != 0) {
                        intent.putExtra("spm", strC);
                    }
                }
                Result.constructor-impl(l.a);
                return intent;
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
        return intent;
    }

    public final boolean c(@NotNull Context context, @NotNull Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2137605935")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2137605935", new Object[]{this, uri, null, context})).booleanValue();
        }
        i.f(context, "context");
        c.a.b();
        try {
            Long lA = v.a();
            f fVarD = dr.a.a.d(uri, null);
            a aVar = a;
            i.e(lA, "startTime");
            Intent intentB = aVar.b(context, fVarD, lA.longValue());
            if (context instanceof ke.f) {
                ke.i.r(intentB, (ke.f) context);
            }
            if (context instanceof Activity) {
                context.startActivity(intentB);
                if (AdcConfigManager.a.b() && !fVarD.d().l()) {
                    ((Activity) context).overridePendingTransition(2130771989, 2130771990);
                }
            } else {
                intentB.addFlags(268435456);
                context.startActivity(intentB);
            }
            return true;
        } catch (Throwable th) {
            Throwable thA = s6.a.a(th);
            if (thA != null) {
                d.c("router", String.valueOf(thA));
            }
            return false;
        }
    }

    @Nullable
    public final Fragment d(@NotNull Uri uri, @Nullable JSONObject jSONObject, @Nullable InterfaceC0230a interfaceC0230a) {
        Fragment adcTabFragment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326749575")) {
            return (Fragment) iSurgeon.surgeon$dispatch("1326749575", new Object[]{this, uri, jSONObject, interfaceC0230a});
        }
        i.f(uri, "uri");
        try {
            f fVarD = dr.a.a.d(uri, jSONObject);
            g gVarD = fVarD.d();
            er.a aVar = er.a.a;
            boolean z = aVar.z(gVarD.e());
            a aVar2 = a;
            if (z || aVar.P(gVarD.e())) {
                adcTabFragment = aVar2.a() ? new AdcTabFragment() : new AdcTabPageFragment();
            } else {
                adcTabFragment = aVar2.a() ? new AdcFragment() : new AdcPageFragment();
            }
            Bundle bundle = new Bundle();
            try {
                bundle.putString(DialogData.ActionBtn.ACTION_URL, gVarD.f());
                bundle.putInt("manifest_uri_hashcode", fVarD.e());
                bundle.putLong("pageInit", System.currentTimeMillis());
                bundle.putString("manifestUrl", gVarD.f());
                bundle.putString("pageUrl", gVarD.f());
                bundle.putString("ORIGIN_URL", gVarD.d());
                bundle.putBoolean("isFragment", true);
                bundle.putLong("AppControllerInstanceId", fVarD.a());
                if (aVar.z(gVarD.e())) {
                    bundle.putInt("tabIndex", rq.d.b.b(jSONObject));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            adcTabFragment.setArguments(bundle);
            interfaceC0230a.a(gVarD);
            return adcTabFragment;
        } catch (Throwable th2) {
            Throwable thA = s6.a.a(th2);
            if (thA == null) {
                return null;
            }
            d.c("router", String.valueOf(thA));
            return null;
        }
    }
}
