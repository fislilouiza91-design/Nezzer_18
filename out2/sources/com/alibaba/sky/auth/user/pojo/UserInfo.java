package com.alibaba.sky.auth.user.pojo;

import com.alibaba.sky.util.d;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.utils.l;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class UserInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "UserInfo";
    public String adminSeq;
    public long companyId;
    public String email;
    public String firstName;
    public String gender;
    public boolean guestAccount;
    public String isAdmin;
    public boolean isRegister;
    public String lastName;
    public String loginId;
    public String loginMobile;
    public long memberSeq;
    public String phoneCountryCode;
    public String portraitUrl;

    public String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1384278238")) {
            return (String) iSurgeon.surgeon$dispatch("-1384278238", new Object[]{this});
        }
        try {
            return d.b(this);
        } catch (Throwable th) {
            l.d(TAG, th, new Object[0]);
            HashMap map = new HashMap();
            a.d(th, map, "errorMsg", "UserInfo_Parse_Error", map);
            return InitSecurityBridge.BLANK_STRING;
        }
    }
}
