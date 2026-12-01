package on1;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final HtmlTextView a;
    public final int b;

    public e(@NonNull HtmlTextView htmlTextView, int i) {
        this.a = htmlTextView;
        this.b = i;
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
    public final void a() {
        androidx.collection.a<String, Object> aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-933685853")) {
            iSurgeon.surgeon$dispatch("-933685853", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1801518175");
        int i = this.b;
        AppCompatTextView appCompatTextView = this.a;
        if (zSupport) {
            aVar = (androidx.collection.a) iSurgeon2.surgeon$dispatch("-1801518175", new Object[]{this});
        } else {
            Object tag = appCompatTextView.getTag(i);
            aVar = tag instanceof androidx.collection.a ? (androidx.collection.a) tag : null;
        }
        if (aVar != null) {
            b(aVar);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "84908237")) {
            iSurgeon3.surgeon$dispatch("84908237", new Object[]{this});
        } else {
            appCompatTextView.setTag(i, null);
        }
    }

    public abstract void b(@NonNull androidx.collection.a<String, Object> aVar);
}
