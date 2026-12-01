package no0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lno0/b;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "Landroid/view/View;", "getView", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "", "inflateNext", "(Landroid/view/ViewGroup;IZ)Landroid/view/View;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "a", "b", "module-global-payment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: no0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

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
        @Nullable
        public final b a(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1373870079")) {
                return (b) iSurgeon.surgeon$dispatch("-1373870079", new Object[]{this, context});
            }
            i.f(context, "context");
            InterfaceC0793b interfaceC0793b = context instanceof InterfaceC0793b ? (InterfaceC0793b) context : null;
            if (interfaceC0793b != null) {
                return interfaceC0793b.getPreInflateFactory();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: no0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0793b {
        @Nullable
        b getPreInflateFactory();
    }

    public b(@NotNull Context context) {
        i.f(context, "context");
        this.context = context;
    }

    @NotNull
    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-901283616") ? (Context) iSurgeon.surgeon$dispatch("-901283616", new Object[]{this}) : this.context;
    }

    @NotNull
    public View getView(@NotNull ViewGroup parent, int layoutId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-937463368")) {
            return (View) iSurgeon.surgeon$dispatch("-937463368", new Object[]{this, parent, Integer.valueOf(layoutId)});
        }
        View viewB = c8.a.b(layoutId, parent, parent, "parent", false);
        i.e(viewB, "from(parent.context).inf…(layoutId, parent, false)");
        return viewB;
    }

    @NotNull
    public View getView(@NotNull ViewGroup parent, int layoutId, boolean inflateNext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1175065440")) {
            return (View) iSurgeon.surgeon$dispatch("1175065440", new Object[]{this, parent, Integer.valueOf(layoutId), Boolean.valueOf(inflateNext)});
        }
        View viewB = c8.a.b(layoutId, parent, parent, "parent", false);
        i.e(viewB, "from(parent.context).inf…(layoutId, parent, false)");
        return viewB;
    }
}
