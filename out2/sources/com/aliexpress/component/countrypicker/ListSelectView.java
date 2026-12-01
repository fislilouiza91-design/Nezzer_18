package com.aliexpress.component.countrypicker;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.apibase.util.CountryUtil;
import com.aliexpress.common.pojo.Country;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.photopickerv2.activity.preview.MultiImagePreviewActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class ListSelectView extends LinearLayout implements View.OnClickListener, SelectionFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final String TAG = "ListSelectView";
    public static final int TYPE_COUNTRY = 0;
    public static final int TYPE_OTHER = 1;
    public static final int TYPE_SHIP_FROM = 2;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final ImageView d;
    public CharSequence[] e;
    public CharSequence[] f;
    public int g;
    public Fragment h;
    public String i;
    public int j;
    public final int k;
    public boolean l;
    public boolean m;
    public String n;

    public interface a {
    }

    public ListSelectView(Context context) {
        super(context, null);
        this.l = false;
        this.m = true;
    }

    private void setContentUI(String str) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "61962746")) {
            iSurgeon.surgeon$dispatch("61962746", new Object[]{this, str});
            return;
        }
        ImageView imageView = this.d;
        imageView.setVisibility(8);
        TextView textView = this.c;
        textView.setText(str);
        int i2 = this.k;
        if (i2 == 2) {
            imageView.setVisibility(0);
            CharSequence[] charSequenceArr = this.f;
            if (charSequenceArr == null || (i = this.g) < 0 || i >= charSequenceArr.length) {
                imageView.setImageResource(ug0.h.a(getContext(), CountryUtil.getCountryCode(str)));
            } else {
                imageView.setImageResource(ug0.h.a(getContext(), charSequenceArr[i].toString()));
            }
            textView.setText(InitSecurityBridge.BLANK_STRING);
            return;
        }
        if (i2 == 0) {
            if (str.equals("China")) {
                imageView.setVisibility(0);
                imageView.setImageResource(2131231574);
                textView.setText(InitSecurityBridge.BLANK_STRING);
                return;
            }
            for (Country country : tg0.e.q().d(com.aidc.immortal.a.a)) {
                if (country.getN().equals(str)) {
                    imageView.setVisibility(0);
                    imageView.setImageResource(country.getCountryFlagRes());
                    textView.setText(InitSecurityBridge.BLANK_STRING);
                }
            }
        }
    }

    public CharSequence[] getEntries() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-564137430") ? (CharSequence[]) iSurgeon.surgeon$dispatch("-564137430", new Object[]{this}) : this.e;
    }

    public int getEntryIndex() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1985297868") ? ((Integer) iSurgeon.surgeon$dispatch("1985297868", new Object[]{this})).intValue() : this.g;
    }

    public CharSequence[] getEntryValues() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "723004934") ? (CharSequence[]) iSurgeon.surgeon$dispatch("723004934", new Object[]{this}) : this.f;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        CharSequence charSequence;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "450198028")) {
            iSurgeon.surgeon$dispatch("450198028", new Object[]{this, view});
            return;
        }
        if (this.h == null) {
            return;
        }
        int i2 = this.k;
        if (i2 == 0) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-234677686")) {
                iSurgeon2.surgeon$dispatch("-234677686", new Object[]{this});
            } else {
                Fragment fragment = this.h;
                if (fragment != null && fragment.getActivity() != null && !this.h.getActivity().isFinishing()) {
                    FragmentManager supportFragmentManager = this.h.getActivity().getSupportFragmentManager();
                    b bVar = new b();
                    CharSequence[] charSequenceArr = this.f;
                    String string = (charSequenceArr == null || (i = this.g) >= charSequenceArr.length || (charSequence = charSequenceArr[i]) == null) ? InitSecurityBridge.BLANK_STRING : charSequence.toString();
                    Fragment fragment2 = this.h;
                    if (fragment2 != null && (fragment2.getActivity() instanceof eg0.b) && this.h.getActivity().isActivityTranslucentFullScreen()) {
                        bVar.f();
                    }
                    bVar.d(string);
                    bVar.k(getResources().getString(2131887373));
                    bVar.h(this.l);
                    bVar.c(this.m);
                    SelectCountryFragment selectCountryFragmentA = bVar.a();
                    selectCountryFragmentA.setTargetFragment(this.h, 0);
                    dh0.l.c(supportFragmentManager, this.i, selectCountryFragmentA, this.j, "shippingToFragment", "ShippingToFragment");
                }
            }
            String str = this.n;
            if (str != null) {
                ke.i.F(str, "ShippingShipTo", new HashMap());
                return;
            }
            return;
        }
        TextView textView = this.a;
        if (i2 != 2) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1052481793")) {
                iSurgeon3.surgeon$dispatch("-1052481793", new Object[]{this});
                return;
            }
            FragmentManager supportFragmentManager2 = this.h.getActivity().getSupportFragmentManager();
            SelectionFragment selectionFragment = new SelectionFragment();
            Bundle bundle = new Bundle();
            CharSequence[] entries = getEntries();
            String[] strArr = new String[entries.length];
            for (int i3 = 0; i3 < entries.length; i3++) {
                strArr[i3] = entries[i3].toString();
            }
            if (this.l) {
                bundle.putBoolean("isFakeActionBar", true);
            }
            bundle.putStringArray(MultiImagePreviewActivity.INTENT_KEY_SELECT_LIST, strArr);
            bundle.putInt("selectedIndex", this.g);
            bundle.putString("title", textView.getText().toString());
            bundle.putString("pageName", "RefineCategory");
            selectionFragment.setArguments(bundle);
            selectionFragment.setTargetFragment(this.h, 0);
            selectionFragment.E2(this);
            dh0.l.c(supportFragmentManager2, this.i, selectionFragment, this.j, "selectionFragment", "intoSelectionFragment");
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "699420016")) {
            iSurgeon4.surgeon$dispatch("699420016", new Object[]{this});
        } else {
            Fragment fragment3 = this.h;
            FragmentManager supportFragmentManager3 = (fragment3 == null || fragment3.getActivity() == null) ? null : this.h.getActivity().getSupportFragmentManager();
            if (supportFragmentManager3 != null) {
                SelectionShipFromFragment selectionShipFromFragment = new SelectionShipFromFragment();
                Bundle bundle2 = new Bundle();
                CharSequence[] entries2 = getEntries();
                CharSequence[] entryValues = getEntryValues();
                ArrayList arrayList = new ArrayList();
                if (entries2 != null && entryValues != null && entries2.length == entryValues.length) {
                    int length = entries2.length;
                    int i4 = 0;
                    while (i4 < length) {
                        Country country = new Country();
                        country.setN(entries2[i4].toString());
                        country.setC(entryValues[i4].toString());
                        arrayList.add(country);
                        i4++;
                        entries2 = entries2;
                    }
                }
                if (this.l) {
                    bundle2.putBoolean("isFakeActionBar", true);
                }
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                arrayList2.add(arrayList);
                bundle2.putParcelableArrayList(MultiImagePreviewActivity.INTENT_KEY_SELECT_LIST, arrayList2);
                bundle2.putInt("selectedIndex", this.g);
                bundle2.putString("title", textView.getText().toString());
                bundle2.putString("pageName", "RefineCategory");
                selectionShipFromFragment.setArguments(bundle2);
                selectionShipFromFragment.setTargetFragment(this.h, 0);
                selectionShipFromFragment.E2(this);
                dh0.l.c(supportFragmentManager3, this.i, selectionShipFromFragment, this.j, "selectionFragment", "intoSelectionFragment");
            }
        }
        String str2 = this.n;
        if (str2 != null) {
            ke.i.F(str2, "ShippingShipFrom", new HashMap());
        }
    }

    @Override // com.aliexpress.component.countrypicker.SelectionFragment.b
    public void onSelectionSelected(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270607492")) {
            iSurgeon.surgeon$dispatch("-270607492", new Object[]{this, Integer.valueOf(i)});
        } else {
            setEntryIndex(i);
        }
    }

    public void setContainerId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907657730")) {
            iSurgeon.surgeon$dispatch("1907657730", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.j = i;
        }
    }

    public ListSelectView setContent(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1948018708")) {
            return (ListSelectView) iSurgeon.surgeon$dispatch("1948018708", new Object[]{this, str});
        }
        setContentUI(str);
        return this;
    }

    public void setEntries(CharSequence[] charSequenceArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233335988")) {
            iSurgeon.surgeon$dispatch("-1233335988", new Object[]{this, charSequenceArr});
        } else {
            this.e = charSequenceArr;
        }
    }

    public void setEntryIndex(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "474568790")) {
            iSurgeon.surgeon$dispatch("474568790", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        this.g = i;
        try {
            setContentUI(this.e[i].toString());
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d(InitSecurityBridge.BLANK_STRING, e, new Object[0]);
        }
    }

    public void setEntryValues(CharSequence[] charSequenceArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-911528208")) {
            iSurgeon.surgeon$dispatch("-911528208", new Object[]{this, charSequenceArr});
        } else {
            this.f = charSequenceArr;
        }
    }

    public void setFakeActionBar(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "484126847")) {
            iSurgeon.surgeon$dispatch("484126847", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.l = z;
        }
    }

    public ListSelectView setHeader(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763482832")) {
            return (ListSelectView) iSurgeon.surgeon$dispatch("-1763482832", new Object[]{this, str});
        }
        this.a.setText(str);
        return this;
    }

    public void setHeaderTextColor(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565999663")) {
            iSurgeon.surgeon$dispatch("1565999663", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.a.setTextColor(i);
        }
    }

    public void setOnSelectionSelectedListener(a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31598243")) {
            iSurgeon.surgeon$dispatch("-31598243", new Object[]{this, aVar});
        }
    }

    public void setPage(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "837217064")) {
            iSurgeon.surgeon$dispatch("837217064", new Object[]{this, str});
        } else {
            this.n = str;
        }
    }

    public void setSaveCountryImmediately(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1129375244")) {
            iSurgeon.surgeon$dispatch("1129375244", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.m = z;
        }
    }

    public void setSubtitleText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423049198")) {
            iSurgeon.surgeon$dispatch("-1423049198", new Object[]{this, str});
            return;
        }
        TextView textView = this.b;
        if (textView != null) {
            if (!com.aliexpress.service.utils.x.f(str)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str);
            }
        }
    }

    public void setTagName(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975405950")) {
            iSurgeon.surgeon$dispatch("-1975405950", new Object[]{this, str});
        } else {
            this.i = str;
        }
    }

    public void setTargetFragment(Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142013988")) {
            iSurgeon.surgeon$dispatch("2142013988", new Object[]{this, fragment});
        } else {
            this.h = fragment;
        }
    }

    public void setEntries(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789977366")) {
            iSurgeon.surgeon$dispatch("789977366", new Object[]{this, Integer.valueOf(i)});
        } else {
            setEntries(getContext().getResources().getTextArray(i));
        }
    }

    public void setEntryValues(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1103746374")) {
            iSurgeon.surgeon$dispatch("-1103746374", new Object[]{this, Integer.valueOf(i)});
        } else {
            setEntryValues(getContext().getResources().getTextArray(i));
        }
    }

    public ListSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = false;
        this.m = true;
        LayoutInflater.from(context).inflate(2131559700, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.W1, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getTextArray(4);
        this.f = typedArrayObtainStyledAttributes.getTextArray(5);
        this.k = typedArrayObtainStyledAttributes.getInt(10, 0);
        TextView textView = (TextView) findViewById(2131366971);
        this.a = textView;
        this.b = (TextView) findViewById(2131366970);
        TextView textView2 = (TextView) findViewById(2131366969);
        this.c = textView2;
        this.d = (ImageView) findViewById(2131364070);
        textView.setText(typedArrayObtainStyledAttributes.getText(6));
        textView2.setText(typedArrayObtainStyledAttributes.getText(0));
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        int dimensionPixelSize = 15;
        int dimensionPixelSize2 = 15;
        int i = -1;
        int i2 = -1;
        int color = -12303292;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == 9) {
                i = typedArrayObtainStyledAttributes.getInt(index, i);
                TextView textView3 = this.a;
                textView3.setTypeface(textView3.getTypeface(), i);
            } else if (index == 8) {
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                this.a.setTextSize(0, dimensionPixelSize);
            } else {
                int i4 = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
                if (index == 7) {
                    int color2 = typedArrayObtainStyledAttributes.getColor(index, AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                    this.a.setTextColor(color2 != -1 ? color2 : i4);
                } else if (index == 3) {
                    i2 = typedArrayObtainStyledAttributes.getInt(index, i2);
                    TextView textView4 = this.c;
                    textView4.setTypeface(textView4.getTypeface(), i2);
                } else if (index == 2) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize2);
                    this.c.setTextSize(0, dimensionPixelSize2);
                    this.c.setTextColor(color != -1 ? color : -12303292);
                } else if (index == 1) {
                    color = typedArrayObtainStyledAttributes.getColor(index, -12303292);
                    this.c.setTextColor(color != -1 ? color : i4);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundResource(2131231446);
        setOnClickListener(this);
    }
}
