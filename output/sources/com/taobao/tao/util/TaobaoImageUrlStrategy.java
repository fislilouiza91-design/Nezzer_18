package com.taobao.tao.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import anet.channel.session.h;
import com.alibaba.sky.auth.user.pojo.PhoneRegisterParamsCheckResult;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.etao.feimagesearch.config.bean.ImageRule;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.tao.image.IImageExtendedSupport;
import com.taobao.tao.image.ImageInitBusinss;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.image.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SuppressLint({"NewApi"})
public class TaobaoImageUrlStrategy {
    private static final float DEFAULT_LEVEL_RATIO = 0.1f;
    private static final String DOMAIN_DEST = "gw.alicdn.com";
    private static final String HEIF_DOMAIN_DEST = "gw.alicdn.com";
    private static final String SHORT_SCALE = "O1CN";
    private static final String SPECIAL_DOMAIN_DEST = "ppp.alicdn.com";
    private int[] mHeifBizWhiteList;
    private boolean mIsNetworkSlow;
    private long mLastUpdateTime;
    private HashMap<String, ServiceImageSwitch> mServiceImageSwitchList;
    private static final int[] CDN = {16, 20, 24, 30, 32, 36, 40, 48, 50, 60, 64, 70, 72, 80, 88, 90, 100, 110, ThreadSwitcher.WHAT_FPS, 125, 128, 130, 145, 160, 170, 180, 190, 200, 210, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, 230, 234, 240, 250, 270, 290, 300, SecExceptionCode.SEC_ERROR_STA_INVALID_ENCRYPTED_DATA, 315, 320, 336, 350, 360, 400, 430, 460, 468, 480, 490, 540, 560, 570, 580, 600, ImageRule.DEFAULT_MAX_SIZE, 670, 720, 728, 760, 960, 970};
    private static final int[] CDN10000Width = {110, 150, 170, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, 240, 290, 450, 570, 580, 620, 790};
    private static final int[] CDN10000Height = {170, PhoneRegisterParamsCheckResult.PHONE_NUMBER_ALREADY_EXIST, 340, 500};
    private static final int[] XZCDN = {72, 88, 90, 100, 110, ThreadSwitcher.WHAT_FPS, 145, 160, 170, 180, 200, 230, 240, 270, 290, SecExceptionCode.SEC_ERROR_STA_INVALID_ENCRYPTED_DATA, 320, 360, 430, 460, 580, ImageRule.DEFAULT_MAX_SIZE};
    private static final int[] LEVEL_MODEL_CDN = {90, 110, 200, 320, 460, 600, 760, 960, 1200};
    private static final int[] LEVEL_MODEL_XZCDN = {90, 110, 200, 320, 460, ImageRule.DEFAULT_MAX_SIZE};
    private static final String[] FUZZY_EXCLUDE_PATH = {"getAvatar"};
    private static final String[] LOOSE_CDN_DOMAIN_WHITE_LIST = {".alicdn.com", ".tbcdn.cn", ".taobaocdn.com", ".wimg.taobao.com", "img.taobao.com", "i.mmcdn.cn"};
    private static final String[] LOOSE_CDN_DOMAIN_BLACK_LIST = {"a.tbcdn.cn", "b.tbcdn.cn", "gqrcode.alicdn.com", "g.tbcdn.cn", "m.alicdn.com", "assets.alicdn.com", "g.alicdn.com", "ag.alicdn.com", "a.dd.alicdn.com", "uaction.alicdn.com", "wwc.alicdn.com", "osdes.alicdn.com", "download.taobaocdn.com", "gtb-fun.alicdn.com", "qianniu.alicdn.com", "gamc.alicdn.com", "glife-img.alicdn.com", "ossgw.alicdn.com", "gjusp.alicdn.com", "alchemy-img.alicdn.com", "alpha.alicdn.com", "h5.m.taobao.com", "nonpublic.alicdn.com"};
    private static final String[] LOOSE_CONVERGENCE_BLACK_LIST = {"i.mmcdn.cn", "cbu01.alicdn.com", "ilce.alicdn.com"};
    private static final String[] STRICT_CDN_DOMAIN_WHITE_LIST = {".tbcdn.cn", ".taobaocdn.com", ".wimg.taobao.com", "img.taobao.com", "i.mmcdn.cn", "gw.alicdn.com", "img.alicdn.com", "gtms03.alicdn.com", "ilce.alicdn.com"};
    private static final String[] STRICT_CDN_DOMAIN_BLACK_LIST = {"a.tbcdn.cn", "b.tbcdn.cn", "g.tbcdn.cn", "download.taobaocdn.com"};
    private static final String[] STRICT_CONVERGENCE_BLACK_LIST = {"i.mmcdn.cn", "ilce.alicdn.com"};
    private int[] mCdn10000Width = CDN10000Width;
    private int[] mCdn10000Height = CDN10000Height;
    private int[] mCdnSizes = CDN;
    private int[] mXzCdnSizes = XZCDN;
    private int[] mLevelModelCdnSizes = LEVEL_MODEL_CDN;
    private int[] mLevelModelXzCdnSizes = LEVEL_MODEL_XZCDN;
    private String[] mLooseCDNDomainWhiteList = LOOSE_CDN_DOMAIN_WHITE_LIST;
    private String[] mLooseCDNDomainBlackList = LOOSE_CDN_DOMAIN_BLACK_LIST;
    private String[] mLooseConvergenceBlackList = LOOSE_CONVERGENCE_BLACK_LIST;
    private String[] mFuzzyExcludePath = FUZZY_EXCLUDE_PATH;
    private String mDoMainDest = "gw.alicdn.com";
    private String mHeifImageDomain = "gw.alicdn.com";
    private String mSpecialDomain = SPECIAL_DOMAIN_DEST;
    private String[] mStrictCDNDomainWhiteList = STRICT_CDN_DOMAIN_WHITE_LIST;
    private String[] mStrictCDNDomainBlackList = STRICT_CDN_DOMAIN_BLACK_LIST;
    private String[] mStrictConvergenceBlackList = STRICT_CONVERGENCE_BLACK_LIST;
    private boolean mGlobalSwitch = true;
    private boolean mDomainSwitch = true;
    private float mDip = 1.0f;
    private boolean mWebpOn = true;
    private boolean mIsLowQuality = false;
    private float mLevelRatio = DEFAULT_LEVEL_RATIO;

    public enum CutType {
        xz("xz", "1c"),
        non("", "");

        String ossCut;
        String tfsCut;

        CutType(String str, String str2) {
            this.tfsCut = str;
            this.ossCut = str2;
        }

        public String getCutType() {
            return this.tfsCut;
        }

        public String getOssCut() {
            return this.ossCut;
        }
    }

