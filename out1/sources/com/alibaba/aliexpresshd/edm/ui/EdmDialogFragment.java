package com.alibaba.aliexpresshd.edm.ui;

import aj1.j;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.aliexpresshd.push.m;
import com.alibaba.droid.ripper.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.base.AEBasicDialogFragment;
import com.aliexpress.module.account.service.IAccountService;
import dh.t;
import eg.a;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class EdmDialogFragment extends AEBasicDialogFragment implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f8140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f8141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f8142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Button f8143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f8144k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f8146m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f8147n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f8148o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f8149p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f8150q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public a f8151r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f8152s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f8153t;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8145l = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f8154u = Boolean.FALSE;

    public final void E2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1117662963")) {
            iSurgeon.surgeon$dispatch("1117662963", new Object[]{this});
        } else if (getDialog() != null) {
            getDialog().dismiss();
        }
    }

    public final void F2(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942244681")) {
            iSurgeon.surgeon$dispatch("1942244681", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 0 || i10 == 1) {
            j.i("home", "Home_Email_Confirmation_Pop_Exposure", (Map) null);
        } else if (i10 == 2 || i10 == 3) {
            j.i("MyAccount", "Account_Email_Confirmation_Pop_Exposure", (Map) null);
        }
    }

    public final void G2(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1216141515")) {
            iSurgeon.surgeon$dispatch("1216141515", new Object[]{this, view});
            return;
        }
        this.f8140g = (TextView) view.findViewById(2131367327);
        this.f8141h = (TextView) view.findViewById(2131367326);
        this.f8144k = (ImageView) view.findViewById(2131364262);
        Button button = (Button) view.findViewById(2131362503);
        this.f8142i = button;
        button.setOnClickListener(this);
        this.f8144k.setOnClickListener(this);
        String str = this.f8146m;
        if (str != null) {
            this.f8140g.setText(str);
        }
        String str2 = this.f8147n;
        if (str2 != null) {
            this.f8141h.setText(str2);
        }
        String str3 = this.f8148o;
        if (str3 != null) {
            this.f8142i.setText(str3);
        }
    }

    public final void H2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1293105356")) {
            iSurgeon.surgeon$dispatch("1293105356", new Object[]{this, str});
        } else {
            this.f8148o = str;
        }
    }

    public final void I2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-999910926")) {
            iSurgeon.surgeon$dispatch("-999910926", new Object[]{this, str});
        } else {
            this.f8147n = str;
        }
    }

    public final void J2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "164121568")) {
            iSurgeon.surgeon$dispatch("164121568", new Object[]{this, str});
        } else {
            this.f8149p = str;
        }
    }

    public final void K2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1456564109")) {
            iSurgeon.surgeon$dispatch("-1456564109", new Object[]{this, str});
        } else {
            this.f8146m = str;
        }
    }

    public final void L2(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623562956")) {
            iSurgeon.surgeon$dispatch("-1623562956", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f8145l = i10;
        }
    }

    public final void M2(m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341594769")) {
            iSurgeon.surgeon$dispatch("341594769", new Object[]{this, mVar});
        } else {
            this.f8152s = mVar;
        }
    }

    public final void N2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1059747808")) {
            iSurgeon.surgeon$dispatch("1059747808", new Object[]{this, str});
        } else {
            this.f8150q = str;
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1006413413")) {
            iSurgeon.surgeon$dispatch("-1006413413", new Object[]{this, bundle});
            return;
        }
        if (getDialog() != null) {
            super.onActivityCreated(bundle);
            if (this.f8154u.booleanValue()) {
                dismiss();
                return;
            }
            Window window = getDialog().getWindow();
            window.setLayout(com.aliexpress.service.utils.a.a(getActivity(), 320.0f), -2);
            window.setGravity(17);
            WindowManager.LayoutParams attributes = getDialog().getWindow().getAttributes();
            attributes.type = 1999;
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(2131231644);
            getDialog().setCanceledOnTouchOutside(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218496312")) {
            iSurgeon.surgeon$dispatch("-1218496312", new Object[]{this, view});
            return;
        }
        int id = view.getId();
        if (id == 2131362503) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "944075560")) {
                iSurgeon2.surgeon$dispatch("944075560", new Object[]{this});
            } else {
                int i10 = this.f8145l;
                if (i10 >= 0) {
                    if (i10 == 0 || i10 == 1) {
                        this.f8151r.b(LanguageUtil.getAppLanguage(getActivity()), Boolean.TRUE);
                        j.c("home", "Home_Email_Confirmation_Pop_Yes_Click", (Map) null);
                        if (ib0.a.c().a("edm_ge_need_email_confirm", false)) {
                            ib0.a.c().A("edm_email_status", "C");
                        }
                    } else if (i10 == 2 || i10 == 3) {
                        this.f8151r.a(LanguageUtil.getAppLanguage(getActivity()), this.f8150q, Boolean.TRUE);
                        j.c("MyAccount", "Account_Email_Confirmation_Pop_Yes_Click", (Map) null);
                        if (ib0.a.c().a("edm_ge_need_email_confirm", false)) {
                            ib0.a.c().A("edm_email_status", "C");
                        }
                    } else if (i10 == 4) {
                        j.c("NotificationSettings", "Notification_Settings_Germany_Pop_Ok_Click", (Map) null);
                        E2();
                    } else if (i10 == 5) {
                        j.c("NotificationSettings", "Notification_Settings_Add_Email_Pop_Ok_Click", (Map) null);
                        E2();
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1788510249")) {
                            iSurgeon3.surgeon$dispatch("-1788510249", new Object[]{this});
                        } else {
                            IAccountService iAccountService = (IAccountService) c.getServiceInstance(IAccountService.class);
                            if (iAccountService != null) {
                                iAccountService.showAddEmailDialog(this, "edm", this.f8152s);
                            }
                        }
                    }
                }
            }
        } else if (id == 2131362504) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "963285538")) {
                iSurgeon4.surgeon$dispatch("963285538", new Object[]{this});
            } else {
                int i11 = this.f8145l;
                if (i11 >= 0) {
                    if (i11 == 0 || i11 == 1) {
                        this.f8151r.b(LanguageUtil.getAppLanguage(getActivity()), Boolean.FALSE);
                        j.c("home", "Home_Email_Confirmation_Pop_No_Click", (Map) null);
                    } else if (i11 == 2 || i11 == 3) {
                        this.f8151r.a(LanguageUtil.getAppLanguage(getActivity()), this.f8150q, Boolean.FALSE);
                        j.c("MyAccount", "Account_Email_Confirmation_Pop_No_Click", (Map) null);
                    }
                    if (ib0.a.c().a("edm_ge_need_email_confirm", false)) {
                        ib0.a.c().A("edm_email_status", "N");
                    }
                }
            }
        } else if (id == 2131364262) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1568516400")) {
                iSurgeon5.surgeon$dispatch("1568516400", new Object[]{this});
            } else {
                E2();
                int i12 = this.f8145l;
                if (i12 == 0 || i12 == 1) {
                    j.c("home", "Home_Email_Confirmation_Pop_Close_Click", (Map) null);
                } else if (i12 == 2 || i12 == 3) {
                    j.c("MyAccount", "Account_Email_Confirmation_Pop_Close_Click", (Map) null);
                } else if (i12 == 4) {
                    j.c("NotificationSettings", "Notification_Settings_Germany_Pop_Close_Click", (Map) null);
                } else if (i12 == 5) {
                    j.c("NotificationSettings", "Notification_Settings_Add_Email_Pop_Close_Click", (Map) null);
                }
            }
        }
        E2();
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804078488")) {
            iSurgeon.surgeon$dispatch("1804078488", new Object[]{this, bundle});
            return;
        }
        super/*tf0.a*/.onCreate(bundle);
        a aVar = new a(this);
        t.a("EdmDialogPresenter");
        this.f8151r = aVar;
        t.a("EdmDialogFragment");
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        View viewInflate2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971967764")) {
            return (View) iSurgeon.surgeon$dispatch("-971967764", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        int i10 = this.f8145l;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "491904569")) {
            viewInflate2 = (View) iSurgeon2.surgeon$dispatch("491904569", new Object[]{this, Integer.valueOf(i10)});
        } else {
            if (i10 == 0 || 1 == i10 || 2 == i10 || 3 == i10) {
                viewInflate = LayoutInflater.from(getActivity()).inflate(2131559101, (ViewGroup) null);
                Button button = (Button) viewInflate.findViewById(2131362504);
                this.f8143j = button;
                button.setOnClickListener(this);
                String str = this.f8149p;
                if (str != null) {
                    this.f8143j.setText(str);
                }
                G2(viewInflate);
                F2(i10);
            } else if (4 == i10 || 5 == i10) {
                viewInflate = LayoutInflater.from(getActivity()).inflate(2131559103, (ViewGroup) null);
                G2(viewInflate);
                F2(i10);
            } else {
                this.f8154u = Boolean.TRUE;
                viewInflate2 = LayoutInflater.from(getActivity()).inflate(2131559102, (ViewGroup) null);
            }
            viewInflate2 = viewInflate;
        }
        this.f8153t = viewInflate2;
        return viewInflate2;
    }
}
