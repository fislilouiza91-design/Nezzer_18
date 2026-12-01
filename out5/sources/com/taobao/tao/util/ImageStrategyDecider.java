package com.taobao.tao.util;

import android.taobao.windvane.extra.uc.v;
import android.text.TextUtils;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageStrategyDecider {
    public static String decideUrl(String str, Integer num, Integer num2, Object obj) {
        int iIntValue;
        ImageStrategyConfig imageStrategyConfigBuild = obj instanceof ImageStrategyConfig ? (ImageStrategyConfig) obj : ImageStrategyConfig.newBuilderWithName("default").build();
        if (imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.WIDTH_LIMIT) {
            iIntValue = num.intValue();
        } else {
            iIntValue = imageStrategyConfigBuild.getSizeLimitType() == ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT ? num2.intValue() : Math.max(num.intValue(), num2.intValue());
        }
        if (iIntValue > 0) {
            iIntValue = (int) (iIntValue / TaobaoImageUrlStrategy.getInstance().getDip());
        }
        if (Logger.isLoggable(Logger.LEVEL_D)) {
            Logger.d(Logger.COMMON_TAG, "ImageStrategyDecider decideUrl, url=%s, width=%d, height=%d, info=%s", str, num, num2, imageStrategyConfigBuild.report());
        }
        return TaobaoImageUrlStrategy.getInstance().decideUrl(str, iIntValue, imageStrategyConfigBuild);
    }

    private static String doStrictConvergeAndWebP(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        TaobaoImageUrlStrategy.UriCDNInfo uriCDNInfo = new TaobaoImageUrlStrategy.UriCDNInfo(str);
        if (!OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            if (!TaobaoImageUrlStrategy.getInstance().isStrictCdnImage(uriCDNInfo)) {
                return str;
            }
            if (TaobaoImageUrlStrategy.getInstance().isDomainSwitch()) {
                str = TaobaoImageUrlStrategy.getInstance().strictConvergenceUrl(uriCDNInfo, false);
            }
            ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str);
            String str2 = baseUrlInfo.base;
            if (TextUtils.isEmpty(str2) || str2.endsWith("_.webp")) {
                return str;
            }
            StringBuilder sbB = v.b(str2, "_.webp");
            sbB.append(baseUrlInfo.suffix);
            return sbB.toString();
        }
        if (OssImageUrlStrategy.getInstance().isFuzzyExclude(str)) {
            return str;
        }
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo2 = ImageStrategyExtra.getBaseUrlInfo(str);
        String str3 = baseUrlInfo2.base;
        if (TextUtils.isEmpty(str3) || str3.indexOf(64) <= 0) {
            return str;
        }
        if (!".jpg".equals(baseUrlInfo2.ext) && !".png".equals(baseUrlInfo2.ext)) {
            return str;
        }
        return str3.substring(0, str3.length() - 4) + ".webp" + baseUrlInfo2.suffix;
    }

    public static String justConvergeAndWebP(String str) {
        String strDoStrictConvergeAndWebP = doStrictConvergeAndWebP(str);
        Logger.d(Logger.COMMON_TAG, "ImageStrategyDecider justConvergeAndWebP, raw=%s, ret=%s", str, strDoStrictConvergeAndWebP);
        return strDoStrictConvergeAndWebP;
    }
}
