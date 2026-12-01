package com.aliexpress.android.home.base.addresscheck;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.home.base.SaasComplianceDialog;
import com.aliexpress.android.home.base.ShipToConflictDialog;
import com.aliexpress.android.home.base.addresscheck.AddressCheckLogic;
import com.aliexpress.android.home.base.pojo.SassChecker;
import com.aliexpress.android.home.base.pojo.ShipToSwitch;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.home.service.ICheckAddressCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/home/base/addresscheck/AddressCheckLogic;", "Landroidx/lifecycle/i;", "Lcom/aliexpress/android/home/base/ShipToConflictDialog$a;", "Lcom/aliexpress/android/home/base/SaasComplianceDialog$a;", "a", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AddressCheckLogic implements i, ShipToConflictDialog.a, SaasComplianceDialog.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a m = new a();

    @NotNull
    public final FragmentActivity a;
    public final boolean b;
    public final boolean c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    @Nullable
    public final ICheckAddressCallback f;

    @Nullable
    public ShipToConflictDialog g;

    @Nullable
    public SaasComplianceDialog h;
    public boolean i;
    public boolean j;

    @Nullable
    public String k;

    @NotNull
    public final b l;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1283230027") ? (String) iSurgeon.surgeon$dispatch("1283230027", new Object[]{this}) : "home_ship_to_country_changed";
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-449194350")) {
                iSurgeon.surgeon$dispatch("-449194350", new Object[]{this});
                return;
            }
            ShareConstants.setIsAECodeDialogCanShow(true);
            ICheckAddressCallback iCheckAddressCallback = AddressCheckLogic.this.f;
            if (iCheckAddressCallback == null) {
                return;
            }
            iCheckAddressCallback.changedFail();
        }

        public final void b(boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "269215229")) {
                iSurgeon.surgeon$dispatch("269215229", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            AddressCheckLogic addressCheckLogic = AddressCheckLogic.this;
            boolean z2 = addressCheckLogic.b;
            if (!z2 || (z && z2 && addressCheckLogic.j)) {
                AddressCheckLogic.g(addressCheckLogic);
            }
            ShareConstants.setIsAECodeDialogCanShow(true);
            ICheckAddressCallback iCheckAddressCallback = addressCheckLogic.f;
            if (iCheckAddressCallback == null) {
                return;
            }
            iCheckAddressCallback.changedSuccess();
        }
    }

    public AddressCheckLogic(@NotNull FragmentActivity fragmentActivity, boolean z, boolean z2, @Nullable String str, @Nullable String str2, @Nullable ICheckAddressCallback iCheckAddressCallback) {
        kotlin.jvm.internal.i.f(fragmentActivity, "context");
        this.a = fragmentActivity;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
        this.f = iCheckAddressCallback;
        this.l = new b();
    }

    public static void e(AddressCheckLogic addressCheckLogic, String str, String str2, BusinessResult businessResult) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-300496158")) {
            iSurgeon.surgeon$dispatch("-300496158", new Object[]{addressCheckLogic, str, str2, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(addressCheckLogic, "this$0");
        kotlin.jvm.internal.i.f(str, "$shipToCountryCode");
        kotlin.jvm.internal.i.f(str2, "$addressCountryCode");
        int i = businessResult.mResultCode;
        b bVar = addressCheckLogic.l;
        if (i != 0 || !(businessResult.getData() instanceof SassChecker)) {
            ShareConstants.setIsAECodeDialogCanShow(true);
            bVar.b(false);
            return;
        }
        Object data = businessResult.getData();
        if (data == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.home.base.pojo.SassChecker");
        }
        SassChecker sassChecker = (SassChecker) data;
        if (!sassChecker.checkResult) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1343669994")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1343669994", new Object[]{addressCheckLogic, sassChecker})).booleanValue();
            } else {
                zBooleanValue = (TextUtils.isEmpty(sassChecker.alertTitle) || TextUtils.isEmpty(sassChecker.alertContentText) || TextUtils.isEmpty(sassChecker.alertAcceptText) || TextUtils.isEmpty(sassChecker.alertDenyText)) ? false : true;
            }
            if (zBooleanValue) {
                addressCheckLogic.j = true;
                if (addressCheckLogic.i || !addressCheckLogic.c) {
                    addressCheckLogic.i(str, str2, null);
                    return;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1854989598")) {
                    iSurgeon3.surgeon$dispatch("-1854989598", new Object[]{addressCheckLogic, sassChecker});
                    return;
                }
                addressCheckLogic.i = true;
                addressCheckLogic.g = new ShipToConflictDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("addressCheck", sassChecker);
                ShipToConflictDialog shipToConflictDialog = addressCheckLogic.g;
                if (shipToConflictDialog != null) {
                    shipToConflictDialog.setArguments(bundle);
                }
                ShipToConflictDialog shipToConflictDialog2 = addressCheckLogic.g;
                if (shipToConflictDialog2 != null) {
                    shipToConflictDialog2.H2(addressCheckLogic);
                }
                ShipToConflictDialog shipToConflictDialog3 = addressCheckLogic.g;
                if (shipToConflictDialog3 != null) {
                    shipToConflictDialog3.setCancelable(false);
                }
                ShipToConflictDialog shipToConflictDialog4 = addressCheckLogic.g;
                if (shipToConflictDialog4 != null) {
                    shipToConflictDialog4.G2(addressCheckLogic.b);
                }
                ShipToConflictDialog shipToConflictDialog5 = addressCheckLogic.g;
                if (shipToConflictDialog5 != null) {
                    shipToConflictDialog5.setStyle(1, 2131952583);
                }
                ShipToConflictDialog shipToConflictDialog6 = addressCheckLogic.g;
                if (shipToConflictDialog6 == null) {
                    return;
                }
                shipToConflictDialog6.show(addressCheckLogic.a.getSupportFragmentManager(), "shipToConflictDialog");
                return;
            }
        }
        bVar.b(false);
    }

    public static void f(Boolean bool, AddressCheckLogic addressCheckLogic, BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722426841")) {
            iSurgeon.surgeon$dispatch("-722426841", new Object[]{bool, addressCheckLogic, businessResult});
            return;
        }
        kotlin.jvm.internal.i.f(addressCheckLogic, "this$0");
        int i = businessResult.mResultCode;
        b bVar = addressCheckLogic.l;
        if (i != 0 || !(businessResult.getData() instanceof ShipToSwitch)) {
            bVar.b(false);
            return;
        }
        if (bool != null) {
            if (!bool.booleanValue()) {
                bVar.a();
                return;
            } else {
                addressCheckLogic.j();
                bVar.b(true);
                return;
            }
        }
        Object data = businessResult.getData();
        if (data == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.android.home.base.pojo.ShipToSwitch");
        }
        ShipToSwitch shipToSwitch = (ShipToSwitch) data;
        if (!shipToSwitch.model.popup) {
            addressCheckLogic.j();
            bVar.b(true);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1509281102")) {
            iSurgeon2.surgeon$dispatch("1509281102", new Object[]{addressCheckLogic, shipToSwitch});
            return;
        }
        addressCheckLogic.h = new SaasComplianceDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("shipToSwitch", shipToSwitch);
        SaasComplianceDialog saasComplianceDialog = addressCheckLogic.h;
        if (saasComplianceDialog != null) {
            saasComplianceDialog.setArguments(bundle);
        }
        SaasComplianceDialog saasComplianceDialog2 = addressCheckLogic.h;
        if (saasComplianceDialog2 != null) {
            saasComplianceDialog2.J2(addressCheckLogic);
        }
        SaasComplianceDialog saasComplianceDialog3 = addressCheckLogic.h;
        if (saasComplianceDialog3 != null) {
            saasComplianceDialog3.setCancelable(false);
        }
        SaasComplianceDialog saasComplianceDialog4 = addressCheckLogic.h;
        if (saasComplianceDialog4 != null) {
            saasComplianceDialog4.K2(addressCheckLogic.d);
        }
        SaasComplianceDialog saasComplianceDialog5 = addressCheckLogic.h;
        if (saasComplianceDialog5 != null) {
            saasComplianceDialog5.I2(addressCheckLogic.e);
        }
        SaasComplianceDialog saasComplianceDialog6 = addressCheckLogic.h;
        if (saasComplianceDialog6 != null) {
            saasComplianceDialog6.setStyle(1, 2131952583);
        }
        SaasComplianceDialog saasComplianceDialog7 = addressCheckLogic.h;
        if (saasComplianceDialog7 == null) {
            return;
        }
        saasComplianceDialog7.show(addressCheckLogic.a.getSupportFragmentManager(), "saasComplianceDialog");
    }

    public static final void g(AddressCheckLogic addressCheckLogic) {
        addressCheckLogic.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2095872937")) {
            iSurgeon.surgeon$dispatch("-2095872937", new Object[]{addressCheckLogic});
            return;
        }
        String str = addressCheckLogic.e;
        if (str == null) {
            str = addressCheckLogic.k;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        bb0.b.j().t();
        e.q().H(str);
        k.a().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        tg0.b.c().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
    }

    @Override // com.aliexpress.android.home.base.SaasComplianceDialog.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960768126")) {
            iSurgeon.surgeon$dispatch("960768126", new Object[]{this});
        } else {
            i(this.d, this.e, Boolean.TRUE);
        }
    }

    @Override // com.aliexpress.android.home.base.ShipToConflictDialog.a
    public final void b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1591794951")) {
            iSurgeon.surgeon$dispatch("-1591794951", new Object[]{this, str, str2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "shipToCountry");
        kotlin.jvm.internal.i.f(str2, "addressToCountry");
        this.k = str2;
        i(str, str2, null);
    }

    @Override // com.aliexpress.android.home.base.ShipToConflictDialog.a
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337057928")) {
            iSurgeon.surgeon$dispatch("337057928", new Object[]{this});
        } else {
            this.l.a();
        }
    }

    @Override // com.aliexpress.android.home.base.SaasComplianceDialog.a
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51943137")) {
            iSurgeon.surgeon$dispatch("51943137", new Object[]{this});
        } else {
            i(this.d, this.e, Boolean.FALSE);
        }
    }

    public final void h() {
        String str;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-68969032")) {
            iSurgeon.surgeon$dispatch("-68969032", new Object[]{this});
            return;
        }
        if (this.b) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-756528374")) {
                iSurgeon2.surgeon$dispatch("-756528374", new Object[]{this});
                return;
            }
            boolean zK = j61.a.b().k();
            b bVar = this.l;
            if (!zK) {
                bVar.b(false);
                return;
            }
            String str2 = this.d;
            if (str2 == null || (str = this.e) == null) {
                bVar.b(false);
                return;
            }
            List<String> listC = k40.b.a.c();
            Object obj = null;
            if (listC != null) {
                for (Object obj2 : listC) {
                    String str3 = (String) obj2;
                    if (str2.equals(str3) || str.equals(str3)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (String) obj;
            }
            if (obj == null) {
                bVar.b(false);
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1291199586")) {
                iSurgeon3.surgeon$dispatch("-1291199586", new Object[]{this, str2, str});
                return;
            }
            p40.a aVar = new p40.a();
            aVar.putRequest("shipToCountryCode", str2);
            aVar.putRequest("addressCountryCode", str);
            aVar.asyncRequest(new iu.a(i, this, str2, str));
        }
    }

    public final void i(String str, String str2, final Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1519056332")) {
            iSurgeon.surgeon$dispatch("1519056332", new Object[]{this, str, str2, bool});
            return;
        }
        p40.b bVar = new p40.b();
        bVar.putRequest("currentCountry", str);
        bVar.putRequest("toCountry", str2);
        if (bool != null) {
            bVar.putRequest("agreed", bool.booleanValue() ? "YES" : "NO");
        }
        bVar.asyncRequest(new b61.b() { // from class: k40.a
            public final void onBusinessResult(BusinessResult businessResult) {
                AddressCheckLogic.f(bool, this, businessResult);
            }
        });
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177777748")) {
            iSurgeon.surgeon$dispatch("1177777748", new Object[]{this});
            return;
        }
        HashMap map = new HashMap();
        map.put("sourceCountryCode", this.d);
        map.put("targetCountryCode", this.e);
        map.put("curTime", String.valueOf(System.currentTimeMillis()));
        ke.i.u("AEAddressSAASSwitchSuccess", map);
    }

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "971775024")) {
            iSurgeon.surgeon$dispatch("971775024", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1588714954")) {
            iSurgeon.surgeon$dispatch("-1588714954", new Object[]{this, xVar});
            return;
        }
        ShipToConflictDialog shipToConflictDialog = this.g;
        if ((shipToConflictDialog == null ? null : shipToConflictDialog.getDialog()) != null) {
            ShipToConflictDialog shipToConflictDialog2 = this.g;
            Dialog dialog = shipToConflictDialog2 == null ? null : shipToConflictDialog2.getDialog();
            kotlin.jvm.internal.i.c(dialog);
            if (dialog.isShowing()) {
                ShipToConflictDialog shipToConflictDialog3 = this.g;
                kotlin.jvm.internal.i.c(shipToConflictDialog3);
                shipToConflictDialog3.dismissAllowingStateLoss();
            }
        }
        this.g = null;
        SaasComplianceDialog saasComplianceDialog = this.h;
        if ((saasComplianceDialog == null ? null : saasComplianceDialog.getDialog()) != null) {
            SaasComplianceDialog saasComplianceDialog2 = this.h;
            Dialog dialog2 = saasComplianceDialog2 == null ? null : saasComplianceDialog2.getDialog();
            kotlin.jvm.internal.i.c(dialog2);
            if (dialog2.isShowing()) {
                SaasComplianceDialog saasComplianceDialog3 = this.h;
                kotlin.jvm.internal.i.c(saasComplianceDialog3);
                saasComplianceDialog3.dismissAllowingStateLoss();
            }
        }
        this.h = null;
    }

    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184228914")) {
            iSurgeon.surgeon$dispatch("184228914", new Object[]{this, xVar});
        }
    }

    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61757089")) {
            iSurgeon.surgeon$dispatch("61757089", new Object[]{this, xVar});
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1162901090")) {
            iSurgeon.surgeon$dispatch("-1162901090", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1365369418")) {
            iSurgeon.surgeon$dispatch("-1365369418", new Object[]{this, xVar});
        }
    }
}
