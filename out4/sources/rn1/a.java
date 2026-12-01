package rn1;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import com.taobao.message.kit.util.Env;
import java.lang.ref.WeakReference;
import qe.e;
import rf1.i;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a implements e<Drawable>, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final pn1.c a;
    public final WeakReference<HtmlTextView> b;
    public final on1.c c;
    public final int d;
    public boolean e = false;

    public a(@NonNull HtmlTextView htmlTextView, on1.c cVar, int i, @NonNull pn1.c cVar2) {
        this.b = new WeakReference<>(htmlTextView);
        this.c = cVar;
        this.d = i;
        this.a = cVar2;
    }

    public void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1615726752")) {
            iSurgeon.surgeon$dispatch("-1615726752", new Object[]{this});
        } else {
            this.a.c();
        }
    }

    @Override // rf1.i
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-531332662")) {
            iSurgeon.surgeon$dispatch("-531332662", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int i3 = this.d;
        on1.c cVar = this.c;
        if (i3 == -1 || i < cVar.getIntrinsicWidth()) {
            h(i, (cVar.getIntrinsicHeight() * i) / cVar.getIntrinsicWidth());
        } else {
            h(cVar.getIntrinsicWidth(), cVar.getIntrinsicHeight());
        }
    }

    public void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1388834461")) {
            iSurgeon.surgeon$dispatch("-1388834461", new Object[]{this});
        } else {
            this.a.c();
            g.h(getContext()).a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035  */
    @Nullable
    public final e<?> e() {
        Object objSurgeon$dispatch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127215243")) {
            return (e) iSurgeon.surgeon$dispatch("1127215243", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1077408834")) {
            objSurgeon$dispatch = iSurgeon2.surgeon$dispatch("1077408834", new Object[]{this});
        } else {
            View view = (View) this.b.get();
            if (view == null) {
                objSurgeon$dispatch = null;
            } else {
                Object tag = view.getTag(2131365785);
                if (tag instanceof androidx.collection.a) {
                    objSurgeon$dispatch = ((androidx.collection.a) tag).get(this.c.getSource());
                } else {
                    objSurgeon$dispatch = null;
                }
            }
        }
        if (objSurgeon$dispatch == null) {
            return null;
        }
        if (objSurgeon$dispatch instanceof e) {
            return (e) objSurgeon$dispatch;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    public final void f(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051820116")) {
            iSurgeon.surgeon$dispatch("-1051820116", new Object[]{this, iVar});
            return;
        }
        int i = this.d;
        if (i >= 0) {
            ((a) iVar).b(i, 0);
        } else {
            this.a.f(iVar);
        }
    }

    public final void g(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1132424709")) {
            iSurgeon.surgeon$dispatch("1132424709", new Object[]{this, iVar});
        } else {
            this.a.h(iVar);
        }
    }

    public final Context getContext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-763987716")) {
            return (Context) iSurgeon.surgeon$dispatch("-763987716", new Object[]{this});
        }
        View view = (View) this.b.get();
        return view != null ? view.getContext() : Env.getApplication();
    }

    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView] */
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
    public final void h(int i, int i2) {
        HtmlTextView htmlTextView;
        ?? r6;
        HtmlTextView htmlTextView2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-479422058")) {
            iSurgeon.surgeon$dispatch("-479422058", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        DrawableWrapperCompat drawableWrapperCompat = this.c;
        Rect bounds = drawableWrapperCompat.getBounds();
        if (bounds.right == i && bounds.bottom == i2) {
            return;
        }
        drawableWrapperCompat.setBounds(0, 0, i, i2);
        if (this.e) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "717791763")) {
                htmlTextView2 = (HtmlTextView) iSurgeon2.surgeon$dispatch("717791763", new Object[]{this});
            } else {
                htmlTextView = this.b.get();
            }
            if (r6 == 0) {
                r6 = htmlTextView;
                r6 = htmlTextView2;
                return;
            } else {
                r6 = htmlTextView;
                r6 = htmlTextView2;
                r6.setText(r6.getText());
                r6.requestLayout();
            }
        }
    }

    public final void i(b bVar) {
        androidx.collection.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "410968784")) {
            iSurgeon.surgeon$dispatch("410968784", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-733059071")) {
            iSurgeon2.surgeon$dispatch("-733059071", new Object[]{this, bVar});
            return;
        }
        View view = (View) this.b.get();
        if (view == null) {
            return;
        }
        Object tag = view.getTag(2131365785);
        if (tag == null) {
            aVar = new androidx.collection.a();
        } else if (!(tag instanceof androidx.collection.a)) {
            return;
        } else {
            aVar = (androidx.collection.a) tag;
        }
        on1.c cVar = this.c;
        if (tag != null) {
            aVar.put(cVar.getSource(), bVar);
        } else {
            aVar.remove(cVar.getSource());
        }
        view.setTag(2131365785, aVar);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-729846213")) {
            iSurgeon.surgeon$dispatch("-729846213", new Object[]{this, Boolean.TRUE});
        } else {
            this.e = true;
        }
    }
}
