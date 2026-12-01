package r80;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon.data.CouponCodeRepository;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.service.nav.Nav;
import d80.h;
import java.util.Map;
import jt.b;
import jt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.floors.i d;

    /* JADX INFO: renamed from: r80.a$a, reason: collision with other inner class name */
    public static final class C0192a implements c.InterfaceC0150c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-904542672")) {
                return (b) iSurgeon.surgeon$dispatch("-904542672", new Object[]{this, iGalaxyComponent});
            }
            if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_promotion_code")) {
                return new a(iGalaxyComponent);
            }
            return null;
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258112246")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1258112246", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.j) {
            e80.a.j jVar = (e80.a.j) aVar;
            if (kotlin.jvm.internal.i.a(jVar.c(), "promo_code_v3_change")) {
                Object objA = jVar.a();
                Map map = objA instanceof Map ? (Map) objA : null;
                if (map != null) {
                    Object obj = map.get(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE);
                    String str = obj instanceof String ? (String) obj : null;
                    if (str != null) {
                        getData().record();
                        getData().writeFields(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, str);
                        IGalaxyComponent data = getData();
                        Object obj2 = map.get("action");
                        if (obj2 == null) {
                            obj2 = "useCoupon";
                        }
                        data.writeFields("action", obj2);
                        O0(new e80.c.a(new f90.a(getData(), "UsePromoCode")));
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        com.aliexpress.android.placeorder.usecase.floors.i iVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028730323")) {
            iSurgeon.surgeon$dispatch("1028730323", new Object[]{this, gVar});
            return;
        }
        if (this.d == null) {
            this.d = new com.aliexpress.android.placeorder.usecase.floors.i(getData(), gVar.b());
        }
        if (V0() || (iVar = this.d) == null) {
            return;
        }
        iVar.a();
    }

    public final void a1() {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2089666279")) {
            iSurgeon.surgeon$dispatch("2089666279", new Object[]{this});
            return;
        }
        h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.z()) {
            return;
        }
        JSONObject fields = getData().getFields();
        JSONObject jSONObject = fields != null ? fields.getJSONObject("content") : null;
        if (jSONObject == null || (string = jSONObject.getString("schema")) == null) {
            return;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        JSONObject fields2 = getData().getFields();
        String string2 = fields2 != null ? fields2.getString(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE) : null;
        String string3 = jSONObject.getString(AHEWrapperView.DATA);
        Bundle bundle = new Bundle();
        if (string2 != null) {
            bundle.putString(CouponCodeRepository.VIEW_FIELDS_COUPON_CODE, string2);
        }
        if (string3 != null) {
            bundle.putString("floatFragDataKey", string3);
        }
        bundle.putString("FLOAT_FRAG_SCHEMA", string);
        Nav.d(fragmentActivity).C(bundle).z(string);
    }
}
