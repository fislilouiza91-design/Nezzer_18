package p01;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(TextView textView, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374542572")) {
            iSurgeon.surgeon$dispatch("-374542572", new Object[]{textView, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        try {
            textView.setText(Html.fromHtml(str.trim()));
        } catch (Exception unused) {
            textView.setVisibility(8);
        }
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296415824")) {
            return (String) iSurgeon.surgeon$dispatch("-1296415824", new Object[]{str});
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb2 = new StringBuilder();
        for (char c12 : charArray) {
            Character chValueOf = Character.valueOf(c12);
            if (Character.isDigit(c12)) {
                sb2.append(chValueOf);
            }
        }
        return sb2.toString();
    }

    public static String c(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725602373")) {
            return (String) iSurgeon.surgeon$dispatch("1725602373", new Object[]{str, str2});
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return str;
        }
        char[] charArray = b(str).toCharArray();
        char[] charArray2 = str2.toCharArray();
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (int i13 = 0; i13 < charArray2.length && i12 < charArray.length; i13++) {
            char c12 = charArray2[i13];
            if (c12 != '*') {
                sb2.append(c12);
            } else {
                sb2.append(charArray[i12]);
                i12++;
            }
        }
        while (i12 < charArray.length) {
            sb2.append(charArray[i12]);
            i12++;
        }
        return sb2.toString();
    }

    public static void d(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "400206623")) {
            iSurgeon.surgeon$dispatch("400206623", new Object[]{textView});
        } else if (textView != null) {
            textView.setCompoundDrawablesRelative(null, textView.getCompoundDrawablesRelative()[1], textView.getCompoundDrawablesRelative()[2], textView.getCompoundDrawablesRelative()[3]);
        }
    }

    public static void e(TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490876577")) {
            iSurgeon.surgeon$dispatch("-490876577", new Object[]{textView, 2131232169, 12, 12});
            return;
        }
        if (textView != null) {
            Context context = textView.getContext();
            Drawable drawable = context.getResources().getDrawable(2131232169);
            if (drawable != null) {
                float f12 = 12;
                drawable.setBounds(0, 0, com.aliexpress.service.utils.a.a(context, f12), com.aliexpress.service.utils.a.a(context, f12));
                textView.setCompoundDrawablesRelative(drawable, textView.getCompoundDrawablesRelative()[1], textView.getCompoundDrawablesRelative()[2], textView.getCompoundDrawablesRelative()[3]);
            }
        }
    }
}
