package com.aliexpress.sky.user.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.util.k;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.sky.user.util.d0;
import com.aliexpress.sky.user.util.h;
import com.aliexpress.sky.user.widgets.PasswordEditText;
import com.aliexpress.sky.user.widgets.SkyFakeActionBar;
import com.aliexpress.sky.user.widgets.verifyPhoneNumWidget.MobileNumberVerificationCodeView;
import com.huawei.hms.common.internal.RequestManager;
import com.lazada.msg.ui.data.model.CardType;
import com.taobao.android.abilitykit.AKAbilityErrorCode;
import dm.j;
import s61.l;
import s61.m;
import s61.n;
import s61.o;
import s61.p;
import s61.q;
import s61.r;
import s61.s;
import s61.t;
import s61.u;
import s61.v;
import s61.w;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkySnsEmailExistLoginFragmentV2 extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Handler L = new Handler(Looper.getMainLooper());
    public String A;
    public String B;
    public String C;
    public String D;
    public int E = 0;
    public boolean F = false;
    public boolean G = false;
    public LoginInfo H;
    public String I;
    public r61.a J;
    public c K;
    public SkyFakeActionBar h;
    public LinearLayout i;
    public TextView j;
    public PasswordEditText k;
    public TextView l;
    public MobileNumberVerificationCodeView m;
    public TextView n;
    public TextView o;
    public TextView p;
    public RelativeLayout q;
    public ProgressBar r;
    public n s;
    public LinearLayout t;
    public TextView u;
    public RelativeLayout v;
    public TextView w;
    public o x;
    public String y;
    public String z;

    public class a implements d61.f.a<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String a;

        /* JADX INFO: renamed from: com.aliexpress.sky.user.ui.fragments.SkySnsEmailExistLoginFragmentV2$a$a, reason: collision with other inner class name */
        public class C0005a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public C0005a() {
            }

            public final void a(int i, @Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-291096575")) {
                    iSurgeon.surgeon$dispatch("-291096575", new Object[]{this, Integer.valueOf(i), str, null});
                } else {
                    SkySnsEmailExistLoginFragmentV2.L.post(new f(i, this, str));
                }
            }

            public final void b() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1871767977")) {
                    iSurgeon.surgeon$dispatch("1871767977", new Object[]{this, null});
                } else {
                    SkySnsEmailExistLoginFragmentV2.L.post(new e(this));
                }
            }
        }

        public a(String str) {
            this.a = str;
        }

        public final Object run(d61.f.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1301013229")) {
                return iSurgeon.surgeon$dispatch("-1301013229", new Object[]{this, bVar});
            }
            pl.a aVarH = pl.a.h();
            SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2 = SkySnsEmailExistLoginFragmentV2.this;
            aVarH.A(skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.z, skySnsEmailExistLoginFragmentV2.C, skySnsEmailExistLoginFragmentV2.A, new C0005a());
            return null;
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1484864829")) {
                iSurgeon.surgeon$dispatch("-1484864829", new Object[]{this, view});
            } else {
                SkySnsEmailExistLoginFragmentV2.O2(SkySnsEmailExistLoginFragmentV2.this, null);
            }
        }
    }

    public interface c extends u61.a {
        void onSnsEmailExistLoginFragmentAliLoginSuccess(LoginInfo loginInfo);
    }

    public static void O2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77177415")) {
            iSurgeon.surgeon$dispatch("-77177415", new Object[]{skySnsEmailExistLoginFragmentV2, editText});
            return;
        }
        if (skySnsEmailExistLoginFragmentV2.E == 0) {
            skySnsEmailExistLoginFragmentV2.k.clearFocus();
            return;
        }
        if (editText == null) {
            try {
                editText = skySnsEmailExistLoginFragmentV2.m.getEditText();
            } catch (Exception e) {
                k.c("SkySnsEmailExistLoginFragmentV2", e.getMessage(), new Object[0]);
                j.a("SkySnsEmailExistLoginFragmentV2_hideSoftInputKeyBoard", e);
                return;
            }
        }
        d0.b(editText, "SkySnsEmailExistLoginFragmentV2");
    }

    public static void P2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "437178852")) {
            iSurgeon.surgeon$dispatch("437178852", new Object[]{skySnsEmailExistLoginFragmentV2});
            return;
        }
        FragmentActivity activity = skySnsEmailExistLoginFragmentV2.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static void Q2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1057385452")) {
            iSurgeon.surgeon$dispatch("1057385452", new Object[]{skySnsEmailExistLoginFragmentV2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "783258097")) {
            iSurgeon2.surgeon$dispatch("783258097", new Object[]{skySnsEmailExistLoginFragmentV2});
        } else {
            bm.b bVar = new bm.b();
            bVar.b(skySnsEmailExistLoginFragmentV2.y);
            bVar.asyncRequest(new m(skySnsEmailExistLoginFragmentV2));
        }
        skySnsEmailExistLoginFragmentV2.s.start();
        skySnsEmailExistLoginFragmentV2.m.clearInputContent();
        skySnsEmailExistLoginFragmentV2.a3();
        skySnsEmailExistLoginFragmentV2.o.setClickable(false);
        EditText editText = skySnsEmailExistLoginFragmentV2.m.getEditText();
        editText.setFocusable(true);
        editText.requestFocus();
    }

    public static void R2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256444821")) {
            iSurgeon.surgeon$dispatch("-1256444821", new Object[]{skySnsEmailExistLoginFragmentV2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        skySnsEmailExistLoginFragmentV2.k.setVisibility(i);
        if (i == 0 && skySnsEmailExistLoginFragmentV2.F) {
            skySnsEmailExistLoginFragmentV2.l.setVisibility(0);
        } else {
            skySnsEmailExistLoginFragmentV2.l.setVisibility(8);
        }
        skySnsEmailExistLoginFragmentV2.m.setVisibility(i2);
        skySnsEmailExistLoginFragmentV2.m.clearInputContent();
        if (i2 == 0 && skySnsEmailExistLoginFragmentV2.G) {
            skySnsEmailExistLoginFragmentV2.n.setVisibility(0);
        } else {
            skySnsEmailExistLoginFragmentV2.n.setVisibility(8);
        }
        skySnsEmailExistLoginFragmentV2.o.setVisibility(i2);
        skySnsEmailExistLoginFragmentV2.p.setText(skySnsEmailExistLoginFragmentV2.getString(i3));
    }

    public static void S2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1406060096")) {
            iSurgeon.surgeon$dispatch("1406060096", new Object[]{skySnsEmailExistLoginFragmentV2});
            return;
        }
        String str = skySnsEmailExistLoginFragmentV2.y;
        String text = skySnsEmailExistLoginFragmentV2.k.getText();
        skySnsEmailExistLoginFragmentV2.k.clearFocus();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-464561854")) {
            iSurgeon2.surgeon$dispatch("-464561854", new Object[]{skySnsEmailExistLoginFragmentV2});
        } else {
            skySnsEmailExistLoginFragmentV2.q.setEnabled(false);
            skySnsEmailExistLoginFragmentV2.r.setVisibility(0);
        }
        pl.a.h().p(str, text, (String) null, (String) null, skySnsEmailExistLoginFragmentV2.I, new l(skySnsEmailExistLoginFragmentV2));
    }

    public static void T2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316092956")) {
            iSurgeon.surgeon$dispatch("316092956", new Object[]{skySnsEmailExistLoginFragmentV2, Integer.valueOf(i), str});
            return;
        }
        if (i == 100004) {
            skySnsEmailExistLoginFragmentV2.G = true;
            skySnsEmailExistLoginFragmentV2.n.setVisibility(0);
            skySnsEmailExistLoginFragmentV2.n.setText(str);
        } else {
            skySnsEmailExistLoginFragmentV2.G = false;
            skySnsEmailExistLoginFragmentV2.n.setVisibility(8);
            ToastUtil.b(skySnsEmailExistLoginFragmentV2.getContext(), 1, str);
        }
    }

    public static void U2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084437330")) {
            iSurgeon.surgeon$dispatch("-1084437330", new Object[]{skySnsEmailExistLoginFragmentV2});
        } else {
            k61.o.c().a(skySnsEmailExistLoginFragmentV2.y, skySnsEmailExistLoginFragmentV2.D, skySnsEmailExistLoginFragmentV2.I, skySnsEmailExistLoginFragmentV2.m.getInputContent(), skySnsEmailExistLoginFragmentV2.B, skySnsEmailExistLoginFragmentV2.z, skySnsEmailExistLoginFragmentV2.C, new w(skySnsEmailExistLoginFragmentV2));
        }
    }

    public static void V2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        skySnsEmailExistLoginFragmentV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790739189")) {
            iSurgeon.surgeon$dispatch("790739189", new Object[]{skySnsEmailExistLoginFragmentV2});
        } else {
            skySnsEmailExistLoginFragmentV2.q.setEnabled(true);
            skySnsEmailExistLoginFragmentV2.r.setVisibility(8);
        }
    }

    public static void W2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2, int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2015002800")) {
            iSurgeon.surgeon$dispatch("-2015002800", new Object[]{skySnsEmailExistLoginFragmentV2, Integer.valueOf(i), str});
            return;
        }
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", "handlePasswordLoginError  begin", new Object[0]);
        skySnsEmailExistLoginFragmentV2.F = false;
        switch (i) {
            case AKAbilityErrorCode.ABILITY_ERROR_INPUT_ERROR /* 10002 */:
                skySnsEmailExistLoginFragmentV2.F2(2131890963, 1);
                break;
            case CardType.SINGLE_GOOD /* 10003 */:
                skySnsEmailExistLoginFragmentV2.F = true;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon2, "961136503")) {
                    skySnsEmailExistLoginFragmentV2.l.setVisibility(0);
                    skySnsEmailExistLoginFragmentV2.l.setText(2131890968);
                } else {
                    iSurgeon2.surgeon$dispatch("961136503", new Object[]{skySnsEmailExistLoginFragmentV2});
                }
                break;
            case 10004:
            case AKAbilityErrorCode.ABILITY_ERROR_CODE_TOAST_ERROR /* 10005 */:
            default:
                skySnsEmailExistLoginFragmentV2.F2(2131890993, 1);
                break;
            case 10006:
                skySnsEmailExistLoginFragmentV2.F2(2131890992, 1);
                break;
            case 10007:
            case 10008:
            case 10013:
                h.f(skySnsEmailExistLoginFragmentV2.getActivity(), str);
                break;
            case 10009:
                skySnsEmailExistLoginFragmentV2.F2(2131891106, 1);
                break;
            case 10010:
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (!InstrumentAPI.support(iSurgeon3, "-1480957719")) {
                    skySnsEmailExistLoginFragmentV2.F2(2131890963, 1);
                    skySnsEmailExistLoginFragmentV2.k.setText(null);
                    skySnsEmailExistLoginFragmentV2.k.requestFocus();
                } else {
                    iSurgeon3.surgeon$dispatch("-1480957719", new Object[]{skySnsEmailExistLoginFragmentV2});
                }
                break;
            case 10011:
                skySnsEmailExistLoginFragmentV2.K2(2131890971, 2131890972, new com.aliexpress.sky.user.ui.fragments.c());
                break;
            case RequestManager.NOTIFY_CONNECT_FAILED /* 10012 */:
                skySnsEmailExistLoginFragmentV2.K2(2131890969, 2131890970, new d(skySnsEmailExistLoginFragmentV2, str));
                break;
        }
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", "handleLoginError  end", new Object[0]);
    }

    public static void X2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        skySnsEmailExistLoginFragmentV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1467362346")) {
            iSurgeon.surgeon$dispatch("1467362346", new Object[]{skySnsEmailExistLoginFragmentV2});
            return;
        }
        if (skySnsEmailExistLoginFragmentV2.isAdded() && skySnsEmailExistLoginFragmentV2.isAlive()) {
            skySnsEmailExistLoginFragmentV2.i.setVisibility(8);
            skySnsEmailExistLoginFragmentV2.t.setVisibility(0);
            skySnsEmailExistLoginFragmentV2.u.setText(com.aidc.immortal.a.a.getString(2131891150).replace("{sns}", d0.f(skySnsEmailExistLoginFragmentV2.B)));
            skySnsEmailExistLoginFragmentV2.x.start();
        }
    }

    public static void Y2(SkySnsEmailExistLoginFragmentV2 skySnsEmailExistLoginFragmentV2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367483856")) {
            iSurgeon.surgeon$dispatch("-1367483856", new Object[]{skySnsEmailExistLoginFragmentV2});
        } else {
            skySnsEmailExistLoginFragmentV2.q.setAlpha(1.0f);
            skySnsEmailExistLoginFragmentV2.q.setEnabled(true);
        }
    }

    public final void Z2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304864832")) {
            iSurgeon.surgeon$dispatch("-1304864832", new Object[]{this, str});
        } else {
            d61.e.b().b(new a(str));
        }
    }

    public final void a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994131904")) {
            iSurgeon.surgeon$dispatch("-1994131904", new Object[]{this});
        } else {
            this.q.setAlpha(0.4f);
            this.q.setEnabled(false);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1855543014") ? (String) iSurgeon.surgeon$dispatch("-1855543014", new Object[]{this}) : "AEMemberNewBindVC";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1759783294") ? (String) iSurgeon.surgeon$dispatch("1759783294", new Object[]{this}) : "newbindvc";
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1106861434")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1106861434", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onAttach(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181921645")) {
            iSurgeon.surgeon$dispatch("181921645", new Object[]{this, context});
            return;
        }
        super.onAttach(context);
        if (context instanceof c) {
            this.K = (c) context;
        }
        String strC = ne.a.c(context);
        this.I = strC;
        r61.a aVar = new r61.a();
        if (strC != null) {
            aVar.a = strC;
        } else {
            aVar.a = "";
        }
        this.J = aVar;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "463036336")) {
            iSurgeon.surgeon$dispatch("463036336", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.B = arguments.getString("snsType");
            this.y = arguments.getString("snsEmail");
            this.z = arguments.getString("snsToken");
            this.A = arguments.getString("snsUserId");
            this.C = arguments.getString("snsTokenSecret");
        }
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " onCreate", new Object[0]);
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " mArgsSnsType: " + this.B, new Object[0]);
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " mArgsEmail: " + this.y, new Object[0]);
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " mArgsSnsToken: " + this.z, new Object[0]);
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " mArgsUserId: " + this.A, new Object[0]);
        com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", this + " mArgsSnsTokenSecret: " + this.C, new Object[0]);
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Spanned spannedFromHtml;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1206607404")) {
            return (View) iSurgeon.surgeon$dispatch("-1206607404", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131560785, viewGroup, false);
        SkyFakeActionBar skyFakeActionBar = (SkyFakeActionBar) viewInflate.findViewById(2131363351);
        this.h = skyFakeActionBar;
        skyFakeActionBar.setVisibility(0);
        this.h.setIcon(2131234236);
        this.h.setTitle(2131891103);
        this.i = (LinearLayout) viewInflate.findViewById(2131364546);
        this.j = (TextView) viewInflate.findViewById(2131367953);
        this.k = (PasswordEditText) viewInflate.findViewById(2131366463);
        this.l = (TextView) viewInflate.findViewById(2131367688);
        this.m = (MobileNumberVerificationCodeView) viewInflate.findViewById(2131368268);
        this.n = (TextView) viewInflate.findViewById(2131367185);
        this.o = (TextView) viewInflate.findViewById(2131362394);
        this.p = (TextView) viewInflate.findViewById(2131362467);
        this.q = (RelativeLayout) viewInflate.findViewById(2131365946);
        this.r = (ProgressBar) viewInflate.findViewById(2131365367);
        this.t = (LinearLayout) viewInflate.findViewById(2131364547);
        this.u = (TextView) viewInflate.findViewById(2131367955);
        this.v = (RelativeLayout) viewInflate.findViewById(2131365947);
        this.w = (TextView) viewInflate.findViewById(2131368269);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-585626100")) {
            iSurgeon2.surgeon$dispatch("-585626100", new Object[]{this});
        } else {
            a3();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1697434543")) {
                iSurgeon3.surgeon$dispatch("1697434543", new Object[]{this, 60000L});
            } else {
                this.s = new n(this);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "555693818")) {
                iSurgeon4.surgeon$dispatch("555693818", new Object[]{this, 5000L});
            } else {
                this.x = new o(this);
            }
            this.i.setVisibility(0);
            this.t.setVisibility(8);
            this.k.setWarningBorder(false);
            TextView textView = this.j;
            String string = getResources().getString(2131891149);
            String str = this.y;
            String str2 = this.B;
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "395355671")) {
                spannedFromHtml = (Spanned) iSurgeon5.surgeon$dispatch("395355671", new Object[]{this, string, str, str2});
            } else if (string == null || str == null || str2 == null) {
                spannedFromHtml = null;
            } else {
                spannedFromHtml = Html.fromHtml(string.replace("{email}", "<b>" + str + "</b>").replace("{sns}", "<b>" + str2 + "</b>"));
            }
            textView.setText(spannedFromHtml);
            this.h.setUpClickListener(new p(this));
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "93556331")) {
                iSurgeon6.surgeon$dispatch("93556331", new Object[]{this});
            } else {
                this.k.setInputListener(new r(this));
                this.m.setInputCompleteListener(new s(this));
                this.o.setOnClickListener(new t(this));
                this.p.setOnClickListener(new u(this));
                this.q.setOnClickListener(new v(this));
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "-1414077916")) {
                iSurgeon7.surgeon$dispatch("-1414077916", new Object[]{this});
            } else {
                this.v.setOnClickListener(new q(this));
            }
        }
        viewInflate.setOnClickListener(new b());
        this.J.j(getPage(), this.B, this, getSPM_B());
        return viewInflate;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1203444496")) {
            iSurgeon.surgeon$dispatch("-1203444496", new Object[]{this});
            return;
        }
        super.onDestroy();
        this.F = false;
        this.G = false;
    }

    public final void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2036366494")) {
            iSurgeon.surgeon$dispatch("2036366494", new Object[]{this});
            return;
        }
        super.onStop();
        this.s.cancel();
        this.x.cancel();
        LoginInfo loginInfo = this.H;
        if (loginInfo == null) {
            rl.a.a().b();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2066996983")) {
            iSurgeon2.surgeon$dispatch("-2066996983", new Object[]{this, loginInfo});
        } else {
            com.aliexpress.service.utils.l.e("SkySnsEmailExistLoginFragmentV2", "onAliLoginSuccess loginInfo: " + loginInfo.toString(), new Object[0]);
            c cVar = this.K;
            if (cVar != null) {
                cVar.onSnsEmailExistLoginFragmentAliLoginSuccess(loginInfo);
            }
        }
        this.H = null;
    }
}
