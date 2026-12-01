package com.alibaba.snsauth.user.ins;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.ins.bean.InstagramUserInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.IOException;
import java.util.HashMap;
import km.c;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class InsUserPlugin extends AbstractSnsUserPlugin {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "InsUserPlugin";
    private String forceShowEnglish = "true";
    private Activity mActivity;
    private im.a mSnsAuthCallback;

    public class a implements lm.a<String> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // lm.a
        public final void a(mm.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-386245599")) {
                iSurgeon.surgeon$dispatch("-386245599", new Object[]{this, aVar});
                return;
            }
            int i = aVar.a;
            InsUserPlugin insUserPlugin = InsUserPlugin.this;
            if (i == -102) {
                insUserPlugin.onSnsAuthCancelCallback();
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 60000;
            snsAuthErrorInfo.err_msg = "get token failed" + aVar.toString();
            insUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        public final void b(Object obj) {
            String str = (String) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-512810801")) {
                iSurgeon.surgeon$dispatch("-512810801", new Object[]{this, str});
            } else {
                InsUserPlugin.this.getUserInfo(str);
            }
        }
    }

    public class b implements lm.a<InstagramUserInfo> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // lm.a
        public final void a(mm.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1799688448")) {
                iSurgeon.surgeon$dispatch("1799688448", new Object[]{this, aVar});
                return;
            }
            int i = aVar.a;
            InsUserPlugin insUserPlugin = InsUserPlugin.this;
            if (i == -107) {
                HashMap map = new HashMap();
                map.put("forceShowEnglish", insUserPlugin.forceShowEnglish);
                jm.a.c(insUserPlugin.mActivity, map);
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_msg = "get userinfo failed" + aVar.toString();
            int i2 = aVar.a;
            if (i2 == -105) {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_HTTP_REQUEST_FAILED;
            } else if (i2 == -104) {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_JSON_PARSE_FAILED;
            } else {
                snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_OTHER_ERROR;
            }
            insUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        public final void b(Object obj) {
            InstagramUserInfo instagramUserInfo = (InstagramUserInfo) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1488793796")) {
                iSurgeon.surgeon$dispatch("-1488793796", new Object[]{this, instagramUserInfo});
                return;
            }
            InsUserPlugin insUserPlugin = InsUserPlugin.this;
            if (instagramUserInfo != null) {
                insUserPlugin.onSnsAuthSuccessCallback(instagramUserInfo);
                return;
            }
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.INSTAGRAM_AUTH_GET_USER_INFO_FAILED;
            snsAuthErrorInfo.err_msg = "get userinfo failed, userinfo is null";
            insUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getUserInfo(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1690541399")) {
            iSurgeon.surgeon$dispatch("1690541399", new Object[]{this, str});
            return;
        }
        try {
            c.c(str, new b());
        } catch (IOException e) {
            e.printStackTrace();
            tm.b.c("ins_getUserInfo", e);
        } catch (JSONException e2) {
            e2.printStackTrace();
            tm.b.c("ins_getUserInfo", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthCancelCallback() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1439120796")) {
            iSurgeon.surgeon$dispatch("1439120796", new Object[]{this});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).a("instagram");
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthFailedCallback(SnsAuthErrorInfo snsAuthErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-134466773")) {
            iSurgeon.surgeon$dispatch("-134466773", new Object[]{this, snsAuthErrorInfo});
            return;
        }
        snsAuthErrorInfo.from = "instagram";
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).b(snsAuthErrorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnsAuthSuccessCallback(InstagramUserInfo instagramUserInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "646643865")) {
            iSurgeon.surgeon$dispatch("646643865", new Object[]{this, instagramUserInfo});
            return;
        }
        im.a aVar = this.mSnsAuthCallback;
        if (aVar != null) {
            ((sm.b) aVar).c(instagramUserInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public String getPluginName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "897229944") ? (String) iSurgeon.surgeon$dispatch("897229944", new Object[]{this}) : "instagram";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(Context context, Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "734708262")) {
            iSurgeon.surgeon$dispatch("734708262", new Object[]{this, context, obj});
        } else {
            if (context == null) {
                throw new IllegalArgumentException("context can not be null");
            }
            this.forceShowEnglish = (String) obj;
            jm.a.a(context);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754836220")) {
            iSurgeon.surgeon$dispatch("-754836220", new Object[]{this});
            return;
        }
        try {
            if (jm.a.b()) {
                jm.a.d();
            }
        } catch (Exception e) {
            e.printStackTrace();
            tm.b.c("ins_logout", e);
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onActivityResult(int i, int i2, Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473678272")) {
            iSurgeon.surgeon$dispatch("-473678272", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), intent});
            return;
        }
        String str = TAG;
        StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onActivityResult requestCode: ", i2, " resultCode: ", " data: ");
        sbB.append(intent);
        tm.a.b(str, sbB.toString());
        jm.a.e(i, i2, intent, new a());
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(Activity activity, im.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053077341")) {
            iSurgeon.surgeon$dispatch("1053077341", new Object[]{this, activity, aVar});
            return;
        }
        String str = TAG;
        tm.a.b(str, "snsAuthLogin begin");
        tm.a.b(str, "snsAuthLogin activity: " + activity + " callback: " + aVar);
        this.mActivity = activity;
        this.mSnsAuthCallback = aVar;
        tm.a.b(str, "snsAuthLogin user is not logged in , invoke login to authorize");
        HashMap map = new HashMap();
        map.put("forceShowEnglish", this.forceShowEnglish);
        jm.a.c(activity, map);
        tm.a.b(str, "snsAuthLogin end");
    }
}
