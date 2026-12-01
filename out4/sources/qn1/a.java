package qn1;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.request.SingleRequest;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView;
import rf1.i;
import rf1.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a implements j<Drawable>, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final pn1.c a;
    public final HtmlTextView b;
    public final on1.c c;
    public final int f;
    public boolean g = false;
    public final int d = Integer.MIN_VALUE;
    public final int e = Integer.MIN_VALUE;

    public a(@NonNull HtmlTextView htmlTextView, on1.c cVar, int i, @NonNull pn1.c cVar2) {
        this.b = htmlTextView;
        this.c = cVar;
        this.f = i;
        this.a = cVar2;
    }

    public final void a(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "122742882")) {
            iSurgeon.surgeon$dispatch("122742882", new Object[]{this, iVar});
            return;
        }
        int i = this.f;
        if (i >= 0) {
            ((a) iVar).b(i, 0);
        } else {
            this.a.f(iVar);
        }
    }

    @Override // rf1.i
    public final void b(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1878243840")) {
            iSurgeon.surgeon$dispatch("1878243840", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        int i3 = this.f;
        on1.c cVar = this.c;
        if (i3 == -1 || i < cVar.getIntrinsicWidth()) {
            m(i, (cVar.getIntrinsicHeight() * i) / cVar.getIntrinsicWidth());
        } else {
            m(cVar.getIntrinsicWidth(), cVar.getIntrinsicHeight());
        }
    }

    @Override // rf1.j
    public final void c(@NonNull SingleRequest singleRequest) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "395917037")) {
            iSurgeon.surgeon$dispatch("395917037", new Object[]{this, singleRequest});
        } else {
            singleRequest.b(this.d, this.e);
        }
    }

    @Override // rf1.j
    public final void e(@NonNull i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1337024069")) {
            iSurgeon.surgeon$dispatch("-1337024069", new Object[]{this, iVar});
        } else {
            this.a.h(iVar);
        }
    }

    @Override // rf1.j
    public final void f(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "877639883")) {
            iSurgeon.surgeon$dispatch("877639883", new Object[]{this, drawable});
        } else {
            l(drawable);
        }
    }

    @Override // rf1.j
    @Nullable
    public final com.bumptech.glide.request.d g() {
        Object objSurgeon$dispatch;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-544585401")) {
            return (com.bumptech.glide.request.d) iSurgeon.surgeon$dispatch("-544585401", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "119057871")) {
            objSurgeon$dispatch = iSurgeon2.surgeon$dispatch("119057871", new Object[]{this});
        } else {
            Object tag = this.b.getTag(2131365786);
            objSurgeon$dispatch = tag instanceof androidx.collection.a ? ((androidx.collection.a) tag).get(this.c.getSource()) : null;
        }
        if (objSurgeon$dispatch == null) {
            return null;
        }
        if (objSurgeon$dispatch instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objSurgeon$dispatch;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // rf1.j
    public final void h(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1956664512")) {
            iSurgeon.surgeon$dispatch("-1956664512", new Object[]{this, drawable});
        } else {
            this.a.c();
            k(drawable);
        }
    }

    @Override // rf1.j
    public final void i(@Nullable com.bumptech.glide.request.d dVar) {
        androidx.collection.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1683203815")) {
            iSurgeon.surgeon$dispatch("-1683203815", new Object[]{this, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1218573803")) {
            iSurgeon2.surgeon$dispatch("1218573803", new Object[]{this, dVar});
            return;
        }
        AppCompatTextView appCompatTextView = this.b;
        Object tag = appCompatTextView.getTag(2131365786);
        if (tag == null) {
            aVar = new androidx.collection.a();
        } else if (!(tag instanceof androidx.collection.a)) {
            return;
        } else {
            aVar = (androidx.collection.a) tag;
        }
        on1.c cVar = this.c;
        if (dVar != null) {
            aVar.put(cVar.getSource(), dVar);
        } else {
            aVar.remove(cVar.getSource());
        }
        appCompatTextView.setTag(2131365786, aVar);
    }

    public abstract void k(@Nullable Drawable drawable);

    public abstract void l(@Nullable Drawable drawable);

    /* JADX WARN: Type inference failed for: r5v2, types: [android.widget.TextView, androidx.appcompat.widget.AppCompatTextView, com.lazada.msg.ui.component.messageflow.message.ahe.widget.html.HtmlTextView] */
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
    public final void m(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624400564")) {
            iSurgeon.surgeon$dispatch("-624400564", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        DrawableWrapperCompat drawableWrapperCompat = this.c;
        Rect bounds = drawableWrapperCompat.getBounds();
        if (bounds.right == i && bounds.bottom == i2) {
            return;
        }
        drawableWrapperCompat.setBounds(0, 0, i, i2);
        if (this.g) {
            ?? r5 = this.b;
            r5.setText(r5.getText());
            r5.requestLayout();
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "414604017")) {
            iSurgeon.surgeon$dispatch("414604017", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    @Override // com.bumptech.glide.manager.k
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1877994488")) {
            iSurgeon.surgeon$dispatch("-1877994488", new Object[]{this});
        }
    }

    @NonNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1729131067")) {
            return (String) iSurgeon.surgeon$dispatch("-1729131067", new Object[]{this});
        }
        return "Target for: view=" + this.b + " source=" + this.c.getSource();
    }
}
