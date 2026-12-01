package com.aliexpress.app.optimize.startup.polymer.suggestion;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ScreenshotSuggestionViewContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f25225a;

        public a(c cVar) {
            this.f25225a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-418408966")) {
                iSurgeon.surgeon$dispatch("-418408966", new Object[]{this, view});
                return;
            }
            c cVar = this.f25225a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f25226a;

        public b(c cVar) {
            this.f25226a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1866454489")) {
                iSurgeon.surgeon$dispatch("1866454489", new Object[]{this, view});
                return;
            }
            c cVar = this.f25226a;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    public interface c {
        void a();

        void b();
    }

    public ScreenshotSuggestionViewContainer(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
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
    public void initUi(boolean z12, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875730414")) {
            iSurgeon.surgeon$dispatch("1875730414", new Object[]{this, Boolean.valueOf(z12), cVar});
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131560602, (ViewGroup) this, false);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#E5000000"));
        int iA = com.aliexpress.service.utils.a.a(context, 6.0f);
        if (com.aliexpress.service.utils.a.p(context)) {
            float f12 = iA;
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, f12, f12, f12, f12, 0.0f, 0.0f});
        } else {
            float f13 = iA;
            gradientDrawable.setCornerRadii(new float[]{f13, f13, 0.0f, 0.0f, 0.0f, 0.0f, f13, f13});
        }
        gradientDrawable.setSize(10, 10);
        viewInflate.setBackground(gradientDrawable);
        View viewFindViewById = viewInflate.findViewById(2131366206);
        View viewFindViewById2 = viewInflate.findViewById(2131366205);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131366207);
        viewFindViewById.setVisibility(z12 ? 0 : 8);
        viewFindViewById2.setVisibility(z12 ? 0 : 8);
        if (z12) {
            viewFindViewById.setOnClickListener(new a(cVar));
        } else {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), com.aliexpress.service.utils.a.a(context, 12.0f), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        }
        linearLayout.setOnClickListener(new b(cVar));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388629;
        addView(viewInflate, layoutParams);
    }

    public ScreenshotSuggestionViewContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScreenshotSuggestionViewContainer(Context context) {
        super(context);
    }
}
