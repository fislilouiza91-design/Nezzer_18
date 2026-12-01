package com.taobao.opentracing.impl;

import android.text.TextUtils;
import androidx.fragment.app.a;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Utils {
    private static final String VERSION = "03";
    private static AtomicInteger seqNo = new AtomicInteger(0);

    public static String traceId() {
        StringBuilder sbA = a.a(36, VERSION);
        sbA.append(System.currentTimeMillis());
        sbA.append(new DecimalFormat("00").format((seqNo.getAndIncrement() & Integer.MAX_VALUE) % 100));
        return sbA.toString();
    }

    public static String urlEncode(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, OConstant.UTF_8);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }
}
