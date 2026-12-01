package com.taobao.tao.image;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import com.taobao.tao.util.OssImageUrlStrategy;
import com.taobao.tao.util.TaobaoImageUrlStrategy;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageInitBusinss {
    public static final String ALI_CDN_DOMAIN = "aliCdnDomain";
    public static final String CDN_10000_HEIGHT = "cdn10000Height";
    public static final String CDN_10000_WIDTH = "cdn10000Width";
    public static final String CDN_IMAGE_SIZE = "cdnImageSizes";
    public static final String CONVERT_EXCLUDE_PATH = "domainConvertExcludePath";
    public static final String DOMAIN_DEST = "domainDest";
    public static final String DOMAIN_SWITCH = "domainSwitch";
    public static final String EXACT_EXCLUDE_DOMAIN = "exactExcludeDomain";
    public static final String FUZZY_EXCLUDE_PATH = "fuzzyExcludePath";
    public static final String GLOBAL_SWITCH = "globalSwitch";
    public static final String HEIF_BUSINESS_WHITE_LIST = "heifBizWhiteList";
    public static final String HEIF_IMAGE_DOMAIN = "heifImageDomain";
    public static final String IMAGE_CONFIG = "android_image_strategy_config";
    public static final String IMAGE_STRATEGY = "image_strategy";
    public static final String LEVEL_MODEL_SIZES = "levelModelImageSizes";
    public static final String LEVEL_MODEL_XZSIZES = "levelModelXZImageSizes";
    public static final String LEVEL_RATIO = "levelRatio";
    public static final String MODULES = "modules";
    public static final String OSS_CDN_DOMAIN = "ossCdnDomain";
    public static final String OSS_FUZZY_EXCLUDE = "ossFuzzyExclude";
    public static final String SPECIAL_IMAGE_DOMAIN = "specialImageDomain";
    public static final String STRICT_ALI_CDN_DOMAIN = "strictCDNDomainWL";
    public static final String STRICT_CONVERT_EXCLUDE_PATH = "strictDomainConvertBL";
    public static final String STRICT_EXACT_EXCLUDE_DOMAIN = "strictExactDomainBL";
    public static final String XZ_CDN_IMAGE_SIZE = "xzcdnImageSizes";
    private static HashMap<String, String> defaultConfig;
    private static ImageInitBusinss sInstance;
    private IImageExtendedSupport mImageExtendedSupport;
    private IImageStrategySupport mStrategySupport;

    static {
        HashMap<String, String> map = new HashMap<>();
        defaultConfig = map;
        map.put(GLOBAL_SWITCH, "1");
        defaultConfig.put(DOMAIN_SWITCH, "1");
        defaultConfig.put(MODULES, "default,search,detail,shop,weitao,weapp,weappsharpen,bala,home,tbchannel");
        defaultConfig.put("default", "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q75\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.SEARCH, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.DETAIL, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.SHOP, "{ \"highNetQ\": \"q75\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"s150\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.WEITAO, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q75\", \"highNetSharpen\": \"s110\", \"lowNetSharpen\": \"s110\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.WEAPP, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.WEAPPSHARPEN, "{ \"highNetQ\": \"q75\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"s150\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.BALA, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.HOME, "{ \"highNetQ\": \"q90\", \"lowNetQ\": \"q50\", \"highNetSharpen\": \"\", \"lowNetSharpen\": \"\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        defaultConfig.put(ImageStrategyConfig.TBCHANNEL, "{ \"highNetQ\": \"q50\", \"lowNetQ\": \"q30\", \"highNetSharpen\": \"s150\", \"lowNetSharpen\": \"s150\", \"highNetScale\": \"1\", \"lowNetScale\": \"1\", \"useWebP\": 1 }");
        sInstance = null;
    }

    public ImageInitBusinss(Application application, IImageStrategySupport iImageStrategySupport) {
        this.mStrategySupport = iImageStrategySupport;
        TaobaoImageUrlStrategy.getInstance().initDip(application);
        Logger.i(Logger.COMMON_TAG, "construct ImageInitBusinss with IImageStrategySupport(webp support:%b)", Boolean.valueOf(this.mStrategySupport.isSupportWebP()));
    }

    private HashMap<String, TaobaoImageUrlStrategy.ServiceImageSwitch> ary2ServiceImageSwitchArr(String[] strArr) {
        JSONObject object;
        HashMap<String, TaobaoImageUrlStrategy.ServiceImageSwitch> map = new HashMap<>();
        for (String str : strArr) {
            String configString = this.mStrategySupport.getConfigString(IMAGE_CONFIG, str, defaultConfig.get(str));
            if (!TextUtils.isEmpty(configString)) {
                try {
                    object = JSON.parseObject(configString);
                } catch (Exception e) {
                    e.printStackTrace();
                    object = null;
                }
                if (object != null) {
                    TaobaoImageUrlStrategy.ServiceImageSwitch serviceImageSwitch = new TaobaoImageUrlStrategy.ServiceImageSwitch();
                    serviceImageSwitch.setAreaName(str);
                    serviceImageSwitch.setUseWebp(str2Boolean(object.getString("useWebP")));
                    serviceImageSwitch.setHighNetQ(object.getString("highNetQ"));
                    serviceImageSwitch.setLowNetQ(object.getString("lowNetQ"));
                    serviceImageSwitch.setHighNetSharpen(object.getString("highNetSharpen"));
                    serviceImageSwitch.setLowNetSharpen(object.getString("lowNetSharpen"));
                    serviceImageSwitch.setHighNetScale(str2Double(object.getString("highNetScale")));
                    serviceImageSwitch.setLowNetScale(str2Double(object.getString("lowNetScale")));
                    serviceImageSwitch.useCdnSizes(str2Boolean(object.getString("useCdnSizes")));
                    map.put(str, serviceImageSwitch);
                }
            }
        }
        return map;
    }

    public static ImageInitBusinss getInstance() {
        return sInstance;
    }

    public static ImageInitBusinss newInstance(Application application, IImageStrategySupport iImageStrategySupport) {
        if (sInstance == null) {
            sInstance = new ImageInitBusinss(application, iImageStrategySupport);
        }
        return sInstance;
    }

    public static void setMinLogLevel(int i) {
        Logger.setMinLogLevel(i);
    }

    private boolean str2Boolean(String str) {
        return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str) || "1".equals(str);
    }

    private double str2Double(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 1.0d;
        }
    }

    private int str2Number(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private int[] string2IntArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = str2Number(strArrSplit[i]);
        }
        return iArr;
    }

    private String[] string2StrArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split(",");
    }

    public IImageExtendedSupport getImageExtendedSupport() {
        return this.mImageExtendedSupport;
    }

    public IImageStrategySupport getStrategySupport() {
        return this.mStrategySupport;
    }

    @SuppressLint({"NewApi"})
    public synchronized void notifyConfigsChange() {
        String configString = this.mStrategySupport.getConfigString(IMAGE_CONFIG, CDN_IMAGE_SIZE, "");
        String configString2 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, CDN_10000_WIDTH, "");
        String configString3 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, CDN_10000_HEIGHT, "");
        String configString4 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, XZ_CDN_IMAGE_SIZE, "");
        String configString5 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, LEVEL_MODEL_SIZES, "");
        String configString6 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, LEVEL_MODEL_XZSIZES, "");
        String configString7 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, DOMAIN_DEST, "");
        String configString8 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, ALI_CDN_DOMAIN, "");
        String configString9 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, OSS_CDN_DOMAIN, "");
        String configString10 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, EXACT_EXCLUDE_DOMAIN, "");
        String configString11 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, FUZZY_EXCLUDE_PATH, "");
        String configString12 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, OSS_FUZZY_EXCLUDE, "");
        String configString13 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, CONVERT_EXCLUDE_PATH, "");
        String configString14 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, LEVEL_RATIO, "");
        String configString15 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, DOMAIN_SWITCH, defaultConfig.get(DOMAIN_SWITCH));
        String configString16 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, GLOBAL_SWITCH, defaultConfig.get(GLOBAL_SWITCH));
        String configString17 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, HEIF_IMAGE_DOMAIN, "");
        String configString18 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, HEIF_BUSINESS_WHITE_LIST, "");
        String configString19 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, MODULES, defaultConfig.get(MODULES));
        String configString20 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, SPECIAL_IMAGE_DOMAIN, "");
        String configString21 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, STRICT_ALI_CDN_DOMAIN, "");
        String configString22 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, STRICT_EXACT_EXCLUDE_DOMAIN, "");
        String configString23 = this.mStrategySupport.getConfigString(IMAGE_CONFIG, STRICT_CONVERT_EXCLUDE_PATH, "");
        TaobaoImageUrlStrategy.getInstance().initImageUrlStrategy(string2IntArray(configString), string2IntArray(configString2), string2IntArray(configString3), string2IntArray(configString4), string2IntArray(configString5), string2IntArray(configString6), ary2ServiceImageSwitchArr(string2StrArray(configString19)), configString7, configString17, configString20, string2IntArray(configString18), string2StrArray(configString13), string2StrArray(configString8), string2StrArray(configString10), string2StrArray(configString11), str2Boolean(configString16), str2Boolean(configString15), configString14, true);
        OssImageUrlStrategy.getInstance().setupConfigs(string2StrArray(configString9), string2StrArray(configString12));
        TaobaoImageUrlStrategy.getInstance().updateStrictCDNDomainWhiteList(string2StrArray(configString21));
        TaobaoImageUrlStrategy.getInstance().updateStrictCDNDomainBlackList(string2StrArray(configString22));
        TaobaoImageUrlStrategy.getInstance().updateStrictConvergenceBlackList(string2StrArray(configString23));
        Logger.i(Logger.COMMON_TAG, "orange notify(%s) update\ncdnImageSize:%s\ncdn10000Width:%s\ncdn10000Height:%s\nxzCdnSize:%s\nlevelModelSizes:%s\nlevelModelXzSizes:%s\ndomainDest:%s\nheifDomain:%s\nheifBizWL:%s\ndomainSwitch:%s\nglobalSwitch:%s\naliCdnDomain:%s\nexactExcludePath:%s\nfuzzyExcludePath:%s\nconvertExcludePath:%s\nmodules:%s\nlevelRatio:%s\nossCdnDomains:%s\nossFuzzyExcludes:%s\nstrictCDNDomainWL:%s\nstrictExactDomainBL:%s\nstrictDomainConvertBL:%s", IMAGE_CONFIG, configString, configString2, configString3, configString4, configString5, configString6, configString7, configString17, configString18, configString15, configString16, configString8, configString10, configString11, configString13, configString19, configString14, configString9, configString12, configString21, configString22, configString23);
    }

    public void setImageExtendedSupport(IImageExtendedSupport iImageExtendedSupport) {
        this.mImageExtendedSupport = iImageExtendedSupport;
    }
}
