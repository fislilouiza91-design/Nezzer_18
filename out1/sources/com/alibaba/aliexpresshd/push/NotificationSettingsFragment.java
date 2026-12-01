package com.alibaba.aliexpresshd.push;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingsResult;
import com.alibaba.aliexpresshd.push.ui.NotificationEditTextForPhone;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.b0;
import com.aliexpress.sky.user.pojo.CountryItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class NotificationSettingsFragment extends AEBasicFragment implements AdapterView.OnItemSelectedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<CountryItem> f8708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListView f8709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinearLayout f8710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f8711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f8712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ProgressBar f8713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f8714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NotificationEditTextForPhone f8715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f8716j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<NotificationSettingsResult.ChannelItem> f8717k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CountryItem f8718l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public NotificationSettingsResult.HeadInfo f8719m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f8720n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Spinner f8721o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public e f8723q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8707a = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f8722p = new Handler();

    public class a implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [androidx.fragment.app.Fragment, com.alibaba.aliexpresshd.push.NotificationSettingsFragment] */
        public final void a(LoginConfigs loginConfigs) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-827356968")) {
                iSurgeon.surgeon$dispatch("-827356968", new Object[]{this, loginConfigs});
                return;
            }
            ?? r6 = NotificationSettingsFragment.this;
            if (r6.isAdded()) {
                r6.f8708b = b0.e().c();
                NotificationSettingsFragment.F2(r6);
                NotificationSettingsFragment.G2(r6);
            }
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "600078151")) {
                iSurgeon.surgeon$dispatch("600078151", new Object[]{this});
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f8725a;

        public b(String str) {
            this.f8725a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1255344607")) {
                iSurgeon.surgeon$dispatch("1255344607", new Object[]{this});
                return;
            }
            NotificationSettingsFragment notificationSettingsFragment = NotificationSettingsFragment.this;
            notificationSettingsFragment.K2();
            notificationSettingsFragment.f8715i.onWarning();
            notificationSettingsFragment.f8716j.setText(this.f8725a);
            notificationSettingsFragment.f8716j.setVisibility(0);
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-552109856")) {
                iSurgeon.surgeon$dispatch("-552109856", new Object[]{this});
                return;
            }
            NotificationSettingsFragment notificationSettingsFragment = NotificationSettingsFragment.this;
            notificationSettingsFragment.L2();
            notificationSettingsFragment.f8716j.setVisibility(8);
            notificationSettingsFragment.f8715i.onEditing();
        }
    }

    public class d implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-92539096")) {
                iSurgeon.surgeon$dispatch("-92539096", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1194692155")) {
                iSurgeon.surgeon$dispatch("-1194692155", new Object[]{this});
            }
        }
    }

    public class e implements z0.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f8729a;

            public a(String str) {
                this.f8729a = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "255825530")) {
                    iSurgeon.surgeon$dispatch("255825530", new Object[]{this});
                    return;
                }
                String str = this.f8729a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean zContains = str.contains("onWhatsappVerifyPageShow");
                e eVar = e.this;
                if (zContains) {
                    NotificationSettingsFragment.this.L2();
                } else if (str.contains("WhatsappVerifyResult") && str.contains("true")) {
                    NotificationSettingsFragment.this.f8711e.setVisibility(8);
                }
            }
        }

        public e() {
        }

        @Override // z0.b
        public final z0.c onEvent(int i10, z0.a aVar, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "973245669")) {
                return (z0.c) iSurgeon.surgeon$dispatch("973245669", new Object[]{this, Integer.valueOf(i10), aVar, objArr});
            }
            if (i10 != 3005 || objArr.length <= 0) {
                return null;
            }
            Object obj = objArr[0];
            if (!(obj instanceof String)) {
                return null;
            }
            NotificationSettingsFragment.this.f8722p.post(new a((String) obj));
            return null;
        }
    }

    public class f extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f8731a;

        public f(FragmentActivity fragmentActivity) {
            if (fragmentActivity != null) {
                this.f8731a = LayoutInflater.from(fragmentActivity);
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1780997262")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1780997262", new Object[]{this})).intValue();
            }
            ArrayList<NotificationSettingsResult.ChannelItem> arrayList = NotificationSettingsFragment.this.f8717k;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-69948004")) {
                return iSurgeon.surgeon$dispatch("-69948004", new Object[]{this, Integer.valueOf(i10)});
            }
            ArrayList<NotificationSettingsResult.ChannelItem> arrayList = NotificationSettingsFragment.this.f8717k;
            if (arrayList == null) {
                return null;
            }
            return arrayList.get(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "631597573") ? ((Long) iSurgeon.surgeon$dispatch("631597573", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // android.widget.Adapter
        @SuppressLint({"InflateParams"})
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            final NotificationSettingsResult.ChannelItem channelItem;
            g gVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1742391083")) {
                return (View) iSurgeon.surgeon$dispatch("1742391083", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
            }
            ArrayList<NotificationSettingsResult.ChannelItem> arrayList = NotificationSettingsFragment.this.f8717k;
            if (arrayList == null || (channelItem = arrayList.get(i10)) == null) {
                return null;
            }
            if (view == null) {
                aj1.j.i("AENotificationSetttingList", channelItem.channelType + "Show", (Map) null);
                view = this.f8731a.inflate(2131559711, (ViewGroup) null);
                gVar = new g();
                gVar.f8733a = (TextView) view.findViewById(2131367642);
                gVar.f8734b = (RelativeLayout) view.findViewById(2131365991);
                view.setTag(gVar);
            } else {
                gVar = (g) view.getTag();
            }
            if (!TextUtils.isEmpty(channelItem.channelTitle)) {
                gVar.f8733a.setText(channelItem.channelTitle);
            }
            gVar.f8734b.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.push.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AEBasicFragment aEBasicFragment = NotificationSettingsFragment.this;
                    if (aEBasicFragment.getActivity() == null) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    NotificationSettingsResult.ChannelItem channelItem2 = channelItem;
                    sb2.append(channelItem2.channelType);
                    sb2.append("Click");
                    aj1.j.c("AENotificationSetttingList", sb2.toString(), (Map) null);
                    String str = channelItem2.channelType;
                    str.getClass();
                    switch (str) {
                        case "WHATSAPP":
                            Intent intent = new Intent(aEBasicFragment.getActivity(), (Class<?>) ManageWhatsAppSubscriptionsActivity.class);
                            intent.putExtra("pageTitle", channelItem2.subPageTitle);
                            aEBasicFragment.getActivity().startActivity(intent);
                            break;
                        case "EDM":
                            Intent intent2 = new Intent(aEBasicFragment.getActivity(), (Class<?>) ManageEDMsubscriptionsActivity.class);
                            intent2.putExtra("pageTitle", channelItem2.subPageTitle);
                            intent2.putExtra("statusType", channelItem2.statusType);
                            aEBasicFragment.getActivity().startActivity(intent2);
                            break;
                        case "PUSH":
                            Nav.d(aEBasicFragment.getActivity()).z("https://m.aliexpress.com/app/notification_push_setting.html?from=setting&pageTitle=" + channelItem2.subPageTitle);
                            break;
                    }
                }
            });
            return view;
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f8733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RelativeLayout f8734b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void E2(NotificationSettingsFragment notificationSettingsFragment) {
        sg.c cVar = new sg.c();
        cVar.setAppName();
        cVar.b(LanguageUtil.getAppLanguage(notificationSettingsFragment.getActivity()));
        try {
            cVar.setMemberSeq(String.valueOf(j61.a.b().c().memberSeq));
            j.a().d(((AEBasicFragment) notificationSettingsFragment).mTaskManager, cVar, notificationSettingsFragment);
        } catch (Exception e10) {
            eu0.i.a("NotificationSettingsFragment_asyncGetMsgReceiveSetting", e10);
            e10.printStackTrace();
        }
    }

    public static void F2(NotificationSettingsFragment notificationSettingsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1022618326")) {
            iSurgeon.surgeon$dispatch("1022618326", new Object[]{notificationSettingsFragment});
            return;
        }
        List<CountryItem> list = notificationSettingsFragment.f8708b;
        if (list == null || list.size() == 0 || notificationSettingsFragment.getContext() == null) {
            return;
        }
        notificationSettingsFragment.f8721o.setAdapter((SpinnerAdapter) new b71.a(notificationSettingsFragment.getContext(), 2131560805, notificationSettingsFragment.f8708b));
        notificationSettingsFragment.f8721o.setOnItemSelectedListener(notificationSettingsFragment);
    }

    public static void G2(NotificationSettingsFragment notificationSettingsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433804146")) {
            iSurgeon.surgeon$dispatch("-433804146", new Object[]{notificationSettingsFragment});
            return;
        }
        List<CountryItem> list = notificationSettingsFragment.f8708b;
        if (list == null || list.size() == 0) {
            return;
        }
        int iD = b0.e().d(tg0.e.q().g());
        if (iD < 0) {
            notificationSettingsFragment.f8707a = b0.e().d("US");
        } else {
            notificationSettingsFragment.f8707a = iD;
        }
        if (notificationSettingsFragment.f8707a < 0) {
            notificationSettingsFragment.f8707a = 0;
        }
        if (notificationSettingsFragment.f8707a < notificationSettingsFragment.f8708b.size()) {
            notificationSettingsFragment.f8718l = notificationSettingsFragment.f8708b.get(notificationSettingsFragment.f8707a);
        }
        notificationSettingsFragment.f8721o.setSelection(notificationSettingsFragment.f8707a);
    }

    public static void H2(NotificationSettingsFragment notificationSettingsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051137567")) {
            iSurgeon.surgeon$dispatch("-1051137567", new Object[]{notificationSettingsFragment});
        } else {
            d61.e.b().b(new t(notificationSettingsFragment));
        }
    }

    public static void I2(NotificationSettingsFragment notificationSettingsFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303827326")) {
            iSurgeon.surgeon$dispatch("1303827326", new Object[]{notificationSettingsFragment});
        } else {
            d61.e.b().b(new u(notificationSettingsFragment));
        }
    }

    public final void J2(BusinessResult businessResult) {
        NotificationSettingsResult notificationSettingsResult;
        NotificationSettingsResult.SettingResult settingResult;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931745435")) {
            iSurgeon.surgeon$dispatch("931745435", new Object[]{this, businessResult});
            return;
        }
        if (businessResult.mResultCode != 0 || (notificationSettingsResult = (NotificationSettingsResult) businessResult.getData()) == null || (settingResult = notificationSettingsResult.data) == null) {
            return;
        }
        NotificationSettingsResult.HeadInfo headInfo = settingResult.headInfo;
        if (headInfo != null) {
            this.f8719m = headInfo;
            getSherlockActionBar().setTitle(headInfo.pageTitle);
            if (!"Y".equals(headInfo.phoneBindStatus) && "N".equals(headInfo.phoneBindStatus)) {
                aj1.j.i("AENotificationSetttingList", "whatsappBindPhoneShow", (Map) null);
                this.f8711e.setVisibility(0);
            } else {
                this.f8711e.setVisibility(8);
            }
        }
        ArrayList<NotificationSettingsResult.ChannelItem> arrayList = settingResult.channelList;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.f8717k = arrayList;
        this.f8720n.notifyDataSetChanged();
    }

    public final void K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459332056")) {
            iSurgeon.surgeon$dispatch("-459332056", new Object[]{this});
            return;
        }
        this.f8712f.setEnabled(false);
        this.f8713g.setVisibility(8);
        this.f8712f.setBackgroundResource(2131233527);
        this.f8714h.setVisibility(0);
    }

    public final void L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-594301673")) {
            iSurgeon.surgeon$dispatch("-594301673", new Object[]{this});
            return;
        }
        this.f8712f.setEnabled(true);
        this.f8713g.setVisibility(8);
        this.f8712f.setBackgroundResource(2131233526);
        this.f8714h.setVisibility(0);
    }

    public final void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567741780")) {
            iSurgeon.surgeon$dispatch("1567741780", new Object[]{this});
            return;
        }
        this.f8712f.setEnabled(false);
        this.f8713g.setVisibility(0);
        this.f8712f.setBackgroundResource(2131233526);
        this.f8714h.setVisibility(8);
    }

    public final void N2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1224763963")) {
            iSurgeon.surgeon$dispatch("1224763963", new Object[]{this, str});
        } else {
            this.f8722p.post(new b(str));
        }
    }

    public final void O2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150638656")) {
            iSurgeon.surgeon$dispatch("1150638656", new Object[]{this});
        } else {
            this.f8722p.post(new c());
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199578761")) {
            iSurgeon.surgeon$dispatch("-1199578761", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        try {
            if (!j61.a.b().k()) {
                bg0.a.c(getActivity(), (HashMap) null, new d());
                return;
            }
            getSherlockActionBar().setLogo((Drawable) null);
            getSherlockActionBar().setDisplayShowHomeEnabled(false);
            getSherlockActionBar().setDisplayHomeAsUpEnabled(true);
            NotificationSettingsResult.HeadInfo headInfo = this.f8719m;
            if (headInfo == null || TextUtils.isEmpty(headInfo.pageTitle)) {
                getSherlockActionBar().setTitle(2131889732);
            } else {
                getSherlockActionBar().setTitle(this.f8719m.pageTitle);
            }
            f fVar = new f(getActivity());
            this.f8720n = fVar;
            this.f8709c.setAdapter((ListAdapter) fVar);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-248588989")) {
                iSurgeon2.surgeon$dispatch("-248588989", new Object[]{this});
                return;
            }
            if (getActivity() != null && !getActivity().isFinishing()) {
                d61.e.b().b(new p(this, i10));
            }
        } catch (Exception e10) {
            eu0.i.a("NotificationSettingsFragment_onActivityCreated", e10);
            e10.printStackTrace();
        }
    }

    public final void onAttach(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450538047")) {
            iSurgeon.surgeon$dispatch("-1450538047", new Object[]{this, activity});
        } else {
            super/*u51.c*/.onAttach(activity);
        }
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2131561756")) {
            iSurgeon.surgeon$dispatch("-2131561756", new Object[]{this, businessResult});
            return;
        }
        try {
            if (businessResult.id != 3208) {
                return;
            }
            J2(businessResult);
        } catch (Exception e10) {
            eu0.i.a("NotificationSettingsFragment_onBusinessResultImpl", e10);
            e10.printStackTrace();
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456786372")) {
            iSurgeon.surgeon$dispatch("-456786372", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        setHasOptionsMenu(true);
        SkyConfigManager.l().r(true, new a());
    }

    public final void onCreateOptionsMenu(Menu menu, @NonNull MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "138246730")) {
            iSurgeon.surgeon$dispatch("138246730", new Object[]{this, menu, menuInflater});
        } else {
            menu.clear();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911155768")) {
            return (View) iSurgeon.surgeon$dispatch("-1911155768", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559323, (ViewGroup) null);
        this.f8709c = (ListView) viewInflate.findViewById(2131364949);
        this.f8721o = (Spinner) viewInflate.findViewById(2131365397);
        this.f8710d = (LinearLayout) viewInflate.findViewById(2131364758);
        this.f8715i = (NotificationEditTextForPhone) viewInflate.findViewById(2131361902);
        this.f8712f = (RelativeLayout) viewInflate.findViewById(2131365209);
        this.f8713g = (ProgressBar) viewInflate.findViewById(2131365366);
        this.f8716j = (TextView) viewInflate.findViewById(2131365401);
        this.f8714h = (TextView) viewInflate.findViewById(2131365208);
        this.f8711e = (LinearLayout) viewInflate.findViewById(2131364759);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2087955208")) {
            iSurgeon2.surgeon$dispatch("2087955208", new Object[]{this});
        } else {
            this.f8710d.setOnClickListener(new q(this));
            this.f8715i.setInputListener(new r(this));
            this.f8712f.setOnClickListener(new s(this));
        }
        this.f8723q = new e();
        z0.d.c().a(this.f8723q);
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226988567")) {
            iSurgeon.surgeon$dispatch("226988567", new Object[]{this});
        } else {
            super.onDestroyView();
            z0.d.c().f(this.f8723q);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068007705")) {
            iSurgeon.surgeon$dispatch("-2068007705", new Object[]{this, adapterView, view, Integer.valueOf(i10), Long.valueOf(j10)});
            return;
        }
        List<CountryItem> list = this.f8708b;
        if (list == null || list.size() == 0 || i10 < 0 || i10 >= this.f8708b.size()) {
            return;
        }
        this.f8718l = this.f8708b.get(i10);
        this.f8707a = i10;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314512116")) {
            iSurgeon.surgeon$dispatch("314512116", new Object[]{this, adapterView});
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2024567457")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2024567457", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getSherlockActivity().onBackPressed();
        return true;
    }
}
