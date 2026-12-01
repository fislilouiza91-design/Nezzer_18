package com.aliexpress.module.share.service.contact.data.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J_\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\b\u0010)\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/aliexpress/module/share/service/contact/data/pojo/AddressInfo;", "", "first_name", "", "last_name", "email", "address", "phone_info", "Ljava/util/ArrayList;", "Lcom/aliexpress/module/share/service/contact/data/pojo/PhoneInfo;", "Lkotlin/collections/ArrayList;", "extend_info", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "setAddress", "(Ljava/lang/String;)V", "getEmail", "setEmail", "getExtend_info", "setExtend_info", "getFirst_name", "setFirst_name", "getLast_name", "setLast_name", "getPhone_info", "()Ljava/util/ArrayList;", "setPhone_info", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", CyPrCtPickerV2ResultParams.TYPE_OTHER, "hashCode", "", "toString", "module-share-service_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AddressInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String address;

    @Nullable
    private String email;

    @Nullable
    private String extend_info;

    @Nullable
    private String first_name;

    @Nullable
    private String last_name;

    @NotNull
    private ArrayList<PhoneInfo> phone_info;

    public AddressInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressInfo copy$default(AddressInfo addressInfo, String str, String str2, String str3, String str4, ArrayList arrayList, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = addressInfo.first_name;
        }
        if ((i12 & 2) != 0) {
            str2 = addressInfo.last_name;
        }
        if ((i12 & 4) != 0) {
            str3 = addressInfo.email;
        }
        if ((i12 & 8) != 0) {
            str4 = addressInfo.address;
        }
        if ((i12 & 16) != 0) {
            arrayList = addressInfo.phone_info;
        }
        if ((i12 & 32) != 0) {
            str5 = addressInfo.extend_info;
        }
        ArrayList arrayList2 = arrayList;
        String str6 = str5;
        return addressInfo.copy(str, str2, str3, str4, arrayList2, str6);
    }

    @Nullable
    public final String component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-282756829") ? (String) iSurgeon.surgeon$dispatch("-282756829", new Object[]{this}) : this.first_name;
    }

    @Nullable
    public final String component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71405916") ? (String) iSurgeon.surgeon$dispatch("-71405916", new Object[]{this}) : this.last_name;
    }

    @Nullable
    public final String component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "139944997") ? (String) iSurgeon.surgeon$dispatch("139944997", new Object[]{this}) : this.email;
    }

    @Nullable
    public final String component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "351295910") ? (String) iSurgeon.surgeon$dispatch("351295910", new Object[]{this}) : this.address;
    }

    @NotNull
    public final ArrayList<PhoneInfo> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "677554163") ? (ArrayList) iSurgeon.surgeon$dispatch("677554163", new Object[]{this}) : this.phone_info;
    }

    @Nullable
    public final String component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "773997736") ? (String) iSurgeon.surgeon$dispatch("773997736", new Object[]{this}) : this.extend_info;
    }

    @NotNull
    public final AddressInfo copy(@Nullable String first_name, @Nullable String last_name, @Nullable String email, @Nullable String address, @NotNull ArrayList<PhoneInfo> phone_info, @Nullable String extend_info) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1580634766")) {
            return (AddressInfo) iSurgeon.surgeon$dispatch("-1580634766", new Object[]{this, first_name, last_name, email, address, phone_info, extend_info});
        }
        i.f(phone_info, "phone_info");
        return new AddressInfo(first_name, last_name, email, address, phone_info, extend_info);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1970351538")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1970351538", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressInfo)) {
            return false;
        }
        AddressInfo addressInfo = (AddressInfo) other;
        return i.a(this.first_name, addressInfo.first_name) && i.a(this.last_name, addressInfo.last_name) && i.a(this.email, addressInfo.email) && i.a(this.address, addressInfo.address) && i.a(this.phone_info, addressInfo.phone_info) && i.a(this.extend_info, addressInfo.extend_info);
    }

    @Nullable
    public final String getAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "261371149") ? (String) iSurgeon.surgeon$dispatch("261371149", new Object[]{this}) : this.address;
    }

    @Nullable
    public final String getEmail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1545632821") ? (String) iSurgeon.surgeon$dispatch("1545632821", new Object[]{this}) : this.email;
    }

    @Nullable
    public final String getExtend_info() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "861154124") ? (String) iSurgeon.surgeon$dispatch("861154124", new Object[]{this}) : this.extend_info;
    }

    @Nullable
    public final String getFirst_name() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "77712247") ? (String) iSurgeon.surgeon$dispatch("77712247", new Object[]{this}) : this.first_name;
    }

    @Nullable
    public final String getLast_name() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1997947859") ? (String) iSurgeon.surgeon$dispatch("-1997947859", new Object[]{this}) : this.last_name;
    }

    @NotNull
    public final ArrayList<PhoneInfo> getPhone_info() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1869834718") ? (ArrayList) iSurgeon.surgeon$dispatch("1869834718", new Object[]{this}) : this.phone_info;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698533225")) {
            return ((Integer) iSurgeon.surgeon$dispatch("698533225", new Object[]{this})).intValue();
        }
        String str = this.first_name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.last_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.email;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.address;
        int iHashCode4 = (this.phone_info.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        String str5 = this.extend_info;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103682551")) {
            iSurgeon.surgeon$dispatch("-2103682551", new Object[]{this, str});
        } else {
            this.address = str;
        }
    }

    public final void setEmail(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1133622559")) {
            iSurgeon.surgeon$dispatch("-1133622559", new Object[]{this, str});
        } else {
            this.email = str;
        }
    }

    public final void setExtend_info(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1373977174")) {
            iSurgeon.surgeon$dispatch("-1373977174", new Object[]{this, str});
        } else {
            this.extend_info = str;
        }
    }

    public final void setFirst_name(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "299196231")) {
            iSurgeon.surgeon$dispatch("299196231", new Object[]{this, str});
        } else {
            this.first_name = str;
        }
    }

    public final void setLast_name(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "522920937")) {
            iSurgeon.surgeon$dispatch("522920937", new Object[]{this, str});
        } else {
            this.last_name = str;
        }
    }

    public final void setPhone_info(@NotNull ArrayList<PhoneInfo> arrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1812808142")) {
            iSurgeon.surgeon$dispatch("-1812808142", new Object[]{this, arrayList});
        } else {
            i.f(arrayList, "<set-?>");
            this.phone_info = arrayList;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063031739")) {
            return (String) iSurgeon.surgeon$dispatch("2063031739", new Object[]{this});
        }
        return "\nname=" + ((Object) this.first_name) + ' ' + ((Object) this.last_name) + ", size: " + this.phone_info.size() + AVFSCacheConstants.COMMA_SEP + ((Object) this.email) + AVFSCacheConstants.COMMA_SEP + ((Object) this.address);
    }

    public AddressInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull ArrayList<PhoneInfo> phone_info, @Nullable String str5) {
        i.f(phone_info, "phone_info");
        this.first_name = str;
        this.last_name = str2;
        this.email = str3;
        this.address = str4;
        this.phone_info = phone_info;
        this.extend_info = str5;
    }

    public /* synthetic */ AddressInfo(String str, String str2, String str3, String str4, ArrayList arrayList, String str5, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : str4, (i12 & 16) != 0 ? new ArrayList() : arrayList, (i12 & 32) != 0 ? null : str5);
    }
}
