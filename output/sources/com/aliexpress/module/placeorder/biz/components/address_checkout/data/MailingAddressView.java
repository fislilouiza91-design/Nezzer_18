package com.aliexpress.module.placeorder.biz.components.address_checkout.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.aliexpress.module.placeorder.biz.components.product_item.data.Product;
import com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.data.PickupInfo;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MailingAddressView implements Serializable {
    public static final String ADDRESS_TYPE_NORMAL = "residential";
    public static final String ADDRESS_TYPE_SELF_PICK_UP = "self_pickup_point";

    @JSONField(name = "detailAddress")
    @Nullable
    public String address;

    @JSONField(name = "spareDetailAddress")
    @Nullable
    public String address2;

    @Nullable
    public String addressType;
    public String addressTypeName;

    @JSONField(name = "addressTypeSign")
    @Nullable
    public String addressTypeSign;

    @Nullable
    public String city;

    @Nullable
    public String cityCode;

    @JSONField(name = "cityLanguage")
    @Nullable
    public String cityInLocalLanguage;

    @JSONField(name = "clickUrl")
    @Nullable
    public String clickUrl;

    @Nullable
    public String companyName;

    @Nullable
    public String contactPerson;

    @JSONField(name = CommonConstant.KEY_COUNTRY_CODE)
    public String country;

    @JSONField(name = "country")
    public String countryName;
    public String cpf;
    public String deliveryPromotionTip;

    @Nullable
    public String email;
    public String encryptCpf;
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
    public String mobileNo;
    public boolean needFillEmail;
    public boolean needValidatePhoneNumber;

    @JSONField(name = "divisionName")
    @Nullable
    public String newAddress;

    @JSONField(name = "phonePrefixCode")
    @Nullable
    public String phoneCountry;
    public String pickUpPointIcon;

    @Nullable
    public PickupInfo pickupInfo;

    @Nullable
    public List<Product> products;

    @JSONField(name = "state")
    public String province;

    @JSONField(name = "stateCode")
    public String provinceCode;

    @JSONField(name = "stateLanguage")
    @Nullable
    public String provinceInLocalLanguage;

    @JSONField(alternateNames = {"relatedItems"}, name = "relatedProducts")
    public String relatedProducts;

    @JSONField(name = "stationId")
    public long selfPickUpPointId;
    public String sellerId;

    @JSONField(name = "tip")
    @Nullable
    public AddressTipBarVO tip;

    @Nullable
    public String zip;
}
