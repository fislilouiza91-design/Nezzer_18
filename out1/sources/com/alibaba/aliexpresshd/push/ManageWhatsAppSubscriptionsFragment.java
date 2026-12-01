package com.alibaba.aliexpresshd.push;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.push.pojo.WhatsAppSettingsResult;
import com.alibaba.aliexpresshd.push.pojo.WhatsAppSubscriptionsInfo;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.felin.core.text.CustomTextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.b0;
import com.aliexpress.sky.user.pojo.CountryItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ManageWhatsAppSubscriptionsFragment extends AEBasicFragment implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> f8651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WhatsAppSettingsResult.PhoneInfo f8652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListView f8653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RelativeLayout f8654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f8655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CustomTextView f8656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CustomTextView f8657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f8658h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8660j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<CountryItem> f8663m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RelativeLayout f8664n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinearLayout f8665o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public RelativeLayout f8666p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ProgressBar f8667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f8668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public NotificationEditTextForPhone f8669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f8670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CountryItem f8671u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Spinner f8672v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public d f8674x;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.aliexpress.service.task.task.async.a f8659i = new com.aliexpress.service.task.task.async.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f8661k = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8662l = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Handler f8673w = new Handler();

    public class a implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.ManageWhatsAppSubscriptionsFragment] */
        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "439238179")) {
                iSurgeon.surgeon$dispatch("439238179", new Object[]{this, loginConfigs});
                return;
            }
            ?? r6 = ManageWhatsAppSubscriptionsFragment.this;
            if (r6.isAdded()) {
                r6.f8663m = b0.e().c();
                ManageWhatsAppSubscriptionsFragment.E2(r6);
                ManageWhatsAppSubscriptionsFragment.F2(r6);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2015170194")) {
                iSurgeon.surgeon$dispatch("2015170194", new Object[]{this});
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f8676a;

        public b(String str) {
            this.f8676a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1382706666")) {
                iSurgeon.surgeon$dispatch("1382706666", new Object[]{this});
                return;
            }
            ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment = ManageWhatsAppSubscriptionsFragment.this;
            manageWhatsAppSubscriptionsFragment.M2();
            manageWhatsAppSubscriptionsFragment.f8669s.onWarning();
            manageWhatsAppSubscriptionsFragment.f8670t.setText(this.f8676a);
            manageWhatsAppSubscriptionsFragment.f8670t.setVisibility(0);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-424747797")) {
                iSurgeon.surgeon$dispatch("-424747797", new Object[]{this});
                return;
            }
            ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment = ManageWhatsAppSubscriptionsFragment.this;
            manageWhatsAppSubscriptionsFragment.N2();
            manageWhatsAppSubscriptionsFragment.f8670t.setVisibility(8);
            manageWhatsAppSubscriptionsFragment.f8669s.onEditing();
        }
    }

    public class d implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f8680a;

            public a(String str) {
                this.f8680a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-623147899")) {
                    iSurgeon.surgeon$dispatch("-623147899", new Object[]{this});
                    return;
                }
                String str = this.f8680a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = str.contains("onWhatsappVerifyPageShow");
                d dVar = d.this;
                if (zContains) {
                    ManageWhatsAppSubscriptionsFragment.this.N2();
                } else if (str.contains("WhatsappVerifyResult") && str.contains("true")) {
                    ManageWhatsAppSubscriptionsFragment.this.f8665o.setVisibility(8);
                    ManageWhatsAppSubscriptionsFragment.this.I2();
                }
            }
        }

        public d() {
        }

        @Override // z0.b
        public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-600882320")) {
                return (z0.c) iSurgeon.surgeon$dispatch("-600882320", new Object[]{this, Integer.valueOf(i10), aVar, objArr});
            }
            if (i10 != 3005 || objArr.length <= 0) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            ManageWhatsAppSubscriptionsFragment.this.f8673w.post(new a((String) obj));
            return null;
        }
    }

    public class e extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f8682a;

        public class a implements View.OnTouchListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                String str;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "337544064")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("337544064", new Object[]{this, view, motionEvent})).booleanValue();
                }
                WhatsAppSettingsResult.PhoneInfo phoneInfo = ManageWhatsAppSubscriptionsFragment.this.f8652b;
                return (phoneInfo == null || (str = phoneInfo.phoneBindStatus) == null || !str.equals("N")) ? false : true;
            }
        }

        public e(FragmentActivity fragmentActivity) {
            if (fragmentActivity != null) {
                this.f8682a = LayoutInflater.from(fragmentActivity);
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1876305498")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1876305498", new Object[]{this})).intValue();
            }
            ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> arrayList = ManageWhatsAppSubscriptionsFragment.this.f8651a;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "303661956")) {
                return iSurgeon.surgeon$dispatch("303661956", new Object[]{this, Integer.valueOf(i10)});
            }
            ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> arrayList = ManageWhatsAppSubscriptionsFragment.this.f8651a;
            if (arrayList != null) {
                return arrayList.get(i10);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-753106659") ? ((Long) iSurgeon.surgeon$dispatch("-753106659", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // android.widget.Adapter
        @SuppressLint({"InflateParams"})
        public final View getView(final int i10, View view, ViewGroup viewGroup) {
            final WhatsAppSettingsResult.SubscribeStatusItem subscribeStatusItem;
            final f fVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "195322131")) {
                return (View) iSurgeon.surgeon$dispatch("195322131", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
            }
            ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> arrayList = ManageWhatsAppSubscriptionsFragment.this.f8651a;
            if (arrayList == null || (subscribeStatusItem = arrayList.get(i10)) == null) {
                return null;
            }
            if (view == null) {
                view = this.f8682a.inflate(2131559724, (ViewGroup) null);
                fVar = new f();
                fVar.f8685a = (CustomTextView) view.findViewById(2131368024);
                fVar.f8686b = (SwitchCompat) view.findViewById(2131366639);
                fVar.f8687c = (CustomTextView) view.findViewById(2131368025);
                view.setTag(fVar);
            } else {
                fVar = (f) view.getTag();
            }
            if (!TextUtils.isEmpty(subscribeStatusItem.title)) {
                fVar.f8685a.setText(subscribeStatusItem.title);
            }
            fVar.f8686b.setChecked("Y".equals(subscribeStatusItem.subscribeStatus));
            if ("Y".equals(subscribeStatusItem.subscribeStatus)) {
                aj1.j.i("AENotificationSetttingWhatsapp", subscribeStatusItem.title + "OnShow", (Map) null);
            } else {
                aj1.j.i("AENotificationSetttingWhatsapp", subscribeStatusItem.title + "OffShow", (Map) null);
            }
            if (!TextUtils.isEmpty(subscribeStatusItem.subTitle)) {
                fVar.f8687c.setText(subscribeStatusItem.subTitle);
            }
            fVar.f8686b.setOnTouchListener(new a());
            fVar.f8686b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.alibaba.aliexpresshd.push.h
                /* JADX WARN: Type inference failed for: r2v0, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.ManageWhatsAppSubscriptionsFragment] */
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    int i11 = i10;
                    ManageWhatsAppSubscriptionsFragment.e eVar = this.f8772a;
                    ?? r6 = ManageWhatsAppSubscriptionsFragment.this;
                    if (compoundButton.isPressed()) {
                        try {
                            r6.f8660j = i11;
                            WhatsAppSettingsResult.SubscribeStatusItem subscribeStatusItem2 = subscribeStatusItem;
                            if (z10) {
                                aj1.j.c("AENotificationSetttingWhatsapp", subscribeStatusItem2.title + "OffClick", (Map) null);
                                r6.J2(subscribeStatusItem2.subCode, "Y");
                                return;
                            }
                            aj1.j.c("AENotificationSetttingWhatsapp", subscribeStatusItem2.title + "OnClick", (Map) null);
                            boolean zEquals = "Y".equals(subscribeStatusItem2.needPop);
                            ManageWhatsAppSubscriptionsFragment.f fVar2 = fVar;
                            if (zEquals) {
                                zg.d.f17469a.a(new i(eVar, fVar2, subscribeStatusItem2)).show(r6.getParentFragmentManager(), "WhatsappChangeConfirmDialog");
                            } else {
                                fVar2.f8686b.setChecked(false);
                                r6.J2(subscribeStatusItem2.subCode, "N");
                            }
                        } catch (Exception e10) {
                            eu0.i.a("ManageWhatsAppSubscriptionsAdapter_getView", e10);
                            com.aliexpress.service.utils.l.d("ManageWhatsAppSubscriptionsFragment", e10, new Object[0]);
                        }
                    }
                }
            });
            return view;
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CustomTextView f8685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SwitchCompat f8686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CustomTextView f8687c;
    }

    public static void E2(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857256927")) {
            iSurgeon.surgeon$dispatch("-1857256927", new Object[]{manageWhatsAppSubscriptionsFragment});
            return;
        }
        List<CountryItem> list = manageWhatsAppSubscriptionsFragment.f8663m;
        if (list == null || list.size() == 0) {
            return;
        }
        manageWhatsAppSubscriptionsFragment.f8672v.setAdapter((SpinnerAdapter) new b71.a(manageWhatsAppSubscriptionsFragment.getContext(), 2131560805, manageWhatsAppSubscriptionsFragment.f8663m));
        manageWhatsAppSubscriptionsFragment.f8672v.setOnItemSelectedListener(manageWhatsAppSubscriptionsFragment);
    }

    public static void F2(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986178781")) {
            iSurgeon.surgeon$dispatch("-1986178781", new Object[]{manageWhatsAppSubscriptionsFragment});
            return;
        }
        List<CountryItem> list = manageWhatsAppSubscriptionsFragment.f8663m;
        if (list == null || list.size() == 0) {
            return;
        }
        int iD = b0.e().d(tg0.e.q().g());
        if (iD < 0) {
            manageWhatsAppSubscriptionsFragment.f8662l = b0.e().d("US");
        } else {
            manageWhatsAppSubscriptionsFragment.f8662l = iD;
        }
        if (manageWhatsAppSubscriptionsFragment.f8662l < 0) {
            manageWhatsAppSubscriptionsFragment.f8662l = 0;
        }
        if (manageWhatsAppSubscriptionsFragment.f8662l < manageWhatsAppSubscriptionsFragment.f8663m.size()) {
            manageWhatsAppSubscriptionsFragment.f8671u = manageWhatsAppSubscriptionsFragment.f8663m.get(manageWhatsAppSubscriptionsFragment.f8662l);
        }
        manageWhatsAppSubscriptionsFragment.f8672v.setSelection(manageWhatsAppSubscriptionsFragment.f8662l);
    }

    public static void G2(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "869727276")) {
            iSurgeon.surgeon$dispatch("869727276", new Object[]{manageWhatsAppSubscriptionsFragment});
        } else {
            d61.e.b().b(new com.alibaba.aliexpresshd.push.f(manageWhatsAppSubscriptionsFragment));
        }
    }

    public static void H2(ManageWhatsAppSubscriptionsFragment manageWhatsAppSubscriptionsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1204162669")) {
            iSurgeon.surgeon$dispatch("-1204162669", new Object[]{manageWhatsAppSubscriptionsFragment});
        } else {
            d61.e.b().b(new g(manageWhatsAppSubscriptionsFragment));
        }
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "625159752")) {
            iSurgeon.surgeon$dispatch("625159752", new Object[]{this});
            return;
        }
        if (getContext() == null || ((Activity) getContext()).isFinishing()) {
            return;
        }
        sg.d dVar = new sg.d();
        dVar.setAppName();
        dVar.b(LanguageUtil.getAppLanguage(getActivity()));
        try {
            dVar.setMemberSeq(String.valueOf(j61.a.b().c().memberSeq));
            j.a().e(this.f8659i, dVar, this);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d("ManageWhatsAppSubscriptionsFragment", e10, new Object[0]);
            eu0.i.a("asyncGetWhatsAppReceiveSettings", e10);
        }
    }

    public final void J2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212978211")) {
            iSurgeon.surgeon$dispatch("212978211", new Object[]{this, str, str2});
            return;
        }
        try {
            this.f8654d.setVisibility(0);
            sg.g gVar = new sg.g();
            gVar.b(LanguageUtil.getAppLanguage(getActivity()));
            gVar.setSubCode(str);
            gVar.setNewStatus(str2);
            try {
                gVar.setMemberSeq(String.valueOf(j61.a.b().c().memberSeq));
                j.a().f(this.f8659i, gVar, this);
            } catch (Exception e10) {
                eu0.i.a("ManageWhatsAppSubscriptionsFragment_asyncUpdateWhatsAppSetting", e10);
                com.aliexpress.service.utils.l.d("ManageWhatsAppSubscriptionsFragment", e10, new Object[0]);
            }
        } catch (Exception e11) {
            eu0.i.a("ManageWhatsAppSubscriptionsFragment_asyncUpdateWhatsAppSetting", e11);
            e11.printStackTrace();
        }
    }

    public final void K2(BusinessResult businessResult) {
        WhatsAppSettingsResult whatsAppSettingsResult;
        WhatsAppSettingsResult.SettingResult settingResult;
        boolean z10;
        String str;
        boolean z11 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1982961059")) {
            iSurgeon.surgeon$dispatch("1982961059", new Object[]{this, businessResult});
            return;
        }
        if (businessResult.mResultCode != 0 || (whatsAppSettingsResult = (WhatsAppSettingsResult) businessResult.getData()) == null || (settingResult = whatsAppSettingsResult.data) == null) {
            return;
        }
        this.f8651a = settingResult.subscribeStatusList;
        this.f8652b = settingResult.headInfo;
        this.f8658h.notifyDataSetChanged();
        WhatsAppSettingsResult.PhoneInfo phoneInfo = this.f8652b;
        if (phoneInfo == null || TextUtils.isEmpty(phoneInfo.phoneNoText) || this.f8656f.getText().toString().equals(this.f8652b.phoneNoText)) {
            z10 = false;
        } else {
            this.f8656f.setText(this.f8652b.phoneNoText);
            z10 = true;
        }
        WhatsAppSettingsResult.PhoneInfo phoneInfo2 = this.f8652b;
        if (phoneInfo2 == null || TextUtils.isEmpty(phoneInfo2.phoneNo) || this.f8657g.getText().toString().equals(this.f8652b.phoneNo)) {
            z11 = z10;
        } else {
            this.f8657g.setText(this.f8652b.phoneNo);
        }
        if (z11) {
            this.f8655e.requestLayout();
        }
        WhatsAppSettingsResult.PhoneInfo phoneInfo3 = this.f8652b;
        if (phoneInfo3 == null || (str = phoneInfo3.phoneBindStatus) == null) {
            return;
        }
        if ("Y".equals(str)) {
            this.f8655e.setVisibility(0);
            this.f8665o.setVisibility(8);
        } else if (!"N".equals(this.f8652b.phoneBindStatus)) {
            this.f8655e.setVisibility(8);
            this.f8665o.setVisibility(8);
        } else {
            aj1.j.i("AENotificationSetttingWhatsapp", "whatsappBindPhoneShow", (Map) null);
            this.f8655e.setVisibility(8);
            this.f8665o.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.ManageWhatsAppSubscriptionsFragment, com.aliexpress.framework.base.AEBasicFragment] */
    public final void L2(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1848759459")) {
            iSurgeon.surgeon$dispatch("1848759459", new Object[]{this, businessResult});
            return;
        }
        this.f8654d.setVisibility(8);
        try {
            if (businessResult.mResultCode != 0) {
                Toast.makeText(getContext(), getString(2131886349), 0).show();
                FragmentActivity activity = getActivity();
                Objects.requireNonNull(activity);
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
                ArrayList<WhatsAppSettingsResult.SubscribeStatusItem> arrayList = this.f8651a;
                ?? manageWhatsAppSubscriptionsFragment = new ManageWhatsAppSubscriptionsFragment();
                manageWhatsAppSubscriptionsFragment.f8659i = new com.aliexpress.service.task.task.async.a();
                manageWhatsAppSubscriptionsFragment.f8661k = CodeInputView.EMPTY_TEXT;
                manageWhatsAppSubscriptionsFragment.f8662l = 0;
                manageWhatsAppSubscriptionsFragment.f8673w = new Handler();
                manageWhatsAppSubscriptionsFragment.f8651a = arrayList;
                bVar.j(2131362937, manageWhatsAppSubscriptionsFragment, "ManageWhatsAppSubscriptionsFragment");
                bVar.o(true);
                return;
            }
            WhatsAppSubscriptionsInfo whatsAppSubscriptionsInfo = (WhatsAppSubscriptionsInfo) businessResult.getData();
            if (whatsAppSubscriptionsInfo != null) {
                String str = whatsAppSubscriptionsInfo.data;
                if (SplashScreen.track.spmD.equals(str)) {
                    if (TextUtils.isEmpty(whatsAppSubscriptionsInfo.errMsg)) {
                        Toast.makeText(getContext(), getString(2131886349), 0).show();
                    } else {
                        Toast.makeText(getContext(), whatsAppSubscriptionsInfo.errMsg, 0).show();
                    }
                    f fVar = (f) this.f8653c.getChildAt(this.f8660j).getTag();
                    if ("Y".equals(this.f8651a.get(this.f8660j).subscribeStatus)) {
                        fVar.f8686b.setChecked(true);
                        return;
                    } else {
                        if ("N".equals(this.f8651a.get(this.f8660j).subscribeStatus)) {
                            fVar.f8686b.setChecked(false);
                            return;
                        }
                        return;
                    }
                }
                if (!"1".equals(str) || this.f8651a.get(this.f8660j) == null) {
                    return;
                }
                if ("Y".equals(this.f8651a.get(this.f8660j).subscribeStatus)) {
                    WhatsAppSettingsResult.SubscribeStatusItem subscribeStatusItem = this.f8651a.get(this.f8660j);
                    subscribeStatusItem.subscribeStatus = "N";
                    this.f8651a.set(this.f8660j, subscribeStatusItem);
                } else if ("N".equals(this.f8651a.get(this.f8660j).subscribeStatus)) {
                    WhatsAppSettingsResult.SubscribeStatusItem subscribeStatusItem2 = this.f8651a.get(this.f8660j);
                    subscribeStatusItem2.subscribeStatus = "Y";
                    this.f8651a.set(this.f8660j, subscribeStatusItem2);
                }
            }
        } catch (Exception e10) {
            eu0.i.a("ManageWhatsAppSubscriptionsFragment_handleUpdateWhatsAppSettingResult", e10);
            com.aliexpress.service.utils.l.d("ManageWhatsAppSubscriptionsFragment", e10, new Object[0]);
        }
    }

    public final void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514052163")) {
            iSurgeon.surgeon$dispatch("-514052163", new Object[]{this});
            return;
        }
        this.f8666p.setEnabled(false);
        this.f8667q.setVisibility(8);
        this.f8666p.setBackgroundResource(2131233527);
        this.f8668r.setVisibility(0);
    }

    public final void N2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-873161502")) {
            iSurgeon.surgeon$dispatch("-873161502", new Object[]{this});
            return;
        }
        this.f8666p.setEnabled(true);
        this.f8667q.setVisibility(8);
        this.f8666p.setBackgroundResource(2131233526);
        this.f8668r.setVisibility(0);
    }

    public final void O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1513021673")) {
            iSurgeon.surgeon$dispatch("1513021673", new Object[]{this});
            return;
        }
        this.f8666p.setEnabled(false);
        this.f8667q.setVisibility(0);
        this.f8666p.setBackgroundResource(2131233526);
        this.f8668r.setVisibility(8);
    }

    public final void P2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830910330")) {
            iSurgeon.surgeon$dispatch("-1830910330", new Object[]{this, str});
        } else {
            this.f8673w.post(new b(str));
        }
    }

    public final void Q2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1095918549")) {
            iSurgeon.surgeon$dispatch("1095918549", new Object[]{this});
        } else {
            this.f8673w.post(new c());
        }
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1911624811") ? (String) iSurgeon.surgeon$dispatch("-1911624811", new Object[]{this}) : "whatsappNotificationSetting";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "293678481")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("293678481", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823049228")) {
            iSurgeon.surgeon$dispatch("823049228", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        getSupportActionBar().setLogo((Drawable) null);
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        String str = this.f8661k;
        if (TextUtils.isEmpty(str)) {
            getSupportActionBar().setTitle(2131886246);
        } else {
            getSupportActionBar().setTitle(str);
        }
        e eVar = new e(getActivity());
        this.f8658h = eVar;
        this.f8653c.setAdapter((ListAdapter) eVar);
        this.f8654d.setOnClickListener(new com.alibaba.aliexpresshd.push.b());
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923383023")) {
            iSurgeon.surgeon$dispatch("1923383023", new Object[]{this, businessResult});
            return;
        }
        if (businessResult == null) {
            return;
        }
        try {
            int i10 = businessResult.id;
            if (i10 == 3209) {
                K2(businessResult);
            } else {
                if (i10 != 3210) {
                    return;
                }
                L2(businessResult);
            }
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d("ManageWhatsAppSubscriptionsFragment", e10, new Object[0]);
            eu0.i.a("onBusinessResultImpl", e10);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592002553")) {
            iSurgeon.surgeon$dispatch("-1592002553", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        setHasOptionsMenu(true);
        I2();
        SkyConfigManager.l().r(true, new a());
    }

    public final void onCreateOptionsMenu(Menu menu, @NonNull MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "823444437")) {
            iSurgeon.surgeon$dispatch("823444437", new Object[]{this, menu, menuInflater});
        } else {
            menu.clear();
        }
    }

    @SuppressLint({"InflateParams"})
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1445164317")) {
            return (View) iSurgeon.surgeon$dispatch("1445164317", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559143, (ViewGroup) null);
        this.f8653c = (ListView) viewInflate.findViewById(2131364945);
        this.f8654d = (RelativeLayout) viewInflate.findViewById(2131365346);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364779);
        this.f8655e = linearLayout;
        this.f8656f = (CustomTextView) linearLayout.findViewById(2131368062);
        this.f8672v = (Spinner) viewInflate.findViewById(2131365397);
        this.f8664n = (RelativeLayout) viewInflate.findViewById(2131368549);
        this.f8669s = (NotificationEditTextForPhone) viewInflate.findViewById(2131361902);
        this.f8666p = (RelativeLayout) viewInflate.findViewById(2131365209);
        this.f8667q = (ProgressBar) viewInflate.findViewById(2131365366);
        this.f8670t = (TextView) viewInflate.findViewById(2131365401);
        this.f8668r = (TextView) viewInflate.findViewById(2131365208);
        this.f8665o = (LinearLayout) viewInflate.findViewById(2131364759);
        this.f8657g = (CustomTextView) this.f8655e.findViewById(2131367648);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "391631891")) {
            iSurgeon2.surgeon$dispatch("391631891", new Object[]{this});
        } else {
            this.f8664n.setOnClickListener(new com.alibaba.aliexpresshd.push.c(this));
            this.f8669s.setInputListener(new com.alibaba.aliexpresshd.push.d(this));
            this.f8666p.setOnClickListener(new com.alibaba.aliexpresshd.push.e(this));
        }
        this.f8674x = new d();
        z0.d.c().a(this.f8674x);
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469334750")) {
            iSurgeon.surgeon$dispatch("-1469334750", new Object[]{this});
        } else {
            super.onDestroyView();
            z0.d.c().f(this.f8674x);
        }
    }

    public final void onHiddenChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050431325")) {
            iSurgeon.surgeon$dispatch("2050431325", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        super/*tf0.b*/.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        getSupportToolbar().setLogo((Drawable) null);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowHomeEnabled(false);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            supportActionBar.setTitle(2131886246);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298064690")) {
            iSurgeon.surgeon$dispatch("1298064690", new Object[]{this, adapterView, view, Integer.valueOf(i10), Long.valueOf(j10)});
            return;
        }
        List<CountryItem> list = this.f8663m;
        if (list == null || list.size() == 0 || i10 < 0 || i10 >= this.f8663m.size()) {
            return;
        }
        this.f8671u = this.f8663m.get(i10);
        this.f8662l = i10;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319049727")) {
            iSurgeon.surgeon$dispatch("319049727", new Object[]{this, adapterView});
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "607978228")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("607978228", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        activity.onBackPressed();
        return true;
    }
}
