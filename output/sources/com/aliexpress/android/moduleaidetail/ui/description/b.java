package com.aliexpress.android.moduleaidetail.ui.description;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ArrayList f21296a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AIGuideView$bind$clickAction$1 f21297b;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final LinearLayout f21298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ImageView f21299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final TextView f21300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public String f21301d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public String f21302e;

        public a(@NotNull LinearLayout linearLayout, @NotNull ImageView imageView, @NotNull TextView textView) {
            super(linearLayout);
            this.f21298a = linearLayout;
            this.f21299b = imageView;
            this.f21300c = textView;
        }

        @NotNull
        public final ImageView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1603598398") ? (ImageView) iSurgeon.surgeon$dispatch("1603598398", new Object[]{this}) : this.f21299b;
        }

        @NotNull
        public final LinearLayout T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "203135173") ? (LinearLayout) iSurgeon.surgeon$dispatch("203135173", new Object[]{this}) : this.f21298a;
        }

        @NotNull
        public final TextView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1001230334") ? (TextView) iSurgeon.surgeon$dispatch("-1001230334", new Object[]{this}) : this.f21300c;
        }

        public final boolean V(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-948269593") ? ((Boolean) iSurgeon.surgeon$dispatch("-948269593", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(this.f21301d, str);
        }

        public final boolean W(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-149230227")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-149230227", new Object[]{this, str})).booleanValue();
            }
            String str2 = this.f21302e;
            return str2 != null && kotlin.jvm.internal.i.a(str2, str);
        }

        public final void X(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1182650636")) {
                iSurgeon.surgeon$dispatch("1182650636", new Object[]{this, str});
            } else {
                this.f21302e = str;
            }
        }

        public final void Y(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-469850222")) {
                iSurgeon.surgeon$dispatch("-469850222", new Object[]{this, str});
            } else {
                this.f21301d = str;
            }
        }
    }

    public static void p(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076407951")) {
            iSurgeon.surgeon$dispatch("2076407951", new Object[]{bVar, view});
            return;
        }
        AIGuideView$bind$clickAction$1 aIGuideView$bind$clickAction$1 = bVar.f21297b;
        if (aIGuideView$bind$clickAction$1 != null) {
            aIGuideView$bind$clickAction$1.invoke();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095997499") ? ((Integer) iSurgeon.surgeon$dispatch("-1095997499", new Object[]{this})).intValue() : this.f21296a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        int i13 = 0;
        a holder = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352069009")) {
            iSurgeon.surgeon$dispatch("-352069009", new Object[]{this, holder, Integer.valueOf(i12)});
            return;
        }
        kotlin.jvm.internal.i.f(holder, "holder");
        JSONObject jSONObject = (JSONObject) this.f21296a.get(i12);
        String string = jSONObject.getString("rawText");
        String string2 = jSONObject.getString("icon");
        holder.Y(string2);
        int iQ = q(holder.T(), 33);
        int iQ2 = q(holder.T(), 4);
        if (d.b(string)) {
            holder.U().setVisibility(0);
            holder.U().setText(string);
        } else {
            holder.U().setVisibility(8);
            holder.U().setText("");
        }
        holder.T().setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.a(this, i13));
        if (!d.a(string2)) {
            holder.S().setVisibility(8);
            s(holder.U(), 0);
            holder.X(null);
        } else if (holder.W(string2)) {
            holder.S().setVisibility(0);
            s(holder.U(), iQ2);
        } else {
            holder.S().setVisibility(8);
            s(holder.U(), 0);
            te.g.n().q(holder.S(), RequestParams.p().O0(string2).S0(iQ).P(iQ).t0(new c(holder, string2, this, iQ2)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025571033")) {
            return (a) iSurgeon.surgeon$dispatch("-2025571033", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        View viewB = c8.a.b(2131558682, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.d(viewB, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewB;
        ImageView iconView = (ImageView) linearLayout.findViewById(2131364083);
        TextView tv2 = (TextView) linearLayout.findViewById(2131367038);
        kotlin.jvm.internal.i.e(iconView, "iconView");
        kotlin.jvm.internal.i.e(tv2, "tv");
        return new a(linearLayout, iconView, tv2);
    }

    public final int q(LinearLayout linearLayout, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415681075") ? ((Integer) iSurgeon.surgeon$dispatch("-415681075", new Object[]{this, linearLayout, Integer.valueOf(i12)})).intValue() : (int) (i12 * linearLayout.getResources().getDisplayMetrics().density);
    }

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
    public final void s(TextView textView, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525935813")) {
            iSurgeon.surgeon$dispatch("1525935813", new Object[]{this, textView, Integer.valueOf(i12)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginStart(i12);
        textView.setLayoutParams(marginLayoutParams);
    }

    public final void t(@Nullable AIGuideView$bind$clickAction$1 aIGuideView$bind$clickAction$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923783317")) {
            iSurgeon.surgeon$dispatch("-923783317", new Object[]{this, aIGuideView$bind$clickAction$1});
        } else {
            this.f21297b = aIGuideView$bind$clickAction$1;
        }
    }

    public final void u(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139432845")) {
            iSurgeon.surgeon$dispatch("1139432845", new Object[]{this, jSONArray});
            return;
        }
        ArrayList arrayList = this.f21296a;
        arrayList.clear();
        int size = jSONArray.size();
        for (int i12 = 0; i12 < size; i12++) {
            Object obj = jSONArray.get(i12);
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject != null) {
                arrayList.add(jSONObject);
            }
        }
        notifyDataSetChanged();
    }
}
