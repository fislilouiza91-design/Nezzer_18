package com.taobao.tao.util;

import android.text.TextUtils;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OssImageUrlStrategy {
    public static final char FIRST_LEVEL_CONCAT = '@';
    private static final String GIF_EXTEND = ".gif";
    private static final String JPEG_EXTEND = ".jpg";
    private static final String SECOND_LEVEL_CONCAT = "_";
    private static final String SHARPEN_IMAGE = "1sh";
    private static final String SMALL_THAN_ORIGIN = "1l";
    private static final String WEBP_EXTEND = ".webp";
    private static final String WHITE_FILL = "1wh";
    private static OssImageUrlStrategy sInstance;
    private Pattern mCdnRuleRegex;
    private static final String[] DEFAULT_OSS_DOMAINS = {"ossgw.alicdn.com"};
    private static final String[] DEFAULT_FUZZY_EXCLUDES = {"getAvatar", "@watermark"};
    private String[] mOssDomains = DEFAULT_OSS_DOMAINS;
    private String[] mFuzzyExcludePath = DEFAULT_FUZZY_EXCLUDES;
    private final ReentrantReadWriteLock mRWLock = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: com.taobao.tao.util.OssImageUrlStrategy$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType;

        static {
            int[] iArr = new int[ImageStrategyConfig.SizeLimitType.values().length];
            $SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType = iArr;
            try {
                iArr[ImageStrategyConfig.SizeLimitType.WIDTH_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType[ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType[ImageStrategyConfig.SizeLimitType.ALL_LIMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static boolean decideCut(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (imageStrategyConfig.getCutType() == null || imageStrategyConfig.getCutType() == TaobaoImageUrlStrategy.CutType.non) {
            return false;
        }
        imageUrlInfo.f49018cj = imageStrategyConfig.getCutType().getOssCut();
        return true;
    }

    private void decideExtend(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (GIF_EXTEND.equals(imageUrlInfo.ext)) {
            return;
        }
        if (imageStrategyConfig.isForcedWebPOn() || !(isConfigDisabled(imageStrategyConfig.isEnabledWebP()) || !TaobaoImageUrlStrategy.getInstance().isSupportWebP() || imageUrlInfo.suffix.contains("imgwebptag=0"))) {
            imageUrlInfo.ext = WEBP_EXTEND;
        } else if (WEBP_EXTEND.equals(imageUrlInfo.ext)) {
            imageUrlInfo.ext = null;
        }
    }

    private boolean decideQuality(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (isConfigDisabled(imageStrategyConfig.isEnabledQuality()) || imageStrategyConfig.getFinalImageQuality() == TaobaoImageUrlStrategy.ImageQuality.non) {
            return false;
        }
        if (imageStrategyConfig.getFinalImageQuality() != null) {
            imageUrlInfo.quality = imageStrategyConfig.getFinalImageQuality().getOssQuality();
            return true;
        }
        if (TaobaoImageUrlStrategy.getInstance().isNetworkSlow()) {
            imageUrlInfo.quality = TaobaoImageUrlStrategy.ImageQuality.q75.getOssQuality();
            return true;
        }
        imageUrlInfo.quality = TaobaoImageUrlStrategy.ImageQuality.q90.getOssQuality();
        return true;
    }

    private boolean decideSharpen(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig) {
        if (isConfigDisabled(imageStrategyConfig.isEnabledSharpen()) || !TaobaoImageUrlStrategy.getInstance().isNetworkSlow()) {
            return false;
        }
        imageUrlInfo.sharpen = SHARPEN_IMAGE;
        return true;
    }

    private void decideWH(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig, int i12) {
        int dip;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy = TaobaoImageUrlStrategy.getInstance();
        if (taobaoImageUrlStrategy.isNetworkSlow()) {
            dip = (int) (((double) (taobaoImageUrlStrategy.getDip() * i12)) * 0.7d);
        } else {
            dip = (int) (taobaoImageUrlStrategy.getDip() * i12);
        }
        if (imageStrategyConfig.getFinalWidth() > 0 && imageStrategyConfig.getFinalHeight() > 0) {
            imageUrlInfo.width = imageStrategyConfig.getFinalWidth();
            imageUrlInfo.height = imageStrategyConfig.getFinalHeight();
            return;
        }
        if ((imageStrategyConfig.getSizeLimitType() != ImageStrategyConfig.SizeLimitType.ALL_LIMIT || imageUrlInfo.width <= 0 || imageUrlInfo.height <= 0) && dip >= 0) {
            int iTaobaoCDNPatten = taobaoImageUrlStrategy.taobaoCDNPatten(dip, true, !isConfigDisabled(imageStrategyConfig.isEnabledLevelModel()));
            int i13 = AnonymousClass1.$SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType[imageStrategyConfig.getSizeLimitType().ordinal()];
            if (i13 == 1) {
                imageUrlInfo.width = iTaobaoCDNPatten;
                imageUrlInfo.height = 0;
            } else if (i13 == 2) {
                imageUrlInfo.width = 0;
                imageUrlInfo.height = iTaobaoCDNPatten;
            } else {
                if (i13 != 3) {
                    return;
                }
                imageUrlInfo.height = iTaobaoCDNPatten;
                imageUrlInfo.width = iTaobaoCDNPatten;
            }
        }
    }

    public static synchronized OssImageUrlStrategy getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new OssImageUrlStrategy();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    private boolean isConfigDisabled(Boolean bool) {
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    private ImageStrategyExtra.ImageUrlInfo parseOssRule(String str) {
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str);
        String str2 = baseUrlInfo.base;
        int iLastIndexOf = str2.lastIndexOf(64);
        if (iLastIndexOf >= 0) {
            if (this.mCdnRuleRegex == null) {
                this.mCdnRuleRegex = Pattern.compile("@(?:(?:_?(\\d+)w[_\\.])|(?:_?(\\d+)w$)|(?:_?(\\d+)h)|(?:_?(\\d+[Qq]))|(?:_?[^_.]+))+");
            }
            Matcher matcher = this.mCdnRuleRegex.matcher(str2);
            baseUrlInfo.base = str2.substring(0, iLastIndexOf);
            if (matcher.find(iLastIndexOf) && matcher.groupCount() >= 4) {
                try {
                    String strGroup = matcher.group(1);
                    if (strGroup == null) {
                        strGroup = matcher.group(2);
                    }
                    String strGroup2 = matcher.group(3);
                    String strGroup3 = matcher.group(4);
                    if (!TextUtils.isEmpty(strGroup)) {
                        baseUrlInfo.width = Integer.parseInt(strGroup);
                    }
                    if (!TextUtils.isEmpty(strGroup2)) {
                        baseUrlInfo.height = Integer.parseInt(strGroup2);
                    }
                    if (!TextUtils.isEmpty(strGroup3)) {
                        baseUrlInfo.quality = strGroup3;
                        return baseUrlInfo;
                    }
                } catch (NumberFormatException e12) {
                    e12.printStackTrace();
                    Logger.e(Logger.COMMON_TAG, "ImageStrategyExtra parseImageUrl convert number error:%s", e12.getMessage());
                }
            }
        }
        return baseUrlInfo;
    }

    public String decideUrl(String str, int i12, ImageStrategyConfig imageStrategyConfig) {
        if (isFuzzyExclude(str)) {
            Logger.d(Logger.COMMON_TAG, "[OSS] fuzzy exclude, url=%s", str);
            return str;
        }
        ImageStrategyExtra.ImageUrlInfo ossRule = parseOssRule(str);
        StringBuilder sb2 = new StringBuilder(ossRule.base.length() + 26);
        sb2.append(ossRule.base);
        sb2.append(FIRST_LEVEL_CONCAT);
        decideWH(ossRule, imageStrategyConfig, i12);
        String str2 = "_";
        String str3 = "";
        if (ossRule.width > 0) {
            sb2.append("");
            sb2.append(ossRule.width);
            sb2.append("w");
            str3 = "_";
        }
        if (ossRule.height > 0) {
            sb2.append(str3);
            sb2.append(ossRule.height);
            sb2.append("h");
            str3 = "_";
        }
        decideQuality(ossRule, imageStrategyConfig);
        if (!TextUtils.isEmpty(ossRule.quality)) {
            sb2.append(str3);
            sb2.append(ossRule.quality);
            str3 = "_";
        }
        if (decideSharpen(ossRule, imageStrategyConfig)) {
            sb2.append(str3);
            sb2.append(ossRule.sharpen);
            str3 = "_";
        }
        if (decideCut(ossRule, imageStrategyConfig)) {
            sb2.append(str3);
            sb2.append(ossRule.f49018cj);
        } else {
            str2 = str3;
        }
        sb2.append(str2);
        sb2.append(SMALL_THAN_ORIGIN);
        decideExtend(ossRule, imageStrategyConfig);
        if (TextUtils.isEmpty(ossRule.ext)) {
            sb2.append("_1wh.jpg");
        } else {
            sb2.append(ossRule.ext);
        }
        sb2.append(ossRule.suffix);
        String strSubstring = sb2.substring(0);
        Logger.d(Logger.COMMON_TAG, "[OSS] origin url=%s\ndecide url=%s", str, strSubstring);
        return strSubstring;
    }

    public boolean isFuzzyExclude(String str) {
        this.mRWLock.readLock().lock();
        try {
            String[] strArr = this.mFuzzyExcludePath;
            if (strArr != null) {
                int length = strArr.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (str.indexOf(this.mFuzzyExcludePath[i12]) >= 0) {
                        this.mRWLock.readLock().unlock();
                        return true;
                    }
                }
            }
            this.mRWLock.readLock().unlock();
            return false;
        } catch (Throwable th2) {
            this.mRWLock.readLock().unlock();
            throw th2;
        }
    }

    public boolean isOssDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.mRWLock.readLock().lock();
        try {
            String[] strArr = this.mOssDomains;
            if (strArr != null) {
                int length = strArr.length;
                for (int i12 = 0; i12 < length; i12++) {
                    if (str.indexOf(this.mOssDomains[i12]) >= 0) {
                        this.mRWLock.readLock().unlock();
                        return true;
                    }
                }
            }
            this.mRWLock.readLock().unlock();
            return false;
        } catch (Throwable th2) {
            this.mRWLock.readLock().unlock();
            throw th2;
        }
    }

    public void setupConfigs(String[] strArr, String[] strArr2) {
        this.mRWLock.writeLock().lock();
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    this.mOssDomains = strArr;
                }
            } finally {
                this.mRWLock.writeLock().unlock();
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            this.mFuzzyExcludePath = strArr2;
        }
    }
}
