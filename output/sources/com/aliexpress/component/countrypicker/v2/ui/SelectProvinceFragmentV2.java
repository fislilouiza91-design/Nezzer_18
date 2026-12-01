package com.aliexpress.component.countrypicker.v2.ui;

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
import com.alibaba.felin.core.quickscroll.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectProvinceFragmentV2 extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f25976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListView f25977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f25978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f25979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<com.aliexpress.component.countrypicker.a> f25982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f25983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MaterialDesignQuickScroller f25984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public FrameLayout f25985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25986k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f25987l;

    public class a extends BaseAdapter implements c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f25988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<com.aliexpress.component.countrypicker.a> f25989b;

        /* JADX INFO: renamed from: com.aliexpress.component.countrypicker.v2.ui.SelectProvinceFragmentV2$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0221a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.aliexpress.component.countrypicker.a f25991a;

            public ViewOnClickListenerC0221a(com.aliexpress.component.countrypicker.a aVar) {
                this.f25991a = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "898336099")) {
                    iSurgeon.surgeon$dispatch("898336099", new Object[]{this, view});
                    return;
                }
                SelectProvinceFragmentV2 selectProvinceFragmentV2 = SelectProvinceFragmentV2.this;
                b bVar = selectProvinceFragmentV2.f25987l;
                com.aliexpress.component.countrypicker.a aVar = this.f25991a;
                if (bVar != null) {
                    bVar.onProvinceSelected(aVar);
                }
                if (selectProvinceFragmentV2.f25986k) {
                    SelectProvinceFragmentV2.E2(selectProvinceFragmentV2, aVar);
                }
            }
        }

        public class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public TextView f25993a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public TextView f25994b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public TextView f25995c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public ImageView f25996d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public RelativeLayout f25997e;
        }

        public a(FragmentActivity fragmentActivity, List list) {
            this.f25988a = LayoutInflater.from(fragmentActivity);
            this.f25989b = list;
            SelectProvinceFragmentV2.this.f25978c = new String[list.size()];
            for (int i12 = 0; i12 < list.size(); i12++) {
                String str = ((com.aliexpress.component.countrypicker.a) list.get(i12)).f25921c;
                str = x.c(str) ? ((com.aliexpress.component.countrypicker.a) list.get(i12)).f25920b : str;
                int i13 = i12 - 1;
                if (i13 >= 0 && x.c(((com.aliexpress.component.countrypicker.a) list.get(i13)).f25921c)) {
                    String str2 = ((com.aliexpress.component.countrypicker.a) list.get(i13)).f25920b;
                }
                SelectProvinceFragmentV2.this.f25978c[i12] = SelectProvinceFragmentV2.F2(SelectProvinceFragmentV2.this, str.substring(0, 1));
            }
        }

        @Override // com.alibaba.felin.core.quickscroll.c
        public final int a(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1708033966") ? ((Integer) iSurgeon.surgeon$dispatch("-1708033966", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue() : i12;
        }

        @Override // com.alibaba.felin.core.quickscroll.c
        public final String b(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1290158798") ? (String) iSurgeon.surgeon$dispatch("1290158798", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)}) : SelectProvinceFragmentV2.this.f25978c[i12];
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1686528217") ? ((Integer) iSurgeon.surgeon$dispatch("1686528217", new Object[]{this})).intValue() : this.f25989b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "411822257") ? iSurgeon.surgeon$dispatch("411822257", new Object[]{this, Integer.valueOf(i12)}) : this.f25989b.get(i12);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "41158544") ? ((Long) iSurgeon.surgeon$dispatch("41158544", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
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
        public final View getView(int i12, View view, ViewGroup viewGroup) {
            b bVar;
            String str;
            String str2;
            String str3;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1242920640")) {
                return (View) iSurgeon.surgeon$dispatch("1242920640", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
            }
            if (view == null) {
                view = this.f25988a.inflate(2131558995, (ViewGroup) null);
                bVar = new b();
                bVar.f25993a = (TextView) view.findViewById(2131367047);
                bVar.f25994b = (TextView) view.findViewById(2131367982);
                bVar.f25995c = (TextView) view.findViewById(2131367231);
                bVar.f25996d = (ImageView) view.findViewById(2131365702);
                bVar.f25997e = (RelativeLayout) view.findViewById(2131366058);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            List<com.aliexpress.component.countrypicker.a> list = this.f25989b;
            com.aliexpress.component.countrypicker.a aVar = list.get(i12);
            String str4 = aVar.f25921c;
            if (x.c(str4)) {
                str4 = aVar.f25920b;
            }
            int i13 = i12 - 1;
            if (i13 >= 0) {
                str = list.get(i13).f25921c;
                if (x.c(str)) {
                    str = list.get(i13).f25920b;
                }
            } else {
                str = "";
            }
            bVar.f25993a.setText(str4.substring(0, 1));
            bVar.f25995c.setText(str4);
            String strSubstring = str4.substring(0, 1);
            SelectProvinceFragmentV2 selectProvinceFragmentV2 = SelectProvinceFragmentV2.this;
            String strF2 = SelectProvinceFragmentV2.F2(selectProvinceFragmentV2, strSubstring);
            if ((i13 >= 0 ? SelectProvinceFragmentV2.F2(selectProvinceFragmentV2, str.substring(0, 1)) : " ").equals(strF2)) {
                bVar.f25993a.setVisibility(8);
                bVar.f25994b.setVisibility(8);
            } else {
                bVar.f25993a.setVisibility(0);
                bVar.f25994b.setVisibility(0);
                bVar.f25993a.setText(strF2);
            }
            String str5 = selectProvinceFragmentV2.f25980e;
            if ((str5 == null || (str3 = aVar.f25919a) == null || !str5.equals(str3)) && (!x.c(selectProvinceFragmentV2.f25980e) || x.c(selectProvinceFragmentV2.f25981f) || (str2 = aVar.f25921c) == null || !selectProvinceFragmentV2.f25981f.equalsIgnoreCase(str2))) {
                bVar.f25996d.setVisibility(8);
            } else {
                bVar.f25996d.setVisibility(0);
            }
            bVar.f25997e.setOnClickListener(new ViewOnClickListenerC0221a(aVar));
            return view;
        }
    }

    public interface b {
        void onProvinceSelected(com.aliexpress.component.countrypicker.a aVar);
    }

    public static void E2(SelectProvinceFragmentV2 selectProvinceFragmentV2, com.aliexpress.component.countrypicker.a aVar) {
        selectProvinceFragmentV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1195477381")) {
            iSurgeon.surgeon$dispatch("-1195477381", new Object[]{selectProvinceFragmentV2, aVar});
        } else {
            selectProvinceFragmentV2.M2(aVar);
            selectProvinceFragmentV2.f25976a.notifyDataSetChanged();
        }
    }

    public static String F2(SelectProvinceFragmentV2 selectProvinceFragmentV2, String str) {
        selectProvinceFragmentV2.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-293905596")) {
            return (String) iSurgeon.surgeon$dispatch("-293905596", new Object[]{selectProvinceFragmentV2, str});
        }
        if (str == null || str.trim().length() == 0) {
            return "#";
        }
        char cCharAt = str.trim().substring(0, 1).charAt(0);
        if (!Pattern.compile("^\\w+$", 64).matcher(cCharAt + "").matches()) {
            return "#";
        }
        return (cCharAt + "").toUpperCase(Locale.getDefault());
    }

    public final void G2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1229641547")) {
            iSurgeon.surgeon$dispatch("1229641547", new Object[]{this});
        } else {
            this.f25986k = true;
        }
    }

    public final void H2() {
        List<com.aliexpress.component.countrypicker.a> list;
        List<AddressNode> children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401397927")) {
            iSurgeon.surgeon$dispatch("1401397927", new Object[]{this});
            return;
        }
        String str = this.f25979d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1928626833")) {
            list = (List) iSurgeon2.surgeon$dispatch("1928626833", new Object[]{this, str});
        } else {
            ArrayList arrayList = new ArrayList();
            if (!x.c(str)) {
                LanguageUtil.getAppLanguage();
                String str2 = this.f25983h;
                if (str2 != null) {
                    try {
                        int i12 = ie.a.f55925a;
                        AddressNode addressNode = (AddressNode) JSON.parseObject(str2, AddressNode.class);
                        if (addressNode != null && (children = addressNode.getChildren()) != null) {
                            for (int i13 = 0; i13 < children.size(); i13++) {
                                AddressNode addressNode2 = children.get(i13);
                                if (addressNode2 != null) {
                                    arrayList.add(new com.aliexpress.component.countrypicker.a(addressNode2.getCode(), addressNode2.getName()));
                                }
                            }
                        }
                    } catch (Exception e12) {
                        l.d("SelectProvinceFragmentV2", e12, new Object[0]);
                    }
                }
            }
            list = arrayList;
        }
        this.f25982g = list;
        a aVar = new a(getActivity(), this.f25982g);
        this.f25976a = aVar;
        this.f25977b.setAdapter((ListAdapter) aVar);
        this.f25977b.setOnItemClickListener(new com.aliexpress.component.countrypicker.v2.ui.a(this));
        this.f25984i.init(this.f25977b, this.f25976a);
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091549765")) {
            iSurgeon.surgeon$dispatch("2091549765", new Object[]{this});
            return;
        }
        View viewInflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(2131558993, (ViewGroup) null);
        this.f25977b = (ListView) viewInflate.findViewById(2131362883);
        this.f25984i = (MaterialDesignQuickScroller) viewInflate.findViewById(2131362885);
        this.f25985j.removeAllViews();
        this.f25985j.addView(viewInflate);
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2093527110")) {
            iSurgeon.surgeon$dispatch("2093527110", new Object[]{this});
        } else {
            I2();
            H2();
        }
    }

    public final void K2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1683718531")) {
            iSurgeon.surgeon$dispatch("1683718531", new Object[]{this, str});
        } else {
            this.f25979d = str;
        }
    }

    public final void L2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1151397599")) {
            iSurgeon.surgeon$dispatch("-1151397599", new Object[]{this, str});
        } else {
            this.f25983h = str;
        }
    }

    public final void M2(com.aliexpress.component.countrypicker.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929319736")) {
            iSurgeon.surgeon$dispatch("-1929319736", new Object[]{this, aVar});
        } else if (aVar != null) {
            this.f25980e = aVar.f25919a;
            this.f25981f = aVar.f25921c;
        } else {
            this.f25980e = "";
            this.f25981f = "";
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment
    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1885475711") ? (String) iSurgeon.surgeon$dispatch("-1885475711", new Object[]{this}) : "SelectProvinceFragmentV2";
    }

    @Override // tf0.b, ke.e
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723386133") ? (String) iSurgeon.surgeon$dispatch("723386133", new Object[]{this}) : "ProvinceSelecting";
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "520624126")) {
            iSurgeon.surgeon$dispatch("520624126", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (getSupportToolbar() != null) {
            getSupportToolbar().setTitle(2131890321);
        }
        if (getActivity() != null && (getActivity() instanceof b)) {
            this.f25987l = (b) getActivity();
        }
        try {
            H2();
        } catch (Exception e12) {
            l.d("SelectProvinceFragmentV2", e12, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966263765")) {
            iSurgeon.surgeon$dispatch("966263765", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setHasOptionsMenu(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442284835")) {
            iSurgeon.surgeon$dispatch("1442284835", new Object[]{this, menu, menuInflater});
        } else {
            super.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440333169")) {
            return (View) iSurgeon.surgeon$dispatch("-440333169", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f25985j = new FrameLayout(getActivity());
        I2();
        return this.f25985j;
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, u51.c, u51.b, androidx.fragment.app.Fragment
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752807509")) {
            iSurgeon.surgeon$dispatch("1752807509", new Object[]{this});
            return;
        }
        if (getActivity() != null) {
            try {
                ((WindowManager) getActivity().getSystemService(AKPopConfig.ATTACH_MODE_WINDOW)).removeView(null);
            } catch (Exception unused) {
                l.c("SelectCountryFragment", "remove overlay occur error", new Object[0]);
            }
        }
        super.onDestroy();
    }

    @Override // tf0.b, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923558479")) {
            iSurgeon.surgeon$dispatch("923558479", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            super.onHiddenChanged(z12);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicFragment, tf0.b, androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2057548570")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2057548570", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }
}
