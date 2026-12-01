package hc0;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv2.AREA_LEVEL;
import com.aliexpress.component.countrypickerv2.AreaInfoListFragment;
import com.aliexpress.component.countrypickerv2.HierarchyNode;
import com.aliexpress.framework.api.pojo.AddressNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.TypeCastException;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends BaseAdapter implements com.alibaba.felin.core.quickscroll.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LayoutInflater a;
    public final ArrayList b;
    public final ArrayList c;
    public HierarchyNode d;
    public AreaInfoListFragment.d e;
    public AREA_LEVEL f;

    /* JADX INFO: renamed from: hc0.a$a, reason: collision with other inner class name */
    public static final class C0133a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        public TextView a;

        @Nullable
        public TextView b;

        @Nullable
        public TextView c;

        @Nullable
        public ImageView d;

        @Nullable
        public RelativeLayout e;
        public int f;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1295832313") ? ((Integer) iSurgeon.surgeon$dispatch("1295832313", new Object[]{this})).intValue() : this.f;
        }

        @Nullable
        public final ImageView b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-218558455") ? (ImageView) iSurgeon.surgeon$dispatch("-218558455", new Object[]{this}) : this.d;
        }

        @Nullable
        public final RelativeLayout c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1257224114") ? (RelativeLayout) iSurgeon.surgeon$dispatch("-1257224114", new Object[]{this}) : this.e;
        }

        @Nullable
        public final TextView d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "235063362") ? (TextView) iSurgeon.surgeon$dispatch("235063362", new Object[]{this}) : this.a;
        }

        @Nullable
        public final TextView e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-601668392") ? (TextView) iSurgeon.surgeon$dispatch("-601668392", new Object[]{this}) : this.c;
        }

        @Nullable
        public final TextView f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1906100754") ? (TextView) iSurgeon.surgeon$dispatch("1906100754", new Object[]{this}) : this.b;
        }

        public final void g(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1868088887")) {
                iSurgeon.surgeon$dispatch("-1868088887", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.f = i;
            }
        }

        public final void h(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1668374315")) {
                iSurgeon.surgeon$dispatch("-1668374315", new Object[]{this, imageView});
            } else {
                this.d = imageView;
            }
        }

        public final void i(@Nullable RelativeLayout relativeLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-166373586")) {
                iSurgeon.surgeon$dispatch("-166373586", new Object[]{this, relativeLayout});
            } else {
                this.e = relativeLayout;
            }
        }

        public final void j(@Nullable TextView textView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1005332670")) {
                iSurgeon.surgeon$dispatch("-1005332670", new Object[]{this, textView});
            } else {
                this.a = textView;
            }
        }

        public final void k(@Nullable TextView textView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-810475156")) {
                iSurgeon.surgeon$dispatch("-810475156", new Object[]{this, textView});
            } else {
                this.c = textView;
            }
        }

        public final void l(@Nullable TextView textView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "650094962")) {
                iSurgeon.surgeon$dispatch("650094962", new Object[]{this, textView});
            } else {
                this.b = textView;
            }
        }
    }

    public static final class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ C0133a a;
        public final /* synthetic */ a b;

        public b(C0133a c0133a, a aVar) {
            this.a = c0133a;
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AREA_LEVEL area_level;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1606405614")) {
                iSurgeon.surgeon$dispatch("-1606405614", new Object[]{this, view});
                return;
            }
            a aVar = this.b;
            AreaInfoListFragment.d dVar = aVar.e;
            if (dVar == null || (area_level = aVar.f) == null) {
                return;
            }
            dVar.a(aVar.getItem(this.a.a()), area_level);
        }
    }

    public a(@NotNull FragmentActivity fragmentActivity) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivity);
        kotlin.jvm.internal.i.b(layoutInflaterFrom, "LayoutInflater.from(context)");
        this.a = layoutInflaterFrom;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final int a(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1332175229") ? ((Integer) iSurgeon.surgeon$dispatch("-1332175229", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).intValue() : i;
    }

    @Nullable
    public final String b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1780528509") ? (String) iSurgeon.surgeon$dispatch("1780528509", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)}) : (String) this.c.get(i);
    }

    @Override // android.widget.Adapter
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final AddressNode getItem(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-508931711") ? (AddressNode) iSurgeon.surgeon$dispatch("-508931711", new Object[]{this, Integer.valueOf(i)}) : (AddressNode) this.b.get(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void d(@NotNull List<? extends AddressNode> list) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115423805")) {
            iSurgeon.surgeon$dispatch("-115423805", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.b;
        arrayList.clear();
        arrayList.addAll(list);
        ArrayList arrayList2 = this.c;
        arrayList2.clear();
        Iterator<? extends AddressNode> it = list.iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            String upperCase = "#";
            if (!TextUtils.isEmpty(name)) {
                if (name == null) {
                    kotlin.jvm.internal.i.m();
                    throw null;
                }
                String strSubstring = name.substring(0, 1);
                kotlin.jvm.internal.i.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "965553584")) {
                    upperCase = (String) iSurgeon2.surgeon$dispatch("965553584", new Object[]{this, strSubstring});
                } else if (w.X(strSubstring).toString().length() == 0) {
                    continue;
                } else {
                    int length = strSubstring.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = strSubstring.charAt(!z ? i : length) <= ' ';
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    String strC = ah1.e.c(length, 1, i, strSubstring);
                    if (strC == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring2 = strC.substring(0, 1);
                    kotlin.jvm.internal.i.b(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    char cCharAt = strSubstring2.charAt(0);
                    if (Pattern.compile("^\\w+$", 64).matcher(String.valueOf(cCharAt) + InitSecurityBridge.BLANK_STRING).matches()) {
                        String str = String.valueOf(cCharAt) + InitSecurityBridge.BLANK_STRING;
                        Locale locale = Locale.getDefault();
                        kotlin.jvm.internal.i.b(locale, "Locale.getDefault()");
                        if (str == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        upperCase = str.toUpperCase(locale);
                        kotlin.jvm.internal.i.b(upperCase, "(this as java.lang.String).toUpperCase(locale)");
                    } else {
                        continue;
                    }
                }
            }
            arrayList2.add(upperCase);
        }
        notifyDataSetChanged();
    }

    public final void e(@NotNull AREA_LEVEL area_level) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896236103")) {
            iSurgeon.surgeon$dispatch("1896236103", new Object[]{this, area_level});
        } else {
            this.f = area_level;
        }
    }

    public final void f(@NotNull AreaInfoListFragment.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972181765")) {
            iSurgeon.surgeon$dispatch("-972181765", new Object[]{this, dVar});
        } else {
            kotlin.jvm.internal.i.g(dVar, "onItemClickListener");
            this.e = dVar;
        }
    }

    public final void g(@Nullable HierarchyNode hierarchyNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853409765")) {
            iSurgeon.surgeon$dispatch("853409765", new Object[]{this, hierarchyNode});
            return;
        }
        HierarchyNode hierarchyNode2 = this.d;
        if (hierarchyNode2 == null || hierarchyNode == null || !TextUtils.equals(hierarchyNode2.getCode(), hierarchyNode.getCode())) {
            if (this.d == null && hierarchyNode == null) {
                return;
            }
            this.d = hierarchyNode;
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-604426424") ? ((Integer) iSurgeon.surgeon$dispatch("-604426424", new Object[]{this})).intValue() : this.b.size();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1751971391") ? ((Long) iSurgeon.surgeon$dispatch("1751971391", new Object[]{this, Integer.valueOf(i)})).longValue() : i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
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
    @Override // android.widget.Adapter
    @NotNull
    public final View getView(int i, @Nullable View view, @Nullable ViewGroup viewGroup) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1825033905")) {
            return (View) iSurgeon.surgeon$dispatch("1825033905", new Object[]{this, Integer.valueOf(i), view, viewGroup});
        }
        if (view == null) {
            view = this.a.inflate(2131558997, viewGroup, false);
            C0133a c0133a = new C0133a();
            if (view == null) {
                kotlin.jvm.internal.i.m();
                throw null;
            }
            view.setTag(c0133a);
            View viewFindViewById = view.findViewById(2131367047);
            if (viewFindViewById == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            c0133a.j((TextView) viewFindViewById);
            View viewFindViewById2 = view.findViewById(2131367982);
            if (viewFindViewById2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            c0133a.l((TextView) viewFindViewById2);
            View viewFindViewById3 = view.findViewById(2131367231);
            if (viewFindViewById3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            c0133a.k((TextView) viewFindViewById3);
            c0133a.h((ImageView) view.findViewById(2131365702));
            View viewFindViewById4 = view.findViewById(2131366058);
            if (viewFindViewById4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.RelativeLayout");
            }
            c0133a.i((RelativeLayout) viewFindViewById4);
            TextView textViewF = c0133a.f();
            if (textViewF != null) {
                textViewF.setVisibility(0);
            }
            TextView textViewD = c0133a.d();
            if (textViewD != null) {
                textViewD.setVisibility(8);
            }
            RelativeLayout relativeLayoutC = c0133a.c();
            if (relativeLayoutC != null) {
                relativeLayoutC.setOnClickListener(new b(c0133a, this));
            }
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.aliexpress.component.countrypickerv2.AreaListAdapter.ViewHolder");
        }
        C0133a c0133a2 = (C0133a) tag;
        c0133a2.g(i);
        AddressNode item = getItem(i);
        TextView textViewE = c0133a2.e();
        if (textViewE != null) {
            textViewE.setText(item.name);
        }
        HierarchyNode hierarchyNode = this.d;
        if (hierarchyNode == null) {
            ImageView imageViewB = c0133a2.b();
            if (imageViewB != null) {
                imageViewB.setVisibility(8);
            }
        } else if (TextUtils.equals(hierarchyNode.getCode(), item.code)) {
            ImageView imageViewB2 = c0133a2.b();
            if (imageViewB2 != null) {
                imageViewB2.setVisibility(0);
                return view;
            }
        } else {
            ImageView imageViewB3 = c0133a2.b();
            if (imageViewB3 != null) {
                imageViewB3.setVisibility(8);
                return view;
            }
        }
        return view;
    }
}
