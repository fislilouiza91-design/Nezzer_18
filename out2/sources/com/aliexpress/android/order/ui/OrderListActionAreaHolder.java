package com.aliexpress.android.order.ui;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.order.types.OrderTimeTipModel;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipHostLayout;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderListActionAreaHolder;", "Lcom/aliexpress/android/order/ui/OrderBaseFloorHolder;", "Lcom/aliexpress/android/order/viewmodel/j;", "b", "CountdownDisplay", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderListActionAreaHolder extends OrderBaseFloorHolder<com.aliexpress.android.order.viewmodel.j> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b w = new b();

    @Nullable
    public final LinearLayout a;

    @Nullable
    public final TextView b;

    @Nullable
    public final TextView c;

    @Nullable
    public final TextView d;

    @Nullable
    public final LinearLayout e;

    @Nullable
    public final LinearLayout f;

    @Nullable
    public final LinearLayout g;

    @Nullable
    public final LinearLayout h;

    @Nullable
    public final LinearLayout i;

    @Nullable
    public final TextView j;

    @Nullable
    public final TextView k;

    @Nullable
    public final TextView l;

    @Nullable
    public final TextView m;

    @Nullable
    public final TextView n;

    @Nullable
    public final RemoteImageView o;

    @Nullable
    public final RemoteImageView p;

    @Nullable
    public final RemoteImageView q;

    @Nullable
    public final LinearLayout r;

    @Nullable
    public final RemoteImageView s;

    @Nullable
    public final TextView t;

    @Nullable
    public final OrderActionTipHostLayout u;

    @Nullable
    public CountDownTimer v;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/android/order/ui/OrderListActionAreaHolder$CountdownDisplay;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NONE", "TEXT_TIP", "CLOCK_ONLY", "CLOCK_TIP", "PREFIX_CLOCK_TIP", "TIP_ONLY", "PREFIX_TIP", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum CountdownDisplay {
        NONE,
        TEXT_TIP,
        CLOCK_ONLY,
        CLOCK_TIP,
        PREFIX_CLOCK_TIP,
        TIP_ONLY,
        PREFIX_TIP
    }

    public static final class a implements View.OnAttachStateChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "350047005")) {
                iSurgeon.surgeon$dispatch("350047005", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1511226458")) {
                iSurgeon.surgeon$dispatch("1511226458", new Object[]{this, view});
            } else {
                kotlin.jvm.internal.i.f(view, "v");
                OrderListActionAreaHolder.this.X();
            }
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final CountdownDisplay a(@NotNull com.aliexpress.android.order.viewmodel.j.b bVar, long j, long j2) throws NoWhenBranchMatchedException {
            boolean zBooleanValue = true;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1860610670")) {
                return (CountdownDisplay) iSurgeon.surgeon$dispatch("1860610670", new Object[]{this, bVar, Long.valueOf(j), Long.valueOf(j2)});
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1059619644")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1059619644", new Object[]{this, Long.valueOf(j), Long.valueOf(j2)})).booleanValue();
            } else {
                long j3 = j - j2;
                if (j3 <= 0 || j3 >= 86400000) {
                    zBooleanValue = false;
                }
            }
            if (bVar.equals(com.aliexpress.android.order.viewmodel.j.b.c.a)) {
                return CountdownDisplay.NONE;
            }
            if (bVar.equals(com.aliexpress.android.order.viewmodel.j.b.e.a)) {
                return CountdownDisplay.TEXT_TIP;
            }
            if (bVar.equals(com.aliexpress.android.order.viewmodel.j.b.a.a)) {
                return zBooleanValue ? CountdownDisplay.CLOCK_ONLY : CountdownDisplay.NONE;
            }
            if (bVar.equals(com.aliexpress.android.order.viewmodel.j.b.C0075b.a)) {
                return zBooleanValue ? CountdownDisplay.CLOCK_TIP : CountdownDisplay.TIP_ONLY;
            }
            if (bVar.equals(com.aliexpress.android.order.viewmodel.j.b.d.a)) {
                return zBooleanValue ? CountdownDisplay.PREFIX_CLOCK_TIP : CountdownDisplay.PREFIX_TIP;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CountdownDisplay.values().length];
            iArr[CountdownDisplay.NONE.ordinal()] = 1;
            iArr[CountdownDisplay.TEXT_TIP.ordinal()] = 2;
            iArr[CountdownDisplay.CLOCK_ONLY.ordinal()] = 3;
            iArr[CountdownDisplay.CLOCK_TIP.ordinal()] = 4;
            iArr[CountdownDisplay.TIP_ONLY.ordinal()] = 5;
            iArr[CountdownDisplay.PREFIX_CLOCK_TIP.ordinal()] = 6;
            iArr[CountdownDisplay.PREFIX_TIP.ordinal()] = 7;
            a = iArr;
        }
    }

    public OrderListActionAreaHolder(@NotNull View view) {
        super(view);
        this.a = (LinearLayout) view.findViewById(2131361994);
        this.b = (TextView) view.findViewById(2131361992);
        this.c = (TextView) view.findViewById(2131361993);
        this.d = (TextView) view.findViewById(2131361998);
        this.e = (LinearLayout) view.findViewById(2131362004);
        this.f = (LinearLayout) view.findViewById(2131362006);
        this.g = (LinearLayout) view.findViewById(2131362002);
        this.h = (LinearLayout) view.findViewById(2131362003);
        this.i = (LinearLayout) view.findViewById(2131362005);
        this.j = (TextView) view.findViewById(2131362067);
        this.k = (TextView) view.findViewById(2131362053);
        this.l = (TextView) view.findViewById(2131362055);
        this.m = (TextView) view.findViewById(2131362061);
        this.n = (TextView) view.findViewById(2131362054);
        this.o = view.findViewById(2131362015);
        this.p = view.findViewById(2131362013);
        this.q = view.findViewById(2131362014);
        this.r = (LinearLayout) view.findViewById(2131362000);
        this.s = view.findViewById(2131362010);
        this.t = (TextView) view.findViewById(2131362049);
        this.u = view instanceof OrderActionTipHostLayout ? (OrderActionTipHostLayout) view : null;
        view.addOnAttachStateChangeListener(new a());
    }

    public static void T(View view, OrderBottomActionButtonModel orderBottomActionButtonModel, com.aliexpress.android.order.viewmodel.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-408257754")) {
            iSurgeon.surgeon$dispatch("-408257754", new Object[]{orderBottomActionButtonModel, jVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(jVar, "$vm");
        OrderBottomActionButtonModel.ActionTip tip = orderBottomActionButtonModel.getTip();
        String text = tip != null ? tip.getText() : null;
        if (text != null && text.length() != 0) {
            OrderActionTipScheduler.a.f();
        }
        jVar.Z0(orderBottomActionButtonModel);
    }

    public static void U(OrderListActionAreaHolder orderListActionAreaHolder, com.aliexpress.android.order.viewmodel.j jVar, List list, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1493271733")) {
            iSurgeon.surgeon$dispatch("1493271733", new Object[]{orderListActionAreaHolder, jVar, list, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderListActionAreaHolder, "this$0");
        kotlin.jvm.internal.i.f(jVar, "$vm");
        kotlin.jvm.internal.i.f(list, "$foldedBtns");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-616759359")) {
            iSurgeon2.surgeon$dispatch("-616759359", new Object[]{orderListActionAreaHolder, jVar, list});
            return;
        }
        TextView textView = orderListActionAreaHolder.d;
        if (textView == null) {
            return;
        }
        com.aliexpress.android.order.ui.widget.j jVar2 = com.aliexpress.android.order.ui.widget.j.a;
        Context context = ((RecyclerView.ViewHolder) orderListActionAreaHolder).itemView.getContext();
        kotlin.jvm.internal.i.e(context, "itemView.context");
        jVar2.b(context, textView, jVar, list);
    }

    public static void V(com.aliexpress.android.order.viewmodel.j jVar, OrderTimeTipModel orderTimeTipModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1594971830")) {
            iSurgeon.surgeon$dispatch("1594971830", new Object[]{jVar, orderTimeTipModel, view});
        } else {
            kotlin.jvm.internal.i.f(jVar, "$vm");
            jVar.b1(orderTimeTipModel);
        }
    }

    public static final String W(OrderListActionAreaHolder orderListActionAreaHolder, long j) {
        orderListActionAreaHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334197143")) {
            return (String) iSurgeon.surgeon$dispatch("1334197143", new Object[]{orderListActionAreaHolder, Long.valueOf(j)});
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toHours(j)), Long.valueOf(timeUnit.toMinutes(j) % 60), Long.valueOf(timeUnit.toSeconds(j) % 60)}, 3));
    }

    /* JADX WARN: Code duplicated, block: B:294:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    @Override // com.aliexpress.android.order.ui.OrderBaseFloorHolder
    public final void S(dt.a aVar) {
        float f;
        CharSequence charSequenceA;
        Object next;
        JSONObject extMap;
        OrderActionTipScheduler.a aVar2;
        TextView textView;
        int i = 0;
        int i2 = 1;
        final com.aliexpress.android.order.viewmodel.j jVar = (com.aliexpress.android.order.viewmodel.j) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-238775128")) {
            iSurgeon.surgeon$dispatch("-238775128", new Object[]{this, jVar});
            return;
        }
        if (jVar == null) {
            return;
        }
        String str = "#191919";
        if (dh0.f.d()) {
            ((RecyclerView.ViewHolder) this).itemView.setBackgroundColor(Color.parseColor("#191919"));
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-555236356")) {
            iSurgeon2.surgeon$dispatch("-555236356", new Object[]{this, jVar});
        } else {
            jVar.h1(new kv1.q<String, String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListActionAreaHolder$wireTracking$1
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
                public final void invoke(@NotNull String str2, @NotNull String str3, @NotNull Map<String, String> map) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "281247971")) {
                        iSurgeon3.surgeon$dispatch("281247971", new Object[]{this, str2, str3, map});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str2, "pageName");
                    kotlin.jvm.internal.i.f(str3, "clickName");
                    kotlin.jvm.internal.i.f(map, "args");
                    try {
                        ke.f context = ((RecyclerView.ViewHolder) this.this$0).itemView.getContext();
                        String str4 = null;
                        ke.f fVar = context instanceof ke.f ? context : null;
                        String str5 = map.get("spm-cnt");
                        if (str5 == null) {
                            if (fVar != null) {
                                str4 = fVar.getSPM_A() + '.' + fVar.getSPM_B() + ".0.0";
                            }
                            if (str4 == null) {
                                str5 = InitSecurityBridge.BLANK_STRING;
                            } else {
                                str5 = str4;
                            }
                        } else {
                            if (str5.length() <= 0) {
                                str5 = null;
                            }
                            if (str5 == null) {
                                if (fVar != null) {
                                    str4 = fVar.getSPM_A() + '.' + fVar.getSPM_B() + ".0.0";
                                }
                                if (str4 == null) {
                                    str5 = InitSecurityBridge.BLANK_STRING;
                                } else {
                                    str5 = str4;
                                }
                            }
                        }
                        ke.i.E(str2, str3, str5, kotlin.collections.i0.s(map));
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th) {
                        Result.constructor-impl(kotlin.g.a(th));
                    }
                }
            });
            jVar.i1(new kv1.q<String, String, Map<String, ? extends String>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.OrderListActionAreaHolder$wireTracking$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (Map<String, String>) obj3);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str2, @NotNull String str3, @NotNull Map<String, String> map) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "72549668")) {
                        iSurgeon3.surgeon$dispatch("72549668", new Object[]{this, str2, str3, map});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str2, "pageName");
                    kotlin.jvm.internal.i.f(str3, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
                    kotlin.jvm.internal.i.f(map, "args");
                    try {
                        String str4 = map.get("spm-cnt");
                        if (str4 == null) {
                            str4 = InitSecurityBridge.BLANK_STRING;
                        }
                        ke.i.e(str2, str3, str4, map);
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
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "891546877");
        TextView textView2 = this.c;
        TextView textView3 = this.b;
        if (zSupport) {
            iSurgeon3.surgeon$dispatch("891546877", new Object[]{this, jVar, emptyList});
        } else {
            int i3 = 0;
            for (Object obj : kotlin.collections.r.g(new TextView[]{textView3, textView2})) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                TextView textView4 = (TextView) obj;
                final OrderBottomActionButtonModel orderBottomActionButtonModel = (OrderBottomActionButtonModel) kotlin.collections.y.J(i3, emptyList);
                if (orderBottomActionButtonModel != null) {
                    if (textView4 != null) {
                        textView4.setVisibility(i);
                    }
                    if (textView4 != null) {
                        String text = orderBottomActionButtonModel.getText();
                        if (text == null || (charSequenceA = com.aliexpress.htmlspannable.a.a(textView4, text)) == null) {
                            charSequenceA = InitSecurityBridge.BLANK_STRING;
                        }
                        textView4.setText(charSequenceA);
                    }
                    String displayType = orderBottomActionButtonModel.getDisplayType();
                    if (displayType == null) {
                        displayType = InitSecurityBridge.BLANK_STRING;
                    }
                    int iP0 = jVar.P0(displayType);
                    String displayType2 = orderBottomActionButtonModel.getDisplayType();
                    String str2 = displayType2 == null ? InitSecurityBridge.BLANK_STRING : displayType2;
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-403494023")) {
                        Integer numValueOf = Integer.valueOf(iP0);
                        Object[] objArr = new Object[4];
                        objArr[0] = this;
                        objArr[i2] = textView4;
                        objArr[2] = str2;
                        objArr[3] = numValueOf;
                        iSurgeon4.surgeon$dispatch("-403494023", objArr);
                    } else {
                        if (textView4 != null) {
                            textView4.setTypeface(Typeface.create(textView4.getTypeface(), i2));
                            float f2 = textView4.getResources().getDisplayMetrics().density;
                            int i5 = (int) (16 * f2);
                            int i6 = (int) (8 * f2);
                            if (dh0.f.d()) {
                                textView4.setBackground(ContextCompat.c.b(textView4.getContext(), str2.equals("primary") ? 2131233576 : str2.equals("primary_outline") ? 2131233574 : 2131233572));
                                if (!str2.equals("primary_outline")) {
                                    iP0 = -1;
                                }
                                textView4.setTextColor(iP0);
                                str = str;
                            } else {
                                emptyList = emptyList;
                                textView4.setBackground(ContextCompat.c.b(textView4.getContext(), str2.equals("primary") ? 2131233576 : str2.equals("primary_outline") ? 2131233575 : 2131233573));
                                if (str2.equals("primary")) {
                                    iP0 = -1;
                                } else if (!str2.equals("primary_outline")) {
                                    iP0 = Color.parseColor(str);
                                }
                                textView4.setTextColor(iP0);
                            }
                            textView4.setPadding(i5, i6, i5, i6);
                        }
                        if (textView4 != null) {
                            if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE)) {
                                f = 0.3f;
                            } else {
                                f = 1.0f;
                            }
                            textView4.setAlpha(f);
                        }
                        if (textView4 != null) {
                            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.o
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    OrderListActionAreaHolder.T(view, orderBottomActionButtonModel, jVar);
                                }
                            });
                        }
                    }
                    emptyList = emptyList;
                    str = str;
                    if (textView4 != null) {
                        if (kotlin.jvm.internal.i.a(orderBottomActionButtonModel.getDisable(), Boolean.TRUE)) {
                            f = 0.3f;
                        } else {
                            f = 1.0f;
                        }
                        textView4.setAlpha(f);
                    }
                    if (textView4 != null) {
                        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.o
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderListActionAreaHolder.T(view, orderBottomActionButtonModel, jVar);
                            }
                        });
                    }
                } else {
                    emptyList = emptyList;
                    str = str;
                    if (textView4 != null) {
                        textView4.setVisibility(8);
                    }
                }
                i3 = i4;
                str = str;
                emptyList = emptyList;
                i = 0;
                i2 = 1;
            }
        }
        EmptyList emptyList2 = emptyList;
        final EmptyList emptyList3 = (List) jVar.V0().d();
        if (emptyList3 == null) {
            emptyList3 = EmptyList.INSTANCE;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon5, "1415895557");
        TextView textView5 = this.d;
        if (zSupport2) {
            iSurgeon5.surgeon$dispatch("1415895557", new Object[]{this, jVar, emptyList3});
        } else if (!((Collection) emptyList3).isEmpty()) {
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            if (textView5 != null) {
                textView5.setTextColor(dh0.f.d() ? -1 : Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
            }
            if (textView5 != null) {
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OrderListActionAreaHolder.U(this.a, jVar, emptyList3, view);
                    }
                });
            }
        } else if (textView5 != null) {
            textView5.setVisibility(8);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1638729051")) {
            iSurgeon6.surgeon$dispatch("1638729051", new Object[]{this});
        } else {
            LinearLayout linearLayout = this.a;
            if (linearLayout != null) {
                float f3 = linearLayout.getResources().getDisplayMetrics().density;
                com.aliexpress.android.order.ui.widget.a aVar3 = com.aliexpress.android.order.ui.widget.a.a;
                aVar3.a(linearLayout, kotlin.collections.o.l(new TextView[]{textView3, textView2}), (int) (12 * f3), aVar3.b((int) (8 * f3), textView5), (int) (60 * f3));
            }
        }
        com.aliexpress.android.order.viewmodel.j.b bVar = (com.aliexpress.android.order.viewmodel.j.b) jVar.T0().d();
        if (bVar == null) {
            bVar = com.aliexpress.android.order.viewmodel.j.b.c.a;
        }
        com.aliexpress.android.order.viewmodel.j.b bVar2 = bVar;
        kotlin.jvm.internal.i.e(bVar2, "vm.countdownLayoutType.v….CountdownLayoutType.None");
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon7, "-1123514868")) {
            ISurgeon iSurgeon8 = $surgeonFlag;
            boolean zSupport3 = InstrumentAPI.support(iSurgeon8, "79089000");
            LinearLayout linearLayout2 = this.g;
            LinearLayout linearLayout3 = this.f;
            LinearLayout linearLayout4 = this.e;
            if (zSupport3) {
                iSurgeon8.surgeon$dispatch("79089000", new Object[]{this});
            } else {
                if (linearLayout4 != null) {
                    linearLayout4.setVisibility(8);
                }
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                }
                LinearLayout linearLayout5 = this.h;
                if (linearLayout5 != null) {
                    linearLayout5.setVisibility(8);
                }
                LinearLayout linearLayout6 = this.i;
                if (linearLayout6 != null) {
                    linearLayout6.setVisibility(8);
                }
            }
            X();
            switch (c.a[w.a(bVar2, jVar.U0(), System.currentTimeMillis()).ordinal()]) {
                case 2:
                    ISurgeon iSurgeon9 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon9, "310715975")) {
                        iSurgeon9.surgeon$dispatch("310715975", new Object[]{this, jVar});
                    } else {
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        if (linearLayout3 != null) {
                            linearLayout3.setVisibility(0);
                        }
                        TextView textView6 = this.j;
                        if (textView6 != null) {
                            textView6.setText(jVar.W0());
                        }
                        Y(jVar, this.q);
                    }
                    break;
                case 3:
                    ISurgeon iSurgeon10 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon10, "1533808347")) {
                        iSurgeon10.surgeon$dispatch("1533808347", new Object[]{this, jVar});
                    } else {
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        if (linearLayout2 != null) {
                            linearLayout2.setVisibility(0);
                        }
                        b0(jVar.U0(), this.k);
                    }
                    break;
                case 4:
                    Z(jVar, true);
                    break;
                case 5:
                    Z(jVar, false);
                    break;
                case 6:
                    a0(jVar, true);
                    break;
                case 7:
                    a0(jVar, false);
                    break;
            }
        } else {
            iSurgeon7.surgeon$dispatch("-1123514868", new Object[]{this, jVar, bVar2});
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-845653831")) {
            iSurgeon11.surgeon$dispatch("-845653831", new Object[]{this, emptyList2});
        } else {
            Iterator it = ((Iterable) emptyList2).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    JSONObject extMap2 = ((OrderBottomActionButtonModel) next).getExtMap();
                    String string = extMap2 != null ? extMap2.getString("displayText") : null;
                    if (string == null || string.length() == 0) {
                    }
                } else {
                    next = null;
                }
            }
            OrderBottomActionButtonModel orderBottomActionButtonModel2 = (OrderBottomActionButtonModel) next;
            String string2 = (orderBottomActionButtonModel2 == null || (extMap = orderBottomActionButtonModel2.getExtMap()) == null) ? null : extMap.getString("displayText");
            LinearLayout linearLayout7 = this.r;
            if (string2 != null && string2.length() != 0) {
                if (linearLayout7 != null) {
                    linearLayout7.setVisibility(0);
                }
                TextView textView7 = this.t;
                if (textView7 != null) {
                    textView7.setText(string2);
                }
                JSONObject extMap3 = orderBottomActionButtonModel2.getExtMap();
                String string3 = extMap3 != null ? extMap3.getString("displayIcon") : null;
                RemoteImageView remoteImageView = this.s;
                if (string3 != null && string3.length() != 0) {
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    if (remoteImageView != null) {
                        remoteImageView.load(string3);
                    }
                } else if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
            } else if (linearLayout7 != null) {
                linearLayout7.setVisibility(8);
            }
        }
        jVar.e1();
        OrderActionTipScheduler orderActionTipScheduler = OrderActionTipScheduler.a;
        View view = ((RecyclerView.ViewHolder) this).itemView;
        kotlin.jvm.internal.i.e(view, "itemView");
        orderActionTipScheduler.g(view);
        OrderActionTipHostLayout orderActionTipHostLayout = this.u;
        if (orderActionTipHostLayout != null) {
            EmptyList emptyList4 = (List) jVar.Y0().d();
            if (emptyList4 == null) {
                emptyList4 = EmptyList.INSTANCE;
            }
            ISurgeon iSurgeon12 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon12, "-547052209")) {
                aVar2 = (OrderActionTipScheduler.a) iSurgeon12.surgeon$dispatch("-547052209", new Object[]{this, emptyList4});
            } else {
                List listG = kotlin.collections.r.g(new TextView[]{textView3, textView2});
                OrderActionTipScheduler.a aVar4 = null;
                int i7 = 0;
                for (Object obj2 : (Iterable) emptyList4) {
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    OrderBottomActionButtonModel orderBottomActionButtonModel3 = (OrderBottomActionButtonModel) obj2;
                    OrderBottomActionButtonModel.ActionTip tip = orderBottomActionButtonModel3.getTip();
                    String text2 = tip != null ? tip.getText() : null;
                    if (text2 != null && text2.length() != 0 && (textView = (TextView) kotlin.collections.y.J(i7, listG)) != null) {
                        StringBuilder sb = new StringBuilder();
                        String orderId = orderBottomActionButtonModel3.getOrderId();
                        if (orderId == null) {
                            orderId = InitSecurityBridge.BLANK_STRING;
                        }
                        sb.append(orderId);
                        sb.append(':');
                        String type = orderBottomActionButtonModel3.getType();
                        if (type == null) {
                            type = InitSecurityBridge.BLANK_STRING;
                        }
                        sb.append(type);
                        aVar4 = new OrderActionTipScheduler.a(textView, tip, sb.toString());
                    }
                    i7 = i8;
                }
                aVar2 = aVar4;
            }
            orderActionTipHostLayout.setPendingTip(aVar2);
        }
        OrderActionTipScheduler.a.h();
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1946144766")) {
            iSurgeon.surgeon$dispatch("1946144766", new Object[]{this});
            return;
        }
        CountDownTimer countDownTimer = this.v;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.v = null;
    }

    public final void Y(final com.aliexpress.android.order.viewmodel.j jVar, RemoteImageView remoteImageView) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929945860")) {
            iSurgeon.surgeon$dispatch("1929945860", new Object[]{this, jVar, remoteImageView});
            return;
        }
        final OrderTimeTipModel orderTimeTipModelX0 = jVar.X0();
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
            remoteImageView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.order.ui.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i) {
                        case 0:
                            OrderListActionAreaHolder.V((com.aliexpress.android.order.viewmodel.j) jVar, (OrderTimeTipModel) orderTimeTipModelX0, view);
                            break;
                        default:
                            com.aliexpress.module.global.payment.front.ui.i.d((com.aliexpress.module.global.payment.front.ui.i) jVar, orderTimeTipModelX0, view);
                            break;
                    }
                }
            });
        }
    }

    public final void Z(com.aliexpress.android.order.viewmodel.j jVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-258824506")) {
            iSurgeon.surgeon$dispatch("-258824506", new Object[]{this, jVar, Boolean.valueOf(z)});
            return;
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = this.l;
        if (z) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            b0(jVar.U0(), textView);
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        Y(jVar, this.o);
    }

    public final void a0(com.aliexpress.android.order.viewmodel.j jVar, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-930789704")) {
            iSurgeon.surgeon$dispatch("-930789704", new Object[]{this, jVar, Boolean.valueOf(z)});
            return;
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(jVar.W0());
        }
        TextView textView2 = this.n;
        if (z) {
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            b0(jVar.U0(), textView2);
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        Y(jVar, this.p);
    }

    public final void b0(long j, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446897946")) {
            iSurgeon.surgeon$dispatch("-446897946", new Object[]{this, Long.valueOf(j), textView});
            return;
        }
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            this.v = new r(jCurrentTimeMillis, textView, this).start();
        } else {
            if (textView == null) {
                return;
            }
            textView.setText("00:00:00");
        }
    }
}
