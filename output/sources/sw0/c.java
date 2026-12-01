package sw0;

import android.content.Context;
import android.os.Bundle;
import bx0.e;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.module.placeorder.biz.pickup.ShippingPickupDTO;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nShippingPickupViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShippingPickupViewModel.kt\ncom/aliexpress/module/placeorder/biz/pickup/galaxy/ShippingPickupViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1855#2,2:90\n*S KotlinDebug\n*F\n+ 1 ShippingPickupViewModel.kt\ncom/aliexpress/module/placeorder/biz/pickup/galaxy/ShippingPickupViewModel\n*L\n35#1:90,2\n*E\n"})
public final class c extends bx0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f68597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public ShippingPickupDTO f68598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public Map<String, Object> f68599n;

    public static final class a extends e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // bx0.e
        @Nullable
        public final bx0.c f(@NotNull IGalaxyComponent iGalaxyComponent) {
            Object objM197constructorimpl;
            Object objM197constructorimpl2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2101928621")) {
                return (bx0.c) iSurgeon.surgeon$dispatch("-2101928621", new Object[]{this, iGalaxyComponent});
            }
            try {
                c cVar = new c(iGalaxyComponent);
                try {
                    objM197constructorimpl2 = Result.m197constructorimpl((ShippingPickupDTO) JSON.toJavaObject(iGalaxyComponent.getFields(), ShippingPickupDTO.class));
                } catch (Throwable th2) {
                    objM197constructorimpl2 = Result.m197constructorimpl(g.a(th2));
                }
                if (Result.m203isFailureimpl(objM197constructorimpl2)) {
                    objM197constructorimpl2 = null;
                }
                cVar.i1((ShippingPickupDTO) objM197constructorimpl2);
                objM197constructorimpl = Result.m197constructorimpl(cVar);
            } catch (Throwable th3) {
                objM197constructorimpl = Result.m197constructorimpl(g.a(th3));
            }
            return (bx0.c) (Result.m203isFailureimpl(objM197constructorimpl) ? null : objM197constructorimpl);
        }
    }

    public static final class b extends eg0.a<Map<String, ? extends Object>> {
        public b() {
            throw null;
        }
    }

    public c(@NotNull IGalaxyComponent iGalaxyComponent) {
        super(iGalaxyComponent);
        this.f68597l = 240000;
    }

    @Override // bx0.c
    public final void X0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901226711")) {
            iSurgeon.surgeon$dispatch("901226711", new Object[]{this});
        } else {
            super.X0();
        }
    }

    @Nullable
    public final ShippingPickupDTO g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1172350754") ? (ShippingPickupDTO) iSurgeon.surgeon$dispatch("1172350754", new Object[]{this}) : this.f68598m;
    }

    public final void h1(@Nullable Context context) {
        ShippingPickupDTO shippingPickupDTO;
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-355964158")) {
            iSurgeon.surgeon$dispatch("-355964158", new Object[]{this, context});
            return;
        }
        if (context == null || (shippingPickupDTO = this.f68598m) == null || (str = shippingPickupDTO.timeURL) == null) {
            return;
        }
        JSONObject jSONObject = shippingPickupDTO.pickupTimePageVO;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-676896900")) {
            iSurgeon2.surgeon$dispatch("-676896900", new Object[]{this, str, null, jSONObject, context});
            return;
        }
        Bundle bundleA = androidx.credentials.e.a("schema", str, "floatFragDataKey", null);
        bundleA.putSerializable("floatFragJson", jSONObject);
        int i12 = this.f68597l;
        bundleA.putInt("poRequestCodeKey", i12);
        Nav.d(context).C(bundleA).c(i12).z(str);
    }

    @Override // bx0.c, eg0.e
    public final boolean handleEvent(@NotNull eg0.a<?> event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722965549")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-722965549", new Object[]{this, event})).booleanValue();
        }
        i.f(event, "event");
        if (event instanceof b) {
            record();
            for (Map.Entry entry : ((Map) ((b) event).object).entrySet()) {
                getData().writeFields((String) entry.getKey(), entry.getValue());
            }
            dispatch(new ax0.a("ShippingPickup", this));
        }
        return false;
    }

    public final void i1(@Nullable ShippingPickupDTO shippingPickupDTO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-726338496")) {
            iSurgeon.surgeon$dispatch("-726338496", new Object[]{this, shippingPickupDTO});
        } else {
            this.f68598m = shippingPickupDTO;
        }
    }

    public final void j1(@NotNull Map<String, Object> pageParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-328423209")) {
            iSurgeon.surgeon$dispatch("-328423209", new Object[]{this, pageParams});
        } else {
            i.f(pageParams, "pageParams");
            this.f68599n = pageParams;
        }
    }
}
