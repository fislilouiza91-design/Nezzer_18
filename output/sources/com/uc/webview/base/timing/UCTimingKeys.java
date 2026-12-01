package com.uc.webview.base.timing;

import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface UCTimingKeys {
    public static final String PREFIX_TIMING = "x-uctiming-";
    public static final String PREFIX_UC = "uc-";
    public static final int TIMING_BUSINESS_MODE = 43052734;
    public static final int TIMING_CORE_2_IO = 70737958;
    public static final int TIMING_FETCH_START = 896052;
    public static final int TIMING_IS_LAUNCH_FROM_BROWSER = 83928006;
    public static final int TIMING_LOAD_URL = 91499349;
    public static final int TIMING_NAVIGATION_ENTRIES_COUNT = 89282303;
    public static final int TIMING_NAV_START = 3058664;
    public static final int TIMING_NET_CACHE = 39764814;
    public static final int TIMING_NET_IN = 71808013;
    public static final int TIMING_NET_OUT = 70108099;
    public static final int TIMING_NET_REQ = 70791853;
    public static final int TIMING_NET_RSP = 57681914;
    public static final int TIMING_OVERRIDE_END = 3025015;
    public static final int TIMING_RENDER_PROC_STRATEGY = 27023707;
    public static final int TIMING_RENDER_RSP = 30753533;
    public static final int TIMING_SHELL_BUSINESS_HEADERS = 42502312;
    public static final int TIMING_SHELL_TO_MISSILE_HEADERS = 81363536;
    public static final int TIMING_SIR_IN = 11472475;
    public static final int TIMING_SIR_OUT = 81125460;
    public static final int TIMING_UI_RSP = 6286202;
    public static final String UC_MISSILE_POLICY = "uc-missile-policy";

    @Interface
    public static final class Helper {
        public static final boolean hasExtraInfoPrefix(String str) {
            return hasPrefixTiming(str) || hasPrefixUc(str);
        }

        public static final boolean hasPrefixTiming(String str) {
            return str != null && str.startsWith(UCTimingKeys.PREFIX_TIMING);
        }

        public static final boolean hasPrefixUc(String str) {
            return str != null && str.startsWith(UCTimingKeys.PREFIX_UC);
        }

        public static final String key(int i12) {
            switch (i12) {
                case UCTimingKeys.TIMING_FETCH_START /* 896052 */:
                    return "x-uctiming-fetch-start";
                case UCTimingKeys.TIMING_OVERRIDE_END /* 3025015 */:
                    return "x-uctiming-override-end";
                case UCTimingKeys.TIMING_NAV_START /* 3058664 */:
                    return "x-uctiming-nav-start";
                case UCTimingKeys.TIMING_UI_RSP /* 6286202 */:
                    return "x-uctiming-ui-rsp";
                case UCTimingKeys.TIMING_SIR_IN /* 11472475 */:
                    return "x-uctiming-sir-in";
                case UCTimingKeys.TIMING_RENDER_RSP /* 30753533 */:
                    return "x-uctiming-render-rsp";
                case UCTimingKeys.TIMING_NET_CACHE /* 39764814 */:
                    return "x-uctiming-net-cache";
                case UCTimingKeys.TIMING_NET_RSP /* 57681914 */:
                    return "x-uctiming-net-rsp";
                case UCTimingKeys.TIMING_NET_OUT /* 70108099 */:
                    return "x-uctiming-net-out";
                case UCTimingKeys.TIMING_CORE_2_IO /* 70737958 */:
                    return "x-uctiming-core-2-io";
                case UCTimingKeys.TIMING_NET_REQ /* 70791853 */:
                    return "x-uctiming-net-req";
                case UCTimingKeys.TIMING_NET_IN /* 71808013 */:
                    return "x-uctiming-net-in";
                case UCTimingKeys.TIMING_SIR_OUT /* 81125460 */:
                    return "x-uctiming-sir-out";
                case UCTimingKeys.TIMING_LOAD_URL /* 91499349 */:
                    return "x-uctiming-load-url";
                default:
                    return UCTimingKeys.PREFIX_TIMING + String.valueOf(i12);
            }
        }
    }
}
