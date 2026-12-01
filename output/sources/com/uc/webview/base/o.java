package com.uc.webview.base;

import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.android.phone.mobilesdk.socketcraft.api.WSContextConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o extends HashMap {
    public o() {
        put(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR), new int[]{0, 1});
        put(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_UPDATED_ERROR), new int[]{-1, 0, 1, 2});
        put(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR), new int[]{-1, 0, 1, 2});
        put(Integer.valueOf(SecExceptionCode.SEC_ERROR_INIT_PLUGIN_MERGED_SECURITY_BODY_ERROR), new int[]{-1, 0, 1, 3, 4});
        put(145, new int[]{0, 1, 2});
        put(146, new int[]{-1, 0, 1, 2, 11, 12, -1, 0, 1, 2});
        put(148, new int[]{1, 2, 3, 4});
        put(149, new int[]{0, 1, 2, 3, 4, 5});
        put(182, new int[]{2, 3, 4});
        put(183, new int[]{0, 1, 2, 3});
        put(188, new int[]{0, 1, 2});
        put(Integer.valueOf(WSContextConstant.HANDSHAKE_SEND_SIZE), new int[]{0, 1, 2});
    }
}