    public enum ImageQuality {
        q90("q90", "90q"),
        q75("q75", "75q"),
        q60("q60", "60q"),
        q50("q50", "50q"),
        q30("q30", "30q"),
        non("", "");

        String ossQ;
        String tfsQ;

        ImageQuality(String str, String str2) {
            this.tfsQ = str;
            this.ossQ = str2;
        }

        public String getImageQuality() {
            return this.tfsQ;
        }

        public String getOssQuality() {
            return this.ossQ;
        }
    }

    public enum ImageSharpen {
        s100("s100"),
        s110("s110"),
        s120("s120"),
        s130("s130"),
        s140("s140"),
        s150("s150"),
        non("");

        String mImageSharpen;

        ImageSharpen(String str) {
            this.mImageSharpen = str;
        }

        public String getImageSharpen() {
            return this.mImageSharpen;
        }
    }

    public static class ServiceImageSwitch {
        private String areaName;
        private double highNetScale;
        private String highNetSharpen;
        private double lowNetScale;
        private String lowNetSharpen;
        private String suffix;
        private boolean useCdnSizes;
        private boolean useWebp = true;
        private String lowNetQ = ImageQuality.q75.getImageQuality();
        private String highNetQ = ImageQuality.q90.getImageQuality();

        public ServiceImageSwitch() {
            ImageSharpen imageSharpen = ImageSharpen.non;
            this.lowNetSharpen = imageSharpen.getImageSharpen();
            this.highNetSharpen = imageSharpen.getImageSharpen();
            this.lowNetScale = 1.0d;
            this.highNetScale = 1.0d;
            this.useCdnSizes = false;
        }

        public String getAreaName() {
            return this.areaName;
        }

        public String getHighNetQ() {
            return this.highNetQ;
        }

        public double getHighNetScale() {
            return this.highNetScale;
        }

        public String getHighNetSharpen() {
            return this.highNetSharpen;
        }

        public String getLowNetQ() {
            return this.lowNetQ;
        }

        public double getLowNetScale() {
            return this.lowNetScale;
        }

        public String getLowNetSharpen() {
            return this.lowNetSharpen;
        }

        public String getSuffix() {
            return this.suffix;
        }

        public boolean isUseCdnSizes() {
            return this.useCdnSizes;
        }

        public boolean isUseWebp() {
            return this.useWebp;
        }

        public void setAreaName(String str) {
            this.areaName = str;
        }

        public void setHighNetQ(String str) {
            if (TextUtils.isEmpty(str)) {
                str = ImageQuality.q90.getImageQuality();
            }
            this.highNetQ = str;
        }

        public void setHighNetScale(double d12) {
            if (d12 <= 0.0d) {
                d12 = this.highNetScale;
            }
            this.highNetScale = d12;
        }

        public void setHighNetSharpen(String str) {
            if (TextUtils.isEmpty(str)) {
                str = this.highNetSharpen;
            }
            this.highNetSharpen = str;
        }

        public void setLowNetQ(String str) {
            if (TextUtils.isEmpty(str)) {
                str = ImageQuality.q75.getImageQuality();
            }
            this.lowNetQ = str;
        }

        public void setLowNetScale(double d12) {
            if (d12 <= 0.0d) {
                d12 = this.lowNetScale;
            }
            this.lowNetScale = d12;
        }

        public void setLowNetSharpen(String str) {
            if (TextUtils.isEmpty(str)) {
                str = this.lowNetSharpen;
            }
            this.lowNetSharpen = str;
        }

        public void setSuffix(String str) {
            this.suffix = str;
        }

        public void setUseWebp(boolean z12) {
            this.useWebp = z12;
        }

        public String toString() {
            return "areaName =" + this.areaName + " useWebp =" + this.useWebp + " lowNetQ =" + this.lowNetQ + " highNetQ =" + this.highNetQ + " lowNetSharpen =" + this.lowNetSharpen + " highNetSharpen =" + this.highNetSharpen + " lowNetScale =" + this.lowNetScale + " highNetScale =" + this.highNetScale + " useCdnSizes=" + this.useCdnSizes;
        }

        public void useCdnSizes(boolean z12) {
            this.useCdnSizes = z12;
        }
    }

    public static class TImageUrlStrategyHolder {
        public static final TaobaoImageUrlStrategy instance = new TaobaoImageUrlStrategy();

        private TImageUrlStrategyHolder() {
        }
    }

    public static class UriCDNInfo {
        public String host;
        public Uri uri;
        public final String url;

        public UriCDNInfo(String str) {
            this.url = str;
            if (ImageStrategyConfig.isUseOptimize) {
                this.host = getHostFromPath(str);
                return;
            }
            Uri uri = Uri.parse(str);
            this.uri = uri;
            if (uri == null || uri.getHost() == null) {
                this.host = "";
            } else {
                this.host = this.uri.getHost();
            }
        }

        private static String getHostFromPath(String str) {
            int i12;
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            if (str.startsWith(WVUtils.URL_SEPARATOR)) {
                i12 = 2;
            } else {
                int iIndexOf = str.indexOf("://");
                i12 = iIndexOf < 0 ? 0 : iIndexOf + 3;
            }
            if (i12 >= str.length()) {
                return "";
            }
            int iIndexOf2 = str.indexOf(47, i12);
            if (iIndexOf2 < 0) {
                iIndexOf2 = str.length();
            }
            return str.substring(i12, iIndexOf2);
        }
    }

    private int binarySearch(int[] iArr, int i12, boolean z12) {
        int i13;
        int length = iArr.length - 1;
        int i14 = 0;
        while (i14 <= length) {
            int i15 = (i14 + length) / 2;
            int i16 = iArr[i15];
            if (i12 == i16) {
                return i15;
            }
            if (i12 < i16) {
                length = i15 - 1;
            } else {
                i14 = i15 + 1;
            }
        }
        if (length < 0) {
            return 0;
        }
        return (!z12 || (i13 = length + 1) > iArr.length + (-1)) ? length : i13;
    }

    private String changeUrl(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.replace(" ", "");
    }

    private String[] convergenceUrl(String[] strArr, String[] strArr2, String str, String str2, boolean z12) {
        Uri uri;
        if (TextUtils.isEmpty(this.mDoMainDest) || TextUtils.isEmpty(str)) {
            return new String[]{str, str2};
        }
        if (str2 == null && (uri = Uri.parse(str)) != null) {
            str2 = uri.getHost();
        }
        if (str2 == null || str2.equals(this.mDoMainDest)) {
            return new String[]{str, str2};
        }
        int i12 = 0;
        int length = strArr2 != null ? strArr2.length : 0;
        for (int i13 = 0; i13 < length; i13++) {
            if (str2.indexOf(strArr2[i13]) >= 0) {
                return new String[]{str, str2};
            }
        }
        if (z12) {
            int length2 = strArr != null ? strArr.length : 0;
            while (i12 < length2 && str2.indexOf(strArr[i12]) < 0) {
                i12++;
            }
            if (i12 >= length2) {
                return new String[]{str, str2};
            }
        }
        return new String[]{str.replaceFirst(str2, this.mDoMainDest), this.mDoMainDest};
    }

