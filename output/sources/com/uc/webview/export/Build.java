package com.uc.webview.export;

import com.taobao.ju.track.impl.TrackImpl;
import com.uc.webview.base.UCBuildFlags;
import com.uc.webview.base.annotations.Api;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public class Build {
    public static String CORE_TIME = "260707202153";
    public static String CORE_VERSION = "6.15.5.1";
    public static String CPU_ARCH = "armv7-a";
    public static boolean IS_INTERNATIONAL_VERSION = false;
    public static int PACK_TYPE = 4;
    public static String SDK_BMODE = "WWW";
    public static String SDK_BTYPE = "UC";
    public static String SDK_FR = "android";
    public static String SDK_LANG = "zh-CN";
    public static String SDK_PRD = "uc_webview_pro";
    public static String SDK_PROFILE_ID = "";
    public static String SDK_SUBVER = "release";
    public static String TIME = "260707202153";
    public static String TYPE = "release";
    public static String UCM_SUPPORT_SDK_MIN = "";
    public static String UCM_VERSION = "";

    @Api
    public static class Version {
        public static int MAJOR = 6;
        public static int MINOR = 15;
        public static int BUILD_SERIAL = 5;
        public static int PATCH = 1;
        public static String NAME = MAJOR + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + MINOR + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + BUILD_SERIAL + TrackImpl.PARAM_INTERNAL_SPM_SPLIT + PATCH;
        public static String SUPPORT_UCM_MIN = "99999.99999.99999.99999";
        public static String SUPPORT_U4_MIN = UCBuildFlags.UCBS_MIN_VERSION;
        public static int API_LEVEL = 40;
    }
}
