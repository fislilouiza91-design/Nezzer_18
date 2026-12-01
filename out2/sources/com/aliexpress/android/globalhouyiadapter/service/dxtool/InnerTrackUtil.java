package com.aliexpress.android.globalhouyiadapter.service.dxtool;

import aj1.j;
import androidx.appcompat.widget.k;
import androidx.core.app.q;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;
import com.aliexpress.android.globalhouyiadapter.service.track.TrackConst;
import com.aliexpress.app.init.tasks.InitPoplayer;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.marketing.pojo.PromotionBaseResult;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class InnerTrackUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "InnerTrackUtil";

    @NotNull
    private static Map<String, String> getTrackParamMap(Map<String, String> map, JSONObject jSONObject, PromotionBaseResult promotionBaseResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843856337")) {
            return (Map) iSurgeon.surgeon$dispatch("-1843856337", new Object[]{map, jSONObject, promotionBaseResult});
        }
        HashMap map2 = new HashMap(map);
        map2.put("popTrackTag", "true");
        String str = promotionBaseResult.resultCode;
        if (str != null) {
            map2.put("resultCode", str);
        }
        String str2 = promotionBaseResult.resultMSG;
        if (str2 != null) {
            map2.put("resultMsg", str2);
        }
        putTrackParam(map2, jSONObject);
        if (jSONObject.containsKey("couponType")) {
            map2.put("couponType", String.valueOf(jSONObject.get("couponType")));
        }
        return map2;
    }

    private static void innerTrack(Map<String, String> map, GetCouponPhaseCallback getCouponPhaseCallback, JSONArray jSONArray) {
        PromotionBaseResult promotionBaseResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058329058")) {
            iSurgeon.surgeon$dispatch("-1058329058", new Object[]{map, getCouponPhaseCallback, jSONArray});
            return;
        }
        if (jSONArray == null || jSONArray.size() <= 0) {
            return;
        }
        for (Object obj : jSONArray) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.containsKey("requestResult") && (promotionBaseResult = (PromotionBaseResult) jSONObject.get("requestResult")) != null) {
                    String str = promotionBaseResult.resultFlag ? TrackConst.EVENT_COUPON_GET_SUCCESS : TrackConst.EVENT_COUPON_GET_FAILED;
                    Map<String, String> trackParamMap = getTrackParamMap(map, jSONObject, promotionBaseResult);
                    String page = getCouponPhaseCallback != null ? getCouponPhaseCallback.getPage() : null;
                    if (page == null) {
                        page = InitPoplayer.TAG;
                    }
                    j.c(page, str, trackParamMap);
                }
            }
        }
    }

    public static void putTrackParam(Map<String, String> map, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1680780404")) {
            iSurgeon.surgeon$dispatch("1680780404", new Object[]{map, jSONObject});
        } else {
            if (map == null || jSONObject == null || !jSONObject.containsKey(TrackConst.TRACK)) {
                return;
            }
            map.put(TrackConst.HOUYI_TRACK, jSONObject.getString(TrackConst.TRACK));
        }
    }

    public static void trackRequestFail(PromotionBaseResult promotionBaseResult, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575372927")) {
            iSurgeon.surgeon$dispatch("1575372927", new Object[]{promotionBaseResult, obj});
            return;
        }
        HashMap mapB = k.b("popTrackTag", "true");
        mapB.put("resultCode", promotionBaseResult.resultCode);
        mapB.put("resultMsg", promotionBaseResult.resultMSG);
        if (obj != null) {
            mapB.put(TrackConst.HOUYI_TRACK, obj.toString());
        }
        j.c(InitPoplayer.TAG, TrackConst.EVENT_COUPON_GET_FAILED, mapB);
    }

    public static void trackRequestResult(JSONObject jSONObject, Map<String, String> map, GetCouponPhaseCallback getCouponPhaseCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706736132")) {
            iSurgeon.surgeon$dispatch("-706736132", new Object[]{jSONObject, map, getCouponPhaseCallback});
            return;
        }
        if (jSONObject != null) {
            try {
                if (jSONObject.containsKey("couponList")) {
                    innerTrack(map, getCouponPhaseCallback, jSONObject.getJSONArray("couponList"));
                }
            } catch (Exception e) {
                HashMap mapB = k.b("popTrackTag", "true");
                q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
                j.g("InnerTrackUtil_trackRequestResult", mapB);
                LogUtil.e(TAG, "onTrack Coupon request result", new Object[0]);
            }
        }
    }

    public static void trackRequestSuccess(JSONObject jSONObject, Map<String, String> map, PromotionBaseResult promotionBaseResult, GetCouponPhaseCallback getCouponPhaseCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1271148223")) {
            iSurgeon.surgeon$dispatch("1271148223", new Object[]{jSONObject, map, promotionBaseResult, getCouponPhaseCallback});
            return;
        }
        try {
            Map<String, String> trackParamMap = getTrackParamMap(map, jSONObject, promotionBaseResult);
            String page = getCouponPhaseCallback != null ? getCouponPhaseCallback.getPage() : null;
            if (page == null) {
                page = InitPoplayer.TAG;
            }
            j.c(page, TrackConst.EVENT_COUPON_GET_SUCCESS, trackParamMap);
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("InnerTrackUtil_trackRequestSuccess", mapB);
            LogUtil.e(TAG, "onTrack Coupon request result", new Object[0]);
        }
    }

    public static void trackRequestResult(JSONArray jSONArray, Map<String, String> map, GetCouponPhaseCallback getCouponPhaseCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-121196494")) {
            iSurgeon.surgeon$dispatch("-121196494", new Object[]{jSONArray, map, getCouponPhaseCallback});
            return;
        }
        try {
            innerTrack(map, getCouponPhaseCallback, jSONArray);
        } catch (Exception e) {
            HashMap mapB = k.b("popTrackTag", "true");
            q.d(e, new StringBuilder(), InitSecurityBridge.BLANK_STRING, mapB, "errorMsg");
            j.g("InnerTrackUtil_trackRequestResult", mapB);
            LogUtil.e(TAG, "onTrack Coupon request result", new Object[0]);
        }
    }
}
