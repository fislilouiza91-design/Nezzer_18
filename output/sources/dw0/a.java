package dw0;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.components.address_checkout.data.MailingAddressView;
import com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.data.ShippingDeliveryData;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nShippingViewDataConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShippingViewDataConvert.kt\ncom/aliexpress/module/placeorder/biz/components_v2/address_checkout2/data/ShippingViewDataConvert\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f51645a = new a();

    @Nullable
    public final ShippingDeliveryData a(@Nullable MailingAddressView mailingAddressView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1734635457")) {
            return (ShippingDeliveryData) iSurgeon.surgeon$dispatch("1734635457", new Object[]{this, mailingAddressView});
        }
        ShippingDeliveryData shippingDeliveryData = new ShippingDeliveryData();
        a aVar = f51645a;
        String str = mailingAddressView.addressType;
        if (str == null) {
            str = "";
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "260052999")) {
            iSurgeon2.surgeon$dispatch("260052999", new Object[]{aVar, str, shippingDeliveryData});
        } else {
            int iHashCode = str.hashCode();
            if (iHashCode != 489368233) {
                if (iHashCode != 699961955) {
                    if (iHashCode == 1953017134 && str.equals("pick_up_address")) {
                        shippingDeliveryData.setShippingAddressTitle("Pick up Address");
                    }
                } else if (str.equals("shipping_address")) {
                    shippingDeliveryData.setShippingAddressTitle("Shipping Address");
                }
            } else if (str.equals("delivery_address")) {
                shippingDeliveryData.setShippingAddressTitle("Deliver to an Address");
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "820840941")) {
            iSurgeon3.surgeon$dispatch("820840941", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
        } else {
            String str2 = mailingAddressView.companyName;
            if (str2 != null) {
                shippingDeliveryData.setContactPersonOrCompany(str2);
            } else {
                shippingDeliveryData.setContactPersonOrCompany(mailingAddressView.contactPerson);
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-167320330")) {
            iSurgeon4.surgeon$dispatch("-167320330", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
        } else if (TextUtils.isEmpty(mailingAddressView.phoneCountry)) {
            shippingDeliveryData.setPrefixAndMobileNumber(mailingAddressView.mobileNo);
        } else {
            shippingDeliveryData.setPrefixAndMobileNumber(mailingAddressView.phoneCountry + ' ' + mailingAddressView.mobileNo);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1986838038")) {
            iSurgeon5.surgeon$dispatch("-1986838038", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
        } else {
            shippingDeliveryData.setEmail(mailingAddressView.email);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1404328382")) {
            iSurgeon6.surgeon$dispatch("1404328382", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
        } else {
            String str3 = mailingAddressView.address;
            StringBuilder sb2 = str3 != null ? new StringBuilder(str3) : null;
            String str4 = mailingAddressView.address2;
            if (!TextUtils.isEmpty(str4) && sb2 != null) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
                sb2.append(str4);
            }
            shippingDeliveryData.setAddressDetailStreet(sb2 != null ? sb2.toString() : null);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-667542415")) {
            iSurgeon7.surgeon$dispatch("-667542415", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
        } else {
            StringBuilder sb3 = new StringBuilder();
            String str5 = mailingAddressView.newAddress;
            if (str5 == null || str5.length() == 0) {
                String str6 = mailingAddressView.cityInLocalLanguage;
                if (TextUtils.isEmpty(str6)) {
                    str6 = mailingAddressView.city;
                }
                sb3.append(str6);
                String str7 = mailingAddressView.provinceInLocalLanguage;
                sb3.append(AVFSCacheConstants.COMMA_SEP);
                if (TextUtils.isEmpty(str7)) {
                    str7 = mailingAddressView.province;
                }
                sb3.append(str7);
            } else {
                sb3.append(mailingAddressView.newAddress);
            }
            sb3.append(AVFSCacheConstants.COMMA_SEP);
            sb3.append(mailingAddressView.countryName);
            sb3.append(AVFSCacheConstants.COMMA_SEP);
            sb3.append(mailingAddressView.zip);
            shippingDeliveryData.setAddressDetailProvince(sb3.toString());
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-529123536")) {
            iSurgeon8.surgeon$dispatch("-529123536", new Object[]{aVar, mailingAddressView, shippingDeliveryData});
            return shippingDeliveryData;
        }
        shippingDeliveryData.setLocationDesc(mailingAddressView.locationDesc);
        return shippingDeliveryData;
    }
}
