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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.module.cart.widget.DXCartOutOfLimitDialogFragment;
import com.aliexpress.module.onboard.ui.push.PushPermissionFragment;
import com.aliexpress.sky.user.ui.fragments.SkyDetainUserDialogFragmentV2;
import com.aliexpress.sky.user.widgets.SkyEditTextForPhone;
import com.aliexpress.w.library.widget.AliExpressWalletActionBar;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a = new ArrayList();

    @Nullable
    public AIGuideView$bind$clickAction$1 b;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final LinearLayout a;

        @NotNull
        public final ImageView b;

        @NotNull
        public final TextView c;

        @Nullable
        public String d;

        @Nullable
        public String e;

        public a(@NotNull LinearLayout linearLayout, @NotNull ImageView imageView, @NotNull TextView textView) {
            super(linearLayout);
            this.a = linearLayout;
            this.b = imageView;
            this.c = textView;
        }

        @NotNull
        public final ImageView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1603598398") ? (ImageView) iSurgeon.surgeon$dispatch("1603598398", new Object[]{this}) : this.b;
        }

        @NotNull
        public final LinearLayout T() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "203135173") ? (LinearLayout) iSurgeon.surgeon$dispatch("203135173", new Object[]{this}) : this.a;
        }

        @NotNull
        public final TextView U() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1001230334") ? (TextView) iSurgeon.surgeon$dispatch("-1001230334", new Object[]{this}) : this.c;
        }

        public final boolean V(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-948269593") ? ((Boolean) iSurgeon.surgeon$dispatch("-948269593", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(this.d, str);
        }

        public final boolean W(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-149230227")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-149230227", new Object[]{this, str})).booleanValue();
            }
            String str2 = this.e;
            return str2 != null && kotlin.jvm.internal.i.a(str2, str);
        }

        public final void X(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1182650636")) {
                iSurgeon.surgeon$dispatch("1182650636", new Object[]{this, str});
            } else {
                this.e = str;
            }
        }

        public final void Y(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-469850222")) {
                iSurgeon.surgeon$dispatch("-469850222", new Object[]{this, str});
            } else {
                this.d = str;
            }
        }
    }

    public static void p(b bVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2076407951")) {
            iSurgeon.surgeon$dispatch("2076407951", new Object[]{bVar, view});
            return;
        }
        AIGuideView$bind$clickAction$1 aIGuideView$bind$clickAction$1 = bVar.b;
        if (aIGuideView$bind$clickAction$1 != null) {
            aIGuideView$bind$clickAction$1.invoke();
        }
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1095997499") ? ((Integer) iSurgeon.surgeon$dispatch("-1095997499", new Object[]{this})).intValue() : this.a.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final int i2 = 0;
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352069009")) {
            iSurgeon.surgeon$dispatch("-352069009", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "holder");
        JSONObject jSONObject = (JSONObject) this.a.get(i);
        String string = jSONObject.getString("rawText");
        String string2 = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_ICON);
        aVar.Y(string2);
        int iQ = q(aVar.T(), 33);
        int iQ2 = q(aVar.T(), 4);
        if (d.b(string)) {
            aVar.U().setVisibility(0);
            aVar.U().setText(string);
        } else {
            aVar.U().setVisibility(8);
            aVar.U().setText(InitSecurityBridge.BLANK_STRING);
        }
        aVar.T().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaidetail.ui.description.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        b.p((b) this, view);
                        break;
                    case 1:
                        DXCartOutOfLimitDialogFragment.G2((DXCartOutOfLimitDialogFragment) this, view);
                        break;
                    case 2:
                        SkyEditTextForPhone.c((SkyEditTextForPhone) this, view);
                        break;
                    case 3:
                        AliExpressWalletActionBar.a(view, (kv1.a) this);
                        break;
                    case 4:
                        SkyDetainUserDialogFragmentV2.F2((SkyDetainUserDialogFragmentV2) this, view);
                        break;
                    case 5:
                        PushPermissionFragment pushPermissionFragment = (PushPermissionFragment) this;
                        pushPermissionFragment.G2("3");
                        aj1.j.c(pushPermissionFragment.getPage(), "refuse_click", pushPermissionFragment.getKvMap());
                        com.alibaba.aliexpresshd.push.permission.b bVar = com.alibaba.aliexpresshd.push.permission.b.a;
                        if (!bVar.b(pushPermissionFragment.requireActivity())) {
                            pushPermissionFragment.F2();
                        } else {
                            bVar.d(pushPermissionFragment.requireActivity());
                        }
                        break;
                    default:
                        zg.d.G2((zg.d) this, view);
                        break;
                }
            }
        });
        if (!d.a(string2)) {
            aVar.S().setVisibility(8);
            s(aVar.U(), 0);
            aVar.X(null);
        } else if (aVar.W(string2)) {
            aVar.S().setVisibility(0);
            s(aVar.U(), iQ2);
        } else {
            aVar.S().setVisibility(8);
            s(aVar.U(), 0);
            te.g.n().q(aVar.S(), RequestParams.p().O0(string2).S0(iQ).P(iQ).t0(new c(aVar, string2, this, iQ2)));
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2025571033")) {
            return (a) iSurgeon.surgeon$dispatch("-2025571033", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131558682, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.d(viewB, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewB;
        ImageView imageView = (ImageView) linearLayout.findViewById(2131364083);
        TextView textView = (TextView) linearLayout.findViewById(2131367038);
        kotlin.jvm.internal.i.e(imageView, "iconView");
        kotlin.jvm.internal.i.e(textView, "tv");
        return new a(linearLayout, imageView, textView);
    }

    public final int q(LinearLayout linearLayout, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-415681075") ? ((Integer) iSurgeon.surgeon$dispatch("-415681075", new Object[]{this, linearLayout, Integer.valueOf(i)})).intValue() : (int) (i * linearLayout.getResources().getDisplayMetrics().density);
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
    public final void s(TextView textView, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1525935813")) {
            iSurgeon.surgeon$dispatch("1525935813", new Object[]{this, textView, Integer.valueOf(i)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMarginStart(i);
        textView.setLayoutParams(marginLayoutParams);
    }

    public final void t(@Nullable AIGuideView$bind$clickAction$1 aIGuideView$bind$clickAction$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-923783317")) {
            iSurgeon.surgeon$dispatch("-923783317", new Object[]{this, aIGuideView$bind$clickAction$1});
        } else {
            this.b = aIGuideView$bind$clickAction$1;
        }
    }

    public final void u(@NotNull JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139432845")) {
            iSurgeon.surgeon$dispatch("1139432845", new Object[]{this, jSONArray});
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            Object obj = jSONArray.get(i);
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            if (jSONObject != null) {
                arrayList.add(jSONObject);
            }
        }
        notifyDataSetChanged();
    }
}
