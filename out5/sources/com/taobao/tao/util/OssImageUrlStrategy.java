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
        imageUrlInfo.cj = imageStrategyConfig.getCutType().getOssCut();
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

    private void decideWH(ImageStrategyExtra.ImageUrlInfo imageUrlInfo, ImageStrategyConfig imageStrategyConfig, int i) {
        int dip;
        TaobaoImageUrlStrategy taobaoImageUrlStrategy = TaobaoImageUrlStrategy.getInstance();
        if (taobaoImageUrlStrategy.isNetworkSlow()) {
            dip = (int) (((double) (taobaoImageUrlStrategy.getDip() * i)) * 0.7d);
        } else {
            dip = (int) (taobaoImageUrlStrategy.getDip() * i);
        }
        if (imageStrategyConfig.getFinalWidth() > 0 && imageStrategyConfig.getFinalHeight() > 0) {
            imageUrlInfo.width = imageStrategyConfig.getFinalWidth();
            imageUrlInfo.height = imageStrategyConfig.getFinalHeight();
            return;
        }
        if ((imageStrategyConfig.getSizeLimitType() != ImageStrategyConfig.SizeLimitType.ALL_LIMIT || imageUrlInfo.width <= 0 || imageUrlInfo.height <= 0) && dip >= 0) {
            int iTaobaoCDNPatten = taobaoImageUrlStrategy.taobaoCDNPatten(dip, true, !isConfigDisabled(imageStrategyConfig.isEnabledLevelModel()));
            int i2 = AnonymousClass1.$SwitchMap$com$taobao$tao$image$ImageStrategyConfig$SizeLimitType[imageStrategyConfig.getSizeLimitType().ordinal()];
            if (i2 == 1) {
                imageUrlInfo.width = iTaobaoCDNPatten;
                imageUrlInfo.height = 0;
            } else if (i2 == 2) {
                imageUrlInfo.width = 0;
                imageUrlInfo.height = iTaobaoCDNPatten;
            } else {
                if (i2 != 3) {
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
        } catch (Throwable th) {
            throw th;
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
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    Logger.e(Logger.COMMON_TAG, "ImageStrategyExtra parseImageUrl convert number error:%s", e.getMessage());
                }
            }
        }
        return baseUrlInfo;
    }

    public String decideUrl(String str, int i, ImageStrategyConfig imageStrategyConfig) {
        if (isFuzzyExclude(str)) {
            Logger.d(Logger.COMMON_TAG, "[OSS] fuzzy exclude, url=%s", str);
            return str;
        }
        ImageStrategyExtra.ImageUrlInfo ossRule = parseOssRule(str);
        StringBuilder sb = new StringBuilder(ossRule.base.length() + 26);
        sb.append(ossRule.base);
        sb.append(FIRST_LEVEL_CONCAT);
        decideWH(ossRule, imageStrategyConfig, i);
        int i2 = ossRule.width;
        String str2 = SECOND_LEVEL_CONCAT;
        String str3 = "";
        if (i2 > 0) {
            sb.append("");
            sb.append(ossRule.width);
            sb.append("w");
            str3 = SECOND_LEVEL_CONCAT;
        }
        if (ossRule.height > 0) {
            sb.append(str3);
            sb.append(ossRule.height);
            sb.append("h");
            str3 = SECOND_LEVEL_CONCAT;
        }
        decideQuality(ossRule, imageStrategyConfig);
        if (!TextUtils.isEmpty(ossRule.quality)) {
            sb.append(str3);
            sb.append(ossRule.quality);
            str3 = SECOND_LEVEL_CONCAT;
        }
        if (decideSharpen(ossRule, imageStrategyConfig)) {
            sb.append(str3);
            sb.append(ossRule.sharpen);
            str3 = SECOND_LEVEL_CONCAT;
        }
        if (decideCut(ossRule, imageStrategyConfig)) {
            sb.append(str3);
            sb.append(ossRule.cj);
        } else {
            str2 = str3;
        }
        sb.append(str2);
        sb.append(SMALL_THAN_ORIGIN);
        decideExtend(ossRule, imageStrategyConfig);
        if (TextUtils.isEmpty(ossRule.ext)) {
            sb.append("_1wh.jpg");
        } else {
            sb.append(ossRule.ext);
        }
        sb.append(ossRule.suffix);
        String strSubstring = sb.substring(0);
        Logger.d(Logger.COMMON_TAG, "[OSS] origin url=%s\ndecide url=%s", str, strSubstring);
        return strSubstring;
    }

    public boolean isFuzzyExclude(String str) {
        this.mRWLock.readLock().lock();
        try {
            String[] strArr = this.mFuzzyExcludePath;
            if (strArr != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    if (str.indexOf(this.mFuzzyExcludePath[i]) >= 0) {
                        this.mRWLock.readLock().unlock();
                        return true;
                    }
                }
            }
            this.mRWLock.readLock().unlock();
            return false;
        } catch (Throwable th) {
            this.mRWLock.readLock().unlock();
            throw th;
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
                for (int i = 0; i < length; i++) {
                    if (str.indexOf(this.mOssDomains[i]) >= 0) {
                        this.mRWLock.readLock().unlock();
                        return true;
                    }
                }
            }
            this.mRWLock.readLock().unlock();
            return false;
        } catch (Throwable th) {
            this.mRWLock.readLock().unlock();
            throw th;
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
