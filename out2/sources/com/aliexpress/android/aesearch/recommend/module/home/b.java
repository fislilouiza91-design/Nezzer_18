package com.aliexpress.android.aesearch.recommend.module.home;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.module.account.MemberBirthdayEditActivity;
import com.aliexpress.module.myae.view.WaterfallFrameLayout;
import dh0.f;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int d = Color.parseColor("#191919");
    public static final int e = Color.parseColor("#606472");
    public static final int f = Color.parseColor("#E6E8F0");

    @NotNull
    public final HomeCategoryTabBarView$adapter$1 a;

    @NotNull
    public List<kz.b> b = EmptyList.INSTANCE;
    public int c;

    public static final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final HomeCategoryTabBarView$adapter$1 a;

        @NotNull
        public final iy.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view, @NotNull HomeCategoryTabBarView$adapter$1 homeCategoryTabBarView$adapter$1) {
            super(view);
            i.f(homeCategoryTabBarView$adapter$1, "onTabClick");
            this.a = homeCategoryTabBarView$adapter$1;
            this.b = new iy.a(view);
            final int i = 0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.recommend.module.home.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i) {
                        case 0:
                            b.a.S((b.a) this, view2);
                            break;
                        case 1:
                            WaterfallFrameLayout.a((WaterfallFrameLayout) this, view2);
                            break;
                        case 2:
                            ym1.a.g((ym1.a) this, view2);
                            break;
                        default:
                            MemberBirthdayEditActivity.n((MemberBirthdayEditActivity) this);
                            break;
                    }
                }
            });
        }

        public static void S(a aVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-377949252")) {
                iSurgeon.surgeon$dispatch("-377949252", new Object[]{aVar, view});
                return;
            }
            i.f(aVar, "this$0");
            int bindingAdapterPosition = aVar.getBindingAdapterPosition();
            if (bindingAdapterPosition != -1) {
                aVar.a.invoke(Integer.valueOf(bindingAdapterPosition));
            }
        }

        public final void T(@NotNull kz.b bVar, boolean z, int i) {
            int iIntValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-294483367")) {
                iSurgeon.surgeon$dispatch("-294483367", new Object[]{this, bVar, Boolean.valueOf(z), Integer.valueOf(i)});
                return;
            }
            i.f(bVar, AHEWrapperView.DATA);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-812770506")) {
                iSurgeon2.surgeon$dispatch("-812770506", new Object[]{this, Integer.valueOf(i)});
            } else {
                RecyclerView.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
                RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? layoutParams : null;
                if (layoutParams2 != null) {
                    if (i == 0) {
                        iIntValue = 0;
                    } else {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        iIntValue = InstrumentAPI.support(iSurgeon3, "1203178477") ? ((Integer) iSurgeon3.surgeon$dispatch("1203178477", new Object[]{this, 24})).intValue() : (int) ((24 * com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density) + 0.5f);
                    }
                    layoutParams2.setMarginStart(iIntValue);
                    ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(layoutParams2);
                }
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon4, "337194545");
            iy.a aVar = this.b;
            if (zSupport) {
                iSurgeon4.surgeon$dispatch("337194545", new Object[]{this, bVar});
            } else {
                RemoteImageView remoteImageViewB = aVar.b(2131365733);
                if (bVar.c().length() != 0) {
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
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "191910894")) {
                iSurgeon5.surgeon$dispatch("191910894", new Object[]{this, bVar, Boolean.valueOf(z)});
            } else {
                aVar.q(2131365735, bVar.f());
                TextView textView = (TextView) aVar.b(2131365735);
                if (textView != null) {
                    textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                    textView.setTextColor(z ? b.d : b.e);
                }
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "288618484")) {
                iSurgeon6.surgeon$dispatch("288618484", new Object[]{this, Boolean.valueOf(z)});
                return;
            }
            View viewB = aVar.b(2131365734);
            if (viewB == null) {
                return;
            }
            if (!z) {
                viewB.setBackgroundColor(0);
                return;
            }
            viewB.setBackgroundResource(2131233832);
            if (f.d()) {
                Drawable background = viewB.getBackground();
                Drawable drawableMutate = background != null ? background.mutate() : null;
                GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(b.f);
                }
            }
        }
    }

    public b(@NotNull HomeCategoryTabBarView$adapter$1 homeCategoryTabBarView$adapter$1) {
        this.a = homeCategoryTabBarView$adapter$1;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1211672231") ? ((Integer) iSurgeon.surgeon$dispatch("1211672231", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1069259084")) {
            iSurgeon.surgeon$dispatch("-1069259084", new Object[]{this, aVar, Integer.valueOf(i)});
        } else {
            i.f(aVar, "holder");
            aVar.T(this.b.get(i), i == this.c, i);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609077442")) {
            return (a) iSurgeon.surgeon$dispatch("609077442", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131560588, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new a(viewB, this.a);
    }

    public final void p(int i, @NotNull List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "702532750")) {
            iSurgeon.surgeon$dispatch("702532750", new Object[]{this, list, Integer.valueOf(i)});
            return;
        }
        this.b = list;
        if (i < 0 || i >= list.size()) {
            i = 0;
        }
        this.c = i;
        notifyDataSetChanged();
    }

    public final void q(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720214899")) {
            iSurgeon.surgeon$dispatch("-720214899", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        if (i != this.c && i >= 0 && i < this.b.size()) {
            int i2 = this.c;
            this.c = i;
            if (i2 >= 0 && i2 < this.b.size()) {
                notifyItemChanged(i2);
            }
            notifyItemChanged(i);
        }
    }
}
