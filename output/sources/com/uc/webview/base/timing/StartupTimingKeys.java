package com.uc.webview.base.timing;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.uc.webview.base.annotations.Interface;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public interface StartupTimingKeys {
    public static final int ADD_CRASH_HEADER = 47685573;
    public static final int AW_LOAD_LIBRARY = 44637906;
    public static final int CAPABILITY_TYPE = 50237355;
    public static final int CHECK_COMPATIABLE = 68037661;
    public static final int CHECK_COMPATIBLE = 21754893;
    public static final int CHECK_DEX_VALIDITY = 38672662;
    public static final int CHECK_DEX_VALIDITY_QUICK = 80711560;
    public static final int CHECK_LIB_VALIDITY = 54527890;
    public static final int CHECK_LIB_VALIDITY_QUICK = 30603880;
    public static final int CHROME_BROWSER_STARTUP = 25098004;
    public static final int CLEANER = 61685997;
    public static final int CONFIRM_RESULT = 74185256;
    public static final int CONTINUE_INIT_LIBS = 88120969;
    public static final int CONTROLLER_CREATE = 61130280;
    public static final int CONTROLLER_INIT_CORE_ENGINE = 710614;
    public static final int CREATE_AND_POST_THREADS = 52544424;
    public static final int CREATE_PROFILE = 13375081;
    public static final int CREATE_RUNNING_CORE_INFO = 84507646;
    public static final int CREATE_STARTUP_TASKS = 79932524;
    public static final int CREATE_THREADS = 19852991;
    public static final int DECIDE_RCI_REASON = 27281546;
    public static final int DETECT_LIBS_MAYBE_DAMAGED = 19818227;
    public static final int EXTRACTOR = 33333209;
    public static final int EXTRACTOR_7Z_FAILED_CODE = 58429806;
    public static final int EXTRACTOR_EXISTS = 62742041;
    public static final int EXTRACTOR_FAILED_CODE = 91853489;
    public static final int EXTRACTOR_START = 82176388;
    public static final int EXTRACTOR_SUCCESS = 98786255;
    public static final int FAILURE_REPORTER = 25014329;
    public static final int FIRST_AOSP_WEBVIEW = 70209870;
    public static final int FIRST_AW_CONTENTS = 28567496;
    public static final int FIRST_EXPORT_WEBVIEW = 89251552;
    public static final int FIRST_EXPORT_WEBVIEW_WAIT = 65502094;
    public static final int FLUSH_UNFINISHED_TASKS = 77759114;
    public static final int INITIALIZER = 30640195;
    public static final int INIT_CORE_ENGINE = 12790545;
    public static final int INIT_CORE_FACTORY = 10605146;
    public static final int INIT_FAILED_CODE = 52126823;
    public static final int INIT_FAILED_MESSAGE = 97629412;
    public static final int INIT_FINISHED = 17775349;
    public static final int INIT_NATIVE_LIBRARIES = 61026458;
    public static final int INIT_NOTIFY_SUCCESS = 66107289;
    public static final int INIT_UC_PLAYER = 5846406;
    public static final int INTEGRATION_TYPE = 22816231;
    public static final int INVALID_LRCI_REASON = 59611118;
    public static final int IS_FIRST_USED = 54064721;
    public static final int IS_REUSED = 50771639;
    public static final int LOAD_DEX = 41045988;
    public static final int LOAD_SO = 8802255;
    public static final int NEED_VERIFY = 45101841;
    public static final int PLAYER_INITIALIZER = 43270502;
    public static final int POST_CONTINUE_INIT_LIBS = 877095;
    public static final int POST_CREATE_THREADS = 53294787;
    public static final int POST_INITIALIZER = 56680907;
    public static final int POST_UPDATE_START = 83140124;
    public static final int POST_UPDATE_SUCCESS = 39359345;
    public static final int PRELOAD_CLASS = 20455176;
    public static final int PRELOAD_CORE_CLASS = 98017296;
    public static final int PRELOAD_CORE_DEX_LEAD_TIME = 41005100;
    public static final int PRELOAD_CORE_DEX_WAIT_TIME = 74845040;
    public static final int PRELOAD_CORE_LIB_LEAD_TIME = 8688931;
    public static final int PRELOAD_CORE_LIB_WAIT_TIME = 7061387;
    public static final int PRE_CREATE_THREADS = 63418442;
    public static final int PRE_MAIN_MESSAGE_LOOP_RUN = 7743519;
    public static final int PRE_START_CORE_ENGINE = 8048754;
    public static final int RE_EXTRACT_COUNT = 84931846;
    public static final int SDK_INIT_READY = 4063745;
    public static final int SETUP_INIT_CORE_ENGINE = 35136550;
    public static final int SETUP_NATIVE_UI = 66640822;
    public static final int START = 39408853;
    public static final int START_CHROMIUM_LOCKED = 95597406;
    public static final int SYNC_START_CHROMIUM_LOCKED = 2212156;
    public static final int U4_PATCH_START = 24704882;
    public static final int UNKNOWN = -1;
    public static final int UPDATE_EXISTS = 59143030;
    public static final int UPDATE_FAILED_CODE = 14038384;
    public static final int UPDATE_HEAD_VALIDITY = 50903368;
    public static final int UPDATE_START = 63818335;
    public static final int UPDATE_SUCCESS = 70293340;
    public static final int USE_PRELOAD_CORE_DEX = 73158925;
    public static final int USE_PRELOAD_CORE_SO = 69787910;
    public static final int WEBVIEW_FACTORY_PROVIDER_INIT = 488704;
    public static final int WV_CMDLINE_SWITCH = 13669899;
    public static final int WV_ENGINE_APP_STATUS = 62771089;
    public static final int WV_ENGINE_INITIALIZE = 84735684;
    public static final int WV_ENGINE_INIT_CMPROVIDER = 20071748;
    public static final int WV_ENGINE_INIT_CONTEXT = 68861246;
    public static final int WV_ENGINE_INIT_LOADER = 11578644;
    public static final int WV_ENGINE_PRE_INIT_CMPROVIDER = 70474371;
    public static final int WV_ENGINE_STATIC = 22609483;
    public static final int WV_ENGINE_THREADUTILS = 17264442;
    public static final int WV_ENGINE_WAIT_ROVIDER = 75767631;
    public static final int WV_NATIVE_READY = 39608340;

    @Interface
    public static final class Helper {
        public static final String desc(int i12) {
            return GrsBaseInfo.CountryCodeSource.UNKNOWN;
        }
    }
}
