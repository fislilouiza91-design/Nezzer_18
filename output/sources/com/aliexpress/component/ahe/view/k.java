package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class k implements Html.ImageGetter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final TextView f25616a;

    public static final class a extends te.d<Bitmap> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f25618c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j jVar, Context context) {
            super(context);
            this.f25618c = jVar;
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
        @Override // qe.e
        public final void c(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-3043847")) {
                iSurgeon.surgeon$dispatch("-3043847", new Object[]{this, bitmap});
                return;
            }
            k kVar = k.this;
            j jVar = this.f25618c;
            try {
                TextView textView = kVar.f25616a;
                Resources resources = textView.getContext().getResources();
                kotlin.jvm.internal.i.e(resources, "textView.context.resources");
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
                int iA = com.aliexpress.service.utils.a.a(textView.getContext(), 14.0f);
                int iA2 = com.aliexpress.service.utils.a.a(textView.getContext(), 14.0f);
                if (bitmapDrawable.getIntrinsicHeight() > 0) {
                    iA2 = (bitmapDrawable.getIntrinsicWidth() / bitmapDrawable.getIntrinsicHeight()) * iA;
                }
                bitmapDrawable.setBounds(0, 0, iA2, iA);
                jVar.setDrawable(bitmapDrawable);
                jVar.setBounds(0, 0, iA2, iA);
                textView.setText(textView.getText());
                textView.invalidate();
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
        }
    }

    public k(@NotNull TextView textView) {
        kotlin.jvm.internal.i.f(textView, "textView");
        this.f25616a = textView;
    }

    @Override // android.text.Html.ImageGetter
    @NotNull
    public final Drawable getDrawable(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1736954148")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-1736954148", new Object[]{this, str});
        }
        TextView textView = this.f25616a;
        Resources resources = textView.getContext().getResources();
        kotlin.jvm.internal.i.e(resources, "textView.context.resources");
        j jVar = new j(resources, null);
        if (TextUtils.isEmpty(str)) {
            return jVar;
        }
        te.g.n().q(new a(jVar, textView.getContext()), RequestParams.p().O0(str).e(true));
        return jVar;
    }
}
