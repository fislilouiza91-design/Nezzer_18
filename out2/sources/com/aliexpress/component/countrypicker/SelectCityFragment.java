package com.aliexpress.component.countrypicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.felin.core.quickscroll.MaterialDesignQuickScroller;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectCityFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public ListView b;
    public MaterialDesignQuickScroller c;
    public FrameLayout d;
    public String[] e;
    public List<AddressCityDisplay$Pair> f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public boolean l = false;
    public b m;

    public class a extends BaseAdapter implements com.alibaba.felin.core.quickscroll.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;
        public final List<AddressCityDisplay$Pair> b;

        /* JADX INFO: renamed from: com.aliexpress.component.countrypicker.SelectCityFragment$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0086a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ AddressCityDisplay$Pair a;

            public ViewOnClickListenerC0086a(AddressCityDisplay$Pair addressCityDisplay$Pair) {
                this.a = addressCityDisplay$Pair;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1785321465")) {
                    iSurgeon.surgeon$dispatch("-1785321465", new Object[]{this, view});
                    return;
                }
                SelectCityFragment selectCityFragment = SelectCityFragment.this;
                b bVar = selectCityFragment.m;
                AddressCityDisplay$Pair addressCityDisplay$Pair = this.a;
                if (bVar != null) {
                    bVar.onCitySelected(addressCityDisplay$Pair);
                }
                if (selectCityFragment.l) {
                    SelectCityFragment.E2(selectCityFragment, addressCityDisplay$Pair);
                }
            }
        }

        public class b {
            public TextView a;
            public TextView b;
            public TextView c;
            public ImageView d;
            public RelativeLayout e;
        }

        public a(FragmentActivity fragmentActivity, List list) {
            this.a = LayoutInflater.from(fragmentActivity);
            this.b = list;
            SelectCityFragment.this.e = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                SelectCityFragment.this.e[i] = SelectCityFragment.F2(SelectCityFragment.this, ((AddressCityDisplay$Pair) list.get(i)).value.substring(0, 1));
            }
        }

        public final int a(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1606775506") ? ((Integer) iSurgeon.surgeon$dispatch("-1606775506", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : i;
        }

        public final String b(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1027438194") ? (String) iSurgeon.surgeon$dispatch("1027438194", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : SelectCityFragment.this.e[i];
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1579565699") ? ((Integer) iSurgeon.surgeon$dispatch("-1579565699", new Object[]{this})).intValue() : this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "642836621") ? iSurgeon.surgeon$dispatch("642836621", new Object[]{this, Integer.valueOf(i)}) : this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "945998644") ? ((Long) iSurgeon.surgeon$dispatch("945998644", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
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
            String str;
            String str2;
            String str3;
            String str4;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-977331044")) {
                return (View) iSurgeon.surgeon$dispatch("-977331044", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131558995, (ViewGroup) null);
                bVar = new b();
                bVar.b = (TextView) view.findViewById(2131367982);
                bVar.a = (TextView) view.findViewById(2131367047);
                bVar.c = (TextView) view.findViewById(2131367231);
                bVar.d = (ImageView) view.findViewById(2131365702);
                bVar.e = (RelativeLayout) view.findViewById(2131366058);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            List<AddressCityDisplay$Pair> list = this.b;
            AddressCityDisplay$Pair addressCityDisplay$Pair = list.get(i);
            bVar.a.setText(addressCityDisplay$Pair.value.substring(0, 1));
            bVar.c.setText(addressCityDisplay$Pair.value);
            String strSubstring = addressCityDisplay$Pair.value.substring(0, 1);
            SelectCityFragment selectCityFragment = SelectCityFragment.this;
            String strF2 = SelectCityFragment.F2(selectCityFragment, strSubstring);
            int i2 = i - 1;
            if ((i2 >= 0 ? SelectCityFragment.F2(selectCityFragment, list.get(i2).value.substring(0, 1)) : " ").equals(strF2)) {
                bVar.a.setVisibility(8);
                bVar.b.setVisibility(8);
            } else {
                bVar.a.setVisibility(0);
                bVar.b.setVisibility(0);
                bVar.a.setText(strF2);
            }
            String str5 = selectCityFragment.i;
            if ((str5 == null || (str4 = addressCityDisplay$Pair.key) == null || !str5.equals(str4)) && (!((str = selectCityFragment.i) == null || str.equalsIgnoreCase(InitSecurityBridge.BLANK_STRING)) || (str2 = selectCityFragment.j) == null || (str3 = addressCityDisplay$Pair.value) == null || !str2.equalsIgnoreCase(str3))) {
                bVar.d.setVisibility(8);
            } else {
                bVar.d.setVisibility(0);
            }
            bVar.e.setOnClickListener(new ViewOnClickListenerC0086a(addressCityDisplay$Pair));
            return view;
        }
    }

    public interface b {
        void onCitySelected(AddressCityDisplay$Pair addressCityDisplay$Pair);
    }

    public static void E2(SelectCityFragment selectCityFragment, AddressCityDisplay$Pair addressCityDisplay$Pair) {
        selectCityFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1495756408")) {
            iSurgeon.surgeon$dispatch("-1495756408", new Object[]{selectCityFragment, addressCityDisplay$Pair});
        } else {
            selectCityFragment.O2(addressCityDisplay$Pair);
            selectCityFragment.a.notifyDataSetChanged();
        }
    }

    public static String F2(SelectCityFragment selectCityFragment, String str) {
        selectCityFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615364549")) {
            return (String) iSurgeon.surgeon$dispatch("-615364549", new Object[]{selectCityFragment, str});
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
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350854796")) {
            iSurgeon.surgeon$dispatch("-350854796", new Object[]{this});
        } else {
            this.l = true;
        }
    }

    public final void H2() {
        List<AddressCityDisplay$Pair> list;
        List children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2035821470")) {
            iSurgeon.surgeon$dispatch("2035821470", new Object[]{this});
            return;
        }
        String str = this.h;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1090281781")) {
            list = (List) iSurgeon2.surgeon$dispatch("1090281781", new Object[]{this, str});
        } else {
            ArrayList arrayList = new ArrayList();
            if (!com.aliexpress.service.utils.x.c(this.g) && !com.aliexpress.service.utils.x.c(str)) {
                String strC = this.k;
                if (com.aliexpress.service.utils.x.c(strC)) {
                    strC = jb0.a.t().c(2, "ADDRESS", android.taobao.windvane.jsbridge.a.a(new StringBuilder(), this.g, "_", str, "_CITY"));
                }
                if (strC != null) {
                    try {
                        int i = ie.a.a;
                        AddressNode addressNode = (AddressNode) JSON.parseObject(strC, AddressNode.class);
                        if (addressNode != null && (children = addressNode.getChildren()) != null) {
                            for (int i2 = 0; i2 < children.size(); i2++) {
                                AddressNode addressNode2 = (AddressNode) children.get(i2);
                                if (addressNode2 != null) {
                                    arrayList.add(new AddressCityDisplay$Pair(addressNode2.getCode(), addressNode2.getName()));
                                }
                            }
                        }
                    } catch (Exception e) {
                        com.aliexpress.service.utils.l.d("SelectCityFragment", e, new Object[0]);
                    }
                }
            }
            list = arrayList;
        }
        this.f = list;
        a aVar = new a(getActivity(), this.f);
        this.a = aVar;
        this.b.setAdapter((ListAdapter) aVar);
        this.b.setOnItemClickListener(new o(this));
        this.c.init(this.b, this.a);
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "23885486")) {
            iSurgeon.surgeon$dispatch("23885486", new Object[]{this});
            return;
        }
        View viewInflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(2131558993, (ViewGroup) null);
        this.b = (ListView) viewInflate.findViewById(2131362883);
        this.c = viewInflate.findViewById(2131362885);
        this.d.removeAllViews();
        this.d.addView(viewInflate);
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1567016643")) {
            iSurgeon.surgeon$dispatch("-1567016643", new Object[]{this});
        } else {
            I2();
            H2();
        }
    }

    public final void K2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-692647700")) {
            iSurgeon.surgeon$dispatch("-692647700", new Object[]{this, str});
        } else {
            this.g = str;
        }
    }

    public final void L2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1563073354")) {
            iSurgeon.surgeon$dispatch("1563073354", new Object[]{this, str});
        } else {
            this.k = str;
        }
    }

    public final void M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1450606089")) {
            iSurgeon.surgeon$dispatch("-1450606089", new Object[]{this, "en_US"});
        }
    }

    public final void N2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "744016178")) {
            iSurgeon.surgeon$dispatch("744016178", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void O2(AddressCityDisplay$Pair addressCityDisplay$Pair) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "263374654")) {
            iSurgeon.surgeon$dispatch("263374654", new Object[]{this, addressCityDisplay$Pair});
        } else if (addressCityDisplay$Pair != null) {
            this.i = addressCityDisplay$Pair.key;
            this.j = addressCityDisplay$Pair.value;
        } else {
            this.i = InitSecurityBridge.BLANK_STRING;
            this.j = InitSecurityBridge.BLANK_STRING;
        }
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "33125354") ? (String) iSurgeon.surgeon$dispatch("33125354", new Object[]{this}) : "SelectCityFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1217921154") ? (String) iSurgeon.surgeon$dispatch("-1217921154", new Object[]{this}) : "CitySelecting";
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611645671")) {
            iSurgeon.surgeon$dispatch("1611645671", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (getSupportToolbar() != null) {
            getSupportToolbar().setTitle(2131890681);
        }
        if (getActivity() != null && (getActivity() instanceof b)) {
            this.m = getActivity();
        }
        try {
            H2();
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-784482612")) {
            iSurgeon.surgeon$dispatch("-784482612", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setHasOptionsMenu(true);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1385148710")) {
            iSurgeon.surgeon$dispatch("-1385148710", new Object[]{this, menu, menuInflater});
        } else {
            super/*androidx.fragment.app.Fragment*/.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934291144")) {
            return (View) iSurgeon.surgeon$dispatch("-934291144", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        this.d = new FrameLayout(getActivity());
        I2();
        return this.d;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2079724300")) {
            iSurgeon.surgeon$dispatch("2079724300", new Object[]{this});
            return;
        }
        if (getActivity() != null) {
            try {
                ((WindowManager) getActivity().getSystemService("window")).removeView(null);
            } catch (Exception unused) {
                com.aliexpress.service.utils.l.c("SelectCountryFragment", "remove overlay occur error", new Object[0]);
            }
        }
        super.onDestroy();
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338830408")) {
            iSurgeon.surgeon$dispatch("-338830408", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super/*tf0.b*/.onHiddenChanged(z);
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862125775")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("862125775", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }
}
