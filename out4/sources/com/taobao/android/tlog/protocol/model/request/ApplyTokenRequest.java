package com.taobao.android.tlog.protocol.model.request;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.reply.base.UploadTokenInfo;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;
import com.taobao.android.tlog.protocol.utils.RandomIdUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ApplyTokenRequest extends LogRequestBase {
    public FileInfo[] fileInfos;
    public String uploadId;
    private String TAG = "TLOG.Protocol.ApplyTokenRequestInfo";
    private String requestType = "REQUEST";

    public RequestResult build(String str) throws Exception {
        String randomId = RandomIdUtils.getRandomId();
        String randomId2 = !TextUtils.isEmpty(str) ? str : RandomIdUtils.getRandomId();
        JSONObject jSONObjectBuildRequestHeader = BuilderHelper.buildRequestHeader(this, randomId, randomId2);
        JSONObject jSONObject = new JSONObject();
        String str2 = this.uploadId;
        if (str2 != null) {
            jSONObject.put("uploadId", str2);
        }
        String str3 = this.tokenType;
        if (str3 != null) {
            jSONObject.put("tokenType", str3);
        }
        UploadTokenInfo uploadTokenInfo = this.tokenInfo;
        if (uploadTokenInfo != null) {
            jSONObject.put("tokenInfo", uploadTokenInfo);
        }
        FileInfo[] fileInfoArr = this.fileInfos;
        if (fileInfoArr != null) {
            jSONObject.put("fileInfos", BuilderHelper.buildFileInfos(fileInfoArr));
        }
        return BuilderHelper.buildRequestResult(jSONObject, jSONObjectBuildRequestHeader, this.requestType, randomId, randomId2, this.uploadId);
    }

    public RequestResult build() throws Exception {
        return build(RandomIdUtils.getRandomId());
    }
}
