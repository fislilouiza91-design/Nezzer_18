package com.aliexpress.component.countrypickerv3.weight;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.countrypickerv2.CyPrCtPickerV2ResultParams;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.module.placeorder.engine.data.FlipperItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegionListView extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public ListView a;
    public AlphabetIndexView b;
    public View c;
    public b d;
    public List<c> e;
    public List<c> f;
    public ArrayList g;
    public ArrayList h;
    public ArrayList i;
    public String j;
    public HashMap<String, Object> k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public String p;
    public a q;

    public interface a {
        void a(c cVar, HashMap<String, Object> map);
    }

    public class b extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final LayoutInflater a;
        public ArrayList b;
        public String[] c;

        public class a {
            public TextView a;
            public View b;
            public TextView c;
            public TextView d;
            public View e;
            public RelativeLayout f;
            public ImageView g;
        }

        public b(Context context, ArrayList arrayList) {
            this.a = LayoutInflater.from(context);
            this.b = arrayList;
            b();
        }

        public final void a(ArrayList arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1503168808")) {
                iSurgeon.surgeon$dispatch("-1503168808", new Object[]{this, arrayList});
                return;
            }
            this.b = arrayList;
            b();
            notifyDataSetChanged();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-396470314")) {
                iSurgeon.surgeon$dispatch("-396470314", new Object[]{this});
                return;
            }
            this.c = new String[this.b.size()];
            for (int i = 0; i < this.b.size(); i++) {
                RegionListView regionListView = RegionListView.this;
                if (regionListView.e == null || i >= regionListView.e.size()) {
                    this.c[i] = com.aliexpress.component.countrypickerv3.weight.a.c(((c) this.b.get(i)).getN());
                } else {
                    this.c[i] = "#";
                }
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "763602247") ? ((Integer) iSurgeon.surgeon$dispatch("763602247", new Object[]{this})).intValue() : this.b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1159677") ? iSurgeon.surgeon$dispatch("-1159677", new Object[]{this, Integer.valueOf(i)}) : this.b.get(i);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2127435650") ? ((Long) iSurgeon.surgeon$dispatch("-2127435650", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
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
            final int i2 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "447916306")) {
                return (View) iSurgeon.surgeon$dispatch("447916306", new Object[]{this, Integer.valueOf(i), view, viewGroup});
            }
            if (view == null) {
                view = this.a.inflate(2131558996, (ViewGroup) null);
                aVar = new a();
                aVar.a = (TextView) view.findViewById(2131367047);
                aVar.b = view.findViewById(2131367982);
                aVar.c = (TextView) view.findViewById(2131367231);
                aVar.d = (TextView) view.findViewById(2131367230);
                aVar.e = view.findViewById(2131365702);
                aVar.f = (RelativeLayout) view.findViewById(2131366058);
                aVar.g = (ImageView) view.findViewById(2131364306);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            final c cVar = (c) this.b.get(i);
            RegionListView regionListView = RegionListView.this;
            int size = regionListView.e.size();
            int size2 = regionListView.f.size() + size;
            if (i < size) {
                if (i == 0 && regionListView.n) {
                    aVar.a.setVisibility(0);
                    aVar.b.setVisibility(0);
                    aVar.a.setText("*");
                } else {
                    aVar.a.setVisibility(8);
                    aVar.b.setVisibility(8);
                }
                RegionListView.access$400(regionListView, aVar.c, cVar);
                aVar.g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.g.setVisibility(0);
                    if (aVar.g.getLayoutParams().width == 0) {
                        aVar.g.getLayoutParams().width = com.aliexpress.service.utils.a.a(regionListView.getContext(), 23.0f);
                        ((RelativeLayout.LayoutParams) aVar.g.getLayoutParams()).leftMargin = com.aliexpress.service.utils.a.a(regionListView.getContext(), 16.0f);
                    }
                    aVar.g.setImageResource(cVar.getCountryFlagRes());
                    aVar.g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
            } else if (i >= size2) {
                RegionListView.access$400(regionListView, aVar.c, cVar);
                aVar.g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.g.setVisibility(0);
                    aVar.g.setImageResource(cVar.getCountryFlagRes());
                    aVar.g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
                if (i == size2 && regionListView.n) {
                    aVar.a.setVisibility(0);
                    aVar.b.setVisibility(0);
                    aVar.a.setText("#");
                } else {
                    aVar.a.setVisibility(8);
                    aVar.b.setVisibility(0);
                }
            } else {
                RegionListView.access$400(regionListView, aVar.c, cVar);
                aVar.g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.g.setVisibility(0);
                    aVar.g.setImageResource(cVar.getCountryFlagRes());
                    aVar.g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
                String strC = com.aliexpress.component.countrypickerv3.weight.a.c(cVar.getN());
                int i3 = i - 1;
                if ((!(i3 >= size ? com.aliexpress.component.countrypickerv3.weight.a.c(((c) this.b.get(i3)).getN()) : " ").equals(strC) || i == size) && regionListView.n) {
                    aVar.a.setVisibility(0);
                    aVar.b.setVisibility(0);
                    aVar.a.setText(strC);
                } else {
                    aVar.a.setVisibility(8);
                    aVar.b.setVisibility(0);
                }
            }
            if (regionListView.j == null || !regionListView.j.toUpperCase().equals(cVar.getC().toUpperCase())) {
                aVar.c.setTypeface(null, 0);
                aVar.e.setVisibility(8);
                aVar.c.setTextColor(Color.parseColor("#606472"));
            } else {
                aVar.e.setVisibility(0);
                aVar.c.setTypeface(null, 1);
                aVar.c.setTextColor(Color.parseColor("#191919"));
                regionListView.l = i;
            }
            RegionListView.access$700(regionListView, aVar.c, aVar.d, cVar);
            aVar.f.setOnClickListener(new View.OnClickListener() { // from class: lc0.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i2) {
                        case 0:
                            RegionListView.b bVar = (RegionListView.b) this;
                            RegionListView.c cVar2 = (RegionListView.c) cVar;
                            String c = cVar2.getC();
                            RegionListView regionListView2 = RegionListView.this;
                            regionListView2.j = c;
                            bVar.notifyDataSetChanged();
                            if (regionListView2.q != null) {
                                regionListView2.q.a(cVar2, regionListView2.k);
                            }
                            break;
                        default:
                            xw0.a.a(this, (FlipperItem) cVar, view2);
                            break;
                    }
                }
            });
            return view;
        }
    }

    public static abstract class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public abstract String getC();

        public abstract int getCountryFlagRes();

        public abstract Object getData();

        public int getHighlightLimit() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1491025826")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1491025826", new Object[]{this})).intValue();
            }
            return Integer.MAX_VALUE;
        }

        public abstract String getN();

        public String getSubName() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "631440563")) {
                return (String) iSurgeon.surgeon$dispatch("631440563", new Object[]{this});
            }
            return null;
        }
    }

    public RegionListView(Context context) {
        super(context);
        this.k = new HashMap<>();
        this.l = -1;
        this.m = true;
        this.n = true;
        this.o = false;
        b(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void access$400(RegionListView regionListView, TextView textView, c cVar) {
        ?? spannableString;
        regionListView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1701877280")) {
            iSurgeon.surgeon$dispatch("1701877280", new Object[]{regionListView, textView, cVar});
            return;
        }
        String n = cVar.getN();
        if (!regionListView.o || TextUtils.isEmpty(regionListView.p) || TextUtils.isEmpty(n)) {
            textView.setText(n);
            return;
        }
        String str = regionListView.p;
        int highlightLimit = cVar.getHighlightLimit();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1791193860")) {
            spannableString = (CharSequence) iSurgeon2.surgeon$dispatch("-1791193860", new Object[]{regionListView, n, str, Integer.valueOf(highlightLimit)});
        } else {
            spannableString = new SpannableString(n);
            String lowerCase = n.toLowerCase();
            String lowerCase2 = str.toLowerCase();
            int color = Color.parseColor("#F00633");
            int iIndexOf = lowerCase.indexOf(lowerCase2);
            while (iIndexOf >= 0) {
                int length = str.length() + iIndexOf;
                if (length <= highlightLimit) {
                    spannableString.setSpan(new ForegroundColorSpan(color), iIndexOf, length, 33);
                }
                iIndexOf = lowerCase.indexOf(lowerCase2, length);
            }
        }
        textView.setText((CharSequence) spannableString);
    }

    public static void access$700(RegionListView regionListView, TextView textView, TextView textView2, c cVar) {
        regionListView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1159261926")) {
            iSurgeon.surgeon$dispatch("1159261926", new Object[]{regionListView, textView, textView2, cVar});
            return;
        }
        if (textView2 == null) {
            return;
        }
        String subName = cVar.getSubName();
        if (TextUtils.isEmpty(subName)) {
            textView2.setVisibility(8);
            return;
        }
        textView2.setText(subName);
        textView2.setVisibility(0);
        textView.setTypeface(null, 1);
        textView.setTextColor(Color.parseColor("#191919"));
    }

    public final void a() {
        ArrayList arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "412504499")) {
            iSurgeon.surgeon$dispatch("412504499", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(this.j) || (arrayList = this.i) == null || arrayList.isEmpty()) {
            this.l = -1;
            return;
        }
        if (!this.m) {
            this.l = -1;
            return;
        }
        this.l = -1;
        for (int i = 0; i < this.i.size(); i++) {
            c cVar = (c) this.i.get(i);
            if (cVar != null && this.j.equalsIgnoreCase(cVar.getC())) {
                if (i <= 5) {
                    this.l = i;
                    return;
                } else {
                    this.l = i - 5;
                    return;
                }
            }
        }
    }

    public final void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "227061748")) {
            iSurgeon.surgeon$dispatch("227061748", new Object[]{this, context});
            return;
        }
        LayoutInflater.from(context).inflate(2131558998, (ViewGroup) this, true);
        this.a = (ListView) findViewById(2131362884);
        this.b = (AlphabetIndexView) findViewById(2131362885);
        this.c = findViewById(2131364663);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
    }

    public List<c> getAllRegions() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1000230603") ? (List) iSurgeon.surgeon$dispatch("-1000230603", new Object[]{this}) : this.i;
    }

    public HashMap<String, Object> getPageParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-183487938") ? (HashMap) iSurgeon.surgeon$dispatch("-183487938", new Object[]{this}) : this.k;
    }

    public String getSelectedRegionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1766127380") ? (String) iSurgeon.surgeon$dispatch("-1766127380", new Object[]{this}) : this.j;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141809478")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("141809478", new Object[]{this})).booleanValue();
        }
        ArrayList arrayList = this.h;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public void setAutoSelection(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455390133")) {
            iSurgeon.surgeon$dispatch("-1455390133", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m = z;
        }
    }

    public void setOnRegionItemClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549920146")) {
            iSurgeon.surgeon$dispatch("-1549920146", new Object[]{this, aVar});
        } else {
            this.q = aVar;
        }
    }

    public void setPageParams(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746836668")) {
            iSurgeon.surgeon$dispatch("-746836668", new Object[]{this, map});
        } else {
            this.k = map;
        }
    }

    public void setRegionData(List<c> list, List<c> list2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1109826680")) {
            iSurgeon.surgeon$dispatch("-1109826680", new Object[]{this, list, list2});
        } else {
            setRegionData(list, list2, false);
        }
    }

    public void setSearchKeyword(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029592879")) {
            iSurgeon.surgeon$dispatch("1029592879", new Object[]{this, str});
        } else {
            this.p = str;
        }
    }

    public void setSelectedRegionCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042619506")) {
            iSurgeon.surgeon$dispatch("1042619506", new Object[]{this, str});
            return;
        }
        this.j = str;
        b bVar = this.d;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
        a();
        int i = this.l;
        if (i >= 0) {
            this.a.setSelection(i);
        }
    }

    public void setShowAlphabetIndex(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122455504")) {
            iSurgeon.surgeon$dispatch("2122455504", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        this.n = z;
        AlphabetIndexView alphabetIndexView = this.b;
        if (alphabetIndexView != null) {
            alphabetIndexView.setVisibility(z ? 0 : 8);
        }
    }

    public void setRegionData(List<c> list, List<c> list2, boolean z) {
        AlphabetIndexView alphabetIndexView;
        ArrayList arrayList;
        AlphabetIndexView alphabetIndexView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44842932")) {
            iSurgeon.surgeon$dispatch("-44842932", new Object[]{this, list, list2, Boolean.valueOf(z)});
            return;
        }
        this.o = z;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.e = list;
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        this.f = list2;
        this.g = new ArrayList();
        List<c> list3 = this.f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "464684914")) {
            iSurgeon2.surgeon$dispatch("464684914", new Object[]{this, list3});
        } else if (list3 != null && !list3.isEmpty()) {
            Iterator<c> it = list3.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next != null && CyPrCtPickerV2ResultParams.TYPE_OTHER.equalsIgnoreCase(next.getN())) {
                    this.g.add(next);
                    it.remove();
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (c cVar : list3) {
                if (cVar != null && !TextUtils.isEmpty(cVar.getN())) {
                    String strC = com.aliexpress.component.countrypickerv3.weight.a.c(cVar.getN());
                    if (!linkedHashMap.containsKey(strC)) {
                        linkedHashMap.put(strC, new ArrayList());
                    }
                    ((List) linkedHashMap.get(strC)).add(cVar);
                }
            }
            list3.clear();
            Iterator it2 = linkedHashMap.values().iterator();
            while (it2.hasNext()) {
                list3.addAll((List) it2.next());
            }
        }
        this.h.clear();
        this.h.addAll(this.e);
        this.h.addAll(this.f);
        this.h.addAll(this.g);
        ArrayList arrayList2 = new ArrayList(this.h);
        this.i = arrayList2;
        b bVar = this.d;
        if (bVar == null) {
            b bVar2 = new b(getContext(), this.i);
            this.d = bVar2;
            this.a.setAdapter((ListAdapter) bVar2);
            this.a.setSmoothScrollbarEnabled(true);
        } else {
            bVar.a(arrayList2);
        }
        a();
        this.a.setSelection(this.l);
        if (this.n) {
            com.aliexpress.component.countrypickerv3.weight.a.e(this.b, this.a, this.i, this.e, this.g);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1557029813")) {
            iSurgeon3.surgeon$dispatch("-1557029813", new Object[]{this});
            return;
        }
        if (this.c != null) {
            if (this.o && ((arrayList = this.i) == null || arrayList.isEmpty())) {
                this.c.setVisibility(0);
                this.a.setVisibility(8);
                if (!this.n || (alphabetIndexView2 = this.b) == null) {
                    return;
                }
                alphabetIndexView2.setVisibility(8);
                return;
            }
            this.c.setVisibility(8);
            this.a.setVisibility(0);
            if (!this.n || (alphabetIndexView = this.b) == null) {
                return;
            }
            alphabetIndexView.setVisibility(0);
        }
    }

    public RegionListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new HashMap<>();
        this.l = -1;
        this.m = true;
        this.n = true;
        this.o = false;
        b(context);
    }

    public RegionListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = new HashMap<>();
        this.l = -1;
        this.m = true;
        this.n = true;
        this.o = false;
        b(context);
    }
}
