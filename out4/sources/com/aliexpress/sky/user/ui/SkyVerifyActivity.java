package com.aliexpress.sky.user.ui;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.t;
import androidx.fragment.app.FragmentManager;
import com.alibaba.sky.auth.user.pojo.BindVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.EmailVerifyRequestParams;
import com.alibaba.sky.auth.user.pojo.PhoneVerifyCodeParams;
import com.alibaba.sky.auth.user.pojo.inputparams.SMSCodeRequestParam;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.ui.newloginandregister.view.SNSLoginView;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyEmailVerifyFrameFragmentV2;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyPhoneVerifyFrameFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyVerifyForBindFragment;
import com.aliexpress.sky.user.util.x;
import com.alipay.android.phone.mobilesdk.socketcraft.framing.CloseFrame;
import com.taobao.agoo.control.data.RegisterDO;
import java.io.Serializable;
import o61.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyVerifyActivity extends SkyBaseTrackActivity implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public SkyEmailVerifyFrameFragmentV2 a;
    public EmailVerifyRequestParams b;
    public boolean c = false;
    public String d = "";
    public String e = "US";
    public boolean f = false;
    public final a g = new a();

    public class a implements com.aliexpress.service.eventcenter.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.app.Activity, android.content.Context, com.aliexpress.sky.user.ui.SkyVerifyActivity] */
        public void onEventHandler(EventBean eventBean) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1285271584")) {
                iSurgeon.surgeon$dispatch("-1285271584", new Object[]{this, eventBean});
                return;
            }
            EventType eventType = eventBean.eventType;
            if (eventType == null || !eventType.name.equals("RegisterVerifyEvent")) {
                return;
            }
            int i = eventBean.eventType.id;
            ?? r3 = SkyVerifyActivity.this;
            if (i == 1001) {
                Object object = eventBean.getObject();
                if (r3.a == null || !r3.a.isAdded() || object == null) {
                    return;
                }
                r3.a.W2(object.toString());
                return;
            }
            h0 h0Var = h0.a;
            if (i == 1002) {
                AEApp aEApp = com.aidc.immortal.a.a;
                if (aEApp.getSharedPreferences(aEApp.getPackageName(), 0).getInt("SKY_PASSWORD_MOVE_TO_END", 0) == 1 && r3.b != null && !SkyConfigManager.l().v("", RegisterDO.JSON_CMD_REGISTER, r3.b.countryCode)) {
                    if (!h0Var.c() || h0Var.b()) {
                        Intent intent = new Intent((Context) r3, (Class<?>) SkySetPasswordActivity.class);
                        intent.putExtra("setPasswordPageParams", "email");
                        intent.putExtra("account", r3.d);
                        r3.startActivity(intent);
                    } else {
                        try {
                            Intent intent2 = new Intent((Context) r3, (Class<?>) SkyCreatePasskeyActivity.class);
                            intent2.putExtra("create_passkey_type", "create_passkey_after_register_email");
                            r3.startActivity(intent2);
                        } catch (Throwable th) {
                            ToastUtil.d((Context) r3, 2131890993, ToastUtil.ToastType.ERROR);
                            dm.j.a("SkyVerifyActivity_startCreatePasskey_register_error", th);
                        }
                    }
                }
                r3.finish();
                return;
            }
            if (i == 1006) {
                if (h0Var.c() && r3.b != null && !r3.b.accountHavePasskey && !h0Var.b()) {
                    try {
                        Intent intent3 = new Intent((Context) r3, (Class<?>) SkyCreatePasskeyActivity.class);
                        intent3.putExtra("create_passkey_type", "create_passkey_after_login_email");
                        r3.startActivity(intent3);
                    } catch (Throwable th2) {
                        ToastUtil.d((Context) r3, 2131890993, ToastUtil.ToastType.ERROR);
                        dm.j.a("SkyVerifyActivity_startCreatePasskey_login_error", th2);
                    }
                }
                r3.finish();
                return;
            }
            if (i != 1007) {
                if (i == 1008 && r3.a != null && r3.a.isAdded()) {
                    r3.a.U2();
                    return;
                }
                return;
            }
            Object object2 = eventBean.getObject();
            if (r3.a == null || !r3.a.isAdded() || object2 == null) {
                return;
            }
            r3.a.V2(object2.toString());
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseActivity
    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1610730528")) {
            iSurgeon.surgeon$dispatch("1610730528", new Object[]{this});
            return;
        }
        SharedPreferences sharedPreferences = getApplication().getSharedPreferences(getPackageName(), 0);
        boolean z = sharedPreferences.getBoolean("CAN_SHOW_RETAIN_USER_DIALOG", true);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (!(InstrumentAPI.support(iSurgeon2, "-955726974") ? ((Boolean) iSurgeon2.surgeon$dispatch("-955726974", new Object[]{this})).booleanValue() : true) || !z || this.f || this.c) {
            super.onBackPressed();
            return;
        }
        this.c = true;
        try {
            TroubleSignInDialog.b.a(this.e).show(getSupportFragmentManager(), "trouble_sign_in_dialog");
            sharedPreferences.edit().putBoolean("CAN_SHOW_RETAIN_USER_DIALOG", false).commit();
        } catch (Throwable th) {
            th.printStackTrace();
            dm.j.a("SkyVerifyActivity_onBackPressed_error", th);
        }
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-67630975")) {
            iSurgeon.surgeon$dispatch("-67630975", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setContentView(2131558494);
        x.e(this);
        x.h(this);
        x.d(this);
        Intent intent = getIntent();
        if (intent != null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.b bVarA = t.a(supportFragmentManager, supportFragmentManager);
            Serializable serializableExtra = intent.getSerializableExtra("verifyRequestIntentParam");
            Serializable serializableExtra2 = intent.getSerializableExtra("verifyPhoneRequestIntentParam");
            Serializable serializableExtra3 = intent.getSerializableExtra("verifyPhoneSMSLoginParam");
            Serializable serializableExtra4 = intent.getSerializableExtra("verifyEmailOrPhoneForBindParam");
            this.e = intent.getStringExtra("registerSelectedCountryCode");
            if (serializableExtra instanceof EmailVerifyRequestParams) {
                EmailVerifyRequestParams emailVerifyRequestParams = (EmailVerifyRequestParams) serializableExtra;
                this.b = emailVerifyRequestParams;
                this.d = emailVerifyRequestParams.email;
                SkyEmailVerifyFrameFragmentV2 skyEmailVerifyFrameFragmentV2S2 = SkyEmailVerifyFrameFragmentV2.S2(emailVerifyRequestParams);
                this.a = skyEmailVerifyFrameFragmentV2S2;
                bVarA.j(2131363641, skyEmailVerifyFrameFragmentV2S2, "SkyEmailRegisterVerifyFrameFragment");
                bVarA.o(false);
                EventCenter eventCenterB = EventCenter.b();
                EventType[] eventTypeArr = {EventType.build("RegisterVerifyEvent", 1001)};
                a aVar = this.g;
                eventCenterB.e(aVar, eventTypeArr);
                EventCenter.b().e(aVar, new EventType[]{EventType.build("RegisterVerifyEvent", 1002)});
                EventCenter.b().e(aVar, new EventType[]{EventType.build("RegisterVerifyEvent", CloseFrame.ABNORMAL_CLOSE)});
                EventCenter.b().e(aVar, new EventType[]{EventType.build("RegisterVerifyEvent", CloseFrame.NO_UTF8)});
                EventCenter.b().e(aVar, new EventType[]{EventType.build("RegisterVerifyEvent", CloseFrame.POLICY_VALIDATION)});
            } else if (serializableExtra2 instanceof PhoneVerifyCodeParams) {
                PhoneVerifyCodeParams phoneVerifyCodeParams = (PhoneVerifyCodeParams) serializableExtra2;
                this.d = phoneVerifyCodeParams.phoneCountryNum + "-" + phoneVerifyCodeParams.mobileNum;
                bVarA.j(2131363641, SkyPhoneVerifyFrameFragment.X2(phoneVerifyCodeParams), "SkyPhoneVerifyFrameFragment");
                bVarA.o(false);
            } else if (serializableExtra3 instanceof SMSCodeRequestParam) {
                SMSCodeRequestParam sMSCodeRequestParam = (SMSCodeRequestParam) serializableExtra3;
                this.d = sMSCodeRequestParam.cellphone;
                SkyPhoneVerifyFrameFragment skyPhoneVerifyFrameFragmentY2 = SkyPhoneVerifyFrameFragment.Y2(sMSCodeRequestParam);
                this.f = sMSCodeRequestParam.isBind;
                bVarA.j(2131363641, skyPhoneVerifyFrameFragmentY2, "SkyPhoneVerifyFrameFragment");
                bVarA.o(false);
            } else if (serializableExtra4 instanceof BindVerifyRequestParams) {
                BindVerifyRequestParams bindVerifyRequestParams = (BindVerifyRequestParams) serializableExtra4;
                SkyVerifyForBindFragment skyVerifyForBindFragmentS2 = SkyVerifyForBindFragment.S2(bindVerifyRequestParams);
                this.f = bindVerifyRequestParams.isBind;
                bVarA.j(2131363641, skyVerifyForBindFragmentS2, "SkyEmailVerifyForBindFragment");
                bVarA.o(false);
            }
        }
        EventCenter.b().e(this, new EventType[]{EventType.build(SNSLoginView.SNS_LOGIN_SUCCESS_EVENT_NAME, SNSLoginView.SNS_LOGIN_SUCCESS_EVENT_ID)});
        EventCenter.b().e(this, new EventType[]{EventType.build("AccountEventNew", 107)});
    }

    @Override // com.aliexpress.sky.user.ui.SkyBaseTrackActivity, com.aliexpress.sky.user.ui.SkyBaseStatusBarActivity
    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494732801")) {
            iSurgeon.surgeon$dispatch("1494732801", new Object[]{this});
            return;
        }
        super.onDestroy();
        EventCenter.b().f(this.g);
        EventCenter.b().f(this);
    }

    public void onEventHandler(EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622774451")) {
            iSurgeon.surgeon$dispatch("-1622774451", new Object[]{this, eventBean});
            return;
        }
        if (eventBean != null && eventBean.getEventId() == 8888) {
            finish();
        } else {
            if (eventBean == null || eventBean.getEventId() != 107) {
                return;
            }
            finish();
        }
    }
}