    private void decideUrlSuffix(boolean z12, StringBuffer stringBuffer, String str) {
        if (!TextUtils.isEmpty(str)) {
            stringBuffer.append(str);
            z12 = true;
        }
        if (z12) {
            stringBuffer.append(".jpg");
        }
    }

    private boolean decideUrlWH(boolean z12, StringBuffer stringBuffer, ImageStrategyExtra.ImageUrlInfo imageUrlInfo, int i12, int i13, double d12, double d13, int i14, CutType cutType, boolean z13) {
        ImageSize imageSize;
        int i15;
        int i16;
        int i17;
        int i18;
        if (i14 > 0) {
            double d14 = i14;
            if (!isNetworkSlow()) {
                d12 = d13;
            }
            i14 = (int) (d14 * d12);
        }
        if (i14 < 0) {
            imageSize = (imageUrlInfo == null || (i17 = imageUrlInfo.width) <= 0 || (i18 = imageUrlInfo.height) <= 0) ? null : new ImageSize(true, false, i17, i18);
        } else if (i12 >= 0 && i13 >= 0) {
            imageSize = matchWH2CDN10000(i12, i13, i14, z13);
            imageSize.keep = false;
        } else if (imageUrlInfo == null || (i15 = imageUrlInfo.width) <= 0 || (i16 = imageUrlInfo.height) <= 0) {
            int iTaobaoCDNPatten = (cutType == null || cutType == CutType.non) ? taobaoCDNPatten((int) (i14 * this.mDip), true, z13) : taoXZCDN((int) (i14 * this.mDip), true, z13);
            imageSize = new ImageSize(iTaobaoCDNPatten, iTaobaoCDNPatten);
        } else {
            imageSize = matchWH2CDN10000(i15, i16, i14, z13);
        }
        if (imageSize == null) {
            return false;
        }
        if (!z12) {
            stringBuffer.append('_');
        }
        stringBuffer.append(imageSize.width);
        stringBuffer.append('x');
        stringBuffer.append(imageSize.height);
        if (imageSize.keep && imageUrlInfo != null) {
            stringBuffer.append(imageUrlInfo.f49018cj);
        } else if (!imageSize.limitWH && cutType != null) {
            stringBuffer.append(cutType.getCutType());
        }
        return true;
    }

    private void decideUrlWebP(StringBuffer stringBuffer, boolean z12, boolean z13) {
        if (z12 || (z13 && this.mWebpOn && isSupportWebP())) {
            stringBuffer.append("_.webp");
        }
    }

    private boolean decideValueByNetwork(boolean z12, StringBuffer stringBuffer, String str, String str2) {
        if (!isNetworkSlow()) {
            str = str2;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!z12) {
            stringBuffer.append('_');
        }
        stringBuffer.append(str);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0043  */
    /* JADX WARN: Code duplicated, block: B:31:0x0050  */
    private int findBestLevel(int[] iArr, int i12, int i13) {
        int length = iArr.length;
        byte b12 = -1;
        while (i12 >= 0 && i12 < length) {
            int i14 = iArr[i12];
            if (i13 > i14) {
                if (b12 >= 0) {
                    if (b12 == 2) {
                        break;
                    }
                } else {
                    b12 = 1;
                }
                i12++;
            } else {
                if (i13 >= i14) {
                    break;
                }
                if (b12 >= 0) {
                    if (b12 == 1) {
                        break;
                    }
                } else {
                    b12 = 2;
                }
                i12--;
            }
        }
        if (i12 < 0) {
            i12 = 0;
        } else if (i12 >= length) {
            i12 = length - 1;
        } else if (b12 == 1) {
            if (i13 <= (this.mLevelRatio + 1.0f) * iArr[i12 - 1]) {
                i12--;
            } else if (b12 == 2) {
                if (i13 > (this.mLevelRatio + 1.0f) * iArr[i12]) {
                    i12++;
                }
            }
        } else if (b12 == 2) {
            if (i13 > (this.mLevelRatio + 1.0f) * iArr[i12]) {
                i12++;
            }
        }
        return iArr[i12];
    }

    public static TaobaoImageUrlStrategy getInstance() {
        return TImageUrlStrategyHolder.instance;
    }

    private boolean isExcludeUrl(String[] strArr, String str, String str2) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (strArr != null) {
            if (str2 == null && (uri = Uri.parse(str)) != null) {
                str2 = uri.getHost();
            }
            for (String str3 : strArr) {
                if (str3.equals(str2)) {
                    return true;
                }
            }
        }
        if (this.mFuzzyExcludePath != null) {
            int i12 = 0;
            while (true) {
                String[] strArr2 = this.mFuzzyExcludePath;
                if (i12 >= strArr2.length) {
                    break;
                }
                if (str.indexOf(strArr2[i12]) >= 0) {
                    return true;
                }
                i12++;
            }
        }
        return false;
    }

    private boolean isHeifAllowedWithBiz(int i12) {
        int[] iArr = this.mHeifBizWhiteList;
        if (iArr == null || iArr.length <= 0) {
            return true;
        }
        for (int i13 : iArr) {
            if (i13 == i12) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidSizes(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return false;
        }
        int length = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int i14 = iArr[i12];
            if (i13 >= i14) {
                return false;
            }
            i12++;
            i13 = i14;
        }
        return true;
    }

    private ImageSize matchWH2CDN10000(int i12, int i13, int i14) {
        return matchWH2CDN10000(i12, i13, i14, true);
    }

    public String decideUrl(String str, int i12) {
        return decideUrl(str, i12, "", CutType.non);
    }

    public float getDip() {
        return this.mDip;
    }

