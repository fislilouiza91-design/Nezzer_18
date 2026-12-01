package u5;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.l;
import kotlin.text.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(View view, TextView textView, String str, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490570985")) {
            iSurgeon.surgeon$dispatch("-490570985", new Object[]{view, textView, str, view2});
            return;
        }
        kotlin.jvm.internal.i.f(view, "$body");
        boolean z10 = view.getVisibility() != 0;
        view.setVisibility(z10 ? 0 : 8);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("  ");
        sb2.append(z10 ? "▲" : "▼");
        textView.setText(sb2.toString());
    }

    public static void b(Dialog dialog, Context context, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1977887054")) {
            iSurgeon.surgeon$dispatch("1977887054", new Object[]{dialog, context, dialogInterface});
            return;
        }
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout((int) (context.getResources().getDisplayMetrics().widthPixels * 0.9f), -2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.5f;
        l lVar = l.a;
        window.setAttributes(attributes);
        window.addFlags(2);
    }

    public static void c(final Context context, final AHETemplateItem aHETemplateItem, final e eVar, final String str, final Dialog dialog, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1623812003")) {
            iSurgeon.surgeon$dispatch("-1623812003", new Object[]{context, aHETemplateItem, eVar, str, dialog, view});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$bizType");
        new AlertDialog.Builder(context).setTitle("移除当前版本").setMessage("确认移除 " + ((Object) aHETemplateItem.name) + ' ' + aHETemplateItem.version + " 吗？").setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("移除", new DialogInterface.OnClickListener() { // from class: u5.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Dialog dialog2 = dialog;
                Context context2 = context;
                e.d(eVar, str, aHETemplateItem, dialog2, context2, dialogInterface, i10);
            }
        }).show();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    public static void d(e eVar, String str, AHETemplateItem aHETemplateItem, Dialog dialog, Context context, DialogInterface dialogInterface, int i10) {
        boolean zBooleanValue;
        o5.h hVarI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562544068")) {
            iSurgeon.surgeon$dispatch("1562544068", new Object[]{eVar, str, aHETemplateItem, dialog, context, dialogInterface, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        kotlin.jvm.internal.i.f(str, "$bizType");
        m5.g gVarH = m5.g.h();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "418998667")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("418998667", new Object[]{eVar, str, aHETemplateItem})).booleanValue();
        } else if (!r5.b.c(aHETemplateItem, str) || aHETemplateItem.isPreset || (hVarI = m5.g.h().i(aHETemplateItem, str)) == null) {
            zBooleanValue = false;
        } else {
            String strC = p5.b.d().c();
            if (TextUtils.isEmpty(strC)) {
                zBooleanValue = false;
            } else {
                kotlin.jvm.internal.i.e(strC, "templateRoot");
                boolean zG = eVar.g(strC, hVarI.f15033a);
                HashMap map = hVarI.f15034b;
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        zG = eVar.g(strC, (String) it.next()) && zG;
                    }
                }
                zBooleanValue = zG;
                p5.b.d().a();
            }
        }
        gVarH.q(aHETemplateItem, str);
        dialog.dismiss();
        Toast.makeText(context, zBooleanValue ? "已移除当前版本" : "已移除模板记录，本地文件未找到或未清理", 0).show();
    }

    public final View e(Context context, final String str, final View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1658878024")) {
            return (View) iSurgeon.surgeon$dispatch("1658878024", new Object[]{this, context, str, view});
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        final TextView textView = new TextView(context);
        textView.setText(kotlin.jvm.internal.i.l("  ▼", str));
        textView.setTextSize(14.0f);
        textView.setTextColor(-16777216);
        textView.setGravity(16);
        textView.setPadding(h(context, 4), h(context, 8), h(context, 4), h(context, 8));
        textView.setClickable(true);
        view.setVisibility(8);
        textView.setOnClickListener(new View.OnClickListener() { // from class: u5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e.a(view, textView, str, view2);
            }
        });
        linearLayout.addView(textView);
        linearLayout.addView(view);
        return linearLayout;
    }

    public final TextView f(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2051585908")) {
            return (TextView) iSurgeon.surgeon$dispatch("2051585908", new Object[]{this, context, str});
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(12.0f);
        textView.setTextColor(-12303292);
        textView.setPadding(h(context, 8), h(context, 4), h(context, 8), h(context, 4));
        return textView;
    }

    public final boolean g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1128764275")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1128764275", new Object[]{this, str, str2})).booleanValue();
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                File canonicalFile = new File(str).getCanonicalFile();
                File canonicalFile2 = new File(str2).getCanonicalFile();
                String strL = kotlin.jvm.internal.i.l(File.separator, canonicalFile.getPath());
                String path = canonicalFile2.getPath();
                kotlin.jvm.internal.i.e(path, "target.path");
                if (!t.t(path, strL, false) || canonicalFile2.isDirectory() || (canonicalFile2.exists() && !canonicalFile2.delete())) {
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public final int h(Context context, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1593533341") ? ((Integer) iSurgeon.surgeon$dispatch("1593533341", new Object[]{this, context, Integer.valueOf(i10)})).intValue() : o6.d.c(context, i10);
    }

    public final void i(@NotNull final Context context, @NotNull final AHETemplateItem aHETemplateItem, @Nullable JSONObject jSONObject, @NotNull final String str) {
        char c10;
        int i10;
        View view;
        String jSONString;
        View view2;
        View view3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367512856")) {
            iSurgeon.surgeon$dispatch("-1367512856", new Object[]{this, context, aHETemplateItem, jSONObject, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, AHESnapshotModel.KEY_BIZ_TYPE);
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        int iH = h(context, 6);
        linearLayout.setPadding(iH, iH, iH, iH);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(iH);
        l lVar = l.a;
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(context);
        textView.setText(aHETemplateItem.name);
        textView.setTextSize(14.0f);
        textView.setTextColor(-16777216);
        linearLayout.addView(textView);
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1603449105")) {
            c10 = 4;
            i10 = 1;
            view = (View) iSurgeon2.surgeon$dispatch("1603449105", new Object[]{this, context, aHETemplateItem});
        } else {
            c10 = 4;
            LinearLayout linearLayout3 = new LinearLayout(context);
            linearLayout3.setOrientation(1);
            linearLayout3.addView(f(context, kotlin.jvm.internal.i.l(aHETemplateItem.name, "名称：")));
            i10 = 1;
            linearLayout3.addView(f(context, kotlin.jvm.internal.i.l(Long.valueOf(aHETemplateItem.version), "版本：")));
            linearLayout3.addView(f(context, kotlin.jvm.internal.i.l(aHETemplateItem.templateUrl, "URL：")));
            linearLayout3.addView(f(context, kotlin.jvm.internal.i.l(Boolean.valueOf(aHETemplateItem.isPreset), "命中内置：")));
            view = linearLayout3;
        }
        linearLayout2.addView(e(context, "卡片信息", view));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1018138537")) {
            Object[] objArr = new Object[3];
            objArr[0] = this;
            objArr[i10] = context;
            objArr[2] = jSONObject;
            view2 = (View) iSurgeon3.surgeon$dispatch("1018138537", objArr);
        } else {
            try {
                SerializerFeature[] serializerFeatureArr = new SerializerFeature[i10];
                serializerFeatureArr[0] = SerializerFeature.PrettyFormat;
                jSONString = JSON.toJSONString(jSONObject, serializerFeatureArr);
            } catch (Throwable unused) {
                if (jSONObject == null || (jSONString = jSONObject.toJSONString()) == null) {
                    jSONString = "null";
                }
            }
            ScrollView scrollView2 = new ScrollView(context);
            kotlin.jvm.internal.i.e(jSONString, "value");
            TextView textViewF = f(context, jSONString);
            textViewF.setTypeface(Typeface.MONOSPACE);
            textViewF.setTextIsSelectable(true);
            l lVar2 = l.a;
            scrollView2.addView(textViewF);
            view2 = scrollView2;
        }
        linearLayout2.addView(e(context, "渲染数据", view2));
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1109574151")) {
            Object[] objArr2 = new Object[5];
            objArr2[0] = this;
            objArr2[1] = context;
            objArr2[2] = dialog;
            objArr2[3] = aHETemplateItem;
            objArr2[c10] = str;
            view3 = (View) iSurgeon4.surgeon$dispatch("1109574151", objArr2);
        } else {
            Button button = new Button(context);
            button.setText("移除当前版本");
            button.setEnabled(!aHETemplateItem.isPreset);
            button.setOnClickListener(new View.OnClickListener() { // from class: u5.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    e.c(context, aHETemplateItem, this, str, dialog, view4);
                }
            });
            view3 = button;
        }
        linearLayout2.addView(e(context, "操作", view3));
        scrollView.addView(linearLayout2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) (context.getResources().getDisplayMetrics().heightPixels * 0.6f));
        layoutParams.topMargin = h(context, 8);
        linearLayout.addView(scrollView, layoutParams);
        dialog.setContentView(linearLayout);
        dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: u5.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                e.b(dialog, context, dialogInterface);
            }
        });
        dialog.show();
    }
}
