package com.aliexpress.module.view.im.redpackage;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.h0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.t;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class ImRedPackageEntryView extends LinearLayout implements com.aliexpress.module.view.im.redpackage.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RedPackageEntity.RedPackageBody f38926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f38927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Dialog f38928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38930e;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-371488561")) {
                iSurgeon.surgeon$dispatch("-371488561", new Object[]{this, view});
                return;
            }
            ImRedPackageEntryView imRedPackageEntryView = ImRedPackageEntryView.this;
            m41.a.d(imRedPackageEntryView.f38929d);
            imRedPackageEntryView.setVisibility(8);
            ImRedPackageEntryView.access$100(imRedPackageEntryView);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1913374894")) {
                iSurgeon.surgeon$dispatch("1913374894", new Object[]{this, view});
                return;
            }
            ImRedPackageEntryView imRedPackageEntryView = ImRedPackageEntryView.this;
            m41.a.e(imRedPackageEntryView.f38929d);
            imRedPackageEntryView.setVisibility(8);
        }
    }

    public interface c {
    }

    public ImRedPackageEntryView(@NonNull Context context) {
        this(context, null);
    }

    public static void access$100(ImRedPackageEntryView imRedPackageEntryView) {
        imRedPackageEntryView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-8921135")) {
            iSurgeon.surgeon$dispatch("-8921135", new Object[]{imRedPackageEntryView});
            return;
        }
        if (imRedPackageEntryView.f38928c == null) {
            imRedPackageEntryView.f38928c = new Dialog(imRedPackageEntryView.getContext());
            View viewInflate = LayoutInflater.from(imRedPackageEntryView.getContext()).inflate(2131559953, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(2131364476);
            ImageView imageView = (ImageView) viewInflate.findViewById(2131365757);
            TextView textView2 = (TextView) viewInflate.findViewById(2131362550);
            textView.setText(imRedPackageEntryView.f38926a.redpackage.keyName);
            imageView.setOnClickListener(new k41.a(imRedPackageEntryView));
            textView2.setOnClickListener(new com.aliexpress.module.view.im.redpackage.a(imRedPackageEntryView));
            imRedPackageEntryView.f38928c.setContentView(viewInflate);
            h0.c(0, imRedPackageEntryView.f38928c.getWindow());
            imRedPackageEntryView.f38928c.getWindow().setLayout(-1, -1);
            imRedPackageEntryView.f38928c.setOnDismissListener(new k41.b(imRedPackageEntryView));
        }
        imRedPackageEntryView.f38928c.show();
        m41.a.z(imRedPackageEntryView.f38929d);
    }

    @Override // com.aliexpress.module.view.im.redpackage.b.a
    public void bindData(RedPackageEntity.RedPackageBody redPackageBody) {
        c cVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434528117")) {
            iSurgeon.surgeon$dispatch("434528117", new Object[]{this, redPackageBody});
            return;
        }
        if (redPackageBody == null) {
            setVisibility(8);
            return;
        }
        RedPackageEntity.ShopBody shopBody = redPackageBody.shopTag;
        if (shopBody != null && (cVar = this.f38927b) != null) {
            ((t) cVar).a(shopBody);
        }
        RedPackageEntity.PackageBody packageBody = redPackageBody.redpackage;
        if (packageBody == null || TextUtils.isEmpty(packageBody.keyName)) {
            setVisibility(8);
            return;
        }
        this.f38926a = redPackageBody;
        setVisibility(0);
        m41.a.A(this.f38929d);
    }

    public void destory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859049397")) {
            iSurgeon.surgeon$dispatch("-859049397", new Object[]{this});
            return;
        }
        Dialog dialog = this.f38928c;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f38928c.dismiss();
        }
    }

    public void init(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1547158479")) {
            iSurgeon.surgeon$dispatch("1547158479", new Object[]{this, str, str2});
            return;
        }
        this.f38929d = str;
        this.f38930e = str2;
        com.aliexpress.module.view.im.redpackage.b bVar = new com.aliexpress.module.view.im.redpackage.b();
        bVar.f38935a = this;
        bVar.b(str);
    }

    public void setOnRedPackageChange(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1583358119")) {
            iSurgeon.surgeon$dispatch("-1583358119", new Object[]{this, cVar});
        } else {
            this.f38927b = cVar;
        }
    }

    public ImRedPackageEntryView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ImRedPackageEntryView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        LayoutInflater.from(context).inflate(2131559954, this);
        MessageUrlImageView messageUrlImageView = (MessageUrlImageView) findViewById(2131365758);
        ImageView imageView = (ImageView) findViewById(2131365757);
        messageUrlImageView.setOnClickListener(new a());
        imageView.setOnClickListener(new b());
        setVisibility(8);
    }
}
