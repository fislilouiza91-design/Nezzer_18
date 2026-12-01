package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavUiType;
import com.aliexpress.module.placeorder.biz.components.address_checkout.data.MailingAddressView;
import com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.AddressVH;
import com.aliexpress.w.library.page.open.fragment.OpenSetAddressFragment;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final int d = View.generateViewId();
    public static final int e = View.generateViewId();
    public static final int f = View.generateViewId();

    @NotNull
    public final SmartNavBarView$adapter$1 a;

    @NotNull
    public List<d> b = EmptyList.INSTANCE;
    public int c;

    public final class a extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final iy.a a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull b bVar, View view) {
            super(view);
            i.f(view, "itemView");
            this.b = bVar;
            this.a = new iy.a(view);
        }

        public static void S(b bVar, d dVar, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1367709962")) {
                iSurgeon.surgeon$dispatch("1367709962", new Object[]{bVar, dVar, view});
            } else {
                i.f(dVar, "$item");
                bVar.a.invoke(dVar);
            }
        }

        public final void T(@NotNull final d dVar) {
            RemoteImageView remoteImageViewB;
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "539397461")) {
                iSurgeon.surgeon$dispatch("539397461", new Object[]{this, dVar});
                return;
            }
            i.f(dVar, "item");
            int i2 = b.f;
            String strH = dVar.h();
            iy.a aVar = this.a;
            aVar.q(i2, strH);
            aVar.t(b.d, dVar.f());
            int i3 = b.e;
            aVar.t(i3, dVar.e());
            if (dVar.e() && (remoteImageViewB = aVar.b(i3)) != null) {
                remoteImageViewB.load(dVar.b());
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "334579362")) {
                iSurgeon2.surgeon$dispatch("334579362", new Object[]{this, dVar});
            } else {
                float f = com.alibaba.felin.core.popup.a.c(((RecyclerView.ViewHolder) this).itemView).density;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(6 * f);
                if (dVar.d()) {
                    gradientDrawable.setColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
                    gradientDrawable.setStroke((int) (1 * f), Color.parseColor("#7A49FF"));
                    aVar.r(i2, Color.parseColor("#7A49FF"));
                } else if (dVar.j()) {
                    gradientDrawable.setColor(Color.parseColor("#F0F3F7"));
                    aVar.r(i2, Color.parseColor("#191919"));
                } else {
                    gradientDrawable.setColor(Color.parseColor(CommonSearchBar.FOREGROUND_LIGHT));
                    gradientDrawable.setStroke(1, Color.parseColor("#C0C8D3"));
                    aVar.r(i2, Color.parseColor("#191919"));
                }
                ((RecyclerView.ViewHolder) this).itemView.setBackground(gradientDrawable);
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "1040576529");
            final b bVar = this.b;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("1040576529", new Object[]{this, dVar});
            } else {
                RecyclerView.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
                RecyclerView.LayoutParams layoutParams2 = layoutParams instanceof RecyclerView.LayoutParams ? layoutParams : null;
                if (layoutParams2 != null) {
                    int iS = dVar.c() == 0 ? bVar.s() : 0;
                    if (layoutParams2.getMarginStart() != iS) {
                        layoutParams2.setMarginStart(iS);
                        ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(layoutParams2);
                    }
                }
            }
            ((RecyclerView.ViewHolder) this).itemView.setContentDescription(dVar.a());
            ((RecyclerView.ViewHolder) this).itemView.setSelected(dVar.d());
            ((RecyclerView.ViewHolder) this).itemView.setImportantForAccessibility(1);
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            b.a.S((b) bVar, (d) dVar, view);
                            break;
                        case 1:
                            AddressVH.create.1.W((com.aliexpress.module.placeorder.biz.components_v2.address_checkout2.galaxy.b) bVar, (MailingAddressView) dVar, view);
                            break;
                        default:
                            me1.d.S((OpenSetAddressFragment.adapter.1) bVar, (me1.a) dVar, view);
                            break;
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0047b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SmartNavUiType.values().length];
            iArr[SmartNavUiType.RESEARCH_TEXT.ordinal()] = 1;
            iArr[SmartNavUiType.RESEARCH_IMAGE_TEXT.ordinal()] = 2;
            a = iArr;
        }
    }

    public static final class c extends ViewOutlineProvider {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ float a;

        public c(float f) {
            this.a = f;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(@NotNull View view, @NotNull Outline outline) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1873559022")) {
                iSurgeon.surgeon$dispatch("-1873559022", new Object[]{this, view, outline});
                return;
            }
            i.f(view, "view");
            i.f(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a);
        }
    }

    public b(@NotNull SmartNavBarView$adapter$1 smartNavBarView$adapter$1) {
        this.a = smartNavBarView$adapter$1;
    }

    public static final int p(float f2, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1526503700") ? ((Integer) iSurgeon.surgeon$dispatch("-1526503700", new Object[]{Float.valueOf(f2), Integer.valueOf(i)})).intValue() : (int) (i * f2);
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2102961275") ? ((Integer) iSurgeon.surgeon$dispatch("-2102961275", new Object[]{this})).intValue() : this.b.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "586222508") ? ((Integer) iSurgeon.surgeon$dispatch("586222508", new Object[]{this, Integer.valueOf(i)})).intValue() : this.b.get(i).i().ordinal();
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059477026")) {
            iSurgeon.surgeon$dispatch("-2059477026", new Object[]{this, aVar, Integer.valueOf(i)});
        } else {
            i.f(aVar, "holder");
            aVar.T(this.b.get(i));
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
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840635928")) {
            return (a) iSurgeon.surgeon$dispatch("840635928", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        SmartNavUiType smartNavUiType = SmartNavUiType.values()[i];
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1251322792")) {
            view = (View) iSurgeon2.surgeon$dispatch("-1251322792", new Object[]{this, context, smartNavUiType});
        } else {
            float f2 = context.getResources().getDisplayMetrics().density;
            SmartNavUiType smartNavUiType2 = SmartNavUiType.FILTER_IMAGE_TEXT;
            int i2 = f;
            int i3 = e;
            if (smartNavUiType == smartNavUiType2) {
                SmartNavAdapter$createItemView$1 smartNavAdapter$createItemView$1 = new SmartNavAdapter$createItemView$1(f2);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "52775482")) {
                    view = (View) iSurgeon3.surgeon$dispatch("52775482", new Object[]{this, context, smartNavAdapter$createItemView$1});
                } else {
                    linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setGravity(1);
                    RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(((Number) smartNavAdapter$createItemView$1.invoke(56)).intValue(), ((Number) smartNavAdapter$createItemView$1.invoke(85)).intValue());
                    layoutParams.setMarginEnd(((Number) smartNavAdapter$createItemView$1.invoke(8)).intValue());
                    linearLayout.setLayoutParams(layoutParams);
                    linearLayout.setPadding(0, ((Number) smartNavAdapter$createItemView$1.invoke(6)).intValue(), 0, 0);
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setLayoutParams(new LinearLayout.LayoutParams(((Number) smartNavAdapter$createItemView$1.invoke(46)).intValue(), ((Number) smartNavAdapter$createItemView$1.invoke(46)).intValue()));
                    RemoteImageView remoteImageView = new RemoteImageView(context);
                    remoteImageView.setId(i3);
                    remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    remoteImageView.setBackgroundColor(-1);
                    remoteImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    q(remoteImageView, smartNavAdapter$createItemView$1);
                    frameLayout.addView(remoteImageView);
                    View view2 = new View(context);
                    view2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(((Number) smartNavAdapter$createItemView$1.invoke(4)).intValue());
                    gradientDrawable.setColor(Color.parseColor("#0F003377"));
                    view2.setBackground(gradientDrawable);
                    frameLayout.addView(view2);
                    linearLayout.addView(frameLayout);
                    TextView textView = new TextView(context);
                    textView.setId(i2);
                    textView.setGravity(49);
                    textView.setMaxLines(2);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setTextSize(10.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(((Number) smartNavAdapter$createItemView$1.invoke(52)).intValue(), -2);
                    layoutParams2.topMargin = ((Number) smartNavAdapter$createItemView$1.invoke(4)).intValue();
                    layoutParams2.bottomMargin = ((Number) smartNavAdapter$createItemView$1.invoke(4)).intValue();
                    textView.setLayoutParams(layoutParams2);
                    linearLayout.addView(textView);
                    view = linearLayout;
                }
            } else {
                SmartNavAdapter$createItemView$2 smartNavAdapter$createItemView$2 = new SmartNavAdapter$createItemView$2(f2);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1914813587")) {
                    view = (View) iSurgeon4.surgeon$dispatch("-1914813587", new Object[]{this, context, smartNavUiType, smartNavAdapter$createItemView$2});
                } else {
                    linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    SmartNavUiType smartNavUiType3 = SmartNavUiType.RESEARCH_IMAGE_TEXT;
                    linearLayout.setPadding(((Number) smartNavAdapter$createItemView$2.invoke(smartNavUiType == smartNavUiType3 ? 4 : 6)).intValue(), 0, ((Number) smartNavAdapter$createItemView$2.invoke(6)).intValue(), 0);
                    RecyclerView.LayoutParams layoutParams3 = new RecyclerView.LayoutParams(smartNavUiType == smartNavUiType3 ? ((Number) smartNavAdapter$createItemView$2.invoke(104)).intValue() : -2, ((Number) smartNavAdapter$createItemView$2.invoke(Integer.valueOf(smartNavUiType == smartNavUiType3 ? 40 : 28))).intValue());
                    layoutParams3.setMarginEnd(((Number) smartNavAdapter$createItemView$2.invoke(8)).intValue());
                    linearLayout.setLayoutParams(layoutParams3);
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "981884997")) {
                        iSurgeon5.surgeon$dispatch("981884997", new Object[]{this, linearLayout, context, smartNavUiType, smartNavAdapter$createItemView$2});
                    } else {
                        int i4 = C0047b.a[smartNavUiType.ordinal()];
                        if (i4 == 1) {
                            ImageView imageView = new ImageView(context);
                            imageView.setId(d);
                            imageView.setImageResource(2131233877);
                            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(((Number) smartNavAdapter$createItemView$2.invoke(14)).intValue(), ((Number) smartNavAdapter$createItemView$2.invoke(14)).intValue());
                            layoutParams4.setMarginEnd(((Number) smartNavAdapter$createItemView$2.invoke(4)).intValue());
                            imageView.setLayoutParams(layoutParams4);
                            linearLayout.addView(imageView);
                        } else if (i4 == 2) {
                            RemoteImageView remoteImageView2 = new RemoteImageView(context);
                            remoteImageView2.setId(i3);
                            remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(((Number) smartNavAdapter$createItemView$2.invoke(32)).intValue(), ((Number) smartNavAdapter$createItemView$2.invoke(32)).intValue());
                            layoutParams5.setMarginEnd(((Number) smartNavAdapter$createItemView$2.invoke(4)).intValue());
                            remoteImageView2.setLayoutParams(layoutParams5);
                            q(remoteImageView2, smartNavAdapter$createItemView$2);
                            linearLayout.addView(remoteImageView2);
                        }
                    }
                    TextView textView2 = new TextView(context);
                    textView2.setId(i2);
                    textView2.setGravity(16);
                    textView2.setMaxLines(smartNavUiType != smartNavUiType3 ? 1 : 2);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    textView2.setTextSize(12.0f);
                    textView2.setMaxWidth(((Number) smartNavAdapter$createItemView$2.invoke(242)).intValue());
                    textView2.setTextColor(Color.parseColor("#191919"));
                    linearLayout.addView(textView2);
                    view = linearLayout;
                }
            }
        }
        return new a(this, view);
    }

    public final void q(RemoteImageView remoteImageView, l<? super Integer, Integer> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "342125474")) {
            iSurgeon.surgeon$dispatch("342125474", new Object[]{this, remoteImageView, lVar});
            return;
        }
        float fIntValue = ((Number) lVar.invoke(4)).intValue();
        remoteImageView.setClipToOutline(true);
        remoteImageView.setOutlineProvider(new c(fIntValue));
    }

    public final int s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1882391640") ? ((Integer) iSurgeon.surgeon$dispatch("1882391640", new Object[]{this})).intValue() : this.c;
    }

    public final void submitList(@NotNull List<d> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1773952653")) {
            iSurgeon.surgeon$dispatch("-1773952653", new Object[]{this, list});
            return;
        }
        i.f(list, "newItems");
        this.b = list;
        notifyDataSetChanged();
    }

    public final void t(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "975867978")) {
            iSurgeon.surgeon$dispatch("975867978", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.c = i;
        }
    }
}
