package go1;

import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.messageflow.message.text.ClickableTextView;
import com.lazada.msg.ui.component.messageflow.message.text.TextContent;
import com.lazada.msg.ui.util.j;
import com.lazada.msg.ui.util.k;
import com.lazada.msg.ui.util.m0;
import com.taobao.analysis.monitor.MultiPathTaskEntry;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.uicommon.listener.EventListener;
import com.taobao.message.uicommon.model.Event;
import com.taobao.message.uicommon.model.MessageVO;
import com.taobao.message.uicommon.model.MsgViewDelegate;
import com.taobao.message.uicommon.model.PageHandler;
import com.taobao.message.uicommon.model.PageInfo;
import dp1.m;
import gn1.e;
import gn1.f;
import gn1.h;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends e<TextContent, h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public zm1.b b;
    public final PageHandler c;
    public final Pattern d = Pattern.compile("\\[.*?\\]", 2);
    public final String e;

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
            if (InstrumentAPI.support(iSurgeon, "258201237")) {
                iSurgeon.surgeon$dispatch("258201237", new Object[]{this, view});
                return;
            }
            MessageLog.d("TextMessageView", "phone num clicked");
            for (EventListener eventListener : d.this.getListenerList()) {
                Event event = new Event("message_click_span", this.a);
                event.arg0 = 100;
                event.arg1 = this.b;
                eventListener.onEvent(event);
            }
        }
    }

    public class b extends go1.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Uri a;

        public b(Uri uri) {
            this.a = uri;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1751902604")) {
                iSurgeon.surgeon$dispatch("-1751902604", new Object[]{this, view});
                return;
            }
            PageHandler pageHandler = d.this.c;
            if (pageHandler != null) {
                pageHandler.open(new PageInfo(this.a, (Bundle) null), (String) null);
            }
        }
    }

    public d(PageHandler pageHandler, String str) {
        this.c = pageHandler;
        this.e = str;
    }

    public final void a(ClickableTextView clickableTextView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "789382389")) {
            iSurgeon.surgeon$dispatch("789382389", new Object[]{this, clickableTextView});
            return;
        }
        if (clickableTextView.getText() != null && !TextUtils.isEmpty(clickableTextView.getText().toString()) && clickableTextView.getText().toString().indexOf("[") >= 0 && clickableTextView.getText().toString().indexOf("]") > 0) {
            SpannableString spannableString = new SpannableString(clickableTextView.getText().toString());
            j.a(clickableTextView.getContext(), spannableString, this.d);
            clickableTextView.setText(spannableString);
        }
    }

    public final void b(ClickableTextView clickableTextView, MessageVO<TextContent> messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1752983357")) {
            iSurgeon.surgeon$dispatch("1752983357", new Object[]{this, clickableTextView, messageVO});
            return;
        }
        if (clickableTextView.getText() != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(clickableTextView.getText());
            URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, clickableTextView.getText().length(), URLSpan.class);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableStringBuilder.getSpans(0, clickableTextView.getText().length(), ClickableSpan.class);
            if (uRLSpanArr.length > 0 || clickableSpanArr.length > 0) {
                for (ClickableSpan clickableSpan : clickableSpanArr) {
                    int spanStart = spannableStringBuilder.getSpanStart(clickableSpan);
                    int spanEnd = spannableStringBuilder.getSpanEnd(clickableSpan);
                    int spanFlags = spannableStringBuilder.getSpanFlags(clickableSpan);
                    String string = spannableStringBuilder.subSequence(spanStart, spanEnd).toString();
                    MessageLog.d("TextMessageView", "onClick [" + string + "]");
                    if (Patterns.PHONE.matcher(string).matches()) {
                        spannableStringBuilder.setSpan(new a(messageVO, string), spanStart, spanEnd, spanFlags);
                    }
                }
                for (URLSpan uRLSpan : uRLSpanArr) {
                    Uri uri = Uri.parse(uRLSpan.getURL());
                    if ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) {
                        int spanEnd2 = spannableStringBuilder.getSpanEnd(uRLSpan);
                        int spanStart2 = spannableStringBuilder.getSpanStart(uRLSpan);
                        int spanFlags2 = spannableStringBuilder.getSpanFlags(uRLSpan);
                        if (spanEnd2 != -1 && spanStart2 != -1) {
                            spannableStringBuilder.setSpan(new b(uri), spanStart2, spanEnd2, spanFlags2);
                        }
                    }
                }
                clickableTextView.setText(spannableStringBuilder);
            }
        }
    }

    public final void c(h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386619453")) {
            iSurgeon.surgeon$dispatch("386619453", new Object[]{this, hVar});
        } else {
            hVar.Z(2131367162, 8).Z(2131367160, 8).Z(2131367163, 8);
        }
    }

    public final Object convert(Map map, Map map2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1256256540")) {
            return (TextContent) iSurgeon.surgeon$dispatch("1256256540", new Object[]{this, map, map2});
        }
        TextContent textContent = new TextContent((String) map.get("txt"));
        textContent.translateText = (String) map.get("translateTxt");
        textContent.flag = (String) map.get(MultiPathTaskEntry.COLUMN_NAME_FLAG);
        return textContent;
    }

    public final void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355364469")) {
            iSurgeon.surgeon$dispatch("1355364469", new Object[]{this, str});
        }
    }

    public final int getType(MessageVO<TextContent> messageVO, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1647140707") ? ((Integer) iSurgeon.surgeon$dispatch("1647140707", new Object[]{this, messageVO, Integer.valueOf(i)})).intValue() : this.b.h(messageVO, i);
    }

    public final boolean isSupportType(@NonNull MessageVO messageVO) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1915067238")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1915067238", new Object[]{this, messageVO})).booleanValue();
        }
        if (messageVO == null) {
            return false;
        }
        return TextUtils.equals(String.valueOf(1), messageVO.type);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028c A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #0 {Exception -> 0x010e, blocks: (B:31:0x00e4, B:34:0x00fd, B:36:0x0109, B:63:0x01c5, B:65:0x01d5, B:71:0x020b, B:73:0x0217, B:75:0x021f, B:77:0x0227, B:80:0x0234, B:82:0x023d, B:95:0x0276, B:98:0x027d, B:99:0x0280, B:101:0x028c, B:105:0x029b, B:107:0x02a4, B:108:0x02a8, B:110:0x02ae, B:112:0x02b2, B:114:0x02b8, B:117:0x02bf, B:119:0x02c5, B:120:0x02c9, B:90:0x0256, B:92:0x025f, B:121:0x02cd, B:81:0x0238, B:39:0x0111, B:41:0x011b, B:43:0x011f, B:44:0x0124, B:46:0x0145, B:48:0x014f, B:49:0x0159, B:50:0x0165, B:52:0x016c, B:54:0x0170, B:58:0x0186, B:56:0x017a, B:59:0x0192, B:61:0x01a4, B:62:0x01b9, B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:125:0x00e4, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01d5 A[Catch: Exception -> 0x010e, TRY_LEAVE, TryCatch #0 {Exception -> 0x010e, blocks: (B:31:0x00e4, B:34:0x00fd, B:36:0x0109, B:63:0x01c5, B:65:0x01d5, B:71:0x020b, B:73:0x0217, B:75:0x021f, B:77:0x0227, B:80:0x0234, B:82:0x023d, B:95:0x0276, B:98:0x027d, B:99:0x0280, B:101:0x028c, B:105:0x029b, B:107:0x02a4, B:108:0x02a8, B:110:0x02ae, B:112:0x02b2, B:114:0x02b8, B:117:0x02bf, B:119:0x02c5, B:120:0x02c9, B:90:0x0256, B:92:0x025f, B:121:0x02cd, B:81:0x0238, B:39:0x0111, B:41:0x011b, B:43:0x011f, B:44:0x0124, B:46:0x0145, B:48:0x014f, B:49:0x0159, B:50:0x0165, B:52:0x016c, B:54:0x0170, B:58:0x0186, B:56:0x017a, B:59:0x0192, B:61:0x01a4, B:62:0x01b9, B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:125:0x00e4, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01e6 A[Catch: Exception -> 0x020b, TryCatch #2 {Exception -> 0x020b, blocks: (B:67:0x01e2, B:69:0x01e6, B:70:0x01f9), top: B:130:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01f9 A[Catch: Exception -> 0x020b, TRY_LEAVE, TryCatch #2 {Exception -> 0x020b, blocks: (B:67:0x01e2, B:69:0x01e6, B:70:0x01f9), top: B:130:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0238 A[Catch: Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:31:0x00e4, B:34:0x00fd, B:36:0x0109, B:63:0x01c5, B:65:0x01d5, B:71:0x020b, B:73:0x0217, B:75:0x021f, B:77:0x0227, B:80:0x0234, B:82:0x023d, B:95:0x0276, B:98:0x027d, B:99:0x0280, B:101:0x028c, B:105:0x029b, B:107:0x02a4, B:108:0x02a8, B:110:0x02ae, B:112:0x02b2, B:114:0x02b8, B:117:0x02bf, B:119:0x02c5, B:120:0x02c9, B:90:0x0256, B:92:0x025f, B:121:0x02cd, B:81:0x0238, B:39:0x0111, B:41:0x011b, B:43:0x011f, B:44:0x0124, B:46:0x0145, B:48:0x014f, B:49:0x0159, B:50:0x0165, B:52:0x016c, B:54:0x0170, B:58:0x0186, B:56:0x017a, B:59:0x0192, B:61:0x01a4, B:62:0x01b9, B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:125:0x00e4, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0246 A[Catch: Exception -> 0x024d, TryCatch #1 {Exception -> 0x024d, blocks: (B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:127:0x0240, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x024f A[Catch: Exception -> 0x024d, TRY_LEAVE, TryCatch #1 {Exception -> 0x024d, blocks: (B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:127:0x0240, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0276 A[Catch: Exception -> 0x010e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x010e, blocks: (B:31:0x00e4, B:34:0x00fd, B:36:0x0109, B:63:0x01c5, B:65:0x01d5, B:71:0x020b, B:73:0x0217, B:75:0x021f, B:77:0x0227, B:80:0x0234, B:82:0x023d, B:95:0x0276, B:98:0x027d, B:99:0x0280, B:101:0x028c, B:105:0x029b, B:107:0x02a4, B:108:0x02a8, B:110:0x02ae, B:112:0x02b2, B:114:0x02b8, B:117:0x02bf, B:119:0x02c5, B:120:0x02c9, B:90:0x0256, B:92:0x025f, B:121:0x02cd, B:81:0x0238, B:39:0x0111, B:41:0x011b, B:43:0x011f, B:44:0x0124, B:46:0x0145, B:48:0x014f, B:49:0x0159, B:50:0x0165, B:52:0x016c, B:54:0x0170, B:58:0x0186, B:56:0x017a, B:59:0x0192, B:61:0x01a4, B:62:0x01b9, B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:125:0x00e4, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x027d A[Catch: Exception -> 0x010e, TRY_ENTER, TryCatch #0 {Exception -> 0x010e, blocks: (B:31:0x00e4, B:34:0x00fd, B:36:0x0109, B:63:0x01c5, B:65:0x01d5, B:71:0x020b, B:73:0x0217, B:75:0x021f, B:77:0x0227, B:80:0x0234, B:82:0x023d, B:95:0x0276, B:98:0x027d, B:99:0x0280, B:101:0x028c, B:105:0x029b, B:107:0x02a4, B:108:0x02a8, B:110:0x02ae, B:112:0x02b2, B:114:0x02b8, B:117:0x02bf, B:119:0x02c5, B:120:0x02c9, B:90:0x0256, B:92:0x025f, B:121:0x02cd, B:81:0x0238, B:39:0x0111, B:41:0x011b, B:43:0x011f, B:44:0x0124, B:46:0x0145, B:48:0x014f, B:49:0x0159, B:50:0x0165, B:52:0x016c, B:54:0x0170, B:58:0x0186, B:56:0x017a, B:59:0x0192, B:61:0x01a4, B:62:0x01b9, B:83:0x0240, B:85:0x0246, B:88:0x024f), top: B:125:0x00e4, inners: #1 }] */
    public final void onBindViewHolder(h hVar, MessageVO<TextContent> messageVO, int i) {
        ClickableTextView clickableTextView;
        ISurgeon iSurgeon;
        ImageView imageView;
        RelativeLayout relativeLayout;
        String str;
        TextView textView;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1219106555")) {
            iSurgeon2.surgeon$dispatch("-1219106555", new Object[]{this, hVar, messageVO, Integer.valueOf(i)});
            return;
        }
        super.onBindViewHolder(hVar, messageVO, i);
        if (hVar != null) {
            this.b.a(hVar, messageVO, i);
            this.b.j(hVar, this.a, i);
            int i2 = 2131367161;
            hVar.T(2131367161).setTag(hVar.h.getTag());
            f fVar = (f) m.a().b(f.class);
            int i3 = messageVO.direction;
            String str2 = this.e;
            if (i3 == 0) {
                if ("lzdMall".equals(str2)) {
                    hVar.h.setBackgroundResource(2131231551);
                } else if (messageVO.status == 2) {
                    hVar.h.setBackground(fVar.b(Env.getApplication().getApplicationContext()));
                } else {
                    hVar.h.setBackground(fVar.b(Env.getApplication().getApplicationContext()));
                }
            } else if ("lzdMall".equals(str2)) {
                hVar.h.setBackgroundResource(2131231554);
            } else {
                hVar.h.setBackground(fVar.g(Env.getApplication().getApplicationContext()));
            }
            Object obj = messageVO.content;
            if (obj == null) {
                return;
            }
            String str3 = ((TextContent) obj).title;
            String strTrim = TextUtils.isEmpty(str3) ? "" : str3.trim();
            if (str3.split("\n").length == 3) {
                new SpannableString(str3.split("\n")[1]);
            }
            try {
                boolean zG = km1.a.b().g();
                Pattern pattern = this.d;
                try {
                    if (zG) {
                        if (TextUtils.isEmpty(((TextContent) messageVO.content).translateText)) {
                            c(hVar);
                        } else if (km1.a.b().h() || messageVO.direction != 0) {
                            TextView textView2 = (TextView) hVar.T(2131367162);
                            SpannableString spannableString = new SpannableString(((TextContent) messageVO.content).translateText);
                            j.a(textView2.getContext(), spannableString, pattern);
                            textView2.setText(spannableString);
                            if (m0.i()) {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "1563043170")) {
                                    iSurgeon3.surgeon$dispatch("1563043170", new Object[]{this, hVar});
                                } else {
                                    hVar.Z(2131367162, 0).Z(2131367160, 0).Z(2131367163, 0);
                                }
                            } else {
                                c(hVar);
                            }
                        } else {
                            c(hVar);
                        }
                        clickableTextView = (ClickableTextView) hVar.T(i2);
                        iSurgeon = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon, "1577943850")) {
                            iSurgeon.surgeon$dispatch("1577943850", new Object[]{this, messageVO, clickableTextView});
                        } else {
                            try {
                                if (messageVO.direction == 0) {
                                    clickableTextView.setTextColor(clickableTextView.getContext().getResources().getColor(2131100004));
                                } else {
                                    clickableTextView.setTextColor(clickableTextView.getContext().getResources().getColor(2131100003));
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if (!Patterns.PHONE.matcher(strTrim).matches() || strTrim.contains("http") || strTrim.contains("https") || Patterns.EMAIL_ADDRESS.matcher(strTrim).matches()) {
                            clickableTextView.setAutoLinkMask(15);
                        } else {
                            clickableTextView.setAutoLinkMask(0);
                        }
                        clickableTextView.setText(strTrim);
                        if (k.a()) {
                            a(clickableTextView);
                            b(clickableTextView, messageVO);
                        } else {
                            b(clickableTextView, messageVO);
                            a(clickableTextView);
                        }
                        imageView = hVar.q;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        relativeLayout = hVar.o;
                        if (relativeLayout != null) {
                            relativeLayout.setVisibility(8);
                        }
                        str = ((TextContent) messageVO.content).flag;
                        if (TextUtils.isEmpty(str)) {
                        }
                        if (messageVO.direction != 1 && imageView != null) {
                            imageView.setVisibility(0);
                            if (TextUtils.equals("1", str)) {
                                imageView.setBackgroundResource(2131232577);
                                return;
                            } else {
                                imageView.setBackgroundResource(2131232576);
                                return;
                            }
                        }
                        if (relativeLayout == null && (textView = hVar.k) != null && textView.getVisibility() == 0) {
                            relativeLayout.setVisibility(0);
                            ImageView imageView2 = hVar.p;
                            if (imageView2 != null) {
                                if (TextUtils.equals("1", str)) {
                                    imageView2.setBackgroundResource(2131232577);
                                    return;
                                } else {
                                    imageView2.setBackgroundResource(2131232576);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    if ((messageVO.direction != 0 || km1.a.b().h()) && !TextUtils.isEmpty(((TextContent) messageVO.content).translateText)) {
                        TextView textView3 = (TextView) hVar.T(2131367162);
                        if (!TextUtils.isEmpty(((TextContent) messageVO.content).translateText)) {
                            SpannableString spannableString2 = new SpannableString(((TextContent) messageVO.content).translateText);
                            j.a(textView3.getContext(), spannableString2, pattern);
                            textView3.setText(spannableString2);
                        }
                        hVar.Z(2131367162, 0).Z(2131367160, 0).Z(2131367163, 0);
                    } else {
                        hVar.Z(2131367162, 8).Z(2131367160, 8).Z(2131367163, 8);
                    }
                    if (k.a()) {
                        a(clickableTextView);
                        b(clickableTextView, messageVO);
                    } else {
                        b(clickableTextView, messageVO);
                        a(clickableTextView);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (Env.isDebug()) {
                        throw e;
                    }
                    MessageLog.e("TextMessageView", "handleExpress and hyperlink error:" + e.toString());
                }
                i2 = 2131367161;
                clickableTextView = (ClickableTextView) hVar.T(i2);
                iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1577943850")) {
                    iSurgeon.surgeon$dispatch("1577943850", new Object[]{this, messageVO, clickableTextView});
                } else if (messageVO.direction == 0) {
                    clickableTextView.setTextColor(clickableTextView.getContext().getResources().getColor(2131100004));
                } else {
                    clickableTextView.setTextColor(clickableTextView.getContext().getResources().getColor(2131100003));
                }
                if (Patterns.PHONE.matcher(strTrim).matches()) {
                    clickableTextView.setAutoLinkMask(15);
                } else {
                    clickableTextView.setAutoLinkMask(15);
                }
                clickableTextView.setText(strTrim);
                imageView = hVar.q;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                relativeLayout = hVar.o;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                str = ((TextContent) messageVO.content).flag;
                if (TextUtils.isEmpty(str)) {
                    if (messageVO.direction != 1) {
                    }
                    if (relativeLayout == null) {
                    }
                }
            } catch (Exception e2) {
                MessageLog.e("TextMessageView", e2.getMessage());
            }
        }
    }

    public final void onCreate(@NonNull MsgViewDelegate.Host host) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1689536375")) {
            iSurgeon.surgeon$dispatch("-1689536375", new Object[]{this, host});
        } else {
            super.onCreate(host);
            this.b = new zm1.b(this, host, getListenerList(), 2131558920, 2131558921, this.e);
        }
    }

    public final h onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2104109295")) {
            return (h) iSurgeon.surgeon$dispatch("-2104109295", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        h hVarC = this.b.c(viewGroup, i, this);
        hVarC.T(2131367161).setOnLongClickListener(this.b.f());
        return hVarC;
    }
}
