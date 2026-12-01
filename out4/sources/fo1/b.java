package fo1;

import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.MessageFlowWidget;
import com.lazada.msg.ui.component.messageflow.message.system.SystemContent;
import com.lazada.msg.ui.component.messageflow.message.system.SystemContentPlaceholder;
import com.lazada.msg.ui.component.messageflow.message.system.SystemContentTxtV2;
import com.lazada.msg.ui.fragment.MessageListFragment;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.PageHandler;
import com.taobao.message.uicommon.model.PageInfo;
import gn1.e;
import gn1.h;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e<SystemContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int b = -1;
    public final PageHandler c;
    public final String d;
    public final tm1.a e;
    public final MessageListFragment f;

    public class a extends go1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ MessageVO a;
        public final /* synthetic */ String b;

        public a(MessageVO messageVO, String str) {
            this.a = messageVO;
            this.b = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-739279083")) {
                iSurgeon.surgeon$dispatch("-739279083", new Object[]{this, view});
                return;
            }
            MessageLog.d("SystemMessageView", "phone num clicked");
            for (EventListener eventListener : b.this.getListenerList()) {
                Event event = new Event("message_click_span", this.a);
                event.arg0 = 100;
                event.arg1 = this.b;
                eventListener.onEvent(event);
            }
        }
    }

    /* JADX INFO: renamed from: fo1.b$b, reason: collision with other inner class name */
    public class C0072b extends go1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Uri a;

        public C0072b(Uri uri) {
            this.a = uri;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1545584372")) {
                iSurgeon.surgeon$dispatch("1545584372", new Object[]{this, view});
                return;
            }
            PageHandler pageHandler = b.this.c;
            if (pageHandler != null) {
                pageHandler.open(new PageInfo(this.a, (Bundle) null), (String) null);
            }
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-464519469")) {
                iSurgeon.surgeon$dispatch("-464519469", new Object[]{this, view});
            } else if (view.getTag() instanceof String) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = view.getTag();
                MessageFlowWidget.sMessageViewEventHandler.sendMessage(messageObtain);
            }
        }
    }

    public b(PageHandler pageHandler, String str, tm1.a aVar, MessageListFragment messageListFragment) {
        this.c = pageHandler;
        this.d = str;
        this.e = aVar;
        this.f = messageListFragment;
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972191140")) {
            return (SystemContent) iSurgeon.surgeon$dispatch("-1972191140", new Object[]{this, map, map2});
        }
        SystemContent systemContent = new SystemContent((String) map.get("txt"), (String) map.get("activeContent"));
        if (map.get("txtV2") != null && !TextUtils.isEmpty(map.get("txtV2").toString())) {
            systemContent.systemContentTxtV2 = new SystemContentTxtV2((String) map.get("txtV2"), map.get("actionMap"), map.get("defaultTextColor"));
        }
        return systemContent;
    }

    public final int getType(MessageVO messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885504285")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-885504285", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue();
        }
        if (this.b == -1) {
            this.b = getHost().allocateType();
        }
        return this.b;
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692020198")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("692020198", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(messageVO.type, String.valueOf(2));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x030b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0313  */
    /* JADX WARN: Code duplicated, block: B:121:0x0315  */
    /* JADX WARN: Code duplicated, block: B:124:0x0322  */
    /* JADX WARN: Code duplicated, block: B:126:0x0328  */
    /* JADX WARN: Code duplicated, block: B:128:0x0332  */
    /* JADX WARN: Code duplicated, block: B:129:0x0342  */
    /* JADX WARN: Code duplicated, block: B:131:0x034f  */
    /* JADX WARN: Code duplicated, block: B:136:0x035a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0362  */
    /* JADX WARN: Code duplicated, block: B:155:0x03dd  */
    public final void onBindViewHolder(h hVar, MessageVO<SystemContent> messageVO, int i) {
        char c2;
        boolean zBooleanValue;
        String str;
        ISurgeon iSurgeon;
        JSONObject object;
        boolean zContainsKey;
        ISurgeon iSurgeon2;
        JSONObject object2;
        JSONObject jSONObject;
        String string;
        int i2 = 1;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1288016005")) {
            iSurgeon3.surgeon$dispatch("1288016005", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon4, "1398819119");
            MessageListFragment messageListFragment = this.f;
            if (zSupport) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1398819119", new Object[]{this, hVar, messageVO, messageListFragment})).booleanValue();
                c2 = 1;
            } else {
                Object obj = messageVO.content;
                if (obj == null || ((SystemContent) obj).systemContentTxtV2 == null) {
                    c2 = 1;
                } else {
                    try {
                        SystemContentTxtV2 systemContentTxtV2 = ((SystemContent) obj).systemContentTxtV2;
                        Map<String, SystemContentPlaceholder> map = systemContentTxtV2.placeholderMap;
                        TextView textView = (TextView) hVar.h;
                        if (!TextUtils.isEmpty(systemContentTxtV2.defaultTextColor)) {
                            try {
                                textView.setTextColor(Color.parseColor(systemContentTxtV2.defaultTextColor));
                            } catch (Exception unused) {
                            }
                        }
                        try {
                            if (map == null || map.isEmpty()) {
                                c2 = 1;
                                textView.setText(new SpannableStringBuilder(systemContentTxtV2.placeHolderTxt));
                                textView.setMovementMethod(LinkMovementMethod.getInstance());
                            } else {
                                String strReplace = systemContentTxtV2.placeHolderTxt;
                                for (Map.Entry<String, SystemContentPlaceholder> entry : map.entrySet()) {
                                    strReplace = strReplace.replace("@{" + entry.getKey() + "}", entry.getValue().contentForBuyer);
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace);
                                Iterator<Map.Entry<String, SystemContentPlaceholder>> it = map.entrySet().iterator();
                                while (it.hasNext()) {
                                    SystemContentPlaceholder value = it.next().getValue();
                                    String str2 = value.contentForBuyer;
                                    int iIndexOf = strReplace.indexOf(str2);
                                    int length = str2.length() + iIndexOf;
                                    int color = Color.parseColor("#3170EE");
                                    try {
                                        if (!TextUtils.isEmpty(value.fontColor)) {
                                            color = Color.parseColor(value.fontColor);
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    int i3 = color;
                                    if (value.bold) {
                                        spannableStringBuilder.setSpan(new StyleSpan(i2), iIndexOf, length, 33);
                                    }
                                    spannableStringBuilder.setSpan(new fo1.a(getHost().getViewContext(), messageVO, value, this.e, messageListFragment, i3, value.underline), iIndexOf, length, 33);
                                    i2 = 1;
                                }
                                c2 = 1;
                                textView.setText(spannableStringBuilder);
                                textView.setMovementMethod(LinkMovementMethod.getInstance());
                            }
                            zBooleanValue = true;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            zBooleanValue = false;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        c2 = 1;
                    }
                }
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                hVar.j.setVisibility(8);
                return;
            }
            hVar.h.setClickable(false);
            Object obj2 = messageVO.content;
            if (obj2 == null) {
                hVar.j.setVisibility(8);
                return;
            }
            String str3 = ((SystemContent) obj2).content;
            String str4 = "";
            String strTrim = TextUtils.isEmpty(str3) ? "" : str3.trim();
            TextView textView2 = (TextView) hVar.T(2131367159);
            try {
                if (Patterns.PHONE.matcher(strTrim).matches() || strTrim.contains("http") || strTrim.contains("https") || Patterns.EMAIL_ADDRESS.matcher(strTrim).matches()) {
                    textView2.setAutoLinkMask(15);
                } else {
                    textView2.setAutoLinkMask(0);
                }
                textView2.setText(strTrim);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(textView2.getText());
                URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder2.getSpans(0, textView2.getText().length(), URLSpan.class);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder2.getSpans(0, textView2.getText().length(), ClickableSpan.class);
                if (uRLSpanArr.length > 0 || clickableSpanArr.length > 0) {
                    int length2 = clickableSpanArr.length;
                    int i4 = 0;
                    while (i4 < length2) {
                        ClickableSpan clickableSpan = clickableSpanArr[i4];
                        int spanStart = spannableStringBuilder2.getSpanStart(clickableSpan);
                        int spanEnd = spannableStringBuilder2.getSpanEnd(clickableSpan);
                        int spanFlags = spannableStringBuilder2.getSpanFlags(clickableSpan);
                        String string2 = spannableStringBuilder2.subSequence(spanStart, spanEnd).toString();
                        str = str4;
                        try {
                            ClickableSpan[] clickableSpanArr2 = clickableSpanArr;
                            StringBuilder sb = new StringBuilder();
                            int i5 = length2;
                            sb.append("onClick [");
                            sb.append(string2);
                            sb.append("]");
                            MessageLog.d("SystemMessageView", sb.toString());
                            if (Patterns.PHONE.matcher(string2).matches()) {
                                spannableStringBuilder2.setSpan(new a(messageVO, string2), spanStart, spanEnd, spanFlags);
                            }
                            i4++;
                            str4 = str;
                            clickableSpanArr = clickableSpanArr2;
                            length2 = i5;
                        } catch (Exception e3) {
                            e = e3;
                            if (Env.isDebug()) {
                                e.printStackTrace();
                            }
                            iSurgeon = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon, "1287658700")) {
                                Object[] objArr = new Object[2];
                                objArr[0] = this;
                                objArr[c2] = messageVO;
                                zContainsKey = ((Boolean) iSurgeon.surgeon$dispatch("1287658700", objArr)).booleanValue();
                            } else if (TextUtils.isEmpty(messageVO.templateData)) {
                                zContainsKey = false;
                            } else {
                                object = JSON.parseObject(messageVO.templateData);
                                if (object.containsKey("recallContent")) {
                                    zContainsKey = object.containsKey("recallContent");
                                } else {
                                    zContainsKey = false;
                                }
                            }
                            if (zContainsKey) {
                                hVar.j.setVisibility(8);
                                return;
                            }
                            iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-943877731")) {
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = this;
                                objArr2[c2] = messageVO;
                                jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-943877731", objArr2);
                            } else {
                                object2 = JSON.parseObject(messageVO.templateData);
                                if (object2.containsKey("recallContent")) {
                                    jSONObject = null;
                                } else {
                                    jSONObject = null;
                                }
                            }
                            if (jSONObject == null) {
                                hVar.j.setVisibility(8);
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (messageVO.templateData.contains("editEndTime")) {
                            }
                            hVar.j.setVisibility(8);
                            textView2.setText(2131888102);
                            return;
                        }
                    }
                    str = str4;
                    for (URLSpan uRLSpan : uRLSpanArr) {
                        Uri uri = Uri.parse(uRLSpan.getURL());
                        if ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) {
                            int spanEnd2 = spannableStringBuilder2.getSpanEnd(uRLSpan);
                            int spanStart2 = spannableStringBuilder2.getSpanStart(uRLSpan);
                            int spanFlags2 = spannableStringBuilder2.getSpanFlags(uRLSpan);
                            if (spanEnd2 != -1 && spanStart2 != -1) {
                                spannableStringBuilder2.setSpan(new C0072b(uri), spanStart2, spanEnd2, spanFlags2);
                            }
                        }
                    }
                } else {
                    str = "";
                }
                textView2.setText(spannableStringBuilder2);
                if ("lzdMall".equals(this.d)) {
                    View view = hVar.h;
                    ((TextView) view).setTextColor(view.getContext().getResources().getColor(2131100773));
                }
                ((TextView) hVar.h).setText(spannableStringBuilder2);
                ((TextView) hVar.h).setMovementMethod(LinkMovementMethod.getInstance());
            } catch (Exception e4) {
                e = e4;
                str = str4;
            }
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1287658700")) {
                Object[] objArr3 = new Object[2];
                objArr3[0] = this;
                objArr3[c2] = messageVO;
                zContainsKey = ((Boolean) iSurgeon.surgeon$dispatch("1287658700", objArr3)).booleanValue();
            } else if (TextUtils.isEmpty(messageVO.templateData)) {
                zContainsKey = false;
            } else {
                object = JSON.parseObject(messageVO.templateData);
                if (object.containsKey("recallContent")) {
                    zContainsKey = false;
                } else {
                    zContainsKey = object.containsKey("recallContent");
                }
            }
            if (zContainsKey) {
                hVar.j.setVisibility(8);
                return;
            }
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-943877731")) {
                Object[] objArr4 = new Object[2];
                objArr4[0] = this;
                objArr4[c2] = messageVO;
                jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-943877731", objArr4);
            } else {
                object2 = JSON.parseObject(messageVO.templateData);
                if (object2.containsKey("recallContent") || (jSONObject = object2.getJSONObject("recallContent")) == null) {
                    jSONObject = null;
                }
            }
            if (jSONObject == null) {
                hVar.j.setVisibility(8);
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (messageVO.templateData.contains("editEndTime") || !messageVO.templateData.contains("oldMsgTxt")) {
                hVar.j.setVisibility(8);
                textView2.setText(2131888102);
                return;
            }
            textView2.setText(2131888139);
            try {
                jCurrentTimeMillis2 = Long.parseLong(jSONObject.getString("editEndTime"));
                string = jSONObject.getString("oldMsgTxt");
            } catch (Exception e5) {
                e5.printStackTrace();
                string = str;
            }
            if (System.currentTimeMillis() < jCurrentTimeMillis2) {
                hVar.j.setVisibility(0);
                if (MessageFlowWidget.sMessageViewEventHandler != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    messageObtain.arg1 = i;
                    MessageFlowWidget.sMessageViewEventHandler.sendMessageDelayed(messageObtain, 30000L);
                }
            } else {
                hVar.j.setVisibility(8);
            }
            hVar.j.setTag(string);
            hVar.j.setOnClickListener(new c());
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547420015")) {
            return (h) iSurgeon.surgeon$dispatch("-1547420015", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        View viewInflate = LayoutInflater.from(getHost().getViewContext()).inflate(2131558919, viewGroup, false);
        h hVar = new h(viewInflate, this);
        TextView textView = (TextView) viewInflate.findViewById(2131367895);
        hVar.d = textView;
        textView.setVisibility(8);
        hVar.h = viewInflate.findViewById(2131367159);
        hVar.j = (TextView) viewInflate.findViewById(2131367799);
        return hVar;
    }
}
