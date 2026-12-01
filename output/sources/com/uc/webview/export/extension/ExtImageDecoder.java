package com.uc.webview.export.extension;

import android.text.TextUtils;
import com.uc.webview.base.IExtender;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Api;
import com.uc.webview.export.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class ExtImageDecoder {
    private static final String TAG = "ExtImageDecoder";

    @Api
    public interface ErrorCode {
        public static final int FILE_NOT_FOUND = 1;
        public static final int METHOD_NOT_FOUND = 2;
        public static final int NOT_SUPPORTED = 3;
        public static final int REPEAT_SET = 4;
        public static final int SUCCESS = 0;
    }

    @Api
    public static class ExtImageDecoderParam {
        public String format = "";
        public String version = "";
        public String decoderPath = "";
        public String[] dependedPath = null;
        public String filenameExtension = "";
        public int headerLength = 0;
        public boolean progressiveDecode = true;
        public String mime = "";
        public int sniffOffset = 0;

        public boolean isValid() {
            return (TextUtils.isEmpty(this.format) || TextUtils.isEmpty(this.mime) || TextUtils.isEmpty(this.filenameExtension)) ? false : true;
        }

        public String toString() {
            return "format=" + this.format + ", mime=" + this.mime + ", decoderPath=" + this.decoderPath;
        }
    }

    @Api
    public interface ImageDecoderListener extends IExtender {
        void onDecode(String str, String str2, int i12);

        void onInit(int i12);
    }

    public static void removeExtImageDecoder(String str) {
        try {
            Sdk2CoreHost.impl().invoke(38155205, new Object[]{str});
        } catch (Exception e12) {
            Log.e(TAG, "removeExtImageDecoder error", e12);
        }
    }

    public static void requestExtImageDecoderResult() {
        try {
            Sdk2CoreHost.impl().requestExtImageDecoderResult();
        } catch (Exception e12) {
            Log.e(TAG, "requestExtImageDecoderResult error", e12);
        }
    }

    public static void setExtImageDecoder(ExtImageDecoderParam extImageDecoderParam, ImageDecoderListener imageDecoderListener) {
        if (extImageDecoderParam == null || !extImageDecoderParam.isValid()) {
            Log.e(TAG, "setExtImageDecoder error, params invalid");
            return;
        }
        if (WebView.getCoreType() != 3) {
            imageDecoderListener.onInit(3);
            Log.i(TAG, "setExtImageDecoder error, not u4 core, result=3");
            return;
        }
        Log.i(TAG, "setExtImageDecoder, params:" + extImageDecoderParam.toString());
        try {
            Sdk2CoreHost.impl().setExtImageDecoder(extImageDecoderParam, new a(imageDecoderListener), new b(imageDecoderListener));
        } catch (Exception e12) {
            Log.e(TAG, "setExtImageDecoder error", e12);
        }
    }
}
