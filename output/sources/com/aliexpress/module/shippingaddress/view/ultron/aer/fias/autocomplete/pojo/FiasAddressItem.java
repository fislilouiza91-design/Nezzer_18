package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u001d\u001a\u00020\u000bJ\u0006\u0010\u001e\u001a\u00020\u000bJ\b\u0010\u001f\u001a\u00020\u000bH\u0002J\u0006\u0010 \u001a\u00020\u000bJ\u0006\u0010!\u001a\u00020\u000bJ\b\u0010\"\u001a\u00020\u000bH\u0002R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006#"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasAddressItem;", "", "id", "", "code", FirebaseAnalytics.Param.LEVEL, "", "language", "type", "name", "hasChildren", "", "children", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "getChildren", "()Ljava/util/List;", "getCode", "()Ljava/lang/String;", "getHasChildren", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getId", "getLanguage", "getLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "getType", "isCityLevel", "isCountryLevel", "isMoscow", "isProvinceLevel", "isRegionalCity", "isSaintPetersburg", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class FiasAddressItem {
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

    public FiasAddressItem(@Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Boolean bool, @Nullable List<FiasAddressItem> list) {
        this.id = str;
        this.code = str2;
        this.level = num;
        this.language = str3;
        this.type = str4;
        this.name = str5;
        this.hasChildren = bool;
        this.children = list;
    }

    private final boolean isMoscow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1034165693") ? ((Boolean) iSurgeon.surgeon$dispatch("-1034165693", new Object[]{this})).booleanValue() : i.a(this.code, "917477670000000000");
    }

    private final boolean isSaintPetersburg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2108868645") ? ((Boolean) iSurgeon.surgeon$dispatch("2108868645", new Object[]{this})).booleanValue() : i.a(this.code, "917483800000000000");
    }

    @Nullable
    public final List<FiasAddressItem> getChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "870287061") ? (List) iSurgeon.surgeon$dispatch("870287061", new Object[]{this}) : this.children;
    }

    @Nullable
    public final String getCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1291510628") ? (String) iSurgeon.surgeon$dispatch("-1291510628", new Object[]{this}) : this.code;
    }

    @Nullable
    public final Boolean getHasChildren() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1824813571") ? (Boolean) iSurgeon.surgeon$dispatch("-1824813571", new Object[]{this}) : this.hasChildren;
    }

    @Nullable
    public final String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "152773066") ? (String) iSurgeon.surgeon$dispatch("152773066", new Object[]{this}) : this.id;
    }

    @Nullable
    public final String getLanguage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1847473017") ? (String) iSurgeon.surgeon$dispatch("-1847473017", new Object[]{this}) : this.language;
    }

    @Nullable
    public final Integer getLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1714844348") ? (Integer) iSurgeon.surgeon$dispatch("1714844348", new Object[]{this}) : this.level;
    }

    @Nullable
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "856911418") ? (String) iSurgeon.surgeon$dispatch("856911418", new Object[]{this}) : this.name;
    }

    @Nullable
    public final String getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1554754199") ? (String) iSurgeon.surgeon$dispatch("-1554754199", new Object[]{this}) : this.type;
    }

    public final boolean isCityLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190438812")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1190438812", new Object[]{this})).booleanValue();
        }
        Integer num = this.level;
        return num != null && num.intValue() == 3;
    }

    public final boolean isCountryLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1866190351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1866190351", new Object[]{this})).booleanValue();
        }
        Integer num = this.level;
        return num != null && num.intValue() == 1;
    }

    public final boolean isProvinceLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1807709793")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1807709793", new Object[]{this})).booleanValue();
        }
        Integer num = this.level;
        return num != null && num.intValue() == 2;
    }

    public final boolean isRegionalCity() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-285282829")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-285282829", new Object[]{this})).booleanValue();
        }
        return isMoscow() || isSaintPetersburg();
    }

    public /* synthetic */ FiasAddressItem(String str, String str2, Integer num, String str3, String str4, String str5, Boolean bool, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num, str3, str4, str5, (i12 & 64) != 0 ? Boolean.FALSE : bool, list);
    }
}
