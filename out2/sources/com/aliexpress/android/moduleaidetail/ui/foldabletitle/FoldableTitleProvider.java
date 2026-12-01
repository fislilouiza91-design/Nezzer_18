package com.aliexpress.android.moduleaidetail.ui.foldabletitle;

import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FoldableTitleProvider extends st.a<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final j50.a a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/FoldableTitleProvider$FoldableTitleHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/foldabletitle/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class FoldableTitleHolder extends AIDetailBaseHolder<a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final FoldableTitleTextView e;
        public int f;
        public int g;

        @Nullable
        public SpannableStringBuilder h;
        public int i;

        public FoldableTitleHolder(@NotNull View view, @NotNull FoldableTitleTextView foldableTitleTextView, @Nullable j50.a aVar) {
            super(view, aVar);
            this.e = foldableTitleTextView;
        }

        public static final void X(FoldableTitleHolder foldableTitleHolder, int i) {
            SpannableStringBuilder spannableStringBuilder;
            foldableTitleHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2018383329")) {
                iSurgeon.surgeon$dispatch("-2018383329", new Object[]{foldableTitleHolder, Integer.valueOf(i)});
                return;
            }
            if (i != foldableTitleHolder.i) {
                return;
            }
            int i2 = foldableTitleHolder.f + 1;
            foldableTitleHolder.f = i2;
            if (i2 < foldableTitleHolder.g || (spannableStringBuilder = foldableTitleHolder.h) == null || !foldableTitleHolder.Z()) {
                return;
            }
            foldableTitleHolder.e.setText(spannableStringBuilder);
        }

        public static final Bitmap Y(FoldableTitleHolder foldableTitleHolder, Bitmap bitmap, int i) {
            foldableTitleHolder.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-338627965")) {
                return (Bitmap) iSurgeon.surgeon$dispatch("-338627965", new Object[]{foldableTitleHolder, bitmap, Integer.valueOf(i)});
            }
            if (bitmap.getHeight() <= 0 || i <= 0) {
                return bitmap;
            }
            int width = (int) (bitmap.getWidth() * (i / bitmap.getHeight()));
            if (width < 1) {
                width = 1;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, i, true);
            i.e(bitmapCreateScaledBitmap, "createScaledBitmap(bitma…idth, targetHeight, true)");
            return bitmapCreateScaledBitmap;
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
        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            SpannableStringBuilder spannableStringBuilder;
            final a aVar2 = (a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1927392551")) {
                iSurgeon.surgeon$dispatch("1927392551", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 != null) {
                this.i++;
                int iT0 = aVar2.T0();
                FoldableTitleTextView foldableTitleTextView = this.e;
                foldableTitleTextView.setCollapsedLines(iT0);
                foldableTitleTextView.setKeepExpanded(aVar2.Y0());
                foldableTitleTextView.setOnExpandStateChanged(new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.foldabletitle.FoldableTitleProvider$FoldableTitleHolder$onBindData$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Boolean) obj).booleanValue());
                        return kotlin.l.a;
                    }

                    public final void invoke(boolean z) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "213724956")) {
                            iSurgeon2.surgeon$dispatch("213724956", new Object[]{this, Boolean.valueOf(z)});
                            return;
                        }
                        aVar2.a1(z);
                        if (z) {
                            aVar2.N0().w3();
                        }
                    }
                });
                if (aVar2.X0().isEmpty()) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1463331228")) {
                        spannableStringBuilder = (SpannableStringBuilder) iSurgeon2.surgeon$dispatch("-1463331228", new Object[]{this, aVar2});
                    } else {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        String strU0 = aVar2.U0();
                        if (strU0 != null && strU0.length() != 0) {
                            int length = spannableStringBuilder2.length();
                            spannableStringBuilder2.append((CharSequence) strU0);
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(aVar2.V0()), length, spannableStringBuilder2.length(), 33);
                        }
                        spannableStringBuilder2.append((CharSequence) aVar2.W0());
                        spannableStringBuilder = spannableStringBuilder2;
                    }
                    foldableTitleTextView.setText(spannableStringBuilder);
                    return;
                }
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-464804496")) {
                    iSurgeon3.surgeon$dispatch("-464804496", new Object[]{this, aVar2});
                    return;
                }
                List<String> listX0 = aVar2.X0();
                this.g = listX0.size();
                this.f = 0;
                StringBuilder sb = new StringBuilder();
                int size = listX0.size();
                for (int i = 0; i < size; i++) {
                    sb.append(CartChoiceBarView.spaceAfterAmount);
                }
                String strA = gk.b.a(sb, CartChoiceBarView.spaceAfterAmount, "StringBuilder().apply(builderAction).toString()");
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                spannableStringBuilder3.append((CharSequence) strA);
                String strU1 = aVar2.U0();
                if (strU1 != null && strU1.length() != 0) {
                    int length2 = spannableStringBuilder3.length();
                    spannableStringBuilder3.append((CharSequence) strU1);
                    spannableStringBuilder3.setSpan(new ForegroundColorSpan(aVar2.V0()), length2, spannableStringBuilder3.length(), 33);
                }
                spannableStringBuilder3.append((CharSequence) aVar2.W0());
                this.h = spannableStringBuilder3;
                foldableTitleTextView.setText(spannableStringBuilder3);
                int textLineHeight = foldableTitleTextView.getTextLineHeight();
                if (textLineHeight <= 0) {
                    float f = 16;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    textLineHeight = (int) (f * (InstrumentAPI.support(iSurgeon4, "1028428959") ? ((Float) iSurgeon4.surgeon$dispatch("1028428959", new Object[]{this})).floatValue() : com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density));
                }
                int i2 = textLineHeight;
                int i3 = 0;
                for (Object obj : listX0) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        r.l();
                        throw null;
                    }
                    String str = (String) obj;
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-98101891")) {
                        iSurgeon5.surgeon$dispatch("-98101891", new Object[]{this, str, Integer.valueOf(i3), Integer.valueOf(i2)});
                    } else {
                        g.n().q(new b(this.i, this, i2, i3, ((RecyclerView.ViewHolder) this).itemView.getContext()), RequestParams.p().O0(str).e(true));
                    }
                    i3 = i4;
                }
            }
        }

        public final boolean Z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1956894190") ? ((Boolean) iSurgeon.surgeon$dispatch("-1956894190", new Object[]{this})).booleanValue() : ((RecyclerView.ViewHolder) this).itemView.isAttachedToWindow();
        }
    }

    public FoldableTitleProvider(@Nullable j50.a aVar) {
        this.a = aVar;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<a> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26395135")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-26395135", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131560911, viewGroup, viewGroup, "parent", false);
        FoldableTitleTextView foldableTitleTextView = (FoldableTitleTextView) viewB.findViewById(2131363604);
        i.e(foldableTitleTextView, "foldableView");
        return new FoldableTitleHolder(viewB, foldableTitleTextView, this.a);
    }
}
