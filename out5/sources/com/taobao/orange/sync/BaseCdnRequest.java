package com.taobao.orange.sync;

import android.text.TextUtils;
import com.taobao.message.sync.statis.ReachClientUtils;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseCdnRequest<T> extends BaseRequest<T> {
    private static final String TAG = "CdnRequest";
    private String mMD5;
    private String mUrl;

    public BaseCdnRequest(String str, String str2) {
        this.mUrl = str;
        this.mMD5 = str2;
    }

    public abstract T parseResContent(String str);

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        String response;
        int i = 3;
        if (OLog.isPrintLog(1)) {
            OLog.d(TAG, "syncRequest start", "cdn url", this.mUrl);
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            int i2 = iNetConnectionNewInstance instanceof HurlNetConnection ? GlobalOrange.reqRetryNum : 1;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    response = null;
                    break;
                }
                try {
                    iNetConnectionNewInstance.openConnection(this.mUrl);
                    iNetConnectionNewInstance.setMethod("GET");
                    if (iNetConnectionNewInstance instanceof TBNetConnection) {
                        iNetConnectionNewInstance.addHeader("f-refer", OConstant.ORANGE);
                    }
                    iNetConnectionNewInstance.connect();
                    int responseCode = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode;
                    if (responseCode == 200) {
                        response = iNetConnectionNewInstance.getResponse();
                        iNetConnectionNewInstance.disconnect();
                        break;
                    }
                    this.httpCode = responseCode;
                    iNetConnectionNewInstance.disconnect();
                } catch (Throwable th) {
                    try {
                        if (OLog.isPrintLog(i)) {
                            OLog.w(TAG, "syncRequest fail", th, "retryNo", Integer.valueOf(i3));
                        }
                        this.message = th.getMessage();
                        iNetConnectionNewInstance.disconnect();
                    } catch (Throwable th2) {
                        iNetConnectionNewInstance.disconnect();
                        throw th2;
                    }
                }
                i3++;
                i = 3;
            }
            if (TextUtils.isEmpty(response)) {
                this.code = -2;
                this.message = "content is empty";
                OLog.e(TAG, "syncRequest fail, content is empty.", "code", -2, ReachClientUtils.KEY_TYPE_MSG, this.message, ANetBridge.KEY_URL, this.mUrl, "isChannelProcess", Boolean.valueOf(GlobalOrange.isChannelProcess), "isMainProcess", Boolean.valueOf(GlobalOrange.isMainProcess));
                return null;
            }
            if (!TextUtils.isEmpty(this.mMD5) && !this.mMD5.equals(MD5Util.md5(response))) {
                this.code = -3;
                this.message = "content is broken";
                OLog.e(TAG, "syncRequest fail", "code", -3, ReachClientUtils.KEY_TYPE_MSG, this.message);
                return null;
            }
            try {
                return parseResContent(response);
            } catch (Throwable th3) {
                this.code = -4;
                this.message = th3.getMessage();
                OLog.e(TAG, "syncRequest fail", th3, new Object[0]);
                return null;
            }
        } catch (Throwable th4) {
            OLog.e(TAG, "syncRequest", th4, new Object[0]);
            this.message = th4.getMessage();
            return null;
        }
    }
}
