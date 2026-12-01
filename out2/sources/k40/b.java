package k40;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.module.home.service.ICheckAddressCallback;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.utils.s;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b a = new b();
    public static final long b = ib0.a.c().i("checkInterval", 86400000);

    @Nullable
    public static List<String> c;

    public static final class a implements ICheckAddressCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ FragmentActivity a;

        public a(FragmentActivity fragmentActivity) {
            this.a = fragmentActivity;
        }

        public final void changedFail() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1129384530")) {
                iSurgeon.surgeon$dispatch("-1129384530", new Object[]{this});
            }
        }

        public final void changedSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1781301019")) {
                iSurgeon.surgeon$dispatch("1781301019", new Object[]{this});
                return;
            }
            EventCenter.b().d(EventBean.build(EventType.build("LoadHomeData", 102)));
            Intent intent = new Intent();
            intent.setAction(AddressCheckLogic.m.a());
            l2.a.b(this.a).d(intent);
        }
    }

    static {
        zg0.a.c("AeAddressCheck", new com.aliexpress.android.aeaicart.ui.a(3));
    }

    public static void a(String str, Map map) {
        Long lI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-81321328")) {
            iSurgeon.surgeon$dispatch("-81321328", new Object[]{str, map});
            return;
        }
        if (map.containsKey("checkInterval") && s.a((String) map.get("checkInterval"))) {
            String str2 = (String) map.get("checkInterval");
            long jLongValue = 86400000;
            if (str2 != null && (lI = kotlin.text.s.i(str2)) != null) {
                jLongValue = lI.longValue();
            }
            ib0.a.c().x("checkInterval", jLongValue);
        }
        if (map.containsKey("checkSaasCountries")) {
            ib0.a.c().A("checkSaasCountries", (String) map.get("checkSaasCountries"));
            String str3 = (String) map.get("checkSaasCountries");
            c = str3 == null ? null : w.M(str3, new String[]{","}, 0, 6);
        }
    }

    public final void b(@Nullable FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-102711574")) {
            iSurgeon.surgeon$dispatch("-102711574", new Object[]{this, fragmentActivity});
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        long jI = ib0.a.c().i("last_check_saas_timestamp", -1L);
        if (jI == -1 || System.currentTimeMillis() - jI >= b) {
            ib0.a.c().x("last_check_saas_timestamp", System.currentTimeMillis());
            AddressCheckLogic addressCheckLogic = new AddressCheckLogic(fragmentActivity, false, false, null, null, new a(fragmentActivity));
            fragmentActivity.getLifecycle().a(addressCheckLogic);
            addressCheckLogic.h();
        }
    }

    @Nullable
    public final List<String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624535918")) {
            return (List) iSurgeon.surgeon$dispatch("-624535918", new Object[]{this});
        }
        if (c == null) {
            String strN = ib0.a.c().n("checkSaasCountries", "RU,KZ,TM,GE,BY,AZ,AM,UZ,TJ,KG,MD");
            i.e(strN, "getInstance().getString(…ULT_CHECK_SAAS_COUNTRIES)");
            c = w.M(strN, new String[]{","}, 0, 6);
        }
        return c;
    }
}
