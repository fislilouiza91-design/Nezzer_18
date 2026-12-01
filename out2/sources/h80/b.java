package h80;

import aa0.z0;
import android.app.Activity;
import android.os.Bundle;
import androidx.credentials.d1;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.address.AddressData;
import com.aliexpress.android.placeorder.types.address.AddressTipBarVO;
import com.aliexpress.android.placeorder.types.address.MailingAddressView;
import com.aliexpress.android.placeorder.usecase.floors.AddressUseCase;
import com.aliexpress.android.placeorder.viewmodel.g;
import com.aliexpress.android.placeorder.viewmodel.i;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.pojo.City;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.nav.Nav;
import d80.c;
import d80.h;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.f;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import tg0.k;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0129b g = new C0129b();

    @NotNull
    public final AddressData d;

    @Nullable
    public final MailingAddressView e;

    @Nullable
    public AddressUseCase f;

    public static abstract class a {

        /* JADX INFO: renamed from: h80.b$a$a, reason: collision with other inner class name */
        public static final class C0127a extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public C0127a(@NotNull String str) {
                kotlin.jvm.internal.i.f(str, "features");
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "288639634") ? (String) iSurgeon.surgeon$dispatch("288639634", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1072754250")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("1072754250", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0127a) && kotlin.jvm.internal.i.a(this.a, ((C0127a) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "891729409") ? ((Integer) iSurgeon.surgeon$dispatch("891729409", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "7319587") ? (String) iSurgeon.surgeon$dispatch("7319587", new Object[]{this}) : z0.b(new StringBuilder("AddAddress(features="), this.a, ')');
            }
        }

        /* JADX INFO: renamed from: h80.b$a$b, reason: collision with other inner class name */
        public static final class C0128b extends a {

            @NotNull
            public static final C0128b a = new C0128b();
        }

        public static final class c extends a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String a;

            public c(@NotNull String str) {
                this.a = str;
            }

            @NotNull
            public final String a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1136787478") ? (String) iSurgeon.surgeon$dispatch("-1136787478", new Object[]{this}) : this.a;
            }

            public final boolean equals(@Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1589547517")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1589547517", new Object[]{this, obj})).booleanValue();
                }
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && kotlin.jvm.internal.i.a(this.a, ((c) obj).a);
            }

            public final int hashCode() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-973617222") ? ((Integer) iSurgeon.surgeon$dispatch("-973617222", new Object[]{this})).intValue() : this.a.hashCode();
            }

            @NotNull
            public final String toString() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-919656566") ? (String) iSurgeon.surgeon$dispatch("-919656566", new Object[]{this}) : z0.b(new StringBuilder("EditAddress(fromScene="), this.a, ')');
            }
        }

        public static final class d extends a {

            @NotNull
            public static final d a = new d();
        }
    }

    /* JADX INFO: renamed from: h80.b$b, reason: collision with other inner class name */
    public static final class C0129b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public final String a(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1073107588")) {
                return (String) iSurgeon.surgeon$dispatch("-1073107588", new Object[]{this, str});
            }
            kotlin.jvm.internal.i.f(str, "features");
            if (str.length() > 0) {
                return str;
            }
            return null;
        }

        @NotNull
        public final a b(@Nullable Long l, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1843268135")) {
                return (a) iSurgeon.surgeon$dispatch("-1843268135", new Object[]{this, str, str2, str3, l});
            }
            kotlin.jvm.internal.i.f(str, "type");
            kotlin.jvm.internal.i.f(str2, "features");
            kotlin.jvm.internal.i.f(str3, "fromScene");
            int iHashCode = str.hashCode();
            if (iHashCode != 3108362) {
                if (iHashCode != 12367460) {
                    if (iHashCode == 2114501866 && str.equals("switchOrAdd")) {
                        return (l == null || l.longValue() == 0) ? new a.C0127a(InitSecurityBridge.BLANK_STRING) : a.C0128b.a;
                    }
                } else if (str.equals("addWithFeatures")) {
                    return new a.C0127a(str2);
                }
            } else if (str.equals("edit")) {
                if (str3.length() == 0) {
                    str3 = "placeorderAddressDialog";
                }
                return new a.c(str3);
            }
            return a.d.a;
        }
    }

    public b(@NotNull IGalaxyComponent iGalaxyComponent, @NotNull AddressData addressData) {
        super(iGalaxyComponent);
        this.d = addressData;
        this.e = addressData.currentAddress();
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        AddressUseCase addressUseCase;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129422868")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1129422868", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        boolean z = aVar instanceof e80.a.C0106a;
        MailingAddressView mailingAddressView = this.e;
        if (z) {
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-244250917")) {
                iSurgeon2.surgeon$dispatch("-244250917", new Object[]{this, c0106a});
                return false;
            }
            int iB = c0106a.b();
            if (iB == 20001) {
                AddressUseCase addressUseCase2 = this.f;
                if (addressUseCase2 != null) {
                    addressUseCase2.c(c0106a.c(), c0106a.a(), mailingAddressView);
                    return false;
                }
            } else if (iB == 20002) {
                AddressUseCase addressUseCase3 = this.f;
                if (addressUseCase3 != null) {
                    addressUseCase3.b(c0106a.c(), c0106a.a(), mailingAddressView);
                    return false;
                }
            } else if (iB == 70001 && c0106a.c() == -1 && (addressUseCase = this.f) != null) {
                addressUseCase.d();
                return false;
            }
        } else if (aVar instanceof e80.a.b) {
            e80.a.b bVar = (e80.a.b) aVar;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-236992285")) {
                iSurgeon3.surgeon$dispatch("-236992285", new Object[]{this, bVar});
                return false;
            }
            if (!b1()) {
                a aVarB = g.b(mailingAddressView != null ? Long.valueOf(mailingAddressView.id) : null, bVar.c(), bVar.a(), bVar.b());
                if (aVarB instanceof a.C0127a) {
                    c1(((a.C0127a) aVarB).a());
                    return false;
                }
                if (aVarB instanceof a.c) {
                    d1(((a.c) aVarB).a());
                    return false;
                }
                if (kotlin.jvm.internal.i.a(aVarB, a.C0128b.a)) {
                    g1();
                    return false;
                }
                kotlin.jvm.internal.i.a(aVarB, a.d.a);
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1138338955")) {
            iSurgeon.surgeon$dispatch("-1138338955", new Object[]{this, gVar});
            return;
        }
        this.f = new AddressUseCase(getData(), gVar);
        MailingAddressView mailingAddressView = this.e;
        if (mailingAddressView != null && mailingAddressView.id != 0) {
            gVar.a().J(mailingAddressView);
        }
        h hVarA = gVar.a();
        AddressUseCase addressUseCase = this.f;
        hVarA.g0(addressUseCase != null ? addressUseCase.e() : false);
        if (V0()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2117818466")) {
            iSurgeon2.surgeon$dispatch("-2117818466", new Object[]{this, gVar});
        } else {
            String str = this.d.toastString;
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    gVar.b().a(new e80.a.m(str));
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "834822316")) {
            iSurgeon3.surgeon$dispatch("834822316", new Object[]{this});
            return;
        }
        if (mailingAddressView == null) {
            return;
        }
        String strG = e.q().g();
        Province provinceB = k.a().b();
        String str2 = provinceB != null ? provinceB.code : null;
        City cityA = tg0.b.c().a();
        String str3 = cityA != null ? cityA.code : null;
        if (kotlin.jvm.internal.i.a(strG, mailingAddressView.country) && kotlin.jvm.internal.i.a(str2, mailingAddressView.provinceCode) && kotlin.jvm.internal.i.a(str3, mailingAddressView.cityCode)) {
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("shipToCountry", strG);
        Province provinceB2 = k.a().b();
        linkedHashMapC.put("shipToState", provinceB2 != null ? provinceB2.name : null);
        linkedHashMapC.put("shipToStateCode", str2);
        City cityA2 = tg0.b.c().a();
        linkedHashMapC.put("shipToCity", cityA2 != null ? cityA2.name : null);
        linkedHashMapC.put("shipToCityCode", str3);
        linkedHashMapC.put("addressId", String.valueOf(mailingAddressView.id));
        linkedHashMapC.put("addressCountry", mailingAddressView.country);
        linkedHashMapC.put("addressState", mailingAddressView.province);
        linkedHashMapC.put("addressStateCode", mailingAddressView.provinceCode);
        linkedHashMapC.put("addressCity", mailingAddressView.city);
        linkedHashMapC.put("addressCityCode", mailingAddressView.cityCode);
        ke.i.u("DiffBetweenShipToAndUserAddress", linkedHashMapC);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105075129") ? (c) iSurgeon.surgeon$dispatch("-2105075129", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final c Z0(boolean z) {
        Map<String, Object> mapT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923267599")) {
            return (c) iSurgeon.surgeon$dispatch("923267599", new Object[]{this, Boolean.valueOf(z)});
        }
        MailingAddressView mailingAddressView = this.e;
        if (mailingAddressView != null && mailingAddressView.id != 0) {
            if (!mailingAddressView.needFillEmail) {
                return c.b.a;
            }
            if (z) {
                g1();
            }
            return new c.a("ADDRESS_EMAIL_IS_NULL_CLIENT");
        }
        h hVarU0 = U0();
        Object obj = (hVarU0 == null || (mapT = hVarU0.t()) == null) ? null : mapT.get("user_agree");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (!(bool != null ? bool.booleanValue() : true)) {
            return c.b.a;
        }
        if (z) {
            c1(InitSecurityBridge.BLANK_STRING);
        }
        return new c.a("ADDRESS_ID_IS_NULL_CLIENT");
    }

    @Nullable
    public final MailingAddressView a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1930604752") ? (MailingAddressView) iSurgeon.surgeon$dispatch("-1930604752", new Object[]{this}) : this.e;
    }

    public final boolean b1() {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1047501377")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1047501377", new Object[]{this})).booleanValue();
        }
        h hVarU0 = U0();
        if (hVarU0 != null && hVarU0.z()) {
            z = true;
        }
        return !z;
    }

    public final void c1(String str) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "557040487")) {
            iSurgeon.surgeon$dispatch("557040487", new Object[]{this, str});
            return;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("targetLang", this.d.targetAddressLanguage);
        AddressUseCase addressUseCase = this.f;
        if (addressUseCase != null && addressUseCase.e()) {
            z = true;
        }
        bundle.putBoolean("isShowPassportForm", z);
        bundle.putBoolean("isFromOrder", true);
        String strA = g.a(str);
        if (strA != null) {
            bundle.putString("features", strA);
        }
        Nav.d(fragmentActivity).c(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL).C(bundle).z("https://ilogisticsaddress.aliexpress.com/addaddress.htm");
    }

    public final void d1(String str) {
        MailingAddressView mailingAddressView;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1250226822")) {
            iSurgeon.surgeon$dispatch("-1250226822", new Object[]{this, str});
            return;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (mailingAddressView = this.e) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("targetLang", this.d.targetAddressLanguage);
        AddressUseCase addressUseCase = this.f;
        if (addressUseCase != null && addressUseCase.e()) {
            z = true;
        }
        bundle.putBoolean("isShowPassportForm", z);
        bundle.putBoolean("isFromOrder", true);
        bundle.putString("features", mailingAddressView.extra);
        bundle.putString("fromScene", str);
        if (mailingAddressView.isPickupPoint()) {
            bundle.putString("selAddressId", String.valueOf(mailingAddressView.houseAddressId));
            bundle.putString("selfPickUpAddressId", String.valueOf(mailingAddressView.id));
        } else {
            bundle.putString("selAddressId", String.valueOf(mailingAddressView.id));
        }
        Nav.d(fragmentActivity).c(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_USER_INFO_FAILED_TOKEN_IS_NULL).C(bundle).z("https://ilogisticsaddress.aliexpress.com/addaddress.htm");
    }

    public final void e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1953518404")) {
            iSurgeon.surgeon$dispatch("-1953518404", new Object[]{this});
        } else {
            if (this.d.disableUpdate || b1()) {
                return;
            }
            c1(InitSecurityBridge.BLANK_STRING);
            h1();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f1(@NotNull AddressTipBarVO addressTipBarVO) {
        String str;
        String str2;
        g gVarT0;
        d80.g gVarB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-718570561")) {
            iSurgeon.surgeon$dispatch("-718570561", new Object[]{this, addressTipBarVO});
            return;
        }
        if (b1()) {
            return;
        }
        g gVarT1 = T0();
        Activity activity = gVarT1 != null ? gVarT1.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null || (str = addressTipBarVO.actionType) == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1377524046:
                if (str.equals(DialogData.ActionBtn.ADDRESS_LIST)) {
                    g1();
                    return;
                }
                return;
            case -1332085432:
                if (str.equals("dialog") && (str2 = addressTipBarVO.actionValue) != null) {
                    try {
                        DialogData dialogData = (DialogData) JSON.parseObject(str2, DialogData.class);
                        if (dialogData != null && (gVarT0 = T0()) != null && (gVarB = gVarT0.b()) != null) {
                            gVarB.a(new e80.a.l(dialogData));
                        }
                        Result.constructor-impl(l.a);
                        return;
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                        return;
                    }
                }
                return;
            case -1219682917:
                if (!str.equals(DialogData.ActionBtn.ADDR_EDIT)) {
                    return;
                }
                break;
            case 116079:
                if (str.equals(DialogData.ActionBtn.ACTION_URL)) {
                    Nav navD = Nav.d(fragmentActivity);
                    String str3 = addressTipBarVO.actionValue;
                    if (str3 == null) {
                        return;
                    }
                    navD.z(str3);
                    return;
                }
                return;
            case 879773722:
                if (!str.equals(DialogData.ActionBtn.ADDR_UPDATE)) {
                    return;
                }
                break;
            default:
                return;
        }
        d1("placeorderAddressTip");
    }

    public final void g1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-919767888")) {
            iSurgeon.surgeon$dispatch("-919767888", new Object[]{this});
            return;
        }
        AddressData addressData = this.d;
        if (addressData.disableUpdate || b1()) {
            return;
        }
        MailingAddressView mailingAddressView = this.e;
        if (mailingAddressView == null || (str = mailingAddressView.clickUrl) == null || str.length() <= 0) {
            str = null;
        }
        g gVarT0 = T0();
        Activity activity = gVarT0 != null ? gVarT0.getActivity() : null;
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        h1();
        if (str == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isFromOrder", true);
            bundle.putString("targetLang", addressData.targetAddressLanguage);
            AddressUseCase addressUseCase = this.f;
            bundle.putBoolean("isShowPassportForm", addressUseCase != null && addressUseCase.e());
            bundle.putBoolean("hasSelfPickUpPoint", false);
            bundle.putBoolean("isDisableEditAndDelete", true);
            Nav.d(fragmentActivity).c(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_FAILED).C(bundle).z("https://ilogisticsaddress.aliexpress.com/addressList.htm");
            return;
        }
        StringBuilder sb = new StringBuilder("&isShowPassportForm=");
        AddressUseCase addressUseCase2 = this.f;
        sb.append(addressUseCase2 != null ? Boolean.valueOf(addressUseCase2.e()) : null);
        String string = sb.toString();
        Nav.d(fragmentActivity).c(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_FAILED).z(str + string);
    }

    public final void h1() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543056079")) {
            iSurgeon.surgeon$dispatch("543056079", new Object[]{this});
            return;
        }
        g gVarT0 = T0();
        f fVarE = gVarT0 != null ? gVarT0.e() : null;
        f fVar = fVarE != null ? fVarE : null;
        if (fVar == null) {
            return;
        }
        String page = fVar.getPage();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MailingAddressView mailingAddressView = this.e;
        if (mailingAddressView != null && (str = mailingAddressView.addressType) != null) {
            linkedHashMap.put("addressType", str);
        }
        l lVar = l.a;
        ke.i.H(page, "AddressClick", "PlaceOrder", linkedHashMap);
    }
}
