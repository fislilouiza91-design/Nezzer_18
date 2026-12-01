package com.aliexpress.module.share.service.contact.data.pojo;

import androidx.credentials.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/aliexpress/module/share/service/contact/data/pojo/PhoneInfo;", "", "phone_code", "", "phone_type", "phone_num", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPhone_code", "()Ljava/lang/String;", "setPhone_code", "(Ljava/lang/String;)V", "getPhone_num", "setPhone_num", "getPhone_type", "setPhone_type", "component1", "component2", "component3", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "", "toString", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class PhoneInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String phone_code;

    @Nullable
    private String phone_num;

    @NotNull
    private String phone_type;

    public PhoneInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ PhoneInfo copy$default(PhoneInfo phoneInfo, String str, String str2, String str3, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = phoneInfo.phone_code;
        }
        if ((i12 & 2) != 0) {
            str2 = phoneInfo.phone_type;
        }
        if ((i12 & 4) != 0) {
            str3 = phoneInfo.phone_num;
        }
        return phoneInfo.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "634496477") ? (String) iSurgeon.surgeon$dispatch("634496477", new Object[]{this}) : this.phone_code;
    }

    @NotNull
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "845847390") ? (String) iSurgeon.surgeon$dispatch("845847390", new Object[]{this}) : this.phone_type;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1057198303") ? (String) iSurgeon.surgeon$dispatch("1057198303", new Object[]{this}) : this.phone_num;
    }

    @NotNull
    public final PhoneInfo copy(@Nullable String phone_code, @NotNull String phone_type, @Nullable String phone_num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1291033288")) {
            return (PhoneInfo) iSurgeon.surgeon$dispatch("1291033288", new Object[]{this, phone_code, phone_type, phone_num});
        }
        i.f(phone_type, "phone_type");
        return new PhoneInfo(phone_code, phone_type, phone_num);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208011576")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1208011576", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneInfo)) {
            return false;
        }
        PhoneInfo phoneInfo = (PhoneInfo) other;
        return i.a(this.phone_code, phoneInfo.phone_code) && i.a(this.phone_type, phoneInfo.phone_type) && i.a(this.phone_num, phoneInfo.phone_num);
    }

    @Nullable
    public final String getPhone_code() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1553538591") ? (String) iSurgeon.surgeon$dispatch("-1553538591", new Object[]{this}) : this.phone_code;
    }

    @Nullable
    public final String getPhone_num() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1034098040") ? (String) iSurgeon.surgeon$dispatch("-1034098040", new Object[]{this}) : this.phone_num;
    }

    @NotNull
    public final String getPhone_type() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816782162") ? (String) iSurgeon.surgeon$dispatch("-1816782162", new Object[]{this}) : this.phone_type;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "624570095")) {
            return ((Integer) iSurgeon.surgeon$dispatch("624570095", new Object[]{this})).intValue();
        }
        String str = this.phone_code;
        int iA = d1.a((str == null ? 0 : str.hashCode()) * 31, 31, this.phone_type);
        String str2 = this.phone_num;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPhone_code(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1270027805")) {
            iSurgeon.surgeon$dispatch("1270027805", new Object[]{this, str});
        } else {
            this.phone_code = str;
        }
    }

    public final void setPhone_num(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337494254")) {
            iSurgeon.surgeon$dispatch("337494254", new Object[]{this, str});
        } else {
            this.phone_num = str;
        }
    }

    public final void setPhone_type(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1699411696")) {
            iSurgeon.surgeon$dispatch("1699411696", new Object[]{this, str});
        } else {
            i.f(str, "<set-?>");
            this.phone_type = str;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-94670603")) {
            return (String) iSurgeon.surgeon$dispatch("-94670603", new Object[]{this});
        }
        return "PhoneInfo(phone_code=" + ((Object) this.phone_code) + ", phone_type=" + this.phone_type + ", phone_num=" + ((Object) this.phone_num) + ')';
    }

    public PhoneInfo(@Nullable String str, @NotNull String phone_type, @Nullable String str2) {
        i.f(phone_type, "phone_type");
        this.phone_code = str;
        this.phone_type = phone_type;
        this.phone_num = str2;
    }

    public /* synthetic */ PhoneInfo(String str, String str2, String str3, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? "phone" : str2, (i12 & 4) != 0 ? null : str3);
    }
}
