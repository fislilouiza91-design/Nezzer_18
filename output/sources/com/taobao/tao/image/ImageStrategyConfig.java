package com.taobao.tao.image;

import androidx.fragment.app.a;
import com.taobao.tao.util.TaobaoImageUrlStrategy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageStrategyConfig {
    public static final String BALA = "bala";
    public static final String DEFAULT = "default";
    public static final String DETAIL = "detail";
    public static final String HOME = "home";
    public static final String SEARCH = "search";
    public static final String SHOP = "shop";
    public static final String TBCHANNEL = "tbchannel";
    public static final String WEAPP = "weapp";
    public static final String WEAPPSHARPEN = "weappsharpen";
    public static final String WEITAO = "weitao";
    public static boolean isUseOptimize;
    public static boolean isUseSpecialDomain;
    public static boolean isWebpDegrade;
    int bizId;
    String bizIdStr;
    String bizName;
    TaobaoImageUrlStrategy.CutType cutType;
    Boolean enabledLevelModel;
    Boolean enabledMergeDomain;
    Boolean enabledQuality;
    Boolean enabledSharpen;
    Boolean enabledWebP;
    int finalHeight;
    TaobaoImageUrlStrategy.ImageQuality finalImageQuality;
    int finalWidth;
    boolean forcedWebPOn;
    Boolean shortScale;
    SizeLimitType sizeLimitType;
    boolean skipped;

    public enum SizeLimitType {
        WIDTH_LIMIT,
        HEIGHT_LIMIT,
        ALL_LIMIT
    }

    public static Builder newBuilderWithName(String str, int i12) {
        return new Builder(str, i12);
    }

    public int getBizId() {
        return this.bizId;
    }

    public String getBizIdStr() {
        return this.bizIdStr;
    }

    public TaobaoImageUrlStrategy.CutType getCutType() {
        return this.cutType;
    }

    public int getFinalHeight() {
        return this.finalHeight;
    }

    public TaobaoImageUrlStrategy.ImageQuality getFinalImageQuality() {
        return this.finalImageQuality;
    }

    public int getFinalWidth() {
        return this.finalWidth;
    }

    public String getName() {
        return this.bizName;
    }

    public SizeLimitType getSizeLimitType() {
        return this.sizeLimitType;
    }

    public Boolean isEnabledLevelModel() {
        return this.enabledLevelModel;
    }

    public Boolean isEnabledMergeDomain() {
        return this.enabledMergeDomain;
    }

    public Boolean isEnabledQuality() {
        return this.enabledQuality;
    }

    public Boolean isEnabledSharpen() {
        return this.enabledSharpen;
    }

    public Boolean isEnabledWebP() {
        return this.enabledWebP;
    }

    public boolean isForcedWebPOn() {
        return this.forcedWebPOn;
    }

    public Boolean isShortEdgeEnable() {
        return this.shortScale;
    }

    public boolean isSkipped() {
        return this.skipped;
    }

    public String report() {
        StringBuilder sbA = a.a(300, "ImageStrategyConfig@");
        sbA.append(hashCode());
        sbA.append("\nbizName:");
        sbA.append(this.bizName);
        sbA.append("\nbizId:");
        sbA.append(this.bizId);
        sbA.append("\nskipped:");
        sbA.append(this.skipped);
        sbA.append("\nfinalWidth:");
        sbA.append(this.finalWidth);
        sbA.append("\nfinalHeight:");
        sbA.append(this.finalHeight);
        sbA.append("\ncutType:");
        sbA.append(this.cutType);
        sbA.append("\nenabledWebP:");
        sbA.append(this.enabledWebP);
        sbA.append("\nenabledQuality:");
        sbA.append(this.enabledQuality);
        sbA.append("\nenabledSharpen:");
        sbA.append(this.enabledSharpen);
        sbA.append("\nenabledMergeDomain:");
        sbA.append(this.enabledMergeDomain);
        sbA.append("\nenabledLevelModel:");
        sbA.append(this.enabledLevelModel);
        sbA.append("\nfinalImageQuality:");
        sbA.append(this.finalImageQuality);
        sbA.append("\nforcedWebPOn:");
        sbA.append(this.forcedWebPOn);
        sbA.append("\nsizeLimitType:");
        sbA.append(this.sizeLimitType);
        return sbA.toString();
    }

    public final String toString() {
        return String.valueOf(this.bizId);
    }

    private ImageStrategyConfig(Builder builder) {
        this.bizName = builder.bizName;
        this.bizIdStr = builder.bizIdStr;
        this.bizId = builder.bizId;
        this.skipped = builder.skipped;
        this.finalWidth = builder.finalWidth;
        this.finalHeight = builder.finalHeight;
        this.cutType = builder.cutType;
        this.enabledWebP = builder.enabledWebP;
        this.enabledQuality = builder.enabledQuality;
        this.enabledSharpen = builder.enabledSharpen;
        this.enabledMergeDomain = builder.enabledMergeDomain;
        this.enabledLevelModel = builder.enabledLevelModel;
        this.finalImageQuality = builder.finalImageQuality;
        this.shortScale = Boolean.valueOf(builder.shortScale);
        Boolean bool = builder.forcedWebPOn;
        if (bool != null) {
            this.forcedWebPOn = bool.booleanValue();
        }
        SizeLimitType sizeLimitType = builder.sizeLimitType;
        this.sizeLimitType = sizeLimitType;
        if (sizeLimitType == null) {
            this.sizeLimitType = SizeLimitType.ALL_LIMIT;
            return;
        }
        if (sizeLimitType == SizeLimitType.WIDTH_LIMIT) {
            this.finalHeight = 10000;
            this.finalWidth = 0;
        } else if (sizeLimitType == SizeLimitType.HEIGHT_LIMIT) {
            this.finalHeight = 0;
            this.finalWidth = 10000;
        }
    }

    public static Builder newBuilderWithName(String str) {
        return new Builder(str, 0);
    }

    public static Builder newBuilderWithName(String str, String str2) {
        return new Builder(str, str2);
    }

    public static class Builder {
        int bizId;
        String bizIdStr;
        String bizName;
        TaobaoImageUrlStrategy.CutType cutType;
        Boolean enabledLevelModel;
        Boolean enabledMergeDomain;
        Boolean enabledQuality;
        Boolean enabledSharpen;
        Boolean enabledWebP;
        int finalHeight;
        TaobaoImageUrlStrategy.ImageQuality finalImageQuality;
        int finalWidth;
        Boolean forcedWebPOn;
        boolean shortScale;
        SizeLimitType sizeLimitType;
        boolean skipped;

        public Builder(String str, int i12) {
            this.finalWidth = -1;
            this.finalHeight = -1;
            this.bizName = str;
            this.bizIdStr = "";
            this.bizId = i12;
        }

        public ImageStrategyConfig build() {
            return new ImageStrategyConfig(this);
        }

        public Builder enableLevelModel(boolean z12) {
            this.enabledLevelModel = Boolean.valueOf(z12);
            return this;
        }

        public Builder enableMergeDomain(boolean z12) {
            this.enabledMergeDomain = Boolean.valueOf(z12);
            return this;
        }

        public Builder enableQuality(boolean z12) {
            this.enabledQuality = Boolean.valueOf(z12);
            return this;
        }

        public Builder enableSharpen(boolean z12) {
            this.enabledSharpen = Boolean.valueOf(z12);
            return this;
        }

        public Builder enableShortEdgeScale(boolean z12) {
            this.shortScale = z12;
            return this;
        }

        public Builder enableWebP(boolean z12) {
            this.enabledWebP = Boolean.valueOf(z12);
            return this;
        }

        public Builder forceWebPOn(boolean z12) {
            this.forcedWebPOn = Boolean.valueOf(z12);
            return this;
        }

        public Builder setCutType(TaobaoImageUrlStrategy.CutType cutType) {
            this.cutType = cutType;
            return this;
        }

        public Builder setFinalHeight(int i12) {
            this.finalHeight = i12;
            return this;
        }

        public Builder setFinalImageQuality(TaobaoImageUrlStrategy.ImageQuality imageQuality) {
            this.finalImageQuality = imageQuality;
            return this;
        }

        public Builder setFinalWidth(int i12) {
            this.finalWidth = i12;
            return this;
        }

        public Builder setSizeLimitType(SizeLimitType sizeLimitType) {
            this.sizeLimitType = sizeLimitType;
            return this;
        }

        public Builder skip(boolean z12) {
            this.skipped = z12;
            return this;
        }

        public Builder(String str, String str2) {
            this.finalWidth = -1;
            this.finalHeight = -1;
            this.bizName = str;
            this.bizIdStr = str2;
            this.bizId = 0;
        }
    }
}
