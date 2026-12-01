package en1;

import ag0.i;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import cn1.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.mtop.pojo.CMDFloatData;
import com.lazada.msg.ui.mtop.pojo.Placeholder;
import com.lazada.msg.ui.util.l0;
import com.lazada.msg.ui.util.p0;
import com.lazada.msg.ui.view.text.ActionTextView;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends k.b<CMDFloatData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final ActionTextView e;
    public MessageVO<CMDMessageContent<?, ?>> f;
    public CMDFloatData g;
    public Drawable h;
    public final int i;
    public final int j;

    public class a implements ActionTextView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.lazada.msg.ui.view.text.ActionTextView.a
        public final void a(@NonNull ActionTextView actionTextView, @NonNull Placeholder placeholder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1476690345")) {
                iSurgeon.surgeon$dispatch("-1476690345", new Object[]{this, actionTextView, placeholder});
                return;
            }
            d dVar = d.this;
            k kVarD = dVar.d();
            CMDFloatData cMDFloatData = dVar.g;
            if (cMDFloatData == null || kVarD == null) {
                return;
            }
            kVarD.m(dVar.f, cMDFloatData, placeholder);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1914542774")) {
                iSurgeon.surgeon$dispatch("-1914542774", new Object[]{this, view});
                return;
            }
            d dVar = d.this;
            k kVarD = dVar.d();
            CMDFloatData cMDFloatData = dVar.g;
            if (cMDFloatData == null || kVarD == null) {
                return;
            }
            kVarD.n(dVar.f, cMDFloatData);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.widget.TextView, com.lazada.msg.ui.view.text.ActionTextView] */
    public d(ViewGroup viewGroup) {
        View viewA = i.a(viewGroup, 2131560133, viewGroup, false);
        super(viewA);
        Context context = viewGroup.getContext();
        this.i = p0.a(8, context);
        this.j = p0.a(-1, context);
        ?? r3 = (ActionTextView) viewA.findViewById(2131362950);
        this.e = r3;
        AppCompatImageButton appCompatImageButtonFindViewById = viewA.findViewById(2131362811);
        r3.setMovementMethod(LinkMovementMethod.getInstance());
        r3.setOnActionClickListener(new a());
        appCompatImageButtonFindViewById.setOnClickListener(new b());
    }

    @Override // cn1.k.b
    public final void f(k.a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1744725510")) {
            iSurgeon.surgeon$dispatch("-1744725510", new Object[]{this, aVar, messageVO, cMDFloatData});
            return;
        }
        this.f = messageVO;
        this.g = cMDFloatData;
        boolean zIsEmpty = TextUtils.isEmpty(cMDFloatData.content);
        AppCompatTextView appCompatTextView = this.e;
        if (zIsEmpty) {
            appCompatTextView.setText("");
            return;
        }
        CharSequence richContent = cMDFloatData.getRichContent();
        if (TextUtils.isEmpty(richContent)) {
            appCompatTextView.setText(richContent);
            return;
        }
        Context context = this.a.getContext();
        if (this.h == null) {
            Drawable drawable = AppCompatResources.getDrawable(context, 2131233136);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                drawable.setTint(-1);
            }
            this.h = drawable;
        }
        Drawable drawable2 = this.h;
        if (drawable2 == null) {
            appCompatTextView.setText(richContent);
            return;
        }
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.i.f(locale, "<this>");
        p1.a.c(drawable2, TextUtils.getLayoutDirectionFromLocale(locale));
        appCompatTextView.setText(l0.a(richContent, this.h, this.i, this.j));
    }
}
