package com.aliexpress.android.aesearch.recommend.module.tabbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends RecyclerView.Adapter<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int h = Color.parseColor("#191919");
    public static final int i = Color.parseColor("#606472");
    public static final int j = Color.parseColor("#E6E8F0");

    @NotNull
    public final TabBarView$adapter$1 a;
    public int c;
    public boolean e;

    @Nullable
    public TabBarView.AnonymousClass1 g;

    @NotNull
    public List<kz.b> b = EmptyList.INSTANCE;
    public int d = 1;

    @NotNull
    public final LinkedHashSet f = new LinkedHashSet();

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.module.tabbar.a$a, reason: collision with other inner class name */
    public static final class C0042a extends ImageSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final void draw(@NotNull Canvas canvas, @Nullable CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NotNull Paint paint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-201978581")) {
                iSurgeon.surgeon$dispatch("-201978581", new Object[]{this, canvas, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), paint});
                return;
            }
            i.f(canvas, "canvas");
            i.f(paint, "paint");
            Drawable drawable = getDrawable();
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int iHeight = ((((fontMetricsInt.descent + fontMetricsInt.ascent) / 2) + i4) - (drawable.getBounds().height() / 2)) - 2;
            canvas.save();
            canvas.translate(f, iHeight);
            drawable.draw(canvas);
            canvas.restore();
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final int getSize(@NotNull Paint paint, @Nullable CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2108061443")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-2108061443", new Object[]{this, paint, charSequence, Integer.valueOf(i), Integer.valueOf(i2), fontMetricsInt})).intValue();
            }
            i.f(paint, "paint");
            Rect bounds = getDrawable().getBounds();
            if (fontMetricsInt != null) {
                Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                int i3 = fontMetricsInt2.descent - fontMetricsInt2.ascent;
                int iHeight = bounds.height();
                int i4 = fontMetricsInt2.ascent + ((i3 - iHeight) / 2);
                fontMetricsInt.ascent = i4;
                fontMetricsInt.top = i4;
                int i5 = i4 + iHeight;
                fontMetricsInt.descent = i5;
                fontMetricsInt.bottom = i5;
            }
            return bounds.right;
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TabBarView$adapter$1 a;

        @NotNull
        public final iy.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view, @NotNull TabBarView$adapter$1 tabBarView$adapter$1) {
            super(view);
            i.f(tabBarView$adapter$1, "onTabClick");
            this.a = tabBarView$adapter$1;
            this.b = new iy.a(view);
            view.setOnClickListener(new com.aliexpress.android.aesearch.recommend.module.tabbar.b(this, 0));
        }

        public static void S(b bVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1988053590")) {
                iSurgeon.surgeon$dispatch("1988053590", new Object[]{bVar, view});
                return;
            }
            i.f(bVar, "this$0");
            int bindingAdapterPosition = bVar.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                bVar.a.invoke(Integer.valueOf(bindingAdapterPosition));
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
        public final void T(@NotNull kz.b bVar, boolean z, int i, boolean z2) {
            CharSequence charSequence;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "602392878")) {
                iSurgeon.surgeon$dispatch("602392878", new Object[]{this, bVar, Boolean.valueOf(z), Integer.valueOf(i), Boolean.valueOf(z2)});
                return;
            }
            i.f(bVar, AHEWrapperView.DATA);
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-766081130");
            iy.a aVar = this.b;
            if (zSupport) {
                iSurgeon2.surgeon$dispatch("-766081130", new Object[]{this, bVar, Boolean.valueOf(z2)});
            } else {
                RemoteImageView remoteImageViewB = aVar.b(2131365740);
                if (!z2 && bVar.c().length() != 0) {
                    if (remoteImageViewB != null) {
                        remoteImageViewB.setVisibility(0);
                    }
                    if (remoteImageViewB != null) {
                        remoteImageViewB.load(bVar.c());
                    }
                } else if (remoteImageViewB != null) {
                    remoteImageViewB.setVisibility(8);
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-126427412")) {
                iSurgeon3.surgeon$dispatch("-126427412", new Object[]{this, bVar, Boolean.valueOf(z), Integer.valueOf(i), Boolean.valueOf(z2)});
            } else {
                TextView textView = (TextView) aVar.b(2131365742);
                if (textView != null) {
                    textView.setMinLines(i);
                    textView.setTextSize(z2 ? 12.0f : 11.0f);
                    textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                    textView.setTextColor(z ? a.h : a.i);
                    if (bVar.b()) {
                        textView.setHighlightColor(0);
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        String strF = bVar.f();
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-202706788")) {
                            charSequence = (CharSequence) iSurgeon4.surgeon$dispatch("-202706788", new Object[]{this, textView, strF});
                        } else {
                            Context context = textView.getContext();
                            Drawable drawableB = ContextCompat.c.b(context, 2131233831);
                            if (drawableB != null) {
                                charSequence = strF;
                                int iA = com.aliexpress.service.utils.a.a(context, 12.0f);
                                drawableB.setBounds(0, 0, iA, iA);
                                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(strF).append((CharSequence) " ").append((CharSequence) " ");
                                int length = spannableStringBuilderAppend.length() - 1;
                                int length2 = spannableStringBuilderAppend.length();
                                spannableStringBuilderAppend.setSpan(new C0042a(drawableB), length, length2, 33);
                                spannableStringBuilderAppend.setSpan(new c(), length, length2, 33);
                                charSequence = spannableStringBuilderAppend;
                            }
                        }
                        charSequence = strF;
                        textView.setText(charSequence);
                    } else {
                        textView.setMovementMethod(null);
                        textView.setText(bVar.f());
                    }
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1329097907")) {
                iSurgeon5.surgeon$dispatch("1329097907", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
                return;
            }
            View viewB = aVar.b(2131365741);
            if (viewB == null) {
                return;
            }
            Context context2 = viewB.getContext();
            float f = z2 ? 28.0f : 12.0f;
            ViewGroup.LayoutParams layoutParams = viewB.getLayoutParams();
            layoutParams.width = com.aliexpress.service.utils.a.a(context2, f);
            viewB.setLayoutParams(layoutParams);
            viewB.setVisibility((z2 || z) ? 0 : 4);
            if (z2 || z) {
                Drawable background = viewB.getBackground();
                Drawable drawableMutate = background != null ? background.mutate() : null;
                GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(dh0.f.d() ? a.j : a.h);
                }
            }
        }
    }

    public a(@NotNull TabBarView$adapter$1 tabBarView$adapter$1) {
        this.a = tabBarView$adapter$1;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1284962036") ? ((Integer) iSurgeon.surgeon$dispatch("1284962036", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        TabBarView.AnonymousClass1 anonymousClass1;
        b bVar = (b) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1733655526")) {
            iSurgeon.surgeon$dispatch("-1733655526", new Object[]{this, bVar, Integer.valueOf(i2)});
            return;
        }
        i.f(bVar, "holder");
        kz.b bVar2 = this.b.get(i2);
        bVar.T(bVar2, i2 == this.c, this.d, this.e);
        ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) bVar).itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i2 != 0 ? com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) bVar).itemView.getContext(), 6.0f) : 0);
        }
        if (!this.f.add(bVar2.d()) || (anonymousClass1 = this.g) == null) {
            return;
        }
        anonymousClass1.invoke(bVar2);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "536625116")) {
            return (b) iSurgeon.surgeon$dispatch("536625116", new Object[]{this, viewGroup, Integer.valueOf(i2)});
        }
        View viewB = c8.a.b(2131560629, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new b(viewB, this.a);
    }

    public final void p(@Nullable TabBarView.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1803424971")) {
            iSurgeon.surgeon$dispatch("-1803424971", new Object[]{this, anonymousClass1});
        } else {
            this.g = anonymousClass1;
        }
    }

    public final void q(int i2, @NotNull List list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219115949")) {
            iSurgeon.surgeon$dispatch("-219115949", new Object[]{this, list, Integer.valueOf(i2), Boolean.valueOf(z)});
            return;
        }
        this.b = list;
        this.d = i2;
        this.e = z;
        int size = list.size();
        int i3 = this.c;
        if (i3 < 0 || i3 >= size) {
            this.c = 0;
        }
        this.f.clear();
        notifyDataSetChanged();
    }

    public final void s(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "812979488")) {
            iSurgeon.surgeon$dispatch("812979488", new Object[]{this, Integer.valueOf(i2)});
            return;
        }
        if (i2 != this.c && i2 >= 0 && i2 < this.b.size()) {
            int i3 = this.c;
            this.c = i2;
            if (i3 >= 0 && i3 < this.b.size()) {
                notifyItemChanged(i3);
            }
            notifyItemChanged(i2);
        }
    }
}
