package com.aliexpress.android.aesearch.category.module.content.floor.filter;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.widget.combineorder.CombineProgressBar;
import com.aliexpress.android.aesearch.category.usecase.c1;
import com.aliexpress.android.aesearch.category.usecase.e1;
import com.aliexpress.android.aesearch.category.usecase.r;
import com.aliexpress.android.aesearch.category.usecase.s;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.w.counter.signup.components.submitBtmButton.DTO4SubmitBtmButton;
import com.aliexpress.w.counter.signup.components2.submitBtmButton.SubmitButtonWithCheckVH;
import java.util.List;
import java.util.Objects;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e a;

    @NotNull
    public final String b;

    @NotNull
    public final r c;

    @NotNull
    public final f d;

    @NotNull
    public final s e;

    @NotNull
    public final c f;

    @Nullable
    public final CategoryFilterLineView g;

    @NotNull
    public final CategoryFilterFloorHolder$onBind$filterAdapter$1 h;

    @NotNull
    public final q<String, String, JSONObject, l> i;
    public boolean j;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        public a(@NotNull View view) {
            super(view);
            this.a = new iy.a(view);
        }

        @NotNull
        public final iy.a S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1596376965") ? (iy.a) iSurgeon.surgeon$dispatch("1596376965", new Object[]{this}) : this.a;
        }
    }

    public b(@NotNull e eVar, @NotNull String str, @NotNull r rVar, @NotNull f fVar, @NotNull s sVar, @NotNull c cVar, @Nullable CategoryFilterLineView categoryFilterLineView, @NotNull CategoryFilterFloorHolder$onBind$filterAdapter$1 categoryFilterFloorHolder$onBind$filterAdapter$1, @NotNull q qVar) {
        i.f(eVar, "viewModel");
        i.f(str, "categoryId");
        i.f(rVar, "clickUseCase");
        i.f(fVar, "trackReporter");
        i.f(sVar, "positionUseCase");
        i.f(cVar, "sink");
        i.f(qVar, "onRefresh");
        this.a = eVar;
        this.b = str;
        this.c = rVar;
        this.d = fVar;
        this.e = sVar;
        this.f = cVar;
        this.g = categoryFilterLineView;
        this.h = categoryFilterFloorHolder$onBind$filterAdapter$1;
        this.i = qVar;
    }

    public static void p(b bVar, a aVar, hx.d dVar, View view) {
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715212260")) {
            iSurgeon.surgeon$dispatch("-1715212260", new Object[]{bVar, aVar, dVar, view});
            return;
        }
        i.f(aVar, "$holder");
        bVar.u().size();
        if (bVar.j) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1137423628")) {
            iSurgeon2.surgeon$dispatch("-1137423628", new Object[]{bVar, aVar, dVar});
            return;
        }
        int iY = bVar.y(aVar);
        bVar.u().size();
        dVar.o();
        if (iY == -1 || iY >= bVar.u().size()) {
            return;
        }
        hx.d dVar2 = bVar.u().get(iY);
        e eVar = bVar.a;
        boolean zW0 = eVar.W0(iY);
        bVar.d.a(dVar2, iY, bVar.b, eVar.V0().e(), eVar.V0().f());
        c1 c1VarA = bVar.c.a(dVar2, eVar.V0(), zW0);
        Objects.toString(c1VarA);
        boolean z = c1VarA instanceof c1.c;
        c cVar = bVar.f;
        CategoryFilterFloorHolder$onBind$filterAdapter$1 categoryFilterFloorHolder$onBind$filterAdapter$1 = bVar.h;
        if (!z) {
            if (i.a(c1VarA, c1.a.a)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1664998285")) {
                    iSurgeon3.surgeon$dispatch("-1664998285", new Object[]{bVar, Integer.valueOf(iY)});
                    return;
                }
                eVar.Z0(iY);
                bVar.notifyItemChanged(iY);
                categoryFilterFloorHolder$onBind$filterAdapter$1.invoke(Boolean.FALSE);
                bVar.v();
                cVar.a();
                return;
            }
            if (c1VarA instanceof c1.b) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "754000854")) {
                    iSurgeon4.surgeon$dispatch("754000854", new Object[]{bVar, aVar, dVar2});
                    return;
                }
                int iY2 = bVar.y(aVar);
                boolean zQ = dVar2.q();
                boolean z2 = !zQ;
                hx.d dVarA = hx.d.a(dVar2, !zQ ? "true" : "false");
                if (iY2 >= 0 && iY2 < bVar.u().size()) {
                    eVar.Y0(iY2, dVarA);
                }
                int iU0 = eVar.U0();
                if (iU0 >= 0) {
                    eVar.T0();
                    categoryFilterFloorHolder$onBind$filterAdapter$1.invoke(Boolean.FALSE);
                    bVar.v();
                    if (iU0 != iY2) {
                        bVar.notifyItemChanged(iU0);
                    }
                }
                bVar.t(aVar.S(), dVarA, z2);
                bVar.s(aVar.S(), dVarA, z2);
                View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
                i.e(view2, "holder.itemView");
                bVar.q(view2, z2, false);
                bVar.j = true;
                q<String, String, JSONObject, l> qVar = bVar.i;
                if (zQ) {
                    qVar.invoke(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, (Object) null);
                    return;
                } else {
                    qVar.invoke(dVar2.f(), dVar2.d(), dVar2.c());
                    return;
                }
            }
            return;
        }
        View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
        i.e(view3, "holder.itemView");
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1814679753")) {
            iSurgeon5.surgeon$dispatch("1814679753", new Object[]{bVar, view3, dVar2, Integer.valueOf(iY)});
            return;
        }
        int iU1 = eVar.U0();
        eVar.Z0(iY);
        if (iU1 >= 0 && iU1 != iY) {
            bVar.notifyItemChanged(iU1);
        }
        bVar.notifyItemChanged(iY);
        categoryFilterFloorHolder$onBind$filterAdapter$1.invoke(Boolean.TRUE);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "445841636")) {
            iSurgeon6.surgeon$dispatch("445841636", new Object[]{bVar, view3});
        } else {
            CategoryFilterLineView categoryFilterLineView = bVar.g;
            if (categoryFilterLineView != null) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                view3.getGlobalVisibleRect(rect);
                categoryFilterLineView.getGlobalVisibleRect(rect2);
                wt.f.a aVar2 = wt.f.a;
                Context context = view3.getContext();
                i.e(context, "itemView.context");
                int iA = aVar2.a(context, 6.0f);
                int i = rect.left - rect2.left;
                categoryFilterLineView.refreshLine(i, iA, view3.getWidth() + i, view3.getHeight() + iA);
                categoryFilterLineView.setVisibility(0);
            }
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1233228133")) {
            jSONObject = (JSONObject) iSurgeon7.surgeon$dispatch("-1233228133", new Object[]{bVar, view3, dVar2});
        } else {
            ViewParent parent = view3.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            ViewParent parent2 = viewGroup != null ? viewGroup.getParent() : null;
            View view4 = parent2 instanceof View ? (View) parent2 : null;
            Rect rect3 = new Rect();
            if (view4 != null) {
                view4.getGlobalVisibleRect(rect3);
            }
            e1 e1VarA = bVar.e.a(rect3.left, rect3.right, rect3.bottom, com.alibaba.felin.core.popup.a.c(view3).widthPixels, view3.getLayoutDirection() == 1);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectI = dVar2.i();
            if (jSONObjectI != null) {
                jSONObject2.put("rawJson", jSONObjectI);
            }
            JSONObject jSONObjectC = eVar.V0().c();
            if (jSONObjectC != null) {
                jSONObject2.put(AHEWrapperView.TEMPLATE, jSONObjectC);
            }
            JSONObject jSONObjectD = eVar.V0().d();
            if (jSONObjectD != null) {
                jSONObject2.put("globalTrace", jSONObjectD);
            }
            jSONObject2.put("startMargin", Integer.valueOf(e1VarA.a()));
            jSONObject2.put("topMargin", Integer.valueOf(e1VarA.b()));
            jSONObject = jSONObject2;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
        if (jSONObject3 != null) {
            jSONObject3.getString("name");
        }
        jSONObject.containsKey("rawJson");
        cVar.b(jSONObject);
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1652073743") ? ((Integer) iSurgeon.surgeon$dispatch("-1652073743", new Object[]{this})).intValue() : u().size();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:24:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00df  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:36:0x0106  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:39:0x0116  */
    /* JADX WARN: Code duplicated, block: B:43:0x0129  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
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
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        char c;
        char c2;
        char c3;
        ISurgeon iSurgeon;
        TextView textView;
        String str;
        int identifier;
        String str2;
        final hx.d dVar;
        final int i2 = 0;
        final a aVar = (a) viewHolder;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1259329528")) {
            iSurgeon2.surgeon$dispatch("1259329528", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(aVar, "holder");
        hx.d dVar2 = u().get(i);
        boolean zQ = dVar2.q();
        e eVar = this.a;
        boolean zW0 = eVar.W0(i);
        iy.a aVarS = aVar.S();
        t(aVarS, dVar2, zQ);
        View view = ((RecyclerView.ViewHolder) aVar).itemView;
        i.e(view, "holder.itemView");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon3, "1694725095")) {
            c = 2;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                float f = i == getItemCount() - 1 ? 12.0f : 8.0f;
                wt.f.a aVar2 = wt.f.a;
                c2 = 3;
                Context context = view.getContext();
                c3 = 1;
                i.e(context, "itemView.context");
                marginLayoutParams.setMarginEnd(aVar2.a(context, f));
                view.setLayoutParams(marginLayoutParams);
            }
            s(aVarS, dVar2, zQ);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "565800758")) {
                Boolean boolValueOf = Boolean.valueOf(zQ);
                Boolean boolValueOf2 = Boolean.valueOf(zW0);
                Object[] objArr = new Object[5];
                objArr[0] = this;
                objArr[c3] = aVarS;
                objArr[c] = dVar2;
                objArr[c2] = boolValueOf;
                objArr[4] = boolValueOf2;
                iSurgeon.surgeon$dispatch("565800758", objArr);
            } else {
                textView = (TextView) aVarS.b(2131363445);
                if (textView != null) {
                    if (dVar2.o()) {
                        textView.setVisibility(0);
                        if (zW0) {
                            str = "icon_icChevronUp32";
                        } else {
                            str = "icon_icChevronDown32";
                        }
                        identifier = textView.getResources().getIdentifier(str, "string", textView.getContext().getPackageName());
                        if (identifier != 0) {
                            textView.setText(textView.getContext().getString(identifier));
                        }
                        if (zQ) {
                            str2 = CombineProgressBar.END_COLOR;
                        } else {
                            str2 = "#191919";
                        }
                        aVarS.s(2131363445, str2);
                    } else {
                        textView.setVisibility(8);
                    }
                }
            }
            View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
            i.e(view2, "holder.itemView");
            q(view2, zQ, zW0);
            if (eVar.X0(i)) {
                dVar = dVar2;
                this.d.b(dVar, i, this.b, eVar.V0().e(), eVar.V0().f());
            } else {
                dVar = dVar2;
            }
            ((RecyclerView.ViewHolder) aVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.filter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    switch (i2) {
                        case 0:
                            b.p((b) this, (b.a) aVar, (hx.d) dVar, view3);
                            break;
                        default:
                            SubmitButtonWithCheckVH.W((com.aliexpress.w.counter.signup.components2.submitBtmButton.c) this, aVar, (DTO4SubmitBtmButton) dVar, view3);
                            break;
                    }
                }
            });
        }
        c = 2;
        iSurgeon3.surgeon$dispatch("1694725095", new Object[]{this, view, Integer.valueOf(i)});
        c2 = 3;
        c3 = 1;
        s(aVarS, dVar2, zQ);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "565800758")) {
            Boolean boolValueOf3 = Boolean.valueOf(zQ);
            Boolean boolValueOf4 = Boolean.valueOf(zW0);
            Object[] objArr2 = new Object[5];
            objArr2[0] = this;
            objArr2[c3] = aVarS;
            objArr2[c] = dVar2;
            objArr2[c2] = boolValueOf3;
            objArr2[4] = boolValueOf4;
            iSurgeon.surgeon$dispatch("565800758", objArr2);
        } else {
            textView = (TextView) aVarS.b(2131363445);
            if (textView != null) {
                if (dVar2.o()) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    if (zW0) {
                        str = "icon_icChevronUp32";
                    } else {
                        str = "icon_icChevronDown32";
                    }
                    identifier = textView.getResources().getIdentifier(str, "string", textView.getContext().getPackageName());
                    if (identifier != 0) {
                        textView.setText(textView.getContext().getString(identifier));
                    }
                    if (zQ) {
                        str2 = CombineProgressBar.END_COLOR;
                    } else {
                        str2 = "#191919";
                    }
                    aVarS.s(2131363445, str2);
                }
            }
        }
        View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
        i.e(view3, "holder.itemView");
        q(view3, zQ, zW0);
        if (eVar.X0(i)) {
            dVar = dVar2;
            this.d.b(dVar, i, this.b, eVar.V0().e(), eVar.V0().f());
        } else {
            dVar = dVar2;
        }
        ((RecyclerView.ViewHolder) aVar).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.filter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                switch (i2) {
                    case 0:
                        b.p((b) this, (b.a) aVar, (hx.d) dVar, view4);
                        break;
                    default:
                        SubmitButtonWithCheckVH.W((com.aliexpress.w.counter.signup.components2.submitBtmButton.c) this, aVar, (DTO4SubmitBtmButton) dVar, view4);
                        break;
                }
            }
        });
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684054078")) {
            return (a) iSurgeon.surgeon$dispatch("684054078", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559491, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "itemView");
        return new a(viewB);
    }

    public final void q(View view, boolean z, boolean z2) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598219161")) {
            iSurgeon.surgeon$dispatch("598219161", new Object[]{this, view, Boolean.valueOf(z), Boolean.valueOf(z2)});
            return;
        }
        if (!z2) {
            i = z ? 2131231526 : 2131231527;
        }
        view.setBackgroundResource(i);
    }

    public final void s(iy.a aVar, hx.d dVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231034542")) {
            iSurgeon.surgeon$dispatch("-1231034542", new Object[]{this, aVar, dVar, Boolean.valueOf(z)});
            return;
        }
        RemoteImageView remoteImageViewB = aVar.b(2131363447);
        if (remoteImageViewB == null) {
            return;
        }
        if (!dVar.p()) {
            remoteImageViewB.setVisibility(8);
            return;
        }
        remoteImageViewB.setVisibility(0);
        wt.f.a aVar2 = wt.f.a;
        Context context = remoteImageViewB.getContext();
        i.e(context, "icon.context");
        int iA = aVar2.a(context, 16.0f);
        ViewGroup.LayoutParams layoutParams = remoteImageViewB.getLayoutParams();
        layoutParams.width = (dVar.h() * iA) / dVar.g();
        layoutParams.height = iA;
        remoteImageViewB.setLayoutParams(layoutParams);
        remoteImageViewB.load((!z || dVar.j().length() <= 0) ? dVar.e() : dVar.j());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    public final void t(iy.a aVar, hx.d dVar, boolean z) {
        String strM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023431825")) {
            iSurgeon.surgeon$dispatch("-1023431825", new Object[]{this, aVar, dVar, Boolean.valueOf(z)});
            return;
        }
        if (dVar.o() && z) {
            strM = dVar.k();
            if (strM == null) {
                strM = dVar.l();
            } else {
                if (strM.length() <= 0) {
                    strM = null;
                }
                if (strM == null) {
                    strM = dVar.l();
                }
            }
        } else {
            strM = dVar.m();
        }
        aVar.q(2131363448, strM);
        aVar.s(2131363448, z ? CombineProgressBar.END_COLOR : "#191919");
    }

    public final List<hx.d> u() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-139921907") ? (List) iSurgeon.surgeon$dispatch("-139921907", new Object[]{this}) : this.a.V0().b();
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "473591241")) {
            iSurgeon.surgeon$dispatch("473591241", new Object[]{this});
            return;
        }
        CategoryFilterLineView categoryFilterLineView = this.g;
        if (categoryFilterLineView == null) {
            return;
        }
        categoryFilterLineView.setVisibility(8);
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879255296")) {
            iSurgeon.surgeon$dispatch("879255296", new Object[]{this});
            return;
        }
        e eVar = this.a;
        int iU0 = eVar.U0();
        if (iU0 >= 0) {
            eVar.T0();
            notifyItemChanged(iU0);
            invoke(Boolean.FALSE);
        }
        v();
    }

    public final void x() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484353263")) {
            iSurgeon.surgeon$dispatch("-484353263", new Object[]{this});
        } else {
            this.j = false;
        }
    }

    public final int y(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1440352572")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1440352572", new Object[]{this, aVar})).intValue();
        }
        int bindingAdapterPosition = aVar.getBindingAdapterPosition();
        if (bindingAdapterPosition != -1 && bindingAdapterPosition < u().size()) {
            return bindingAdapterPosition;
        }
        if (bindingAdapterPosition >= 0) {
            List<hx.d> listU = u();
            Object objJ = y.J(bindingAdapterPosition, u());
            i.f(listU, "<this>");
            int iIndexOf = listU.indexOf(objJ);
            Integer numValueOf = Integer.valueOf(iIndexOf);
            if (iIndexOf < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return -1;
    }
}
