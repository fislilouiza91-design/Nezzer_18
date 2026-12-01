package com.aliexpress.android.placeorder.types.address;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.AutoFindAddressActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MailingAddressView implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String ADDRESS_TYPE_NORMAL = "residential";
    public static final String ADDRESS_TYPE_SELF_PICK_UP = "self_pickup_point";
    public static final String TYPE_SIGN_PICK_UP_NEW = "pickupNew";

    @Nullable
    @JSONField(name = "detailAddress")
    public String address;

    @Nullable
    @JSONField(name = "spareDetailAddress")
    public String address2;

    @Nullable
    public String addressType;

    @Nullable
    public String addressTypeName;

    @Nullable
    public String addressTypeSign;

    @Nullable
    public String city;

    @Nullable
    public String cityCode;

    @Nullable
    @JSONField(name = "cityLanguage")
    public String cityInLocalLanguage;

    @Nullable
    public String clickUrl;

    @Nullable
    public String companyName;

    @Nullable
    public String contactPerson;

    @Nullable
    @JSONField(name = CommonConstant.KEY_COUNTRY_CODE)
    public String country;

    @Nullable
    @JSONField(name = "country")
    public String countryName;

    @Nullable
    public String cpf;

    @Nullable
    public String deliveryPromotionTip;

    @Nullable
    public String email;

    @Nullable
    public String encryptCpf;

    @Nullable
    public String expressCode;

    @Nullable
    public String extra;
    public boolean hasSelfPickUpPoint;
    public boolean hidden;

    @JSONField(name = "relatedAddressId")
    public long houseAddressId;
    public long id;

    @Nullable
    public String locationDesc;

    @Nullable
    public String mobileAreaCode;

    @Nullable
    public String mobileNo;
    public boolean needFillEmail;
    public boolean needValidatePhoneNumber;

    @Nullable
    @JSONField(name = "divisionName")
    public String newAddress;

    @Nullable
    @JSONField(name = "phonePrefixCode")
    public String phoneCountry;

    @Nullable
    public String pickUpPointIcon;

    @Nullable
    public PickupInfo pickupInfo;

    @Nullable
    @JSONField(name = "state")
    public String province;

    @Nullable
    @JSONField(name = "stateCode")
    public String provinceCode;

    @Nullable
    @JSONField(name = "stateLanguage")
    public String provinceInLocalLanguage;

    @JSONField(name = "stationId")
    public long selfPickUpPointId;

    @Nullable
    public AddressTipBarVO tip;

    @Nullable
    @JSONField(name = AutoFindAddressActivity.INTENTEXTRA_ZIP)
    public String zipCode;

    public boolean isPickupPoint() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1886829558") ? ((Boolean) iSurgeon.surgeon$dispatch("1886829558", new Object[]{this})).booleanValue() : "self_pickup_point".equals(this.addressType);
    }

    public boolean isPolandPickup() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-940581150") ? ((Boolean) iSurgeon.surgeon$dispatch("-940581150", new Object[]{this})).booleanValue() : TYPE_SIGN_PICK_UP_NEW.equals(this.addressTypeSign);
    }
}
