package com.alibaba.aliexpress.featuremanager;

import android.content.IntentSender;
import android.view.Choreographer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.p004lifecycle.Lifecycle;
import com.google.android.play.core.splitinstall.SplitInstallException;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/alibaba/aliexpress/featuremanager/PageInstallPresenter;", "Lcom/alibaba/aliexpress/featuremanager/AbsFeatureInstallPresenter;", "a", "feature-manager_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class PageInstallPresenter extends AbsFeatureInstallPresenter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ProgressBar f9735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final TextView f9736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Button f9737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final TextView f9738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final w f9739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public v f9740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public s f9741m;

    public static abstract class a<T> implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Integer f9742a = 100;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9743b = 1000000000;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Choreographer f9744c = Choreographer.getInstance();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f9745d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f9746e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f9747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public T f9748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public Integer f9749h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public T f9750i;

        public a(int i12) {
        }

        @Nullable
        public abstract Integer a(double d12);

        public abstract void b(@Nullable T t7, @Nullable T t12);

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j12) {
            if (this.f9745d < 0) {
                this.f9745d = j12;
            }
            double dMax = Math.max(0.0d, Math.min(((j12 - this.f9745d) * 1.0d) / this.f9743b, 1.0d));
            T t7 = (T) a(dMax);
            T t12 = this.f9750i;
            this.f9750i = t7;
            kotlin.l lVar = kotlin.l.f58020a;
            b(t12, t7);
            if (dMax < 1.0d) {
                this.f9744c.postFrameCallback(this);
            } else {
                this.f9747f = false;
            }
            this.f9746e = j12;
        }
    }

    @JvmOverloads
    public PageInstallPresenter(@NotNull FeatureLoadingActivity featureLoadingActivity, @Nullable kv1.l lVar) {
        super(featureLoadingActivity, lVar);
        Lifecycle lifecycle = featureLoadingActivity.getLifecycle();
        if (lifecycle != null) {
            lifecycle.a(this);
        }
        View viewFindViewById = featureLoadingActivity.findViewById(2131365555);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.progress_bar)");
        this.f9735g = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = featureLoadingActivity.findViewById(2131366744);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.text)");
        this.f9736h = (TextView) viewFindViewById2;
        View viewFindViewById3 = featureLoadingActivity.findViewById(2131362568);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.button)");
        this.f9737i = (Button) viewFindViewById3;
        View viewFindViewById4 = featureLoadingActivity.findViewById(2131365561);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.progress_text)");
        this.f9738j = (TextView) viewFindViewById4;
        this.f9739k = new w(this);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter, com.alibaba.aliexpress.featuremanager.h
    public final void a(@NotNull s request, @Nullable com.google.android.play.core.splitinstall.d dVar, @Nullable Object obj) {
        kotlin.jvm.internal.i.f(request, "request");
        super.a(request, dVar, obj);
        if (request.f9799g == 0) {
            m(request, null, l(request), false);
        } else if (dVar != null) {
            m(request, Integer.valueOf((int) ((dVar.a() / dVar.i()) * 90)), l(request), false);
        }
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter, com.alibaba.aliexpress.featuremanager.h
    public final void d(@NotNull s request, @NotNull Exception exc) {
        kotlin.jvm.internal.i.f(request, "request");
        super.d(request, exc);
        SplitInstallException splitInstallException = exc instanceof SplitInstallException ? (SplitInstallException) exc : null;
        if (splitInstallException == null || splitInstallException.getErrorCode() != -1) {
            m(request, null, k(request, exc), true);
            return;
        }
        p pVarE = e();
        pVarE.getClass();
        pVarE.f9790l = request;
        m(request, 0, k(request, exc), false);
    }

    @Override // com.alibaba.aliexpress.featuremanager.AbsFeatureInstallPresenter
    public final void h(@NotNull s request, @NotNull com.google.android.play.core.splitinstall.d state) throws IntentSender.SendIntentException {
        kotlin.jvm.internal.i.f(request, "request");
        kotlin.jvm.internal.i.f(state, "state");
        super.h(request, state);
        int iH = state.h();
        switch (iH) {
            case 1:
            case 2:
            case 3:
            case 4:
                m(request, Integer.valueOf((int) ((state.a() / state.i()) * 90)), j(iH, request), false);
                break;
            case 5:
                m(request, 100, j(iH, request), false);
                break;
            case 6:
                m(request, null, j(iH, request), true);
                break;
            case 7:
                m(request, null, j(iH, request), true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Integer, java.lang.Object] */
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
    public final void m(s sVar, Integer num, String str, boolean z12) {
        v vVar;
        TextView textView = this.f9738j;
        ProgressBar progressBar = this.f9735g;
        int i12 = 0;
        if (num == null) {
            progressBar.setVisibility(8);
            textView.setVisibility(8);
        } else {
            progressBar.setVisibility(0);
            textView.setVisibility(0);
            w wVar = this.f9739k;
            ?? r1 = wVar.f9742a;
            boolean zA = kotlin.jvm.internal.i.a(r1, num);
            Choreographer choreographer = wVar.f9744c;
            if (zA) {
                wVar.f9750i = r1;
                kotlin.l lVar = kotlin.l.f58020a;
                wVar.b(r1, r1);
                choreographer.removeFrameCallback(wVar);
                wVar.f9747f = false;
            } else {
                wVar.f9748g = wVar.f9750i;
                wVar.f9749h = num;
                wVar.f9745d = wVar.f9746e;
                if (!wVar.f9747f) {
                    wVar.f9747f = true;
                    choreographer.postFrameCallback(wVar);
                }
            }
        }
        TextView textView2 = this.f9736h;
        if (str == null) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(str);
        }
        Button button = this.f9737i;
        if (!z12) {
            button.setVisibility(8);
            return;
        }
        button.setVisibility(0);
        if (sVar == null) {
            vVar = null;
        } else {
            v vVar2 = this.f9740l;
            if (vVar2 == null || !kotlin.jvm.internal.i.a(this.f9741m, sVar)) {
                vVar2 = new v(this, sVar, i12);
                this.f9740l = vVar2;
                this.f9741m = sVar;
            }
            vVar = vVar2;
        }
        button.setOnClickListener(vVar);
    }
}
