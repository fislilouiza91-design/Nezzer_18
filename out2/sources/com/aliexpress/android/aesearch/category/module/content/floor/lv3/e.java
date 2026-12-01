package com.aliexpress.android.aesearch.category.module.content.floor.lv3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.global.payment.ui.widgets.w1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a e = new a();

    @NotNull
    public final CategoryLv3FloorHolder$bindGrid$adapter$1 a;

    @NotNull
    public final CategoryLv3FloorHolder$bindGrid$adapter$2 b;

    @NotNull
    public List<hx.g> c = EmptyList.INSTANCE;
    public boolean d;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final int a(a aVar, String str) {
            Object obj;
            aVar.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1255200940")) {
                return ((Integer) iSurgeon.surgeon$dispatch("1255200940", new Object[]{aVar, str})).intValue();
            }
            if (!t.t(str, "#", false)) {
                str = "#".concat(str);
            }
            try {
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = 0;
            }
            return ((Number) obj).intValue();
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;

        public static final class a extends ViewOutlineProvider {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ float a;

            public a(float f) {
                this.a = f;
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(@NotNull View view, @NotNull Outline outline) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1326693654")) {
                    iSurgeon.surgeon$dispatch("-1326693654", new Object[]{this, view, outline});
                    return;
                }
                i.f(view, "view");
                i.f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a);
            }
        }

        public b(@NotNull View view, int i) {
            ViewGroup.LayoutParams layoutParams;
            ViewGroup.LayoutParams layoutParams2;
            super(view);
            iy.a aVar = new iy.a(view);
            this.a = aVar;
            int i2 = (i * SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR) / 156;
            wt.f.a aVar2 = wt.f.a;
            Context context = view.getContext();
            i.e(context, "itemView.context");
            int iA = aVar2.a(context, 4.0f) + i2;
            View viewB = aVar.b(2131364935);
            if (viewB != null && (layoutParams2 = viewB.getLayoutParams()) != null) {
                layoutParams2.width = i;
                layoutParams2.height = iA;
            }
            RemoteImageView remoteImageViewB = aVar.b(2131364934);
            if (remoteImageViewB != null && (layoutParams = remoteImageViewB.getLayoutParams()) != null) {
                layoutParams.width = i2;
                layoutParams.height = i2;
            }
            RemoteImageView remoteImageViewB2 = aVar.b(2131364934);
            if (remoteImageViewB2 != null) {
                Context context2 = view.getContext();
                i.e(context2, "itemView.context");
                float fA = aVar2.a(context2, 6.0f);
                remoteImageViewB2.setClipToOutline(true);
                remoteImageViewB2.setOutlineProvider(new a(fA));
            }
        }

        public final void S(@NotNull hx.g gVar) {
            RemoteImageView remoteImageViewB;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2017404744")) {
                iSurgeon.surgeon$dispatch("2017404744", new Object[]{this, gVar});
                return;
            }
            i.f(gVar, "item");
            iy.a aVar = this.a;
            RemoteImageView remoteImageViewB2 = aVar.b(2131364934);
            if (remoteImageViewB2 != null) {
                remoteImageViewB2.load(gVar.c());
            }
            aVar.q(2131364936, gVar.d());
            String strA = gVar.a();
            String strE = gVar.e();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-478793119")) {
                iSurgeon2.surgeon$dispatch("-478793119", new Object[]{this, strA, strE});
            } else if (strA.length() > 0) {
                wt.f.a aVar2 = wt.f.a;
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                i.e(context, "itemView.context");
                float fA = aVar2.a(context, 6.0f);
                View view = ((RecyclerView.ViewHolder) this).itemView;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(fA);
                gradientDrawable.setColor(a.a(e.e, strA));
                view.setBackground(gradientDrawable);
                if (strE.length() > 0) {
                    aVar.s(2131364936, strE);
                }
            } else {
                ((RecyclerView.ViewHolder) this).itemView.setBackground(null);
                aVar.s(2131364936, "#191919");
            }
            boolean z = gVar.b().length() > 0;
            aVar.t(2131364933, z);
            if (!z || (remoteImageViewB = aVar.b(2131364933)) == null) {
                return;
            }
            remoteImageViewB.load(gVar.b());
        }
    }

    public static final class c extends RecyclerView.ViewHolder {
    }

    public e(@NotNull CategoryLv3FloorHolder$bindGrid$adapter$1 categoryLv3FloorHolder$bindGrid$adapter$1, @NotNull CategoryLv3FloorHolder$bindGrid$adapter$2 categoryLv3FloorHolder$bindGrid$adapter$2) {
        this.a = categoryLv3FloorHolder$bindGrid$adapter$1;
        this.b = categoryLv3FloorHolder$bindGrid$adapter$2;
    }

    public static void p(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-921166622")) {
            iSurgeon.surgeon$dispatch("-921166622", new Object[]{eVar, view});
        } else {
            eVar.b.invoke();
        }
    }

    public static void q(RecyclerView.ViewHolder viewHolder, e eVar, hx.g gVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-434063047")) {
            iSurgeon.surgeon$dispatch("-434063047", new Object[]{viewHolder, eVar, gVar, view});
            return;
        }
        i.f(gVar, "$item");
        int bindingAdapterPosition = ((b) viewHolder).getBindingAdapterPosition();
        if (bindingAdapterPosition == -1 || bindingAdapterPosition >= eVar.c.size()) {
            return;
        }
        eVar.a.invoke(Integer.valueOf(bindingAdapterPosition), gVar);
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1136486383") ? ((Integer) iSurgeon.surgeon$dispatch("-1136486383", new Object[]{this})).intValue() : this.c.size() + (this.d ? 1 : 0);
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1816339000")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1816339000", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        return (this.d && i == this.c.size()) ? 1 : 0;
    }

    public final void onBindViewHolder(@NotNull final RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049915832")) {
            iSurgeon.surgeon$dispatch("-1049915832", new Object[]{this, viewHolder, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder, "holder");
        if (viewHolder instanceof b) {
            final hx.g gVar = this.c.get(i);
            ((b) viewHolder).S(gVar);
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.category.module.content.floor.lv3.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.q(viewHolder, this, gVar, view);
                }
            });
        } else if (viewHolder instanceof c) {
            viewHolder.itemView.setOnClickListener(new w1(this, 1));
        }
    }

    @NotNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082814802")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1082814802", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        Context context = viewGroup.getContext();
        int i2 = context.getResources().getDisplayMetrics().widthPixels;
        wt.f.a aVar = wt.f.a;
        int iA = (int) (((i2 * 0.752f) - (aVar.a(context, 12.0f) * 3)) / 3);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (i != 1) {
            View viewInflate = layoutInflaterFrom.inflate(2131559578, viewGroup, false);
            ViewGroup.LayoutParams layoutParams3 = viewInflate.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iA;
            }
            return new b(viewInflate, iA);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(2131559579, viewGroup, false);
        ViewGroup.LayoutParams layoutParams4 = viewInflate2.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.width = iA;
        }
        c cVar = new c(viewInflate2);
        int i3 = (iA * SecExceptionCode.SEC_ERROR_INIT_LOAD_CLASS_ERROR) / 172;
        Context context2 = viewInflate2.getContext();
        i.e(context2, "itemView.context");
        int iA2 = aVar.a(context2, 4.0f) + i3;
        View viewFindViewById = viewInflate2.findViewById(2131364937);
        if (viewFindViewById != null && (layoutParams2 = viewFindViewById.getLayoutParams()) != null) {
            layoutParams2.width = iA;
            layoutParams2.height = iA2;
        }
        int i4 = (iA * 80) / 172;
        View viewFindViewById2 = viewInflate2.findViewById(2131364938);
        if (viewFindViewById2 != null && (layoutParams = viewFindViewById2.getLayoutParams()) != null) {
            layoutParams.width = i4;
            layoutParams.height = i4;
        }
        return cVar;
    }

    public final void s(@NotNull List<hx.g> list, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718897783")) {
            iSurgeon.surgeon$dispatch("1718897783", new Object[]{this, list, Boolean.valueOf(z)});
            return;
        }
        i.f(list, "newItems");
        this.c = list;
        this.d = z;
        notifyDataSetChanged();
    }
}
