package com.taobao.tao.util;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.taobao.orange.OConstant;
import com.taobao.tao.image.Logger;
import java.security.MessageDigest;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageStrategyExtra {
    private static Pattern sCdnRuleRegex;

    public static class ImageUrlInfo {
        public String base;

        /* JADX INFO: renamed from: cj, reason: collision with root package name */
        public String f49018cj = "";
        public boolean existCi;
        public boolean existCo;
        public String ext;
        public int height;
        public String quality;
        public String sharpen;
        public String suffix;
        public int width;
    }

    private static String byte2hex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b12 : bArr) {
            String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
                stringBuffer.append(hexString);
            } else {
                stringBuffer.append(hexString);
            }
        }
        return stringBuffer.toString().toUpperCase();
    }

    public static ImageUrlInfo getBaseUrlInfo(String str) {
        ImageUrlInfo imageUrlInfo = new ImageUrlInfo();
        int iIndexOf = str.indexOf("#");
        if (iIndexOf > 0) {
            imageUrlInfo.suffix = str.substring(iIndexOf);
            imageUrlInfo.base = str.substring(0, iIndexOf);
        } else {
            int iIndexOf2 = str.indexOf(WVUtils.URL_DATA_CHAR);
            if (iIndexOf2 > 0) {
                imageUrlInfo.suffix = str.substring(iIndexOf2);
                imageUrlInfo.base = str.substring(0, iIndexOf2);
            } else {
                imageUrlInfo.suffix = "";
                imageUrlInfo.base = str;
            }
        }
        int iLastIndexOf = imageUrlInfo.base.lastIndexOf(46);
        if (iLastIndexOf > 0 && iLastIndexOf > imageUrlInfo.base.lastIndexOf(47)) {
            imageUrlInfo.ext = imageUrlInfo.base.substring(iLastIndexOf);
        }
        return imageUrlInfo;
    }

    public static ImageUrlInfo parseImageUrl(String str) {
        return parseImageUrl(str, null);
    }

    public static String signutf8(String str) {
        if (str == null) {
            return null;
        }
        try {
            return byte2hex(MessageDigest.getInstance("MD5").digest(str.getBytes(OConstant.UTF_8))).toLowerCase();
        } catch (Exception unused) {
            throw new RuntimeException("sign error !");
        }
    }

    public static ImageUrlInfo parseImageUrl(String str, ImageUrlInfo imageUrlInfo) {
        if (imageUrlInfo == null) {
            imageUrlInfo = new ImageUrlInfo();
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return null;
        }
        imageUrlInfo.ext = str.substring(iLastIndexOf);
        if (sCdnRuleRegex == null) {
            sCdnRuleRegex = Pattern.compile("_(?:(?:(?:\\.webp)|(?:\\.heic))|((?:(?:(\\d+)x(\\d+)(xz)?(co0)?(c[xy]\\d+i\\d)?)|([Qq]\\d{2})|(s\\d{2,3})){1,3}(?:\\.jpg)?(?:_(?:(?:\\.webp)|(?:\\.heic)))?))(?:END_IMAGE_URL)?$");
        }
        Matcher matcher = sCdnRuleRegex.matcher(str);
        int iLastIndexOf2 = str.lastIndexOf(47);
        if (iLastIndexOf2 < 0) {
            iLastIndexOf2 = 0;
        }
        if (!matcher.find(iLastIndexOf2) || matcher.groupCount() < 6) {
            return null;
        }
        try {
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            imageUrlInfo.existCo = !TextUtils.isEmpty(matcher.group(5));
            imageUrlInfo.existCi = !TextUtils.isEmpty(matcher.group(6));
            String strGroup4 = matcher.group(7);
            String strGroup5 = matcher.group(8);
            if (!TextUtils.isEmpty(strGroup)) {
                imageUrlInfo.width = Integer.parseInt(strGroup);
            }
            if (!TextUtils.isEmpty(strGroup2)) {
                imageUrlInfo.height = Integer.parseInt(strGroup2);
            }
            if (!TextUtils.isEmpty(strGroup3)) {
                imageUrlInfo.f49018cj = strGroup3;
            }
            if (!TextUtils.isEmpty(strGroup4)) {
                imageUrlInfo.quality = strGroup4;
            }
            if (!TextUtils.isEmpty(strGroup5)) {
                imageUrlInfo.sharpen = strGroup5;
            }
        } catch (NumberFormatException e12) {
            e12.printStackTrace();
            Logger.e(Logger.COMMON_TAG, "ImageStrategyExtra parseImageUrl convert number error:%s", e12.getMessage());
        }
        imageUrlInfo.base = matcher.replaceFirst("");
        return imageUrlInfo;
    }
}
