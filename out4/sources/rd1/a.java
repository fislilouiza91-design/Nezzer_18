package rd1;

import aa0.c0;
import aa0.d0;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.bonus.bean.BonusItemDTO;
import com.aliexpress.w.library.page.bonus.bean.LoadSate;
import hd1.h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nBonusHistoryViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BonusHistoryViewHolder.kt\ncom/aliexpress/w/library/page/bonus/vh/BonusHistoryViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1855#2,2:168\n*S KotlinDebug\n*F\n+ 1 BonusHistoryViewHolder.kt\ncom/aliexpress/w/library/page/bonus/vh/BonusHistoryViewHolder\n*L\n92#1:168,2\n*E\n"})
public final class a extends RecyclerView.ViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;
    public final Typeface b;

    @NotNull
    public final h0 c;

    public a(@NotNull View view) {
        super(view);
        this.a = view;
        this.b = Typeface.create("sans-serif", 0);
        h0 h0VarA = h0.a(view);
        i.e(h0VarA, "bind(bonusView)");
        this.c = h0VarA;
    }

    public static void S(a aVar, BonusItemDTO bonusItemDTO, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "804222104")) {
            iSurgeon.surgeon$dispatch("804222104", new Object[]{aVar, bonusItemDTO, view});
        } else {
            i.f(aVar, "this$0");
            Nav.d(aVar.a.getContext()).z(bonusItemDTO.getBtnUrl());
        }
    }

    public static void T(a aVar, BonusItemDTO bonusItemDTO, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "726231833")) {
            iSurgeon.surgeon$dispatch("726231833", new Object[]{aVar, bonusItemDTO, view});
        } else {
            i.f(aVar, "this$0");
            aVar.W(bonusItemDTO);
        }
    }

    public final void U(@NotNull List list, int i, @NotNull ArrayList arrayList, @NotNull LoadSate loadSate) {
        char c;
        int iIntValue;
        int iIntValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-247764097")) {
            iSurgeon.surgeon$dispatch("-247764097", new Object[]{this, list, Integer.valueOf(i), arrayList, loadSate});
            return;
        }
        i.f(list, "bonusItems");
        i.f(arrayList, "drawables");
        i.f(loadSate, "currentState");
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1627778379");
        h0 h0Var = this.c;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("-1627778379", new Object[]{this, list, Integer.valueOf(i), loadSate, arrayList});
        } else {
            View view = this.a;
            Resources resources = view.getContext().getResources();
            ThreadLocal threadLocal = androidx.core.content.res.a.a;
            Drawable drawableA = androidx.core.content.res.a.a.a(resources, 2131233103, (Resources.Theme) null);
            ColorDrawable colorDrawable = new ColorDrawable(-1);
            Drawable drawableA2 = androidx.core.content.res.a.a.a(view.getContext().getResources(), 2131233065, (Resources.Theme) null);
            Drawable drawableA3 = androidx.core.content.res.a.a.a(view.getContext().getResources(), 2131233095, (Resources.Theme) null);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "599456207")) {
                c = 0;
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("599456207", new Object[]{this, Integer.valueOf(i)})).intValue();
            } else {
                c = 0;
                iIntValue = i == 0 ? -1 : i - 1;
            }
            int size = list.size();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1137803222")) {
                Integer numValueOf = Integer.valueOf(size);
                Integer numValueOf2 = Integer.valueOf(i);
                Object[] objArr = new Object[4];
                objArr[c] = this;
                objArr[1] = numValueOf;
                objArr[2] = numValueOf2;
                objArr[3] = loadSate;
                iIntValue2 = ((Integer) iSurgeon4.surgeon$dispatch("-1137803222", objArr)).intValue();
            } else if (size - 1 == i) {
                iIntValue2 = -2;
            } else {
                iIntValue2 = (size + (-2) == i && loadSate == LoadSate.LoadEnd) ? -3 : i + 1;
            }
            if (!V(i, iIntValue, list) && !V(i, iIntValue2, list)) {
                view.setBackground(drawableA3);
                h0Var.b.setVisibility(8);
            } else if (!V(i, iIntValue, list)) {
                view.setBackground(drawableA);
                h0Var.b.setVisibility(0);
            } else if (V(i, iIntValue2, list)) {
                h0Var.b.setVisibility(0);
                view.setBackground(colorDrawable);
            } else {
                h0Var.b.setVisibility(0);
                view.setBackground(drawableA2);
            }
        }
        BonusItemDTO bonusItemDTO = (BonusItemDTO) list.get(i);
        h0Var.e.setText(bonusItemDTO.getEventTimeString());
        h0Var.i.setText(bonusItemDTO.getAmountString());
        h0Var.h.setText(bonusItemDTO.getItemTitle());
        String itemRefundTitle = bonusItemDTO.getItemRefundTitle();
        String itemRefundAmountString = bonusItemDTO.getItemRefundAmountString();
        TextView textView = h0Var.g;
        TextView textView2 = h0Var.f;
        if (itemRefundAmountString == null || itemRefundTitle == null) {
            textView2.setVisibility(8);
            textView.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView.setVisibility(0);
            textView2.setText(itemRefundTitle);
            textView.setText(itemRefundAmountString);
        }
        h0Var.a.removeAllViews();
        TextView textView3 = h0Var.d;
        textView3.setVisibility(8);
        String btnText = bonusItemDTO.getBtnText();
        if (btnText != null && btnText.length() != 0) {
            textView3.setVisibility(0);
            textView3.setText(bonusItemDTO.getBtnText());
            textView3.setOnClickListener(new c0(this, bonusItemDTO, 6));
        }
        if (!bonusItemDTO.getShowArrow()) {
            W(bonusItemDTO);
            return;
        }
        List<String> infos = bonusItemDTO.getInfos();
        AppCompatTextView appCompatTextView = h0Var.c;
        if (infos != null) {
            List<String> infos2 = bonusItemDTO.getInfos();
            i.c(infos2);
            if (!infos2.isEmpty()) {
                appCompatTextView.setVisibility(0);
                appCompatTextView.setOnClickListener(new d0(this, bonusItemDTO, 5));
                return;
            }
        }
        appCompatTextView.setVisibility(8);
    }

    public final boolean V(int i, int i2, List list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1580644231")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1580644231", new Object[]{this, list, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        if (i2 == -3 || i2 == -2 || i2 == -1) {
            return false;
        }
        return i.a(((BonusItemDTO) list.get(i)).getTimeGroupFlag(), ((BonusItemDTO) list.get(i2)).getTimeGroupFlag());
    }

    public final void W(BonusItemDTO bonusItemDTO) {
        Object obj;
        CharSequence charSequence;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509756581")) {
            iSurgeon.surgeon$dispatch("-509756581", new Object[]{this, bonusItemDTO});
            return;
        }
        h0 h0Var = this.c;
        h0Var.c.setVisibility(8);
        bonusItemDTO.setShowArrow(false);
        List<String> infos = bonusItemDTO.getInfos();
        if (infos != null) {
            for (String str : infos) {
                if (!TextUtils.isEmpty(str)) {
                    LinearLayout linearLayout = h0Var.a;
                    i.c(str);
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1817549611")) {
                        charSequence = (CharSequence) iSurgeon2.surgeon$dispatch("1817549611", new Object[]{this, str});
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
                    if (InstrumentAPI.support(iSurgeon3, "-1784473215")) {
                        textView = (TextView) iSurgeon3.surgeon$dispatch("-1784473215", new Object[]{this, charSequence});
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
                        textView2.setMovementMethod(LinkMovementMethod.getInstance());
                        textView = textView2;
                    }
                    linearLayout.addView(textView);
                }
            }
        }
    }
}
