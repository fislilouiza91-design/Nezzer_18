package com.alibaba.aliexpress.featuremanager;

import androidx.annotation.StringRes;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import com.google.android.play.core.splitinstall.SplitInstallException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0015¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0015¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/h;", "Landroidx/lifecycle/w;", "Lkotlin/l;", "onResume", "()V", "onPause", "feature-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AbsFeatureInstallPresenter implements h, androidx.p002lifecycle.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FeatureLoadingActivity f7612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final kv1.l<s, kotlin.l> f7613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kotlin.e f7614c = kotlin.f.b(new kv1.a<p>() { // from class: com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter$manager$2
        {
            super(0);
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
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final p m153invoke() {
            return p.f7672n.a(this.this$0.f7612a);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Pair<s, ? extends com.google.android.play.core.splitinstall.d> f7616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public s f7617f;

    public AbsFeatureInstallPresenter(@NotNull FeatureLoadingActivity featureLoadingActivity, @Nullable kv1.l lVar) {
        this.f7612a = featureLoadingActivity;
        this.f7613b = lVar;
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public void a(@NotNull s sVar, @Nullable com.google.android.play.core.splitinstall.d dVar, @Nullable Object obj) {
        kv1.l<s, kotlin.l> lVar;
        kotlin.jvm.internal.i.f(sVar, "request");
        if (sVar.f7694g != 0 || (lVar = this.f7613b) == null) {
            return;
        }
        lVar.invoke(sVar);
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void b(@NotNull s sVar, @NotNull xi1.g<?> gVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.f(gVar, "task");
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public final void c(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        if (this.f7615d) {
            this.f7616e = new Pair<>(sVar, dVar);
        } else {
            h(sVar, dVar);
        }
    }

    @Override // com.alibaba.aliexpress.featuremanager.h
    public void d(@NotNull s sVar, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(sVar, "request");
        this.f7613b.invoke(sVar);
    }

    @NotNull
    public final p e() {
        return (p) this.f7614c.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final String f(@StringRes int i10) {
        String string = this.f7612a.getString(i10);
        kotlin.jvm.internal.i.e(string, "activity.getString(resId)");
        return string;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final String g(@StringRes int i10, @NotNull Object... objArr) {
        String string = this.f7612a.getString(i10, Arrays.copyOf(objArr, objArr.length));
        kotlin.jvm.internal.i.e(string, "activity.getString(resId, *formatArgs)");
        return string;
    }

    public void h(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.f(dVar, "state");
        int iH = dVar.h();
        kv1.l<s, kotlin.l> lVar = this.f7613b;
        if (iH == 5) {
            lVar.invoke(sVar);
            return;
        }
        if (iH == 6) {
            lVar.invoke(sVar);
            return;
        }
        if (iH != 8) {
            return;
        }
        sVar.f7693f.f7711d = 1;
        if (sVar.f7692e) {
            return;
        }
        sVar.f7692e = true;
        this.f7617f = sVar;
        e().g().b(dVar, this.f7612a, 1);
    }

    @NotNull
    public final String i(@NotNull s sVar) {
        ArrayList arrayList;
        kotlin.jvm.internal.i.f(sVar, "<this>");
        ArrayList arrayList2 = sVar.f7688a;
        if (arrayList2.isEmpty()) {
            arrayList = sVar.f7689b;
        } else {
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                f fVarF = e().f((String) it.next());
                String str = fVarF == null ? null : fVarF.f7655b;
                if (str != null) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList.size() == 1 ? (String) arrayList.get(0) : arrayList.toString();
    }

    @Nullable
    public final String j(int i10, @NotNull s sVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        switch (i10) {
            case 1:
                return g(2131888002, i(sVar));
            case 2:
            case 3:
                return g(2131887995, i(sVar));
            case 4:
                return g(2131888000, i(sVar));
            case 5:
                return g(2131887999, i(sVar));
            case 6:
                return g(2131887998, i(sVar));
            case 7:
            case 9:
                return f(2131888006);
            case 8:
            default:
                return null;
        }
    }

    @Nullable
    public final String k(@NotNull s sVar, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(sVar, "request");
        boolean z10 = exc instanceof SplitInstallException;
        SplitInstallException splitInstallException = z10 ? (SplitInstallException) exc : null;
        if (splitInstallException != null && splitInstallException.getErrorCode() == -6) {
            return f(2131889823);
        }
        SplitInstallException splitInstallException2 = z10 ? (SplitInstallException) exc : null;
        return (splitInstallException2 != null && splitInstallException2.getErrorCode() == -1) ? f(2131888001) : g(2131887998, i(sVar));
    }

    @Nullable
    public final String l(@NotNull s sVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        return sVar.f7694g == 0 ? g(2131887999, i(sVar)) : g(2131888000, i(sVar));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.f7615d = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.f7615d = false;
        Pair<s, ? extends com.google.android.play.core.splitinstall.d> pair = this.f7616e;
        if (pair == null) {
            return;
        }
        this.f7616e = null;
        h((s) pair.getFirst(), (com.google.android.play.core.splitinstall.d) pair.getSecond());
    }
}
