package com.huawei.hms.push;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.task.PushClientBuilder;
import com.huawei.hms.api.Api;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AbstractClientBuilder;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.push.task.ProfileTask;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.ProfileReq;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.JsonUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HmsProfile {
    public static final int CUSTOM_PROFILE = 2;
    public static final int HUAWEI_PROFILE = 1;
    private static final String c = "HmsProfile";
    private Context a;
    private HuaweiApi<Api.ApiOptions.NoOptions> b;

    private HmsProfile(Context context) {
        this.a = null;
        Preconditions.checkNotNull(context);
        this.a = context;
        Api api = new Api(HuaweiApiAvailability.HMS_API_NAME_PUSH);
        if (context instanceof Activity) {
            this.b = new HuaweiApi<>((Activity) context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, (AbstractClientBuilder) new PushClientBuilder());
        } else {
            this.b = new HuaweiApi<>(context, (Api<Api.ApiOptions>) api, (Api.ApiOptions) null, new PushClientBuilder());
        }
        this.b.setKitSdkVersion(60700300);
    }

    private vl1.f<Void> a(int i, String str, int i2, String str2) {
        if (!isSupportProfile()) {
            wl1.g gVar = new wl1.g();
            ApiException apiException = ErrorEnum.ERROR_OPERATION_NOT_SUPPORTED.toApiException();
            synchronized (gVar.a) {
                try {
                    if (!gVar.b) {
                        gVar.b = true;
                        gVar.d = apiException;
                        gVar.a.notifyAll();
                        gVar.f();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gVar;
        }
        if (!TextUtils.isEmpty(str)) {
            String strA = a(this.a);
            if (TextUtils.isEmpty(strA)) {
                HMSLog.i(c, "agc connect services config missing project id.");
                vl1.g gVar2 = new vl1.g();
                gVar2.a(ErrorEnum.ERROR_MISSING_PROJECT_ID.toApiException());
                return gVar2.a;
            }
            if (str.equals(strA)) {
                str = "";
            }
        }
        ProfileReq profileReq = new ProfileReq();
        if (i == 0) {
            profileReq.setOperation(0);
            profileReq.setType(i2);
        } else {
            profileReq.setOperation(1);
        }
        String strReportEntry = PushBiUtil.reportEntry(this.a, PushNaming.PUSH_PROFILE);
        try {
            profileReq.setSubjectId(str);
            profileReq.setProfileId(yl1.b.a(str2));
            profileReq.setPkgName(this.a.getPackageName());
            return this.b.doWrite(new ProfileTask(PushNaming.PUSH_PROFILE, JsonUtil.createJsonString(profileReq), strReportEntry));
        } catch (Exception e) {
            if (e.getCause() instanceof ApiException) {
                vl1.g gVar3 = new vl1.g();
                ApiException apiException2 = (ApiException) e.getCause();
                gVar3.a(apiException2);
                PushBiUtil.reportExit(this.a, PushNaming.PUSH_PROFILE, strReportEntry, apiException2.getStatusCode());
                return gVar3.a;
            }
            vl1.g gVar4 = new vl1.g();
            Context context = this.a;
            ErrorEnum errorEnum = ErrorEnum.ERROR_INTERNAL_ERROR;
            PushBiUtil.reportExit(context, PushNaming.PUSH_PROFILE, strReportEntry, errorEnum);
            gVar4.a(errorEnum.toApiException());
            return gVar4.a;
        }
    }

    private boolean b(Context context) {
        return c.b(context) >= 110001400;
    }

    public static HmsProfile getInstance(Context context) {
        return new HmsProfile(context);
    }

    public vl1.f<Void> addProfile(int i, String str) {
        return addProfile("", i, str);
    }

    public vl1.f<Void> deleteProfile(String str) {
        return deleteProfile("", str);
    }

    public boolean isSupportProfile() {
        if (!c.d(this.a)) {
            return true;
        }
        if (c.c()) {
            HMSLog.i(c, "current EMUI version below 9.1, not support profile operation.");
            return false;
        }
        if (b(this.a)) {
            return true;
        }
        HMSLog.i(c, "current HwPushService.apk version below 11.0.1.400,please upgrade your HwPushService.apk version.");
        return false;
    }

    public vl1.f<Void> addProfile(String str, int i, String str2) {
        if (i == 1 || i == 2) {
            if (!TextUtils.isEmpty(str2)) {
                return a(0, str, i, str2);
            }
            HMSLog.i(c, "add profile params is empty.");
            vl1.g gVar = new vl1.g();
            gVar.a(ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException());
            return gVar.a;
        }
        HMSLog.i(c, "add profile type undefined.");
        wl1.g gVar2 = new wl1.g();
        ApiException apiException = ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException();
        synchronized (gVar2.a) {
            try {
                if (!gVar2.b) {
                    gVar2.b = true;
                    gVar2.d = apiException;
                    gVar2.a.notifyAll();
                    gVar2.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar2;
    }

    public vl1.f<Void> deleteProfile(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            return a(1, str, -1, str2);
        }
        HMSLog.e(c, "del profile params is empty.");
        wl1.g gVar = new wl1.g();
        ApiException apiException = ErrorEnum.ERROR_PUSH_ARGUMENTS_INVALID.toApiException();
        synchronized (gVar.a) {
            try {
                if (!gVar.b) {
                    gVar.b = true;
                    gVar.d = apiException;
                    gVar.a.notifyAll();
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    private static String a(Context context) {
        return ((tl1.e) sl1.a.b(context)).getString("client/project_id");
    }
}
