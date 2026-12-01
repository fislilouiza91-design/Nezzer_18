package com.aliexpress.sky.user.ui.fragments;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.sky.user.util.b0;
import com.aliexpress.sky.user.util.c0;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import dm.j;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/sky/user/ui/fragments/SkyRuBanLoginDialogFragment;", "Ls61/c;", "<init>", "()V", "a", "SkyUser_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkyRuBanLoginDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyRuBanLoginDialogFragment.kt\ncom/aliexpress/sky/user/ui/fragments/SkyRuBanLoginDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
public final class SkyRuBanLoginDialogFragment extends s61.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a b = new a();

    @Nullable
    public TextView a;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-659992800") ? (String) iSurgeon.surgeon$dispatch("-659992800", new Object[]{this}) : "SkyRuBanLoginDialogFragment";
        }
    }

    public static final class b extends ClickableSpan {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ String b;

        public b(String str) {
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1509810822")) {
                iSurgeon.surgeon$dispatch("-1509810822", new Object[]{this, view});
            } else {
                i.f(view, AKPopConfig.ATTACH_MODE_VIEW);
                Nav.d(SkyRuBanLoginDialogFragment.this.getActivity()).z(this.b);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(@NotNull TextPaint textPaint) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2017673853")) {
                iSurgeon.surgeon$dispatch("2017673853", new Object[]{this, textPaint});
                return;
            }
            i.f(textPaint, "ds");
            textPaint.setColor(SkyRuBanLoginDialogFragment.this.getResources().getColor(2131101014));
            textPaint.setUnderlineText(false);
        }
    }

    public static void E2(SkyRuBanLoginDialogFragment skyRuBanLoginDialogFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030055571")) {
            iSurgeon.surgeon$dispatch("1030055571", new Object[]{skyRuBanLoginDialogFragment, view});
            return;
        }
        Dialog dialog = skyRuBanLoginDialogFragment.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        c0.o("SkyRuBanLoginDialogFragment", "RuBanLoginPrivacyClick", null);
    }

    @Override // s61.c
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        l lVar;
        Window window;
        Window window2;
        Window window3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046024129")) {
            return (View) iSurgeon.surgeon$dispatch("2046024129", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        i.f(layoutInflater, "inflater");
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window3 = dialog.getWindow()) == null) ? null : window3.getAttributes();
        if (attributes != null) {
            attributes.gravity = 17;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.requestFeature(1);
        }
        try {
            Dialog dialog4 = getDialog();
            if (dialog4 == null || (window = dialog4.getWindow()) == null) {
                lVar = null;
            } else {
                window.setBackgroundDrawable(new ColorDrawable(0));
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        View viewInflate = layoutInflater.inflate(2131560750, viewGroup, false);
        this.a = (TextView) viewInflate.findViewById(2131367852);
        TextView textView = (TextView) viewInflate.findViewById(2131367851);
        if (textView != null) {
            textView.setOnClickListener(new com.aliexpress.android.placeorder.ui.half.c(this, 1));
        }
        try {
            String string = getString(2131887083);
            i.e(string, "getString(R.string.buyer_ru_account_forbid_text)");
            String string2 = getString(2131887084);
            i.e(string2, "getString(R.string.buyer…account_forbid_text_area)");
            String str = MessageFormat.format(string, string2);
            i.e(str, "intro");
            int iC = w.C(str, string2, 0, false, 6);
            int length = string2.length() + iC;
            if (iC == -1) {
                TextView textView2 = this.a;
                if (textView2 != null) {
                    textView2.setText(string);
                }
                c0.o("PasskeySetting", "loadIntroFailed", null);
            } else {
                String strD = b0.d(tg0.e.q().g());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new b(strD), iC, length, 34);
                TextView textView3 = this.a;
                if (textView3 != null) {
                    textView3.setText(spannableStringBuilder);
                }
                TextView textView4 = this.a;
                if (textView4 != null) {
                    textView4.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        } catch (Exception e) {
            j.a("SkyRuBanLoginDialogFragment", e);
        }
        return viewInflate;
    }

    @Override // s61.c
    public final void onResume() {
        Window window;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997762688")) {
            iSurgeon.surgeon$dispatch("997762688", new Object[]{this});
            return;
        }
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(com.aliexpress.service.utils.a.i(getContext()), -2);
    }
}
