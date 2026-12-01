package com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CategoryFilterBarView.AnonymousClass1 a;

    @NotNull
    public List<zz.a> b = EmptyList.INSTANCE;

    public final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        public a(View view) {
            super(view);
            this.a = new iy.a(view);
        }

        public static void S(c cVar, zz.a aVar, int i, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-624461923")) {
                iSurgeon.surgeon$dispatch("-624461923", new Object[]{cVar, aVar, Integer.valueOf(i), view});
            } else {
                i.f(aVar, "$item");
                cVar.a.invoke(aVar, Integer.valueOf(i));
            }
        }

        public final void T(@NotNull final zz.a aVar, final int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "649081398")) {
                iSurgeon.surgeon$dispatch("649081398", new Object[]{this, aVar, Integer.valueOf(i)});
                return;
            }
            i.f(aVar, "item");
            iy.a aVar2 = this.a;
            RemoteImageView remoteImageViewB = aVar2.b(2131362664);
            if (remoteImageViewB != null) {
                remoteImageViewB.load(aVar.b());
            }
            aVar2.q(2131362667, aVar.c());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1849959388")) {
                iSurgeon2.surgeon$dispatch("1849959388", new Object[]{this});
            } else {
                RemoteImageView remoteImageViewB2 = aVar2.b(2131362664);
                if (remoteImageViewB2 != null) {
                    float f = remoteImageViewB2.getContext().getResources().getDisplayMetrics().density * 4.0f;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(f);
                    gradientDrawable.setColor(0);
                    remoteImageViewB2.setBackground(gradientDrawable);
                    remoteImageViewB2.setPadding(0, 0, 0, 0);
                    remoteImageViewB2.setClipToOutline(true);
                    remoteImageViewB2.setOutlineProvider(new b(f));
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1157108160")) {
                iSurgeon3.surgeon$dispatch("1157108160", new Object[]{this, aVar});
            } else {
                boolean zA = i.a(aVar.f(), "true");
                if (zA) {
                    aVar2.r(2131362667, Color.parseColor("#D3031C"));
                } else {
                    aVar2.r(2131362667, Color.parseColor("#191919"));
                }
                float f2 = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density;
                if (zA) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
                    gradientDrawable2.setStroke((int) (1.0f * f2), Color.parseColor("#F00633"));
                    gradientDrawable2.setCornerRadius(f2 * 4.0f);
                    ((RecyclerView.ViewHolder) this).itemView.setBackground(gradientDrawable2);
                } else {
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor("#F0F3F7"));
                    gradientDrawable3.setCornerRadius(f2 * 4.0f);
                    ((RecyclerView.ViewHolder) this).itemView.setBackground(gradientDrawable3);
                }
            }
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final c cVar = c.this;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    c.a.S(cVar, aVar, i, view2);
                }
            });
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(aVar.c());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(i.a(aVar.f(), "true"));
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
        }
    }

    public c(@NotNull CategoryFilterBarView.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-161580603") ? ((Integer) iSurgeon.surgeon$dispatch("-161580603", new Object[]{this})).intValue() : this.b.size();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-908658028")) {
            iSurgeon.surgeon$dispatch("-908658028", new Object[]{this, aVar, Integer.valueOf(i)});
        } else {
            i.f(aVar, "holder");
            aVar.T(this.b.get(i), i);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584420642")) {
            return (a) iSurgeon.surgeon$dispatch("1584420642", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewB = c8.a.b(2131559577, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new a(viewB);
    }

    public final void p(@NotNull List<zz.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-802544698")) {
            iSurgeon.surgeon$dispatch("-802544698", new Object[]{this, list});
        } else {
            this.b = list;
            notifyDataSetChanged();
        }
    }

    public final void submitList(@NotNull List<zz.a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351744077")) {
            iSurgeon.surgeon$dispatch("-351744077", new Object[]{this, list});
        } else {
            this.b = list;
            notifyDataSetChanged();
        }
    }
}
