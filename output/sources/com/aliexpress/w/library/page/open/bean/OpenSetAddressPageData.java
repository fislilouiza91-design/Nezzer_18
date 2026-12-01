package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b¨\u0006%"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenSetAddressPageData;", "Ljava/io/Serializable;", "()V", "addressChannel", "", "getAddressChannel", "()Ljava/lang/String;", "setAddressChannel", "(Ljava/lang/String;)V", UnifiedFailureActivity.BUTTON_TEXT, "getButtonText", "setButtonText", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "countryList", "", "getCountryList", "()Ljava/util/List;", "setCountryList", "(Ljava/util/List;)V", "phone", "getPhone", "setPhone", "phoneAreaCode", "getPhoneAreaCode", "setPhoneAreaCode", "shippingAddressItemList", "Lcom/aliexpress/w/library/page/open/bean/ShippingAddress;", "getShippingAddressItemList", "setShippingAddressItemList", "subTitle", "getSubTitle", "setSubTitle", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OpenSetAddressPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String addressChannel;

    @Nullable
    private String buttonText;

    @Nullable
    private String countryCode;

    @Nullable
    private List<String> countryList;

    @Nullable
    private String phone;

    @Nullable
    private String phoneAreaCode;

    @Nullable
    private List<ShippingAddress> shippingAddressItemList;

    @Nullable
    private String subTitle;

    @Nullable
    private String title;

    @Nullable
    public final String getAddressChannel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-833117846") ? (String) iSurgeon.surgeon$dispatch("-833117846", new Object[]{this}) : this.addressChannel;
    }

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1351390598") ? (String) iSurgeon.surgeon$dispatch("-1351390598", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-17047490") ? (String) iSurgeon.surgeon$dispatch("-17047490", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final List<String> getCountryList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-318822954") ? (List) iSurgeon.surgeon$dispatch("-318822954", new Object[]{this}) : this.countryList;
    }

    @Nullable
    public final String getPhone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1524025225") ? (String) iSurgeon.surgeon$dispatch("1524025225", new Object[]{this}) : this.phone;
    }

    @Nullable
    public final String getPhoneAreaCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-237825853") ? (String) iSurgeon.surgeon$dispatch("-237825853", new Object[]{this}) : this.phoneAreaCode;
    }

    @Nullable
    public final List<ShippingAddress> getShippingAddressItemList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1046242457") ? (List) iSurgeon.surgeon$dispatch("1046242457", new Object[]{this}) : this.shippingAddressItemList;
    }

    @Nullable
    public final String getSubTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "736674931") ? (String) iSurgeon.surgeon$dispatch("736674931", new Object[]{this}) : this.subTitle;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-846851213") ? (String) iSurgeon.surgeon$dispatch("-846851213", new Object[]{this}) : this.title;
    }

    public final void setAddressChannel(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "826043828")) {
            iSurgeon.surgeon$dispatch("826043828", new Object[]{this, str});
        } else {
            this.addressChannel = str;
        }
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053319004")) {
            iSurgeon.surgeon$dispatch("-1053319004", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1466543864")) {
            iSurgeon.surgeon$dispatch("1466543864", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setCountryList(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1941732174")) {
            iSurgeon.surgeon$dispatch("1941732174", new Object[]{this, list});
        } else {
            this.countryList = list;
        }
    }

    public final void setPhone(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803458035")) {
            iSurgeon.surgeon$dispatch("-1803458035", new Object[]{this, str});
        } else {
            this.phone = str;
        }
    }

    public final void setPhoneAreaCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-651330541")) {
            iSurgeon.surgeon$dispatch("-651330541", new Object[]{this, str});
        } else {
            this.phoneAreaCode = str;
        }
    }

    public final void setShippingAddressItemList(@Nullable List<ShippingAddress> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1485610261")) {
            iSurgeon.surgeon$dispatch("-1485610261", new Object[]{this, list});
        } else {
            this.shippingAddressItemList = list;
        }
    }

    public final void setSubTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479758539")) {
            iSurgeon.surgeon$dispatch("1479758539", new Object[]{this, str});
        } else {
            this.subTitle = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008783715")) {
            iSurgeon.surgeon$dispatch("2008783715", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
