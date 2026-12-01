package j80;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.usecase.floors.b;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import jt.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public b d;

    /* JADX INFO: renamed from: j80.a$a, reason: collision with other inner class name */
    public static final class C0147a implements c.InterfaceC0150c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // jt.c.InterfaceC0150c
        @Nullable
        public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1541448817")) {
                return (jt.b) iSurgeon.surgeon$dispatch("1541448817", new Object[]{this, iGalaxyComponent});
            }
            if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_block_agreement_std")) {
                return new a(iGalaxyComponent);
            }
            return null;
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34562648")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-34562648", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        if (aVar instanceof e80.a.j) {
            e80.a.j jVar = (e80.a.j) aVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "432865733")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("432865733", new Object[]{this, jVar})).booleanValue();
            }
            if (kotlin.jvm.internal.i.a(jVar.c(), "html_dialog_event") && jVar.b() == 10001) {
                Object objA = jVar.a();
                Integer numValueOf = null;
                Map map = objA instanceof Map ? (Map) objA : null;
                Object obj = map != null ? map.get("avt") : null;
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                g gVarT0 = T0();
                if (gVarT0 != null && (activity = gVarT0.getActivity()) != null) {
                    numValueOf = Integer.valueOf(activity.hashCode());
                }
                if (kotlin.jvm.internal.i.a(num, numValueOf)) {
                    b bVar = this.d;
                    if (bVar != null) {
                        bVar.f(this);
                    }
                    O0(new e80.c.i(getData()));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1992492641")) {
            iSurgeon.surgeon$dispatch("1992492641", new Object[]{this, gVar});
            return;
        }
        b bVar = new b(getData(), gVar);
        this.d = bVar;
        bVar.b();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-831634381") ? (d80.c) iSurgeon.surgeon$dispatch("-831634381", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1745225123")) {
            return (d80.c) iSurgeon.surgeon$dispatch("1745225123", new Object[]{this, Boolean.valueOf(z)});
        }
        b bVar = this.d;
        if (bVar == null) {
            return d80.c.b.a;
        }
        if (!bVar.c()) {
            return d80.c.b.a;
        }
        if (bVar.a()) {
            return d80.c.b.a;
        }
        JSONObject jSONObjectD = bVar.d();
        if (jSONObjectD == null) {
            if (z) {
                bVar.e();
            }
            return new d80.c.a("USER_NOT_AGREE");
        }
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "172771269")) {
                iSurgeon2.surgeon$dispatch("172771269", new Object[]{this, jSONObjectD});
            } else {
                g gVarT0 = T0();
                Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
                FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
                if (fragmentActivity != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("floatFragDataKey", jSONObjectD.toJSONString());
                    bundle.putInt("html_dialog_event_id", SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_GOOGLE_PLAY_SERVICE_IS_NOT_AVAILABLE_USER_CAN_RECOVERY);
                    Nav.d(fragmentActivity).C(bundle).z("https://m.aliexpress.com/app/placeorder/popup/richtext.html");
                }
            }
        }
        return new d80.c.a("USER_NOT_AGREE_DIALOG");
    }
}
