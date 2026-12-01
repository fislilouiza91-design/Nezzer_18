package com.aliexpress.component.countrypickerv2.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/aliexpress/component/countrypickerv2/pojo/PostcodeAutoCompleteItem;", "Ljava/io/Serializable;", "()V", "autoCompleteDetailAddress", InitSecurityBridge.BLANK_STRING, "getAutoCompleteDetailAddress", "()Ljava/lang/String;", "setAutoCompleteDetailAddress", "(Ljava/lang/String;)V", "cityId", "getCityId", "setCityId", "cityName", "getCityName", "setCityName", "hasCity", InitSecurityBridge.BLANK_STRING, "getHasCity", "()Z", "setHasCity", "(Z)V", "hasProvince", "getHasProvince", "setHasProvince", "postCode", "getPostCode", "setPostCode", "provinceId", "getProvinceId", "setProvinceId", "provinceName", "getProvinceName", "setProvinceName", "title", "getTitle", "setTitle", "valid", "getValid", "setValid", "library_release"}, k = 1, mv = {1, 1, 15})
public final class PostcodeAutoCompleteItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String autoCompleteDetailAddress;

    @Nullable
    private String cityId;

    @Nullable
    private String cityName;
    private boolean hasCity;
    private boolean hasProvince;

    @Nullable
    private String postCode;

    @Nullable
    private String provinceId;

    @Nullable
    private String provinceName;

    @Nullable
    private String title;
    private boolean valid;

    @Nullable
    public final String getAutoCompleteDetailAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-408015387") ? (String) iSurgeon.surgeon$dispatch("-408015387", new Object[]{this}) : this.autoCompleteDetailAddress;
    }

    @Nullable
    public final String getCityId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1518199630") ? (String) iSurgeon.surgeon$dispatch("-1518199630", new Object[]{this}) : this.cityId;
    }

    @Nullable
    public final String getCityName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1369919266") ? (String) iSurgeon.surgeon$dispatch("1369919266", new Object[]{this}) : this.cityName;
    }

    public final boolean getHasCity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "829026869") ? ((Boolean) iSurgeon.surgeon$dispatch("829026869", new Object[]{this})).booleanValue() : this.hasCity;
    }

    public final boolean getHasProvince() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1742409008") ? ((Boolean) iSurgeon.surgeon$dispatch("-1742409008", new Object[]{this})).booleanValue() : this.hasProvince;
    }

    @Nullable
    public final String getPostCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-850268743") ? (String) iSurgeon.surgeon$dispatch("-850268743", new Object[]{this}) : this.postCode;
    }

    @Nullable
    public final String getProvinceId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320487881") ? (String) iSurgeon.surgeon$dispatch("-1320487881", new Object[]{this}) : this.provinceId;
    }

    @Nullable
    public final String getProvinceName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1902618265") ? (String) iSurgeon.surgeon$dispatch("-1902618265", new Object[]{this}) : this.provinceName;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1436110338") ? (String) iSurgeon.surgeon$dispatch("1436110338", new Object[]{this}) : this.title;
    }

    public final boolean getValid() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1199935938") ? ((Boolean) iSurgeon.surgeon$dispatch("-1199935938", new Object[]{this})).booleanValue() : this.valid;
    }

    public final void setAutoCompleteDetailAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387572943")) {
            iSurgeon.surgeon$dispatch("-1387572943", new Object[]{this, str});
        } else {
            this.autoCompleteDetailAddress = str;
        }
    }

    public final void setCityId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1214640276")) {
            iSurgeon.surgeon$dispatch("-1214640276", new Object[]{this, str});
        } else {
            this.cityId = str;
        }
    }

    public final void setCityName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364503556")) {
            iSurgeon.surgeon$dispatch("-364503556", new Object[]{this, str});
        } else {
            this.cityName = str;
        }
    }

    public final void setHasCity(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1841661385")) {
            iSurgeon.surgeon$dispatch("-1841661385", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasCity = z;
        }
    }

    public final void setHasProvince(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1554992388")) {
            iSurgeon.surgeon$dispatch("-1554992388", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.hasProvince = z;
        }
    }

    public final void setPostCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470855099")) {
            iSurgeon.surgeon$dispatch("-470855099", new Object[]{this, str});
        } else {
            this.postCode = str;
        }
    }

    public final void setProvinceId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95334777")) {
            iSurgeon.surgeon$dispatch("-95334777", new Object[]{this, str});
        } else {
            this.provinceId = str;
        }
    }

    public final void setProvinceName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546256983")) {
            iSurgeon.surgeon$dispatch("1546256983", new Object[]{this, str});
        } else {
            this.provinceName = str;
        }
    }

    public final void setTitle(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-233852236")) {
            iSurgeon.surgeon$dispatch("-233852236", new Object[]{this, str});
        } else {
            this.title = str;
        }
    }

    public final void setValid(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1289237426")) {
            iSurgeon.surgeon$dispatch("-1289237426", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.valid = z;
        }
    }
}
