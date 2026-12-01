package com.uc.webview.base;

import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.uc.crashsdk.export.ExitType;
import com.uc.webview.base.annotations.Api;
import org.android.spdy.SpdySession;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Api
public enum ErrorCode {
    CONTEXT_IS_NULL(1),
    NEED_AT_LEAST_ONE_LIB_CONFIG(2),
    INVALID_COMPRESSED_LIB(3),
    INVALID_DECOMPRESSED_DIR(4),
    UNSUPPORT_FOR_NOT_EXTRACT_NATIVE_LIBS(5),
    CORE_DEX_FILE_NOT_EXISTS(100),
    VERIFY_DEX_FAILED(101),
    VERIFY_LIB_FAILED(102),
    CORE_FACTORY_NOT_FOUND(103),
    INVALID_ALLIN_CORE(104),
    NATIVE_LIBRARIES_MISSING(105),
    INIT_CORE_ENGINE_FAILED(106),
    INIT_WAIT_TIMEOUT(107),
    LOAD_NATIVE_LIB_FAILED(ExitType.UNEXP_REASON_CRASH_JAVA),
    EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED(ExitType.UNEXP_REASON_CRASH_NATIVE),
    COMPATIABLE_INVALID_CONFIGS(110),
    COMPATIABLE_INVALID_APP_KEY(111),
    COMPATIABLE_NOT_SUPPORT_ARCH(ExitType.UNEXP_REASON_FREEZER),
    COMPATIABLE_NOT_SUPPORT_ANDROID_VERSION(ExitType.UNEXP_REASON_INITIALIZATION_FAILURE),
    COMPATIABLE_NOT_SUPPORT_CORE_VERSION(ExitType.UNEXP_REASON_OTHER_KILLED_BY_SYSTEM),
    LOAD_SEVEN_ZIP_LIB_FAILED(ExitType.UNEXP_REASON_PACKAGE_STATE_CHANGE),
    REPEAT_INITIALIZATION(ExitType.UNEXP_REASON_PACKAGE_UPDATED),
    STARTUP_CTRL_NOT_FOUND(ExitType.UNEXP_REASON_PERMISSION_CHANGE),
    LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID(ExitType.UNEXP_REASON_USER_REQUESTED),
    CUSTOM_EXTRACTION_AND_VERIFY_FAILED(ExitType.UNEXP_REASON_REASON_USER_STOPPED),
    COMPATIABLE_UNAUTHORIZED_APP(ThreadSwitcher.WHAT_FPS),
    LOAD_NATIVE_LIB_NOT_MATCH_WITH_PRELOAD(ThreadSwitcher.WHAT_BLOCK_FPS),
    DEX_NOT_MATCH_WITH_NATIVE_LIB(ThreadSwitcher.WHAT_HITCH_RATE),
    LONG_INITIALIZATION_AND_NO_RESPONSE(123),
    MKDIR_FAILED(200),
    STORAGE_SPACE_NOT_ENOUGH(201),
    GEN_FILE_FAILED(SpdySession.CUSTOM_FRAME_QUIC_DGRAM_UNRELIABLE_CHANNEL_TYPE),
    U4_INIT_FAILED(203),
    DECOMPRESS_SEVENZIP_ERROR(300),
    DECOMPRESS_UNTRUSTED_DIR_TRAVERSAL(MsgSubType.addBlackList),
    DECOMPRESS_CONTENTS_TOO_BIG(MsgSubType.removeBlackList),
    DECOMPRESS_FILES_TOO_MANY(MsgSubType.flowLimit),
    DECOMPRESS_FINISH_BUT_NO_FILES(MsgSubType.userToken),
    DECOMPRESS_INVALID_ZIP_FILE(MsgSubType.iosOccupied),
    DECOMPRESS_RENAME_FAILED(MsgSubType.connectState),
    DECOMPRESS_CUSTOM_VERIFICATION_FAILED(307),
    DECOMPRESS_U4_VERIFICATION_FAILED(308),
    DECOMPRESS_SEVENZIP_ERROR_NOSPC(309),
    UPDATE_FEATURE_DISABLED(400),
    UPDATE_INVALID_URL(401),
    UPDATE_DOWNLOAD_INTERRUPTED(402),
    UPDATE_GET_URL_FILE_INFO_FAILED(403),
    UPDATE_DOWNLOAD_SIZE_NOT_MATCH(404),
    UPDATE_FAILED_BECAUSE_FALLBACK_SYSTEM(MsgSubType.reqMsg),
    UPDATE_UC_PLAYER_DISABLED(406),
    UPDATE_INIT_DUPLICATED(407),
    UPDATE_MISSING_UCPLAYER_SO(408),
    EMBEDER_INIT_FINISHED_CALLBACK_FAILED(500),
    JSI_JSENGINE_NOT_FOUND(600),
    JSI_JSENGINE_INVALID_COMPRESSED_FILE(601),
    JSI_JSENGINE_INVALID_JSI_SO_FILE(602),
    JSI_JSENGINE_INVALID_CORE_SO_FILE(603),
    JSI_U4ENGINE_EXTRACT_FAILED(604),
    JSI_JSENGINE_LOADSO_FAILED(605),
    JSI_JSENGINE_INCOMPATIBLE_CORE(606);

