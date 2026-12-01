package com.aliexpress.android.placeorder.ui.floors.ordertotal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.f0;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaidetail.ui.s0;
import com.aliexpress.android.moduleaisku.ui.component.bottombar.j;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.DialogRow;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.OrderTotalHolder;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.ButtonState;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.OrderTotalUiModel;
import com.aliexpress.android.placeorder.ui.floors.ordertotal.model.PriceRowUiModel;
import com.aliexpress.android.placeorder.ui.widget.TotalItemView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.front.AEFrontPaymentEngine;
import com.aliexpress.module.global.payment.test.c;
import com.aliexpress.service.nav.Nav;
import d80.h;
import dt.a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.i;
import kotlin.l;
import o80.e;
import o80.g;
import org.jetbrains.annotations.NotNull;
import vh0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/ordertotal/OrderTotalHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lo80/g;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OrderTotalHolder extends ANCHolder<g> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinearLayout a;

    @NotNull
    public final TextView b;

    @NotNull
    public final ProgressBar c;

    @NotNull
    public final ViewGroup d;
    public long e;

    public OrderTotalHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365492);
        i.e(viewFindViewById, "itemView.findViewById(R.id.price_container)");
        this.a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131362533);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.btn_place_order)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131362534);
        i.e(viewFindViewById3, "itemView.findViewById(R.…btn_place_order_progress)");
        this.c = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(2131362490);
        i.e(viewFindViewById4, "itemView.findViewById(R.id.btn_container)");
        this.d = (ViewGroup) viewFindViewById4;
    }

    public static void S(OrderTotalHolder orderTotalHolder, g gVar, ButtonState buttonState) {
        Object obj;
        View viewI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223439867")) {
            iSurgeon.surgeon$dispatch("-223439867", new Object[]{orderTotalHolder, gVar, buttonState});
            return;
        }
        i.f(gVar, "$vm");
        i.e(buttonState, "state");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-623247224");
        ViewGroup viewGroup = orderTotalHolder.d;
        TextView textView = orderTotalHolder.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-623247224", new Object[]{orderTotalHolder, buttonState});
        } else {
            textView.setText(buttonState.getLoading() ? InitSecurityBridge.BLANK_STRING : buttonState.getButtonText());
            orderTotalHolder.c.setVisibility(buttonState.getLoading() ? 0 : 8);
            textView.setEnabled(buttonState.getPayAvailable());
            viewGroup.setEnabled(buttonState.getPayAvailable());
            textView.setAlpha((buttonState.getPayAvailable() || buttonState.getLoading()) ? 1.0f : 0.5f);
            String payButtonColor = buttonState.getPayButtonColor();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1248983562")) {
                iSurgeon3.surgeon$dispatch("-1248983562", new Object[]{orderTotalHolder, payButtonColor});
            } else {
                try {
                    ViewCompat.r(textView, ColorStateList.valueOf(Color.parseColor(payButtonColor)));
                    obj = Result.constructor-impl(l.a);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.exceptionOrNull-impl(obj) != null) {
                    try {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setColor(Color.parseColor(payButtonColor));
                        gradientDrawable.setCornerRadius(((RecyclerView.ViewHolder) orderTotalHolder).itemView.getResources().getDisplayMetrics().density * 999.0f);
                        textView.setBackground(gradientDrawable);
                        Result.constructor-impl(l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "997368289")) {
            iSurgeon4.surgeon$dispatch("997368289", new Object[]{orderTotalHolder, gVar});
            return;
        }
        h hVarU0 = gVar.U0();
        AEFrontPaymentEngine aEFrontPaymentEngineU = hVarU0 != null ? hVarU0.u() : null;
        AEFrontPaymentEngine aEFrontPaymentEngine = aEFrontPaymentEngineU != null ? aEFrontPaymentEngineU : null;
        if (aEFrontPaymentEngine == null || (viewI = aEFrontPaymentEngine.i(viewGroup, textView)) == null) {
            return;
        }
        viewI.setOnClickListener(new o80.l(orderTotalHolder));
    }

    public static void T(OrderTotalHolder orderTotalHolder, TotalItemView totalItemView, PriceRowUiModel priceRowUiModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720064265")) {
            iSurgeon.surgeon$dispatch("-720064265", new Object[]{orderTotalHolder, totalItemView, priceRowUiModel, view});
            return;
        }
        Context context = totalItemView.getRivRightNew().getContext();
        i.e(context, "container.rivRightNew.context");
        orderTotalHolder.a0(context, priceRowUiModel.getSchema(), priceRowUiModel.getClickData());
    }

    public static void U(OrderTotalHolder orderTotalHolder, DialogData dialogData) {
        String str;
        CssStyle cssStyle;
        String str2;
        CssStyle cssStyle2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1593140255")) {
            iSurgeon.surgeon$dispatch("1593140255", new Object[]{orderTotalHolder, dialogData});
            return;
        }
        if (dialogData != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-602542932")) {
                iSurgeon2.surgeon$dispatch("-602542932", new Object[]{orderTotalHolder, dialogData});
                return;
            }
            View viewInflate = LayoutInflater.from(((RecyclerView.ViewHolder) orderTotalHolder).itemView.getContext()).inflate(2131559111, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(2131368062)).setText(dialogData.title);
            ((TextView) viewInflate.findViewById(2131368059)).setText(dialogData.tip);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131364727);
            List<DialogRow> list = dialogData.content;
            if (list != null) {
                for (DialogRow dialogRow : list) {
                    View viewInflate2 = LayoutInflater.from(((RecyclerView.ViewHolder) orderTotalHolder).itemView.getContext()).inflate(2131559595, (ViewGroup) linearLayout, false);
                    i.e(viewInflate2, "rowView");
                    i.e(dialogRow, "row");
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1106859206")) {
                        iSurgeon3.surgeon$dispatch("-1106859206", new Object[]{orderTotalHolder, viewInflate2, dialogRow});
                    } else {
                        TextView textView = (TextView) viewInflate2.findViewById(2131367509);
                        TextView textView2 = (TextView) viewInflate2.findViewById(2131367504);
                        TitleData titleData = dialogRow.title;
                        String str3 = InitSecurityBridge.BLANK_STRING;
                        if (titleData == null || (str = titleData.title) == null) {
                            str = InitSecurityBridge.BLANK_STRING;
                        }
                        textView.setText(str);
                        TitleData titleData2 = dialogRow.title;
                        if (titleData2 != null && (cssStyle2 = titleData2.style) != null) {
                            orderTotalHolder.Z(textView, cssStyle2);
                        }
                        ContentData contentData = dialogRow.content;
                        if (contentData != null && (str2 = contentData.content) != null) {
                            str3 = str2;
                        }
                        textView2.setText(str3);
                        ContentData contentData2 = dialogRow.content;
                        if (contentData2 != null && (cssStyle = contentData2.style) != null) {
                            orderTotalHolder.Z(textView2, cssStyle);
                        }
                    }
                    linearLayout.addView(viewInflate2);
                }
            }
            Context context = ((RecyclerView.ViewHolder) orderTotalHolder).itemView.getContext();
            i.e(context, "itemView.context");
            e eVar = new e(context, orderTotalHolder.d);
            viewInflate.findViewById(2131364161).setOnClickListener(new j(eVar, 2));
            eVar.g(viewInflate);
            eVar.h();
            UtParams utParams = dialogData.utParams;
            String str4 = utParams != null ? utParams.expName : null;
            if (str4 == null || str4.length() == 0) {
                return;
            }
            ke.i.f("Page_PlaceOrder", utParams != null ? utParams.expName : null, utParams != null ? utParams.args : null);
        }
    }

    public static void V(OrderTotalHolder orderTotalHolder, g gVar, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890061866")) {
            iSurgeon.surgeon$dispatch("-890061866", new Object[]{orderTotalHolder, gVar, view});
            return;
        }
        i.f(gVar, "$vm");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - orderTotalHolder.e < 300) {
            return;
        }
        orderTotalHolder.e = jElapsedRealtime;
        OrderTotalUiModel orderTotalUiModelC1 = gVar.c1();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1124991389")) {
            iSurgeon2.surgeon$dispatch("-1124991389", new Object[]{orderTotalHolder, orderTotalUiModelC1});
        } else {
            UtParams utParams = orderTotalUiModelC1.getUtParams();
            if (utParams != null && (str = utParams.clickName) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = orderTotalUiModelC1.getUtParams().expiredDialog;
                if (str2 != null) {
                    linkedHashMap.put("expired_dialog", str2);
                }
                ke.i.t("Page_PlaceOrder", str, linkedHashMap);
            }
        }
        gVar.d1();
    }

    public static void W(OrderTotalHolder orderTotalHolder, TextView textView, PriceRowUiModel priceRowUiModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1590984288")) {
            iSurgeon.surgeon$dispatch("-1590984288", new Object[]{orderTotalHolder, textView, priceRowUiModel, view});
            return;
        }
        Context context = textView.getContext();
        i.e(context, "priceItemRightView.context");
        orderTotalHolder.a0(context, priceRowUiModel.getSchema(), priceRowUiModel.getClickData());
    }

    public static void X(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486855064")) {
            iSurgeon.surgeon$dispatch("-486855064", new Object[]{eVar, view});
        } else {
            eVar.e();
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
    public static void Y(OrderTotalHolder orderTotalHolder, TotalItemView totalItemView, PriceRowUiModel priceRowUiModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42850447")) {
            iSurgeon.surgeon$dispatch("-42850447", new Object[]{orderTotalHolder, totalItemView, priceRowUiModel, view});
            return;
        }
        Context context = totalItemView.getContext();
        i.e(context, "container.context");
        orderTotalHolder.a0(context, priceRowUiModel.getSchema(), priceRowUiModel.getClickData());
    }

    public final void Z(TextView textView, CssStyle cssStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-394317805")) {
            iSurgeon.surgeon$dispatch("-394317805", new Object[]{this, textView, cssStyle});
            return;
        }
        try {
            String str = cssStyle.color;
            if (str == null) {
                str = CssStyle.DEFAULT_TEXT_COLOR;
            }
            textView.setTextColor(Color.parseColor(str));
            textView.setTypeface(Typeface.create(textView.getTypeface(), cssStyle.bold ? 1 : 0));
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        textView.setTextSize(1, cssStyle.fontSize);
        if (cssStyle.isStrikethrough()) {
            textView.getPaint().setFlags(textView.getPaint().getFlags() | 16);
        } else {
            textView.getPaint().setFlags(textView.getPaint().getFlags() & (-17));
        }
    }

    public final void a0(Context context, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559398817")) {
            iSurgeon.surgeon$dispatch("559398817", new Object[]{this, context, str, str2});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        Nav navD = Nav.d(context);
        Bundle bundle = new Bundle();
        if (str2 == null) {
            str2 = InitSecurityBridge.BLANK_STRING;
        }
        bundle.putString("floatFragDataKey", str2);
        navD.C(bundle).z(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.View, com.aliexpress.android.placeorder.ui.widget.TotalItemView] */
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
    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        SpannableStringBuilder spannableStringBuilder;
        int i;
        String currency;
        int i2 = 4;
        char c = 2;
        int i3 = 0;
        final g gVar = (g) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873893676")) {
            iSurgeon.surgeon$dispatch("1873893676", new Object[]{this, gVar});
            return;
        }
        if (gVar == null) {
            return;
        }
        Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
        x xVar = context instanceof x ? (x) context : null;
        if (xVar == null) {
            return;
        }
        gVar.a1().l(xVar);
        gVar.a1().f(xVar, new f0() { // from class: o80.h
            public final void onChanged(Object obj) {
                OrderTotalHolder.S(this.a, gVar, (ButtonState) obj);
            }
        });
        gVar.b1().l(xVar);
        gVar.b1().f(xVar, new s0(this, 4));
        OrderTotalUiModel orderTotalUiModelC1 = gVar.c1();
        h hVarU0 = gVar.U0();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1844456162");
        LinearLayout linearLayout = this.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1844456162", new Object[]{this, orderTotalUiModelC1, hVarU0});
        } else {
            linearLayout.removeAllViews();
            for (final PriceRowUiModel priceRowUiModel : orderTotalUiModelC1.getPriceRows()) {
                Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                i.e(context2, "itemView.context");
                final ?? totalItemView = new TotalItemView(context2);
                JSONObject jSONObjectN = hVarU0 != null ? hVarU0.n() : null;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1489117162")) {
                    Object[] objArr = new Object[i2];
                    objArr[i3] = this;
                    objArr[1] = totalItemView;
                    objArr[c] = priceRowUiModel;
                    objArr[3] = jSONObjectN;
                    iSurgeon3.surgeon$dispatch("-1489117162", objArr);
                } else {
                    TextView tvTitle = totalItemView.getTvTitle();
                    tvTitle.setText(priceRowUiModel.getTitleText());
                    RemoteImageView rivLeft = priceRowUiModel.getTitleIconBefore() ? totalItemView.getRivLeft() : totalItemView.getRivRight();
                    if (TextUtils.isEmpty(priceRowUiModel.getTitleIcon())) {
                        rivLeft.setVisibility(8);
                    } else {
                        rivLeft.load(priceRowUiModel.getTitleIcon());
                        rivLeft.setVisibility(i3);
                    }
                    Z(tvTitle, priceRowUiModel.getTitleStyle());
                    String schema = priceRowUiModel.getSchema();
                    if (schema != null && schema.length() != 0) {
                        totalItemView.setOnClickListener(new View.OnClickListener() { // from class: o80.j
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderTotalHolder.Y(this.a, totalItemView, priceRowUiModel, view);
                            }
                        });
                    }
                    TextView tvRight = totalItemView.getTvRight();
                    String formatPriceInfo = priceRowUiModel.getFormatPriceInfo();
                    if (formatPriceInfo == null || formatPriceInfo.length() == 0 || (currency = priceRowUiModel.getCurrency()) == null || currency.length() == 0) {
                        spannableStringBuilder = new SpannableStringBuilder(priceRowUiModel.getContentText());
                    } else {
                        String string = jSONObjectN != null ? jSONObjectN.getString(priceRowUiModel.getCurrency()) : null;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        d dVar = new d("shopCart", string, priceRowUiModel.getFormatPriceInfo());
                        spannableStringBuilder = dVar.g() ? new SpannableStringBuilder(dVar.f()) : new SpannableStringBuilder(priceRowUiModel.getContentText());
                    }
                    Long coinNumber = priceRowUiModel.getCoinNumber();
                    if (coinNumber != null) {
                        long jLongValue = coinNumber.longValue();
                        if (jLongValue > 0) {
                            Drawable drawable = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDrawable(2131232545);
                            i.e(drawable, "itemView.context.resourc…on_coin_exchange_product)");
                            drawable.setBounds(i3, i3, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) "+ ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) "[icon] ");
                            int length2 = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) String.valueOf(jLongValue));
                            spannableStringBuilder.setSpan(new c90.a(drawable, 1), length, length2, 33);
                        }
                    }
                    tvRight.setText(spannableStringBuilder);
                    Z(tvRight, priceRowUiModel.getContentStyle());
                    String schema2 = priceRowUiModel.getSchema();
                    if (schema2 != null && schema2.length() != 0) {
                        tvRight.setOnClickListener(new c(1, this, tvRight, priceRowUiModel));
                    }
                    String contentIcon = priceRowUiModel.getContentIcon();
                    if (contentIcon != null && contentIcon.length() != 0) {
                        totalItemView.getRivRightNew().setOnClickListener(new View.OnClickListener() { // from class: o80.k
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                OrderTotalHolder.T(this.a, totalItemView, priceRowUiModel, view);
                            }
                        });
                        i = 0;
                        totalItemView.getRivRightNew().setVisibility(0);
                        totalItemView.getRivRightNew().load(priceRowUiModel.getContentIcon());
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.setMargins(i, i, i, i);
                    l lVar = l.a;
                    linearLayout.addView((View) totalItemView, layoutParams);
                    i2 = 4;
                    c = 2;
                    i3 = 0;
                }
                i = 0;
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(i, i, i, i);
                l lVar2 = l.a;
                linearLayout.addView((View) totalItemView, layoutParams2);
                i2 = 4;
                c = 2;
                i3 = 0;
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport2 = InstrumentAPI.support(iSurgeon4, "-744275377");
        ViewGroup viewGroup = this.d;
        if (zSupport2) {
            iSurgeon4.surgeon$dispatch("-744275377", new Object[]{this, gVar});
        } else {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: o80.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OrderTotalHolder.V(this.a, gVar, view);
                }
            });
        }
        viewGroup.setTag("tag_pay_button");
        linearLayout.setTag("tag_order_total_price_anchor");
    }
}
