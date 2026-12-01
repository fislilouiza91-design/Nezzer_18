package com.alibaba.aliexpress.android.search.core.dsa;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.widgets.w1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import cq0.a;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wa0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/dsa/DSAPopupActivityV2;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDSAPopupActivityV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DSAPopupActivityV2.kt\ncom/alibaba/aliexpress/android/search/core/dsa/DSAPopupActivityV2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,237:1\n215#2,2:238\n*S KotlinDebug\n*F\n+ 1 DSAPopupActivityV2.kt\ncom/alibaba/aliexpress/android/search/core/dsa/DSAPopupActivityV2\n*L\n118#1:238,2\n*E\n"})
public final class DSAPopupActivityV2 extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f6956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f6957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f6959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LinearLayout f6960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f6961f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public String f6962g;

    public static void n(DSAPopupActivityV2 dSAPopupActivityV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770164904")) {
            iSurgeon.surgeon$dispatch("770164904", new Object[]{dSAPopupActivityV2, view});
        } else {
            dSAPopupActivityV2.p();
        }
    }

    public static void o(DSAPopupActivityV2 dSAPopupActivityV2, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708696519")) {
            iSurgeon.surgeon$dispatch("1708696519", new Object[]{dSAPopupActivityV2, view});
        } else {
            dSAPopupActivityV2.p();
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1414582639")) {
            iSurgeon.surgeon$dispatch("-1414582639", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558445);
        View viewFindViewById = findViewById(2131362923);
        i.e(viewFindViewById, "findViewById(R.id.container_view)");
        this.f6956a = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(2131368062);
        i.e(viewFindViewById2, "findViewById(R.id.tv_title)");
        this.f6957b = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(2131363629);
        i.e(viewFindViewById3, "findViewById(R.id.fr_close)");
        this.f6958c = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367205);
        i.e(viewFindViewById4, "findViewById(R.id.tv_confirm)");
        this.f6959d = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131364635);
        i.e(viewFindViewById5, "findViewById(R.id.ll_container)");
        this.f6960e = (LinearLayout) viewFindViewById5;
        int iA = c.a();
        ViewGroup viewGroup = this.f6956a;
        if (viewGroup == null) {
            i.o("mContainer");
            throw null;
        }
        viewGroup.getLayoutParams().height = (int) (((double) iA) * 0.6d);
        TextView textView = this.f6959d;
        if (textView == null) {
            i.o("mTvConfirm");
            throw null;
        }
        textView.setOnClickListener(new a(this, 2));
        TextView textView2 = this.f6958c;
        if (textView2 == null) {
            i.o("mTvClose");
            throw null;
        }
        textView2.setOnClickListener(new w1(this, 4));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "83645743")) {
            iSurgeon2.surgeon$dispatch("83645743", new Object[]{this});
        } else {
            overridePendingTransition(2130772097, 2130772098);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1639947709")) {
            iSurgeon3.surgeon$dispatch("1639947709", new Object[]{this});
            return;
        }
        try {
            String stringExtra = getIntent().getStringExtra("dsaData");
            if (stringExtra == null) {
                p();
                return;
            }
            JSONObject object = JSON.parseObject(stringExtra);
            if (object != null) {
                q(object);
            } else {
                p();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            p();
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1010715040")) {
            iSurgeon.surgeon$dispatch("1010715040", new Object[]{this});
        } else {
            finish();
        }
    }

    public final void q(JSONObject jSONObject) {
        int i10;
        int i11;
        String str;
        int i12;
        int i13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1173766333")) {
            iSurgeon.surgeon$dispatch("-1173766333", new Object[]{this, jSONObject});
            return;
        }
        String str2 = "title";
        String string = jSONObject.getString("title");
        this.f6962g = jSONObject.getString("tagName");
        TextView textView = this.f6957b;
        if (textView == null) {
            i.o("mTvMainTitle");
            throw null;
        }
        textView.setText(string);
        String string2 = jSONObject.getString("confirm");
        TextView textView2 = this.f6959d;
        if (textView2 == null) {
            i.o("mTvConfirm");
            throw null;
        }
        textView2.setText(string2);
        JSONObject jSONObject2 = jSONObject.getJSONObject("trackParams");
        HashMap<String, String> map = this.f6961f;
        if (jSONObject2 != null) {
            for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                String key = entry.getKey();
                i.e(key, "it.key");
                map.put(key, entry.getValue().toString());
            }
        }
        if (map.get("pageName") != null && t.m(this.f6962g, "Product_Ad_tag", false)) {
            ke.i.F(map.get("pageName"), "Product_Ad_tag_click_Event", map);
        }
        JSONArray jSONArray = jSONObject.getJSONArray("qas");
        if (jSONArray == null) {
            return;
        }
        int size = jSONArray.size();
        int i14 = 0;
        while (i14 < size) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i14);
            String string3 = jSONObject3.getString(str2);
            String string4 = jSONObject3.getString("subTitle");
            JSONArray jSONArray2 = jSONObject3.getJSONArray("entries");
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(i13);
            int i15 = -1;
            int i16 = -2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setLayoutParams(layoutParams);
            layoutParams.topMargin = com.aliexpress.service.utils.a.a(this, 24.0f);
            TextView textView3 = new TextView(this);
            textView3.setTextSize(14.0f);
            textView3.setTextColor(Color.parseColor("#191919"));
            textView3.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            textView3.getPaint().setTypeface(Typeface.DEFAULT_BOLD);
            textView3.setText(string3);
            TextView textView4 = new TextView(this);
            textView4.setTextSize(14.0f);
            textView4.setTextColor(Color.parseColor("#757575"));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            textView4.setLayoutParams(layoutParams2);
            char c10 = 0;
            layoutParams2.topMargin = com.aliexpress.service.utils.a.a(this, 4.0f);
            textView4.setText(string4);
            linearLayout.addView(textView3);
            linearLayout.addView(textView4);
            if (jSONArray2 != null) {
                int size2 = jSONArray2.size();
                int i17 = 0;
                while (i17 < size2) {
                    String string5 = jSONArray2.getString(i17);
                    if (TextUtils.isEmpty(string5)) {
                        i10 = size2;
                        i11 = i17;
                        str = str2;
                        i12 = size;
                    } else {
                        i.e(string5, "content");
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1476945906")) {
                            Object[] objArr = new Object[3];
                            objArr[c10] = this;
                            objArr[1] = string5;
                            objArr[2] = linearLayout;
                            iSurgeon2.surgeon$dispatch("-1476945906", objArr);
                            i10 = size2;
                            i11 = i17;
                            str = str2;
                            i12 = size;
                        } else {
                            RelativeLayout relativeLayout = new RelativeLayout(this);
                            relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(i15, i16));
                            TextView textView5 = new TextView(this);
                            textView5.setTextSize(30.0f);
                            textView5.setTextColor(Color.parseColor("#191919"));
                            textView5.setLayoutParams(new RelativeLayout.LayoutParams(i16, i16));
                            textView5.getPaint().setTypeface(Typeface.DEFAULT_BOLD);
                            textView5.setText("·");
                            textView5.setId(2131363946);
                            TextView textView6 = new TextView(this);
                            textView6.setTextSize(14.0f);
                            textView6.setTextColor(Color.parseColor("#757575"));
                            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i16, i16);
                            layoutParams3.setMarginStart(com.aliexpress.service.utils.a.a(this, 8.0f));
                            layoutParams3.addRule(15);
                            layoutParams3.addRule(17, 2131363946);
                            textView6.setLayoutParams(layoutParams3);
                            if (w.u(string5, "<", false)) {
                                SpannableString spannableString = new SpannableString(Html.fromHtml(string5));
                                URLSpan[] uRLSpanArr = (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class);
                                z8.a aVar = new z8.a(this);
                                i.e(uRLSpanArr, "spans");
                                int length = uRLSpanArr.length;
                                int i18 = 0;
                                while (i18 < length) {
                                    int i19 = i18;
                                    URLSpan uRLSpan = uRLSpanArr[i19];
                                    int i20 = size2;
                                    int spanStart = spannableString.getSpanStart(uRLSpan);
                                    int i21 = i17;
                                    int spanEnd = spannableString.getSpanEnd(uRLSpan);
                                    spannableString.removeSpan(uRLSpan);
                                    spannableString.setSpan(new xa.i(uRLSpan.getURL(), Color.parseColor("#3170EE"), aVar), spanStart, spanEnd, 18);
                                    i18 = i19 + 1;
                                    size2 = i20;
                                    i17 = i21;
                                    str2 = str2;
                                    size = size;
                                }
                                i10 = size2;
                                i11 = i17;
                                str = str2;
                                i12 = size;
                                textView6.setText(w.X(spannableString));
                            } else {
                                i10 = size2;
                                i11 = i17;
                                str = str2;
                                i12 = size;
                                textView6.setText(string5);
                            }
                            textView6.setMovementMethod(LinkMovementMethod.getInstance());
                            relativeLayout.addView(textView5);
                            relativeLayout.addView(textView6);
                            linearLayout.addView(relativeLayout);
                        }
                    }
                    i17 = i11 + 1;
                    jSONArray = jSONArray;
                    size2 = i10;
                    str2 = str;
                    size = i12;
                    i15 = -1;
                    i16 = -2;
                    c10 = 0;
                }
            }
            JSONArray jSONArray3 = jSONArray;
            String str3 = str2;
            int i22 = size;
            LinearLayout linearLayout2 = this.f6960e;
            if (linearLayout2 == null) {
                i.o("mllContainer");
                throw null;
            }
            linearLayout2.addView(linearLayout);
            i14++;
            jSONArray = jSONArray3;
            str2 = str3;
            size = i22;
            i13 = 1;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
