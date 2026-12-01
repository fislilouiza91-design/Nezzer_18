package com.taobao.android.tlog.protocol.model.request;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aeaicart.ui.a;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.android.tlog.protocol.builder.UploadDataBuilder;
import com.taobao.android.tlog.protocol.model.RequestResult;
import com.taobao.android.tlog.protocol.model.request.base.FileInfo;
import com.taobao.android.tlog.protocol.model.request.base.LogRequestBase;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BuilderHelper {
    public static JSONArray buildFileInfos(FileInfo[] fileInfoArr) {
        JSONArray jSONArray = new JSONArray();
        for (FileInfo fileInfo : fileInfoArr) {
            JSONObject jSONObject = new JSONObject();
            String str = fileInfo.fileName;
            if (str != null) {
                jSONObject.put(Constants.KEY_FILE_NAME, (Object) str);
            }
            String str2 = fileInfo.absolutePath;
            if (str2 != null) {
                jSONObject.put("absolutePath", (Object) str2);
            }
            Long l12 = fileInfo.lastModified;
            if (l12 != null) {
                jSONObject.put("lastModified", (Object) l12);
            }
            Long l13 = fileInfo.contentLength;
            if (l13 != null) {
                jSONObject.put("contentLength", (Object) l13);
            }
            String str3 = fileInfo.contentType;
            if (str3 != null) {
                jSONObject.put("contentType", (Object) str3);
            }
            String str4 = fileInfo.contentMD5;
            if (str4 != null) {
                jSONObject.put("contentMD5", (Object) str4);
            }
            String str5 = fileInfo.contentEncoding;
            if (str5 != null) {
                jSONObject.put("contentEncoding", (Object) str5);
            }
            jSONArray.add(jSONObject);
        }
        return jSONArray;
    }

    public static JSONObject buildRequestHeader(LogRequestBase logRequestBase, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Constants.appKeyName, (Object) logRequestBase.appKey);
        jSONObject.put(Constants.appIdName, (Object) logRequestBase.appId);
        jSONObject.put(Constants.deviceIdName, (Object) logRequestBase.utdid);
        jSONObject.put(Constants.sessionIdName, (Object) str2);
        jSONObject.put(Constants.requestIdName, (Object) str);
        jSONObject.put(Constants.opCodeName, (Object) logRequestBase.opCode);
        return jSONObject;
    }

    public static RequestResult buildRequestResult(JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3, String str4) throws Exception {
        JSONObject jSONObjectA = a.a("type", str);
        jSONObjectA.put("version", (Object) Constants.version);
        jSONObjectA.put("headers", (Object) jSONObject2);
        jSONObjectA.put("data", (Object) jSONObject);
        String strBuildLogUploadContent = UploadDataBuilder.buildLogUploadContent(jSONObjectA.toString());
        RequestResult requestResult = new RequestResult();
        requestResult.content = strBuildLogUploadContent;
        requestResult.requestId = str2;
        requestResult.sessionId = str3;
        requestResult.uploadId = str4;
        return requestResult;
    }
}
