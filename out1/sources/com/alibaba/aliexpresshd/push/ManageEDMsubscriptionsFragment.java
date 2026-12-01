package com.alibaba.aliexpresshd.push;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.push.pojo.EdmSubscriptionsInfo;
import com.alibaba.aliexpresshd.push.pojo.NotificationSettingResultV1;
import com.alibaba.fastjson.JSON;
import com.alibaba.felin.core.text.CustomTextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.task.task.BusinessResult;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ManageEDMsubscriptionsFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<NotificationSettingResultV1.DataList> f8634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListView f8635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeLayout f8636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f8637d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8639f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public NotificationExtendView f8642i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.aliexpress.service.task.task.async.a f8638e = new com.aliexpress.service.task.task.async.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f8640g = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f8641h = CodeInputView.EMPTY_TEXT;

    public class a extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f8643a;

        /* JADX INFO: renamed from: com.alibaba.aliexpresshd.push.ManageEDMsubscriptionsFragment$a$a, reason: collision with other inner class name */
        public class C0076a implements CompoundButton.OnCheckedChangeListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f8645a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ NotificationSettingResultV1.DataList f8646b;

            public C0076a(int i10, NotificationSettingResultV1.DataList dataList) {
                this.f8645a = i10;
                this.f8646b = dataList;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                NotificationSettingResultV1.DataList dataList = this.f8646b;
                a aVar = a.this;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1896585576")) {
                    iSurgeon.surgeon$dispatch("-1896585576", new Object[]{this, compoundButton, Boolean.valueOf(z10)});
                    return;
                }
                if (compoundButton.isPressed()) {
                    try {
                        ManageEDMsubscriptionsFragment.this.f8639f = this.f8645a;
                        if (!"Y".equals(dataList.needPop) || !"Y".equals(dataList.subscribeStatus)) {
                            if ("Y".equals(dataList.subscribeStatus)) {
                                ManageEDMsubscriptionsFragment.this.E2(dataList.subCode, "N");
                                return;
                            } else {
                                ManageEDMsubscriptionsFragment.this.E2(dataList.subCode, "Y");
                                return;
                            }
                        }
                        ManageEDMsubscriptionsFragment manageEDMsubscriptionsFragment = ManageEDMsubscriptionsFragment.this;
                        String str = dataList.subCode;
                        com.alibaba.aliexpresshd.push.a aVar2 = new com.alibaba.aliexpresshd.push.a();
                        aVar2.f8747c = str;
                        aVar2.f8748d = manageEDMsubscriptionsFragment;
                        aVar2.show(ManageEDMsubscriptionsFragment.this.getActivity().getSupportFragmentManager(), "popfragment");
                    } catch (Exception e10) {
                        eu0.i.a("ManageEDMsubscriptionsFragment_onCheckedChanged", e10);
                        com.aliexpress.service.utils.l.d(((AEBasicFragment) ManageEDMsubscriptionsFragment.this).TAG, e10, new Object[0]);
                    }
                }
            }
        }

        public a(FragmentActivity fragmentActivity) {
            if (fragmentActivity != null) {
                this.f8643a = LayoutInflater.from(fragmentActivity);
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1463636112")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1463636112", new Object[]{this})).intValue();
            }
            ArrayList<NotificationSettingResultV1.DataList> arrayList = ManageEDMsubscriptionsFragment.this.f8634a;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1195263238") ? iSurgeon.surgeon$dispatch("-1195263238", new Object[]{this, Integer.valueOf(i10)}) : ManageEDMsubscriptionsFragment.this.f8634a.get(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "685182055") ? ((Long) iSurgeon.surgeon$dispatch("685182055", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            b bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "640663433")) {
                return (View) iSurgeon.surgeon$dispatch("640663433", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
            }
            NotificationSettingResultV1.DataList dataList = ManageEDMsubscriptionsFragment.this.f8634a.get(i10);
            if (view == null) {
                view = this.f8643a.inflate(2131559704, (ViewGroup) null);
                bVar = new b();
                bVar.f8648a = (CustomTextView) view.findViewById(2131368024);
                bVar.f8649b = (SwitchCompat) view.findViewById(2131366639);
                bVar.f8650c = (CustomTextView) view.findViewById(2131368025);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            if (!TextUtils.isEmpty(dataList.title)) {
                bVar.f8648a.setText(dataList.title);
            }
            bVar.f8649b.setChecked("Y".equals(dataList.subscribeStatus));
            if (!TextUtils.isEmpty(dataList.subTitle)) {
                bVar.f8650c.setText(dataList.subTitle);
            }
            bVar.f8649b.setOnCheckedChangeListener(new C0076a(i10, dataList));
            return view;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CustomTextView f8648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SwitchCompat f8649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CustomTextView f8650c;
    }

    public ManageEDMsubscriptionsFragment() {
    }

    public final void E2(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184636008")) {
            iSurgeon.surgeon$dispatch("1184636008", new Object[]{this, str, str2});
            return;
        }
        try {
            this.f8636c.setVisibility(0);
            bg.a.d().f(this.f8638e, str, str2, this);
        } catch (Exception e10) {
            eu0.i.a("ManageEDMsubscriptionsFragment_asyncUpdateUserSetting", e10);
            e10.printStackTrace();
        }
    }

    public final void F2(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333182218")) {
            iSurgeon.surgeon$dispatch("-333182218", new Object[]{this, businessResult});
        } else if (businessResult.mResultCode == 0) {
            NotificationSettingResultV1 notificationSettingResultV1 = (NotificationSettingResultV1) businessResult.getData();
            this.f8634a = notificationSettingResultV1.data;
            this.f8637d.notifyDataSetChanged();
            ib0.a.c().A("EDMSubscriptionsResult", JSON.toJSONString(notificationSettingResultV1));
        }
    }

    public final void G2(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630880463")) {
            iSurgeon.surgeon$dispatch("-630880463", new Object[]{this, businessResult});
            return;
        }
        this.f8636c.setVisibility(8);
        try {
            if (businessResult.mResultCode != 0) {
                Toast.makeText(getContext(), getString(2131886349), 0).show();
                FragmentManager supportFragmentManager = getActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.b bVar = new androidx.fragment.app.b(supportFragmentManager);
                bVar.j(2131362937, new ManageEDMsubscriptionsFragment(this.f8634a), "ManageEDMsubscriptionsFragment");
                bVar.o(true);
                return;
            }
            EdmSubscriptionsInfo edmSubscriptionsInfo = (EdmSubscriptionsInfo) businessResult.getData();
            if (edmSubscriptionsInfo != null) {
                String str = edmSubscriptionsInfo.data;
                if (SplashScreen.track.spmD.equals(str)) {
                    if (TextUtils.isEmpty(edmSubscriptionsInfo.errMsg)) {
                        Toast.makeText(getContext(), getString(2131886349), 0).show();
                    } else {
                        Toast.makeText(getContext(), edmSubscriptionsInfo.errMsg, 0).show();
                    }
                    b bVar2 = (b) this.f8635b.getChildAt(this.f8639f).getTag();
                    if ("Y".equals(this.f8634a.get(this.f8639f).subscribeStatus)) {
                        bVar2.f8649b.setChecked(true);
                        return;
                    } else {
                        if ("N".equals(this.f8634a.get(this.f8639f).subscribeStatus)) {
                            bVar2.f8649b.setChecked(false);
                            return;
                        }
                        return;
                    }
                }
                if (!"1".equals(str) || this.f8634a.get(this.f8639f) == null) {
                    return;
                }
                if ("Y".equals(this.f8634a.get(this.f8639f).subscribeStatus)) {
                    NotificationSettingResultV1.DataList dataList = this.f8634a.get(this.f8639f);
                    dataList.subscribeStatus = "N";
                    this.f8634a.set(this.f8639f, dataList);
                } else if ("N".equals(this.f8634a.get(this.f8639f).subscribeStatus)) {
                    NotificationSettingResultV1.DataList dataList2 = this.f8634a.get(this.f8639f);
                    dataList2.subscribeStatus = "Y";
                    this.f8634a.set(this.f8639f, dataList2);
                }
            }
        } catch (Exception e10) {
            eu0.i.a("ManageEDMsubscriptionsFragment_handleUpdateUserSettingResultV1", e10);
            com.aliexpress.service.utils.l.d("ManageEDMsubscriptionsFragment", e10, new Object[0]);
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        NotificationSettingResultV1 notificationSettingResultV1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098830152")) {
            iSurgeon.surgeon$dispatch("-2098830152", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        getSupportActionBar().setLogo((Drawable) null);
        getSupportActionBar().setDisplayShowHomeEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        String str = this.f8640g;
        if (TextUtils.isEmpty(str)) {
            getSupportActionBar().setTitle(2131886246);
        } else {
            getSupportActionBar().setTitle(str);
        }
        String strN = ib0.a.c().n("EDMSubscriptionsResult", (String) null);
        if (!TextUtils.isEmpty(strN) && (notificationSettingResultV1 = (NotificationSettingResultV1) JSON.parseObject(strN, NotificationSettingResultV1.class)) != null) {
            this.f8634a = notificationSettingResultV1.data;
        }
        a aVar = new a(getActivity());
        this.f8637d = aVar;
        this.f8635b.setAdapter((ListAdapter) aVar);
        this.f8636c.setOnClickListener(new com.alibaba.aliexpresshd.push.b());
    }

    public final void onBusinessResultImpl(BusinessResult businessResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-507929661")) {
            iSurgeon.surgeon$dispatch("-507929661", new Object[]{this, businessResult});
            return;
        }
        if (businessResult == null) {
            return;
        }
        try {
            int i10 = businessResult.id;
            if (i10 == 3207) {
                F2(businessResult);
            } else {
                if (i10 != 9008) {
                    return;
                }
                G2(businessResult);
            }
        } catch (Exception e10) {
            eu0.i.a("ManageEDMsubscriptionsFragment_onBusinessResultImpl", e10);
            com.aliexpress.service.utils.l.d(((AEBasicFragment) this).TAG, e10, new Object[0]);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "224370139")) {
            iSurgeon.surgeon$dispatch("224370139", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setRetainInstance(true);
        setHasOptionsMenu(true);
        boolean zK = j61.a.b().k();
        String str = this.f8641h;
        if (!zK || (!"NORMAL".equals(str) && !TextUtils.isEmpty(str))) {
            if ("GDPR".equals(str)) {
                FragmentActivity activity = getActivity();
                Objects.requireNonNull(activity);
                this.f8642i = new NotificationExtendView((Context) activity, true);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1917430521")) {
            iSurgeon2.surgeon$dispatch("-1917430521", new Object[]{this});
        } else {
            if (getContext() == null || ((Activity) getContext()).isFinishing()) {
                return;
            }
            sg.a aVar = new sg.a();
            aVar.setAppName();
            j.a().b(this.f8638e, aVar, this);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1732340393")) {
            iSurgeon.surgeon$dispatch("1732340393", new Object[]{this, menu, menuInflater});
        } else {
            menu.clear();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177192247")) {
            return (View) iSurgeon.surgeon$dispatch("-177192247", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131559143, (ViewGroup) null);
        this.f8635b = (ListView) viewInflate.findViewById(2131364945);
        this.f8636c = (RelativeLayout) viewInflate.findViewById(2131365346);
        if (!NotificationSettingActivity.isNotificationForceToOld() && this.f8642i != null) {
            this.f8635b.setVisibility(8);
            this.f8642i.setPage(getPage());
            ((FrameLayout) viewInflate.findViewById(2131366627)).addView(this.f8642i);
        }
        return viewInflate;
    }

    public final void onHiddenChanged(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1967181833")) {
            iSurgeon.surgeon$dispatch("1967181833", new Object[]{this, Boolean.valueOf(z10)});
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

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904347552")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("904347552", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("datalist", this.f8634a);
        NotificationExtendView.mDataList = bundle;
        FragmentActivity activity = getActivity();
        Objects.requireNonNull(activity);
        activity.onBackPressed();
        return true;
    }

    public ManageEDMsubscriptionsFragment(ArrayList<NotificationSettingResultV1.DataList> arrayList) {
        this.f8634a = arrayList;
    }
}
