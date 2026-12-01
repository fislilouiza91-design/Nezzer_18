package com.aliexpress.component.ahe.view;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bc0.o;
import com.ahe.android.hybridengine.view.AHENativeFrameLayout;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHENativeLoopViewLayout extends AHENativeFrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LAYER_ORDER_NORMAL = 0;
    public static final int LAYER_ORDER_REVERSE = 1;
    public final c e;
    public a f;
    public int g;
    public int h;
    public d i;
    public d j;
    public d k;
    public final Rect l;
    public b m;
    public final AnonymousClass1 n;

    public static abstract class a<VH extends d, Node extends AHEWidgetNode> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(VH vh, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2013670629")) {
                iSurgeon.surgeon$dispatch("-2013670629", new Object[]{this, vh, Integer.valueOf(i)});
            } else {
                e(vh, i);
            }
        }

        public final d b(AHENativeLoopViewLayout aHENativeLoopViewLayout, int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1301688891")) {
                return (d) iSurgeon.surgeon$dispatch("1301688891", new Object[]{this, aHENativeLoopViewLayout, Integer.valueOf(i)});
            }
            d dVarF = f(aHENativeLoopViewLayout, i);
            dVarF.b = i;
            return dVarF;
        }

        public abstract int c();

        public abstract int d(int i);

        public abstract void e(VH vh, int i);

        public abstract d f(AHENativeLoopViewLayout aHENativeLoopViewLayout, int i);
    }

    public static abstract class b {
        public abstract void a();

        public abstract void b();

        public abstract void c(int i);
    }

    public static class c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final WeakHashMap<Integer, List<d>> a = new WeakHashMap<>();

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "70812750")) {
                iSurgeon.surgeon$dispatch("70812750", new Object[]{this});
                return;
            }
            WeakHashMap<Integer, List<d>> weakHashMap = this.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
        }

        public final d b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1385555732")) {
                return (d) iSurgeon.surgeon$dispatch("-1385555732", new Object[]{this, Integer.valueOf(i)});
            }
            List<d> list = this.a.get(Integer.valueOf(i));
            if (list == null || list.isEmpty()) {
                return null;
            }
            return list.remove(0);
        }

        public final void c(d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-285072224")) {
                iSurgeon.surgeon$dispatch("-285072224", new Object[]{this, dVar});
                return;
            }
            WeakHashMap<Integer, List<d>> weakHashMap = this.a;
            List<d> linkedList = weakHashMap.get(Integer.valueOf(dVar.b));
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                weakHashMap.put(Integer.valueOf(dVar.b), linkedList);
            }
            if (linkedList.size() >= 3) {
                return;
            }
            linkedList.add(dVar);
        }
    }

    public static class d {
        public final AHENativeFrameLayout a;
        public int b;

        public d(AHENativeFrameLayout aHENativeFrameLayout) {
            this.a = aHENativeFrameLayout;
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.aliexpress.component.ahe.view.AHENativeLoopViewLayout$1] */
    public AHENativeLoopViewLayout(@NonNull Context context) {
        super(context);
        this.e = new c();
        this.l = new Rect();
        this.n = new BroadcastReceiver() { // from class: com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1225779271")) {
                    iSurgeon.surgeon$dispatch("1225779271", new Object[]{this, context2, intent});
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeLoopViewLayout.access$000(AHENativeLoopViewLayout.this);
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    AHENativeLoopViewLayout.access$100(AHENativeLoopViewLayout.this);
                }
            }
        };
    }

    public static void access$000(AHENativeLoopViewLayout aHENativeLoopViewLayout) {
        aHENativeLoopViewLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1455756977")) {
            iSurgeon.surgeon$dispatch("1455756977", new Object[]{aHENativeLoopViewLayout});
            return;
        }
        b bVar = aHENativeLoopViewLayout.m;
        if (bVar != null) {
            bVar.a();
        }
    }

    public static void access$100(AHENativeLoopViewLayout aHENativeLoopViewLayout) {
        aHENativeLoopViewLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432612043")) {
            iSurgeon.surgeon$dispatch("1432612043", new Object[]{aHENativeLoopViewLayout});
            return;
        }
        b bVar = aHENativeLoopViewLayout.m;
        if (bVar != null) {
            bVar.b();
        }
    }

    private d getCurPageViewHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-615167627") ? (d) iSurgeon.surgeon$dispatch("-615167627", new Object[]{this}) : a(this.g);
    }

    private d getNextPageViewHolder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649312404") ? (d) iSurgeon.surgeon$dispatch("649312404", new Object[]{this}) : a(this.g + 1);
    }

    public final d a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-548611780")) {
            return (d) iSurgeon.surgeon$dispatch("-548611780", new Object[]{this, Integer.valueOf(i)});
        }
        int iD = this.f.d(i);
        d dVarB = this.e.b(iD);
        if (dVarB == null) {
            dVarB = this.f.b(this, iD);
        }
        this.f.a(dVarB, i);
        return dVarB;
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
    public void bindData(a aVar, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1825458278")) {
            iSurgeon.surgeon$dispatch("-1825458278", new Object[]{this, aVar, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1611471930")) {
            iSurgeon2.surgeon$dispatch("-1611471930", new Object[]{this});
        } else {
            removeAllViews();
            boolean zH = o.h();
            c cVar = this.e;
            if (zH) {
                cVar.a();
            } else {
                d dVar = this.i;
                if (dVar != null) {
                    cVar.c(dVar);
                }
                d dVar2 = this.j;
                if (dVar2 != null) {
                    cVar.c(dVar2);
                }
                d dVar3 = this.k;
                if (dVar3 != null) {
                    cVar.c(dVar3);
                }
            }
            this.j = null;
            this.i = null;
            this.k = null;
            this.g = -1;
        }
        this.f = aVar;
        this.g = i;
        this.h = i2 == 1 ? 1 : 0;
        if (aVar == null || aVar.c() == 0 || this.g == -1) {
            return;
        }
        this.i = getCurPageViewHolder();
        if (aVar.c() == 1) {
            addView(this.i.a);
            return;
        }
        d nextPageViewHolder = getNextPageViewHolder();
        this.j = nextPageViewHolder;
        nextPageViewHolder.a.setVisibility(4);
        if (this.h == 0) {
            addView(this.i.a);
            addView(this.j.a);
        } else {
            addView(this.j.a);
            addView(this.i.a);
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
    public void onAttachedToWindow() {
        AnonymousClass1 anonymousClass1 = this.n;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-804365145")) {
            iSurgeon.surgeon$dispatch("-804365145", new Object[]{this});
            return;
        }
        super/*android.widget.FrameLayout*/.onAttachedToWindow();
        Context applicationContext = getContext().getApplicationContext();
        try {
            applicationContext.unregisterReceiver(anonymousClass1);
        } catch (Throwable unused) {
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            applicationContext.registerReceiver(anonymousClass1, intentFilter);
        } catch (Throwable unused2) {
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
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-810342902")) {
            iSurgeon.surgeon$dispatch("-810342902", new Object[]{this});
            return;
        }
        super/*android.widget.FrameLayout*/.onDetachedFromWindow();
        try {
            getContext().getApplicationContext().unregisterReceiver(this.n);
        } catch (Throwable unused) {
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1684531568") ? ((Boolean) iSurgeon.surgeon$dispatch("1684531568", new Object[]{this, motionEvent})).booleanValue() : !o.i();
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
    public void onWindowVisibilityChanged(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "184387841")) {
            iSurgeon.surgeon$dispatch("184387841", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        super/*android.widget.FrameLayout*/.onWindowVisibilityChanged(i);
        b bVar = this.m;
        if (bVar != null) {
            bVar.c(i);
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
    public void roll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505074136")) {
            iSurgeon.surgeon$dispatch("505074136", new Object[]{this});
            return;
        }
        a aVar = this.f;
        if (aVar == null || aVar.c() < 3 || this.g == -1) {
            return;
        }
        d dVar = this.k;
        if (dVar != null) {
            removeView(dVar.a);
            this.e.c(this.k);
            this.k = null;
        }
        this.k = this.i;
        d dVar2 = this.j;
        this.i = dVar2;
        dVar2.a.setVisibility(0);
        this.g++;
        d nextPageViewHolder = getNextPageViewHolder();
        this.j = nextPageViewHolder;
        nextPageViewHolder.a.setVisibility(4);
        if (this.h == 0) {
            addView(this.j.a);
        } else {
            addView(this.j.a, 0);
        }
        if (o.i()) {
            return;
        }
        setTouchDelegate(new TouchDelegate(this.l, this.i.a));
    }

    public void setLifecycleListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "684839603")) {
            iSurgeon.surgeon$dispatch("684839603", new Object[]{this, bVar});
        } else {
            this.m = bVar;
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
    public void setTouchDelegateRect(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14439249")) {
            iSurgeon.surgeon$dispatch("-14439249", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            if (o.i()) {
                return;
            }
            Rect rect = this.l;
            rect.set(0, 0, i, i2);
            setTouchDelegate(new TouchDelegate(rect, this.i.a));
        }
    }

    public void setWidgetNode(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451106775")) {
            iSurgeon.surgeon$dispatch("-451106775", new Object[]{this, aHEWidgetNode});
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.aliexpress.component.ahe.view.AHENativeLoopViewLayout$1] */
    public AHENativeLoopViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new c();
        this.l = new Rect();
        this.n = new BroadcastReceiver() { // from class: com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1225779271")) {
                    iSurgeon.surgeon$dispatch("1225779271", new Object[]{this, context2, intent});
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeLoopViewLayout.access$000(AHENativeLoopViewLayout.this);
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    AHENativeLoopViewLayout.access$100(AHENativeLoopViewLayout.this);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.aliexpress.component.ahe.view.AHENativeLoopViewLayout$1] */
    public AHENativeLoopViewLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new c();
        this.l = new Rect();
        this.n = new BroadcastReceiver() { // from class: com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1225779271")) {
                    iSurgeon.surgeon$dispatch("1225779271", new Object[]{this, context2, intent});
                    return;
                }
                String action = intent.getAction();
                if ("android.intent.action.SCREEN_OFF".equals(action)) {
                    AHENativeLoopViewLayout.access$000(AHENativeLoopViewLayout.this);
                } else if ("android.intent.action.USER_PRESENT".equals(action)) {
                    AHENativeLoopViewLayout.access$100(AHENativeLoopViewLayout.this);
                }
            }
        };
    }

    public void bindData(int i, int i2, a aVar, int i3, int i4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868471110")) {
            iSurgeon.surgeon$dispatch("-868471110", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2), aVar, Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            bindData(aVar, i3, i4);
            setTouchDelegateRect(i, i2);
        }
    }
}
