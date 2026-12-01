package com.taobao.android.ultron.utils;

import ai.c;
import androidx.annotation.Nullable;
import bi.a;
import com.alibaba.android.umbrella.link.UMLinkLogInterface;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.android.umbrella.link.l;
import com.alibaba.fastjson.JSON;
import com.taobao.android.ultron.common.utils.UnifyLog;
import com.taobao.android.ultron.datamodel.IDMContext;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UMLLUtils {
    public static final Map<UMDimKey, Object> CONTAINER_DIM_MAP;
    public static final Map<UMTagKey, String> CONTAINER_TAG_MAP;
    private static final String TAG = "UMLLUtils";
    private static final UMLinkLogInterface sUmbrella = c.a();

    static {
        HashMap map = new HashMap(1);
        CONTAINER_TAG_MAP = map;
        HashMap map2 = new HashMap(1);
        CONTAINER_DIM_MAP = map2;
        map.put(UMTagKey.TAG_1, "ultron_container");
        map2.put(UMDimKey.TAG_1, "ultron_container");
    }

    public static void logInfoUltronParse(IDMContext iDMContext) {
        if (iDMContext == null) {
            return;
        }
        try {
            sUmbrella.logInfo(iDMContext.getBizName(), iDMContext.getChildBizName(), "ultron_parse", (l) null, CONTAINER_DIM_MAP, (a) null);
        } catch (Throwable th) {
            UnifyLog.e(TAG, "logInfoUltronParse", th.getMessage());
        }
    }

    public static void logMtopReq(@Nullable IDMContext iDMContext, @Nullable MtopRequest mtopRequest) {
        if (iDMContext == null || mtopRequest == null) {
            return;
        }
        try {
            sUmbrella.logMtopReq(iDMContext.getBizName(), iDMContext.getChildBizName(), (l) null, mtopRequest.getApiName(), mtopRequest.getVersion(), toRequestParams(mtopRequest), CONTAINER_TAG_MAP, (a) null);
        } catch (Throwable th) {
            UnifyLog.e(TAG, "logMtopReq", th.getMessage());
        }
    }

    public static void logMtopResponse(@Nullable IDMContext iDMContext, @Nullable MtopResponse mtopResponse, @Nullable MtopRequest mtopRequest, boolean z, Map<String, String> map) {
        String str;
        if (iDMContext == null || mtopResponse == null) {
            return;
        }
        try {
            sUmbrella.logMtopResponse(iDMContext.getBizName(), iDMContext.getChildBizName(), (l) null, mtopResponse, toRequestParams(mtopRequest), CONTAINER_TAG_MAP, (a) null);
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            HashMap map3 = new HashMap();
            if (mtopRequest != null) {
                try {
                    map3.put("queryParam", mtopRequest.getData());
                    map2.put("apiName", mtopRequest.getApiName() + "$" + mtopRequest.getVersion());
                } catch (Throwable th) {
                    UnifyLog.e(TAG, "logMtopResponse#args", th.getMessage());
                    str = "";
                }
            }
            map2.put("code", mtopResponse.getRetCode());
            map2.put("mappingCode", mtopResponse.getMappingCode());
            map2.put("errorMsg", mtopResponse.getRetMsg());
            map2.put("responseCode", String.valueOf(mtopResponse.getResponseCode()));
            map2.put("bizInfo", JSON.toJSONString(map3));
            str = map2.containsKey("preBizName") ? (String) map2.get("preBizName") : "";
            if (z) {
                sUmbrella.commitSuccess(DMRequester.KEY_FEATURE_REQUEST_ERROR, mtopRequest != null ? mtopRequest.getApiName() : "", mtopRequest != null ? mtopRequest.getVersion() : "", iDMContext.getBizName(), str, map2);
            } else {
                sUmbrella.commitFailure(DMRequester.KEY_FEATURE_REQUEST_ERROR, mtopRequest != null ? mtopRequest.getApiName() : "", mtopRequest != null ? mtopRequest.getVersion() : "", iDMContext.getBizName(), str, map2, mtopResponse.getRetCode(), mtopResponse.getRetMsg());
            }
        } catch (Throwable th2) {
            UnifyLog.e(TAG, "logMtopResponse", th2.getMessage());
        }
    }

    private static String toRequestParams(@Nullable MtopRequest mtopRequest) {
        Map map;
        return (mtopRequest == null || (map = mtopRequest.dataParams) == null || map.isEmpty()) ? "" : JSON.toJSONString(map);
    }
}
