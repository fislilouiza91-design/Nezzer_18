package yc0;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.AEBaseVideoControllerView;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import ug0.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends Dialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final LinearLayout a;
    public int b;
    public AEBaseVideoControllerView c;

    /* JADX INFO: renamed from: yc0.a$a, reason: collision with other inner class name */
    public static final class ViewOnClickListenerC0235a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC0235a() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.component.media.video.controller.AEBaseVideoControllerView, yc0.a$b] */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-474033799")) {
                iSurgeon.surgeon$dispatch("-474033799", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            ?? r0 = aVar.c;
            if (r0 != 0) {
                r0.onClarityNotChanged();
            }
            aVar.dismiss();
        }
    }

    public interface b {
        void onClarityChanged(int i);

        void onClarityNotChanged();
    }

    public a(@NotNull Context context) {
        super(context, 2131953129);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.a = linearLayout;
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setOnClickListener(new ViewOnClickListenerC0235a());
        setContentView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            Context context2 = getContext();
            i.b(context2, "context");
            attributes.width = xc0.a.d(context2);
        }
        if (attributes != null) {
            Context context3 = getContext();
            i.b(context3, "context");
            attributes.height = xc0.a.e(context3);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void a(int i, @NotNull ArrayList arrayList) throws TypeCastException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104106750")) {
            iSurgeon.surgeon$dispatch("-2104106750", new Object[]{this, arrayList, Integer.valueOf(i)});
            return;
        }
        this.b = i;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            ViewGroup viewGroup = this.a;
            View viewInflate = layoutInflaterFrom.inflate(2131558780, viewGroup, false);
            if (viewInflate == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.widget.TextView");
            }
            TextView textView = (TextView) viewInflate;
            textView.setTag(Integer.valueOf(i2));
            textView.setOnClickListener(new yc0.b(this));
            textView.setText((CharSequence) arrayList.get(i2));
            textView.setSelected(i2 == i);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = i2 == 0 ? 0 : m.c(getContext(), 16.0f);
            if (viewGroup == null) {
                i.m();
                throw null;
            }
            viewGroup.addView(textView, marginLayoutParams);
            i2++;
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
    public final void b(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201453257")) {
            iSurgeon.surgeon$dispatch("1201453257", new Object[]{this, bVar});
        } else {
            this.c = (AEBaseVideoControllerView) bVar;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.component.media.video.controller.AEBaseVideoControllerView, yc0.a$b] */
    @Override // android.app.Dialog
    public final void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1501303399")) {
            iSurgeon.surgeon$dispatch("-1501303399", new Object[]{this});
            return;
        }
        ?? r0 = this.c;
        if (r0 != 0) {
            r0.onClarityNotChanged();
        }
        super.onBackPressed();
    }
}
