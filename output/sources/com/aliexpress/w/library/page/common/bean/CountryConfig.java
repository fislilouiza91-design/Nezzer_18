package com.aliexpress.w.library.page.common.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/w/library/page/common/bean/CountryConfig;", "Ljava/io/Serializable;", "()V", "areaCodes", "", "", "getAreaCodes", "()Ljava/util/List;", "setAreaCodes", "(Ljava/util/List;)V", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "()Ljava/lang/String;", "setCountryCode", "(Ljava/lang/String;)V", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CountryConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<String> areaCodes;

    @Nullable
    private String countryCode;

    @Nullable
    public final List<String> getAreaCodes() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1542601603") ? (List) iSurgeon.surgeon$dispatch("-1542601603", new Object[]{this}) : this.areaCodes;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-397634848") ? (String) iSurgeon.surgeon$dispatch("-397634848", new Object[]{this}) : this.countryCode;
    }

    public final void setAreaCodes(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1286716281")) {
            iSurgeon.surgeon$dispatch("-1286716281", new Object[]{this, list});
        } else {
            this.areaCodes = list;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1741729642")) {
            iSurgeon.surgeon$dispatch("-1741729642", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }
}
