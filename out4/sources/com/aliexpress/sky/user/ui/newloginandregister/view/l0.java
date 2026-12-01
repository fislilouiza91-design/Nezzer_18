package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import com.aliexpress.sky.user.widgets.SkyEditTextForPassword;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SourceDebugExtension({"SMAP\nSkyLoginOrRegisterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkyLoginOrRegisterFragment.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SkyLoginOrRegisterFragment$initListener$10\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,2999:1\n107#2:3000\n79#2,22:3001\n*S KotlinDebug\n*F\n+ 1 SkyLoginOrRegisterFragment.kt\ncom/aliexpress/sky/user/ui/newloginandregister/view/SkyLoginOrRegisterFragment$initListener$10\n*L\n969#1:3000\n969#1:3001,22\n*E\n"})
public final class l0 implements SkyEditTextForEmailOrPhone.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public l0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1342474927")) {
            iSurgeon.surgeon$dispatch("1342474927", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(false);
        }
        if (skyLoginOrRegisterFragment.i) {
            RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234162);
            }
        } else {
            RelativeLayout relativeLayout3 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234175);
            }
        }
        TextView textView = skyLoginOrRegisterFragment.X0;
        if (textView != null) {
            textView.setVisibility(8);
        }
        skyLoginOrRegisterFragment.g4(true);
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133615978")) {
            iSurgeon.surgeon$dispatch("-2133615978", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        RelativeLayout relativeLayout = skyLoginOrRegisterFragment.d1;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(true);
        }
        if (skyLoginOrRegisterFragment.i) {
            RelativeLayout relativeLayout2 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout2 != null) {
                relativeLayout2.setBackgroundResource(2131234149);
            }
        } else {
            RelativeLayout relativeLayout3 = skyLoginOrRegisterFragment.d1;
            if (relativeLayout3 != null) {
                relativeLayout3.setBackgroundResource(2131234173);
            }
        }
        SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
        String strValueOf = String.valueOf(skyEditTextForEmailOrPhone != null ? skyEditTextForEmailOrPhone.getText() : null);
        int length = strValueOf.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = kotlin.jvm.internal.i.h(strValueOf.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (skyLoginOrRegisterFragment.E3(strValueOf.subSequence(i, length + 1).toString()) && skyLoginOrRegisterFragment.j) {
            RelativeLayout relativeLayout4 = skyLoginOrRegisterFragment.e1;
            if (relativeLayout4 == null) {
                return;
            }
            relativeLayout4.setVisibility(0);
            return;
        }
        RelativeLayout relativeLayout5 = skyLoginOrRegisterFragment.e1;
        if (relativeLayout5 == null) {
            return;
        }
        relativeLayout5.setVisibility(8);
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4706970")) {
            iSurgeon.surgeon$dispatch("4706970", new Object[]{this});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        skyLoginOrRegisterFragment.D = true;
        SkyEditTextForPassword skyEditTextForPassword = skyLoginOrRegisterFragment.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.setVisibility(8);
        }
        TextView textView = skyLoginOrRegisterFragment.a1;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = skyLoginOrRegisterFragment.b1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        TextView textView2 = skyLoginOrRegisterFragment.c1;
        if (textView2 != null) {
            textView2.setText(com.aidc.immortal.a.a.getString(2131886904));
        }
        TextView textView3 = skyLoginOrRegisterFragment.S0;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = skyLoginOrRegisterFragment.Z0;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        TextView textView5 = skyLoginOrRegisterFragment.f1;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        TextView textView6 = skyLoginOrRegisterFragment.Y0;
        if (textView6 != null) {
            textView6.setVisibility(8);
        }
        RelativeLayout relativeLayout = skyLoginOrRegisterFragment.e1;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone.c
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1681240492")) {
            iSurgeon.surgeon$dispatch("-1681240492", new Object[]{this});
            return;
        }
        SkyEditTextForPassword skyEditTextForPassword = this.a.T;
        if (skyEditTextForPassword != null) {
            skyEditTextForPassword.clearFocus();
        }
    }
}
