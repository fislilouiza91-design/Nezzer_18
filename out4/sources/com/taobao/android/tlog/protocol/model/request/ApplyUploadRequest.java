package com.taobao.android.tlog.protocol.model.request;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.iap.ac.android.common.log.ACMonitor;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ApplyUploadRequest extends LogRequestBase {
    public String bizCode;
    public String bizType;
    public String debugType;
    public FileInfo[] fileInfos;
    private String TAG = "TLOG.Protocol.ApplyUploadRequestInfo";
    private String requestType = "REQUEST";

    public RequestResult build(String str) throws Exception {
        String randomId = RandomIdUtils.getRandomId();
        if (TextUtils.isEmpty(str)) {
            str = RandomIdUtils.getRandomId();
        }
        String str2 = str;
        JSONObject jSONObjectBuildRequestHeader = BuilderHelper.buildRequestHeader(this, randomId, str2);
        JSONObject jSONObject = new JSONObject();
        String str3 = this.debugType;
        if (str3 != null) {
            jSONObject.put("debugType", str3);
        }
        String str4 = this.bizType;
        if (str4 != null) {
            jSONObject.put("bizType", str4);
        }
        String str5 = this.bizCode;
        if (str5 != null) {
            jSONObject.put(ACMonitor.EVENT_PARAM_KEY_BIZ_CODE, str5);
        }
        String str6 = this.tokenType;
        if (str6 != null) {
            jSONObject.put("tokenType", str6);
        }
        UploadTokenInfo uploadTokenInfo = this.tokenInfo;
        if (uploadTokenInfo != null) {
            jSONObject.put("tokenInfo", uploadTokenInfo);
        }
        FileInfo[] fileInfoArr = this.fileInfos;
        if (fileInfoArr != null) {
            jSONObject.put("fileInfos", BuilderHelper.buildFileInfos(fileInfoArr));
        }
        Map<String, Object> map = this.extraInfo;
        if (map != null) {
            jSONObject.put("extraInfo", map);
        }
        return BuilderHelper.buildRequestResult(jSONObject, jSONObjectBuildRequestHeader, this.requestType, randomId, str2, str2);
    }

    public RequestResult build() throws Exception {
        return build(RandomIdUtils.getRandomId());
    }
}
