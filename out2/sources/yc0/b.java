package yc0;

import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.component.media.video.controller.AEBaseVideoControllerView, yc0.a$b] */
    /* JADX WARN: Type inference failed for: r9v5, types: [com.aliexpress.component.media.video.controller.AEBaseVideoControllerView, yc0.a$b] */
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
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629107048")) {
            iSurgeon.surgeon$dispatch("-629107048", new Object[]{this, view});
            return;
        }
        a aVar = this.a;
        if (aVar.c != null) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) tag).intValue();
            if (iIntValue != aVar.b) {
                LinearLayout linearLayout = aVar.a;
                if (linearLayout == null) {
                    i.m();
                    throw null;
                }
                int childCount = linearLayout.getChildCount();
                int i = 0;
                while (i < childCount) {
                    LinearLayout linearLayout2 = aVar.a;
                    if (linearLayout2 == null) {
                        i.m();
                        throw null;
                    }
                    View childAt = linearLayout2.getChildAt(i);
                    i.b(childAt, "mLinearLayout!!.getChildAt(j)");
                    childAt.setSelected(iIntValue == i);
                    i++;
                }
                ?? r0 = aVar.c;
                if (r0 == 0) {
                    i.m();
                    throw null;
                }
                r0.onClarityChanged(iIntValue);
                aVar.b = iIntValue;
            } else {
                ?? r9 = aVar.c;
                if (r9 == 0) {
                    i.m();
                    throw null;
                }
                r9.onClarityNotChanged();
            }
        }
        aVar.dismiss();
    }
}
