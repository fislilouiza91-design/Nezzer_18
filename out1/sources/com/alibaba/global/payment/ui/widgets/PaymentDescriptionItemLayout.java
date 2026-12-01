package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.payment.ui.pojo.DescriptionItem;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentDescriptionItemLayout extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f12108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f12109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f12110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f12111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DescriptionItem f12112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HtmlImageTextContainer f12114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f12115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f12116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f12117j;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-787777392")) {
                iSurgeon.surgeon$dispatch("-787777392", new Object[]{this, view});
                return;
            }
            PaymentDescriptionItemLayout paymentDescriptionItemLayout = PaymentDescriptionItemLayout.this;
            paymentDescriptionItemLayout.f12108a = true ^ paymentDescriptionItemLayout.f12108a;
            paymentDescriptionItemLayout.b();
            paymentDescriptionItemLayout.a();
        }
    }

    public PaymentDescriptionItemLayout(@NonNull Context context) {
        this(context, null);
    }

    public final void a() {
        View view = this.f12116i;
        View view2 = this.f12115h;
        HtmlImageTextContainer htmlImageTextContainer = this.f12114g;
        boolean zIsEmpty = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473233554")) {
            iSurgeon.surgeon$dispatch("-473233554", new Object[]{this});
            return;
        }
        if (this.f12108a) {
            zIsEmpty = TextUtils.isEmpty(this.f12112e.content);
            htmlImageTextContainer.setHtml(this.f12112e.content);
        } else {
            htmlImageTextContainer.setHtml(null);
        }
        if (zIsEmpty) {
            view2.setVisibility(8);
            view.setVisibility(8);
        } else {
            view2.setVisibility(0);
            view.setVisibility(0);
        }
    }

    public final void b() {
        TextView textView = this.f12110c;
        ImageView imageView = this.f12111d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "126940591")) {
            iSurgeon.surgeon$dispatch("126940591", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(this.f12112e.title)) {
            this.f12112e.title = CodeInputView.EMPTY_TEXT;
        }
        SpannableString spannableString = new SpannableString(this.f12112e.title);
        if (this.f12108a) {
            imageView.setImageResource(2131233607);
            textView.setText(this.f12112e.title);
            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 0);
        } else {
            imageView.setImageResource(2131233606);
            spannableString.setSpan(new StyleSpan(0), 0, spannableString.length(), 0);
        }
        textView.setText(spannableString);
    }

    public void setData(DescriptionItem descriptionItem, boolean z10) {
        ImageView imageView = this.f12111d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405863810")) {
            iSurgeon.surgeon$dispatch("-1405863810", new Object[]{this, descriptionItem, Boolean.valueOf(z10)});
            return;
        }
        this.f12112e = descriptionItem;
        this.f12113f = z10;
        if (z10) {
            this.f12108a = false;
        } else {
            this.f12108a = true;
        }
        if (descriptionItem == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.f12113f) {
            imageView.setVisibility(0);
            imageView.setOnClickListener(this.f12117j);
        } else {
            imageView.setVisibility(8);
        }
        this.f12109b.setVisibility(TextUtils.isEmpty(this.f12112e.title) ? 8 : 0);
        b();
        a();
    }

    public PaymentDescriptionItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PaymentDescriptionItemLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12117j = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1877980823")) {
            iSurgeon.surgeon$dispatch("1877980823", new Object[]{this});
        } else {
            LayoutInflater.from(getContext()).inflate(2131560411, (ViewGroup) this, true);
            this.f12109b = (LinearLayout) findViewById(2131364888);
            this.f12110c = (TextView) findViewById(2131368062);
            this.f12111d = (ImageView) findViewById(2131364098);
            this.f12114g = (HtmlImageTextContainer) findViewById(2131366811);
            this.f12115h = findViewById(2131368259);
            this.f12116i = findViewById(2131368220);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1428019342")) {
            iSurgeon2.surgeon$dispatch("-1428019342", new Object[]{this});
        }
    }
}
