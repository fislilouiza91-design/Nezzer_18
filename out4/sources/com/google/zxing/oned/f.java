package com.google.zxing.oned;

import com.aliexpress.sky.user.util.AEWVPasskey;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.flowcontrol.FlowControl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends l {
    public static final int[] a;

    static {
        "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();
        a = new int[]{276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, FlowControl.STATUS_FLOW_CTRL_ALL, 418, AEWVPasskey.ERROR_CODE_NOT_SUPPORT, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, ErrorCode.APP_NOT_BIND, 278, 436, 434, 428, FlowControl.STATUS_FLOW_CTRL_BRUSH, 406, 410, 364, 358, 310, 314, ErrorCode.DM_DEVICEID_INVALID, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
    }
}
