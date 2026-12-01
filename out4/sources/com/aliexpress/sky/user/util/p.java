package com.aliexpress.sky.user.util;

import android.app.Activity;
import android.graphics.Typeface;
import android.text.Html;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.widgets.SkyPasswordEditTextWithEye;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Pattern a = Pattern.compile("^[\\w]{6,20}$");

    public static void a(@NonNull Activity activity, String str, p61.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-642470453")) {
            return;
        }
        try {
            if (activity == null) {
                throw new NullPointerException("context is null");
            }
            View viewInflate = View.inflate(activity, 2131560761, null);
            TextView textView = (TextView) viewInflate.findViewById(2131367292);
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) viewInflate.findViewById(2131363280);
            SkyPasswordEditTextWithEye skyPasswordEditTextWithEye = (SkyPasswordEditTextWithEye) viewInflate.findViewById(2131363293);
            TextView textView2 = (TextView) viewInflate.findViewById(2131367037);
            skyPasswordEditTextWithEye.setTypeface(Typeface.DEFAULT);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(2131362679);
            checkBox.setChecked(true);
            if (com.aliexpress.service.utils.x.f(str)) {
                textView.setVisibility(0);
                textView.setText(Html.fromHtml(str));
            } else {
                textView.setVisibility(8);
                textView.setText("");
            }
            textView.setOnClickListener(new l(activity));
            MaterialDialog.b bVar = new MaterialDialog.b(activity);
            bVar.n = viewInflate;
            bVar.J = false;
            bVar.h(2131891100);
            bVar.d(2131890986);
            bVar.c(2131101010);
            bVar.f(2131891029);
            bVar.e(2131101010);
            bVar.B = false;
            bVar.s = new m(autoCompleteTextView, skyPasswordEditTextWithEye, activity, checkBox, aVar);
            MaterialDialog materialDialog = new MaterialDialog(bVar);
            materialDialog.setCanceledOnTouchOutside(false);
            materialDialog.show();
            checkBox.setOnCheckedChangeListener(new n(materialDialog));
            textView2.setOnClickListener(new o(activity));
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("", e, new Object[0]);
            dm.j.a("SkyAccountDialogUtils_showActiveAccountDialog_error", e);
        }
    }
}
