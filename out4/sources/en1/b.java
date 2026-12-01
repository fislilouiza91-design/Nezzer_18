package en1;

import ag0.i;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import cn1.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.button.MaterialButton;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.mtop.pojo.Action;
import com.lazada.msg.ui.mtop.pojo.CMDFloatData;
import com.taobao.message.opensdk.widget.countdown.CountDownView;
import com.taobao.message.uicommon.model.MessageVO;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends k.b<CMDFloatData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final CountDownView e;
    public final MaterialButton f;
    public final MaterialButton g;
    public MessageVO<CMDMessageContent<?, ?>> h;
    public CMDFloatData i;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "939847091")) {
                iSurgeon.surgeon$dispatch("939847091", new Object[]{this, view});
                return;
            }
            b bVar = b.this;
            k kVarD = bVar.d();
            Object tag = view.getTag(2131365093);
            CMDFloatData cMDFloatData = bVar.i;
            if (cMDFloatData == null || kVarD == null || !(tag instanceof Action)) {
                return;
            }
            kVarD.m(bVar.h, cMDFloatData, (Action) tag);
        }
    }

    /* JADX INFO: renamed from: en1.b$b, reason: collision with other inner class name */
    public class ViewOnClickListenerC0070b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC0070b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1070256750")) {
                iSurgeon.surgeon$dispatch("-1070256750", new Object[]{this, view});
                return;
            }
            b bVar = b.this;
            k kVarD = bVar.d();
            Object tag = view.getTag(2131365093);
            CMDFloatData cMDFloatData = bVar.i;
            if (cMDFloatData == null || kVarD == null || !(tag instanceof Action)) {
                return;
            }
            kVarD.m(bVar.h, cMDFloatData, (Action) tag);
        }
    }

    public static class c extends CountDownView.TimeConverter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public String a;
        public String b;
        public String c;

        public final CharSequence converter(long j, boolean z, boolean z2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1123704736")) {
                return (CharSequence) iSurgeon.surgeon$dispatch("-1123704736", new Object[]{this, Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)});
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            spannableStringBuilder.append(String.valueOf(j / 1000), new StyleSpan(1), 33);
            spannableStringBuilder.append((CharSequence) "s");
            spannableStringBuilder.append((CharSequence) this.c);
            return spannableStringBuilder;
        }

        public final void setTimeFormat(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1889623826")) {
                iSurgeon.surgeon$dispatch("-1889623826", new Object[]{this, str});
                return;
            }
            if (Objects.equals(this.a, str)) {
                return;
            }
            this.a = str;
            if (TextUtils.isEmpty(str)) {
                this.b = "";
                this.c = "";
                return;
            }
            Matcher matcher = Pattern.compile("\\$\\{([^}]*)\\}").matcher(str);
            if (matcher.find()) {
                this.b = str.substring(0, matcher.start());
                this.c = str.substring(matcher.end());
            } else {
                this.b = str;
                this.c = "";
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    public b(ViewGroup viewGroup) {
        View viewA = i.a(viewGroup, 2131560131, viewGroup, false);
        super(viewA);
        CountDownView countDownViewFindViewById = viewA.findViewById(2131362950);
        this.e = countDownViewFindViewById;
        ?? r1 = (MaterialButton) viewA.findViewById(2131365480);
        this.f = r1;
        ?? r5 = (MaterialButton) viewA.findViewById(2131365194);
        this.g = r5;
        c cVar = new c();
        cVar.b = "";
        cVar.c = "";
        countDownViewFindViewById.setConverter(cVar);
        r1.setOnClickListener(new a());
        r5.setOnClickListener(new ViewOnClickListenerC0070b());
    }

    @Override // cn1.k.b
    public final void f(k.a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1314180786")) {
            iSurgeon.surgeon$dispatch("1314180786", new Object[]{this, aVar, messageVO, cMDFloatData});
            return;
        }
        this.h = messageVO;
        this.i = cMDFloatData;
        CountDownView countDownView = this.e;
        countDownView.getConverter().setTimeFormat(cMDFloatData.content);
        countDownView.setEndTime(cMDFloatData.getEndTime());
        countDownView.start();
        Action action = cMDFloatData.getAction(0);
        AppCompatButton appCompatButton = this.f;
        if (action == null) {
            appCompatButton.setVisibility(8);
        } else {
            appCompatButton.setVisibility(0);
            appCompatButton.setText(action.actionName);
            appCompatButton.setTag(2131365093, action);
        }
        Action action2 = cMDFloatData.getAction(1);
        AppCompatButton appCompatButton2 = this.g;
        if (action2 == null) {
            appCompatButton2.setVisibility(8);
            return;
        }
        appCompatButton2.setVisibility(0);
        appCompatButton2.setText(action2.actionName);
        appCompatButton2.setTag(2131365093, action2);
    }

    @Override // cn1.k.b
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1288683520")) {
            iSurgeon.surgeon$dispatch("-1288683520", new Object[]{this});
        } else {
            super.g();
            this.e.stop();
        }
    }
}
