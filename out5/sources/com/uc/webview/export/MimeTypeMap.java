package com.uc.webview.export;

import com.uc.webview.base.annotations.Api;
import com.uc.webview.internal.h;
import com.uc.webview.internal.interfaces.IMimeTypeMap;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class MimeTypeMap {
    private static HashMap<Integer, MimeTypeMap> sInstances;
    private IMimeTypeMap mMimeTypeMap;

    private MimeTypeMap(IMimeTypeMap iMimeTypeMap) {
        this.mMimeTypeMap = iMimeTypeMap;
    }

    public static String getFileExtensionFromUrl(String str) {
        return getSingleton().mMimeTypeMap.getFileExtensionFromUrlEx(str);
    }

    private static synchronized MimeTypeMap getInstance(int i) throws RuntimeException {
        MimeTypeMap mimeTypeMap;
        try {
            if (sInstances == null) {
                sInstances = new HashMap<>();
            }
            mimeTypeMap = sInstances.get(Integer.valueOf(i));
            if (mimeTypeMap == null) {
                mimeTypeMap = new MimeTypeMap(com.uc.webview.internal.c.a(i) ? new com.uc.webview.internal.android.f() : com.uc.webview.internal.c.a().getMimeTypeMap());
                sInstances.put(Integer.valueOf(i), mimeTypeMap);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mimeTypeMap;
    }

    public static MimeTypeMap getSingleton() throws RuntimeException {
        h.a();
        return getInstance(h.b.get());
    }

    public String getExtensionFromMimeType(String str) {
        return this.mMimeTypeMap.getExtensionFromMimeType(str);
    }

    public String getMimeTypeFromExtension(String str) {
        return this.mMimeTypeMap.getMimeTypeFromExtension(str);
    }

    public boolean hasExtension(String str) {
        return this.mMimeTypeMap.hasExtension(str);
    }

    public boolean hasMimeType(String str) {
        return this.mMimeTypeMap.hasMimeType(str);
    }

    public String toString() {
        return "MimeTypeMap@" + hashCode() + "[" + this.mMimeTypeMap + "]";
    }

    public static MimeTypeMap getSingleton(WebView webView) throws RuntimeException {
        return getInstance(webView.getCurrentViewCoreType());
    }
}
