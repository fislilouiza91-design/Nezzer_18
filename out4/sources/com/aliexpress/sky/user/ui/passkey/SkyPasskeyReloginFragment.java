package com.aliexpress.sky.user.ui.passkey;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.widget.RoundImageView;
import com.alibaba.sky.auth.user.pojo.ReloginConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.w.library.widget.CodeInputView;
import dm.j;
import oi.d;
import z61.n;
import z61.o;
import z61.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkyPasskeyReloginFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ReloginConfig h;
    public RelativeLayout i;
    public TextView j;
    public TextView k;
    public TextView l;
    public LinearLayout m;
    public LinearLayout n;
    public RoundImageView o;
    public LinearLayout p;
    public SkyShellActivity q;
    public SkyShellActivity r;
    public long s = 0;

    public static SkyPasskeyReloginFragment P2(SkyShellActivity skyShellActivity, SkyShellActivity skyShellActivity2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1526416941")) {
            return (SkyPasskeyReloginFragment) iSurgeon.surgeon$dispatch("1526416941", new Object[]{skyShellActivity, skyShellActivity2});
        }
        SkyPasskeyReloginFragment skyPasskeyReloginFragment = new SkyPasskeyReloginFragment();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1975893226")) {
            iSurgeon2.surgeon$dispatch("-1975893226", new Object[]{skyPasskeyReloginFragment, skyShellActivity});
        } else {
            skyPasskeyReloginFragment.q = skyShellActivity;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2080702823")) {
            iSurgeon3.surgeon$dispatch("-2080702823", new Object[]{skyPasskeyReloginFragment, skyShellActivity2});
            return skyPasskeyReloginFragment;
        }
        skyPasskeyReloginFragment.r = skyShellActivity2;
        return skyPasskeyReloginFragment;
    }

    public final String O2(String str) {
        int length;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1292198048")) {
            return (String) iSurgeon.surgeon$dispatch("-1292198048", new Object[]{this, str});
        }
        if (x.c(str) || (length = str.length()) == 1) {
            return str;
        }
        if (length == 2) {
            return str.substring(0, 1) + CodeInputView.MASK_TEXT;
        }
        if (length == 3) {
            return str.substring(0, 1) + CodeInputView.MASK_TEXT + str.substring(2, 3);
        }
        if (length != 4) {
            return str.substring(0, str.length() - 4) + "***" + str.substring(str.length() - 1, str.length());
        }
        return str.substring(0, 1) + "**" + str.substring(3, 4);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1828559911") ? (String) iSurgeon.surgeon$dispatch("-1828559911", new Object[]{this}) : "PASSKEY_Relogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1698707809") ? (String) iSurgeon.surgeon$dispatch("-1698707809", new Object[]{this}) : "passkeyrelogin";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-540189541")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-540189541", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "39037523") ? (View) iSurgeon.surgeon$dispatch("39037523", new Object[]{this, layoutInflater, viewGroup, bundle}) : layoutInflater.inflate(2131560778, (ViewGroup) null);
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490585942")) {
            iSurgeon.surgeon$dispatch("-490585942", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.i = (RelativeLayout) view.findViewById(2131365209);
        this.j = (TextView) view.findViewById(2131365208);
        this.m = (LinearLayout) view.findViewById(2131366895);
        this.n = (LinearLayout) view.findViewById(2131366611);
        this.o = view.findViewById(2131365774);
        this.k = (TextView) view.findViewById(2131368217);
        this.l = (TextView) view.findViewById(2131368216);
        this.p = (LinearLayout) view.findViewById(2131366116);
        this.h = ql.a.e().i();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "107429646")) {
            iSurgeon2.surgeon$dispatch("107429646", new Object[]{this});
        } else {
            this.p.setPadding(0, d.b(getActivity()), 0, 0);
            this.j.setText(com.aidc.immortal.a.a.getString(2131886268));
            ReloginConfig reloginConfig = this.h;
            String str = reloginConfig.portraitUrl;
            String str2 = reloginConfig.accountName;
            if (x.f(str)) {
                this.o.load(str);
            }
            if (x.f(str2)) {
                this.k.setText(str2);
            }
            try {
                String strF = "";
                ReloginConfig reloginConfigI = ql.a.e().i();
                if (reloginConfigI != null) {
                    if (x.f(reloginConfigI.mobileNum)) {
                        strF = reloginConfigI.mobileNum;
                    } else if (x.f(reloginConfigI.email)) {
                        strF = reloginConfigI.email;
                    }
                }
                if (x.c(strF)) {
                    strF = ql.a.e().f(com.aidc.immortal.a.a);
                }
                if (x.f(strF)) {
                    this.l.setVisibility(0);
                    if (!strF.contains("@")) {
                        this.l.setText(O2(strF));
                    } else if (strF.split("@").length == 2) {
                        String str3 = strF.split("@")[0];
                        this.l.setText(O2(str3) + "@" + strF.split("@")[1]);
                    }
                } else {
                    this.l.setVisibility(8);
                }
            } catch (Exception e) {
                j.a("PasskeyReloginUserInfo", e);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "607664993")) {
            iSurgeon3.surgeon$dispatch("607664993", new Object[]{this});
        } else {
            this.m.setOnClickListener(new n(this));
            this.i.setOnClickListener(new o(this));
            this.n.setOnClickListener(new p(this));
        }
        com.aliexpress.sky.user.util.x.c(view);
    }
}
