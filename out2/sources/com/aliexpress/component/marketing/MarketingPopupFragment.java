package com.aliexpress.component.marketing;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg0.c;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicDialogPresenterFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ke.i;
import sc0.e;
import tc0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MarketingPopupFragment extends AEBasicDialogPresenterFragment<e> implements e.a, View.OnClickListener {
    public View h;
    public View i;
    public View j;
    public RecyclerView k;
    public HashMap l;
    public String m;
    public String n;
    public String o;
    public ArrayList p;
    public tc0.a q;
    public LinearLayout r;
    public ImageView s;
    public TextView t;

    public class a implements c {
        public a() {
        }

        public final void onLoginCancel() {
            MarketingPopupFragment marketingPopupFragment = MarketingPopupFragment.this;
            if (marketingPopupFragment.getDialog() == null || !marketingPopupFragment.getDialog().isShowing()) {
                return;
            }
            marketingPopupFragment.dismissAllowingStateLoss();
        }

        public final void onLoginSuccess() {
            MarketingPopupFragment marketingPopupFragment = MarketingPopupFragment.this;
            if (marketingPopupFragment.getView() != null) {
                marketingPopupFragment.getView().setVisibility(0);
            }
            Window window = marketingPopupFragment.getDialog().getWindow();
            if (window != null) {
                window.setWindowAnimations(2131953131);
                window.setDimAmount(0.55f);
                window.setFlags(2, 2);
            }
            marketingPopupFragment.H2();
        }
    }

    @Override // sc0.e.a
    public final void B0(List<pc0.a> list) {
        this.p.clear();
        this.p.addAll(list);
        tc0.a aVar = this.q;
        if (aVar != null) {
            ArrayList arrayList = this.p;
            ArrayList arrayList2 = aVar.a;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            this.q.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e E2() {
        e eVar = new e(this);
        eVar.a = this;
        return eVar;
    }

    public final void G2(String str, String str2, String str3) {
        ArrayList arrayList = this.p;
        if (arrayList == null || arrayList.size() == 0) {
            this.j.setVisibility(0);
        }
        e eVar = (e) F2();
        eVar.getClass();
        eVar.executeRequest(6201, new rc0.e(str, str2, str3));
    }

    public final void H2() {
        this.h.setOnClickListener(this);
        View view = this.i;
        if (view != null) {
            view.setOnClickListener(this);
        }
        this.k.setLayoutManager(new LinearLayoutManager(getContext()));
        ArrayList arrayList = this.p;
        if (arrayList == null || arrayList.size() == 0) {
            G2(this.m, this.n, this.o);
        }
    }

    public final void I2() {
        ArrayList arrayList = this.p;
        if (arrayList == null || arrayList.size() == 0) {
            b1();
            return;
        }
        this.r.setVisibility(8);
        b bVar = new b();
        tc0.a aVar = new tc0.a();
        ArrayList arrayList2 = new ArrayList();
        aVar.a = arrayList2;
        aVar.b = this;
        aVar.c = bVar;
        this.q = aVar;
        ArrayList arrayList3 = this.p;
        arrayList2.clear();
        arrayList2.addAll(arrayList3);
        this.k.setAdapter(this.q);
    }

    public final void J2(String str, HashMap map) {
        Map kvMap;
        if (getActivity() instanceof AEBasicActivity) {
            if (map == null) {
                kvMap = getKvMap();
            } else {
                map.putAll(getKvMap());
                kvMap = map;
            }
            try {
                kvMap.putAll(getKvMap());
                i.F(getActivity().getPage(), str, kvMap);
            } catch (Exception e) {
                ph.e.h("MarketingPopupFragment", e, new Object[0]);
            }
        }
    }

    public final void K2(String str, HashMap map) {
        Map kvMap;
        if (getActivity() instanceof AEBasicActivity) {
            if (map == null) {
                kvMap = getKvMap();
            } else {
                map.putAll(getKvMap());
                kvMap = map;
            }
            try {
                i.f(getActivity().getPage(), str, kvMap);
            } catch (Exception e) {
                ph.e.h("MarketingPopupFragment", e, new Object[0]);
            }
        }
    }

    @Override // sc0.c.a
    public final void a0() {
        this.j.setVisibility(8);
    }

    @Override // sc0.c.a
    public final void b1() {
        this.r.setVisibility(0);
    }

    public final Map<String, String> getKvMap() {
        if (this.l == null) {
            HashMap map = new HashMap();
            this.l = map;
            String str = this.n;
            if (str != null) {
                map.put("productId", str);
            }
            String str2 = this.m;
            if (str2 != null) {
                this.l.put("sellerId", str2);
            }
            String str3 = this.o;
            if (str3 != null) {
                this.l.put("scene", str3);
            }
        }
        return this.l;
    }

    public final String getPage() {
        return "CouponList";
    }

    public final String getSPM_B() {
        return "10821050";
    }

    @Override // sc0.c.a
    public final void j1(@StringRes int i) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ToastUtil.b(activity, 0, activity.getString(2131887848));
        }
    }

    public final boolean needTrack() {
        return false;
    }

    public final void onActivityCreated(Bundle bundle) {
        super/*com.aliexpress.framework.base.AEBasicDialogFragment*/.onActivityCreated(bundle);
        if (!j61.a.b().k()) {
            if (getView() != null) {
                getView().setVisibility(8);
            }
            bg0.a.d(this, new a());
        } else {
            Window window = getDialog().getWindow();
            if (window != null) {
                window.setWindowAnimations(2131953131);
                window.setDimAmount(0.55f);
                window.setFlags(2, 2);
            }
            H2();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == 2131364161 || view.getId() == 2131365435) {
                dismiss();
            }
        } catch (Exception unused) {
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        I2();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.p = new ArrayList();
        setHasOptionsMenu(false);
        setStyle(2, 2131952187);
        setRetainInstance(true);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(2131559926, (ViewGroup) null);
        this.h = viewInflate.findViewById(2131364161);
        this.i = viewInflate.findViewById(2131365435);
        this.k = viewInflate.findViewById(2131364954);
        this.j = viewInflate.findViewById(2131364734);
        this.r = (LinearLayout) viewInflate.findViewById(2131364663);
        this.s = (ImageView) viewInflate.findViewById(2131364205);
        this.t = (TextView) viewInflate.findViewById(2131367343);
        this.s.setVisibility(8);
        this.t.setText(2131889835);
        this.r.setVisibility(8);
        a0();
        return viewInflate;
    }

    public final void onDestroy() {
        super/*com.aliexpress.framework.base.AEBasicDialogFragment*/.onDestroy();
        ArrayList arrayList = this.p;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.q = null;
    }

    @Override // sc0.c.a
    public final void x2() {
        I2();
    }
}
