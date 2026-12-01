package com.alibaba.aliexpress.featuremanager;

import android.app.Activity;
import android.view.Choreographer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.p002lifecycle.Lifecycle;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.google.android.play.core.splitinstall.SplitInstallException;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "a", "feature-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class PageInstallPresenter extends AbsFeatureInstallPresenter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ProgressBar f7630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final TextView f7631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Button f7632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final TextView f7633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final w f7634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public v f7635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public s f7636m;

    public static abstract class a<T> implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Integer f7637a = 100;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f7638b = 1000000000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Choreographer f7639c = Choreographer.getInstance();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f7640d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f7641e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f7642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public T f7643g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public Integer f7644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public T f7645i;

        public a(int i10) {
        }

        @Nullable
        public abstract Integer a(double d10);

        public abstract void b(@Nullable T t7, @Nullable T t10);

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            if (this.f7640d < 0) {
                this.f7640d = j10;
            }
            double dMax = Math.max(0.0d, Math.min(((j10 - this.f7640d) * 1.0d) / this.f7638b, 1.0d));
            T t7 = (T) a(dMax);
            T t10 = this.f7645i;
            this.f7645i = t7;
            kotlin.l lVar = kotlin.l.a;
            b(t10, t7);
            if (dMax < 1.0d) {
                this.f7639c.postFrameCallback(this);
            } else {
                this.f7642f = false;
            }
            this.f7641e = j10;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PageInstallPresenter(@NotNull FeatureLoadingActivity featureLoadingActivity, @Nullable kv1.l lVar) {
        super(featureLoadingActivity, lVar);
        Lifecycle lifecycle = featureLoadingActivity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(this);
        }
        View viewFindViewById = featureLoadingActivity.findViewById(2131365555);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.f7630g = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = featureLoadingActivity.findViewById(2131366744);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.text)");
        this.f7631h = (TextView) viewFindViewById2;
        View viewFindViewById3 = featureLoadingActivity.findViewById(2131362568);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.button)");
        this.f7632i = (Button) viewFindViewById3;
        View viewFindViewById4 = featureLoadingActivity.findViewById(2131365561);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.progress_text)");
        this.f7633j = (TextView) viewFindViewById4;
        this.f7634k = new w(this);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter, com.alibaba.aliexpress.featuremanager.h
    public final void a(@NotNull s sVar, @Nullable com.google.android.play.core.splitinstall.d dVar, @Nullable Object obj) {
        kotlin.jvm.internal.i.f(sVar, "request");
        super.a(sVar, dVar, obj);
        if (sVar.f7694g == 0) {
            m(sVar, null, l(sVar), false);
        } else if (dVar != null) {
            m(sVar, Integer.valueOf((int) ((dVar.a() / dVar.i()) * 90)), l(sVar), false);
        }
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter, com.alibaba.aliexpress.featuremanager.h
    public final void d(@NotNull s sVar, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(sVar, "request");
        super.d(sVar, exc);
        SplitInstallException splitInstallException = exc instanceof SplitInstallException ? (SplitInstallException) exc : null;
        if (splitInstallException == null || splitInstallException.getErrorCode() != -1) {
            m(sVar, null, k(sVar, exc), true);
            return;
        }
        p pVarE = e();
        pVarE.getClass();
        pVarE.f7685l = sVar;
        m(sVar, 0, k(sVar, exc), false);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    public final void h(@NotNull s sVar, @NotNull com.google.android.play.core.splitinstall.d dVar) {
        kotlin.jvm.internal.i.f(sVar, "request");
        kotlin.jvm.internal.i.f(dVar, "state");
        super.h(sVar, dVar);
        int iH = dVar.h();
        switch (iH) {
            case 1:
            case 2:
            case 3:
            case 4:
                m(sVar, Integer.valueOf((int) ((dVar.a() / dVar.i()) * 90)), j(iH, sVar), false);
                break;
            case 5:
                m(sVar, 100, j(iH, sVar), false);
                break;
            case 6:
                m(sVar, null, j(iH, sVar), true);
                break;
            case 7:
                m(sVar, null, j(iH, sVar), true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Choreographer$FrameCallback, com.alibaba.aliexpress.featuremanager.PageInstallPresenter$a, com.alibaba.aliexpress.featuremanager.w] */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.alibaba.aliexpress.featuremanager.v] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.Choreographer] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r9v3 */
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
    public final void m(final s sVar, Integer num, String str, boolean z10) {
        ?? r11;
        ?? r10;
        TextView textView = this.f7633j;
        ProgressBar progressBar = this.f7630g;
        final int i10 = 0;
        if (num == null) {
            progressBar.setVisibility(8);
            textView.setVisibility(8);
        } else {
            progressBar.setVisibility(0);
            textView.setVisibility(0);
            ?? r1 = this.f7634k;
            ?? r6 = r1.f7637a;
            boolean zA = kotlin.jvm.internal.i.a((Object) r6, num);
            ?? r12 = r1.f7639c;
            if (zA) {
                r1.f7645i = r6;
                kotlin.l lVar = kotlin.l.a;
                r1.b(r6, r6);
                r12.removeFrameCallback(r1);
                r1.f7642f = false;
            } else {
                r1.f7643g = r1.f7645i;
                r1.f7644h = num;
                r1.f7640d = r1.f7641e;
                if (!r1.f7642f) {
                    r1.f7642f = true;
                    r12.postFrameCallback(r1);
                }
            }
        }
        TextView textView2 = this.f7631h;
        if (str == null) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str);
        }
        ?? r13 = this.f7632i;
        if (!z10) {
            r13.setVisibility(8);
            return;
        }
        r13.setVisibility(0);
        if (sVar == null) {
            r10 = 0;
        } else {
            v vVar = this.f7635l;
            if (vVar == null || !kotlin.jvm.internal.i.a(this.f7636m, sVar)) {
                r11 = vVar;
                ?? r14 = new View.OnClickListener() { // from class: com.alibaba.aliexpress.featuremanager.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object obj = this;
                        Object obj2 = sVar;
                        switch (i10) {
                            case 0:
                                PageInstallPresenter pageInstallPresenter = (PageInstallPresenter) obj;
                                kotlin.jvm.internal.i.f(pageInstallPresenter, "this$0");
                                s sVar2 = (s) obj2;
                                pageInstallPresenter.e().d(sVar2);
                                pageInstallPresenter.m(null, 0, pageInstallPresenter.g(2131888002, pageInstallPresenter.i(sVar2)), false);
                                break;
                            case 1:
                                com.aliexpress.android.moduleaidetail.ui.bottombar.o.c((LinkedHashMap) obj, (Activity) obj2, view);
                                break;
                            default:
                                com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.f.b.W((com.aliexpress.android.moduleaisku.ui.component.propview.horizontal.f.b) obj, (GalaxySKUPropertyValue) obj2, view);
                                break;
                        }
                    }
                };
                this.f7635l = r14;
                this.f7636m = sVar;
                r11 = r14;
            }
            r11 = vVar;
            r10 = r11;
        }
        r13.setOnClickListener(r10);
    }
}
