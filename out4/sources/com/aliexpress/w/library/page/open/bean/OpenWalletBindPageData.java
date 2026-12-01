package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.UnifiedFailureActivity;
import com.aliexpress.w.library.page.common.bean.AreaCodeConfig;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR(\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\bR\u001c\u0010#\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0006\"\u0004\b%\u0010\bR\u001c\u0010&\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\b¨\u0006)"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/OpenWalletBindPageData;", "Ljava/io/Serializable;", "()V", UnifiedFailureActivity.BUTTON_TEXT, "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "country", "getCountry", "setCountry", "countryConfigList", "", "Lcom/aliexpress/w/library/page/common/bean/CountryConfig;", "getCountryConfigList", "()Ljava/util/List;", "setCountryConfigList", "(Ljava/util/List;)V", "description", "getDescription", "setDescription", "phone", "getPhone", "setPhone", "phoneConfigMap", "", "Lcom/aliexpress/w/library/page/common/bean/AreaCodeConfig;", "getPhoneConfigMap", "()Ljava/util/Map;", "setPhoneConfigMap", "(Ljava/util/Map;)V", "phonePrefixCode", "getPhonePrefixCode", "setPhonePrefixCode", "privacyAgreement", "getPrivacyAgreement", "setPrivacyAgreement", "title", "getTitle", "setTitle", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class OpenWalletBindPageData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String buttonText;

    @Nullable
    private String country;

    @Nullable
    private List<CountryConfig> countryConfigList;

    @Nullable
    private String description;

    @Nullable
    private String phone;

    @Nullable
    private Map<String, AreaCodeConfig> phoneConfigMap;

    @Nullable
    private String phonePrefixCode;

    @Nullable
    private String privacyAgreement;

    @Nullable
    private String title;

    @Nullable
    public final String getButtonText() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1303475882") ? (String) iSurgeon.surgeon$dispatch("-1303475882", new Object[]{this}) : this.buttonText;
    }

    @Nullable
    public final String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-385918891") ? (String) iSurgeon.surgeon$dispatch("-385918891", new Object[]{this}) : this.country;
    }

    @Nullable
    public final List<CountryConfig> getCountryConfigList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2036327900") ? (List) iSurgeon.surgeon$dispatch("2036327900", new Object[]{this}) : this.countryConfigList;
    }

    @Nullable
    public final String getDescription() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1230846907") ? (String) iSurgeon.surgeon$dispatch("1230846907", new Object[]{this}) : this.description;
    }

    @Nullable
    public final String getPhone() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "88264493") ? (String) iSurgeon.surgeon$dispatch("88264493", new Object[]{this}) : this.phone;
    }

    @Nullable
    public final Map<String, AreaCodeConfig> getPhoneConfigMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2045246094") ? (Map) iSurgeon.surgeon$dispatch("-2045246094", new Object[]{this}) : this.phoneConfigMap;
    }

    @Nullable
    public final String getPhonePrefixCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1164198164") ? (String) iSurgeon.surgeon$dispatch("-1164198164", new Object[]{this}) : this.phonePrefixCode;
    }

    @Nullable
    public final String getPrivacyAgreement() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1328951481") ? (String) iSurgeon.surgeon$dispatch("1328951481", new Object[]{this}) : this.privacyAgreement;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2012355351") ? (String) iSurgeon.surgeon$dispatch("2012355351", new Object[]{this}) : this.title;
    }

    public final void setButtonText(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "432037192")) {
            iSurgeon.surgeon$dispatch("432037192", new Object[]{this, str});
        } else {
            this.buttonText = str;
        }
    }

    public final void setCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-694837311")) {
            iSurgeon.surgeon$dispatch("-694837311", new Object[]{this, str});
        } else {
            this.country = str;
        }
    }

    public final void setCountryConfigList(@Nullable List<CountryConfig> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-110984440")) {
            iSurgeon.surgeon$dispatch("-110984440", new Object[]{this, list});
        } else {
            this.countryConfigList = list;
        }
    }

    public final void setDescription(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496564507")) {
            iSurgeon.surgeon$dispatch("1496564507", new Object[]{this, str});
        } else {
            this.description = str;
        }
    }

    public final void setPhone(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932599529")) {
            iSurgeon.surgeon$dispatch("932599529", new Object[]{this, str});
        } else {
            this.phone = str;
        }
    }

    public final void setPhoneConfigMap(@Nullable Map<String, AreaCodeConfig> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114511092")) {
            iSurgeon.surgeon$dispatch("114511092", new Object[]{this, map});
        } else {
            this.phoneConfigMap = map;
        }
    }

    public final void setPhonePrefixCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1448591350")) {
            iSurgeon.surgeon$dispatch("-1448591350", new Object[]{this, str});
        } else {
            this.phonePrefixCode = str;
        }
    }

    public final void setPrivacyAgreement(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1370995525")) {
            iSurgeon.surgeon$dispatch("1370995525", new Object[]{this, str});
        } else {
            this.privacyAgreement = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449873983")) {
            iSurgeon.surgeon$dispatch("449873983", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }
}
