package un1;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.express.ExpressionContent;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.utils.ExpressionManagerUtil;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import com.taobao.phenix.request.SchemeInfo;
import gn1.e;
import gn1.h;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<ExpressionContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b b;
    public String c;

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1847762566") ? (ExpressionContent) iSurgeon.surgeon$dispatch("-1847762566", new Object[]{this, map, map2}) : new ExpressionContent((String) map.get("txt"), (String) map.get("imgUrl"));
    }

    public final int getType(MessageVO<ExpressionContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1480933359") ? ((Integer) iSurgeon.surgeon$dispatch("1480933359", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.b.h(messageVO, i);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555732390")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-555732390", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(4));
    }

    public final void onBindViewHolder(h hVar, MessageVO<ExpressionContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "713750417")) {
            iSurgeon.surgeon$dispatch("713750417", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            this.b.a(hVar, messageVO, i);
            this.b.j(hVar, this.a, i);
            if (messageVO.content == null) {
                return;
            }
            try {
                RelativeLayout relativeLayout = (RelativeLayout) hVar.h;
                MessageUrlImageView messageUrlImageView = (MessageUrlImageView) relativeLayout.findViewById(2131363327);
                MessageUrlImageView messageUrlImageView2 = (MessageUrlImageView) relativeLayout.findViewById(2131363325);
                messageUrlImageView.setVisibility(8);
                messageUrlImageView2.setVisibility(0);
                TextView textView = (TextView) relativeLayout.findViewById(2131363329);
                textView.setVisibility(8);
                textView.setText("");
                CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getHost().getViewContext());
                circularProgressDrawable.setColorSchemeColors(new int[]{-12303292});
                circularProgressDrawable.setStrokeWidth(DisplayUtil.dip2px(3.0f));
                circularProgressDrawable.setCenterRadius(DisplayUtil.dip2px(20.0f));
                circularProgressDrawable.start();
                if (!TextUtils.isEmpty(((ExpressionContent) messageVO.content).imgUrl)) {
                    messageUrlImageView2.setPlaceHoldForeground(circularProgressDrawable);
                    messageUrlImageView2.setImageUrl(((ExpressionContent) messageVO.content).imgUrl);
                    return;
                }
                if (TextUtils.isEmpty(((ExpressionContent) messageVO.content).content)) {
                    return;
                }
                ExpressionInfo expressionInfoForSticker = ExpressionManagerUtil.getExpressionInfoForSticker(((ExpressionContent) messageVO.content).content);
                int localDrawableId = expressionInfoForSticker.getLocalDrawableId();
                if (localDrawableId > 0) {
                    textView.setVisibility(8);
                    messageUrlImageView2.setImageUrl(SchemeInfo.wrapRes(localDrawableId));
                    return;
                }
                String imgUrl = expressionInfoForSticker.getImgUrl();
                if (!TextUtils.isEmpty(imgUrl)) {
                    messageUrlImageView2.setPlaceHoldForeground(circularProgressDrawable);
                    messageUrlImageView2.setImageUrl(imgUrl);
                } else {
                    messageUrlImageView.setVisibility(8);
                    messageUrlImageView2.setVisibility(8);
                    textView.setVisibility(0);
                    textView.setText(((ExpressionContent) messageVO.content).content);
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722697853")) {
            iSurgeon.surgeon$dispatch("1722697853", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558914, 2131558915, this.c);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1552065437") ? (h) iSurgeon.surgeon$dispatch("1552065437", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.b.c(viewGroup, i, this);
    }
}
