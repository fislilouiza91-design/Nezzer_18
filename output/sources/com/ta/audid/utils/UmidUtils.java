package com.ta.audid.utils;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class UmidUtils {
    private static String mUmidToken = "";

    public static synchronized String getUmidToken(Context context) {
        if (!TextUtils.isEmpty(mUmidToken)) {
            return mUmidToken;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IUMIDComponent uMIDComp = SecurityGuardManager.getInstance(context).getUMIDComp();
            uMIDComp.initUMIDSync(0);
            UtdidLogger.d("", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            String securityToken = uMIDComp.getSecurityToken(0);
            if (!TextUtils.isEmpty(securityToken) && securityToken.length() != 24) {
                mUmidToken = securityToken;
                return securityToken;
            }
            return securityToken;
        } catch (Throwable th2) {
            UtdidLogger.d("", th2);
            return "";
        }
    }
}
