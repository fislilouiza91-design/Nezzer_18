package i80;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.service.nav.Nav;
import d80.c;
import d80.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean d;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.floors.a e;

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1045556708")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1045556708", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.C0106a) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            if (c0106a.b() == 40001) {
                com.aliexpress.android.placeorder.usecase.floors.a aVar2 = this.e;
                if (aVar2 != null) {
                    aVar2.a(c0106a.c());
                }
                return true;
            }
        }
        if (!(aVar instanceof e80.a.f) || !kotlin.jvm.internal.i.a(((e80.a.f) aVar).c(), "clearance_retain_coupon_continue")) {
            return false;
        }
        a1();
        return true;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620824667")) {
            iSurgeon.surgeon$dispatch("-620824667", new Object[]{this, gVar});
            return;
        }
        this.e = new com.aliexpress.android.placeorder.usecase.floors.a(getData(), gVar);
        if (V0()) {
            return;
        }
        PageConfig pageConfigC = gVar.c();
        if (this.d || !pageConfigC.getNeedClearanceDialog()) {
            return;
        }
        this.d = true;
        a1();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-890881417") ? (c) iSurgeon.surgeon$dispatch("-890881417", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Z0(boolean z) {
        PageConfig pageConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91432993")) {
            return (c) iSurgeon.surgeon$dispatch("-91432993", new Object[]{this, Boolean.valueOf(z)});
        }
        g gVarT0 = T0();
        if (!kotlin.jvm.internal.i.a((gVarT0 == null || (pageConfigC = gVarT0.c()) == null) ? null : pageConfigC.getHasClearance(), Boolean.FALSE)) {
            return c.b.a;
        }
        if (z) {
            a1();
        }
        return new c.a("ADDRESS_ID_IS_NULL_CLIENT");
    }

    public final void a1() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1061906722")) {
            iSurgeon.surgeon$dispatch("-1061906722", new Object[]{this});
            return;
        }
        h hVarU0 = U0();
        if (hVarU0 == null || !hVarU0.z()) {
            return;
        }
        JSONObject fields = getData().getFields();
        String jSONString = null;
        String string = (fields == null || (jSONObject2 = fields.getJSONObject("content")) == null) ? null : jSONObject2.getString("schema");
        if (string == null) {
            return;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        JSONObject fields2 = getData().getFields();
        if (fields2 != null && (jSONObject = fields2.getJSONObject("features")) != null) {
            jSONString = jSONObject.toJSONString();
        }
        Bundle bundle = new Bundle();
        if (jSONString != null) {
            bundle.putString("features", jSONString);
        }
        Nav.d(fragmentActivity).c(SnsAuthErrorInfo.TWITTER_AUTH_FAILED_GET_TOKEN_FAILED).C(bundle).z(string);
    }
}
