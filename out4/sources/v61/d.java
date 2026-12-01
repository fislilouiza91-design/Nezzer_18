package v61;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.sky.auth.user.pojo.RetrievePasswordInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyReloginPassFragment a;

    public class a implements zl.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(RetrievePasswordInfo retrievePasswordInfo) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-825686451")) {
                iSurgeon.surgeon$dispatch("-825686451", new Object[]{this, retrievePasswordInfo, null});
                return;
            }
            Activity activity = d.this.a.getActivity();
            if (activity != null) {
                String str = !TextUtils.isEmpty(retrievePasswordInfo.passwordRetrieveH5Url) ? retrievePasswordInfo.passwordRetrieveH5Url : "https://accounts.aliexpress.com/user/company/forget_password_input_email.htm?isBuyer=true";
                if (c0.g().k().f()) {
                    c0.g().k().j(activity, str);
                    return;
                }
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse(str));
                activity.startActivity(intentB);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-746725973")) {
                iSurgeon.surgeon$dispatch("-746725973", new Object[]{this, 1099, "", null});
                return;
            }
            Activity activity = d.this.a.getActivity();
            if (activity != null) {
                if (c0.g().k().f()) {
                    c0.g().k().j(activity, "https://accounts.aliexpress.com/user/company/forget_password_input_email.htm?isBuyer=true");
                    return;
                }
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b(CommonConstant.ACTION.HWID_SCHEME_URL);
                intentB.setData(Uri.parse("https://accounts.aliexpress.com/user/company/forget_password_input_email.htm?isBuyer=true"));
                activity.startActivity(intentB);
            }
        }
    }

    public d(SkyReloginPassFragment skyReloginPassFragment) {
        this.a = skyReloginPassFragment;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1072783331")) {
            iSurgeon.surgeon$dispatch("-1072783331", new Object[]{this, view});
            return;
        }
        try {
            q61.g gVarF = c0.g().f();
            SkyReloginPassFragment skyReloginPassFragment = this.a;
            if (gVarF != null) {
                gVarF.i(skyReloginPassFragment.getPage(), "Forget_Password_Click");
            }
            skyReloginPassFragment.B.o();
            pl.a.h().l(new a());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("", e, new Object[0]);
            dm.j.a("SkyReloginPassFragment_OnClick_Error", e);
        }
    }
}