    public void initDip(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) context.getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
            float f12 = displayMetrics.density;
            this.mDip = f12;
            this.mIsLowQuality = f12 > 2.0f;
        }
    }

    public synchronized void initImageUrlStrategy(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, HashMap<String, ServiceImageSwitch> map, String str, String str2, String str3, int[] iArr7, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, boolean z12, boolean z13, String str4, boolean z14) {
        try {
            this.mWebpOn = z14;
            this.mGlobalSwitch = z12;
            if (z12) {
                setAliCdnDomain(strArr2);
                setCdnSize(iArr);
                setCdn10000WidthSize(iArr2);
                setCdn10000HeightSize(iArr3);
                setXzCdnSize(iArr4);
                setLevelModelCdnSize(iArr5);
                setLevelModelXzCdnSize(iArr6);
                setLevelRatio(str4);
                setServiceIamgeSwitch(map);
                setDoMainDest(str);
                this.mDomainSwitch = z13;
                setExactExcludeDomain(strArr3);
                setFuzzyExcludePath(strArr4);
                setExcludeDomainPath(strArr);
                if (TextUtils.isEmpty(str2)) {
                    str2 = "gw.alicdn.com";
                }
                this.mHeifImageDomain = str2;
                this.mHeifBizWhiteList = iArr7;
                if (TextUtils.isEmpty(str3)) {
                    str3 = SPECIAL_DOMAIN_DEST;
                }
                this.mSpecialDomain = str3;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean isCdnImage(UriCDNInfo uriCDNInfo) {
        return isCdnImage(uriCDNInfo.url, uriCDNInfo.host);
    }

    public boolean isDomainSwitch() {
        return this.mDomainSwitch;
    }

    public boolean isInCDN(int i12) {
        int i13 = 0;
        while (true) {
            int[] iArr = this.mCdnSizes;
            if (i13 >= iArr.length) {
                return false;
            }
            if (iArr[i13] == i12) {
                return true;
            }
            i13++;
        }
    }

    public boolean isNetworkSlow() {
        long jNanoTime = System.nanoTime();
        if (jNanoTime - this.mLastUpdateTime > 2000000000) {
            this.mIsNetworkSlow = ImageInitBusinss.getInstance() != null && ImageInitBusinss.getInstance().getStrategySupport().isNetworkSlow();
            this.mLastUpdateTime = jNanoTime;
        }
        return this.mIsNetworkSlow;
    }

    public boolean isStrictCdnImage(UriCDNInfo uriCDNInfo) {
        String str = uriCDNInfo.host;
        if (!isExcludeUrl(this.mStrictCDNDomainBlackList, uriCDNInfo.url, str) && str != null) {
            int i12 = 0;
            while (true) {
                String[] strArr = this.mStrictCDNDomainWhiteList;
                if (i12 >= strArr.length) {
                    break;
                }
                if (str.indexOf(strArr[i12]) >= 0) {
                    return true;
                }
                i12++;
            }
        }
        return false;
    }

    public boolean isSupportWebP() {
        return ImageInitBusinss.getInstance() != null && ImageInitBusinss.getInstance().getStrategySupport().isSupportWebP();
    }

    public int matchSize(int i12) {
        if (this.mCdnSizes.length <= 0) {
            return i12;
        }
        int i13 = 0;
        while (true) {
            int[] iArr = this.mCdnSizes;
            if (i13 >= iArr.length - 1) {
                return iArr[iArr.length - 1];
            }
            int i14 = iArr[i13];
            i13++;
            int i15 = iArr[i13];
            int i16 = i12 - i14;
            int i17 = i15 - i12;
            if (i16 >= 0 && i17 >= 0) {
                return i16 < i17 ? i14 : i15;
            }
        }
    }

    public TaobaoImageUrlStrategy setAliCdnDomain(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.mLooseCDNDomainWhiteList = strArr;
        }
        return this;
    }

    public TaobaoImageUrlStrategy setCdn10000HeightSize(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.mCdn10000Height = CDN10000Height;
            return this;
        }
        this.mCdn10000Height = iArr;
        return this;
    }

    public TaobaoImageUrlStrategy setCdn10000WidthSize(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.mCdn10000Width = CDN10000Width;
            return this;
        }
        this.mCdn10000Width = iArr;
        return this;
    }

    public TaobaoImageUrlStrategy setCdnSize(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.mCdnSizes = CDN;
            return this;
        }
        this.mCdnSizes = iArr;
        return this;
    }

    public TaobaoImageUrlStrategy setDoMainDest(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mDoMainDest = "gw.alicdn.com";
            return this;
        }
        this.mDoMainDest = str;
        return this;
    }

    public TaobaoImageUrlStrategy setExactExcludeDomain(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            this.mLooseCDNDomainBlackList = LOOSE_CDN_DOMAIN_BLACK_LIST;
            return this;
        }
        this.mLooseCDNDomainBlackList = strArr;
        return this;
    }

    public TaobaoImageUrlStrategy setExcludeDomainPath(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.mLooseConvergenceBlackList = strArr;
        }
        return this;
    }

    public TaobaoImageUrlStrategy setFuzzyExcludePath(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            this.mFuzzyExcludePath = FUZZY_EXCLUDE_PATH;
            return this;
        }
        this.mFuzzyExcludePath = strArr;
        return this;
    }

    public TaobaoImageUrlStrategy setLevelModelCdnSize(int[] iArr) {
        if (isValidSizes(iArr)) {
            this.mLevelModelCdnSizes = iArr;
        }
        return this;
    }

    public TaobaoImageUrlStrategy setLevelModelXzCdnSize(int[] iArr) {
        if (isValidSizes(iArr)) {
            this.mLevelModelXzCdnSizes = iArr;
        }
        return this;
    }

    public TaobaoImageUrlStrategy setLevelRatio(String str) {
        try {
            this.mLevelRatio = Float.parseFloat(str);
        } catch (Exception unused) {
        }
        float f12 = this.mLevelRatio;
        if (f12 < 0.0f || f12 > 1.0f) {
            this.mLevelRatio = DEFAULT_LEVEL_RATIO;
        }
        return this;
    }

    public TaobaoImageUrlStrategy setServiceIamgeSwitch(HashMap<String, ServiceImageSwitch> map) {
        this.mServiceImageSwitchList = map;
        return this;
    }

    public TaobaoImageUrlStrategy setXzCdnSize(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.mXzCdnSizes = XZCDN;
            return this;
        }
        this.mXzCdnSizes = iArr;
        return this;
    }

    public String strictConvergenceUrl(UriCDNInfo uriCDNInfo, boolean z12) {
        return convergenceUrl(this.mStrictCDNDomainWhiteList, this.mStrictConvergenceBlackList, uriCDNInfo.url, uriCDNInfo.host, z12)[0];
    }

    public int taoXZCDN(int i12, boolean z12, boolean z13) {
        if (z13) {
            int[] iArr = this.mLevelModelXzCdnSizes;
            return findBestLevel(iArr, iArr.length / 2, i12);
        }
        int[] iArr2 = this.mXzCdnSizes;
        return iArr2[binarySearch(iArr2, i12, z12)];
    }

    public int taobaoCDN10000Height(int i12, boolean z12) {
        return this.mCdn10000Height[binarySearch(this.mCdn10000Height, i12, z12)];
    }

    public int taobaoCDN10000Width(int i12, boolean z12) {
        return this.mCdn10000Width[binarySearch(this.mCdn10000Width, i12, z12)];
    }

    public int taobaoCDNPatten(int i12, boolean z12) {
        return taobaoCDNPatten(i12, z12, true);
    }

    public void updateStrictCDNDomainBlackList(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.mStrictCDNDomainBlackList = strArr;
    }

    public void updateStrictCDNDomainWhiteList(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.mStrictCDNDomainWhiteList = strArr;
    }

    public void updateStrictConvergenceBlackList(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.mStrictConvergenceBlackList = strArr;
    }

    private ImageSize matchWH2CDN10000(int i12, int i13, int i14, boolean z12) {
        boolean z13 = true;
        boolean z14 = false;
        if ((i12 == 10000 && i13 == 10000) || (i12 == 0 && i13 == 0)) {
            i12 = taobaoCDNPatten((int) (i14 * this.mDip), true, z12);
            i13 = i12;
            z13 = false;
        } else {
            if (i13 == 10000) {
                i12 = taobaoCDN10000Width((int) (i14 * this.mDip), true);
                i13 = 10000;
            } else if (i12 == 10000) {
                i13 = taobaoCDN10000Height((int) (i14 * this.mDip), true);
                i12 = 10000;
            }
            z13 = false;
            z14 = true;
        }
        return new ImageSize(z13, z14, i12, i13);
    }

    public String decideUrl(String str, int i12, String str2) {
        return decideUrl(str, i12, "", CutType.non);
    }

    public boolean isCdnImage(String str) {
        return isCdnImage(str, null);
    }

    public int taobaoCDNPatten(int i12, boolean z12, boolean z13) {
        if (z13) {
            int[] iArr = this.mLevelModelCdnSizes;
            return findBestLevel(iArr, iArr.length / 2, i12);
        }
        int[] iArr2 = this.mCdnSizes;
        return iArr2[binarySearch(iArr2, i12, z12)];
    }

    private boolean isCdnImage(String str, String str2) {
        Uri uri;
        if (isExcludeUrl(this.mLooseCDNDomainBlackList, str, str2)) {
            return false;
        }
        if (str2 == null && (uri = Uri.parse(str)) != null) {
            str2 = uri.getHost();
        }
        if (str2 != null) {
            int i12 = 0;
            while (true) {
                String[] strArr = this.mLooseCDNDomainWhiteList;
                if (i12 >= strArr.length) {
                    break;
                }
                if (str2.indexOf(strArr[i12]) >= 0) {
                    return true;
                }
                i12++;
            }
        }
        return false;
    }

    @Deprecated
    public String decideUrl(String str, int i12, String str2, CutType cutType) {
        return decideUrl(str, i12, str2, cutType, -1, -1, true, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x0201 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x0206  */
    /* JADX WARN: Code duplicated, block: B:119:0x0210  */
    /* JADX WARN: Code duplicated, block: B:121:0x0219  */
    /* JADX WARN: Code duplicated, block: B:123:0x0223  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:167:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:181:0x0335  */
    /* JADX WARN: Code duplicated, block: B:186:0x035c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0381  */
    /* JADX WARN: Code duplicated, block: B:203:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01cc  */
    public String decideUrl(String str, int i12, ImageStrategyConfig imageStrategyConfig) {
        String str2;
        double lowNetScale;
        double highNetScale;
        String suffix;
        boolean zBooleanValue;
        String imageQuality;
        String imageQuality2;
        String imageSharpen;
        String imageSharpen2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean zContains;
        boolean z12;
        boolean z13;
        IImageExtendedSupport imageExtendedSupport;
        String str7;
        String string;
        int iLastIndexOf;
        String strSubstring;
        if (imageStrategyConfig.isSkipped()) {
            return str;
        }
        if (str == null) {
            Logger.w(Logger.COMMON_TAG, "origin url is null", new Object[0]);
            return null;
        }
        String strChangeUrl = changeUrl(str);
        UriCDNInfo uriCDNInfo = new UriCDNInfo(strChangeUrl);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            return OssImageUrlStrategy.getInstance().decideUrl(strChangeUrl, i12, imageStrategyConfig);
        }
        if (!isCdnImage(uriCDNInfo)) {
            Logger.w(Logger.COMMON_TAG, "origin not cdn url:%s", str);
            return str;
        }
        String str8 = uriCDNInfo.host;
        if (!(imageStrategyConfig.isEnabledMergeDomain() == null && this.mDomainSwitch) && (imageStrategyConfig.isEnabledMergeDomain() == null || !imageStrategyConfig.isEnabledMergeDomain().booleanValue())) {
            str2 = strChangeUrl;
        } else {
            String[] strArrConvergenceUrl = convergenceUrl(uriCDNInfo, false);
            String str9 = strArrConvergenceUrl[0];
            str8 = strArrConvergenceUrl[1];
            str2 = str9;
        }
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str2);
        if (baseUrlInfo.base.endsWith("_sum.jpg")) {
            baseUrlInfo.base = h.b(8, 0, baseUrlInfo.base);
        } else if (baseUrlInfo.base.endsWith("_m.jpg") || baseUrlInfo.base.endsWith("_b.jpg")) {
            baseUrlInfo.base = h.b(6, 0, baseUrlInfo.base);
        }
        ImageStrategyExtra.parseImageUrl(baseUrlInfo.base, baseUrlInfo);
        if (baseUrlInfo.existCo || baseUrlInfo.existCi) {
            return str2;
        }
        StringBuffer stringBuffer = new StringBuffer(baseUrlInfo.base.length() + 27);
        stringBuffer.append(baseUrlInfo.base);
        String name = imageStrategyConfig.getName();
        ServiceImageSwitch serviceImageSwitch = (!this.mGlobalSwitch || this.mServiceImageSwitchList == null || TextUtils.isEmpty(name)) ? null : this.mServiceImageSwitchList.get(name);
        if (serviceImageSwitch != null) {
            lowNetScale = serviceImageSwitch.getLowNetScale();
            highNetScale = serviceImageSwitch.getHighNetScale();
            suffix = serviceImageSwitch.getSuffix();
            zBooleanValue = !serviceImageSwitch.isUseCdnSizes();
        } else {
            lowNetScale = 0.7d;
            highNetScale = 1.0d;
            suffix = "";
            zBooleanValue = true;
        }
        String str10 = suffix;
        if (imageStrategyConfig.isEnabledLevelModel() != null) {
            zBooleanValue = imageStrategyConfig.isEnabledLevelModel().booleanValue();
        }
        String str11 = str8;
        boolean zDecideUrlWH = decideUrlWH(false, stringBuffer, baseUrlInfo, imageStrategyConfig.getFinalWidth(), imageStrategyConfig.getFinalHeight(), lowNetScale, highNetScale, i12, imageStrategyConfig.getCutType(), zBooleanValue);
        if (imageStrategyConfig.isShortEdgeEnable().booleanValue() && str.contains(SHORT_SCALE)) {
            stringBuffer.append("xl");
        }
        if (i12 < 0 && !TextUtils.isEmpty(baseUrlInfo.quality)) {
            imageQuality = baseUrlInfo.quality;
        } else {
            if (imageStrategyConfig.isEnabledQuality() == null || imageStrategyConfig.isEnabledQuality().booleanValue()) {
                if (imageStrategyConfig.getFinalImageQuality() != null) {
                    imageQuality = imageStrategyConfig.getFinalImageQuality().getImageQuality();
                } else if (serviceImageSwitch != null) {
                    imageQuality = serviceImageSwitch.getLowNetQ();
                    imageQuality2 = serviceImageSwitch.getHighNetQ();
                } else {
                    imageQuality = (this.mIsLowQuality ? ImageQuality.q50 : ImageQuality.q75).getImageQuality();
                    imageQuality2 = (this.mIsLowQuality ? ImageQuality.q75 : ImageQuality.q90).getImageQuality();
                }
                if (imageQuality != null && imageQuality2 != null) {
                    if (!decideValueByNetwork(zDecideUrlWH, stringBuffer, imageQuality, imageQuality2) || zDecideUrlWH) {
                        zDecideUrlWH = true;
                    } else {
                        zDecideUrlWH = false;
                    }
                }
                if (i12 >= 0 && !TextUtils.isEmpty(baseUrlInfo.sharpen)) {
                    str4 = baseUrlInfo.sharpen;
                } else {
                    if (imageStrategyConfig.isEnabledSharpen() != null || imageStrategyConfig.isEnabledSharpen().booleanValue()) {
                        ImageSharpen imageSharpen3 = ImageSharpen.non;
                        imageSharpen = imageSharpen3.getImageSharpen();
                        imageSharpen2 = imageSharpen3.getImageSharpen();
                        if (serviceImageSwitch != null) {
                            imageSharpen = serviceImageSwitch.getLowNetSharpen();
                            imageSharpen2 = serviceImageSwitch.getHighNetSharpen();
                        }
                        str3 = imageSharpen2;
                        str4 = imageSharpen;
                    } else {
                        str4 = null;
                    }
                    if (str4 != null && str3 != null) {
                        if (!decideValueByNetwork(zDecideUrlWH, stringBuffer, str4, str3) || zDecideUrlWH) {
                            zDecideUrlWH = true;
                        } else {
                            zDecideUrlWH = false;
                        }
                    }
                    decideUrlSuffix(zDecideUrlWH, stringBuffer, str10);
                    if (imageStrategyConfig.isForcedWebPOn()) {
                        decideUrlWebP(stringBuffer, true, true);
                        str5 = str11;
                    } else {
                        if (!isHeifAllowedWithBiz(imageStrategyConfig.getBizId()) && ImageInitBusinss.getInstance() != null && (imageExtendedSupport = ImageInitBusinss.getInstance().getImageExtendedSupport()) != null && imageExtendedSupport.isHEIFSupported() && !baseUrlInfo.suffix.contains("imgheiftag=0") && !TextUtils.isEmpty(str11)) {
                            str5 = str11;
                            int iIndexOf = stringBuffer.indexOf(str5);
                            if (iIndexOf >= 0) {
                                if (imageExtendedSupport.isHEIFPngSupported() || !stringBuffer.toString().contains(".png")) {
                                    str6 = Logger.COMMON_TAG;
                                    stringBuffer.replace(iIndexOf, str5.length() + iIndexOf, this.mHeifImageDomain);
                                    str7 = this.mHeifImageDomain;
                                    stringBuffer.append("_.heic");
                                } else if (Logger.isLoggable(Logger.LEVEL_I)) {
                                    str6 = Logger.COMMON_TAG;
                                    Logger.i(str6, "outString =" + ((Object) stringBuffer) + "," + iIndexOf + "," + (str5.length() + iIndexOf) + "," + this.mHeifImageDomain + ",isHEIFPngSupported()=" + imageExtendedSupport.isHEIFPngSupported(), new Object[0]);
                                }
                                if (ImageStrategyConfig.isUseSpecialDomain && !TextUtils.isEmpty(str7) && ((str7.equals(this.mDoMainDest) || str7.equals(this.mHeifImageDomain)) && (iLastIndexOf = str.lastIndexOf(MMYYInputEditText.Separator) + 1) > 0 && iLastIndexOf < str.length() && !TextUtils.isEmpty(this.mSpecialDomain))) {
                                    strSubstring = str.substring(iLastIndexOf);
                                    if (strSubstring.startsWith(SHORT_SCALE) && strSubstring.contains("pixelsss")) {
                                        int iIndexOf2 = stringBuffer.indexOf(str7);
                                        stringBuffer.replace(iIndexOf2, str7.length() + iIndexOf2, this.mSpecialDomain);
                                    }
                                }
                                stringBuffer.append(baseUrlInfo.suffix);
                                string = stringBuffer.toString();
                                if (Logger.isLoggable(Logger.LEVEL_D)) {
                                    Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                                }
                                if (ImageStrategyConfig.isWebpDegrade || Build.VERSION.SDK_INT != 28) {
                                    return string;
                                }
                                return ((string.contains(SHORT_SCALE) || !string.endsWith("jpg_.heic")) && !string.endsWith("jpg_.webp")) ? string : h.b(6, 0, string);
                            }
                            str7 = str5;
                            if (ImageStrategyConfig.isUseSpecialDomain) {
                                strSubstring = str.substring(iLastIndexOf);
                                if (strSubstring.startsWith(SHORT_SCALE)) {
                                    int iIndexOf3 = stringBuffer.indexOf(str7);
                                    stringBuffer.replace(iIndexOf3, str7.length() + iIndexOf3, this.mSpecialDomain);
                                }
                            }
                            stringBuffer.append(baseUrlInfo.suffix);
                            string = stringBuffer.toString();
                            if (Logger.isLoggable(Logger.LEVEL_D)) {
                                Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                            }
                            if (ImageStrategyConfig.isWebpDegrade) {
                                return string;
                            }
                            return string;
                        }
                        str5 = str11;
                        str6 = Logger.COMMON_TAG;
                        zContains = baseUrlInfo.suffix.contains("imgwebptag=0");
                        if (serviceImageSwitch != null || serviceImageSwitch.isUseWebp()) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!zContains || (!(imageStrategyConfig.isEnabledWebP() == null && z12) && (imageStrategyConfig.isEnabledWebP() == null || !imageStrategyConfig.isEnabledWebP().booleanValue()))) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        decideUrlWebP(stringBuffer, false, z13);
                        str7 = str5;
                        if (ImageStrategyConfig.isUseSpecialDomain) {
                            strSubstring = str.substring(iLastIndexOf);
                            if (strSubstring.startsWith(SHORT_SCALE)) {
                                int iIndexOf4 = stringBuffer.indexOf(str7);
                                stringBuffer.replace(iIndexOf4, str7.length() + iIndexOf4, this.mSpecialDomain);
                            }
                        }
                        stringBuffer.append(baseUrlInfo.suffix);
                        string = stringBuffer.toString();
                        if (Logger.isLoggable(Logger.LEVEL_D)) {
                            Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                        }
                        if (ImageStrategyConfig.isWebpDegrade) {
                            return string;
                        }
                        return string;
                    }
                    str6 = Logger.COMMON_TAG;
                    str7 = str5;
                    if (ImageStrategyConfig.isUseSpecialDomain) {
                        strSubstring = str.substring(iLastIndexOf);
                        if (strSubstring.startsWith(SHORT_SCALE)) {
                            int iIndexOf5 = stringBuffer.indexOf(str7);
                            stringBuffer.replace(iIndexOf5, str7.length() + iIndexOf5, this.mSpecialDomain);
                        }
                    }
                    stringBuffer.append(baseUrlInfo.suffix);
                    string = stringBuffer.toString();
                    if (Logger.isLoggable(Logger.LEVEL_D)) {
                        Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                    }
                    if (ImageStrategyConfig.isWebpDegrade) {
                        return string;
                    }
                    return string;
                }
                str3 = str4;
                if (str4 != null) {
                    if (decideValueByNetwork(zDecideUrlWH, stringBuffer, str4, str3)) {
                        zDecideUrlWH = true;
                    } else {
                        zDecideUrlWH = true;
                    }
                }
                decideUrlSuffix(zDecideUrlWH, stringBuffer, str10);
                if (imageStrategyConfig.isForcedWebPOn()) {
                    decideUrlWebP(stringBuffer, true, true);
                    str5 = str11;
                } else {
                    if (!isHeifAllowedWithBiz(imageStrategyConfig.getBizId())) {
                        str5 = str11;
                        str6 = Logger.COMMON_TAG;
                        zContains = baseUrlInfo.suffix.contains("imgwebptag=0");
                        if (serviceImageSwitch != null) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (zContains) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        decideUrlWebP(stringBuffer, false, z13);
                        str7 = str5;
                    } else {
                        str5 = str11;
                        str6 = Logger.COMMON_TAG;
                        zContains = baseUrlInfo.suffix.contains("imgwebptag=0");
                        if (serviceImageSwitch != null) {
                            z12 = true;
                        } else {
                            z12 = true;
                        }
                        if (zContains) {
                            z13 = false;
                        } else {
                            z13 = false;
                        }
                        decideUrlWebP(stringBuffer, false, z13);
                        str7 = str5;
                    }
                    if (ImageStrategyConfig.isUseSpecialDomain) {
                        strSubstring = str.substring(iLastIndexOf);
                        if (strSubstring.startsWith(SHORT_SCALE)) {
                            int iIndexOf6 = stringBuffer.indexOf(str7);
                            stringBuffer.replace(iIndexOf6, str7.length() + iIndexOf6, this.mSpecialDomain);
                        }
                    }
                    stringBuffer.append(baseUrlInfo.suffix);
                    string = stringBuffer.toString();
                    if (Logger.isLoggable(Logger.LEVEL_D)) {
                        Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                    }
                    if (ImageStrategyConfig.isWebpDegrade) {
                        return string;
                    }
                    return string;
                }
                str6 = Logger.COMMON_TAG;
                str7 = str5;
                if (ImageStrategyConfig.isUseSpecialDomain) {
                    strSubstring = str.substring(iLastIndexOf);
                    if (strSubstring.startsWith(SHORT_SCALE)) {
                        int iIndexOf7 = stringBuffer.indexOf(str7);
                        stringBuffer.replace(iIndexOf7, str7.length() + iIndexOf7, this.mSpecialDomain);
                    }
                }
                stringBuffer.append(baseUrlInfo.suffix);
                string = stringBuffer.toString();
                if (Logger.isLoggable(Logger.LEVEL_D)) {
                    Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
                }
                if (ImageStrategyConfig.isWebpDegrade) {
                    return string;
                }
                return string;
            }
            imageQuality = null;
        }
        imageQuality2 = imageQuality;
        if (imageQuality != null) {
            if (decideValueByNetwork(zDecideUrlWH, stringBuffer, imageQuality, imageQuality2)) {
                zDecideUrlWH = true;
            } else {
                zDecideUrlWH = true;
            }
        }
        if (i12 >= 0) {
            if (imageStrategyConfig.isEnabledSharpen() != null) {
            }
            ImageSharpen imageSharpen4 = ImageSharpen.non;
            imageSharpen = imageSharpen4.getImageSharpen();
            imageSharpen2 = imageSharpen4.getImageSharpen();
            if (serviceImageSwitch != null) {
                imageSharpen = serviceImageSwitch.getLowNetSharpen();
                imageSharpen2 = serviceImageSwitch.getHighNetSharpen();
            }
            str3 = imageSharpen2;
            str4 = imageSharpen;
        } else {
            if (imageStrategyConfig.isEnabledSharpen() != null) {
            }
            ImageSharpen imageSharpen5 = ImageSharpen.non;
            imageSharpen = imageSharpen5.getImageSharpen();
            imageSharpen2 = imageSharpen5.getImageSharpen();
            if (serviceImageSwitch != null) {
                imageSharpen = serviceImageSwitch.getLowNetSharpen();
                imageSharpen2 = serviceImageSwitch.getHighNetSharpen();
            }
            str3 = imageSharpen2;
            str4 = imageSharpen;
        }
        if (str4 != null) {
            if (decideValueByNetwork(zDecideUrlWH, stringBuffer, str4, str3)) {
                zDecideUrlWH = true;
            } else {
                zDecideUrlWH = true;
            }
        }
        decideUrlSuffix(zDecideUrlWH, stringBuffer, str10);
        if (imageStrategyConfig.isForcedWebPOn()) {
            decideUrlWebP(stringBuffer, true, true);
            str5 = str11;
        } else {
            if (!isHeifAllowedWithBiz(imageStrategyConfig.getBizId())) {
                str5 = str11;
                str6 = Logger.COMMON_TAG;
                zContains = baseUrlInfo.suffix.contains("imgwebptag=0");
                if (serviceImageSwitch != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (zContains) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                decideUrlWebP(stringBuffer, false, z13);
                str7 = str5;
            } else {
                str5 = str11;
                str6 = Logger.COMMON_TAG;
                zContains = baseUrlInfo.suffix.contains("imgwebptag=0");
                if (serviceImageSwitch != null) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (zContains) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                decideUrlWebP(stringBuffer, false, z13);
                str7 = str5;
            }
            if (ImageStrategyConfig.isUseSpecialDomain) {
                strSubstring = str.substring(iLastIndexOf);
                if (strSubstring.startsWith(SHORT_SCALE)) {
                    int iIndexOf8 = stringBuffer.indexOf(str7);
                    stringBuffer.replace(iIndexOf8, str7.length() + iIndexOf8, this.mSpecialDomain);
                }
            }
            stringBuffer.append(baseUrlInfo.suffix);
            string = stringBuffer.toString();
            if (Logger.isLoggable(Logger.LEVEL_D)) {
                Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
            }
            if (ImageStrategyConfig.isWebpDegrade) {
                return string;
            }
            return string;
        }
        str6 = Logger.COMMON_TAG;
        str7 = str5;
        if (ImageStrategyConfig.isUseSpecialDomain) {
            strSubstring = str.substring(iLastIndexOf);
            if (strSubstring.startsWith(SHORT_SCALE)) {
                int iIndexOf9 = stringBuffer.indexOf(str7);
                stringBuffer.replace(iIndexOf9, str7.length() + iIndexOf9, this.mSpecialDomain);
            }
        }
        stringBuffer.append(baseUrlInfo.suffix);
        string = stringBuffer.toString();
        if (Logger.isLoggable(Logger.LEVEL_D)) {
            Logger.d(str6, "Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), name, str2, string);
        }
        if (ImageStrategyConfig.isWebpDegrade) {
            return string;
        }
        return string;
    }

    public static class ImageSize {
        public int height;
        public boolean keep;
        public boolean limitWH;
        public int width;

        public ImageSize(boolean z12, boolean z13, int i12, int i13) {
            this.keep = z12;
            this.limitWH = z13;
            this.width = i12;
            this.height = i13;
        }

        public ImageSize(int i12, int i13) {
            this(false, false, i12, i13);
        }
    }

    public boolean isExcludeUrl(String str) {
        return isExcludeUrl(this.mLooseCDNDomainBlackList, str, null);
    }

    public String[] convergenceUrl(UriCDNInfo uriCDNInfo, boolean z12) {
        return convergenceUrl(this.mLooseCDNDomainWhiteList, this.mLooseConvergenceBlackList, uriCDNInfo.url, uriCDNInfo.host, z12);
    }

    public String convergenceUrl(String str) {
        return convergenceUrl(this.mLooseCDNDomainWhiteList, this.mLooseConvergenceBlackList, str, null, true)[0];
    }

    @Deprecated
    public String decideUrl(String str, int i12, String str2, CutType cutType, int i13, int i14, boolean z12, boolean z13, boolean z14) {
        String suffix;
        double lowNetScale;
        double d12;
        boolean z15;
        ServiceImageSwitch serviceImageSwitch;
        if (str == null) {
            Logger.i(Logger.COMMON_TAG, "origin url is null", new Object[0]);
            return null;
        }
        String strChangeUrl = changeUrl(str);
        UriCDNInfo uriCDNInfo = new UriCDNInfo(strChangeUrl);
        if (OssImageUrlStrategy.getInstance().isOssDomain(uriCDNInfo.host)) {
            return OssImageUrlStrategy.getInstance().decideUrl(strChangeUrl, i12, ImageStrategyConfig.newBuilderWithName("default").build());
        }
        if (!isCdnImage(uriCDNInfo)) {
            Logger.w(Logger.COMMON_TAG, "origin not cdn url:%s", strChangeUrl);
            return strChangeUrl;
        }
        if (this.mDomainSwitch) {
            strChangeUrl = convergenceUrl(uriCDNInfo, false)[0];
        }
        String str3 = strChangeUrl;
        ImageStrategyExtra.ImageUrlInfo baseUrlInfo = ImageStrategyExtra.getBaseUrlInfo(str3);
        if (baseUrlInfo.base.endsWith("_sum.jpg")) {
            baseUrlInfo.base = h.b(8, 0, baseUrlInfo.base);
        } else if (baseUrlInfo.base.endsWith("_m.jpg") || baseUrlInfo.base.endsWith("_b.jpg")) {
            baseUrlInfo.base = h.b(6, 0, baseUrlInfo.base);
        }
        ImageStrategyExtra.parseImageUrl(baseUrlInfo.base, baseUrlInfo);
        StringBuffer stringBuffer = new StringBuffer(baseUrlInfo.base.length() + 27);
        stringBuffer.append(baseUrlInfo.base);
        String imageQuality = (this.mIsLowQuality ? ImageQuality.q50 : ImageQuality.q75).getImageQuality();
        String imageQuality2 = (this.mIsLowQuality ? ImageQuality.q75 : ImageQuality.q90).getImageQuality();
        ImageSharpen imageSharpen = ImageSharpen.non;
        String imageSharpen2 = imageSharpen.getImageSharpen();
        String imageSharpen3 = imageSharpen.getImageSharpen();
        if (this.mGlobalSwitch && this.mServiceImageSwitchList != null && !TextUtils.isEmpty(str2) && (serviceImageSwitch = this.mServiceImageSwitchList.get(str2)) != null && z14) {
            boolean zIsUseWebp = serviceImageSwitch.isUseWebp();
            String lowNetQ = serviceImageSwitch.getLowNetQ();
            String highNetQ = serviceImageSwitch.getHighNetQ();
            imageSharpen2 = serviceImageSwitch.getLowNetSharpen();
            String highNetSharpen = serviceImageSwitch.getHighNetSharpen();
            lowNetScale = serviceImageSwitch.getLowNetScale();
            double highNetScale = serviceImageSwitch.getHighNetScale();
            suffix = serviceImageSwitch.getSuffix();
            d12 = highNetScale;
            z15 = zIsUseWebp;
            imageQuality = lowNetQ;
            imageQuality2 = highNetQ;
            imageSharpen3 = highNetSharpen;
        } else {
            suffix = "";
            lowNetScale = 0.7d;
            d12 = 1.0d;
            z15 = z12;
        }
        String str4 = imageSharpen3;
        double d13 = lowNetScale;
        String str5 = imageSharpen2;
        String str6 = imageQuality;
        String str7 = imageQuality2;
        String str8 = suffix;
        boolean zDecideUrlWH = decideUrlWH(false, stringBuffer, baseUrlInfo, i13, i14, d13, d12, i12, cutType, true);
        if (z13) {
            zDecideUrlWH = decideValueByNetwork(zDecideUrlWH, stringBuffer, str6, str7) || zDecideUrlWH;
        }
        decideUrlSuffix(decideValueByNetwork(zDecideUrlWH, stringBuffer, str5, str4) || zDecideUrlWH, stringBuffer, str8);
        decideUrlWebP(stringBuffer, false, z15 && !baseUrlInfo.suffix.contains("imgwebptag=0"));
        stringBuffer.append(baseUrlInfo.suffix);
        String string = stringBuffer.toString();
        if (Logger.isLoggable(Logger.LEVEL_D)) {
            Logger.d(Logger.COMMON_TAG, "[Non-Config] Dip=%.1f UISize=%d Area=%s\nOriginUrl=%s\nDecideUrl=%s", Float.valueOf(this.mDip), Integer.valueOf(i12), str2, str3, string);
        }
        return string;
    }
}
