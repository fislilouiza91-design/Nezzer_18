package nn1;

import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserGetIMColor;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserGetIMOrangeConfig;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserImGetContentHeight;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserImParentSubdata;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserJsonArrayOf;
import com.lazada.msg.ui.component.messageflow.message.ahe.dataparser.AHEDataParserJsonObjectOf;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.node.AHEAEIMRichTextCardViewWidgetNode;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.node.IMAHEAEImageViewWidgetNode;
import com.lazada.msg.ui.component.messageflow.message.ahe.widget.node.IMAHEImageWidgetNode;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    @JvmStatic
    public static final void a(@NotNull x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370530035")) {
            iSurgeon.surgeon$dispatch("-370530035", new Object[]{x0Var});
            return;
        }
        a aVar = a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1773426420")) {
            iSurgeon2.surgeon$dispatch("1773426420", new Object[]{aVar, x0Var});
        } else {
            x0Var.m(AHEDataParserJsonObjectOf.AHE_PARSER_JSONOBJECTOF, new AHEDataParserJsonObjectOf());
            x0Var.m(AHEDataParserJsonArrayOf.AHE_PARSER_JSONARRAYOF, new AHEDataParserJsonArrayOf());
            x0Var.m(AHEDataParserImParentSubdata.AHE_PARSER_IMPARENTSUBDATA, new AHEDataParserImParentSubdata());
            x0Var.m(AHEDataParserGetIMColor.AHE_PARSER_GETIMCOLOR, new AHEDataParserGetIMColor());
            x0Var.m(AHEDataParserGetIMOrangeConfig.AHE_PARSER_GETIMORANGECONFIG, new AHEDataParserGetIMOrangeConfig());
            x0Var.m(AHEDataParserImGetContentHeight.AHE_PARSER_IMGETCONTENTHEIGHT, new AHEDataParserImGetContentHeight());
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1719986255")) {
            iSurgeon3.surgeon$dispatch("1719986255", new Object[]{aVar, x0Var});
            return;
        }
        x0Var.q(7700670404894374791L, new IMAHEImageWidgetNode.Builder());
        x0Var.q(6256647637976761615L, new IMAHEAEImageViewWidgetNode.Builder());
        x0Var.q(AHEAEIMRichTextCardViewWidgetNode.AHE_WIDGET_AEIMRICHTEXTCARDVIEW, new AHEAEIMRichTextCardViewWidgetNode.Builder());
    }
}
