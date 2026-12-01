package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.global.payment.sdk.pojo.TextInputFieldData;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class s1 extends ArrayAdapter<TextInputFieldData.PrefixItemData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextInputWithPrefixSelectLayout f12460a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(TextInputWithPrefixSelectLayout textInputWithPrefixSelectLayout, Context context, List list) {
        super(context, 2131560437, list);
        this.f12460a = textInputWithPrefixSelectLayout;
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        ImageView imageView;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1968978030")) {
            return (View) iSurgeon.surgeon$dispatch("1968978030", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
        }
        TextInputFieldData.PrefixItemData item = getItem(i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (view == null) {
            view = layoutInflaterFrom.inflate(2131560436, viewGroup, false);
            imageView = (ImageView) view.findViewById(2131367977);
            textView = (TextView) view.findViewById(2131367978);
        } else {
            imageView = (ImageView) view.findViewById(2131367977);
            textView = (TextView) view.findViewById(2131367978);
        }
        if (TextUtils.isEmpty(item.icon)) {
            imageView.setVisibility(4);
        } else {
            imageView.setVisibility(0);
            this.f12460a.d(imageView, item.icon);
        }
        if (TextUtils.isEmpty(item.value)) {
            textView.setVisibility(4);
            return view;
        }
        textView.setVisibility(0);
        textView.setText(item.value);
        return view;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        ImageView imageView;
        TextView textView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-115912417")) {
            return (View) iSurgeon.surgeon$dispatch("-115912417", new Object[]{this, Integer.valueOf(i10), view, viewGroup});
        }
        TextInputFieldData.PrefixItemData item = getItem(i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (view == null) {
            view = layoutInflaterFrom.inflate(2131560437, viewGroup, false);
            imageView = (ImageView) view.findViewById(2131367979);
            textView = (TextView) view.findViewById(2131367980);
        } else {
            imageView = (ImageView) view.findViewById(2131367979);
            textView = (TextView) view.findViewById(2131367980);
        }
        if (TextUtils.isEmpty(item.icon)) {
            imageView.setVisibility(4);
        } else {
            imageView.setVisibility(0);
            this.f12460a.d(imageView, item.icon);
        }
        if (TextUtils.isEmpty(item.value)) {
            textView.setVisibility(4);
            return view;
        }
        textView.setVisibility(0);
        textView.setText(item.value);
        return view;
    }
}
