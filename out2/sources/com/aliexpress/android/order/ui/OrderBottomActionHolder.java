package com.aliexpress.android.order.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderTimeTipModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.addon.anc.biz.components.checkout.ANCCheckoutVH;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderBottomActionHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/j;", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class OrderBottomActionHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final LinearLayout a;

    @Nullable
    public final LinearLayout b;

    @Nullable
    public final LinearLayout c;

    @Nullable
    public final LinearLayout d;

    @Nullable
    public final LinearLayout e;

    @Nullable
    public final TextView f;

    @Nullable
    public final TextView g;

    @Nullable
    public final TextView h;

    @Nullable
    public final TextView i;

    @Nullable
    public final TextView j;

    @Nullable
    public final RemoteImageView k;

    @Nullable
    public final RemoteImageView l;

    @Nullable
    public final RemoteImageView m;

    @Nullable
    public final LinearLayout n;

    @Nullable
    public final Button o;

    @Nullable
    public final Button p;

    @Nullable
    public final ImageView q;

    @Nullable
    public CountDownTimer r;

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-266971971")) {
                iSurgeon.surgeon$dispatch("-266971971", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1261477370")) {
                iSurgeon.surgeon$dispatch("1261477370", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
                OrderBottomActionHolder.this.X();
            }
        }
    }

    public static final class b extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ TextView a;
        public final /* synthetic */ OrderBottomActionHolder b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, TextView textView, OrderBottomActionHolder orderBottomActionHolder) {
            super(j, 1000L);
            this.a = textView;
            this.b = orderBottomActionHolder;
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-323852319")) {
                iSurgeon.surgeon$dispatch("-323852319", new Object[]{this});
                return;
            }
            TextView textView = this.a;
            if (textView == null) {
                return;
            }
            textView.setText("00:00:00");
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-864958643")) {
                iSurgeon.surgeon$dispatch("-864958643", new Object[]{this, Long.valueOf(j)});
                return;
            }
            TextView textView = this.a;
            if (textView == null) {
                return;
            }
            textView.setText(OrderBottomActionHolder.W(this.b, j));
        }
    }

    public OrderBottomActionHolder(@NotNull View view) {
        int color;
        super(view);
        this.a = (LinearLayout) view.findViewById(2131362004);
        this.b = (LinearLayout) view.findViewById(2131362006);
        this.c = (LinearLayout) view.findViewById(2131362002);
        this.d = (LinearLayout) view.findViewById(2131362003);
        this.e = (LinearLayout) view.findViewById(2131362005);
        TextView textView = (TextView) view.findViewById(2131362067);
        this.f = textView;
        TextView textView2 = (TextView) view.findViewById(2131362053);
        this.g = textView2;
        TextView textView3 = (TextView) view.findViewById(2131362055);
        this.h = textView3;
        TextView textView4 = (TextView) view.findViewById(2131362061);
        this.i = textView4;
        TextView textView5 = (TextView) view.findViewById(2131362054);
        this.j = textView5;
        TextView textView6 = (TextView) view.findViewById(2131362008);
        TextView textView7 = (TextView) view.findViewById(2131362009);
        this.k = view.findViewById(2131362015);
        this.l = view.findViewById(2131362013);
        this.m = view.findViewById(2131362014);
        this.n = (LinearLayout) view.findViewById(2131361995);
        this.o = (Button) view.findViewById(2131361992);
        this.p = (Button) view.findViewById(2131361993);
        this.q = (ImageView) view.findViewById(2131361998);
        view.addOnAttachStateChangeListener(new a());
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275194177")) {
            iSurgeon.surgeon$dispatch("-1275194177", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "237178697")) {
            color = ((Integer) iSurgeon2.surgeon$dispatch("237178697", new Object[]{this})).intValue();
        } else {
            color = Color.parseColor(dh0.f.d() ? "#F00633" : "#D3031C");
        }
        if (textView != null) {
            textView.setTextColor(color);
        }
        if (textView2 != null) {
            textView2.setTextColor(color);
        }
        if (textView3 != null) {
            textView3.setTextColor(color);
        }
        if (textView4 != null) {
            textView4.setTextColor(color);
        }
        if (textView5 != null) {
            textView5.setTextColor(color);
        }
        if (textView6 != null) {
            textView6.setTextColor(color);
        }
        if (textView7 != null) {
            textView7.setTextColor(color);
        }
    }

    public static void T(OrderBottomActionHolder orderBottomActionHolder, com.aliexpress.android.order.viewmodel.j jVar, List list, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "923415733")) {
            iSurgeon.surgeon$dispatch("923415733", new Object[]{orderBottomActionHolder, jVar, list, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderBottomActionHolder, "this$0");
        kotlin.jvm.internal.i.f(jVar, "$vm");
        kotlin.jvm.internal.i.f(list, "$foldedBtns");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-201256415")) {
            iSurgeon2.surgeon$dispatch("-201256415", new Object[]{orderBottomActionHolder, jVar, list});
            return;
        }
        ImageView imageView = orderBottomActionHolder.q;
        if (imageView == null) {
            return;
        }
        com.aliexpress.android.order.ui.widget.j jVar2 = com.aliexpress.android.order.ui.widget.j.a;
        Context context = ((RecyclerView.ViewHolder) orderBottomActionHolder).itemView.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        jVar2.b(context, imageView, jVar, list);
    }

    public static void U(View view, OrderBottomActionButtonModel orderBottomActionButtonModel, com.aliexpress.android.order.viewmodel.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067831476")) {
            iSurgeon.surgeon$dispatch("-2067831476", new Object[]{jVar, orderBottomActionButtonModel, view});
        } else {
            kotlin.jvm.internal.i.f(jVar, "$vm");
            jVar.Z0(orderBottomActionButtonModel);
        }
    }

    public static void V(com.aliexpress.android.order.viewmodel.j jVar, OrderTimeTipModel orderTimeTipModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959093994")) {
            iSurgeon.surgeon$dispatch("-1959093994", new Object[]{jVar, orderTimeTipModel, view});
        } else {
            kotlin.jvm.internal.i.f(jVar, "$vm");
            jVar.b1(orderTimeTipModel);
        }
    }

    public static final String W(OrderBottomActionHolder orderBottomActionHolder, long j) {
        orderBottomActionHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149893833")) {
            return (String) iSurgeon.surgeon$dispatch("-149893833", new Object[]{orderBottomActionHolder, Long.valueOf(j)});
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % 60), Long.valueOf(timeUnit.toSeconds(j) % 60)}, 3));
    }

    /* JADX WARN: Code duplicated, block: B:200:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:0x019d  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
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
    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        int i;
        int iB;
        CharSequence charSequenceA;
        int i2 = 1;
        ?? r4 = 0;
        final com.aliexpress.android.order.viewmodel.j jVar = (com.aliexpress.android.order.viewmodel.j) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-442794424")) {
            iSurgeon.surgeon$dispatch("-442794424", new Object[]{this, jVar});
            return;
        }
        if (jVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1710100060")) {
            iSurgeon2.surgeon$dispatch("1710100060", new Object[]{this, jVar});
        } else {
            jVar.h1(new kv1.q<String, String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderBottomActionHolder$wireTracking$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (Map<String, String>) obj3);
                    return kotlin.l.a;
                }

                /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:21:0x0059 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:7:0x0031, B:9:0x003c, B:13:0x0042, B:15:0x004d, B:25:0x0080, B:21:0x0059), top: B:29:0x0031 }] */
                /* JADX WARN: Code duplicated, block: B:23:0x007c  */
                /* JADX WARN: Code duplicated, block: B:24:0x007f  */
                /* JADX WARN: Instruction removed from duplicated block: B:21:0x0059, please report this as an issue */
                public final void invoke(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-903980221")) {
                        iSurgeon3.surgeon$dispatch("-903980221", new Object[]{this, str, str2, map});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "pageName");
                    kotlin.jvm.internal.i.f(str2, "clickName");
                    kotlin.jvm.internal.i.f(map, "args");
                    try {
                        ke.f context = ((RecyclerView.ViewHolder) this.this$0).itemView.getContext();
                        String str3 = null;
                        ke.f fVar = context instanceof ke.f ? context : null;
                        String str4 = map.get("spm-cnt");
                        if (str4 == null) {
                            if (fVar != null) {
                                str3 = fVar.getSPM_A() + '.' + fVar.getSPM_B() + ".0.0";
                            }
                            if (str3 == null) {
                                str4 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str4 = str3;
                            }
                        } else {
                            if (str4.length() <= 0) {
                                str4 = null;
                            }
                            if (str4 == null) {
                                if (fVar != null) {
                                    str3 = fVar.getSPM_A() + '.' + fVar.getSPM_B() + ".0.0";
                                }
                                if (str3 == null) {
                                    str4 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str4 = str3;
                                }
                            }
                        }
                        ke.i.E(str, str2, str4, kotlin.collections.i0.s(map));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            });
            jVar.i1(new kv1.q<String, String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderBottomActionHolder$wireTracking$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (Map<String, String>) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1112678524")) {
                        iSurgeon3.surgeon$dispatch("-1112678524", new Object[]{this, str, str2, map});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "pageName");
                    kotlin.jvm.internal.i.f(str2, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                    kotlin.jvm.internal.i.f(map, "args");
                    try {
                        String str3 = map.get("spm-cnt");
                        if (str3 == null) {
                            str3 = InitSecurityBridge.BLANK_STRING;
                        }
                        ke.i.e(str, str2, str3, map);
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            });
        }
        EmptyList emptyList = (List) jVar.Y0().d();
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "1016082269");
        Button button = this.o;
        Button button2 = this.p;
        if (zSupport) {
            iSurgeon3.surgeon$dispatch("1016082269", new Object[]{this, jVar, emptyList});
        } else {
            Iterator it = kotlin.collections.r.g(new Button[]{button2, button}).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                Button button3 = (Button) next;
                final OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) kotlin.collections.y.J(i3, emptyList);
                if (orderBottomActionButtonModel != null) {
                    if (button3 != 0) {
                        button3.setVisibility(r4);
                    }
                    String str = InitSecurityBridge.BLANK_STRING;
                    if (button3 != 0) {
                        String text = orderBottomActionButtonModel.getText();
                        if (text == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(button3, text)) == null) {
                            charSequenceA = InitSecurityBridge.BLANK_STRING;
                        }
                        button3.setText(charSequenceA);
                    }
                    String displayType = orderBottomActionButtonModel.getDisplayType();
                    if (displayType == null) {
                        displayType = InitSecurityBridge.BLANK_STRING;
                    }
                    int iP0 = jVar.P0(displayType);
                    String displayType2 = orderBottomActionButtonModel.getDisplayType();
                    if (displayType2 != null) {
                        str = displayType2;
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-260395751")) {
                        Object objValueOf = Integer.valueOf(iP0);
                        Object[] objArr = new Object[4];
                        objArr[r4] = this;
                        objArr[i2] = button3;
                        objArr[2] = str;
                        objArr[3] = objValueOf;
                        iSurgeon4.surgeon$dispatch("-260395751", objArr);
                    } else {
                        if (button3 != 0) {
                            String strY = Y(str);
                            button3.setTypeface(Typeface.create(button3.getTypeface(), i2));
                            button3.setAllCaps(r4);
                            button3.setStateListAnimator(null);
                            float f = button3.getResources().getDisplayMetrics().density;
                            int i5 = (int) (f * 1.0f);
                            int i6 = (int) (16 * f);
                            boolean zD = dh0.f.d();
                            int iB2 = ContextCompat.b(button3.getContext(), 2131099822);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setCornerRadius(f * 100.0f);
                            if (kotlin.jvm.internal.i.a(strY, "primary")) {
                                gradientDrawable.setColor(iP0);
                            } else {
                                if (!kotlin.jvm.internal.i.a(strY, "primary_outline")) {
                                    i = 0;
                                    gradientDrawable.setColor(0);
                                    gradientDrawable.setStroke(i5, iB2);
                                } else if (zD) {
                                    gradientDrawable.setColor(0);
                                    gradientDrawable.setStroke(i5, iP0);
                                } else {
                                    gradientDrawable.setColor(-1);
                                    gradientDrawable.setStroke(i5, iP0);
                                }
                                button3.setBackground(gradientDrawable);
                                button3.setStateListAnimator(null);
                                button3.setElevation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                button3.setTranslationZ(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                                button3.setPadding(i6, i, i6, i);
                                iB = ContextCompat.b(button3.getContext(), 2131099823);
                                if (!kotlin.jvm.internal.i.a(strY, "primary")) {
                                    iP0 = -1;
                                } else if (kotlin.jvm.internal.i.a(strY, "primary_outline")) {
                                    iP0 = iB;
                                } else if (zD) {
                                    iP0 = -1;
                                }
                                button3.setTextColor(iP0);
                            }
                            i = 0;
                            button3.setBackground(gradientDrawable);
                            button3.setStateListAnimator(null);
                            button3.setElevation(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                            button3.setTranslationZ(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                            button3.setPadding(i6, i, i6, i);
                            iB = ContextCompat.b(button3.getContext(), 2131099823);
                            if (!kotlin.jvm.internal.i.a(strY, "primary")) {
                                iP0 = -1;
                            } else if (kotlin.jvm.internal.i.a(strY, "primary_outline")) {
                                iP0 = iB;
                            } else if (zD) {
                                iP0 = -1;
                            }
                            button3.setTextColor(iP0);
                        }
                        if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE)) {
                            if (button3 != 0) {
                                button3.setAlpha(0.3f);
                            }
                        } else if (button3 != 0) {
                            button3.setAlpha(1.0f);
                        }
                        if (button3 != 0) {
                            final int i7 = 0;
                            button3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.h
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    switch (i7) {
                                        case 0:
                                            OrderBottomActionHolder.U(view, (OrderBottomActionButtonModel) orderBottomActionButtonModel, (com.aliexpress.android.order.viewmodel.j) jVar);
                                            break;
                                        default:
                                            td1.f.p((td1.f) jVar, orderBottomActionButtonModel, view);
                                            break;
                                    }
                                }
                            });
                        }
                    }
                    if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE)) {
                        if (button3 != 0) {
                            button3.setAlpha(0.3f);
                        }
                    } else if (button3 != 0) {
                        button3.setAlpha(1.0f);
                    }
                    if (button3 != 0) {
                        final int i8 = 0;
                        button3.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.h
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                switch (i8) {
                                    case 0:
                                        OrderBottomActionHolder.U(view, (OrderBottomActionButtonModel) orderBottomActionButtonModel, (com.aliexpress.android.order.viewmodel.j) jVar);
                                        break;
                                    default:
                                        td1.f.p((td1.f) jVar, orderBottomActionButtonModel, view);
                                        break;
                                }
                            }
                        });
                    }
                } else {
                    emptyList = emptyList;
                    it = it;
                    if (button3 != 0) {
                        button3.setVisibility(8);
                    }
                }
                i3 = i4;
                emptyList = emptyList;
                it = it;
                i2 = 1;
                r4 = 0;
            }
        }
        final EmptyList emptyList2 = (List) jVar.V0().d();
        if (emptyList2 == null) {
            emptyList2 = EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon5, "-1489581147");
        ImageView imageView = this.q;
        if (zSupport2) {
            iSurgeon5.surgeon$dispatch("-1489581147", new Object[]{this, jVar, emptyList2});
        } else {
            final int i9 = 0;
            if (!((Collection) emptyList2).isEmpty()) {
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                if (imageView != null) {
                    imageView.setColorFilter(ContextCompat.b(imageView.getContext(), 2131099826));
                }
                if (imageView != null) {
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i9) {
                                case 0:
                                    OrderBottomActionHolder.T((OrderBottomActionHolder) this, (com.aliexpress.android.order.viewmodel.j) jVar, (List) emptyList2, view);
                                    break;
                                default:
                                    ANCCheckoutVH.VH.V((ANCCheckoutVH) this, (ANCCheckoutVH.VH) jVar, (fi0.b) emptyList2, view);
                                    break;
                            }
                        }
                    });
                }
            } else if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1389287163")) {
            iSurgeon6.surgeon$dispatch("1389287163", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.n;
            if (linearLayout != null) {
                Object parent = linearLayout.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view != null) {
                    float f2 = view.getResources().getDisplayMetrics().density;
                    int i11 = (int) (12 * f2);
                    com.aliexpress.android.order.ui.widget.a aVar2 = com.aliexpress.android.order.ui.widget.a.a;
                    aVar2.a(view, kotlin.collections.o.l(new Button[]{button2, button}), i11, aVar2.b(i11, imageView), (int) (80 * f2));
                }
            }
        }
        Object obj = (com.aliexpress.android.order.viewmodel.j.b) jVar.T0().d();
        if (obj == null) {
            obj = com.aliexpress.android.order.viewmodel.j.b.c.a;
        }
        kotlin.jvm.internal.i.e(obj, "vm.countdownLayoutType.v….CountdownLayoutType.None");
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "1017520044")) {
            iSurgeon7.surgeon$dispatch("1017520044", new Object[]{this, jVar, obj});
        } else {
            LinearLayout linearLayout2 = this.a;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.c;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            LinearLayout linearLayout5 = this.d;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            LinearLayout linearLayout6 = this.e;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(8);
            }
            X();
            if (!obj.equals(com.aliexpress.android.order.viewmodel.j.b.c.a)) {
                if (obj.equals(com.aliexpress.android.order.viewmodel.j.b.e.a)) {
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(0);
                    }
                    TextView textView = this.f;
                    if (textView != null) {
                        textView.setText(jVar.W0());
                    }
                    Z(jVar, this.m);
                } else if (obj.equals(com.aliexpress.android.order.viewmodel.j.b.a.a)) {
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    a0(jVar.U0(), this.g);
                } else if (obj.equals(com.aliexpress.android.order.viewmodel.j.b.C0075b.a)) {
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                    }
                    a0(jVar.U0(), this.h);
                    Z(jVar, this.k);
                } else if (obj.equals(com.aliexpress.android.order.viewmodel.j.b.d.a)) {
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    if (linearLayout6 != null) {
                        linearLayout6.setVisibility(0);
                    }
                    TextView textView2 = this.i;
                    if (textView2 != null) {
                        textView2.setText(jVar.W0());
                    }
                    a0(jVar.U0(), this.j);
                    Z(jVar, this.l);
                }
            }
        }
        jVar.e1();
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-391542370")) {
            iSurgeon.surgeon$dispatch("-391542370", new Object[]{this});
            return;
        }
        CountDownTimer countDownTimer = this.r;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.r = null;
    }

    @NotNull
    public String Y(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1140962960")) {
            return (String) iSurgeon.surgeon$dispatch("-1140962960", new Object[]{this, str});
        }
        return str.equals("primary_outline") ? InitSecurityBridge.BLANK_STRING : str;
    }

    public final void Z(com.aliexpress.android.order.viewmodel.j jVar, RemoteImageView remoteImageView) {
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434952540")) {
            iSurgeon.surgeon$dispatch("-1434952540", new Object[]{this, jVar, remoteImageView});
            return;
        }
        OrderTimeTipModel orderTimeTipModelX0 = jVar.X0();
        if (orderTimeTipModelX0 == null) {
            return;
        }
        String icon = orderTimeTipModelX0.getIcon();
        if (icon != null && icon.length() != 0) {
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            if (remoteImageView != null) {
                remoteImageView.load(icon);
            }
        } else if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        if (remoteImageView != null) {
            remoteImageView.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.headerimage.q(jVar, orderTimeTipModelX0, i));
        }
    }

    public final void a0(long j, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "96025414")) {
            iSurgeon.surgeon$dispatch("96025414", new Object[]{this, Long.valueOf(j), textView});
            return;
        }
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            this.r = new b(jCurrentTimeMillis, textView, this).start();
        } else {
            if (textView == null) {
                return;
            }
            textView.setText("00:00:00");
        }
    }
}
