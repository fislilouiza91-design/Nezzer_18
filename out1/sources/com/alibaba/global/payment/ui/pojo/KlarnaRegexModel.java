package com.alibaba.global.payment.ui.pojo;

import com.alibaba.global.payment.sdk.pojo.RegexItemData;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d20.c;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0087\u0001\u0010$\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u0006,"}, d2 = {"Lcom/alibaba/global/payment/ui/pojo/KlarnaRegexModel;", CodeInputView.EMPTY_TEXT, "regexItemListForFirstName", CodeInputView.EMPTY_TEXT, "Lcom/alibaba/global/payment/sdk/pojo/RegexItemData;", "regexItemListForLastName", "regexItemListForBirtyDay", "regexItemListForGender", "regexItemListForPhoneNum", "Lcom/alibaba/global/payment/sdk/pojo/TextInputFieldData$RegexItemData;", "regexItemListForSecurityNum", "regexItemListForEmail", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getRegexItemListForBirtyDay", "()Ljava/util/List;", "setRegexItemListForBirtyDay", "(Ljava/util/List;)V", "getRegexItemListForEmail", "setRegexItemListForEmail", "getRegexItemListForFirstName", "setRegexItemListForFirstName", "getRegexItemListForGender", "setRegexItemListForGender", "getRegexItemListForLastName", "setRegexItemListForLastName", "getRegexItemListForPhoneNum", "setRegexItemListForPhoneNum", "getRegexItemListForSecurityNum", "setRegexItemListForSecurityNum", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", CodeInputView.EMPTY_TEXT, "other", "hashCode", CodeInputView.EMPTY_TEXT, "toString", CodeInputView.EMPTY_TEXT, "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class KlarnaRegexModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private List<? extends RegexItemData> regexItemListForBirtyDay;

    @Nullable
    private List<? extends RegexItemData> regexItemListForEmail;

    @Nullable
    private List<? extends RegexItemData> regexItemListForFirstName;

    @Nullable
    private List<? extends RegexItemData> regexItemListForGender;

    @Nullable
    private List<? extends RegexItemData> regexItemListForLastName;

    @Nullable
    private List<? extends TextInputFieldData.RegexItemData> regexItemListForPhoneNum;

    @Nullable
    private List<? extends RegexItemData> regexItemListForSecurityNum;

    public KlarnaRegexModel(@Nullable List<? extends RegexItemData> list, @Nullable List<? extends RegexItemData> list2, @Nullable List<? extends RegexItemData> list3, @Nullable List<? extends RegexItemData> list4, @Nullable List<? extends TextInputFieldData.RegexItemData> list5, @Nullable List<? extends RegexItemData> list6, @Nullable List<? extends RegexItemData> list7) {
        this.regexItemListForFirstName = list;
        this.regexItemListForLastName = list2;
        this.regexItemListForBirtyDay = list3;
        this.regexItemListForGender = list4;
        this.regexItemListForPhoneNum = list5;
        this.regexItemListForSecurityNum = list6;
        this.regexItemListForEmail = list7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KlarnaRegexModel copy$default(KlarnaRegexModel klarnaRegexModel, List list, List list2, List list3, List list4, List list5, List list6, List list7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = klarnaRegexModel.regexItemListForFirstName;
        }
        if ((i10 & 2) != 0) {
            list2 = klarnaRegexModel.regexItemListForLastName;
        }
        if ((i10 & 4) != 0) {
            list3 = klarnaRegexModel.regexItemListForBirtyDay;
        }
        if ((i10 & 8) != 0) {
            list4 = klarnaRegexModel.regexItemListForGender;
        }
        if ((i10 & 16) != 0) {
            list5 = klarnaRegexModel.regexItemListForPhoneNum;
        }
        if ((i10 & 32) != 0) {
            list6 = klarnaRegexModel.regexItemListForSecurityNum;
        }
        if ((i10 & 64) != 0) {
            list7 = klarnaRegexModel.regexItemListForEmail;
        }
        List list8 = list6;
        List list9 = list7;
        List list10 = list5;
        List list11 = list3;
        return klarnaRegexModel.copy(list, list2, list11, list4, list10, list8, list9);
    }

    @Nullable
    public final List<RegexItemData> component1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-340626750") ? (List) iSurgeon.surgeon$dispatch("-340626750", new Object[]{this}) : this.regexItemListForFirstName;
    }

    @Nullable
    public final List<RegexItemData> component2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1185098621") ? (List) iSurgeon.surgeon$dispatch("-1185098621", new Object[]{this}) : this.regexItemListForLastName;
    }

    @Nullable
    public final List<RegexItemData> component3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2029570492") ? (List) iSurgeon.surgeon$dispatch("-2029570492", new Object[]{this}) : this.regexItemListForBirtyDay;
    }

    @Nullable
    public final List<RegexItemData> component4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1420924933") ? (List) iSurgeon.surgeon$dispatch("1420924933", new Object[]{this}) : this.regexItemListForGender;
    }

    @Nullable
    public final List<TextInputFieldData.RegexItemData> component5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "576453062") ? (List) iSurgeon.surgeon$dispatch("576453062", new Object[]{this}) : this.regexItemListForPhoneNum;
    }

    @Nullable
    public final List<RegexItemData> component6() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-268018809") ? (List) iSurgeon.surgeon$dispatch("-268018809", new Object[]{this}) : this.regexItemListForSecurityNum;
    }

    @Nullable
    public final List<RegexItemData> component7() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1112490680") ? (List) iSurgeon.surgeon$dispatch("-1112490680", new Object[]{this}) : this.regexItemListForEmail;
    }

    @NotNull
    public final KlarnaRegexModel copy(@Nullable List<? extends RegexItemData> regexItemListForFirstName, @Nullable List<? extends RegexItemData> regexItemListForLastName, @Nullable List<? extends RegexItemData> regexItemListForBirtyDay, @Nullable List<? extends RegexItemData> regexItemListForGender, @Nullable List<? extends TextInputFieldData.RegexItemData> regexItemListForPhoneNum, @Nullable List<? extends RegexItemData> regexItemListForSecurityNum, @Nullable List<? extends RegexItemData> regexItemListForEmail) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2056605985") ? (KlarnaRegexModel) iSurgeon.surgeon$dispatch("2056605985", new Object[]{this, regexItemListForFirstName, regexItemListForLastName, regexItemListForBirtyDay, regexItemListForGender, regexItemListForPhoneNum, regexItemListForSecurityNum, regexItemListForEmail}) : new KlarnaRegexModel(regexItemListForFirstName, regexItemListForLastName, regexItemListForBirtyDay, regexItemListForGender, regexItemListForPhoneNum, regexItemListForSecurityNum, regexItemListForEmail);
    }

    public boolean equals(@Nullable Object other) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-431386758")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-431386758", new Object[]{this, other})).booleanValue();
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof KlarnaRegexModel)) {
            return false;
        }
        KlarnaRegexModel klarnaRegexModel = (KlarnaRegexModel) other;
        return i.a(this.regexItemListForFirstName, klarnaRegexModel.regexItemListForFirstName) && i.a(this.regexItemListForLastName, klarnaRegexModel.regexItemListForLastName) && i.a(this.regexItemListForBirtyDay, klarnaRegexModel.regexItemListForBirtyDay) && i.a(this.regexItemListForGender, klarnaRegexModel.regexItemListForGender) && i.a(this.regexItemListForPhoneNum, klarnaRegexModel.regexItemListForPhoneNum) && i.a(this.regexItemListForSecurityNum, klarnaRegexModel.regexItemListForSecurityNum) && i.a(this.regexItemListForEmail, klarnaRegexModel.regexItemListForEmail);
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForBirtyDay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "730169193") ? (List) iSurgeon.surgeon$dispatch("730169193", new Object[]{this}) : this.regexItemListForBirtyDay;
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForEmail() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642565411") ? (List) iSurgeon.surgeon$dispatch("1642565411", new Object[]{this}) : this.regexItemListForEmail;
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForFirstName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1737861282") ? (List) iSurgeon.surgeon$dispatch("1737861282", new Object[]{this}) : this.regexItemListForFirstName;
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForGender() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2047195390") ? (List) iSurgeon.surgeon$dispatch("2047195390", new Object[]{this}) : this.regexItemListForGender;
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForLastName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1213872706") ? (List) iSurgeon.surgeon$dispatch("-1213872706", new Object[]{this}) : this.regexItemListForLastName;
    }

    @Nullable
    public final List<TextInputFieldData.RegexItemData> getRegexItemListForPhoneNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2143770891") ? (List) iSurgeon.surgeon$dispatch("-2143770891", new Object[]{this}) : this.regexItemListForPhoneNum;
    }

    @Nullable
    public final List<RegexItemData> getRegexItemListForSecurityNum() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-945613459") ? (List) iSurgeon.surgeon$dispatch("-945613459", new Object[]{this}) : this.regexItemListForSecurityNum;
    }

    public int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942468401")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1942468401", new Object[]{this})).intValue();
        }
        List<? extends RegexItemData> list = this.regexItemListForFirstName;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<? extends RegexItemData> list2 = this.regexItemListForLastName;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<? extends RegexItemData> list3 = this.regexItemListForBirtyDay;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<? extends RegexItemData> list4 = this.regexItemListForGender;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<? extends TextInputFieldData.RegexItemData> list5 = this.regexItemListForPhoneNum;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<? extends RegexItemData> list6 = this.regexItemListForSecurityNum;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<? extends RegexItemData> list7 = this.regexItemListForEmail;
        return iHashCode6 + (list7 != null ? list7.hashCode() : 0);
    }

    public final void setRegexItemListForBirtyDay(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-780195965")) {
            iSurgeon.surgeon$dispatch("-780195965", new Object[]{this, list});
        } else {
            this.regexItemListForBirtyDay = list;
        }
    }

    public final void setRegexItemListForEmail(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1960156321")) {
            iSurgeon.surgeon$dispatch("1960156321", new Object[]{this, list});
        } else {
            this.regexItemListForEmail = list;
        }
    }

    public final void setRegexItemListForFirstName(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-409776894")) {
            iSurgeon.surgeon$dispatch("-409776894", new Object[]{this, list});
        } else {
            this.regexItemListForFirstName = list;
        }
    }

    public final void setRegexItemListForGender(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-998216306")) {
            iSurgeon.surgeon$dispatch("-998216306", new Object[]{this, list});
        } else {
            this.regexItemListForGender = list;
        }
    }

    public final void setRegexItemListForLastName(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-915952690")) {
            iSurgeon.surgeon$dispatch("-915952690", new Object[]{this, list});
        } else {
            this.regexItemListForLastName = list;
        }
    }

    public final void setRegexItemListForPhoneNum(@Nullable List<? extends TextInputFieldData.RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "321974647")) {
            iSurgeon.surgeon$dispatch("321974647", new Object[]{this, list});
        } else {
            this.regexItemListForPhoneNum = list;
        }
    }

    public final void setRegexItemListForSecurityNum(@Nullable List<? extends RegexItemData> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "32302743")) {
            iSurgeon.surgeon$dispatch("32302743", new Object[]{this, list});
        } else {
            this.regexItemListForSecurityNum = list;
        }
    }

    @NotNull
    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "623588595")) {
            return (String) iSurgeon.surgeon$dispatch("623588595", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("KlarnaRegexModel(regexItemListForFirstName=");
        sb2.append(this.regexItemListForFirstName);
        sb2.append(", regexItemListForLastName=");
        sb2.append(this.regexItemListForLastName);
        sb2.append(", regexItemListForBirtyDay=");
        sb2.append(this.regexItemListForBirtyDay);
        sb2.append(", regexItemListForGender=");
        sb2.append(this.regexItemListForGender);
        sb2.append(", regexItemListForPhoneNum=");
        sb2.append(this.regexItemListForPhoneNum);
        sb2.append(", regexItemListForSecurityNum=");
        sb2.append(this.regexItemListForSecurityNum);
        sb2.append(", regexItemListForEmail=");
        return c.a(sb2, this.regexItemListForEmail, ')');
    }
}
