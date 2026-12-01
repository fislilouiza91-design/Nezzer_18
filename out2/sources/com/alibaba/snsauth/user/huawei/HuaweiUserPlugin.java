package com.alibaba.snsauth.user.huawei;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.support.hwid.HuaweiIdAuthManager;
import com.huawei.hms.support.hwid.request.HuaweiIdAuthParams;
import com.huawei.hms.support.hwid.request.HuaweiIdAuthParamsHelper;
import com.huawei.hms.support.hwid.result.AuthHuaweiId;
import im.a;
import java.util.concurrent.atomic.AtomicReference;
import sm.b;
import vl1.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class HuaweiUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "HuaweiUserPlugin";
    private static AtomicReference<a> mSnsAuthCallback = new AtomicReference<>(null);
    private f<AuthHuaweiId> authHuaweiIdTask;
    private a callback;

    private void authFail() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27362120")) {
            iSurgeon.surgeon$dispatch("27362120", new Object[]{this});
            return;
        }
        f<AuthHuaweiId> fVar = this.authHuaweiIdTask;
        if (fVar != null) {
            ApiException apiExceptionA = fVar.a();
            if (apiExceptionA instanceof ApiException) {
                int statusCode = apiExceptionA.getStatusCode();
                SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
                snsAuthErrorInfo.err_code = statusCode;
                a aVar = this.callback;
                if (aVar != null) {
                    ((b) aVar).b(snsAuthErrorInfo);
                }
            }
        }
    }

    private void login(Activity activity, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "385945611")) {
            iSurgeon.surgeon$dispatch("385945611", new Object[]{this, activity, aVar});
        } else {
            this.callback = aVar;
            activity.startActivityForResult(HuaweiIdAuthManager.getService(activity, new HuaweiIdAuthParamsHelper(HuaweiIdAuthParams.DEFAULT_AUTH_REQUEST_PARAM).setIdToken().setAccessToken().setEmail().createParams()).getSignInIntent(), SecExceptionCode.SEC_ERROR_ATLAS_ENC_DATA_FILE_MISMATCH);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "818266584") ? (String) iSurgeon.surgeon$dispatch("818266584", new Object[]{this}) : "hms";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1391333526")) {
            iSurgeon.surgeon$dispatch("-1391333526", new Object[]{this, context});
        } else {
            super.initialize(context);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1888597088")) {
            iSurgeon.surgeon$dispatch("-1888597088", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1002) {
            f<AuthHuaweiId> authResultFromIntent = HuaweiIdAuthManager.parseAuthResultFromIntent(intent);
            this.authHuaweiIdTask = authResultFromIntent;
            if (authResultFromIntent == null || !authResultFromIntent.d()) {
                authFail();
                return;
            }
            AuthHuaweiId authHuaweiId = (AuthHuaweiId) this.authHuaweiIdTask.b();
            if (authHuaweiId == null) {
                authFail();
                return;
            }
            BaseSnsUserInfo baseSnsUserInfo = new BaseSnsUserInfo();
            baseSnsUserInfo.from = "hms";
            baseSnsUserInfo.userId = authHuaweiId.getUnionId();
            baseSnsUserInfo.firstName = authHuaweiId.getDisplayName();
            baseSnsUserInfo.accessToken = authHuaweiId.getAccessToken();
            a aVar = this.callback;
            if (aVar != null) {
                ((b) aVar).c(baseSnsUserInfo);
            }
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "980733117")) {
            iSurgeon.surgeon$dispatch("980733117", new Object[]{this, activity, aVar});
        } else {
            super.snsAuthLogin(activity, aVar);
            login(activity, aVar);
        }
    }
}
