package co1;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.rich.RichContent;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import dp1.m;
import gn1.e;
import gn1.g;
import gn1.h;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<RichContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b b;
    public boolean c;
    public SparseIntArray d;
    public SparseIntArray e;
    public String f;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "92714129")) {
            iSurgeon.surgeon$dispatch("92714129", new Object[]{this, Boolean.TRUE});
        } else {
            this.c = true;
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1430718172") ? (RichContent) iSurgeon.surgeon$dispatch("1430718172", new Object[]{this, map, map2}) : new RichContent(map);
    }

    public final int getType(MessageVO<RichContent> messageVO, int i) {
        int i2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2013759997")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2013759997", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue();
        }
        Object obj = messageVO.content;
        if (obj == null) {
            return -1;
        }
        if (((RichContent) obj).contentType == 1) {
            if (messageVO.direction == 0) {
                i2 = 1;
            }
        } else if (((RichContent) obj).contentType == 2) {
            i2 = messageVO.direction == 0 ? 3 : 4;
        } else {
            i2 = 0;
        }
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray.get(i2) > 0) {
            return sparseIntArray.get(i2);
        }
        int iH = this.b.h(messageVO, i);
        this.d.put(iH, i2);
        sparseIntArray.put(i2, iH);
        return iH;
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824203066")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-824203066", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(10004));
    }

    public final void onBindViewHolder(h hVar, MessageVO<RichContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326168667")) {
            iSurgeon.surgeon$dispatch("-326168667", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            this.b.a(hVar, messageVO, i);
            this.b.j(hVar, this.a, i);
            if (messageVO.direction != 0) {
                hVar.h.setBackgroundResource(2131231552);
            } else if (messageVO.status == 2) {
                hVar.h.setBackgroundResource(2131231549);
            } else {
                hVar.h.setBackgroundResource(2131231546);
            }
            try {
                Object obj = messageVO.content;
                if (((RichContent) obj).contentType == 2) {
                    ViewStub viewStub = (ViewStub) hVar.h.findViewById(2131368135);
                    if (viewStub != null) {
                        viewStub.inflate();
                    }
                    TextView textView = (TextView) hVar.h.findViewById(2131368062);
                    MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h.findViewById(2131364263);
                    TextView textView2 = (TextView) hVar.h.findViewById(2131367744);
                    TextView textView3 = (TextView) hVar.h.findViewById(2131367267);
                    TextView textView4 = (TextView) hVar.h.findViewById(2131367268);
                    textView.setText(((RichContent) messageVO.content).title);
                    messageUrlImageView.setImageUrl(((RichContent) messageVO.content).iconUrl);
                    messageUrlImageView.setPlaceHoldImageResId(2131231724);
                    textView2.setText(((RichContent) messageVO.content).price);
                    textView3.getPaint().setFlags(17);
                    textView4.setText(((RichContent) messageVO.content).discount);
                    textView3.setText(((RichContent) messageVO.content).oldPrice);
                } else if (((RichContent) obj).contentType == 1) {
                    ViewStub viewStub2 = (ViewStub) hVar.h.findViewById(2131368136);
                    if (viewStub2 != null) {
                        viewStub2.inflate();
                    }
                    TextView textView5 = (TextView) hVar.h.findViewById(2131365813);
                    MessageUrlImageView messageUrlImageView2 = (MessageUrlImageView) hVar.h.findViewById(2131364263);
                    TextView textView6 = (TextView) hVar.h.findViewById(2131367211);
                    TextView textView7 = (TextView) hVar.h.findViewById(2131367995);
                    LinearLayout linearLayout = (LinearLayout) hVar.h.findViewById(2131365814);
                    textView5.setText(((RichContent) messageVO.content).title);
                    messageUrlImageView2.setImageUrl(((RichContent) messageVO.content).iconUrl);
                    messageUrlImageView2.setPlaceHoldImageResId(2131231724);
                    if (this.c || km1.a.b().h()) {
                        linearLayout.setVisibility(0);
                        textView7.setText(((RichContent) messageVO.content).status);
                        String str = ((RichContent) messageVO.content).content;
                        if (!TextUtils.isEmpty(str)) {
                            textView6.setText(str);
                        }
                    } else {
                        linearLayout.setVisibility(8);
                        if (TextUtils.isEmpty(((RichContent) messageVO.content).productName)) {
                            textView6.setText(((RichContent) messageVO.content).content);
                        } else {
                            textView6.setText(((RichContent) messageVO.content).productName);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            g gVarA = ((dp1.h) m.a().b(dp1.h.class)).a();
            if (gVarA != null) {
                gVarA.a(hVar, messageVO, i);
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948369431")) {
            iSurgeon.surgeon$dispatch("-1948369431", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558928, 2131558929, this.f);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "11308465")) {
            return (h) iSurgeon.surgeon$dispatch("11308465", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        Context viewContext = getHost().getViewContext();
        SparseIntArray sparseIntArray = this.d;
        return this.b.b(LayoutInflater.from(viewContext).inflate((sparseIntArray.get(i) == 1 || sparseIntArray.get(i) == 3) ? 2131558929 : 2131558928, viewGroup, false), this);
    }
}
