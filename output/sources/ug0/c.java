package ug0;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.service.R;
import com.aliexpress.module.home.homev3.view.TouchRelativeLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@MainThread
@Deprecated
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static mb0.c f70659d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f70660e = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f70661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewGroup f70662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f70663c;

    public static abstract class a implements InterfaceC0996c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TouchRelativeLayout f70664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources f70665b;

        public a(@NonNull TouchRelativeLayout touchRelativeLayout) {
            this.f70664a = touchRelativeLayout;
            this.f70665b = touchRelativeLayout.getResources();
        }

        @Override // ug0.c.InterfaceC0996c
        @CallSuper
        public void b(@NonNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1783265367")) {
                iSurgeon.surgeon$dispatch("1783265367", new Object[]{this, view});
            } else {
                if (view.getId() == d()) {
                    return;
                }
                throw new IllegalArgumentException("Root view : " + view + " doesn't have the target id : " + d());
            }
        }

        public final c e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1417257780") ? (c) iSurgeon.surgeon$dispatch("1417257780", new Object[]{this}) : new c(this);
        }

        @NonNull
        public final View f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1172287669") ? (View) iSurgeon.surgeon$dispatch("1172287669", new Object[]{this}) : this.f70664a;
        }
    }

    public static abstract class b extends a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f70666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public com.alibaba.aliexpress.android.search.widget.b f70667d;

        @Override // ug0.c.InterfaceC0996c
        public View c(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1661684922")) {
                return (View) iSurgeon.surgeon$dispatch("1661684922", new Object[]{this, view});
            }
            return null;
        }

        public final b g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-660738783")) {
                return (b) iSurgeon.surgeon$dispatch("-660738783", new Object[]{this, Integer.valueOf(R.string.loading_error)});
            }
            String string = this.f70665b.getString(R.string.loading_error);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-230529072")) {
                return (b) iSurgeon2.surgeon$dispatch("-230529072", new Object[]{this, string});
            }
            this.f70666c = string;
            return this;
        }

        public final b h(@NonNull com.alibaba.aliexpress.android.search.widget.b bVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "571483358")) {
                return (b) iSurgeon.surgeon$dispatch("571483358", new Object[]{this, bVar});
            }
            this.f70667d = bVar;
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1665488748")) {
                iSurgeon.surgeon$dispatch("1665488748", new Object[]{this, view});
            }
        }
    }

    /* JADX INFO: renamed from: ug0.c$c, reason: collision with other inner class name */
    public interface InterfaceC0996c {
        @LayoutRes
        int a();

        void b(@NonNull View view);

        View c(View view);

        @IdRes
        int d();
    }

    public static abstract class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ug0.c.InterfaceC0996c
        public View c(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-187894679")) {
                return (View) iSurgeon.surgeon$dispatch("-187894679", new Object[]{this, view});
            }
            return null;
        }
    }

    public static class e implements mb0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // mb0.c
        public final b a(TouchRelativeLayout touchRelativeLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1766090479") ? (b) iSurgeon.surgeon$dispatch("-1766090479", new Object[]{this, touchRelativeLayout}) : new ug0.d(touchRelativeLayout);
        }

        @Override // mb0.c
        public final d b(TouchRelativeLayout touchRelativeLayout) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1760708917") ? (d) iSurgeon.surgeon$dispatch("1760708917", new Object[]{this, touchRelativeLayout}) : new ug0.e(touchRelativeLayout);
        }
    }

    public c(a aVar) {
        this.f70661a = aVar;
    }

    public static void a(TouchRelativeLayout touchRelativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1417686384")) {
            iSurgeon.surgeon$dispatch("1417686384", new Object[]{touchRelativeLayout});
        } else {
            if (f70660e) {
                return;
            }
            f70659d = new e();
        }
    }

    public static b b(@NonNull TouchRelativeLayout touchRelativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-667881220")) {
            return (b) iSurgeon.surgeon$dispatch("-667881220", new Object[]{touchRelativeLayout});
        }
        a(touchRelativeLayout);
        return f70659d.a(touchRelativeLayout);
    }

    public static void d(s90.e.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1291705775")) {
            iSurgeon.surgeon$dispatch("-1291705775", new Object[]{bVar});
        } else {
            if (f70660e) {
                return;
            }
            f70660e = true;
            f70659d = bVar;
        }
    }

    public static d e(@NonNull TouchRelativeLayout touchRelativeLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792362183")) {
            return (d) iSurgeon.surgeon$dispatch("-792362183", new Object[]{touchRelativeLayout});
        }
        a(touchRelativeLayout);
        return f70659d.b(touchRelativeLayout);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1387588114")) {
            iSurgeon.surgeon$dispatch("-1387588114", new Object[]{this});
            return;
        }
        View view = this.f70663c;
        if (view != null) {
            l.b(view);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1502893698")) {
            return;
        }
        try {
            g();
        } catch (Exception e12) {
            com.aliexpress.service.utils.l.d("", e12, new Object[0]);
        }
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
    public final c g() {
        View view;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153099767")) {
            return (c) iSurgeon.surgeon$dispatch("-1153099767", new Object[]{this});
        }
        ViewGroup viewGroup2 = this.f70662b;
        a aVar = this.f70661a;
        if (viewGroup2 == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1601088529")) {
                viewGroup = (ViewGroup) iSurgeon2.surgeon$dispatch("-1601088529", new Object[]{this});
            } else {
                View viewF = aVar.f();
                if (viewF instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewF;
                } else {
                    ViewParent parent = viewF.getParent();
                    if (parent == null) {
                        throw new IllegalArgumentException("Find no parent from your given View");
                    }
                    viewGroup = (ViewGroup) parent;
                }
                while (true) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "684973368")) {
                        zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("684973368", new Object[]{this, viewGroup})).booleanValue();
                    } else {
                        zBooleanValue = (viewGroup instanceof FrameLayout) || (viewGroup instanceof CoordinatorLayout);
                    }
                    if (zBooleanValue) {
                        break;
                    }
                    viewGroup = (ViewGroup) viewGroup.getParent();
                    if (viewGroup == null) {
                        throw new IllegalArgumentException("Can't find FrameLayout form your given View");
                    }
                }
            }
            this.f70662b = viewGroup;
        }
        if (this.f70663c == null) {
            if (aVar.a() == 0 || aVar.a() == -1) {
                this.f70663c = aVar.c(this.f70662b);
            } else {
                this.f70663c = LayoutInflater.from(this.f70662b.getContext()).inflate(aVar.a(), this.f70662b, false);
            }
            aVar.b(this.f70663c);
        }
        if (this.f70663c.getParent() == null) {
            ViewGroup viewGroup3 = this.f70662b;
            View view2 = this.f70663c;
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1615100427")) {
                iSurgeon4.surgeon$dispatch("-1615100427", new Object[]{this, viewGroup3, view2});
            } else {
                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("you should generate brickLayoutParams while inflating layout");
                }
                if (viewGroup3 instanceof RelativeLayout) {
                    layoutParams = layoutParams2;
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
                    layoutParams3.addRule(13);
                    layoutParams = layoutParams3;
                }
                layoutParams = layoutParams2;
                view2.setLayoutParams(layoutParams);
            }
            this.f70662b.addView(this.f70663c);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1608166375")) {
            iSurgeon5.surgeon$dispatch("-1608166375", new Object[]{this});
            return this;
        }
        if (this.f70662b != null && (view = this.f70663c) != null) {
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            if (ViewCompat.g.c(view)) {
                l.c(this.f70663c);
                return this;
            }
            this.f70662b.addOnLayoutChangeListener(new ug0.b(this));
        }
        return this;
    }
}
