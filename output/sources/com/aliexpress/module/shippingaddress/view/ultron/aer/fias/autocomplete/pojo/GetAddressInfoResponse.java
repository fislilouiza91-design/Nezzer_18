package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressInfoResponse;", "", "id", "", "code", FirebaseAnalytics.Param.LEVEL, "", "language", "type", "name", "hasChildren", "", "children", "", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasAddressItem;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getChildren", "()Ljava/util/List;", "getCode", "()Ljava/lang/String;", "getHasChildren", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "getLanguage", "getLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "getType", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class GetAddressInfoResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final List<FiasAddressItem> children;

    @Nullable
    private final String code;

    @Nullable
    private final Boolean hasChildren;

    @Nullable
    private final String id;

    @Nullable
    private final String language;

    @Nullable
    private final Integer level;

    @Nullable
    private final String name;

    @Nullable
    private final String type;

    public GetAddressInfoResponse(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable List<FiasAddressItem> list) {
        this.id = str;
        this.code = str2;
        this.level = num;
        this.language = str3;
        this.type = str4;
        this.name = str5;
        this.hasChildren = bool;
        this.children = list;
    }

    @Nullable
    public final List<FiasAddressItem> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1917257416") ? (List) iSurgeon.surgeon$dispatch("-1917257416", new Object[]{this}) : this.children;
    }

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1011731391") ? (String) iSurgeon.surgeon$dispatch("1011731391", new Object[]{this}) : this.code;
    }

    @Nullable
    public final Boolean getHasChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1640000032") ? (Boolean) iSurgeon.surgeon$dispatch("1640000032", new Object[]{this}) : this.hasChildren;
    }

    @Nullable
    public final String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1241202093") ? (String) iSurgeon.surgeon$dispatch("1241202093", new Object[]{this}) : this.id;
    }

    @Nullable
    public final String getLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-618122710") ? (String) iSurgeon.surgeon$dispatch("-618122710", new Object[]{this}) : this.language;
    }

    @Nullable
    public final Integer getLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1072700129") ? (Integer) iSurgeon.surgeon$dispatch("-1072700129", new Object[]{this}) : this.level;
    }

    @Nullable
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1134813859") ? (String) iSurgeon.surgeon$dispatch("-1134813859", new Object[]{this}) : this.name;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "748487820") ? (String) iSurgeon.surgeon$dispatch("748487820", new Object[]{this}) : this.type;
    }

    public /* synthetic */ GetAddressInfoResponse(String str, String str2, Integer num, String str3, String str4, String str5, Boolean bool, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num, str3, str4, str5, (i12 & 64) != 0 ? Boolean.FALSE : bool, (i12 & 128) != 0 ? null : list);
    }
}
