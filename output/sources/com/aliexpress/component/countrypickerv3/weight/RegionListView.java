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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class RegionListView extends RelativeLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ListView f26159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AlphabetIndexView f26160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f26161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f26162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<c> f26163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<c> f26164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f26165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f26166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f26167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f26168j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap<String, Object> f26169k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26170l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26171m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26172n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26173o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f26174p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public a f26175q;

    public interface a {
        void a(c cVar, HashMap<String, Object> map);
    }

    public class b extends BaseAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LayoutInflater f26176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f26177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String[] f26178c;

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public TextView f26180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public View f26181b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public TextView f26182c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public TextView f26183d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public View f26184e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public RelativeLayout f26185f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public ImageView f26186g;
        }

        public b(Context context, ArrayList arrayList) {
            this.f26176a = LayoutInflater.from(context);
            this.f26177b = arrayList;
            b();
        }

        public final void a(ArrayList arrayList) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1503168808")) {
                iSurgeon.surgeon$dispatch("-1503168808", new Object[]{this, arrayList});
                return;
            }
            this.f26177b = arrayList;
            b();
            notifyDataSetChanged();
        }

        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-396470314")) {
                iSurgeon.surgeon$dispatch("-396470314", new Object[]{this});
                return;
            }
            this.f26178c = new String[this.f26177b.size()];
            for (int i12 = 0; i12 < this.f26177b.size(); i12++) {
                RegionListView regionListView = RegionListView.this;
                if (regionListView.f26163e == null || i12 >= regionListView.f26163e.size()) {
                    this.f26178c[i12] = com.aliexpress.component.countrypickerv3.weight.a.c(((c) this.f26177b.get(i12)).getN());
                } else {
                    this.f26178c[i12] = "#";
                }
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "763602247") ? ((Integer) iSurgeon.surgeon$dispatch("763602247", new Object[]{this})).intValue() : this.f26177b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1159677") ? iSurgeon.surgeon$dispatch("-1159677", new Object[]{this, Integer.valueOf(i12)}) : this.f26177b.get(i12);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2127435650") ? ((Long) iSurgeon.surgeon$dispatch("-2127435650", new Object[]{this, Integer.valueOf(i12)})).longValue() : i12;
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
            a aVar;
            int i13 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "447916306")) {
                return (View) iSurgeon.surgeon$dispatch("447916306", new Object[]{this, Integer.valueOf(i12), view, viewGroup});
            }
            if (view == null) {
                view = this.f26176a.inflate(2131558996, (ViewGroup) null);
                aVar = new a();
                aVar.f26180a = (TextView) view.findViewById(2131367047);
                aVar.f26181b = view.findViewById(2131367982);
                aVar.f26182c = (TextView) view.findViewById(2131367231);
                aVar.f26183d = (TextView) view.findViewById(2131367230);
                aVar.f26184e = view.findViewById(2131365702);
                aVar.f26185f = (RelativeLayout) view.findViewById(2131366058);
                aVar.f26186g = (ImageView) view.findViewById(2131364306);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            c cVar = (c) this.f26177b.get(i12);
            RegionListView regionListView = RegionListView.this;
            int size = regionListView.f26163e.size();
            int size2 = regionListView.f26164f.size() + size;
            if (i12 < size) {
                if (i12 == 0 && regionListView.f26172n) {
                    aVar.f26180a.setVisibility(0);
                    aVar.f26181b.setVisibility(0);
                    aVar.f26180a.setText("*");
                } else {
                    aVar.f26180a.setVisibility(8);
                    aVar.f26181b.setVisibility(8);
                }
                RegionListView.access$400(regionListView, aVar.f26182c, cVar);
                aVar.f26186g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.f26186g.setVisibility(0);
                    if (aVar.f26186g.getLayoutParams().width == 0) {
                        aVar.f26186g.getLayoutParams().width = com.aliexpress.service.utils.a.a(regionListView.getContext(), 23.0f);
                        ((RelativeLayout.LayoutParams) aVar.f26186g.getLayoutParams()).leftMargin = com.aliexpress.service.utils.a.a(regionListView.getContext(), 16.0f);
                    }
                    aVar.f26186g.setImageResource(cVar.getCountryFlagRes());
                    aVar.f26186g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
            } else if (i12 >= size2) {
                RegionListView.access$400(regionListView, aVar.f26182c, cVar);
                aVar.f26186g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.f26186g.setVisibility(0);
                    aVar.f26186g.setImageResource(cVar.getCountryFlagRes());
                    aVar.f26186g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
                if (i12 == size2 && regionListView.f26172n) {
                    aVar.f26180a.setVisibility(0);
                    aVar.f26181b.setVisibility(0);
                    aVar.f26180a.setText("#");
                } else {
                    aVar.f26180a.setVisibility(8);
                    aVar.f26181b.setVisibility(0);
                }
            } else {
                RegionListView.access$400(regionListView, aVar.f26182c, cVar);
                aVar.f26186g.setVisibility(8);
                if (cVar.getCountryFlagRes() != 0) {
                    aVar.f26186g.setVisibility(0);
                    aVar.f26186g.setImageResource(cVar.getCountryFlagRes());
                    aVar.f26186g.setBackgroundColor(ContextCompat.b(regionListView.getContext(), 2131100312));
                }
                String strC = com.aliexpress.component.countrypickerv3.weight.a.c(cVar.getN());
                int i14 = i12 - 1;
                if ((!(i14 >= size ? com.aliexpress.component.countrypickerv3.weight.a.c(((c) this.f26177b.get(i14)).getN()) : " ").equals(strC) || i12 == size) && regionListView.f26172n) {
                    aVar.f26180a.setVisibility(0);
                    aVar.f26181b.setVisibility(0);
                    aVar.f26180a.setText(strC);
                } else {
                    aVar.f26180a.setVisibility(8);
                    aVar.f26181b.setVisibility(0);
                }
            }
            if (regionListView.f26168j == null || !regionListView.f26168j.toUpperCase().equals(cVar.getC().toUpperCase())) {
                aVar.f26182c.setTypeface(null, 0);
                aVar.f26184e.setVisibility(8);
                aVar.f26182c.setTextColor(Color.parseColor("#606472"));
            } else {
                aVar.f26184e.setVisibility(0);
                aVar.f26182c.setTypeface(null, 1);
                aVar.f26182c.setTextColor(Color.parseColor("#191919"));
                regionListView.f26170l = i12;
            }
            RegionListView.access$700(regionListView, aVar.f26182c, aVar.f26183d, cVar);
            aVar.f26185f.setOnClickListener(new lc0.c(this, cVar, i13));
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
        this.f26169k = new HashMap<>();
        this.f26170l = -1;
        this.f26171m = true;
        this.f26172n = true;
        this.f26173o = false;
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
        String n12 = cVar.getN();
        if (!regionListView.f26173o || TextUtils.isEmpty(regionListView.f26174p) || TextUtils.isEmpty(n12)) {
            textView.setText(n12);
            return;
        }
        String str = regionListView.f26174p;
        int highlightLimit = cVar.getHighlightLimit();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1791193860")) {
            spannableString = (CharSequence) iSurgeon2.surgeon$dispatch("-1791193860", new Object[]{regionListView, n12, str, Integer.valueOf(highlightLimit)});
        } else {
            spannableString = new SpannableString(n12);
            String lowerCase = n12.toLowerCase();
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
        if (TextUtils.isEmpty(this.f26168j) || (arrayList = this.f26167i) == null || arrayList.isEmpty()) {
            this.f26170l = -1;
            return;
        }
        if (!this.f26171m) {
            this.f26170l = -1;
            return;
        }
        this.f26170l = -1;
        for (int i12 = 0; i12 < this.f26167i.size(); i12++) {
            c cVar = (c) this.f26167i.get(i12);
            if (cVar != null && this.f26168j.equalsIgnoreCase(cVar.getC())) {
                if (i12 <= 5) {
                    this.f26170l = i12;
                    return;
                } else {
                    this.f26170l = i12 - 5;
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
        this.f26159a = (ListView) findViewById(2131362884);
        this.f26160b = (AlphabetIndexView) findViewById(2131362885);
        this.f26161c = findViewById(2131364663);
        this.f26163e = new ArrayList();
        this.f26164f = new ArrayList();
        this.f26165g = new ArrayList();
        this.f26166h = new ArrayList();
        this.f26167i = new ArrayList();
    }

    public List<c> getAllRegions() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1000230603") ? (List) iSurgeon.surgeon$dispatch("-1000230603", new Object[]{this}) : this.f26167i;
    }

    public HashMap<String, Object> getPageParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-183487938") ? (HashMap) iSurgeon.surgeon$dispatch("-183487938", new Object[]{this}) : this.f26169k;
    }

    public String getSelectedRegionCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1766127380") ? (String) iSurgeon.surgeon$dispatch("-1766127380", new Object[]{this}) : this.f26168j;
    }

    public boolean hasData() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141809478")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("141809478", new Object[]{this})).booleanValue();
        }
        ArrayList arrayList = this.f26166h;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public void setAutoSelection(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1455390133")) {
            iSurgeon.surgeon$dispatch("-1455390133", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f26171m = z12;
        }
    }

    public void setOnRegionItemClickListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1549920146")) {
            iSurgeon.surgeon$dispatch("-1549920146", new Object[]{this, aVar});
        } else {
            this.f26175q = aVar;
        }
    }

    public void setPageParams(HashMap<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746836668")) {
            iSurgeon.surgeon$dispatch("-746836668", new Object[]{this, map});
        } else {
            this.f26169k = map;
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
            this.f26174p = str;
        }
    }

    public void setSelectedRegionCode(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1042619506")) {
            iSurgeon.surgeon$dispatch("1042619506", new Object[]{this, str});
            return;
        }
        this.f26168j = str;
        b bVar = this.f26162d;
        if (bVar != null) {
            bVar.notifyDataSetChanged();
        }
        a();
        int i12 = this.f26170l;
        if (i12 >= 0) {
            this.f26159a.setSelection(i12);
        }
    }

    public void setShowAlphabetIndex(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122455504")) {
            iSurgeon.surgeon$dispatch("2122455504", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f26172n = z12;
        AlphabetIndexView alphabetIndexView = this.f26160b;
        if (alphabetIndexView != null) {
            alphabetIndexView.setVisibility(z12 ? 0 : 8);
        }
    }

    public void setRegionData(List<c> list, List<c> list2, boolean z12) {
        AlphabetIndexView alphabetIndexView;
        ArrayList arrayList;
        AlphabetIndexView alphabetIndexView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44842932")) {
            iSurgeon.surgeon$dispatch("-44842932", new Object[]{this, list, list2, Boolean.valueOf(z12)});
            return;
        }
        this.f26173o = z12;
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f26163e = list;
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        this.f26164f = list2;
        this.f26165g = new ArrayList();
        List<c> list3 = this.f26164f;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "464684914")) {
            iSurgeon2.surgeon$dispatch("464684914", new Object[]{this, list3});
        } else if (list3 != null && !list3.isEmpty()) {
            Iterator<c> it = list3.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next != null && CyPrCtPickerV2ResultParams.TYPE_OTHER.equalsIgnoreCase(next.getN())) {
                    this.f26165g.add(next);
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
        this.f26166h.clear();
        this.f26166h.addAll(this.f26163e);
        this.f26166h.addAll(this.f26164f);
        this.f26166h.addAll(this.f26165g);
        ArrayList arrayList2 = new ArrayList(this.f26166h);
        this.f26167i = arrayList2;
        b bVar = this.f26162d;
        if (bVar == null) {
            b bVar2 = new b(getContext(), this.f26167i);
            this.f26162d = bVar2;
            this.f26159a.setAdapter((ListAdapter) bVar2);
            this.f26159a.setSmoothScrollbarEnabled(true);
        } else {
            bVar.a(arrayList2);
        }
        a();
        this.f26159a.setSelection(this.f26170l);
        if (this.f26172n) {
            com.aliexpress.component.countrypickerv3.weight.a.e(this.f26160b, this.f26159a, this.f26167i, this.f26163e, this.f26165g);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1557029813")) {
            iSurgeon3.surgeon$dispatch("-1557029813", new Object[]{this});
            return;
        }
        if (this.f26161c != null) {
            if (this.f26173o && ((arrayList = this.f26167i) == null || arrayList.isEmpty())) {
                this.f26161c.setVisibility(0);
                this.f26159a.setVisibility(8);
                if (!this.f26172n || (alphabetIndexView2 = this.f26160b) == null) {
                    return;
                }
                alphabetIndexView2.setVisibility(8);
                return;
            }
            this.f26161c.setVisibility(8);
            this.f26159a.setVisibility(0);
            if (!this.f26172n || (alphabetIndexView = this.f26160b) == null) {
                return;
            }
            alphabetIndexView.setVisibility(0);
        }
    }

    public RegionListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26169k = new HashMap<>();
        this.f26170l = -1;
        this.f26171m = true;
        this.f26172n = true;
        this.f26173o = false;
        b(context);
    }

    public RegionListView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f26169k = new HashMap<>();
        this.f26170l = -1;
        this.f26171m = true;
        this.f26172n = true;
        this.f26173o = false;
        b(context);
    }
}
