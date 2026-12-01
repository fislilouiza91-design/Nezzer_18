package androidx.p002lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import q2.a;
import q2.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lq2/b;", "Landroidx/lifecycle/x;", "<init>", "()V", "Landroid/content/Context;", "context", "create", "(Landroid/content/Context;)Landroidx/lifecycle/x;", CodeInputView.EMPTY_TEXT, "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "lifecycle-process_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements b<x> {
    @Override // q2.b
    @NotNull
    public List<Class<? extends b<?>>> dependencies() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // q2.b
    @NotNull
    public x create(@NotNull Context context) {
        i.f(context, "context");
        a aVarC = a.c(context);
        i.e(aVarC, "getInstance(context)");
        if (!aVarC.f15392b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!u.f2964a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            i.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new u.a());
        }
        j0 j0Var = j0.f2916i;
        j0Var.getClass();
        j0Var.f2921e = new Handler();
        j0Var.f2922f.f(Lifecycle.Event.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        i.d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new k0(j0Var));
        return j0Var;
    }
}
