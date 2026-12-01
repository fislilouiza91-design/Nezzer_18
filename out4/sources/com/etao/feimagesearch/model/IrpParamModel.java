package com.etao.feimagesearch.model;

import am1.d;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.taobao.windvane.extra.uc.m;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.etao.feimagesearch.config.bean.ImageRule;
import com.huawei.hms.framework.common.ContainerUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.HashMap;
import java.util.Map;
import xf1.e;
import zf1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IrpParamModel extends UniversalParamModel {
    public static String DEFAULT_H5_URL = "http://market.m.taobao.com/app/s-nx-page/s-imagesearch/p/index";
    public static String DEFAULT_JS_URL = "https://assets.aliexpress-media.com/g/s-nx-page/s-imagesearch/1.1.2/nx/nx_s-imagesearch_index.js";
    public static String DEFAULT_MUISE_URL = "http://local.m.taobao.com:3000/imagesearch_result.mus.wlm";
    public static String DEFAULT_XSL_URL = "https://dev.g.alicdn.com/gc-source-app/imagesearch-result/0.0.2/pages/index/index-weex.js";
    private static final String DETAIL_URL_PRE = "://a.m.taobao.com/i";
    private static final String LOG_TAG = "IrpParamModel";
    public static String WEEX_BUNDLE = "https://market.taobao.com/search?";
    public static Class sActivityClass = null;
    public static String sActivityUrl = null;
    public static boolean sEnableBase64 = false;
    public static boolean sEnableMuise = false;
    public static boolean sEnableXSearchList = false;
    private final Map<String, String> mExtraParams;
    private boolean mIntelliDetect;
    private String mIntelliHint;
    private boolean mIsGarbageRecognize;
    private final Map<String, String> mJsExtraParams;
    private int mOrientation;
    private IrpPageConfig mPageConfig;

    @NonNull
    private PhotoFrom mPhotoFrom;
    private Uri mPicUrl;

    public IrpParamModel(UniversalParamModel universalParamModel) {
        super(universalParamModel);
        this.mOrientation = 0;
        this.mIntelliDetect = false;
        this.mIsGarbageRecognize = false;
        this.mPhotoFrom = PhotoFrom.Values.UNKNOWN;
        this.mExtraParams = new HashMap();
        this.mJsExtraParams = new HashMap();
    }

    public static ImageRule getImageRule(Context context) {
        ImageRule imageRule = new ImageRule();
        if (context == null) {
            return imageRule;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        char c = 0;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            String typeName = activeNetworkInfo.getTypeName();
            if (typeName.equalsIgnoreCase("WIFI")) {
                c = 4;
            } else if (typeName.equalsIgnoreCase("MOBILE")) {
                c = TextUtils.isEmpty(Proxy.getDefaultHost()) ? (char) 5 : (char) 2;
            }
        }
        if (c == 2) {
            return b.b(ImageRule.NET_TYPE_2G);
        }
        if (c == 3) {
            return b.b(ImageRule.NET_TYPE_3G);
        }
        if (c != 4) {
            return c != 5 ? b.b(ImageRule.NET_TYPE_OTHER) : b.b(ImageRule.NET_TYPE_4G);
        }
        return b.b(ImageRule.NET_TYPE_WIFI);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public static String getItemidFromUrl(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(DETAIL_URL_PRE);
        if (iLastIndexOf > 0 && iLastIndexOf <= 8) {
            int iLastIndexOf2 = str.lastIndexOf(".htm?");
            if (iLastIndexOf2 > 19) {
                strSubstring = str.substring(19 + iLastIndexOf, iLastIndexOf2);
            } else {
                strSubstring = "";
            }
        } else if (str.startsWith("http://item.taobao.com/item.htm") || str.startsWith("https://item.taobao.com/item.htm")) {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(str) && str.indexOf("?") > 0) {
                String strSubstring2 = str.substring(str.indexOf("?") + 1);
                if (!TextUtils.isEmpty(strSubstring2)) {
                    for (String str2 : strSubstring2.split(ContainerUtils.FIELD_DELIMITER)) {
                        String[] strArrSplit = str2.split("=");
                        if (strArrSplit.length == 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
            }
            strSubstring = (String) map.get(ProtocolConst.KEY_ID);
        } else {
            strSubstring = "";
        }
        return TextUtils.isEmpty(strSubstring) ? "" : strSubstring;
    }

    public static int getMaxSize(Context context) {
        return context == null ? ImageRule.DEFAULT_MAX_SIZE : getImageRule(context.getApplicationContext()).maxSize;
    }

    public static int getQuality(Context context) {
        return context == null ? ImageRule.QUALITY_OTHER : getImageRule(context).quality;
    }

    @NonNull
    public static IrpParamModel parseFromIntent(Intent intent) {
        IrpParamModel irpParamModel = new IrpParamModel();
        if (intent == null || tryParseFromSystemAlbumIntent(intent, irpParamModel) || tryParseFromMainSearchPreviewIntent(intent, irpParamModel)) {
            return irpParamModel;
        }
        parseStandardIntent(intent, irpParamModel);
        return irpParamModel;
    }

    private static void parseStandardIntent(Intent intent, IrpParamModel irpParamModel) {
        int i;
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        irpParamModel.parseUniversalPrams(data);
        for (String str : data.getQueryParameterNames()) {
            if (!ModelConstant.isLocalKey(str)) {
                irpParamModel.addExtraParam(str, data.getQueryParameter(str));
            }
        }
        irpParamModel.setPicUrl(Uri.parse(data.getQueryParameter(ModelConstant.KEY_PIC_URL)));
        String queryParameter = data.getQueryParameter(ModelConstant.KEY_ORIENTATION);
        if (queryParameter == null || queryParameter.length() == 0) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(queryParameter);
            } catch (Exception unused) {
                e.b("ParseUtil", "error while parsing ".concat(queryParameter));
                i = 0;
            }
        }
        irpParamModel.setOrientation(i);
        irpParamModel.setPhotoFrom(PhotoFrom.Values.parseValue(data.getQueryParameter(ModelConstant.KEY_PHOTO_FROM)));
        String queryParameter2 = data.getQueryParameter(ModelConstant.KEY_IRP_PAGE_CONFIG);
        if (!TextUtils.isEmpty(queryParameter2)) {
            irpParamModel.setPageConfig(IrpPageConfig.createFromJson(queryParameter2));
        }
        String queryParameter3 = data.getQueryParameter(ModelConstant.KEY_PRELOAD_KEY);
        if (queryParameter3 != null) {
            try {
                irpParamModel.setPreloadKey(Long.parseLong(queryParameter3));
            } catch (Exception unused2) {
            }
        }
        irpParamModel.setIntelliDetect(data.getBooleanQueryParameter(ModelConstant.KEY_IRP_INTELLI, false));
        irpParamModel.setIntelliHint(data.getQueryParameter(ModelConstant.KEY_IRP_INTELLI_HINT));
        irpParamModel.setGarbageRecognize(data.getBooleanQueryParameter(ModelConstant.KEY_IRP_GARBAGE, false));
        String queryParameter4 = data.getQueryParameter(ModelConstant.KEY_IRP_JS_EXTRA);
        if (TextUtils.isEmpty(queryParameter4)) {
            return;
        }
        try {
            for (Map.Entry entry : JSON.parseObject(queryParameter4).entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    irpParamModel.addJsExtraParam((String) entry.getKey(), (String) value);
                }
            }
        } catch (Exception unused3) {
            e.b(LOG_TAG, "js extra param parse error");
        }
    }

    private static boolean tryParseFromMainSearchPreviewIntent(Intent intent, IrpParamModel irpParamModel) {
        Bundle bundle;
        Bundle extras = intent.getExtras();
        if (extras == null || (bundle = extras.getBundle(ModelConstant.EXTRA_KEY_BUNDLE_PARAM)) == null) {
            return false;
        }
        String string = bundle.getString(ModelConstant.EXTRA_KEY_PIC_URI);
        irpParamModel.setPssource(bundle.getString(ModelConstant.KEY_PSSOURCE));
        irpParamModel.setPicUrl(Uri.parse(string));
        irpParamModel.setPhotoFrom(PhotoFrom.Values.PREVIEW);
        return true;
    }

    private static boolean tryParseFromSystemAlbumIntent(Intent intent, IrpParamModel irpParamModel) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return false;
        }
        Parcelable parcelable = extras.getParcelable("android.intent.extra.STREAM");
        if (!(parcelable instanceof Uri)) {
            return false;
        }
        String string = parcelable.toString();
        irpParamModel.setPssource(ModelConstant.PSSOURCE_SYSTEM_ALBUM);
        irpParamModel.setPicUrl(Uri.parse(string));
        irpParamModel.setPhotoFrom(PhotoFrom.Values.SYSTEM_ALBUM);
        Uri data = intent.getData();
        if (data == null) {
            return true;
        }
        irpParamModel.setGarbageRecognize(data.getBooleanQueryParameter(ModelConstant.KEY_IRP_GARBAGE, false));
        return true;
    }

    public void addExtraParam(String str, String str2) {
        this.mExtraParams.put(str, str2);
    }

    public void addExtraParams(@NonNull Map<String, String> map) {
        this.mExtraParams.putAll(map);
    }

    public void addJsExtraParam(String str, String str2) {
        this.mJsExtraParams.put(str, str2);
    }

    public void addJsExtraParams(@NonNull Map<String, String> map) {
        this.mJsExtraParams.putAll(map);
    }

    public void clearExtraParams() {
        this.mExtraParams.clear();
    }

    public void clearJsExtraParams() {
        this.mJsExtraParams.clear();
    }

    public Map<String, String> getExtraParams() {
        return this.mExtraParams;
    }

    public String getIntelliHint() {
        return this.mIntelliHint;
    }

    public Map<String, String> getJsExtraParams() {
        return this.mJsExtraParams;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public IrpPageConfig getPageConfig() {
        return this.mPageConfig;
    }

    @NonNull
    public PhotoFrom getPhotoFrom() {
        return this.mPhotoFrom;
    }

    public Uri getPicUrl() {
        return this.mPicUrl;
    }

    public boolean isGarbageRecognize() {
        return this.mIsGarbageRecognize;
    }

    public boolean isIntelliDetect() {
        return this.mIntelliDetect;
    }

    public boolean isRemotePic() {
        if (TextUtils.isEmpty(this.mPicUrl.toString())) {
            return false;
        }
        try {
            String scheme = this.mPicUrl.getScheme();
            if (!"http".equals(scheme) && !"https".equals(scheme)) {
                return TextUtils.isEmpty(scheme) && this.mPicUrl.toString().startsWith("//");
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public Intent onCreateBaseIntent() {
        return new Intent(d.b.a(), (Class<?>) sActivityClass);
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public Uri onCreateBaseUri() {
        return Uri.parse(sActivityUrl);
    }

    @Override // com.etao.feimagesearch.model.UniversalParamModel
    public void onInsertParams(Uri.Builder builder) {
        builder.appendQueryParameter(ModelConstant.KEY_PIC_URL, getPicUrl().toString());
        builder.appendQueryParameter(ModelConstant.KEY_PHOTO_FROM, getPhotoFrom().getValue());
        IrpPageConfig irpPageConfig = this.mPageConfig;
        if (irpPageConfig != null) {
            builder.appendQueryParameter(ModelConstant.KEY_IRP_PAGE_CONFIG, irpPageConfig.toJsonString());
        }
        builder.appendQueryParameter(ModelConstant.KEY_ORIENTATION, Integer.toString(this.mOrientation));
        builder.appendQueryParameter(ModelConstant.KEY_IRP_INTELLI, String.valueOf(isIntelliDetect()));
        builder.appendQueryParameter(ModelConstant.KEY_IRP_GARBAGE, String.valueOf(isGarbageRecognize()));
        String intelliHint = getIntelliHint();
        if (!TextUtils.isEmpty(intelliHint)) {
            builder.appendQueryParameter(ModelConstant.KEY_IRP_INTELLI_HINT, intelliHint);
        }
        Map<String, String> map = this.mExtraParams;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        Map<String, String> map2 = this.mJsExtraParams;
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        builder.appendQueryParameter(ModelConstant.KEY_IRP_JS_EXTRA, JSON.toJSONString(this.mJsExtraParams));
    }

    public void setGarbageRecognize(boolean z) {
        this.mIsGarbageRecognize = z;
    }

    public void setIntelliDetect(boolean z) {
        this.mIntelliDetect = z;
    }

    public void setIntelliHint(String str) {
        this.mIntelliHint = str;
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    public void setPageConfig(IrpPageConfig irpPageConfig) {
        this.mPageConfig = irpPageConfig;
    }

    public void setPhotoFrom(@NonNull PhotoFrom photoFrom) {
        this.mPhotoFrom = photoFrom;
    }

    public void setPicUrl(Uri uri) {
        this.mPicUrl = uri;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IrpParamModel{mPicUrl='");
        sb.append(this.mPicUrl.toString());
        sb.append("', mOrientation=");
        sb.append(this.mOrientation);
        sb.append(", mIntelliDetect=");
        sb.append(this.mIntelliDetect);
        sb.append(", mIntelliHint='");
        sb.append(this.mIntelliHint);
        sb.append("', mPhotoFrom=");
        sb.append(this.mPhotoFrom);
        sb.append(", mPageConfig=");
        sb.append(this.mPageConfig);
        sb.append(", mExtraParams=");
        sb.append(this.mExtraParams);
        sb.append(", mJsExtraParams=");
        return m.b(sb, this.mJsExtraParams, '}');
    }

    public IrpParamModel(String str) {
        this.mOrientation = 0;
        this.mIntelliDetect = false;
        this.mIsGarbageRecognize = false;
        this.mPhotoFrom = PhotoFrom.Values.UNKNOWN;
        this.mExtraParams = new HashMap();
        this.mJsExtraParams = new HashMap();
        setPssource(str);
    }

    private IrpParamModel() {
        this.mOrientation = 0;
        this.mIntelliDetect = false;
        this.mIsGarbageRecognize = false;
        this.mPhotoFrom = PhotoFrom.Values.UNKNOWN;
        this.mExtraParams = new HashMap();
        this.mJsExtraParams = new HashMap();
    }
}
