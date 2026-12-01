package com.aliexpress.module.placeorder.biz.components_v2.shipping_method2.data;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.placeorder.biz.pojo.CssStyle;
import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class AddressType implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private Long addressId;

    @Nullable
    private String addressTypeSign;

    @Nullable
    public Boolean disable;
    public Note note;

    @Nullable
    private String pickUpPointIcon;

    @Nullable
    private String shippingMethod;

    @Nullable
    private TipData tip;

    @JSONField(alternateNames = {"titleDesc"}, name = "titleDescription")
    @Nullable
    private String titleDescription;

    @Nullable
    private String type;

    public static final class Note implements Serializable {

        @Nullable
        public String bgColor;

        @Nullable
        public List<String> itemImgs;

        @Nullable
        public String richText;
    }

    public static final class TipData implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private CssStyle css;

        @Nullable
        private String icon;

        @Nullable
        private String text;

        @Nullable
        public final CssStyle getCss() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1475890342") ? (CssStyle) iSurgeon.surgeon$dispatch("1475890342", new Object[]{this}) : this.css;
        }

        @Nullable
        public final String getIcon() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2077486200") ? (String) iSurgeon.surgeon$dispatch("-2077486200", new Object[]{this}) : this.icon;
        }

        @Nullable
        public final String getText() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-219563460") ? (String) iSurgeon.surgeon$dispatch("-219563460", new Object[]{this}) : this.text;
        }

        public final void setCss(@Nullable CssStyle cssStyle) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1963709704")) {
                iSurgeon.surgeon$dispatch("1963709704", new Object[]{this, cssStyle});
            } else {
                this.css = cssStyle;
            }
        }

        public final void setIcon(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-270319530")) {
                iSurgeon.surgeon$dispatch("-270319530", new Object[]{this, str});
            } else {
                this.icon = str;
            }
        }

        public final void setText(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1490710562")) {
                iSurgeon.surgeon$dispatch("1490710562", new Object[]{this, str});
            } else {
                this.text = str;
            }
        }
    }

    @Nullable
    public Long getAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-315708662") ? (Long) iSurgeon.surgeon$dispatch("-315708662", new Object[]{this}) : this.addressId;
    }

    @Nullable
    public String getAddressTypeSign() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1738350831") ? (String) iSurgeon.surgeon$dispatch("-1738350831", new Object[]{this}) : this.addressTypeSign;
    }

    @Nullable
    public String getPickUpPointIcon() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-836898605") ? (String) iSurgeon.surgeon$dispatch("-836898605", new Object[]{this}) : this.pickUpPointIcon;
    }

    @Nullable
    public String getShippingMethod() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1257753473") ? (String) iSurgeon.surgeon$dispatch("-1257753473", new Object[]{this}) : this.shippingMethod;
    }

    @Nullable
    public TipData getTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "642165799") ? (TipData) iSurgeon.surgeon$dispatch("642165799", new Object[]{this}) : this.tip;
    }

    @Nullable
    public String getTitleDescription() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1639232236") ? (String) iSurgeon.surgeon$dispatch("-1639232236", new Object[]{this}) : this.titleDescription;
    }

    @Nullable
    public String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1048444342") ? (String) iSurgeon.surgeon$dispatch("-1048444342", new Object[]{this}) : this.type;
    }

    public void setAddressId(@Nullable Long l12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1521014794")) {
            iSurgeon.surgeon$dispatch("-1521014794", new Object[]{this, l12});
        } else {
            this.addressId = l12;
        }
    }

    public void setAddressTypeSign(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067454843")) {
            iSurgeon.surgeon$dispatch("-2067454843", new Object[]{this, str});
        } else {
            this.addressTypeSign = str;
        }
    }

    public void setPickUpPointIcon(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "107760387")) {
            iSurgeon.surgeon$dispatch("107760387", new Object[]{this, str});
        } else {
            this.pickUpPointIcon = str;
        }
    }

    public void setShippingMethod(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "547241279")) {
            iSurgeon.surgeon$dispatch("547241279", new Object[]{this, str});
        } else {
            this.shippingMethod = str;
        }
    }

    public void setTip(@Nullable TipData tipData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1888064443")) {
            iSurgeon.surgeon$dispatch("1888064443", new Object[]{this, tipData});
        } else {
            this.tip = tipData;
        }
    }

    public void setTitleDescription(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448386486")) {
            iSurgeon.surgeon$dispatch("-448386486", new Object[]{this, str});
        } else {
            this.titleDescription = str;
        }
    }

    public void setType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565206996")) {
            iSurgeon.surgeon$dispatch("1565206996", new Object[]{this, str});
        } else {
            this.type = str;
        }
    }
}
