package io1;

import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.video.VideoContent;
import com.lazada.msg.ui.util.y;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.analysis.v3.Constants;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.e;
import gn1.h;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<VideoContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b b;
    public String c;

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1624174702")) {
            return (VideoContent) iSurgeon.surgeon$dispatch("1624174702", new Object[]{this, map, map2});
        }
        VideoContent videoContent = new VideoContent();
        if (map2 != null) {
            videoContent.localVideoPath = (String) map2.get("localVideoPath");
            videoContent.localPreviewImagePath = (String) map2.get("localPreviewImagePath");
        }
        if (map != null) {
            videoContent.previewImageUrl = String.valueOf(map.get("imgUrl"));
            videoContent.videoUrl = String.valueOf(map.get("videoUrl"));
            try {
                videoContent.width = Integer.parseInt(String.valueOf(map.get("width")));
            } catch (Exception e) {
                e.printStackTrace();
            }
            try {
                videoContent.height = Integer.parseInt(String.valueOf(map.get("height")));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                videoContent.duration = Integer.parseInt(String.valueOf(map.get("videoDuration")));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return videoContent;
    }

    public final int getType(MessageVO<VideoContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1747257193") ? ((Integer) iSurgeon.surgeon$dispatch("1747257193", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.b.h(messageVO, i);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1190397728")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1190397728", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(5));
    }

    public final void onBindViewHolder(h hVar, MessageVO<VideoContent> messageVO, int i) {
        Object obj;
        Locale locale;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760707061")) {
            iSurgeon.surgeon$dispatch("-760707061", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        this.b.a(hVar, messageVO, i);
        this.b.j(hVar, this.a, i);
        MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h;
        if (messageUrlImageView == null || (obj = messageVO.content) == null) {
            return;
        }
        String str = ((VideoContent) obj).localPreviewImagePath;
        String str2 = ((VideoContent) obj).previewImageUrl;
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getHost().getViewContext());
        circularProgressDrawable.setColorSchemeColors(new int[]{-12303292});
        circularProgressDrawable.setStrokeWidth(DisplayUtil.dip2px(3.0f));
        circularProgressDrawable.setCenterRadius(DisplayUtil.dip2px(20.0f));
        circularProgressDrawable.start();
        messageUrlImageView.setSkipAutoSize(true);
        messageUrlImageView.setAutoRelease(false);
        messageUrlImageView.setPlaceHoldForeground(circularProgressDrawable);
        messageUrlImageView.setErrorImageResId(2131232995);
        if (!TextUtils.isEmpty(str) && u.c(str)) {
            messageUrlImageView.setLocalImageUrl("", str);
        } else if (!TextUtils.isEmpty(str2)) {
            messageUrlImageView.setOosImageUrl("", str2, circularProgressDrawable, null);
        }
        Object obj2 = messageVO.content;
        y.a(messageUrlImageView, ((VideoContent) obj2).width, ((VideoContent) obj2).height, null, null);
        TextView textView = (TextView) hVar.s.findViewById(2131367314);
        if (textView != null) {
            long j = ((VideoContent) messageVO.content).duration;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1160486556")) {
                string = (String) iSurgeon2.surgeon$dispatch("1160486556", new Object[]{this, Long.valueOf(j)});
            } else {
                StringBuilder sb = new StringBuilder();
                int i2 = 0;
                do {
                    if (i2 > 0) {
                        sb.insert(0, Constants.Symbol.COLON);
                    }
                    locale = Locale.ENGLISH;
                    sb.insert(0, String.format(locale, "%02d", Long.valueOf(j % 60)));
                    j /= 60;
                    i2++;
                } while (j != 0);
                if (i2 < 2) {
                    sb.insert(0, Constants.Symbol.COLON);
                    sb.insert(0, String.format(locale, "%02d", 0));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-945491773")) {
            iSurgeon.surgeon$dispatch("-945491773", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558922, 2131558923, this.c);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1055765783") ? (h) iSurgeon.surgeon$dispatch("1055765783", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.b.c(viewGroup, i, this);
    }
}
