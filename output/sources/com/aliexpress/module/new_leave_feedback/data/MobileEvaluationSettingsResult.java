package com.aliexpress.module.new_leave_feedback.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class MobileEvaluationSettingsResult implements Parcelable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Parcelable.Creator<MobileEvaluationSettingsResult> CREATOR = new Parcelable.Creator<MobileEvaluationSettingsResult>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MobileEvaluationSettingsResult createFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1748489177") ? (MobileEvaluationSettingsResult) iSurgeon.surgeon$dispatch("1748489177", new Object[]{this, parcel}) : new MobileEvaluationSettingsResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MobileEvaluationSettingsResult[] newArray(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1656204536") ? (MobileEvaluationSettingsResult[]) iSurgeon.surgeon$dispatch("1656204536", new Object[]{this, Integer.valueOf(i12)}) : new MobileEvaluationSettingsResult[i12];
        }
    };
    public BasicSettingDTO basicSettings;
    public Map<String, MobileEvaluationBuyerSizeFbDTO> buyerSizeFb;
    public EvaluationBenefitSummaryDTO evaluationBenefitSummary;
    public PageDisplayDTO pageDisplay;
    public Map<String, MobileEvaluationSettingsDTO> settings;

    public static class BasicSettingDTO implements Serializable {
        public boolean blockUser;

        @Nullable
        public String blockingTxt;
        public int maxImageCnt;
        public int maxTextLen;
        public int minImageCnt;
        public int minTextLen;
        public String reviewRulesDisclaimer;
    }

    public static class EvaluationBenefitSummaryDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<EvaluationBenefitSummaryDTO> CREATOR = new Parcelable.Creator<EvaluationBenefitSummaryDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.EvaluationBenefitSummaryDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EvaluationBenefitSummaryDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1095779847") ? (EvaluationBenefitSummaryDTO) iSurgeon.surgeon$dispatch("-1095779847", new Object[]{this, parcel}) : new EvaluationBenefitSummaryDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public EvaluationBenefitSummaryDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-886481160") ? (EvaluationBenefitSummaryDTO[]) iSurgeon.surgeon$dispatch("-886481160", new Object[]{this, Integer.valueOf(i12)}) : new EvaluationBenefitSummaryDTO[i12];
            }
        };
        public BenefitText benefitText;
        public EvaluationBenefitItem evaluationBenefitItem;
        public int goodEvaluationContentLengthThreshold;

        public static class BenefitText implements Parcelable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static final Parcelable.Creator<BenefitText> CREATOR = new Parcelable.Creator<BenefitText>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.EvaluationBenefitSummaryDTO.BenefitText.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public BenefitText createFromParcel(Parcel parcel) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "530944569") ? (BenefitText) iSurgeon.surgeon$dispatch("530944569", new Object[]{this, parcel}) : new BenefitText(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public BenefitText[] newArray(int i12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1250913016") ? (BenefitText[]) iSurgeon.surgeon$dispatch("1250913016", new Object[]{this, Integer.valueOf(i12)}) : new BenefitText[i12];
                }
            };
            public String afterEvaDisplayTxt;
            public String backgroundUrl;
            public String beforeEvaDisplayTxt;
            public String earnReviewCoinsForFillImage;
            public String earnReviewCoinsForFillText;
            public String getReviewCoinsText;
            public String iconUrl;
            public List<String> itemTxtList;
            public String nicknameAnonymizationPrompt;
            public String postReviewSuccessPrompt;
            public String processEvaDisplayTxt;
            public String remainingWordsForCoins;
            public boolean showTips;
            public String summaryTxt;
            public String title;
            public String waitRatingPrompt;
            public String waitSelectPrompt;

            public BenefitText() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "78075407")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("78075407", new Object[]{this})).intValue();
                }
                return 0;
            }

            public void readFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-100293163")) {
                    iSurgeon.surgeon$dispatch("-100293163", new Object[]{this, parcel});
                    return;
                }
                this.afterEvaDisplayTxt = parcel.readString();
                this.backgroundUrl = parcel.readString();
                this.beforeEvaDisplayTxt = parcel.readString();
                this.iconUrl = parcel.readString();
                this.itemTxtList = parcel.createStringArrayList();
                this.processEvaDisplayTxt = parcel.readString();
                this.summaryTxt = parcel.readString();
                this.title = parcel.readString();
                this.postReviewSuccessPrompt = parcel.readString();
                this.waitRatingPrompt = parcel.readString();
                this.waitSelectPrompt = parcel.readString();
                this.earnReviewCoinsForFillText = parcel.readString();
                this.remainingWordsForCoins = parcel.readString();
                this.getReviewCoinsText = parcel.readString();
                this.earnReviewCoinsForFillImage = parcel.readString();
                this.nicknameAnonymizationPrompt = parcel.readString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1974997348")) {
                    iSurgeon.surgeon$dispatch("-1974997348", new Object[]{this, parcel, Integer.valueOf(i12)});
                    return;
                }
                parcel.writeString(this.afterEvaDisplayTxt);
                parcel.writeString(this.backgroundUrl);
                parcel.writeString(this.beforeEvaDisplayTxt);
                parcel.writeString(this.iconUrl);
                parcel.writeStringList(this.itemTxtList);
                parcel.writeString(this.processEvaDisplayTxt);
                parcel.writeString(this.summaryTxt);
                parcel.writeString(this.title);
                parcel.writeString(this.postReviewSuccessPrompt);
                parcel.writeString(this.waitRatingPrompt);
                parcel.writeString(this.waitSelectPrompt);
                parcel.writeString(this.earnReviewCoinsForFillText);
                parcel.writeString(this.remainingWordsForCoins);
                parcel.writeString(this.getReviewCoinsText);
                parcel.writeString(this.earnReviewCoinsForFillImage);
                parcel.writeString(this.nicknameAnonymizationPrompt);
            }

            public BenefitText(Parcel parcel) {
                this.afterEvaDisplayTxt = parcel.readString();
                this.backgroundUrl = parcel.readString();
                this.beforeEvaDisplayTxt = parcel.readString();
                this.iconUrl = parcel.readString();
                this.itemTxtList = parcel.createStringArrayList();
                this.processEvaDisplayTxt = parcel.readString();
                this.summaryTxt = parcel.readString();
                this.title = parcel.readString();
                this.postReviewSuccessPrompt = parcel.readString();
                this.waitRatingPrompt = parcel.readString();
                this.waitSelectPrompt = parcel.readString();
                this.earnReviewCoinsForFillText = parcel.readString();
                this.remainingWordsForCoins = parcel.readString();
                this.getReviewCoinsText = parcel.readString();
                this.earnReviewCoinsForFillImage = parcel.readString();
                this.nicknameAnonymizationPrompt = parcel.readString();
            }
        }

        public static class EvaluationBenefitItem implements Parcelable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static final Parcelable.Creator<EvaluationBenefitItem> CREATOR = new Parcelable.Creator<EvaluationBenefitItem>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.EvaluationBenefitSummaryDTO.EvaluationBenefitItem.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public EvaluationBenefitItem createFromParcel(Parcel parcel) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1492563173") ? (EvaluationBenefitItem) iSurgeon.surgeon$dispatch("1492563173", new Object[]{this, parcel}) : new EvaluationBenefitItem(parcel);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public EvaluationBenefitItem[] newArray(int i12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "186570808") ? (EvaluationBenefitItem[]) iSurgeon.surgeon$dispatch("186570808", new Object[]{this, Integer.valueOf(i12)}) : new EvaluationBenefitItem[i12];
                }
            };
            public String actionType;
            public Map<String, BenefitLine> benefitLineMap;
            public String benifitBizType;
            public String displayTxt;
            public int value;

            public static class BenefitLine implements Parcelable {
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                public static final Parcelable.Creator<BenefitLine> CREATOR = new Parcelable.Creator<BenefitLine>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.EvaluationBenefitSummaryDTO.EvaluationBenefitItem.BenefitLine.1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public BenefitLine createFromParcel(Parcel parcel) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "-476728361") ? (BenefitLine) iSurgeon.surgeon$dispatch("-476728361", new Object[]{this, parcel}) : new BenefitLine(parcel);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public BenefitLine[] newArray(int i12) {
                        ISurgeon iSurgeon = $surgeonFlag;
                        return InstrumentAPI.support(iSurgeon, "1313482136") ? (BenefitLine[]) iSurgeon.surgeon$dispatch("1313482136", new Object[]{this, Integer.valueOf(i12)}) : new BenefitLine[i12];
                    }
                };
                public String actionType;
                public Map<String, BenefitLine> benefitLineMap;
                public String benifitBizType;
                public String displayTxt;
                public boolean hasEarned;
                public int value;

                public BenefitLine() {
                }

                @Override // android.os.Parcelable
                public int describeContents() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1765757570")) {
                        return ((Integer) iSurgeon.surgeon$dispatch("-1765757570", new Object[]{this})).intValue();
                    }
                    return 0;
                }

                @Override // android.os.Parcelable
                public void writeToParcel(Parcel parcel, int i12) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "476611341")) {
                        iSurgeon.surgeon$dispatch("476611341", new Object[]{this, parcel, Integer.valueOf(i12)});
                        return;
                    }
                    parcel.writeMap(this.benefitLineMap);
                    parcel.writeString(this.benifitBizType);
                    parcel.writeInt(this.value);
                    parcel.writeString(this.displayTxt);
                    parcel.writeString(this.actionType);
                }

                public BenefitLine(Parcel parcel) {
                    this.benefitLineMap = parcel.readHashMap(BenefitLine.class.getClassLoader());
                    this.benifitBizType = parcel.readString();
                    this.value = parcel.readInt();
                    this.displayTxt = parcel.readString();
                    this.actionType = parcel.readString();
                }
            }

            public EvaluationBenefitItem() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1693219333")) {
                    return ((Integer) iSurgeon.surgeon$dispatch("1693219333", new Object[]{this})).intValue();
                }
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-222530202")) {
                    iSurgeon.surgeon$dispatch("-222530202", new Object[]{this, parcel, Integer.valueOf(i12)});
                    return;
                }
                parcel.writeString(this.actionType);
                parcel.writeMap(this.benefitLineMap);
                parcel.writeString(this.benifitBizType);
                parcel.writeInt(this.value);
            }

            public EvaluationBenefitItem(Parcel parcel) {
                this.actionType = parcel.readString();
                this.benefitLineMap = parcel.readHashMap(BenefitLine.class.getClassLoader());
                this.benifitBizType = parcel.readString();
                this.value = parcel.readInt();
            }
        }

        public EvaluationBenefitSummaryDTO() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "488143151")) {
                return ((Integer) iSurgeon.surgeon$dispatch("488143151", new Object[]{this})).intValue();
            }
            return 0;
        }

        public void readFromParcel(Parcel parcel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "903554741")) {
                iSurgeon.surgeon$dispatch("903554741", new Object[]{this, parcel});
                return;
            }
            this.benefitText = (BenefitText) parcel.readParcelable(BenefitText.class.getClassLoader());
            this.evaluationBenefitItem = (EvaluationBenefitItem) parcel.readParcelable(EvaluationBenefitItem.class.getClassLoader());
            this.goodEvaluationContentLengthThreshold = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-971149444")) {
                iSurgeon.surgeon$dispatch("-971149444", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeParcelable(this.benefitText, i12);
            parcel.writeParcelable(this.evaluationBenefitItem, i12);
            parcel.writeInt(this.goodEvaluationContentLengthThreshold);
        }

        public EvaluationBenefitSummaryDTO(Parcel parcel) {
            this.benefitText = (BenefitText) parcel.readParcelable(BenefitText.class.getClassLoader());
            this.evaluationBenefitItem = (EvaluationBenefitItem) parcel.readParcelable(EvaluationBenefitItem.class.getClassLoader());
            this.goodEvaluationContentLengthThreshold = parcel.readInt();
        }
    }

    public static class PageDisplayDTO implements Serializable {
        public String inheritFeature;
        public boolean showNewUI;
        public String submitButtonIcon;
    }

    public MobileEvaluationSettingsResult(Parcel parcel) {
        this.settings = parcel.readHashMap(MobileEvaluationSettingsDTO.class.getClassLoader());
        this.buyerSizeFb = parcel.readHashMap(MobileEvaluationBuyerSizeFbDTO.class.getClassLoader());
        this.evaluationBenefitSummary = (EvaluationBenefitSummaryDTO) parcel.readParcelable(EvaluationBenefitSummaryDTO.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1462518367")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1462518367", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-95474612")) {
            iSurgeon.surgeon$dispatch("-95474612", new Object[]{this, parcel, Integer.valueOf(i12)});
            return;
        }
        parcel.writeMap(this.settings);
        parcel.writeMap(this.buyerSizeFb);
        parcel.writeParcelable(this.evaluationBenefitSummary, i12);
    }

    public static class MobileEvaluationSettingsDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileEvaluationSettingsDTO> CREATOR = new Parcelable.Creator<MobileEvaluationSettingsDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileEvaluationSettingsDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileEvaluationSettingsDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1537546459") ? (MobileEvaluationSettingsDTO) iSurgeon.surgeon$dispatch("-1537546459", new Object[]{this, parcel}) : new MobileEvaluationSettingsDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileEvaluationSettingsDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1052560456") ? (MobileEvaluationSettingsDTO[]) iSurgeon.surgeon$dispatch("-1052560456", new Object[]{this, Integer.valueOf(i12)}) : new MobileEvaluationSettingsDTO[i12];
            }
        };
        public boolean canJumpShareOrder;
        public boolean canUploadImg;

        public MobileEvaluationSettingsDTO(Parcel parcel) {
            this.canUploadImg = parcel.readByte() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-732123771")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-732123771", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1438010906")) {
                iSurgeon.surgeon$dispatch("-1438010906", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeByte(this.canUploadImg ? (byte) 1 : (byte) 0);
            }
        }

        public MobileEvaluationSettingsDTO() {
        }
    }

    public static class MobileEvaluationBuyerSizeFbDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileEvaluationBuyerSizeFbDTO> CREATOR = new Parcelable.Creator<MobileEvaluationBuyerSizeFbDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileEvaluationBuyerSizeFbDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileEvaluationBuyerSizeFbDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1969259145") ? (MobileEvaluationBuyerSizeFbDTO) iSurgeon.surgeon$dispatch("-1969259145", new Object[]{this, parcel}) : new MobileEvaluationBuyerSizeFbDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileEvaluationBuyerSizeFbDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "65873218") ? (MobileEvaluationBuyerSizeFbDTO[]) iSurgeon.surgeon$dispatch("65873218", new Object[]{this, Integer.valueOf(i12)}) : new MobileEvaluationBuyerSizeFbDTO[i12];
            }
        };
        public List<MobileBuyerPersonInfoDTO> buyerPersonInfo;
        public List<MobileBuyerProducFbDTO> buyerProducFb;

        public MobileEvaluationBuyerSizeFbDTO(Parcel parcel) {
            this.buyerPersonInfo = parcel.readArrayList(MobileBuyerPersonInfoDTO.class.getClassLoader());
            this.buyerProducFb = parcel.readArrayList(MobileBuyerProducFbDTO.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1740005524")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1740005524", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1715953993")) {
                iSurgeon.surgeon$dispatch("-1715953993", new Object[]{this, parcel, Integer.valueOf(i12)});
            } else {
                parcel.writeList(this.buyerPersonInfo);
                parcel.writeList(this.buyerProducFb);
            }
        }

        public MobileEvaluationBuyerSizeFbDTO() {
        }
    }

    public static class MobileBuyerPersonInfoItemDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileBuyerPersonInfoItemDTO> CREATOR = new Parcelable.Creator<MobileBuyerPersonInfoItemDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileBuyerPersonInfoItemDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerPersonInfoItemDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1718663639") ? (MobileBuyerPersonInfoItemDTO) iSurgeon.surgeon$dispatch("1718663639", new Object[]{this, parcel}) : new MobileBuyerPersonInfoItemDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerPersonInfoItemDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-793337620") ? (MobileBuyerPersonInfoItemDTO[]) iSurgeon.surgeon$dispatch("-793337620", new Object[]{this, Integer.valueOf(i12)}) : new MobileBuyerPersonInfoItemDTO[i12];
            }
        };
        public String label;
        public String text;
        public String value;

        public MobileBuyerPersonInfoItemDTO(Parcel parcel) {
            this.label = parcel.readString();
            this.value = parcel.readString();
            this.text = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "50425193")) {
                return ((Integer) iSurgeon.surgeon$dispatch("50425193", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "29898370")) {
                iSurgeon.surgeon$dispatch("29898370", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.label);
            parcel.writeString(this.value);
            parcel.writeString(this.text);
        }

        public MobileBuyerPersonInfoItemDTO() {
        }
    }

    public static class MobileBuyerProducFbItemDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileBuyerProducFbItemDTO> CREATOR = new Parcelable.Creator<MobileBuyerProducFbItemDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileBuyerProducFbItemDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerProducFbItemDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1928937175") ? (MobileBuyerProducFbItemDTO) iSurgeon.surgeon$dispatch("1928937175", new Object[]{this, parcel}) : new MobileBuyerProducFbItemDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerProducFbItemDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1870462376") ? (MobileBuyerProducFbItemDTO[]) iSurgeon.surgeon$dispatch("1870462376", new Object[]{this, Integer.valueOf(i12)}) : new MobileBuyerProducFbItemDTO[i12];
            }
        };
        public int isSelected;
        public String label;
        public String text;
        public String value;

        public MobileBuyerProducFbItemDTO(Parcel parcel) {
            this.label = parcel.readString();
            this.value = parcel.readString();
            this.text = parcel.readString();
            this.isSelected = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "357637767")) {
                return ((Integer) iSurgeon.surgeon$dispatch("357637767", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-574020316")) {
                iSurgeon.surgeon$dispatch("-574020316", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeString(this.label);
            parcel.writeString(this.value);
            parcel.writeString(this.text);
            parcel.writeInt(this.isSelected);
        }

        public MobileBuyerProducFbItemDTO() {
        }
    }

    public MobileEvaluationSettingsResult() {
    }

    public static class MobileBuyerProducFbDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileBuyerProducFbDTO> CREATOR = new Parcelable.Creator<MobileBuyerProducFbDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileBuyerProducFbDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerProducFbDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-477552777") ? (MobileBuyerProducFbDTO) iSurgeon.surgeon$dispatch("-477552777", new Object[]{this, parcel}) : new MobileBuyerProducFbDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerProducFbDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1199506750") ? (MobileBuyerProducFbDTO[]) iSurgeon.surgeon$dispatch("-1199506750", new Object[]{this, Integer.valueOf(i12)}) : new MobileBuyerProducFbDTO[i12];
            }
        };
        public String key;
        public List<MobileBuyerProducFbItemDTO> list;
        public String required;
        public String title;
        public String type;

        public MobileBuyerProducFbDTO(Parcel parcel) {
            this.list = parcel.readArrayList(MobileBuyerProducFbItemDTO.class.getClassLoader());
            this.title = parcel.readString();
            this.type = parcel.readString();
            this.key = parcel.readString();
            this.required = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1326325548")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1326325548", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1553619337")) {
                iSurgeon.surgeon$dispatch("-1553619337", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeList(this.list);
            parcel.writeString(this.title);
            parcel.writeString(this.type);
            parcel.writeString(this.key);
            parcel.writeString(this.required);
        }

        public MobileBuyerProducFbDTO() {
        }
    }

    public static class MobileBuyerPersonInfoDTO implements Parcelable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final Parcelable.Creator<MobileBuyerPersonInfoDTO> CREATOR = new Parcelable.Creator<MobileBuyerPersonInfoDTO>() { // from class: com.aliexpress.module.new_leave_feedback.data.MobileEvaluationSettingsResult.MobileBuyerPersonInfoDTO.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerPersonInfoDTO createFromParcel(Parcel parcel) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1368035145") ? (MobileBuyerPersonInfoDTO) iSurgeon.surgeon$dispatch("-1368035145", new Object[]{this, parcel}) : new MobileBuyerPersonInfoDTO(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public MobileBuyerPersonInfoDTO[] newArray(int i12) {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "846004678") ? (MobileBuyerPersonInfoDTO[]) iSurgeon.surgeon$dispatch("846004678", new Object[]{this, Integer.valueOf(i12)}) : new MobileBuyerPersonInfoDTO[i12];
            }
        };
        public String initValue;
        public String inputValue;
        public String key;
        public List<MobileBuyerPersonInfoItemDTO> list;
        public String placeholder;
        public String required;
        public String title;
        public String type;
        public String unit;

        public MobileBuyerPersonInfoDTO(Parcel parcel) {
            this.list = parcel.readArrayList(MobileBuyerPersonInfoItemDTO.class.getClassLoader());
            this.title = parcel.readString();
            this.unit = parcel.readString();
            this.placeholder = parcel.readString();
            this.initValue = parcel.readString();
            this.type = parcel.readString();
            this.key = parcel.readString();
            this.inputValue = parcel.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2041515850")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2041515850", new Object[]{this})).intValue();
            }
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1827673813")) {
                iSurgeon.surgeon$dispatch("1827673813", new Object[]{this, parcel, Integer.valueOf(i12)});
                return;
            }
            parcel.writeList(this.list);
            parcel.writeString(this.title);
            parcel.writeString(this.unit);
            parcel.writeString(this.placeholder);
            parcel.writeString(this.initValue);
            parcel.writeString(this.type);
            parcel.writeString(this.key);
            parcel.writeString(this.inputValue);
        }

        public MobileBuyerPersonInfoDTO() {
        }
    }
}
