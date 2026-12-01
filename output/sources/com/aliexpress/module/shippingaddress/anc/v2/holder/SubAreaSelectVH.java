package com.aliexpress.module.shippingaddress.anc.v2.holder;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.p004lifecycle.f0;
import androidx.p004lifecycle.x;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.module.shippingaddress.form.component.utils.TipMode;
import com.aliexpress.module.shippingaddress.form.component.vm.AddressBaseUltronFloorVM;
import com.taobao.android.ultron.common.model.IDMComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/module/shippingaddress/anc/v2/holder/SubAreaSelectVH;", "Lcom/aliexpress/module/shippingaddress/anc/v2/holder/AddressBaseVH;", "Lcom/aliexpress/module/shippingaddress/anc/v2/vm/c;", "a", "b", "c", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class SubAreaSelectVH extends AddressBaseVH<com.aliexpress.module.shippingaddress.anc.v2.vm.c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EditText f35647o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f35648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f35649q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final SubAreaSelectVH$focusAction$1 f35650r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f35651s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f35652t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f35653u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public static final a f35646w = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public static final kotlin.e f35645v = kotlin.f.b(new kv1.a<String>() { // from class: com.aliexpress.module.shippingaddress.anc.v2.holder.SubAreaSelectVH$Companion$NAME$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // kv1.a
        @NotNull
        public final String invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "725150961") ? (String) iSurgeon.surgeon$dispatch("725150961", new Object[]{this}) : "addr_sub_area_select_v1";
        }
    });

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1929567717") ? (String) iSurgeon.surgeon$dispatch("-1929567717", new Object[]{this}) : (String) SubAreaSelectVH.f35645v.getValue();
        }
    }

    public static final class b extends com.aliexpress.module.shippingaddress.anc.v2.holder.a<com.aliexpress.module.shippingaddress.anc.v2.vm.c> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.module.shippingaddress.anc.v2.holder.a
        @NotNull
        public final View s(@NotNull ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1186128613") ? (View) iSurgeon.surgeon$dispatch("1186128613", new Object[]{this, viewGroup}) : com.alibaba.aliexpress.android.search.widget.j.a(2131560691, viewGroup, viewGroup, "LayoutInflater.from(pare…      false\n            )", false);
        }

        @Override // com.aliexpress.module.shippingaddress.anc.v2.holder.a
        @NotNull
        public final ANCHolder<com.aliexpress.module.shippingaddress.anc.v2.vm.c> t(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1750193327")) {
                return (ANCHolder) iSurgeon.surgeon$dispatch("1750193327", new Object[]{this, view});
            }
            SubAreaSelectVH subAreaSelectVH = new SubAreaSelectVH(view);
            View viewFindViewById = view.findViewById(2131363202);
            kotlin.jvm.internal.i.e(viewFindViewById, "parent.findViewById(R.id.edit_content)");
            subAreaSelectVH.p0((EditText) viewFindViewById);
            View viewFindViewById2 = view.findViewById(2131362542);
            kotlin.jvm.internal.i.e(viewFindViewById2, "parent.findViewById(R.id.btn_search)");
            subAreaSelectVH.o0(viewFindViewById2);
            View viewFindViewById3 = view.findViewById(2131368377);
            kotlin.jvm.internal.i.e(viewFindViewById3, "parent.findViewById(R.id.view_input_container)");
            subAreaSelectVH.r0(viewFindViewById3);
            SubAreaSelectVH.l0(subAreaSelectVH);
            return subAreaSelectVH;
        }
    }

    public static final class c extends f01.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ke0.a f35654d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull ke0.a serviceManager) {
            super(SubAreaSelectVH.f35646w.a(), 4);
            kotlin.jvm.internal.i.f(serviceManager, "serviceManager");
            this.f35654d = serviceManager;
        }

        @Override // f01.a
        public final lt.d c(IDMComponent iDMComponent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "381279395")) {
                return (com.aliexpress.module.shippingaddress.anc.v2.vm.c) iSurgeon.surgeon$dispatch("381279395", new Object[]{this, iDMComponent});
            }
            com.aliexpress.module.shippingaddress.anc.v2.vm.c cVar = new com.aliexpress.module.shippingaddress.anc.v2.vm.c(iDMComponent, this.f35654d);
            cVar.N0();
            return cVar;
        }
    }

    public static final class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f35656b;

        public d(View view) {
            this.f35656b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2022690591")) {
                iSurgeon.surgeon$dispatch("2022690591", new Object[]{this, view});
                return;
            }
            com.aliexpress.module.shippingaddress.anc.v2.vm.c cVarV = SubAreaSelectVH.this.V();
            if (cVarV != null) {
                cVarV.i1();
                Context context = view != null ? view.getContext() : null;
                Activity activity = (Activity) (context instanceof Activity ? context : null);
                if (activity != null) {
                    this.f35656b.requestFocus();
                    cVarV.z1(activity);
                }
            }
        }
    }

    public static final class e<T> implements f0<g01.n> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // androidx.p004lifecycle.f0
        public final void onChanged(g01.n nVar) {
            g01.n nVar2 = nVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1469224772")) {
                iSurgeon.surgeon$dispatch("1469224772", new Object[]{this, nVar2});
            } else {
                SubAreaSelectVH.m0(SubAreaSelectVH.this, nVar2);
            }
        }
    }

    public static final class f implements TextWatcher {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public f() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1504582910")) {
                iSurgeon.surgeon$dispatch("-1504582910", new Object[]{this, editable});
                return;
            }
            com.aliexpress.module.shippingaddress.anc.v2.vm.c cVarV = SubAreaSelectVH.this.V();
            if (cVarV != null) {
                cVarV.writeBackFields(AddressBaseUltronFloorVM.f35937p.f(), editable != null ? editable.toString() : "");
                cVarV.q1(TipMode.TEXT_CHANGE);
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-526161279")) {
                iSurgeon.surgeon$dispatch("-526161279", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i12, int i13, int i14) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1637910433")) {
                iSurgeon.surgeon$dispatch("1637910433", new Object[]{this, charSequence, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)});
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.aliexpress.module.shippingaddress.anc.v2.holder.SubAreaSelectVH$focusAction$1] */
    public SubAreaSelectVH(@NotNull View view) {
        super(view);
        this.f35650r = new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.module.shippingaddress.anc.v2.holder.SubAreaSelectVH$focusAction$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return kotlin.l.f58020a;
            }

            public final void invoke(boolean z12) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "851826039")) {
                    iSurgeon.surgeon$dispatch("851826039", new Object[]{this, Boolean.valueOf(z12)});
                } else {
                    SubAreaSelectVH subAreaSelectVH = this.this$0;
                    subAreaSelectVH.f35652t.onClick(subAreaSelectVH.n0());
                }
            }
        };
        this.f35651s = new f();
        this.f35652t = new d(view);
        this.f35653u = new e();
    }

    public static final void l0(SubAreaSelectVH subAreaSelectVH) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802039302")) {
            iSurgeon.surgeon$dispatch("-1802039302", new Object[]{subAreaSelectVH});
            return;
        }
        View view = subAreaSelectVH.f35648p;
        if (view == null) {
            kotlin.jvm.internal.i.o("vInputContainer");
            throw null;
        }
        d dVar = subAreaSelectVH.f35652t;
        view.setOnClickListener(dVar);
        EditText editText = subAreaSelectVH.f35647o;
        if (editText != null) {
            editText.setOnClickListener(dVar);
        } else {
            kotlin.jvm.internal.i.o("etContent");
            throw null;
        }
    }

    public static final void m0(SubAreaSelectVH subAreaSelectVH, g01.n nVar) {
        subAreaSelectVH.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828665989")) {
            iSurgeon.surgeon$dispatch("-828665989", new Object[]{subAreaSelectVH, nVar});
            return;
        }
        if (nVar == null) {
            subAreaSelectVH.U().setVisibility(8);
            View view = subAreaSelectVH.f35648p;
            if (view != null) {
                view.setBackgroundResource(2131234075);
                return;
            } else {
                kotlin.jvm.internal.i.o("vInputContainer");
                throw null;
            }
        }
        subAreaSelectVH.U().setVisibility(0);
        subAreaSelectVH.U().setTipInfo(nVar.c(), nVar.a());
        if (nVar.c()) {
            View view2 = subAreaSelectVH.f35648p;
            if (view2 != null) {
                view2.setBackgroundResource(2131234068);
                return;
            } else {
                kotlin.jvm.internal.i.o("vInputContainer");
                throw null;
            }
        }
        if (nVar.b() == TipMode.FOCUS) {
            View view3 = subAreaSelectVH.f35648p;
            if (view3 != null) {
                view3.setBackgroundResource(2131234074);
                return;
            } else {
                kotlin.jvm.internal.i.o("vInputContainer");
                throw null;
            }
        }
        if (nVar.b() == TipMode.LOSE_FOCUS) {
            View view4 = subAreaSelectVH.f35648p;
            if (view4 != null) {
                view4.setBackgroundResource(2131234075);
                return;
            } else {
                kotlin.jvm.internal.i.o("vInputContainer");
                throw null;
            }
        }
        if (nVar.b() == TipMode.TEXT_CHANGE || nVar.b() == TipMode.INIT) {
            EditText editText = subAreaSelectVH.f35647o;
            if (editText == null) {
                kotlin.jvm.internal.i.o("etContent");
                throw null;
            }
            if (editText.hasFocus()) {
                View view5 = subAreaSelectVH.f35648p;
                if (view5 != null) {
                    view5.setBackgroundResource(2131234074);
                    return;
                } else {
                    kotlin.jvm.internal.i.o("vInputContainer");
                    throw null;
                }
            }
            View view6 = subAreaSelectVH.f35648p;
            if (view6 != null) {
                view6.setBackgroundResource(2131234075);
            } else {
                kotlin.jvm.internal.i.o("vInputContainer");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.module.shippingaddress.anc.v2.holder.AddressBaseVH
    public final void Y(AddressBaseUltronFloorVM addressBaseUltronFloorVM) {
        com.aliexpress.module.shippingaddress.anc.v2.vm.c cVar = (com.aliexpress.module.shippingaddress.anc.v2.vm.c) addressBaseUltronFloorVM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1778775220")) {
            iSurgeon.surgeon$dispatch("-1778775220", new Object[]{this, cVar});
            return;
        }
        if (cVar != null) {
            g0();
            x owner = getOwner();
            if (owner != null) {
                cVar.p1().f(owner, this.f35653u);
            }
            View itemView = this.itemView;
            kotlin.jvm.internal.i.e(itemView, "itemView");
            k0(itemView, cVar.getGroupPositionStyle());
            EditText editText = this.f35647o;
            if (editText == null) {
                kotlin.jvm.internal.i.o("etContent");
                throw null;
            }
            editText.setHint(cVar.getPlaceholder());
            EditText editText2 = this.f35647o;
            if (editText2 == null) {
                kotlin.jvm.internal.i.o("etContent");
                throw null;
            }
            editText2.setText(cVar.getValue());
            EditText editText3 = this.f35647o;
            if (editText3 == null) {
                kotlin.jvm.internal.i.o("etContent");
                throw null;
            }
            editText3.addTextChangedListener(this.f35651s);
            EditText editText4 = this.f35647o;
            if (editText4 != null) {
                cVar.q1(editText4.isFocused() ? TipMode.FOCUS : TipMode.INIT);
            } else {
                kotlin.jvm.internal.i.o("etContent");
                throw null;
            }
        }
    }

    @Override // com.aliexpress.module.shippingaddress.anc.v2.holder.AddressBaseVH
    public final void Z(AddressBaseUltronFloorVM addressBaseUltronFloorVM) {
        Object oVar;
        com.aliexpress.module.shippingaddress.anc.v2.vm.c preVM = (com.aliexpress.module.shippingaddress.anc.v2.vm.c) addressBaseUltronFloorVM;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123113883")) {
            iSurgeon.surgeon$dispatch("-2123113883", new Object[]{this, preVM});
            return;
        }
        kotlin.jvm.internal.i.f(preVM, "preVM");
        preVM.p1().k(this.f35653u);
        x owner = getOwner();
        if (owner != null) {
            l01.a<Boolean> aVarX0 = preVM.X0();
            SubAreaSelectVH$focusAction$1 subAreaSelectVH$focusAction$1 = this.f35650r;
            if (subAreaSelectVH$focusAction$1 != null) {
                oVar = subAreaSelectVH$focusAction$1;
                oVar = new o(subAreaSelectVH$focusAction$1);
            }
            oVar = subAreaSelectVH$focusAction$1;
            aVarX0.f(owner, (f0) oVar);
        }
        EditText editText = this.f35647o;
        if (editText != null) {
            editText.removeTextChangedListener(this.f35651s);
        } else {
            kotlin.jvm.internal.i.o("etContent");
            throw null;
        }
    }

    @NotNull
    public final View n0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "598487767")) {
            return (View) iSurgeon.surgeon$dispatch("598487767", new Object[]{this});
        }
        View view = this.f35648p;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.i.o("vInputContainer");
        throw null;
    }

    public final void o0(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "181452424")) {
            iSurgeon.surgeon$dispatch("181452424", new Object[]{this, view});
        } else {
            this.f35649q = view;
        }
    }

    public final void p0(@NotNull EditText editText) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2053760283")) {
            iSurgeon.surgeon$dispatch("2053760283", new Object[]{this, editText});
        } else {
            this.f35647o = editText;
        }
    }

    public final void r0(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374621359")) {
            iSurgeon.surgeon$dispatch("-374621359", new Object[]{this, view});
        } else {
            this.f35648p = view;
        }
    }
}
