package en1;

import ag0.i;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import cn1.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import com.lazada.msg.ui.component.messageflow.cmd.content.CMDMessageContent;
import com.lazada.msg.ui.mtop.pojo.Action;
import com.lazada.msg.ui.mtop.pojo.CMDFloatData;
import com.taobao.message.uicommon.model.MessageVO;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends k.b<CMDFloatData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MaterialTextView e;
    public final MaterialButton f;
    public MessageVO<CMDMessageContent<?, ?>> g;
    public CMDFloatData h;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1309899509")) {
                iSurgeon.surgeon$dispatch("1309899509", new Object[]{this, view});
                return;
            }
            c cVar = c.this;
            k kVarD = cVar.d();
            Object tag = view.getTag(2131365093);
            CMDFloatData cMDFloatData = cVar.h;
            if (cMDFloatData == null || kVarD == null || !(tag instanceof Action)) {
                return;
            }
            kVarD.m(cVar.g, cMDFloatData, (Action) tag);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    public c(ViewGroup viewGroup) {
        View viewA = i.a(viewGroup, 2131560132, viewGroup, false);
        super(viewA);
        this.e = (MaterialTextView) viewA.findViewById(2131362950);
        ?? r3 = (MaterialButton) viewA.findViewById(2131361915);
        this.f = r3;
        r3.setOnClickListener(new a());
    }

    @Override // cn1.k.b
    public final void f(k.a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328767312")) {
            iSurgeon.surgeon$dispatch("-1328767312", new Object[]{this, aVar, messageVO, cMDFloatData});
            return;
        }
        this.g = messageVO;
        this.h = cMDFloatData;
        this.e.setText(cMDFloatData.content);
        Action action = cMDFloatData.getAction(0);
        AppCompatButton appCompatButton = this.f;
        if (action == null) {
            appCompatButton.setVisibility(8);
            return;
        }
        appCompatButton.setVisibility(0);
        appCompatButton.setText(action.actionName);
        appCompatButton.setTag(2131365093, action);
    }
}
