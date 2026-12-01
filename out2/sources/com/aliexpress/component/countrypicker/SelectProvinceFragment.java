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
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.framework.api.pojo.AddressNode;
import com.aliexpress.framework.api.pojo.AddressNodesResult;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectProvinceFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public a a;
    public ListView b;
    public String[] c;
    public String d;
    public String e;
    public String f;
    public List<com.aliexpress.component.countrypicker.a> g;
    public String h;
    public MaterialDesignQuickScroller i;
    public FrameLayout j;
    public boolean k = false;
    public b l;

    public class a extends BaseAdapter implements com.alibaba.felin.core.quickscroll.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;
        public final List<com.aliexpress.component.countrypicker.a> b;

        /* JADX INFO: renamed from: com.aliexpress.component.countrypicker.SelectProvinceFragment$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0088a implements View.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ com.aliexpress.component.countrypicker.a a;

            public ViewOnClickListenerC0088a(com.aliexpress.component.countrypicker.a aVar) {
                this.a = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1175274535")) {
                    iSurgeon.surgeon$dispatch("1175274535", new Object[]{this, view});
                    return;
                }
                SelectProvinceFragment selectProvinceFragment = SelectProvinceFragment.this;
                b bVar = selectProvinceFragment.l;
                com.aliexpress.component.countrypicker.a aVar = this.a;
                if (bVar != null) {
                    bVar.onProvinceSelected(aVar);
                }
                if (selectProvinceFragment.k) {
                    SelectProvinceFragment.E2(selectProvinceFragment, aVar);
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
            SelectProvinceFragment.this.c = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                String str = ((com.aliexpress.component.countrypicker.a) list.get(i)).c;
                str = com.aliexpress.service.utils.x.c(str) ? ((com.aliexpress.component.countrypicker.a) list.get(i)).b : str;
                int i2 = i - 1;
                if (i2 >= 0 && com.aliexpress.service.utils.x.c(((com.aliexpress.component.countrypicker.a) list.get(i2)).c)) {
                    String str2 = ((com.aliexpress.component.countrypicker.a) list.get(i2)).b;
                }
                SelectProvinceFragment.this.c[i] = SelectProvinceFragment.F2(SelectProvinceFragment.this, str.substring(0, 1));
            }
        }

        public final int a(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1001213198") ? ((Integer) iSurgeon.surgeon$dispatch("1001213198", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : i;
        }

        public final String b(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1937712494") ? (String) iSurgeon.surgeon$dispatch("-1937712494", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : SelectProvinceFragment.this.c[i];
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1453336989") ? ((Integer) iSurgeon.surgeon$dispatch("1453336989", new Object[]{this})).intValue() : this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-202620819") ? iSurgeon.surgeon$dispatch("-202620819", new Object[]{this, Integer.valueOf(i)}) : this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-717312172") ? ((Long) iSurgeon.surgeon$dispatch("-717312172", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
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
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-979491716")) {
                return (View) iSurgeon.surgeon$dispatch("-979491716", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131558995, (ViewGroup) null);
                bVar = new b();
                bVar.a = (TextView) view.findViewById(2131367047);
                bVar.b = (TextView) view.findViewById(2131367982);
                bVar.c = (TextView) view.findViewById(2131367231);
                bVar.d = (ImageView) view.findViewById(2131365702);
                bVar.e = (RelativeLayout) view.findViewById(2131366058);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            List<com.aliexpress.component.countrypicker.a> list = this.b;
            com.aliexpress.component.countrypicker.a aVar = list.get(i);
            String str4 = aVar.c;
            if (com.aliexpress.service.utils.x.c(str4)) {
                str4 = aVar.b;
            }
            int i2 = i - 1;
            if (i2 >= 0) {
                str = list.get(i2).c;
                if (com.aliexpress.service.utils.x.c(str)) {
                    str = list.get(i2).b;
                }
            } else {
                str = InitSecurityBridge.BLANK_STRING;
            }
            bVar.a.setText(str4.substring(0, 1));
            bVar.c.setText(str4);
            String strSubstring = str4.substring(0, 1);
            SelectProvinceFragment selectProvinceFragment = SelectProvinceFragment.this;
            String strF2 = SelectProvinceFragment.F2(selectProvinceFragment, strSubstring);
            if ((i2 >= 0 ? SelectProvinceFragment.F2(selectProvinceFragment, str.substring(0, 1)) : " ").equals(strF2)) {
                bVar.a.setVisibility(8);
                bVar.b.setVisibility(8);
            } else {
                bVar.a.setVisibility(0);
                bVar.b.setVisibility(0);
                bVar.a.setText(strF2);
            }
            String str5 = selectProvinceFragment.e;
            if ((str5 == null || (str3 = aVar.a) == null || !str5.equals(str3)) && (!com.aliexpress.service.utils.x.c(selectProvinceFragment.e) || com.aliexpress.service.utils.x.c(selectProvinceFragment.f) || (str2 = aVar.c) == null || !selectProvinceFragment.f.equalsIgnoreCase(str2))) {
                bVar.d.setVisibility(8);
            } else {
                bVar.d.setVisibility(0);
            }
            bVar.e.setOnClickListener(new ViewOnClickListenerC0088a(aVar));
            return view;
        }
    }

    public interface b {
        void onProvinceSelected(com.aliexpress.component.countrypicker.a aVar);
    }

    public static void E2(SelectProvinceFragment selectProvinceFragment, com.aliexpress.component.countrypicker.a aVar) {
        selectProvinceFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580589769")) {
            iSurgeon.surgeon$dispatch("-580589769", new Object[]{selectProvinceFragment, aVar});
        } else {
            selectProvinceFragment.M2(aVar);
            selectProvinceFragment.a.notifyDataSetChanged();
        }
    }

    public static String F2(SelectProvinceFragment selectProvinceFragment, String str) {
        selectProvinceFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931785216")) {
            return (String) iSurgeon.surgeon$dispatch("1931785216", new Object[]{selectProvinceFragment, str});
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
        if (InstrumentAPI.support(iSurgeon, "471170831")) {
            iSurgeon.surgeon$dispatch("471170831", new Object[]{this});
        } else {
            this.k = true;
        }
    }

    public final void H2() {
        List<com.aliexpress.component.countrypicker.a> list;
        ArrayList result;
        List children;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-320672925")) {
            iSurgeon.surgeon$dispatch("-320672925", new Object[]{this});
            return;
        }
        String str = this.d;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-617529515")) {
            list = (List) iSurgeon2.surgeon$dispatch("-617529515", new Object[]{this, str});
        } else {
            ArrayList arrayList = new ArrayList();
            if (!com.aliexpress.service.utils.x.c(str)) {
                LanguageUtil.getAppLanguage();
                String strC = this.h;
                if (com.aliexpress.service.utils.x.c(strC)) {
                    strC = jb0.a.t().c(2, "ADDRESS", str + "_PROVINCE");
                }
                if (strC != null) {
                    try {
                        int i = ie.a.a;
                        AddressNodesResult addressNodesResult = (AddressNodesResult) JSON.parseObject(strC, AddressNodesResult.class);
                        if (addressNodesResult != null && (result = addressNodesResult.getResult()) != null && result.size() > 0 && (children = ((AddressNode) result.get(0)).getChildren()) != null) {
                            for (int i2 = 0; i2 < children.size(); i2++) {
                                AddressNode addressNode = (AddressNode) children.get(i2);
                                if (addressNode != null) {
                                    arrayList.add(new com.aliexpress.component.countrypicker.a(addressNode.getCode(), addressNode.getName()));
                                }
                            }
                        }
                    } catch (Exception e) {
                        com.aliexpress.service.utils.l.d("SelectProvinceFragment", e, new Object[0]);
                    }
                }
            }
            list = arrayList;
        }
        this.g = list;
        a aVar = new a(getActivity(), this.g);
        this.a = aVar;
        this.b.setAdapter((ListAdapter) aVar);
        this.b.setOnItemClickListener(new s(this));
        this.i.init(this.b, this.a);
    }

    public final void I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582716169")) {
            iSurgeon.surgeon$dispatch("1582716169", new Object[]{this});
            return;
        }
        View viewInflate = ((LayoutInflater) getActivity().getSystemService("layout_inflater")).inflate(2131558993, (ViewGroup) null);
        this.b = (ListView) viewInflate.findViewById(2131362883);
        this.i = viewInflate.findViewById(2131362885);
        this.j.removeAllViews();
        this.j.addView(viewInflate);
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371456258")) {
            iSurgeon.surgeon$dispatch("371456258", new Object[]{this});
        } else {
            I2();
            H2();
        }
    }

    public final void K2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "680674887")) {
            iSurgeon.surgeon$dispatch("680674887", new Object[]{this, str});
        } else {
            this.d = str;
        }
    }

    public final void L2(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1909868315")) {
            iSurgeon.surgeon$dispatch("-1909868315", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void M2(com.aliexpress.component.countrypicker.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "143235204")) {
            iSurgeon.surgeon$dispatch("143235204", new Object[]{this, aVar});
        } else if (aVar != null) {
            this.e = aVar.a;
            this.f = aVar.c;
        } else {
            this.e = InitSecurityBridge.BLANK_STRING;
            this.f = InitSecurityBridge.BLANK_STRING;
        }
    }

    public final String getFragmentName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406447941") ? (String) iSurgeon.surgeon$dispatch("1406447941", new Object[]{this}) : "SelectProvinceFragment";
    }

    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "490194905") ? (String) iSurgeon.surgeon$dispatch("490194905", new Object[]{this}) : "ProvinceSelecting";
    }

    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1392059710")) {
            iSurgeon.surgeon$dispatch("-1392059710", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        if (getSupportToolbar() != null) {
            getSupportToolbar().setTitle(2131890321);
        }
        if (getActivity() != null && (getActivity() instanceof b)) {
            this.l = getActivity();
        }
        try {
            H2();
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("SelectProvinceFragment", e, new Object[0]);
        }
    }

    public final void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1071491951")) {
            iSurgeon.surgeon$dispatch("-1071491951", new Object[]{this, bundle});
        } else {
            super.onCreate(bundle);
            setHasOptionsMenu(true);
        }
    }

    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896126241")) {
            iSurgeon.surgeon$dispatch("-1896126241", new Object[]{this, menu, menuInflater});
        } else {
            super/*androidx.fragment.app.Fragment*/.onCreateOptionsMenu(menu, menuInflater);
            menu.clear();
        }
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-601223597")) {
            return (View) iSurgeon.surgeon$dispatch("-601223597", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        super/*androidx.fragment.app.Fragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        this.j = new FrameLayout(getActivity());
        I2();
        return this.j;
    }

    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136132079")) {
            iSurgeon.surgeon$dispatch("-1136132079", new Object[]{this});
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
        if (InstrumentAPI.support(iSurgeon, "1548562195")) {
            iSurgeon.surgeon$dispatch("1548562195", new Object[]{this, Boolean.valueOf(z)});
        } else {
            super/*tf0.b*/.onHiddenChanged(z);
        }
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1780610134")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1780610134", new Object[]{this, menuItem})).booleanValue();
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getActivity().onBackPressed();
        return true;
    }
}
