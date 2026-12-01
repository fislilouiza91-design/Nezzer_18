package com.huawei.hms.support.feature.result;

import android.text.TextUtils;
import androidx.appcompat.view.menu.c;
import com.huawei.hms.common.api.CommonStatusCodes;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class AbstractAuthResultCode extends CommonStatusCodes {
    public static final int RESULT_CODE_CANCELLED = 2012;
    public static final int RESULT_CODE_EXECUTING = 2013;
    public static final int RESULT_CODE_FAILED = 2014;
    public static final int SIGN_IN_JSONEXCEPTION = 2015;
    private static final Map<Integer, String> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(2012, "Auth canceled by subscriber");
        map.put(2013, "Auth executing");
        map.put(2014, "An unrecoverable auth failure occurred");
    }

    public static String getResultDescription(int i) {
        String str = a.get(Integer.valueOf(i));
        return TextUtils.isEmpty(str) ? c.a(i, "unknown status code: ") : str;
    }
}
