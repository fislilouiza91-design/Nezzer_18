package en1;

import ag0.i;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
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
public final class a extends k.b<CMDFloatData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final MaterialTextView e;
    public final MaterialButton f;
    public MessageVO<CMDMessageContent<?, ?>> g;
    public CMDFloatData h;

    /* JADX INFO: renamed from: en1.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0069a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public ViewOnClickListenerC0069a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1352713391")) {
                iSurgeon.surgeon$dispatch("1352713391", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            k kVarD = aVar.d();
            Object tag = view.getTag(2131365093);
            CMDFloatData cMDFloatData = aVar.h;
            if (cMDFloatData == null || kVarD == null || !(tag instanceof Action)) {
                return;
            }
            kVarD.m(aVar.g, cMDFloatData, (Action) tag);
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-657390450")) {
                iSurgeon.surgeon$dispatch("-657390450", new Object[]{this, view});
                return;
            }
            a aVar = a.this;
            k kVarD = aVar.d();
            CMDFloatData cMDFloatData = aVar.h;
            if (cMDFloatData == null || kVarD == null) {
                return;
            }
            kVarD.n(aVar.g, cMDFloatData);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, com.google.android.material.button.MaterialButton] */
    public a(ViewGroup viewGroup) {
        View viewA = i.a(viewGroup, 2131560130, viewGroup, false);
        super(viewA);
        this.e = (MaterialTextView) viewA.findViewById(2131362950);
        ?? r0 = (MaterialButton) viewA.findViewById(2131361915);
        this.f = r0;
        AppCompatImageButton appCompatImageButtonFindViewById = viewA.findViewById(2131362811);
        r0.setOnClickListener(new ViewOnClickListenerC0069a());
        appCompatImageButtonFindViewById.setOnClickListener(new b());
    }

    @Override // cn1.k.b
    public final void f(k.a aVar, @NonNull MessageVO messageVO, CMDFloatData cMDFloatData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "550645046")) {
            iSurgeon.surgeon$dispatch("550645046", new Object[]{this, aVar, messageVO, cMDFloatData});
            return;
        }
        this.g = messageVO;
        this.h = cMDFloatData;
        boolean zIsEmpty = TextUtils.isEmpty(cMDFloatData.content);
        AppCompatTextView appCompatTextView = this.e;
        if (zIsEmpty) {
            appCompatTextView.setText("");
        } else {
            appCompatTextView.setText(u1.b.a(cMDFloatData.content));
        }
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
