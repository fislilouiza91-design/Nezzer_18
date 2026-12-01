package com.aliexpress.sky.user.ui.fragments.base;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.ui.half.c;
import com.aliexpress.sky.user.manager.SkyConfigManager;
import com.aliexpress.sky.user.manager.c0;
import com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment;
import com.aliexpress.sky.user.util.DefaultSnsContextProvider;
import com.aliexpress.sky.user.util.y;
import com.aliexpress.sky.user.widgets.SkySnsContainerLayout;
import com.huawei.hms.support.feature.result.CommonConstant;
import dm.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import q61.g;
import tl.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SkySnsFragment extends SkyBaseTrackFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String j;
    public String k;
    public String m;
    public List<String> n;
    public SkySnsContainerLayout h = null;
    public b i = null;
    public final io.reactivex.disposables.a l = new io.reactivex.disposables.a();
    public final ArrayList o = new ArrayList();
    public final c p = new c(this, 2);

    public class a implements zl.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a(LoginConfigs loginConfigs) {
            LoginConfigs.SnsConfig snsConfig;
            List list;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1991504045")) {
                iSurgeon.surgeon$dispatch("1991504045", new Object[]{this, loginConfigs});
                return;
            }
            if (loginConfigs == null || (snsConfig = loginConfigs.snsConfig) == null || (list = snsConfig.displayItems) == null || list.size() <= 0) {
                return;
            }
            List<String> list2 = loginConfigs.snsConfig.displayItems;
            SkySnsFragment skySnsFragment = SkySnsFragment.this;
            skySnsFragment.n = list2;
            skySnsFragment.P2(list2);
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "365542684")) {
                iSurgeon.surgeon$dispatch("365542684", new Object[]{this});
            }
        }
    }

    public static void O2(SkySnsFragment skySnsFragment, View view) {
        String str = (String) view.getTag();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343482667")) {
            iSurgeon.surgeon$dispatch("-343482667", new Object[]{skySnsFragment, view, str});
            return;
        }
        if (str == null) {
            return;
        }
        HashMap mapB = k.b("SnsType", str);
        g gVarF = c0.g().f();
        if (gVarF != null) {
            gVarF.l(skySnsFragment.getPage(), mapB);
            gVarF.l(skySnsFragment.m, new HashMap(mapB));
        }
        r61.b.p(str, skySnsFragment.m);
        r61.b.h(skySnsFragment.m, str);
        view.setEnabled(false);
        FragmentActivity activity = skySnsFragment.getActivity();
        if (activity != null) {
            q61.k kVarJ = c0.g().j();
            HashMap map = new HashMap();
            if (str.equals("instagram") && kVarJ != null && kVarJ.o() != null && kVarJ.o().containsKey("forceShowEnglish")) {
                map.put("forceShowEnglish", (String) kVarJ.o().get("forceShowEnglish"));
            }
            String selectedCountryCode = skySnsFragment.getSelectedCountryCode();
            if (!TextUtils.isEmpty(skySnsFragment.j)) {
                map.put("invitationCode", skySnsFragment.j);
            }
            if (!TextUtils.isEmpty(skySnsFragment.k)) {
                map.put("invitationScenario", skySnsFragment.k);
            }
            if (!TextUtils.isEmpty(selectedCountryCode)) {
                map.put(CommonConstant.KEY_COUNTRY_CODE, selectedCountryCode);
            }
            pl.a.h().z(activity, str, map, new DefaultSnsContextProvider(skySnsFragment.m), new t61.a(skySnsFragment, view, str));
        }
    }

    public static SkySnsFragment R2(@Nullable String str, b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-245215316")) {
            return (SkySnsFragment) iSurgeon.surgeon$dispatch("-245215316", new Object[]{str, bVar});
        }
        SkySnsFragment skySnsFragment = new SkySnsFragment();
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("skySnsParentPageName", str);
        }
        skySnsFragment.setArguments(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-159285898")) {
            iSurgeon2.surgeon$dispatch("-159285898", new Object[]{skySnsFragment, bVar});
            return skySnsFragment;
        }
        skySnsFragment.i = bVar;
        return skySnsFragment;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment
    public final boolean I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1762605002")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1762605002", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment
    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445310928")) {
            iSurgeon.surgeon$dispatch("-1445310928", new Object[]{this});
        } else {
            super.J2();
            Q2();
        }
    }

    public final void P2(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849151968")) {
            iSurgeon.surgeon$dispatch("-1849151968", new Object[]{this, list});
            return;
        }
        this.h.removeAllSnsViews();
        ArrayList arrayList = this.o;
        arrayList.clear();
        List<String> listM = SkyConfigManager.l().m(getActivity(), SkyConfigManager.l().t(list));
        FragmentActivity activity = getActivity();
        if (activity == null || listM == null || listM.size() <= 0) {
            return;
        }
        for (String str : listM) {
            if (!TextUtils.isEmpty(str)) {
                int iB = y.b(str);
                ImageView imageView = new ImageView(activity);
                imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                if (iB > 0) {
                    imageView.setImageResource(iB);
                }
                imageView.setTag(str);
                imageView.setOnClickListener(this.p);
                arrayList.add(imageView);
            }
        }
        this.h.addSnsViews(arrayList);
    }

    public final void Q2() {
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "850716771")) {
            iSurgeon.surgeon$dispatch("850716771", new Object[]{this});
            return;
        }
        P2(new ArrayList(SkyConfigManager.l().o()));
        if (!SkyConfigManager.l().a() || getActivity() == null || (textView = (TextView) getActivity().findViewById(2131367784)) == null) {
            return;
        }
        textView.setText(2131891108);
        textView.setVisibility(0);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500583013")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-500583013", new Object[]{this})).booleanValue();
        }
        if (com.alibaba.sky.auth.snsuser.ui.a.a.d()) {
            return super.needTrack();
        }
        return false;
    }

    @Override // s61.e
    public final void onActivityCreated(@Nullable Bundle bundle) {
        Intent intent;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1417970238")) {
            iSurgeon.surgeon$dispatch("-1417970238", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1662042301")) {
            iSurgeon2.surgeon$dispatch("1662042301", new Object[]{this});
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null && (intent = activity.getIntent()) != null) {
                TextUtils.isEmpty(intent.getStringExtra("scene"));
                this.j = intent.getStringExtra("invitationCode");
                this.k = intent.getStringExtra("invitationScenario");
            }
        }
        SkyConfigManager.l().p(new a());
        Q2();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "415328399")) {
            iSurgeon.surgeon$dispatch("415328399", new Object[]{this, configuration});
        } else {
            super.onConfigurationChanged(configuration);
            Q2();
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onCreate(@Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609898897")) {
            iSurgeon.surgeon$dispatch("609898897", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.m = com.aliexpress.sky.user.util.c0.a(arguments.getString("skySnsParentPageName"));
        } else {
            this.m = com.aliexpress.sky.user.util.c0.a(null);
        }
    }

    @Override // s61.e
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1620446893") ? (View) iSurgeon.surgeon$dispatch("-1620446893", new Object[]{this, layoutInflater, viewGroup, bundle}) : layoutInflater.inflate(2131560784, (ViewGroup) null);
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment, com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment, s61.e
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484078353")) {
            iSurgeon.surgeon$dispatch("1484078353", new Object[]{this});
        } else {
            super.onDestroy();
            this.l.dispose();
        }
    }

    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-241215062")) {
            iSurgeon.surgeon$dispatch("-241215062", new Object[]{this, view, bundle});
            return;
        }
        super.onViewCreated(view, bundle);
        this.h = (SkySnsContainerLayout) view.findViewById(2131366448);
        if (getArguments() != null) {
            this.h.withDecorationTop(getArguments().getBoolean("withDecorationTop"));
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBaseTrackFragment
    public final void onVisible(@Nullable le.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1685788954")) {
            iSurgeon.surgeon$dispatch("1685788954", new Object[]{this, aVar});
            return;
        }
        super.onVisible(aVar);
        g gVarF = c0.g().f();
        if (gVarF != null) {
            try {
                HashMap map = new HashMap();
                map.put("snsParentPage", this.m);
                gVarF.e(getPage(), map);
            } catch (Exception e) {
                e.printStackTrace();
                j.a("SkySnsFragment_onVisible_error", e);
            }
        }
    }
}
