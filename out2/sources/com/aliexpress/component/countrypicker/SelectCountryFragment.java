package com.aliexpress.component.countrypicker;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.felin.core.quickscroll.MaterialDesignQuickScroller;
import com.alibaba.felin.core.toolbar.FakeActionBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectCountryFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public ListView b;
    public MaterialDesignQuickScroller c;
    public String[] d;
    public List<Country> e;
    public List<Country> f;
    public ArrayList g;
    public int h;
    public FakeActionBar i;
    public ArrayList j;
    public String k;
    public String l;
    public boolean m = false;
    public boolean n = true;
    public boolean o = false;
    public boolean p = false;
    public ArrayList<String> q = null;
    public boolean r = false;
    public b s;

    public class a extends BaseAdapter implements com.alibaba.felin.core.quickscroll.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;
        public final ArrayList b;

        /* JADX INFO: renamed from: com.aliexpress.component.countrypicker.SelectCountryFragment$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0087a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ Country a;

            public ViewOnClickListenerC0087a(Country country) {
                this.a = country;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "721127851")) {
                    iSurgeon.surgeon$dispatch("721127851", new Object[]{this, view});
                    return;
                }
                SelectCountryFragment selectCountryFragment = SelectCountryFragment.this;
                boolean z = selectCountryFragment.n;
                Country country = this.a;
                if (z) {
                    selectCountryFragment.H2(country);
                }
                b bVar = selectCountryFragment.s;
                if (bVar != null) {
                    bVar.onCountryItemClickListener(country);
                }
                if (selectCountryFragment.o) {
                    SelectCountryFragment.E2(selectCountryFragment, country);
                }
            }
        }

        public class b {
            public TextView a;
            public TextView b;
            public TextView c;
            public ImageView d;
            public RelativeLayout e;
            public ImageView f;
        }

        public a(FragmentActivity fragmentActivity, ArrayList arrayList) {
            this.a = LayoutInflater.from(fragmentActivity);
            this.b = arrayList;
            SelectCountryFragment.this.d = new String[arrayList.size()];
            if (SelectCountryFragment.this.p) {
                for (int i = 0; i < arrayList.size(); i++) {
                    SelectCountryFragment.this.d[i] = SelectCountryFragment.F2(SelectCountryFragment.this, ((Country) arrayList.get(i)).getN().substring(0, 1));
                }
                return;
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i2 < SelectCountryFragment.this.f.size()) {
                    SelectCountryFragment.this.d[i2] = "#";
                } else {
                    SelectCountryFragment.this.d[i2] = SelectCountryFragment.F2(SelectCountryFragment.this, ((Country) arrayList.get(i2)).getN().substring(0, 1));
                }
            }
        }

        public final int a(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-16383222") ? ((Integer) iSurgeon.surgeon$dispatch("-16383222", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : i;
        }

        public final String b(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1313527530") ? (String) iSurgeon.surgeon$dispatch("-1313527530", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : SelectCountryFragment.this.d[i];
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1209882913") ? ((Integer) iSurgeon.surgeon$dispatch("1209882913", new Object[]{this})).intValue() : this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1345615511") ? iSurgeon.surgeon$dispatch("-1345615511", new Object[]{this, Integer.valueOf(i)}) : this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1546522072") ? ((Long) iSurgeon.surgeon$dispatch("1546522072", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-604970120")) {
                return (View) iSurgeon.surgeon$dispatch("-604970120", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131558995, (ViewGroup) null);
                bVar = new b();
                bVar.a = (TextView) view.findViewById(2131367047);
                bVar.b = (TextView) view.findViewById(2131367982);
                bVar.c = (TextView) view.findViewById(2131367231);
                bVar.d = (ImageView) view.findViewById(2131365702);
                bVar.e = (RelativeLayout) view.findViewById(2131366058);
                bVar.f = (ImageView) view.findViewById(2131364306);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            ArrayList arrayList = this.b;
            Country country = (Country) arrayList.get(i);
            SelectCountryFragment selectCountryFragment = SelectCountryFragment.this;
            if (selectCountryFragment.p) {
                bVar.a.setVisibility(8);
                bVar.b.setVisibility(8);
                if (com.aliexpress.service.utils.x.a(country.getC(), "all")) {
                    bVar.f.getLayoutParams().width = 0;
                    ((RelativeLayout.LayoutParams) bVar.f.getLayoutParams()).leftMargin = 0;
                }
                bVar.c.setText(country.getN());
                if (country.getCountryFlagRes() != 0) {
                    if (bVar.f.getLayoutParams().width == 0) {
                        bVar.f.getLayoutParams().width = com.aliexpress.service.utils.a.a(selectCountryFragment.getContext(), 23.0f);
                        ((RelativeLayout.LayoutParams) bVar.f.getLayoutParams()).leftMargin = com.aliexpress.service.utils.a.a(selectCountryFragment.getContext(), 16.0f);
                    }
                    bVar.f.setImageResource(country.getCountryFlagRes());
                    if (selectCountryFragment.isAlive() && selectCountryFragment.getContext() != null) {
                        bVar.f.setBackgroundColor(ContextCompat.b(selectCountryFragment.getContext(), 2131100312));
                    }
                }
            } else if (i < selectCountryFragment.f.size()) {
                if (i == 0) {
                    bVar.a.setVisibility(8);
                    bVar.b.setVisibility(8);
                } else {
                    bVar.a.setVisibility(8);
                    bVar.b.setVisibility(8);
                }
                bVar.c.setText(country.getN());
                if (country.getCountryFlagRes() != 0) {
                    if (bVar.f.getLayoutParams().width == 0) {
                        bVar.f.getLayoutParams().width = com.aliexpress.service.utils.a.a(selectCountryFragment.getContext(), 23.0f);
                        ((RelativeLayout.LayoutParams) bVar.f.getLayoutParams()).leftMargin = com.aliexpress.service.utils.a.a(selectCountryFragment.getContext(), 16.0f);
                    }
                    bVar.f.setImageResource(country.getCountryFlagRes());
                    if (selectCountryFragment.isAlive() && selectCountryFragment.getContext() != null) {
                        bVar.f.setBackgroundColor(ContextCompat.b(selectCountryFragment.getContext(), 2131100312));
                    }
                }
            } else {
                bVar.c.setText(country.getN());
                if (country.getCountryFlagRes() != 0) {
                    bVar.f.setImageResource(country.getCountryFlagRes());
                    if (selectCountryFragment.isAlive() && selectCountryFragment.getContext() != null) {
                        bVar.f.setBackgroundColor(ContextCompat.b(selectCountryFragment.getContext(), 2131100312));
                    }
                }
                String strSubstring = country.getN().substring(0, 1);
                int i2 = i - 1;
                if (!(i2 >= 0 ? ((Country) arrayList.get(i2)).getN().substring(0, 1) : " ").equals(strSubstring) || i == selectCountryFragment.f.size()) {
                    bVar.a.setVisibility(0);
                    bVar.b.setVisibility(0);
                    bVar.a.setText(strSubstring);
                } else {
                    bVar.a.setVisibility(8);
                    bVar.b.setVisibility(8);
                }
            }
            String str = selectCountryFragment.l;
            if (str == null || !str.toUpperCase().equals(country.getC().toUpperCase())) {
                bVar.d.setVisibility(8);
            } else {
                bVar.d.setVisibility(0);
                selectCountryFragment.h = i;
            }
            bVar.e.setOnClickListener(new ViewOnClickListenerC0087a(country));
            return view;
        }
    }

    public interface b {
        void onCountryItemClickListener(Country country);
    }

    public static void E2(SelectCountryFragment selectCountryFragment, Country country) {
        selectCountryFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886788216")) {
            iSurgeon.surgeon$dispatch("1886788216", new Object[]{selectCountryFragment, country});
        } else if (country != null) {
            selectCountryFragment.l = country.getC();
            selectCountryFragment.a.notifyDataSetChanged();
        }
    }

    public static String F2(SelectCountryFragment selectCountryFragment, String str) {
        selectCountryFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-485337830")) {
            return (String) iSurgeon.surgeon$dispatch("-485337830", new Object[]{selectCountryFragment, str});
        }
        if (str == null || str.trim().length() == 0) {
            return "#";
        }
        char cCharAt = str.trim().substring(0, 1).charAt(0);
        if (!Pattern.compile("^\\w+$", 64).matcher(cCharAt + InitSecurityBridge.BLANK_STRING).matches()) {
            return "#";
        }
        return (cCharAt + InitSecurityBridge.BLANK_STRING).toUpperCase(Locale.getDefault());
    }

    public final void G2() {
        int iA;
        String strN;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1052019587")) {
            iSurgeon.surgeon$dispatch("-1052019587", new Object[]{this});
            return;
        }
        if (this.p) {
            this.j = new ArrayList();
            for (String str : this.q) {
                if (!TextUtils.isEmpty(str)) {
                    ShipCustomCountry shipCustomCountry = new ShipCustomCountry();
                    shipCustomCountry.setC(str);
                    if (str.equalsIgnoreCase("CN")) {
                        strN = "China";
                        iA = 2131233214;
                    } else if (str.equals("all")) {
                        strN = getResources().getString(2131887972);
                        iA = 0;
                    } else {
                        iA = ug0.h.a(getContext(), str);
                        strN = tg0.e.q().n(getContext(), str);
                    }
                    if (!TextUtils.isEmpty(strN)) {
                        shipCustomCountry.setN(strN);
                        shipCustomCountry.setCountryFlagRes(iA);
                        this.j.add(shipCustomCountry);
                    }
                }
            }
            this.a = new a(getActivity(), this.j);
            this.c.setVisibility(8);
        } else {
            this.g = new ArrayList();
            try {
                this.e = tg0.e.q().e(getContext(), (String) null);
                List<Country> listP = tg0.e.q().p(getContext());
                this.f = listP;
                this.g.addAll(listP);
                this.g.addAll(this.e);
            } catch (Exception e) {
                com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
            }
            this.a = new a(getActivity(), this.g);
        }
        this.b.setAdapter((ListAdapter) this.a);
        this.b.setSmoothScrollbarEnabled(true);
        this.a.notifyDataSetChanged();
        this.b.setSelection(this.h);
        this.b.postDelayed(new r(this), 100L);
        if (this.p) {
            return;
        }
        this.c.init(this.b, this.a);
    }

    public final void H2(Country country) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1874064060")) {
            iSurgeon.surgeon$dispatch("1874064060", new Object[]{this, country});
            return;
        }
        if (getSherlockActivity() == null || getSherlockActivity().isFinishing()) {
            return;
        }
        if (!tg0.e.q().g().equalsIgnoreCase(country.getC())) {
            tg0.k.a().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
            tg0.b.c().d(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING);
        }
        tg0.e.q().H(country.getC());
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "182500459") ? (String) iSurgeon.surgeon$dispatch("182500459", new Object[]{this}) : "SelectCountryFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1396463871") ? (String) iSurgeon.surgeon$dispatch("1396463871", new Object[]{this}) : "CountrySelecting";
    }

    public final String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-507218375") ? (String) iSurgeon.surgeon$dispatch("-507218375", new Object[]{this}) : "Settings";
    }

    public final boolean isActivityTranslucentFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-430110001") ? ((Boolean) iSurgeon.surgeon$dispatch("-430110001", new Object[]{this})).booleanValue() : this.r;
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119322059")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1119322059", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1691557144")) {
            iSurgeon.surgeon$dispatch("-1691557144", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-532363239")) {
            iSurgeon2.surgeon$dispatch("-532363239", new Object[]{this});
        } else {
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setDisplayShowHomeEnabled(false);
            }
            if (getArguments() != null) {
                String str = this.k;
                if (this.m) {
                    Toolbar supportToolbar = getSupportToolbar();
                    if (supportToolbar != null) {
                        supportToolbar.setVisibility(8);
                    }
                    this.i.setVisibility(0);
                    if (TextUtils.isEmpty(str)) {
                        this.i.setTitle(2131890808);
                    } else {
                        this.i.setTitle(str);
                    }
                    this.i.setIcon(2131232187);
                    this.i.setUpClickListener(new q(this));
                } else if (!com.aliexpress.service.utils.x.c(str) && supportActionBar != null) {
                    supportActionBar.setTitle(str);
                }
            } else if (supportActionBar != null) {
                supportActionBar.setTitle(2131887373);
            }
        }
        b targetFragment = getTargetFragment();
        if (targetFragment != null && (targetFragment instanceof b)) {
            this.s = targetFragment;
        } else if (getActivity() instanceof b) {
            this.s = getActivity();
        } else {
            this.s = null;
        }
        try {
            G2();
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577148501")) {
            iSurgeon.surgeon$dispatch("-577148501", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.k = arguments.getString("ARG_TITLE", InitSecurityBridge.BLANK_STRING);
            arguments.getBoolean("ARG_IS_ALWAYS_USE_SERVER_DATE", false);
            arguments.getString("ARG_TARGET_LANG", InitSecurityBridge.BLANK_STRING);
            this.l = arguments.getString("ARG_CURRENT_COUNTRY", InitSecurityBridge.BLANK_STRING);
            this.m = arguments.getBoolean("isFakeActionbar", false);
            this.n = arguments.getBoolean("ARG_AUTO_SAVE_COUNTRY", true);
            this.o = arguments.getBoolean("ARG_SHOW_SELECTED_STATE", false);
            this.p = arguments.getBoolean("ARG_IS_SHOW_CUSTOM_COUTNRY_LIST", false);
            this.q = arguments.getStringArrayList("ARG_CUSTOM_COUNTRY_CODE_LIST");
            this.r = arguments.getBoolean("ARG_IS_HOST_ACTIVITY_FULL_SCREEN", false);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1502861945")) {
            iSurgeon.surgeon$dispatch("1502861945", new Object[]{this, menu, menuInflater});
        } else {
            super/*androidx.fragment.app.Fragment*/.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1399223545")) {
            return (View) iSurgeon.surgeon$dispatch("1399223545", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(2131558993, (ViewGroup) null);
        checkFitStatusBarTranslucentPaddingOnInitView(getActivity(), viewInflate);
        this.i = viewInflate.findViewById(2131362877);
        this.b = (ListView) viewInflate.findViewById(2131362883);
        this.c = viewInflate.findViewById(2131362885);
        return viewInflate;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865339307")) {
            iSurgeon.surgeon$dispatch("865339307", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1522459706")) {
            iSurgeon.surgeon$dispatch("-1522459706", new Object[]{this});
        } else {
            super.onDestroyView();
        }
    }

    public final void onHiddenChanged(boolean z) {
        ActionBar supportActionBar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-47167943")) {
            iSurgeon.surgeon$dispatch("-47167943", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super/*tf0.b*/.onHiddenChanged(z);
        if (z || (supportActionBar = getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.setTitle(2131891317);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "597986768")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("597986768", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }

    public final void onSaveInstanceState(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793208306")) {
            iSurgeon.surgeon$dispatch("-1793208306", new Object[]{this, bundle});
            return;
        }
        if (getTargetFragment() != null) {
            setTargetFragment((Fragment) null, -1);
        }
        super.onSaveInstanceState(bundle);
    }
}
