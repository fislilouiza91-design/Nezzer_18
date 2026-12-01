package com.aliexpress.android.moduleaidetail.ui.headerimage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.g0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final v a = new v();

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public static a a(a aVar, int i, int i2, int i3, int i4, int i5) {
            if ((i5 & 2) != 0) {
                i2 = aVar.b;
            }
            if ((i5 & 8) != 0) {
                i4 = aVar.d;
            }
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1897422344") ? (a) iSurgeon.surgeon$dispatch("-1897422344", new Object[]{aVar, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}) : new a(i, i2, i3, i4);
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-886280359") ? ((Integer) iSurgeon.surgeon$dispatch("-886280359", new Object[]{this})).intValue() : this.d;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1838572803") ? ((Integer) iSurgeon.surgeon$dispatch("-1838572803", new Object[]{this})).intValue() : this.a;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-19398064") ? ((Integer) iSurgeon.surgeon$dispatch("-19398064", new Object[]{this})).intValue() : this.c;
        }

        public final int e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1483383433") ? ((Integer) iSurgeon.surgeon$dispatch("-1483383433", new Object[]{this})).intValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1681577276")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1681577276", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1323771515") ? ((Integer) iSurgeon.surgeon$dispatch("1323771515", new Object[]{this})).intValue() : (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "522388201")) {
                return (String) iSurgeon.surgeon$dispatch("522388201", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Margins(left=");
            sb.append(this.a);
            sb.append(", top=");
            sb.append(this.b);
            sb.append(", right=");
            sb.append(this.c);
            sb.append(", bottom=");
            return android.taobao.windvane.webview.c.a(sb, this.d, ')');
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final int a;
        public final int b;
        public final int c;
        public final int d;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "446691391") ? ((Integer) iSurgeon.surgeon$dispatch("446691391", new Object[]{this})).intValue() : this.d;
        }

        public final int b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1255548259") ? ((Integer) iSurgeon.surgeon$dispatch("1255548259", new Object[]{this})).intValue() : this.a;
        }

        public final int c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1409074346") ? ((Integer) iSurgeon.surgeon$dispatch("1409074346", new Object[]{this})).intValue() : this.c;
        }

        public final int d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-136647087") ? ((Integer) iSurgeon.surgeon$dispatch("-136647087", new Object[]{this})).intValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1054734622")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1054734622", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1542723371") ? ((Integer) iSurgeon.surgeon$dispatch("-1542723371", new Object[]{this})).intValue() : (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-551288881")) {
                return (String) iSurgeon.surgeon$dispatch("-551288881", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("SafeInsets(left=");
            sb.append(this.a);
            sb.append(", top=");
            sb.append(this.b);
            sb.append(", right=");
            sb.append(this.c);
            sb.append(", bottom=");
            return android.taobao.windvane.webview.c.a(sb, this.d, ')');
        }
    }

    public static WindowInsetsCompat a(AEDetailVideoControllerView aEDetailVideoControllerView, View view, a aVar, View view2, a aVar2, View view3, a aVar3, View view4, WindowInsetsCompat windowInsetsCompat) {
        char c;
        boolean zBooleanValue;
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132922897")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("2132922897", new Object[]{aEDetailVideoControllerView, view, aVar, view2, aVar2, view3, aVar3, view4, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(aVar, "$topMargins");
        kotlin.jvm.internal.i.f(aVar2, "$bottomMargins");
        kotlin.jvm.internal.i.f(aVar3, "$progressMargins");
        o1.b bVarF = windowInsetsCompat.a.f(SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR);
        kotlin.jvm.internal.i.e(bVarF, "insets.getInsets(\n      …layCutout()\n            )");
        v vVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1330634445")) {
            c = 3;
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1330634445", new Object[]{vVar, aEDetailVideoControllerView})).booleanValue();
        } else {
            c = 3;
            Object parent = aEDetailVideoControllerView.getParent();
            View view5 = parent instanceof View ? (View) parent : null;
            ViewParent parent2 = view5 != null ? view5.getParent() : null;
            View view6 = parent2 instanceof View ? (View) parent2 : null;
            zBooleanValue = view6 != null && view6.getId() == 16908290;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-544903150");
        int i = bVarF.a;
        int i2 = bVarF.b;
        int i3 = bVarF.c;
        int i4 = bVarF.d;
        if (zSupport) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            Integer numValueOf = Integer.valueOf(i);
            Integer numValueOf2 = Integer.valueOf(i2);
            Integer numValueOf3 = Integer.valueOf(i3);
            Integer numValueOf4 = Integer.valueOf(i4);
            Object[] objArr = new Object[6];
            objArr[0] = vVar;
            objArr[1] = boolValueOf;
            objArr[2] = numValueOf;
            objArr[c] = numValueOf2;
            objArr[4] = numValueOf3;
            objArr[5] = numValueOf4;
            bVar = (b) iSurgeon3.surgeon$dispatch("-544903150", objArr);
        } else {
            bVar = zBooleanValue ? new b(i, i2, i3, i4) : new b(0, 0, 0, 0);
        }
        b bVar2 = bVar;
        vVar.b(view, a.a(aVar, aVar.c() + bVar2.b(), aVar.e() + bVar2.d(), aVar.d() + bVar2.c(), 0, 8));
        vVar.b(view2, a.a(aVar2, bVar2.b() + aVar2.c(), 0, bVar2.c() + aVar2.d(), bVar2.a() + aVar2.b(), 2));
        vVar.b(view3, a.a(aVar3, bVar2.b() + aVar3.c(), 0, bVar2.c() + aVar3.d(), bVar2.a() + aVar3.b(), 2));
        return windowInsetsCompat;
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
    public final void b(View view, a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-768137355")) {
            iSurgeon.surgeon$dispatch("-768137355", new Object[]{this, view, aVar});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        marginLayoutParams.setMargins(aVar.c(), aVar.e(), aVar.d(), aVar.b());
        view.setLayoutParams(marginLayoutParams);
    }

    public final a c(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-167632775")) {
            return (a) iSurgeon.surgeon$dispatch("-167632775", new Object[]{this, view});
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return marginLayoutParams == null ? new a(0, 0, 0, 0) : new a(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    public final void d(@NotNull final AEDetailVideoControllerView aEDetailVideoControllerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "864239623")) {
            iSurgeon.surgeon$dispatch("864239623", new Object[]{this, aEDetailVideoControllerView});
            return;
        }
        final View viewFindViewById = aEDetailVideoControllerView.findViewById(2131362959);
        final View viewFindViewById2 = aEDetailVideoControllerView.findViewById(2131362955);
        final View viewFindViewById3 = aEDetailVideoControllerView.findViewById(2131362374);
        kotlin.jvm.internal.i.e(viewFindViewById, "topControl");
        final a aVarC = c(viewFindViewById);
        kotlin.jvm.internal.i.e(viewFindViewById2, "bottomControl");
        final a aVarC2 = c(viewFindViewById2);
        kotlin.jvm.internal.i.e(viewFindViewById3, "bottomProgress");
        final a aVarC3 = c(viewFindViewById3);
        g0 g0Var = new g0() { // from class: com.aliexpress.android.moduleaidetail.ui.headerimage.u
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                View view2 = viewFindViewById3;
                return v.a(aEDetailVideoControllerView, viewFindViewById, aVarC, viewFindViewById2, aVarC2, view2, aVarC3, view, windowInsetsCompat);
            }
        };
        WeakHashMap weakHashMap = ViewCompat.a;
        ViewCompat.i.u(aEDetailVideoControllerView, g0Var);
        aEDetailVideoControllerView.addOnAttachStateChangeListener(new w());
    }
}
