package wn1;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.image.ImageContent;
import com.lazada.msg.ui.util.y;
import com.lazada.msg.ui.view.viewwraper.MessageUrlImageView;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.opensdk.media.image.ImageInfo;
import com.taobao.message.opensdk.util.DisplayUtil;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import gn1.e;
import gn1.h;
import java.io.File;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<ImageContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b b;
    public String c;

    public class a implements GetResultListener<String, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public a(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1806156397")) {
                iSurgeon.surgeon$dispatch("-1806156397", new Object[]{this, str, str2, obj});
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(String str, Object obj) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-267043922")) {
                iSurgeon.surgeon$dispatch("-267043922", new Object[]{this, str2, obj});
                return;
            }
            MessageVO messageVO = this.a;
            ((ImageContent) messageVO.content).imageUrl = str2;
            b.a(b.this, messageVO, str2);
        }
    }

    /* JADX INFO: renamed from: wn1.b$b, reason: collision with other inner class name */
    public class C0140b implements GetResultListener<String, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;

        public C0140b(MessageVO messageVO) {
            this.a = messageVO;
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1880734036")) {
                iSurgeon.surgeon$dispatch("1880734036", new Object[]{this, str, str2, obj});
            }
        }

        @Override // com.taobao.message.common.inter.service.listener.GetResultListener
        public final void onSuccess(String str, Object obj) {
            String str2 = str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "866146671")) {
                iSurgeon.surgeon$dispatch("866146671", new Object[]{this, str2, obj});
                return;
            }
            MessageVO messageVO = this.a;
            ((ImageContent) messageVO.content).imageUrl = str2;
            b.a(b.this, messageVO, str2);
        }
    }

    public static void a(b bVar, MessageVO messageVO, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1496625569")) {
            iSurgeon.surgeon$dispatch("1496625569", new Object[]{bVar, messageVO, str});
            return;
        }
        Event event = new Event("aus_get_url", messageVO);
        event.arg1 = str;
        Iterator it = bVar.getListenerList().iterator();
        while (it.hasNext()) {
            ((EventListener) it.next()).onEvent(event);
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1863324654")) {
            return (ImageContent) iSurgeon.surgeon$dispatch("1863324654", new Object[]{this, map, map2});
        }
        try {
            ImageContent imageContent = new ImageContent((String) map.get("osskey"), (String) map.get("imgUrl"), Integer.parseInt(String.valueOf(map.get("width"))), Integer.parseInt(String.valueOf(map.get("height"))));
            imageContent.webImgUrl = (String) map.get("imgUrl");
            if (map2 != null && map2.containsKey("localUrl")) {
                imageContent.localUrl = (String) map2.get("localUrl");
            }
            if (map2 != null && map2.containsKey("realImageUrl")) {
                imageContent.imageUrl = (String) map2.get("realImageUrl");
            }
            if (map2 != null && map2.containsKey("realBigImageUrl")) {
                imageContent.imageBigUrl = (String) map2.get("realBigImageUrl");
            }
            return imageContent;
        } catch (Exception unused) {
            return null;
        }
    }

    public final int getType(MessageVO<ImageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1045364137") ? ((Integer) iSurgeon.surgeon$dispatch("1045364137", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.b.h(messageVO, i);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "399112416")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("399112416", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(3));
    }

    public final void onBindViewHolder(h hVar, MessageVO<ImageContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1937695157")) {
            iSurgeon.surgeon$dispatch("-1937695157", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            this.b.a(hVar, messageVO, i);
            this.b.j(hVar, this.a, i);
            ImageInfo imageInfo = new ImageInfo();
            try {
                MessageUrlImageView messageUrlImageView = (MessageUrlImageView) hVar.h;
                Object obj = messageVO.content;
                if (obj == null || messageUrlImageView == null) {
                    return;
                }
                imageInfo.origPath = ((ImageContent) obj).localUrl;
                imageInfo.origHeight = ((ImageContent) obj).height;
                imageInfo.origWidth = ((ImageContent) obj).width;
                String str = ((ImageContent) obj).localUrl;
                String str2 = ((ImageContent) obj).ossUrl;
                String str3 = ((ImageContent) obj).imageUrl;
                if (!TextUtils.isEmpty(str2)) {
                    if (TextUtils.isEmpty(str)) {
                        ((ImageContent) messageVO.content).localUrl = pm1.a.a().b(str2 + "_suffix_localurl");
                    } else {
                        pm1.a.a().c(str2 + "_suffix_localurl", str);
                    }
                    if (TextUtils.isEmpty(str3)) {
                        ((ImageContent) messageVO.content).imageUrl = pm1.a.a().b(str2 + "_suffix_imageurl");
                    } else {
                        pm1.a.a().c(str2 + "_suffix_imageurl", str3);
                    }
                }
                CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getHost().getViewContext());
                circularProgressDrawable.setColorSchemeColors(new int[]{-12303292});
                circularProgressDrawable.setStrokeWidth(DisplayUtil.dip2px(3.0f));
                circularProgressDrawable.setCenterRadius(DisplayUtil.dip2px(20.0f));
                circularProgressDrawable.start();
                messageUrlImageView.setSkipAutoSize(true);
                messageUrlImageView.setAutoRelease(false);
                y.b(messageUrlImageView, imageInfo);
                messageUrlImageView.setPlaceHoldForeground(circularProgressDrawable);
                messageUrlImageView.setErrorImageResId(2131232995);
                if (!TextUtils.isEmpty(((ImageContent) messageVO.content).localUrl) && new File(((ImageContent) messageVO.content).localUrl).exists()) {
                    Object obj2 = messageVO.content;
                    messageUrlImageView.setLocalImageUrl(((ImageContent) obj2).ossUrl, ((ImageContent) obj2).localUrl);
                    return;
                }
                if (!TextUtils.isEmpty(((ImageContent) messageVO.content).webImgUrl)) {
                    messageUrlImageView.setImageUrl(((ImageContent) messageVO.content).webImgUrl);
                    return;
                }
                if (!TextUtils.isEmpty(((ImageContent) messageVO.content).imageUrl)) {
                    Object obj3 = messageVO.content;
                    messageUrlImageView.setOosImageUrl(((ImageContent) obj3).ossUrl, ((ImageContent) obj3).imageUrl, circularProgressDrawable, new a(messageVO));
                } else if (!TextUtils.isEmpty(((ImageContent) messageVO.content).ossUrl)) {
                    messageUrlImageView.setOosImageUrl(((ImageContent) messageVO.content).ossUrl, "", circularProgressDrawable, new C0140b(messageVO));
                } else {
                    y.a(messageUrlImageView.getImageView(), -1, -1, null, null);
                    messageUrlImageView.setImageUrl(null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328452227")) {
            iSurgeon.surgeon$dispatch("1328452227", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558916, 2131558917, this.c);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "733997911") ? (h) iSurgeon.surgeon$dispatch("733997911", new Object[]{this, viewGroup, Integer.valueOf(i)}) : this.b.c(viewGroup, i, this);
    }
}