    public final int code;

    ErrorCode(int i) {
        this.code = i;
    }

    public static boolean isErrorHasDetailMessage(int i) {
        return i == DECOMPRESS_SEVENZIP_ERROR.code || i == LOAD_NATIVE_LIB_FAILED.code || i == COMPATIABLE_NOT_SUPPORT_ARCH.code || i == EXTRACT_MULIT_TIMES_AND_ALWAYS_INIT_FAILED.code || i == EMBEDER_INIT_FINISHED_CALLBACK_FAILED.code;
    }

    public static boolean isErrorShouldCleanup(int i) {
        return i == MKDIR_FAILED.code || i == STORAGE_SPACE_NOT_ENOUGH.code || i == DECOMPRESS_SEVENZIP_ERROR_NOSPC.code;
    }

    public static boolean isErrorShouldReExtract(int i) {
        return i == DECOMPRESS_SEVENZIP_ERROR.code || i == VERIFY_DEX_FAILED.code || i == VERIFY_LIB_FAILED.code || i == LOAD_NATIVE_LIB_FAILED_AND_FILE_INVALID.code || i == DECOMPRESS_SEVENZIP_ERROR_NOSPC.code;
    }

    public static boolean isErrorShouldRestart(int i) {
        return i == CORE_FACTORY_NOT_FOUND.code || i == DECOMPRESS_FINISH_BUT_NO_FILES.code;
    }

    public static boolean isUnknownError(int i) {
        return i < 0;
    }

    public boolean equals(int i) {
        return this.code == i;
    }

    public UCKnownException get() {
        return new UCKnownException(this, (String) null, (Throwable) null);
    }

    public void report() throws UCKnownException {
        throw get();
    }

    public static boolean isUnknownError(UCKnownException uCKnownException) {
        return isUnknownError(uCKnownException.errCode());
    }

    public boolean equals(UCKnownException uCKnownException) {
        return uCKnownException != null && this.code == uCKnownException.errCode();
    }

    public UCKnownException get(String str) {
        return new UCKnownException(this, str, (Throwable) null);
    }

    public void report(String str) throws UCKnownException {
        throw get(str);
    }

    public UCKnownException get(String str, Throwable th) {
        return new UCKnownException(this, str, th);
    }

    public void report(String str, Throwable th) throws UCKnownException {
        throw get(str, th);
    }

    public UCKnownException get(Throwable th) {
        return new UCKnownException(this, (String) null, th);
    }

    public void report(Throwable th) throws UCKnownException {
        throw get(th);
    }
}
