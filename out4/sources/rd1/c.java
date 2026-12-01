package rd1;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.t;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.LoadSate;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import hd1.i0;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBonusItemViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusItemViewHolder.kt\ncom/aliexpress/w/library/page/bonus/vh/BonusItemViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1855#2,2:115\n*S KotlinDebug\n*F\n+ 1 BonusItemViewHolder.kt\ncom/aliexpress/w/library/page/bonus/vh/BonusItemViewHolder\n*L\n81#1:115,2\n*E\n"})
public final class c extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;
    public final Typeface b;

    @NotNull
    public final i0 c;

    public c(@NotNull View view) {
        super(view);
        this.a = view;
        this.b = Typeface.create("sans-serif", 0);
        i0 i0VarA = i0.a(view);
        i.e(i0VarA, "bind(item)");
        this.c = i0VarA;
    }

    public static void S(c cVar, BonusItemDTO bonusItemDTO, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097119314")) {
            iSurgeon.surgeon$dispatch("-2097119314", new Object[]{cVar, bonusItemDTO, view});
            return;
        }
        i.f(cVar, "this$0");
        i.f(bonusItemDTO, "$bonus");
        cVar.V(bonusItemDTO);
    }

    public static void T(c cVar, BonusItemDTO bonusItemDTO, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017577267")) {
            iSurgeon.surgeon$dispatch("-1017577267", new Object[]{cVar, bonusItemDTO, view});
            return;
        }
        i.f(cVar, "this$0");
        i.f(bonusItemDTO, "$bonus");
        Nav.d(cVar.a.getContext()).z(bonusItemDTO.getBtnUrl());
    }

    public final void U(@NotNull final BonusItemDTO bonusItemDTO, int i, int i2, @NotNull LoadSate loadSate) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1077995127")) {
            iSurgeon.surgeon$dispatch("-1077995127", new Object[]{this, bonusItemDTO, Integer.valueOf(i), Integer.valueOf(i2), loadSate});
            return;
        }
        i.f(bonusItemDTO, "bonus");
        i.f(loadSate, CommonConstant.ReqAccessTokenParam.STATE_LABEL);
        int i3 = i2 - 1;
        i0 i0Var = this.c;
        if (i == i3 || (i == i2 - 2 && loadSate == LoadSate.LoadEnd)) {
            i0Var.b.setVisibility(8);
        } else {
            i0Var.b.setVisibility(0);
        }
        i0Var.e.setText(bonusItemDTO.getEventTimeString());
        i0Var.g.setText(bonusItemDTO.getAmountString());
        i0Var.f.setText(bonusItemDTO.getItemTitle());
        i0Var.a.removeAllViews();
        if (bonusItemDTO.getShowArrow()) {
            List<String> infos = bonusItemDTO.getInfos();
            AppCompatTextView appCompatTextView = i0Var.c;
            if (infos != null) {
                List<String> infos2 = bonusItemDTO.getInfos();
                i.c(infos2);
                if (!infos2.isEmpty()) {
                    appCompatTextView.setVisibility(0);
                    appCompatTextView.setOnClickListener(new t(this, bonusItemDTO));
                }
            }
            appCompatTextView.setVisibility(8);
            return;
        }
        V(bonusItemDTO);
        TextView textView = i0Var.d;
        textView.setVisibility(8);
        String btnText = bonusItemDTO.getBtnText();
        if (btnText == null || btnText.length() == 0) {
            return;
        }
        textView.setVisibility(0);
        textView.setText(bonusItemDTO.getBtnText());
        textView.setOnClickListener(new View.OnClickListener() { // from class: rd1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.T(this.a, bonusItemDTO, view);
            }
        });
    }

    public final void V(BonusItemDTO bonusItemDTO) {
        Object obj;
        CharSequence charSequence;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940098764")) {
            iSurgeon.surgeon$dispatch("940098764", new Object[]{this, bonusItemDTO});
            return;
        }
        i0 i0Var = this.c;
        i0Var.c.setVisibility(8);
        bonusItemDTO.setShowArrow(false);
        List<String> infos = bonusItemDTO.getInfos();
        if (infos != null) {
            for (String str : infos) {
                if (!TextUtils.isEmpty(str)) {
                    LinearLayout linearLayout = i0Var.a;
                    i.c(str);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1619407140")) {
                        charSequence = (CharSequence) iSurgeon2.surgeon$dispatch("-1619407140", new Object[]{this, str});
                    } else {
                        try {
                            obj = Result.constructor-impl(Html.fromHtml(str));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(g.a(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Spanned spanned = (Spanned) obj;
                        charSequence = str;
                        if (spanned != null) {
                            charSequence = spanned;
                        }
                    }
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "900352946")) {
                        textView = (TextView) iSurgeon3.surgeon$dispatch("900352946", new Object[]{this, charSequence});
                    } else {
                        View view = this.a;
                        TextView textView2 = new TextView(view.getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = com.aliexpress.service.utils.a.a(view.getContext(), 4.0f);
                        textView2.setLayoutParams(layoutParams);
                        textView2.setTextSize(2, 12.0f);
                        textView2.setTextColor(androidx.core.content.res.a.b(view.getContext().getResources(), 2131100719, (Resources.Theme) null));
                        textView2.setTypeface(this.b);
                        textView2.setText(charSequence);
                        id1.b.a(textView2, null, 60);
                        textView = textView2;
                    }
                    linearLayout.addView(textView);
                }
            }
        }
    }
}
