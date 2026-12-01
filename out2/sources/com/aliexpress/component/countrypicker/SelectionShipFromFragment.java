package com.aliexpress.component.countrypicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.felin.core.toolbar.FakeActionBar;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SelectionShipFromFragment extends SelectionFragment implements AdapterView.OnItemClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public FakeActionBar e;
    public int f = 0;

    public class a implements FakeActionBar.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-35279045")) {
                iSurgeon.surgeon$dispatch("-35279045", new Object[]{this});
            } else {
                SelectionShipFromFragment.this.getActivity().onBackPressed();
            }
        }
    }

    public class b extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;
        public final FragmentActivity b;
        public final ArrayList<Country> c;

        public class a {
            public ImageView a;
            public CheckedTextView b;
        }

        public b(FragmentActivity fragmentActivity, ArrayList arrayList) {
            this.b = fragmentActivity;
            this.a = LayoutInflater.from(fragmentActivity);
            this.c = arrayList;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1639392499")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1639392499", new Object[]{this})).intValue();
            }
            ArrayList<Country> arrayList = this.c;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-917726249")) {
                return iSurgeon.surgeon$dispatch("-917726249", new Object[]{this, Integer.valueOf(i)});
            }
            ArrayList<Country> arrayList = this.c;
            if (arrayList != null) {
                return arrayList.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1988373802") ? ((Long) iSurgeon.surgeon$dispatch("1988373802", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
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
            a aVar;
            Country country;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "917670118")) {
                return (View) iSurgeon.surgeon$dispatch("917670118", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            SelectionShipFromFragment selectionShipFromFragment = SelectionShipFromFragment.this;
            if (view == null) {
                view = this.a.inflate(2131559708, (ViewGroup) selectionShipFromFragment.a, false);
                aVar = new a();
                aVar.a = (ImageView) view.findViewById(2131364400);
                aVar.b = (CheckedTextView) view.findViewById(2131363016);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            ArrayList<Country> arrayList = this.c;
            if (arrayList != null && (country = arrayList.get(i)) != null) {
                FragmentActivity fragmentActivity = this.b;
                if (fragmentActivity != null) {
                    aVar.a.setImageResource(ug0.h.a(fragmentActivity, country.getC()));
                }
                aVar.b.setText(country.getN());
            }
            int i2 = selectionShipFromFragment.f;
            if (i2 < 0 || i2 != i) {
                aVar.b.setChecked(false);
                return view;
            }
            aVar.b.setChecked(true);
            return view;
        }
    }

    public final boolean isActivityTranslucentFullScreen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1856657785")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1856657785", new Object[]{this})).booleanValue();
        }
        eg0.b activity = getActivity();
        if (activity instanceof eg0.b) {
            return activity.isActivityTranslucentFullScreen();
        }
        return false;
    }

    @Override // com.aliexpress.component.countrypicker.SelectionFragment
    public final void onActivityCreated(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1000809936")) {
            iSurgeon.surgeon$dispatch("-1000809936", new Object[]{this, bundle});
            return;
        }
        super.onActivityCreated(bundle);
        ArrayList arrayList = (ArrayList) getArguments().getParcelableArrayList(MultiImagePreviewActivity.INTENT_KEY_SELECT_LIST).get(0);
        this.f = getArguments().getInt("selectedIndex", -1);
        this.a.setOnItemClickListener(this);
        this.a.setAdapter((ListAdapter) new b(getActivity(), arrayList));
    }

    @Override // com.aliexpress.component.countrypicker.SelectionFragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2103215551")) {
            return (View) iSurgeon.surgeon$dispatch("-2103215551", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        View viewInflate = layoutInflater.inflate(2131559343, (ViewGroup) null);
        checkFitStatusBarTranslucentPaddingOnInitView(getActivity(), viewInflate);
        ListView listView = (ListView) viewInflate.findViewById(2131364951);
        this.a = listView;
        listView.setChoiceMode(1);
        boolean z = getArguments().getBoolean("isFakeActionBar", false);
        this.e = viewInflate.findViewById(2131363351);
        if (!z) {
            getSherlockActionBar().setTitle(getArguments().getString("title"));
            return viewInflate;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1899020126")) {
            iSurgeon2.surgeon$dispatch("-1899020126", new Object[]{this, 8});
        } else {
            Toolbar supportToolbar = getSupportToolbar();
            if (supportToolbar != null) {
                supportToolbar.setVisibility(8);
            }
        }
        this.e.setVisibility(0);
        this.e.setTitle(2131890807);
        this.e.setIcon(2131232187);
        this.e.setUpClickListener(new a());
        return viewInflate;
    }
}
