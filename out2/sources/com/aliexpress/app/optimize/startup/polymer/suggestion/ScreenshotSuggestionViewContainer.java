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
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ScreenshotSuggestionViewContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-418408966")) {
                iSurgeon.surgeon$dispatch("-418408966", new Object[]{this, view});
                return;
            }
            c cVar = this.a;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1866454489")) {
                iSurgeon.surgeon$dispatch("1866454489", new Object[]{this, view});
                return;
            }
            c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    public interface c {
        void a();

        void b();
    }

    public ScreenshotSuggestionViewContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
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
    public void initUi(boolean z, c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1875730414")) {
            iSurgeon.surgeon$dispatch("1875730414", new Object[]{this, Boolean.valueOf(z), cVar});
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
            float f = iA;
            gradientDrawable.setCornerRadii(new float[]{CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f, f, f, f, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
        } else {
            float f2 = iA;
            gradientDrawable.setCornerRadii(new float[]{f2, f2, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, f2, f2});
        }
        gradientDrawable.setSize(10, 10);
        viewInflate.setBackground(gradientDrawable);
        View viewFindViewById = viewInflate.findViewById(2131366206);
        View viewFindViewById2 = viewInflate.findViewById(2131366205);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131366207);
        viewFindViewById.setVisibility(z ? 0 : 8);
        viewFindViewById2.setVisibility(z ? 0 : 8);
        if (z) {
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
