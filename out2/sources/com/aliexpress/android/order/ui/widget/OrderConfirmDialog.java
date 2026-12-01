package com.aliexpress.android.order.ui.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.w0;
import com.alibaba.global.payment.ui.widgets.y0;
import com.alibaba.global.payment.ui.widgets.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class OrderConfirmDialog {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final b i = new b();

    @NotNull
    public final Context a;

    @NotNull
    public final Dialog b;
    public boolean c;

    @NotNull
    public final TextView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final LinearLayout g;

    @NotNull
    public final FrameLayout h;

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void a(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton, @NotNull a aVar) {
            String orderId;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-690534569")) {
                iSurgeon.surgeon$dispatch("-690534569", new Object[]{this, actionButton, aVar});
            }
            kotlin.jvm.internal.i.f(aVar, "callbacks");
            OrderBottomActionButtonModel.UtParams utParams = actionButton.getUtParams();
            if (utParams != null) {
                aVar.g().invoke(utParams);
            }
            OrderBottomActionButtonModel.DialogData dialogData = actionButton.getDialogData();
            if (dialogData != null) {
                aVar.f().invoke(dialogData);
                return;
            }
            String actionType = actionButton.getActionType();
            if (actionType != null) {
                switch (actionType.hashCode()) {
                    case -568679200:
                        if (actionType.equals("PAGE_RETURN")) {
                            aVar.d().invoke();
                            break;
                        }
                        break;
                    case -140859612:
                        if (actionType.equals("ASYNC_OPERATION") && (orderId = actionButton.getOrderId()) != null) {
                            str = orderId.length() > 0 ? orderId : null;
                            if (str != null) {
                                aVar.b().invoke(str);
                            }
                        }
                        break;
                    case 62589532:
                        if (actionType.equals("ASYNC")) {
                            aVar.a().invoke(actionButton);
                            break;
                        }
                        break;
                    case 133823739:
                        if (actionType.equals("COLLECT_COUPON")) {
                            String url = actionButton.getUrl();
                            if (url == null) {
                                url = actionButton.getHref();
                            }
                            if (url != null) {
                                str = url.length() > 0 ? url : null;
                                if (str != null) {
                                    aVar.e().invoke(str);
                                }
                            }
                            break;
                        }
                        break;
                    case 279273946:
                        if (actionType.equals("OPEN_URL")) {
                            String url2 = actionButton.getUrl();
                            if (url2 == null) {
                                url2 = actionButton.getHref();
                            }
                            if (url2 != null) {
                                str = url2.length() > 0 ? url2 : null;
                                if (str != null) {
                                    aVar.e().invoke(str);
                                }
                            }
                        }
                        break;
                    case 1446470928:
                        if (actionType.equals("EXIT_PAGE")) {
                            aVar.d().invoke();
                            break;
                        }
                        break;
                }
            }
        }
    }

    public OrderConfirmDialog(@NotNull Context context) {
        this.a = context;
        Dialog dialog = new Dialog(context, 2131951677);
        this.b = dialog;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131230897);
        linearLayout.setPadding(m(12), m(16), m(12), m(12));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setTypeface(null, 1);
        textView.setTextColor(Color.parseColor("#191919"));
        textView.setMaxLines(3);
        textView.setIncludeFontPadding(false);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        this.d = textView;
        TextView textView2 = new TextView(context);
        textView2.setGravity(8388611);
        textView2.setTextSize(13.0f);
        textView2.setTextColor(Color.parseColor("#191919"));
        textView2.setVisibility(8);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        this.e = textView2;
        TextView textView3 = new TextView(context);
        textView3.setText("✕");
        textView3.setTextSize(16.0f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(Color.parseColor("#191919"));
        textView3.setGravity(17);
        textView3.setIncludeFontPadding(false);
        textView3.setVisibility(8);
        this.f = textView3;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        this.g = linearLayout2;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setVisibility(8);
        this.h = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMarginEnd(m(18));
        kotlin.l lVar = kotlin.l.a;
        linearLayout.addView(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = m(12);
        linearLayout.addView(textView2, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = m(8);
        linearLayout.addView(frameLayout, layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = m(16);
        linearLayout.addView(linearLayout2, layoutParams4);
        frameLayout2.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388661;
        layoutParams5.topMargin = m(16);
        layoutParams5.setMarginEnd(m(12));
        frameLayout2.addView(textView3, layoutParams5);
        dialog.setContentView(frameLayout2, new ViewGroup.LayoutParams(m(280), -2));
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.4f;
            window.setAttributes(attributes);
            window.setLayout(-2, -2);
        }
    }

    public static void a(OrderConfirmDialog orderConfirmDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1267548523")) {
            iSurgeon.surgeon$dispatch("1267548523", new Object[]{orderConfirmDialog, view});
        } else {
            kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
            orderConfirmDialog.l();
        }
    }

    public static void b(OrderConfirmDialog orderConfirmDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1231172971")) {
            iSurgeon.surgeon$dispatch("-1231172971", new Object[]{orderConfirmDialog, view});
        } else {
            kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
            orderConfirmDialog.l();
        }
    }

    public static void c(OrderConfirmDialog orderConfirmDialog, kv1.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2059671471")) {
            iSurgeon.surgeon$dispatch("2059671471", new Object[]{orderConfirmDialog, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$onConfirm");
        orderConfirmDialog.l();
        aVar.invoke();
    }

    public static void d(a aVar, OrderConfirmDialog orderConfirmDialog, OrderBottomActionButtonModel.DialogData.ActionButton actionButton, TextView textView, kv1.l lVar, boolean z, kv1.a aVar2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1909344463")) {
            iSurgeon.surgeon$dispatch("1909344463", new Object[]{aVar, orderConfirmDialog, actionButton, textView, lVar, Boolean.valueOf(z), aVar2, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
        kotlin.jvm.internal.i.f(textView, "$view");
        kotlin.jvm.internal.i.f(aVar2, "$onConfirm");
        if (aVar != null && orderConfirmDialog.o(actionButton)) {
            orderConfirmDialog.n(actionButton, textView, aVar);
            return;
        }
        orderConfirmDialog.l();
        if (aVar != null) {
            i.a(actionButton, aVar);
            return;
        }
        String href = actionButton.getHref();
        if (href == null) {
            href = InitSecurityBridge.BLANK_STRING;
        }
        if (href.length() > 0) {
            lVar.invoke(href);
        } else if (z) {
            aVar2.invoke();
        }
    }

    public static void e(OrderConfirmDialog orderConfirmDialog, kv1.a aVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1375399229")) {
            iSurgeon.surgeon$dispatch("-1375399229", new Object[]{orderConfirmDialog, aVar, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
        kotlin.jvm.internal.i.f(aVar, "$onConfirm");
        orderConfirmDialog.l();
        aVar.invoke();
    }

    public static void f(OrderConfirmDialog orderConfirmDialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "156396195")) {
            iSurgeon.surgeon$dispatch("156396195", new Object[]{orderConfirmDialog, view});
        } else {
            kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
            orderConfirmDialog.l();
        }
    }

    public static void g(a aVar, OrderConfirmDialog orderConfirmDialog, OrderBottomActionButtonModel.DialogData.ActionButton actionButton, TextView textView, kv1.l lVar, boolean z, kv1.a aVar2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435531178")) {
            iSurgeon.surgeon$dispatch("-1435531178", new Object[]{aVar, orderConfirmDialog, actionButton, textView, lVar, Boolean.valueOf(z), aVar2, view});
            return;
        }
        kotlin.jvm.internal.i.f(orderConfirmDialog, "this$0");
        kotlin.jvm.internal.i.f(textView, "$view");
        kotlin.jvm.internal.i.f(aVar2, "$onConfirm");
        if (aVar != null && orderConfirmDialog.o(actionButton)) {
            orderConfirmDialog.n(actionButton, textView, aVar);
            return;
        }
        orderConfirmDialog.l();
        if (aVar != null) {
            i.a(actionButton, aVar);
            return;
        }
        String href = actionButton.getHref();
        if (href == null) {
            href = InitSecurityBridge.BLANK_STRING;
        }
        if (href.length() > 0) {
            lVar.invoke(href);
        } else if (z) {
            aVar2.invoke();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:127:0x0313  */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    public final void h(@Nullable OrderBottomActionButtonModel.DialogData dialogData, @NotNull final kv1.a<kotlin.l> aVar, @Nullable final kv1.l<? super String, kotlin.l> lVar, @Nullable final a aVar2, @Nullable kv1.l<? super OrderBottomActionButtonModel.UtParams, kotlin.l> lVar2) {
        char c;
        View viewJ;
        LinearLayout linearLayout;
        String str;
        String str2;
        String strN;
        final kv1.a<kotlin.l> aVar3 = aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867569414")) {
            iSurgeon.surgeon$dispatch("-1867569414", new Object[]{this, dialogData, aVar3, lVar, aVar2, lVar2});
            return;
        }
        kotlin.jvm.internal.i.f(aVar3, "onConfirm");
        if (dialogData == null) {
            return;
        }
        OrderBottomActionButtonModel.UtParams utParams = dialogData.getUtParams();
        if (utParams != null && lVar2 != null) {
            lVar2.invoke(utParams);
        }
        boolean z = dialogData.getBtnAlignType() == 1;
        String title = dialogData.getTitle();
        TextView textView = this.d;
        if (title == null || title.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(com.aliexpress.htmlspannable.a.a(textView, title));
            textView.setVisibility(0);
        }
        String content = dialogData.getContent();
        TextView textView2 = this.e;
        if (content == null || content.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(com.aliexpress.htmlspannable.a.a(textView2, content));
            textView2.setVisibility(0);
        }
        FrameLayout frameLayout = this.h;
        frameLayout.removeAllViews();
        OrderBottomActionButtonModel.DialogData.CustomBody customBody = dialogData.getCustomBody();
        Context context = this.a;
        if (customBody != null) {
            c = 3;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "368041948")) {
                viewJ = (View) iSurgeon2.surgeon$dispatch("368041948", new Object[]{this, customBody});
            } else {
                String type = customBody.getType();
                if (type != null) {
                    switch (type) {
                        case "coupon":
                            Map<String, String> dataMap = customBody.getDataMap();
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            viewJ = InstrumentAPI.support(iSurgeon3, "1817860223") ? (View) iSurgeon3.surgeon$dispatch("1817860223", new Object[]{this, dataMap}) : j(dataMap != null ? dataMap.get("title") : null, dataMap != null ? dataMap.get("subTitle") : null, dataMap != null ? dataMap.get("subDetail") : null, dataMap != null ? dataMap.get("bgColor") : null);
                            break;
                        case "text":
                            List<String> data = customBody.getData();
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "14804884")) {
                                viewJ = (View) iSurgeon4.surgeon$dispatch("14804884", new Object[]{this, data});
                            } else {
                                List<String> list = data;
                                if (list == null || list.isEmpty()) {
                                    viewJ = null;
                                } else {
                                    linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    linearLayout.setGravity(1);
                                    linearLayout.setBackgroundColor(Color.parseColor("#F5F5F5"));
                                    int iM = m(8);
                                    linearLayout.setPadding(m(16), iM, m(16), iM);
                                    for (String str3 : data) {
                                        TextView textView3 = new TextView(context);
                                        textView3.setText(com.aliexpress.htmlspannable.a.a(textView3, str3));
                                        textView3.setTextSize(12.0f);
                                        textView3.setGravity(17);
                                        textView3.setTextColor(Color.parseColor("#191919"));
                                        textView3.setMovementMethod(LinkMovementMethod.getInstance());
                                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                        layoutParams.bottomMargin = m(4);
                                        kotlin.l lVar3 = kotlin.l.a;
                                        linearLayout.addView(textView3, layoutParams);
                                    }
                                    viewJ = linearLayout;
                                }
                            }
                            break;
                        case "discount":
                            Map<String, String> dataMap2 = customBody.getDataMap();
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "1967757658")) {
                                viewJ = (View) iSurgeon5.surgeon$dispatch("1967757658", new Object[]{this, dataMap2});
                            } else {
                                linearLayout = new LinearLayout(context);
                                linearLayout.setOrientation(1);
                                linearLayout.setGravity(1);
                                if (dataMap2 == null || (str = dataMap2.get("image")) == null) {
                                    str = dataMap2 != null ? dataMap2.get(AEDetailRichTextBannerItem.TYPE_ICON) : null;
                                }
                                if (str != null && str.length() != 0) {
                                    View remoteImageView = new RemoteImageView(context);
                                    remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                    remoteImageView.load(str);
                                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m(80), m(80));
                                    layoutParams2.gravity = 1;
                                    kotlin.l lVar4 = kotlin.l.a;
                                    linearLayout.addView(remoteImageView, layoutParams2);
                                }
                                if (dataMap2 == null || (str2 = dataMap2.get("title")) == null) {
                                    str2 = dataMap2 != null ? dataMap2.get("priceText") : null;
                                    if (str2 == null) {
                                        String str4 = dataMap2 != null ? dataMap2.get(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
                                        str2 = str4 == null ? InitSecurityBridge.BLANK_STRING : str4;
                                    }
                                }
                                if (str2.length() > 0) {
                                    TextView textView4 = new TextView(context);
                                    textView4.setText(com.aliexpress.htmlspannable.a.a(textView4, str2));
                                    textView4.setTextSize(16.0f);
                                    textView4.setTypeface(null, 1);
                                    textView4.setGravity(17);
                                    textView4.setTextColor(Color.parseColor("#F00633"));
                                    textView4.setMovementMethod(LinkMovementMethod.getInstance());
                                    linearLayout.addView(textView4, new LinearLayout.LayoutParams(-1, -2));
                                }
                                viewJ = linearLayout;
                            }
                            break;
                        case "couponList":
                            List<OrderBottomActionButtonModel.DialogData.CustomBody.Coupon> dataList = customBody.getDataList();
                            if (dataList == null) {
                                dataList = customBody.getCouponList();
                            }
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "-803937155")) {
                                viewJ = (View) iSurgeon6.surgeon$dispatch("-803937155", new Object[]{this, dataList});
                            } else {
                                List<OrderBottomActionButtonModel.DialogData.CustomBody.Coupon> list2 = dataList;
                                if (list2 == null || list2.isEmpty()) {
                                    viewJ = null;
                                } else {
                                    linearLayout = new LinearLayout(context);
                                    linearLayout.setOrientation(1);
                                    int i2 = 0;
                                    for (Object obj : dataList) {
                                        int i3 = i2 + 1;
                                        if (i2 < 0) {
                                            kotlin.collections.r.l();
                                            throw null;
                                        }
                                        OrderBottomActionButtonModel.DialogData.CustomBody.Coupon coupon = (OrderBottomActionButtonModel.DialogData.CustomBody.Coupon) obj;
                                        String title2 = coupon.getTitle();
                                        if (title2 != null) {
                                            if (title2.length() <= 0) {
                                                title2 = null;
                                            }
                                            strN = title2 == null ? kotlin.collections.y.N(kotlin.collections.o.l(new String[]{coupon.getCurrency(), coupon.getAmount()}), " ", (String) null, (String) null, (kv1.l) null, 62) : title2;
                                        }
                                        View viewJ2 = j(strN, coupon.getSubTitle(), coupon.getSubDetail(), coupon.getBgColor());
                                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                                        if (i2 > 0) {
                                            layoutParams3.topMargin = m(8);
                                        }
                                        kotlin.l lVar5 = kotlin.l.a;
                                        linearLayout.addView(viewJ2, layoutParams3);
                                        i2 = i3;
                                    }
                                    viewJ = linearLayout;
                                }
                            }
                            break;
                        default:
                            viewJ = null;
                            break;
                    }
                } else {
                    viewJ = null;
                }
            }
            if (viewJ != null) {
                frameLayout.addView(viewJ, new FrameLayout.LayoutParams(-1, -2));
                frameLayout.setVisibility(0);
            }
        } else {
            c = 3;
            frameLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.g;
        linearLayout2.removeAllViews();
        List<OrderBottomActionButtonModel.DialogData.ActionButton> buttons = dialogData.getButtons();
        List<OrderBottomActionButtonModel.DialogData.ActionButton> list3 = buttons;
        if (list3 == null || list3.isEmpty()) {
            String confirmText = dialogData.getConfirmText();
            if (confirmText == null) {
                confirmText = PageConfig.AlertInfo.Action.CONFIRM;
            }
            String cancelText = dialogData.getCancelText();
            if (cancelText == null || cancelText.length() == 0 || z) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "1374940874")) {
                    Object[] objArr = new Object[4];
                    objArr[0] = this;
                    objArr[1] = cancelText;
                    objArr[2] = confirmText;
                    objArr[c] = aVar3;
                    iSurgeon7.surgeon$dispatch("1374940874", objArr);
                } else {
                    TextView textViewI = i(confirmText, true);
                    textViewI.setOnClickListener(new z0(this, aVar3));
                    linearLayout2.addView(textViewI, new LinearLayout.LayoutParams(-1, m(32)));
                    if (cancelText != null && cancelText.length() != 0) {
                        TextView textViewI2 = i(cancelText, false);
                        textViewI2.setOnClickListener(new com.aliexpress.android.aesearch.srp.module.waterfall.a(this, 2));
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, m(32));
                        layoutParams4.topMargin = m(12);
                        kotlin.l lVar6 = kotlin.l.a;
                        linearLayout2.addView(textViewI2, layoutParams4);
                    }
                }
            } else {
                ISurgeon iSurgeon8 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon8, "686568888")) {
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = this;
                    objArr2[1] = cancelText;
                    objArr2[2] = confirmText;
                    objArr2[c] = aVar3;
                    iSurgeon8.surgeon$dispatch("686568888", objArr2);
                } else {
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    TextView textViewI3 = i(cancelText, false);
                    textViewI3.setOnClickListener(new com.aliexpress.android.moduleaisku.ui.component.bottombar.j(this, 1));
                    linearLayout3.addView(textViewI3, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    linearLayout3.addView(new View(context), new LinearLayout.LayoutParams(m(8), -1));
                    TextView textViewI4 = i(confirmText, true);
                    textViewI4.setOnClickListener(new y0(this, aVar3));
                    linearLayout3.addView(textViewI4, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, m(32)));
                }
            }
        } else if (buttons.size() != 2 || z) {
            ISurgeon iSurgeon9 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon9, "-1696531776")) {
                Object[] objArr3 = new Object[5];
                objArr3[0] = this;
                objArr3[1] = buttons;
                objArr3[2] = aVar;
                objArr3[c] = lVar;
                objArr3[4] = aVar2;
                iSurgeon9.surgeon$dispatch("-1696531776", objArr3);
            } else {
                int i4 = 0;
                for (Object obj2 : buttons) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    final OrderBottomActionButtonModel.DialogData.ActionButton actionButton = (OrderBottomActionButtonModel.DialogData.ActionButton) obj2;
                    final boolean zA = kotlin.jvm.internal.i.a(actionButton.getDisplayType(), "primary");
                    String text = actionButton.getText();
                    if (text == null) {
                        text = InitSecurityBridge.BLANK_STRING;
                    }
                    final TextView textViewI5 = i(text, zA);
                    textViewI5.setOnClickListener(new View.OnClickListener(this, actionButton, textViewI5, lVar, zA, aVar) { // from class: com.aliexpress.android.order.ui.widget.q
                        public final /* synthetic */ OrderConfirmDialog b;
                        public final /* synthetic */ OrderBottomActionButtonModel.DialogData.ActionButton c;
                        public final /* synthetic */ TextView d;
                        public final /* synthetic */ Lambda e;
                        public final /* synthetic */ boolean f;
                        public final /* synthetic */ Lambda g;

                        {
                            this.e = (Lambda) lVar;
                            this.f = zA;
                            this.g = (Lambda) aVar;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lambda lambda = this.g;
                            OrderConfirmDialog.d(this.a, this.b, this.c, this.d, this.e, this.f, lambda, view);
                        }
                    });
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, m(32));
                    if (i4 > 0) {
                        layoutParams5.topMargin = m(12);
                    }
                    kotlin.l lVar7 = kotlin.l.a;
                    linearLayout2.addView(textViewI5, layoutParams5);
                    i4 = i5;
                }
            }
        } else {
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "74612882")) {
                Object[] objArr4 = new Object[5];
                objArr4[0] = this;
                objArr4[1] = buttons;
                objArr4[2] = aVar3;
                objArr4[c] = lVar;
                objArr4[4] = aVar2;
                iSurgeon10.surgeon$dispatch("74612882", objArr4);
            } else {
                LinearLayout linearLayout4 = new LinearLayout(context);
                linearLayout4.setOrientation(0);
                int i6 = 0;
                for (Object obj3 : buttons) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    final OrderBottomActionButtonModel.DialogData.ActionButton actionButton2 = (OrderBottomActionButtonModel.DialogData.ActionButton) obj3;
                    final boolean zA2 = kotlin.jvm.internal.i.a(actionButton2.getDisplayType(), "primary");
                    if (i6 > 0) {
                        linearLayout4.addView(new View(context), new LinearLayout.LayoutParams(m(8), -1));
                    }
                    String text2 = actionButton2.getText();
                    if (text2 == null) {
                        text2 = InitSecurityBridge.BLANK_STRING;
                    }
                    final TextView textViewI6 = i(text2, zA2);
                    textViewI6.setOnClickListener(new View.OnClickListener(this, actionButton2, textViewI6, lVar, zA2, aVar3) { // from class: com.aliexpress.android.order.ui.widget.p
                        public final /* synthetic */ OrderConfirmDialog b;
                        public final /* synthetic */ OrderBottomActionButtonModel.DialogData.ActionButton c;
                        public final /* synthetic */ TextView d;
                        public final /* synthetic */ Lambda e;
                        public final /* synthetic */ boolean f;
                        public final /* synthetic */ Lambda g;

                        {
                            this.e = (Lambda) lVar;
                            this.f = zA2;
                            this.g = (Lambda) aVar3;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Lambda lambda = this.g;
                            OrderConfirmDialog.g(this.a, this.b, this.c, this.d, this.e, this.f, lambda, view);
                        }
                    });
                    linearLayout4.addView(textViewI6, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    aVar3 = aVar;
                    i6 = i7;
                }
                linearLayout2.addView(linearLayout4, new LinearLayout.LayoutParams(-1, m(32)));
            }
        }
        boolean closeBtn = dialogData.getCloseBtn();
        TextView textView5 = this.f;
        if (!closeBtn) {
            textView5.setVisibility(8);
        } else {
            textView5.setVisibility(0);
            textView5.setOnClickListener(new w0(this, 2));
        }
    }

    public final TextView i(String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2059091968")) {
            return (TextView) iSurgeon.surgeon$dispatch("-2059091968", new Object[]{this, str, Boolean.valueOf(z)});
        }
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTypeface(null, 1);
        textView.setIncludeFontPadding(false);
        textView.setGravity(17);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (z) {
            textView.setBackgroundResource(2131230898);
            textView.setTextColor(-1);
            return textView;
        }
        textView.setBackgroundResource(2131230899);
        textView.setTextColor(Color.parseColor("#191919"));
        return textView;
    }

    public final View j(String str, String str2, String str3, String str4) {
        View view;
        View view2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402711424")) {
            return (View) iSurgeon.surgeon$dispatch("402711424", new Object[]{this, str, str2, str3, str4});
        }
        Context context = this.a;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "822107764")) {
            view = (View) iSurgeon2.surgeon$dispatch("822107764", new Object[]{this, str, str4});
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackground(k(str4));
            if (str != null && str.length() != 0) {
                TextView textView = new TextView(context);
                textView.setText(com.aliexpress.htmlspannable.a.a(textView, str));
                textView.setTextSize(28.0f);
                textView.setTypeface(null, 1);
                textView.setTextColor(Color.parseColor("#FE0C3B"));
                textView.setGravity(17);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                kotlin.l lVar = kotlin.l.a;
                frameLayout.addView(textView, layoutParams);
            }
            view = frameLayout;
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, m(60), 4.0f));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-94946497")) {
            view2 = (View) iSurgeon3.surgeon$dispatch("-94946497", new Object[]{this, str2, str3, str4});
        } else {
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(k(str4));
            View view3 = new View(context);
            view3.setBackgroundColor(Color.parseColor("#26FE5696"));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(1, m(44));
            layoutParams2.gravity = 8388627;
            kotlin.l lVar2 = kotlin.l.a;
            frameLayout2.addView(view3, layoutParams2);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            if (str2 != null && str2.length() != 0) {
                TextView textView2 = new TextView(context);
                textView2.setText(com.aliexpress.htmlspannable.a.a(textView2, str2));
                textView2.setTextSize(12.0f);
                textView2.setTextColor(Color.parseColor("#FE0C3B"));
                linearLayout2.addView(textView2);
            }
            if (str3 != null && str3.length() != 0) {
                TextView textView3 = new TextView(context);
                textView3.setText(com.aliexpress.htmlspannable.a.a(textView3, str3));
                textView3.setTextSize(10.0f);
                textView3.setTextColor(Color.parseColor("#8E90A1"));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams3.topMargin = m(3);
                linearLayout2.addView(textView3, layoutParams3);
            }
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 8388627;
            layoutParams4.setMarginStart(m(16));
            frameLayout2.addView(linearLayout2, layoutParams4);
            view2 = frameLayout2;
        }
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, m(60), 6.0f);
        layoutParams5.setMarginStart(-1);
        kotlin.l lVar3 = kotlin.l.a;
        linearLayout.addView(view2, layoutParams5);
        return linearLayout;
    }

    public final GradientDrawable k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223247217")) {
            return (GradientDrawable) iSurgeon.surgeon$dispatch("-223247217", new Object[]{this, str});
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(m(6));
        gradientDrawable.setColor(z70.d.a.a(Color.parseColor("#FFE8ED"), str));
        return gradientDrawable;
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "323421940")) {
            iSurgeon.surgeon$dispatch("323421940", new Object[]{this});
            return;
        }
        try {
            this.b.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final int m(int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1303993206") ? ((Integer) iSurgeon.surgeon$dispatch("1303993206", new Object[]{this, Integer.valueOf(i2)})).intValue() : (int) ((i2 * this.a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final void n(OrderBottomActionButtonModel.DialogData.ActionButton actionButton, final TextView textView, a aVar) {
        String string;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528554834")) {
            iSurgeon.surgeon$dispatch("528554834", new Object[]{this, actionButton, textView, aVar});
            return;
        }
        OrderBottomActionButtonModel.UtParams utParams = actionButton.getUtParams();
        if (utParams != null) {
            aVar.g().invoke(utParams);
        }
        String href = actionButton.getHref();
        if (href == null) {
            href = actionButton.getUrl();
        } else {
            if (href.length() <= 0) {
                href = null;
            }
            if (href == null) {
                href = actionButton.getUrl();
            }
        }
        final JSONObject extMap = actionButton.getExtMap();
        if (href != null && href.length() != 0) {
            aVar.e().invoke(href);
            return;
        }
        if (!this.c) {
            string = extMap != null ? extMap.getString("bizExtension") : null;
            if (string == null || string.length() == 0) {
                return;
            }
            textView.setEnabled(false);
            aVar.c().invoke(actionButton, new kv1.p<Boolean, String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$handleCollectCouponClick$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(boolean z, @Nullable String str) {
                    String string3;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1393820212")) {
                        iSurgeon2.surgeon$dispatch("-1393820212", new Object[]{this, Boolean.valueOf(z), str});
                        return;
                    }
                    textView.setEnabled(true);
                    if (z) {
                        this.c = true;
                        JSONObject jSONObject = extMap;
                        if (jSONObject == null || (string3 = jSONObject.getString("useCouponText")) == null) {
                            return;
                        }
                        if (string3.length() <= 0) {
                            string3 = null;
                        }
                        if (string3 != null) {
                            textView.setText(string3);
                        }
                    }
                }
            });
            return;
        }
        l();
        if (extMap == null || (string2 = extMap.getString("useCouponScheme")) == null) {
            return;
        }
        string = string2.length() > 0 ? string2 : null;
        if (string != null) {
            aVar.e().invoke(string);
        }
    }

    public final boolean o(OrderBottomActionButtonModel.DialogData.ActionButton actionButton) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "973955852")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("973955852", new Object[]{this, actionButton})).booleanValue();
        }
        return kotlin.jvm.internal.i.a(actionButton.getActionType(), "COLLECT_COUPON") && actionButton.getDialogData() == null;
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2034642351")) {
            iSurgeon.surgeon$dispatch("2034642351", new Object[]{this});
            return;
        }
        try {
            this.b.show();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final kv1.l<String, kotlin.l> a;

        @NotNull
        public final kv1.p<OrderBottomActionButtonModel.DialogData.ActionButton, kv1.p<? super Boolean, ? super String, kotlin.l>, kotlin.l> b;

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l> c;

        @NotNull
        public final kv1.a<kotlin.l> d;

        @NotNull
        public final kv1.l<String, kotlin.l> e;

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.DialogData, kotlin.l> f;

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l> g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull kv1.l<? super String, kotlin.l> lVar, @NotNull kv1.p<? super OrderBottomActionButtonModel.DialogData.ActionButton, ? super kv1.p<? super Boolean, ? super String, kotlin.l>, kotlin.l> pVar, @NotNull kv1.l<? super OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l> lVar2, @NotNull kv1.a<kotlin.l> aVar, @NotNull kv1.l<? super String, kotlin.l> lVar3, @NotNull kv1.l<? super OrderBottomActionButtonModel.DialogData, kotlin.l> lVar4, @NotNull kv1.l<? super OrderBottomActionButtonModel.UtParams, kotlin.l> lVar5) {
            kotlin.jvm.internal.i.f(lVar, "onNavigate");
            kotlin.jvm.internal.i.f(pVar, "onCollectCoupon");
            kotlin.jvm.internal.i.f(lVar2, "onAsync");
            kotlin.jvm.internal.i.f(aVar, "onExitPage");
            kotlin.jvm.internal.i.f(lVar3, "onAsyncOperation");
            kotlin.jvm.internal.i.f(lVar4, "onSecondConfirm");
            kotlin.jvm.internal.i.f(lVar5, "onTrackClick");
            this.a = lVar;
            this.b = pVar;
            this.c = lVar2;
            this.d = aVar;
            this.e = lVar3;
            this.f = lVar4;
            this.g = lVar5;
        }

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1696375655") ? (kv1.l) iSurgeon.surgeon$dispatch("-1696375655", new Object[]{this}) : this.c;
        }

        @NotNull
        public final kv1.l<String, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1958057028") ? (kv1.l) iSurgeon.surgeon$dispatch("-1958057028", new Object[]{this}) : this.e;
        }

        @NotNull
        public final kv1.p<OrderBottomActionButtonModel.DialogData.ActionButton, kv1.p<? super Boolean, ? super String, kotlin.l>, kotlin.l> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1492163284") ? (kv1.p) iSurgeon.surgeon$dispatch("-1492163284", new Object[]{this}) : this.b;
        }

        @NotNull
        public final kv1.a<kotlin.l> d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1774463713") ? (kv1.a) iSurgeon.surgeon$dispatch("-1774463713", new Object[]{this}) : this.d;
        }

        @NotNull
        public final kv1.l<String, kotlin.l> e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1518116638") ? (kv1.l) iSurgeon.surgeon$dispatch("-1518116638", new Object[]{this}) : this.a;
        }

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.DialogData, kotlin.l> f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1379276855") ? (kv1.l) iSurgeon.surgeon$dispatch("-1379276855", new Object[]{this}) : this.f;
        }

        @NotNull
        public final kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l> g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "441925870") ? (kv1.l) iSurgeon.surgeon$dispatch("441925870", new Object[]{this}) : this.g;
        }

        public a() {
            this(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1563087823")) {
                        iSurgeon.surgeon$dispatch("1563087823", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }
            }, new kv1.p<OrderBottomActionButtonModel.DialogData.ActionButton, kv1.p<? super Boolean, ? super String, ? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton, @NotNull kv1.p<? super Boolean, ? super String, kotlin.l> pVar) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "723604446")) {
                        iSurgeon.surgeon$dispatch("723604446", new Object[]{this, actionButton, pVar});
                    } else {
                        kotlin.jvm.internal.i.f(actionButton, "<anonymous parameter 0>");
                        kotlin.jvm.internal.i.f(pVar, "<anonymous parameter 1>");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((OrderBottomActionButtonModel.DialogData.ActionButton) obj, (kv1.p<? super Boolean, ? super String, kotlin.l>) obj2);
                    return kotlin.l.a;
                }
            }, new kv1.l<OrderBottomActionButtonModel.DialogData.ActionButton, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData.ActionButton actionButton) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1059880646")) {
                        iSurgeon.surgeon$dispatch("-1059880646", new Object[]{this, actionButton});
                    } else {
                        kotlin.jvm.internal.i.f(actionButton, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.DialogData.ActionButton) obj);
                    return kotlin.l.a;
                }
            }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m858invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-504331934")) {
                        iSurgeon.surgeon$dispatch("-504331934", new Object[]{this});
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m858invoke();
                    return kotlin.l.a;
                }
            }, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull String str) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "1608352331")) {
                        iSurgeon.surgeon$dispatch("1608352331", new Object[]{this, str});
                    } else {
                        kotlin.jvm.internal.i.f(str, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return kotlin.l.a;
                }
            }, new kv1.l<OrderBottomActionButtonModel.DialogData, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull OrderBottomActionButtonModel.DialogData dialogData) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "-1012156057")) {
                        iSurgeon.surgeon$dispatch("-1012156057", new Object[]{this, dialogData});
                    } else {
                        kotlin.jvm.internal.i.f(dialogData, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.DialogData) obj);
                    return kotlin.l.a;
                }
            }, new kv1.l<OrderBottomActionButtonModel.UtParams, kotlin.l>() { // from class: com.aliexpress.android.order.ui.widget.OrderConfirmDialog$ButtonActionCallbacks$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@NotNull OrderBottomActionButtonModel.UtParams utParams) {
                    ISurgeon iSurgeon = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon, "316495731")) {
                        iSurgeon.surgeon$dispatch("316495731", new Object[]{this, utParams});
                    } else {
                        kotlin.jvm.internal.i.f(utParams, "it");
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((OrderBottomActionButtonModel.UtParams) obj);
                    return kotlin.l.a;
                }
            });
        }
    }
}
