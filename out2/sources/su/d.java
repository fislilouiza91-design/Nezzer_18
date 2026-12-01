package su;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.res.widget.rounded.RoundedTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.CartPageFragment$showSimpleCartView$view$1;
import com.aliexpress.android.aeaicart.ui.simplecart.SimpleCartItemModel;
import com.aliexpress.android.aeaicart.usecase.z;
import com.aliexpress.android.aeaicart.viewmodel.floor.CartSummaryModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.GroupTitleAHEFloorViewModel;
import com.aliexpress.android.aeaicart.viewmodel.floor.ProductAHEFloorViewModel;
import com.aliexpress.android.globalhouyi.trigger.m;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.taobao.monitor.procedure.ViewToken;
import dh0.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final d a = new d();

    @NotNull
    public static final ArrayList b;

    static {
        Color.parseColor(f.d() ? "#0A0A0A" : "#f5f5f5");
        b = new ArrayList();
    }

    public static void a(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2005991037")) {
            iSurgeon.surgeon$dispatch("2005991037", new Object[]{context});
        } else {
            z.a.b(context, b);
        }
    }

    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean] */
    @NotNull
    public final View b(@NotNull Context context, boolean z, @NotNull CartPageFragment$showSimpleCartView$view$1 cartPageFragment$showSimpleCartView$view$1) {
        int i;
        ?? r7;
        List list;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        FrameLayout frameLayout;
        String strD1;
        boolean z2 = false;
        int i2 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1027424927")) {
            return (View) iSurgeon.surgeon$dispatch("-1027424927", new Object[]{this, context, Boolean.valueOf(z), cartPageFragment$showSimpleCartView$view$1});
        }
        ArrayList arrayList = b;
        arrayList.clear();
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout2.setBackgroundColor(-1);
        frameLayout2.setTag(ViewToken.APM_VIEW_TOKEN, "valid_view");
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(context, 48.0f)));
        textView.setText(context.getString(2131890815));
        textView.setTextSize(18.0f);
        textView.setGravity(16);
        textView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        textView.setPadding(com.aliexpress.service.utils.a.a(context, 16.0f), 0, com.aliexpress.service.utils.a.a(context, 16.0f), 0);
        textView.setTypeface(null, 1);
        if (!z) {
            textView.setPadding(com.aliexpress.service.utils.a.a(context, 28.0f), 0, 0, 0);
        }
        View recyclerView = new RecyclerView(context);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.addOnChildAttachStateChangeListener(new c(cartPageFragment$showSimpleCartView$view$1, recyclerView));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.addView(textView);
        linearLayout.addView(recyclerView);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-2010891375");
        b bVar = b.a;
        if (zSupport) {
            list = (List) iSurgeon2.surgeon$dispatch("-2010891375", new Object[]{this, context});
            r7 = 1;
        } else {
            ArrayList arrayList2 = new ArrayList();
            List<com.aliexpress.android.aeaicart.viewmodel.a> listB = bVar.b();
            if (listB != null) {
                i = 0;
                for (com.aliexpress.android.aeaicart.viewmodel.a aVar : listB) {
                    if (aVar instanceof GroupTitleAHEFloorViewModel) {
                        arrayList2.add(new SimpleCartItemModel.PlaceholderItemModel(com.aliexpress.service.utils.a.a(context, 8.0f), z2, z2));
                        JSONObject fields = aVar.getData().getFields();
                        String string = fields != null ? fields.getString("title") : null;
                        if (string == null) {
                            string = InitSecurityBridge.BLANK_STRING;
                        }
                        arrayList2.add(new SimpleCartItemModel.TitleItemModel(string));
                    }
                    if ((aVar instanceof ProductAHEFloorViewModel) && i < 4) {
                        i += i2;
                        JSONObject fields2 = aVar.getData().getFields();
                        if (fields2 == null || (jSONObject = fields2.getJSONObject("productBaseView")) == null) {
                            JSONObject fields3 = aVar.getData().getFields();
                            jSONObject = fields3 != null ? fields3.getJSONObject("itemView") : null;
                        }
                        String string2 = jSONObject != null ? jSONObject.getString("imageUrl") : null;
                        if (string2 != null && string2.length() != 0) {
                            arrayList.add(string2);
                        }
                        String string3 = (jSONObject == null || (jSONObject3 = jSONObject.getJSONObject("retailPriceJSON")) == null) ? null : jSONObject3.getString("formattedAmount");
                        if (string3 == null) {
                            string3 = InitSecurityBridge.BLANK_STRING;
                        }
                        String string4 = jSONObject != null ? jSONObject.getString("title") : null;
                        if (string4 == null) {
                            string4 = InitSecurityBridge.BLANK_STRING;
                        }
                        JSONObject fields4 = aVar.getData().getFields();
                        String string5 = (fields4 == null || (jSONObject2 = fields4.getJSONObject("shopView")) == null) ? null : jSONObject2.getString("name");
                        if (string5 == null) {
                            string5 = InitSecurityBridge.BLANK_STRING;
                        }
                        arrayList2.add(new SimpleCartItemModel.ProductItemModel(string2, string4, string5, string3));
                    }
                    z2 = false;
                    i2 = 1;
                }
            } else {
                i = 0;
            }
            if (i < 4) {
                for (int i3 = 0; i3 < 4; i3++) {
                    arrayList2.add(new SimpleCartItemModel.PlaceholderItemModel(com.aliexpress.service.utils.a.a(context, 120.0f), true, false));
                }
            }
            r7 = 1;
            list = arrayList2;
        }
        recyclerView.setAdapter(new a(list));
        recyclerView.setHasFixedSize((boolean) r7);
        frameLayout2.addView(linearLayout);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1170342141")) {
            Object[] objArr = new Object[2];
            objArr[0] = this;
            objArr[r7] = context;
            frameLayout = (FrameLayout) iSurgeon3.surgeon$dispatch("1170342141", objArr);
        } else {
            frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(context, 56.0f)));
            frameLayout.setBackgroundColor(-1);
            frameLayout.setPadding(com.aliexpress.service.utils.a.a(context, 16.0f), 0, com.aliexpress.service.utils.a.a(context, 16.0f), 0);
            View appCompatImageView = new AppCompatImageView(context);
            appCompatImageView.setImageResource(2131233488);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(context, 20.0f), com.aliexpress.service.utils.a.a(context, 20.0f));
            layoutParams.gravity = 16;
            appCompatImageView.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(context);
            textView2.setText("All");
            textView2.setTextSize(2, 15.0f);
            Typeface typeface = Typeface.DEFAULT_BOLD;
            textView2.setTypeface(typeface);
            textView2.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 8388627;
            layoutParams2.leftMargin = com.aliexpress.service.utils.a.a(context, 30.0f);
            textView2.setLayoutParams(layoutParams2);
            RoundedTextView roundedTextView = new RoundedTextView(context);
            CartSummaryModel cartSummaryModelC = bVar.c();
            if (cartSummaryModelC == null || (strD1 = cartSummaryModelC.d1()) == null) {
                strD1 = "Check out";
            }
            roundedTextView.setText(strD1);
            roundedTextView.setTextColor(-1);
            roundedTextView.setTextSize(2, 15.0f);
            roundedTextView.setTypeface(typeface);
            roundedTextView.setGravity(17);
            int iA = com.aliexpress.service.utils.a.a(context, 2.0f);
            roundedTextView.setPadding(iA, 0, iA, 0);
            roundedTextView.setBackgroundColor(Color.parseColor("#D3031C"));
            roundedTextView.setCornerRadius(com.aliexpress.service.utils.a.a(context, 20.0f));
            roundedTextView.setEllipsize(TextUtils.TruncateAt.END);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(com.aliexpress.service.utils.a.a(context, 120.0f), com.aliexpress.service.utils.a.a(context, 40.0f));
            layoutParams3.gravity = 8388629;
            roundedTextView.setLayoutParams(layoutParams3);
            TextView textView3 = new TextView(context);
            textView3.setText("0.00");
            textView3.setTextSize(2, 14.0f);
            textView3.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
            textView3.setTypeface(typeface);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 8388629;
            layoutParams4.setMarginEnd(com.aliexpress.service.utils.a.a(context, 124.0f));
            textView3.setLayoutParams(layoutParams4);
            frameLayout.addView(appCompatImageView);
            frameLayout.addView(textView2);
            frameLayout.addView(roundedTextView);
            frameLayout.addView(textView3);
        }
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, com.aliexpress.service.utils.a.a(context, 56.0f));
        layoutParams5.gravity = 80;
        l lVar = l.a;
        frameLayout2.addView(frameLayout, layoutParams5);
        frameLayout2.post(new m(context, 3));
        return frameLayout2;
    }
}
