package com.alibaba.felin.optional.dialog;

import android.R;
import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i extends ArrayAdapter<CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialDialog f10549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GravityEnum f10550b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10551a;

        static {
            int[] iArr = new int[MaterialDialog.ListType.values().length];
            f10551a = iArr;
            try {
                iArr[MaterialDialog.ListType.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10551a[MaterialDialog.ListType.MULTI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public i(MaterialDialog materialDialog, int i10, CharSequence[] charSequenceArr) {
        super(materialDialog.f10482c.f10500a, i10, 2131366812, charSequenceArr);
        this.f10549a = materialDialog;
        this.f10550b = materialDialog.f10482c.f10505f;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @SuppressLint({"WrongViewCast"})
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        TextView textView = (TextView) view2.findViewById(2131366812);
        int[] iArr = a.f10551a;
        MaterialDialog materialDialog = this.f10549a;
        int i11 = iArr[materialDialog.f10496q.ordinal()];
        MaterialDialog.b bVar = materialDialog.f10482c;
        if (i11 == 1) {
            RadioButton radioButton = (RadioButton) view2.findViewById(2131362954);
            boolean z10 = bVar.f10525z == i10;
            radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{f.c(radioButton.getContext(), R.attr.textColorSecondary, 0), bVar.f10514o}));
            radioButton.setChecked(z10);
        } else if (i11 == 2) {
            CheckBox checkBox = (CheckBox) view2.findViewById(2131362954);
            boolean zContains = materialDialog.f10497r.contains(Integer.valueOf(i10));
            checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{R.attr.state_checked}}, new int[]{f.c(checkBox.getContext(), R.attr.textColorSecondary, 0), bVar.f10514o}));
            checkBox.setChecked(zContains);
        }
        textView.setText(bVar.f10510k[i10]);
        textView.setTextColor(bVar.L);
        materialDialog.e(textView, bVar.C);
        view2.setTag(i10 + ":" + ((Object) bVar.f10510k[i10]));
        ViewGroup viewGroup2 = (ViewGroup) view2;
        GravityEnum gravityEnum = this.f10550b;
        ((LinearLayout) viewGroup2).setGravity(gravityEnum.getGravityInt() | 16);
        if (viewGroup2.getChildCount() == 2) {
            if (gravityEnum == GravityEnum.END && getContext().getResources().getConfiguration().getLayoutDirection() != 1 && (viewGroup2.getChildAt(0) instanceof CompoundButton)) {
                CompoundButton compoundButton = (CompoundButton) viewGroup2.getChildAt(0);
                viewGroup2.removeView(compoundButton);
                TextView textView2 = (TextView) viewGroup2.getChildAt(0);
                viewGroup2.removeView(textView2);
                textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingLeft(), textView2.getPaddingBottom());
                viewGroup2.addView(textView2);
                viewGroup2.addView(compoundButton);
            } else if (gravityEnum == GravityEnum.START && getContext().getResources().getConfiguration().getLayoutDirection() == 1 && (viewGroup2.getChildAt(1) instanceof CompoundButton)) {
                CompoundButton compoundButton2 = (CompoundButton) viewGroup2.getChildAt(1);
                viewGroup2.removeView(compoundButton2);
                TextView textView3 = (TextView) viewGroup2.getChildAt(0);
                viewGroup2.removeView(textView3);
                textView3.setPadding(textView3.getPaddingRight(), textView3.getPaddingTop(), textView3.getPaddingRight(), textView3.getPaddingBottom());
                viewGroup2.addView(compoundButton2);
                viewGroup2.addView(textView3);
            }
        }
        if (viewGroup2.getChildCount() == 2) {
            if (viewGroup2.getChildAt(0) instanceof CompoundButton) {
                viewGroup2.getChildAt(0).setBackground(null);
                return view2;
            }
            if (viewGroup2.getChildAt(1) instanceof CompoundButton) {
                viewGroup2.getChildAt(1).setBackground(null);
            }
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
