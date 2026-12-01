package com.taobao.phenix.request;

import android.taobao.windvane.embed.a;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.c;
import anet.channel.session.h;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.loader.LocalSchemeHandler;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SchemeInfo {
    private static final String BASE64_SCHEME_PREFIX = "data:image/";
    private static final int BASE64_SCHEME_PREFIX_LENGTH = 11;
    private static final String BASE64_SCHEME_SUFFIX = ";base64,";
    private static final int BASE64_SCHEME_SUFFIX_LENGTH = 8;
    private static final String LOCAL_ASSET_SCHEME = "asset://";
    private static final int LOCAL_ASSET_SCHEME_LENGTH = 8;
    private static final String LOCAL_FILE_SCHEME = "file://";
    private static final int LOCAL_FILE_SCHEME_LENGTH = 7;
    private static final String LOCAL_RES_SCHEME = "res://";
    private static final int LOCAL_RES_SCHEME_LENGTH = 6;
    public static final int LOCAL_URI = 32;
    public static final int NETWORK_URI = 1;
    private static final String TARGET_CDN_DOMAIN_PREFIX = "//gw.alicdn.com";
    private static final int TARGET_CDN_MAX_SIDE = 10000;
    private static final String TARGET_CDN_WEBP_SUFFIX = "_.webp";
    private static final char X_CONCAT_CHAR = 'x';
    public String base64;
    public String baseName;
    public String extension = "";
    public int handleIndex;
    public int height;
    public boolean isCdnSize;
    public String path;
    public int quality;
    public int resId;
    public int thumbnailType;
    public final int type;
    public boolean useOriginIfThumbNotExist;
    public int width;

    public SchemeInfo(int i12) {
        this.type = i12;
    }

    private static boolean isMatchOssRule(String str, int i12) {
        char cCharAt;
        int i13 = i12 + 1;
        return i13 >= str.length() || (cCharAt = str.charAt(i13)) == '.' || cCharAt == '_';
    }

    public static SchemeInfo parse(@NonNull String str) {
        SchemeInfo localFile = parseLocalFile(str);
        if (localFile != null || (localFile = parseAssetFile(str)) != null || (localFile = parseResFile(str)) != null || (localFile = parseBase64(str)) != null) {
            return localFile;
        }
        SchemeInfo localExtended = parseLocalExtended(str);
        return localExtended != null ? localExtended : parseHttpUrl(str);
    }

    private static SchemeInfo parseAssetFile(@NonNull String str) {
        if (!str.startsWith(LOCAL_ASSET_SCHEME)) {
            return null;
        }
        SchemeInfo schemeInfo = new SchemeInfo(34);
        schemeInfo.baseName = str;
        schemeInfo.path = str.substring(8);
        schemeInfo.extension = parseExtend(str);
        return schemeInfo;
    }

    private static SchemeInfo parseBase64(@NonNull String str) {
        int iIndexOf;
        if (!str.startsWith(BASE64_SCHEME_PREFIX) || (iIndexOf = str.indexOf(BASE64_SCHEME_SUFFIX, 11)) <= 0 || iIndexOf >= 17) {
            return null;
        }
        SchemeInfo schemeInfo = new SchemeInfo(40);
        int i12 = iIndexOf + 8;
        schemeInfo.base64 = str.substring(i12);
        schemeInfo.baseName = str.substring(0, i12) + "hash=" + Integer.toHexString(schemeInfo.base64.hashCode());
        StringBuilder sb2 = new StringBuilder(TrackImpl.PARAM_INTERNAL_SPM_SPLIT);
        sb2.append(str.substring(11, iIndexOf));
        schemeInfo.extension = sb2.toString();
        return schemeInfo;
    }

    private static String parseExtend(@NonNull String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf > 0 ? str.substring(iLastIndexOf) : "";
    }

    private static SchemeInfo parseHttpUrl(@NonNull String str) {
        int iIndexOf;
        SchemeInfo schemeInfo = new SchemeInfo(1);
        schemeInfo.baseName = str;
        int length = str.length();
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 < 0) {
            iIndexOf2 = length;
        }
        int iLastIndexOf = str.lastIndexOf(47, iIndexOf2 - 1);
        if (iLastIndexOf >= 0 && iLastIndexOf < length - 1) {
            String strSubstring = str.substring(iLastIndexOf + 1, iIndexOf2);
            schemeInfo.extension = parseExtend(strSubstring);
            if (!parseTfsRule(strSubstring, schemeInfo) && !parseOssRule(str, iLastIndexOf, strSubstring, schemeInfo) && (iIndexOf = str.indexOf(TARGET_CDN_DOMAIN_PREFIX)) >= 0 && iIndexOf <= 6) {
                if (strSubstring.endsWith(TARGET_CDN_WEBP_SUFFIX)) {
                    schemeInfo.baseName = h.b(6, 0, strSubstring);
                } else {
                    schemeInfo.baseName = strSubstring;
                }
                schemeInfo.height = 10000;
                schemeInfo.width = 10000;
                schemeInfo.isCdnSize = true;
            }
        }
        return schemeInfo;
    }

    private static SchemeInfo parseLocalExtended(@NonNull String str) {
        List<LocalSchemeHandler> extendedSchemeHandlers = Phenix.instance().getExtendedSchemeHandlers();
        if (extendedSchemeHandlers == null) {
            return null;
        }
        Iterator<LocalSchemeHandler> it = extendedSchemeHandlers.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            if (it.next().isSupported(str)) {
                SchemeInfo schemeInfo = new SchemeInfo(48);
                schemeInfo.handleIndex = i12;
                schemeInfo.baseName = str;
                return schemeInfo;
            }
            i12++;
        }
        return null;
    }

    private static SchemeInfo parseLocalFile(@NonNull String str) {
        boolean zStartsWith = str.startsWith("file:///");
        if (!zStartsWith && (str.length() <= 1 || str.charAt(0) != '/' || str.charAt(1) == '/')) {
            return null;
        }
        SchemeInfo schemeInfo = new SchemeInfo(33);
        schemeInfo.extension = parseExtend(str);
        if (zStartsWith) {
            schemeInfo.path = str.substring(7);
        } else {
            schemeInfo.path = str;
        }
        schemeInfo.baseName = schemeInfo.path;
        return schemeInfo;
    }

    private static boolean parseOssRule(String str, int i12, String str2, SchemeInfo schemeInfo) {
        int iLastIndexOf = str2.lastIndexOf(64);
        int i13 = 0;
        if (iLastIndexOf >= 0 && str2.indexOf(45, iLastIndexOf) <= 0 && str2.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, iLastIndexOf) <= 0 && str2.indexOf("_2e", iLastIndexOf) <= 0) {
            int iTraverseOssSize = traverseOssSize(str2, iLastIndexOf, 'w');
            schemeInfo.width = iTraverseOssSize;
            if (iTraverseOssSize != 0) {
                int iTraverseOssSize2 = traverseOssSize(str2, iLastIndexOf, 'h');
                schemeInfo.height = iTraverseOssSize2;
                if (iTraverseOssSize2 != 0 && schemeInfo.width == iTraverseOssSize2) {
                    schemeInfo.isCdnSize = true;
                    int iIndexOf = str.indexOf(WVUtils.URL_SEPARATOR);
                    if (iIndexOf > 0 && str.charAt(iIndexOf - 1) == ':') {
                        i13 = iIndexOf;
                    }
                    schemeInfo.baseName = str.substring(i13, i12 + iLastIndexOf + 1);
                    return true;
                }
            }
        }
        return false;
    }

    private static SchemeInfo parseResFile(@NonNull String str) {
        if (!str.startsWith(LOCAL_RES_SCHEME)) {
            return null;
        }
        try {
            int i12 = Integer.parseInt(str.substring(6));
            SchemeInfo schemeInfo = new SchemeInfo(36);
            schemeInfo.resId = i12;
            schemeInfo.baseName = str;
            return schemeInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean parseTfsRule(String str, SchemeInfo schemeInfo) {
        int iIndexOf = str.indexOf(95);
        if (iIndexOf < 0) {
            return false;
        }
        int iIndexOf2 = str.indexOf(ThreadSwitcher.WHAT_FPS, iIndexOf);
        int length = str.length();
        while (iIndexOf2 > iIndexOf) {
            schemeInfo.width = traverseValue(str, iIndexOf2, false, iIndexOf);
            int iTraverseValue = traverseValue(str, iIndexOf2, true, length);
            schemeInfo.height = iTraverseValue;
            int i12 = schemeInfo.width;
            if (i12 > 0 && i12 == iTraverseValue) {
                int length2 = String.valueOf(iTraverseValue).length();
                int i13 = iIndexOf2 + length2;
                int i14 = i13 + 2;
                if (i14 >= str.length() || str.charAt(i13 + 1) != 'x' || str.charAt(i14) != 'z') {
                    schemeInfo.isCdnSize = true;
                    int i15 = (iIndexOf2 - length2) - 1;
                    if (i15 > 0) {
                        schemeInfo.baseName = str.substring(0, i15);
                    }
                }
                return true;
            }
            if ((i12 > 0 && iTraverseValue == 10000) || (iTraverseValue > 0 && i12 == 10000)) {
                return true;
            }
            schemeInfo.height = 0;
            schemeInfo.width = 0;
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(ThreadSwitcher.WHAT_FPS, iIndexOf);
        }
        return false;
    }

    private static int traverseOssSize(String str, int i12, char c12) {
        int iTraverseValue;
        int iIndexOf = str.indexOf(c12, i12);
        while (iIndexOf > i12) {
            if (isMatchOssRule(str, iIndexOf) && (iTraverseValue = traverseValue(str, iIndexOf, false, i12)) != 0) {
                return iTraverseValue;
            }
            i12 = iIndexOf + 1;
            iIndexOf = str.indexOf(c12, i12);
        }
        return 0;
    }

    private static int traverseValue(String str, int i12, boolean z12, int i13) {
        int iCharAt;
        int i14 = 0;
        if (i12 < 0) {
            return 0;
        }
        if (z12) {
            while (true) {
                i12++;
                if (i12 >= i13 || (iCharAt = str.charAt(i12) - '0') < 0 || iCharAt > 9) {
                    break;
                }
                i14 = (i14 * 10) + iCharAt;
            }
            return i14;
        }
        int i15 = i12 - 1;
        int iPow = 0;
        while (i15 > i13) {
            int iCharAt2 = str.charAt(i15) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                break;
            }
            iPow += iCharAt2 * ((int) Math.pow(10.0d, i14));
            i15--;
            i14++;
        }
        return iPow;
    }

    public static String wrapAsset(String str) {
        return a.c(LOCAL_ASSET_SCHEME, str);
    }

    public static String wrapFile(String str) {
        return a.c(LOCAL_FILE_SCHEME, str);
    }

    public static String wrapRes(int i12) {
        return c.a(i12, LOCAL_RES_SCHEME);
    }

    public boolean isLocalUri() {
        return (this.type & 32) > 0;
    }

    public boolean isNetworkUri() {
        return (this.type & 32) == 0;
    }

    public String toString() {
        return "type=" + this.type + ", baseName=" + this.baseName + ", extension=" + this.extension + ", width=" + this.width + ", height=" + this.height + ", cdnSize=" + this.isCdnSize + ", path=" + this.path + ", resId=" + this.resId + ", base64=" + this.base64;
    }
}
