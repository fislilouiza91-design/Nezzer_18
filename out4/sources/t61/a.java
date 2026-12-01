package t61;

import android.view.View;
import androidx.fragment.app.Fragment;
import aq0.a0;
import com.alibaba.sky.auth.snsuser.bean.LoginErrorInfo;
import com.alibaba.sky.auth.snsuser.bean.SnsLoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.sky.user.ui.fragments.base.SkySnsFragment;
import com.aliexpress.sky.user.util.y;
import tl.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ View a;
    public final /* synthetic */ String b;
    public final /* synthetic */ SkySnsFragment c;

    public a(SkySnsFragment skySnsFragment, View view, String str) {
        this.c = skySnsFragment;
        this.a = view;
        this.b = str;
    }

    public final void a(LoginErrorInfo loginErrorInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2016745126")) {
            iSurgeon.surgeon$dispatch("-2016745126", new Object[]{this, loginErrorInfo});
            return;
        }
        this.a.setEnabled(true);
        SkySnsFragment skySnsFragment = this.c;
        Fragment parentFragment = skySnsFragment.getParentFragment();
        if (parentFragment != null) {
            y.f(skySnsFragment.getActivity(), loginErrorInfo, parentFragment.getTag(), skySnsFragment.m);
        }
        b bVar = skySnsFragment.i;
        if (bVar != null) {
            bVar.a(loginErrorInfo);
        }
        l.e("SnsFragment", "SnsAuth Failed, Type: " + this.b, new Object[0]);
    }

    public final void b(SnsLoginInfo snsLoginInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80908276")) {
            iSurgeon.surgeon$dispatch("-80908276", new Object[]{this, snsLoginInfo});
            return;
        }
        this.a.setEnabled(true);
        StringBuilder sb = new StringBuilder("SnsAuthType: ");
        String str = this.b;
        sb.append(str);
        sb.append("onLoginSuccess, Info: ");
        sb.append(snsLoginInfo);
        l.a("SnsFragment", sb.toString(), new Object[0]);
        SkySnsFragment skySnsFragment = this.c;
        b bVar = skySnsFragment.i;
        if (bVar != null) {
            bVar.b(snsLoginInfo);
        }
        skySnsFragment.getContext().getSharedPreferences("SnsTypeStorage", 0).edit().putString("lastLoginSnsType", str).apply();
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-529386058")) {
            iSurgeon.surgeon$dispatch("-529386058", new Object[]{this});
            return;
        }
        this.a.setEnabled(true);
        b bVar = this.c.i;
        if (bVar != null) {
            bVar.onLoginCancel();
        }
        l.a("SnsFragment", a0.b(new StringBuilder(), this.b, "onLoginCancel"), new Object[0]);
    }
}
