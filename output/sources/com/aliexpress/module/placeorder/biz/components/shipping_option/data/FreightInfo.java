package com.aliexpress.module.placeorder.biz.components.shipping_option.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.pojo.DisplayAtmosphere;
import com.aliexpress.module.placeorder.biz.pojo.TagContainer;
import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class FreightInfo implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "chosen")
    private boolean choson;

    @Nullable
    private String code;

    @Nullable
    public String companyText;

    @Nullable
    private String deliveryDate;

    @Nullable
    private String deliveryDateShort;

    @Nullable
    private String deliveryDateText;

    @Nullable
    public String deliveryText;

    @Nullable
    private DisplayAtmosphere displayAtmosphere;

    @Nullable
    private String displayName;
    private boolean freeShipping;

    @Nullable
    private String freightBrandMindStr;

    @Nullable
    private String freightCost;

    @Nullable
    private TagContainer iconTagContainer;

    @Nullable
    private String mergeOrderDisplayName;

    @Nullable
    private String mergeOrderIconMobile;

    @Nullable
    private String serviceName;

    @Nullable
    private String shippingCostContent;

    @Nullable
    private String shippingCostTitle;

    @Nullable
    private String shippingFeeColor;

    @Nullable
    private String shippingUTParams;

    @JSONField(name = "newShipping")
    @Nullable
    private Boolean usingNewDxShipping;

    @Nullable
    public String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "497812159") ? (String) iSurgeon.surgeon$dispatch("497812159", new Object[]{this}) : this.code;
    }

    @Nullable
    public String getDeliveryDate() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1103759124") ? (String) iSurgeon.surgeon$dispatch("1103759124", new Object[]{this}) : this.deliveryDate;
    }

    @Nullable
    public String getDeliveryDateShort() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-425734018") ? (String) iSurgeon.surgeon$dispatch("-425734018", new Object[]{this}) : this.deliveryDateShort;
    }

    @Nullable
    public String getDeliveryDateText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-278967455") ? (String) iSurgeon.surgeon$dispatch("-278967455", new Object[]{this}) : this.deliveryDateText;
    }

    @Nullable
    public DisplayAtmosphere getDisplayAtmosphere() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1604330336") ? (DisplayAtmosphere) iSurgeon.surgeon$dispatch("1604330336", new Object[]{this}) : this.displayAtmosphere;
    }

    @Nullable
    public String getDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1382597039") ? (String) iSurgeon.surgeon$dispatch("-1382597039", new Object[]{this}) : this.displayName;
    }

    @Nullable
    public String getFreightBrandMindStr() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "271017407") ? (String) iSurgeon.surgeon$dispatch("271017407", new Object[]{this}) : this.freightBrandMindStr;
    }

    @Nullable
    public String getFreightCost() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2106430996") ? (String) iSurgeon.surgeon$dispatch("2106430996", new Object[]{this}) : this.freightCost;
    }

    @Nullable
    public TagContainer getIconTagContainer() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1622249621") ? (TagContainer) iSurgeon.surgeon$dispatch("1622249621", new Object[]{this}) : this.iconTagContainer;
    }

    @Nullable
    public String getMergeOrderDisplayName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "225539643") ? (String) iSurgeon.surgeon$dispatch("225539643", new Object[]{this}) : this.mergeOrderDisplayName;
    }

    @Nullable
    public String getMergeOrderIconMobile() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-919052829") ? (String) iSurgeon.surgeon$dispatch("-919052829", new Object[]{this}) : this.mergeOrderIconMobile;
    }

    @Nullable
    public String getServiceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1679295300") ? (String) iSurgeon.surgeon$dispatch("1679295300", new Object[]{this}) : this.serviceName;
    }

    @Nullable
    public String getShippingCostContent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1357126082") ? (String) iSurgeon.surgeon$dispatch("1357126082", new Object[]{this}) : this.shippingCostContent;
    }

    @Nullable
    public String getShippingCostTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1559443039") ? (String) iSurgeon.surgeon$dispatch("-1559443039", new Object[]{this}) : this.shippingCostTitle;
    }

    @Nullable
    public String getShippingFeeColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-910847331") ? (String) iSurgeon.surgeon$dispatch("-910847331", new Object[]{this}) : this.shippingFeeColor;
    }

    @Nullable
    public String getShippingUTParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "836284421") ? (String) iSurgeon.surgeon$dispatch("836284421", new Object[]{this}) : this.shippingUTParams;
    }

    @Nullable
    public Boolean getUsingNewDxShipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1718421517") ? (Boolean) iSurgeon.surgeon$dispatch("1718421517", new Object[]{this}) : this.usingNewDxShipping;
    }

    public boolean isChoson() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1875024936") ? ((Boolean) iSurgeon.surgeon$dispatch("-1875024936", new Object[]{this})).booleanValue() : this.choson;
    }

    public boolean isFreeShipping() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "878369222") ? ((Boolean) iSurgeon.surgeon$dispatch("878369222", new Object[]{this})).booleanValue() : this.freeShipping;
    }

    public void setChoson(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194858374")) {
            iSurgeon.surgeon$dispatch("-1194858374", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.choson = z12;
        }
    }

    public void setCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040449025")) {
            iSurgeon.surgeon$dispatch("-2040449025", new Object[]{this, str});
        } else {
            this.code = str;
        }
    }

    public void setDeliveryDate(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "254675530")) {
            iSurgeon.surgeon$dispatch("254675530", new Object[]{this, str});
        } else {
            this.deliveryDate = str;
        }
    }

    public void setDeliveryDateShort(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698142136")) {
            iSurgeon.surgeon$dispatch("698142136", new Object[]{this, str});
        } else {
            this.deliveryDateShort = str;
        }
    }

    public void setDeliveryDateText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1229851235")) {
            iSurgeon.surgeon$dispatch("-1229851235", new Object[]{this, str});
        } else {
            this.deliveryDateText = str;
        }
    }

    public void setDisplayAtmosphere(@Nullable DisplayAtmosphere displayAtmosphere) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87869132")) {
            iSurgeon.surgeon$dispatch("-87869132", new Object[]{this, displayAtmosphere});
        } else {
            this.displayAtmosphere = displayAtmosphere;
        }
    }

    public void setDisplayName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2084180805")) {
            iSurgeon.surgeon$dispatch("2084180805", new Object[]{this, str});
        } else {
            this.displayName = str;
        }
    }

    public void setFreeShipping(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-635401012")) {
            iSurgeon.surgeon$dispatch("-635401012", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.freeShipping = z12;
        }
    }

    public void setFreightBrandMindStr(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1486294423")) {
            iSurgeon.surgeon$dispatch("1486294423", new Object[]{this, str});
        } else {
            this.freightBrandMindStr = str;
        }
    }

    public void setFreightCost(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425099806")) {
            iSurgeon.surgeon$dispatch("-1425099806", new Object[]{this, str});
        } else {
            this.freightCost = str;
        }
    }

    public void setIconTagContainer(@Nullable TagContainer tagContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "330480975")) {
            iSurgeon.surgeon$dispatch("330480975", new Object[]{this, tagContainer});
        } else {
            this.iconTagContainer = tagContainer;
        }
    }

    public void setMergeOrderDisplayName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2063140453")) {
            iSurgeon.surgeon$dispatch("-2063140453", new Object[]{this, str});
        } else {
            this.mergeOrderDisplayName = str;
        }
    }

    public void setMergeOrderIconMobile(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "631822683")) {
            iSurgeon.surgeon$dispatch("631822683", new Object[]{this, str});
        } else {
            this.mergeOrderIconMobile = str;
        }
    }

    public void setServiceName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1781404494")) {
            iSurgeon.surgeon$dispatch("-1781404494", new Object[]{this, str});
        } else {
            this.serviceName = str;
        }
    }

    public void setShippingCostContent(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "795924980")) {
            iSurgeon.surgeon$dispatch("795924980", new Object[]{this, str});
        } else {
            this.shippingCostContent = str;
        }
    }

    public void setShippingCostTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87099147")) {
            iSurgeon.surgeon$dispatch("-87099147", new Object[]{this, str});
        } else {
            this.shippingCostTitle = str;
        }
    }

    public void setShippingFeeColor(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "656709089")) {
            iSurgeon.surgeon$dispatch("656709089", new Object[]{this, str});
        } else {
            this.shippingFeeColor = str;
        }
    }

    public void setShippingUTParams(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016781447")) {
            iSurgeon.surgeon$dispatch("-1016781447", new Object[]{this, str});
        } else {
            this.shippingUTParams = str;
        }
    }

    public void setUsingNewDxShipping(@Nullable Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-858006583")) {
            iSurgeon.surgeon$dispatch("-858006583", new Object[]{this, bool});
        } else {
            this.usingNewDxShipping = bool;
        }
    }
}
