package mtopsdk.mtop.util;

import com.braintreepayments.api.c3;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, String> f62264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, String> f62265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, String> f62266c;

    static {
        HashMap<String, String> map = new HashMap<>(128);
        f62264a = map;
        HashMap<String, String> map2 = new HashMap<>(24);
        f62265b = map2;
        HashMap<String, String> map3 = new HashMap<>(64);
        f62266c = map3;
        map3.put("FAIL_SYS_API_STOP_SERVICE", "ES10000");
        map3.put("FAIL_SYS_SM_ODD_REQUEST", "ES10001");
        map3.put("FAIL_SYS_API_NOT_FOUNDED", "ES10002");
        map3.put("FAIL_SYS_SESSION_EXPIRED", "ES10003");
        map3.put("FAIL_SYS_SYSTEM_BUSY_ERROR", "ES10004");
        map3.put("FAIL_SYS_SERVLET_ASYNC_START_FAIL", "ES10005");
        map3.put("FAIL_SYS_FLOWLIMIT", "ES10006");
        map3.put("FAIL_SYS_API_UNAUTHORIZED", "ES10007");
        map3.put("FAIL_SYS_PROTOPARAM_MISSED", "ES10008");
        map3.put("FAIL_SYS_PROTOVER_MISSED", "ES10009");
        map3.put("FAIL_SYS_REQUEST_EXPIRED", "ES10010");
        map3.put("FAIL_SYS_ILEGEL_SIGN", "ES10011");
        map3.put("FAIL_SYS_INVALID_HTTP_METHOD", "ES10012");
        map3.put("FAIL_SYS_BADARGUMENT_T", "ES10013");
        map3.put("FAIL_SYS_UNKNOWN_APP", "ES10014");
        map3.put("FAIL_SYS_INTERNAL_FAULT", "ES10015");
        map3.put("FAIL_SYS_TRAFFIC_LIMIT", "ES10016");
        map3.put("FAIL_SYS_BIZPARAM_TYPE_ERROR", "ES10017");
        map3.put("FAIL_SYS_BIZPARAM_MISSED", "ES10018");
        map3.put("FAIL_SYS_TOPAUTHPARAM_MISSED", "ES10019");
        map3.put("FAIL_SYS_TOPAUTH_FAILED", "ES10020");
        map3.put("FAIL_SYS_TOPAUTH_ACCESSTOKENEXPIRED_ERROR", "ES10021");
        map3.put("FAIL_SYS_TOPAUTH_TRAFFICLIMIT_ERROR", "ES10022");
        map3.put("FAIL_SYS_TOPUNAUTHAPI_ERROR", "ES10023");
        map3.put("FAIL_SYS_TOPAUTH_FAULT", "ES10024");
        map3.put("FAIL_SYS_RETMISSED_ERROR", "ES10025");
        map3.put("FAIL_SYS_PARAMINVALID_ERROR", "ES10026");
        map3.put("SYSTEM_ERROR", "ES10027");
        map3.put("FAIL_SYS_UNAUTHORIZED_ENTRANCE", "ES10028");
        map3.put("FAIL_SYS_SESSION_ERROR", "ES10029");
        map3.put("FAIL_SYS_MT_ODD_REQUEST", "ES10030");
        map3.put("FAIL_SYS_EXPIRED_REQUEST", "ES10031");
        map3.put("FAIL_SYS_PORTOCOLPARAM_INVALID", "ES10032");
        map3.put("FAIL_SYS_INVALID_PROTOCOLVERSION", "ES10033");
        map3.put("FAIL_SYS_PARAM_MISSING", "ES10035");
        map3.put("FAIL_SYS_PARAM_FORMAT_ERROR", "ES10036");
        map3.put("FAIL_SYS_ILLEGAL_ARGUMENT_TTID", "ES10034");
        map3.put("FAIL_SYS_ILLEGAL_ACCESS_TOKEN", "ES10037");
        map3.put("FAIL_SYS_ACCESS_TOKEN_STOP_SERVICE", "ES10038");
        map3.put("FAIL_SYS_ACCESS_TOKEN_INTERNAL_FAULT", "ES10039");
        map3.put("FAIL_SYS_ACCESS_TOKEN_TRAFFIC_LIMIT", "ES10040");
        map3.put("FAIL_SYS_ACCESS_TOKEN_EXPIRED", "ES10041");
        map3.put("FAIL_SYS_ACCESS_TOKEN_PARAM_INVALID", "ES10042");
        map3.put("FAIL_SYS_ACCESS_TOKEN_UNKNOWN_ERROR", "ES10043");
        map3.put("FAIL_SYS_REQUEST_QUEUED", "ES10044");
        map3.put("FAIL_SYS_SERVICE_NOT_EXIST", "ES20000");
        map3.put("FAIL_SYS_SERVICE_TIMEOUT", "ES20001");
        map3.put("FAIL_SYS_SERVICE_FAULT", "ES20002");
        map3.put("FAIL_SYS_HTTP_QUERYIP_ERROR", "ES30000");
        map3.put("FAIL_SYS_HTTP_REQUESTSUBMIT_FAILED", "ES30001");
        map3.put("FAIL_SYS_HTTP_INVOKE_ERROR", "ES30002");
        map3.put("FAIL_SYS_HTTP_RESPONSE_TIMEOUT", "ES30003");
        map3.put("FAIL_SYS_HTTP_CONNECT_TIMEOUT", "ES30004");
        map3.put("UNKNOWN_FAIL_CODE", "ES40000");
        map3.put("FAIL_SYS_HSF_THROWN_EXCEPTION", "ES40001");
        map3.put("FAIL_SYS_HTTP_RESULT_FIELDMISSED", "ES40003");
        map3.put("FAIL_SYS_SERVICE_INNER_FAULT", "ES40002");
        map3.put("FAIL_BIZ_STREAM_ERROR", "ES40005");
        map3.put("FAIL_SYS_STREAM_TIMEOUT", "ES40004");
        map3.put("FAIL_SYS_STREAM_ERROR", "ES40006");
        map2.put("ANDROID_SYS_NO_NETWORK", "EC10000");
        map2.put("ANDROID_SYS_NETWORK_ERROR", "EC10001");
        map2.put("ANDROID_SYS_JSONDATA_BLANK", "EC30000");
        map2.put("ANDROID_SYS_JSONDATA_PARSE_ERROR", "EC30001");
        map2.put("ANDROID_SYS_MTOPSDK_INIT_ERROR", "EC40000");
        map2.put("ANDROID_SYS_MTOPCONTEXT_INIT_ERROR", "EC40001");
        map2.put("ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR", "EC40002");
        map2.put("ANDROID_SYS_NETWORK_REQUEST_CONVERT_ERROR", "EC40003");
        map2.put("ANDROID_SYS_API_FLOW_LIMIT_LOCKED", "EC20000");
        map2.put("ANDROID_SYS_API_41X_ANTI_ATTACK", "EC20001");
        map2.put("ANDROID_SYS_MTOP_APICALL_ASYNC_TIMEOUT", "EC40004");
        map2.put("ANDROID_SYS_INIT_MTOP_ISIGN_ERROR", "EC40005");
        map2.put("ANDROID_SYS_MTOP_MISS_CALL_FACTORY", "EC40006");
        map2.put("ANDROID_SYS_LOGIN_FAIL", "EC40007");
        map2.put("ANDROID_SYS_LOGIN_CANCEL", "EC40008");
        map2.put("ANDROID_SYS_ILLEGAL_JSPARAM_ERROR", "EC40009");
        map2.put("ANDROID_SYS_PARSE_JSPARAM_ERROR", "EC40010");
        map2.put("ANDROID_SYS_BUILD_PROTOCOL_PARAMS_ERROR", "EC40011");
        map2.put("ANDROID_SYS_PARAM_TOO_LONG", "EC40012");
        map2.put("ANDROID_SYS_STREAM_BODY_TIMEOUT", "EC40013");
        map2.put("ANDROID_SYS_STREAM_UNKNOWN_ERROR", "EC40014");
        map.putAll(map3);
        map.putAll(map2);
        map.put("SUCCESS", "SUCCESS");
    }

    public static String a(int i12, String str) {
        return i12 + "A" + str;
    }

    public static boolean b(String str) {
        return c3.c(str) || f62265b.containsKey(str);
    }

    public static boolean c(String str) {
        return "FAIL_SYS_SESSION_EXPIRED".equals(str) || "ANDROID_SYS_LOGIN_FAIL".equals(str);
    }

    public static boolean d(String str) {
        return "SUCCESS".equals(str);
    }
}
