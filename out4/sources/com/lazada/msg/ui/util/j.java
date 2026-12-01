package com.lazada.msg.ui.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.utils.ExpressionManagerUtil;
import com.taobao.phenix.intf.Phenix;
import com.taobao.phenix.intf.event.FailPhenixEvent;
import com.taobao.phenix.intf.event.IPhenixListener;
import com.taobao.phenix.intf.event.PhenixEvent;
import com.taobao.phenix.intf.event.SuccPhenixEvent;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements IPhenixListener<SuccPhenixEvent> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;
        public final /* synthetic */ Matcher b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Object d;

        public a(Context context, Matcher matcher, String str, Spannable spannable) {
            this.a = context;
            this.b = matcher;
            this.c = str;
            this.d = spannable;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [android.text.Spannable, java.lang.Object] */
        public final boolean onHappen(PhenixEvent phenixEvent) {
            SuccPhenixEvent succPhenixEvent = (SuccPhenixEvent) phenixEvent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "420969569")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("420969569", new Object[]{this, succPhenixEvent})).booleanValue();
            }
            if (succPhenixEvent.getDrawable() != null && !succPhenixEvent.isIntermediate()) {
                int dimensionPixelOffset = this.a.getResources().getDimensionPixelOffset(2131165645);
                BitmapDrawable drawable = succPhenixEvent.getDrawable();
                drawable.setBounds(0, 0, dimensionPixelOffset, dimensionPixelOffset);
                ImageSpan imageSpan = new ImageSpan(drawable);
                Matcher matcher = this.b;
                this.d.setSpan(imageSpan, matcher.start(), this.c.length() + matcher.start(), 33);
            }
            return false;
        }
    }

    public class b implements IPhenixListener<FailPhenixEvent> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean onHappen(PhenixEvent phenixEvent) {
            FailPhenixEvent failPhenixEvent = (FailPhenixEvent) phenixEvent;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1217356700")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1217356700", new Object[]{this, failPhenixEvent})).booleanValue();
            }
            return false;
        }
    }

    public static void a(Context context, Spannable spannable, Pattern pattern) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1023577987")) {
            iSurgeon.surgeon$dispatch("-1023577987", new Object[]{context, spannable, pattern});
            return;
        }
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            String strGroup = matcher.group();
            ExpressionInfo expressionInfoForEmoji = ExpressionManagerUtil.getExpressionInfoForEmoji(strGroup);
            if (expressionInfoForEmoji != null) {
                int localDrawableId = expressionInfoForEmoji.getLocalDrawableId();
                if (localDrawableId > 0) {
                    Resources resources = context.getResources();
                    int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2131165645);
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeResource(resources, localDrawableId));
                    bitmapDrawable.setBounds(0, 0, dimensionPixelOffset, dimensionPixelOffset);
                    spannable.setSpan(new ImageSpan(bitmapDrawable), matcher.start(), strGroup.length() + matcher.start(), 33);
                } else if (!TextUtils.isEmpty(expressionInfoForEmoji.getSmallImgUrl())) {
                    Phenix.instance().load(expressionInfoForEmoji.getSmallImgUrl()).releasableDrawable(true).failListener(new b()).succListener(new a(context, matcher, strGroup, spannable)).fetch();
                }
            }
        }
    }

    public static String b(String str, Pattern pattern) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660651175")) {
            return (String) iSurgeon.surgeon$dispatch("1660651175", new Object[]{str, pattern});
        }
        Matcher matcher = pattern.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String strGroup = matcher.group();
            if (ExpressionManagerUtil.getExpressionInfoForEmoji(strGroup) != null && !arrayList.contains(strGroup)) {
                arrayList.add(strGroup);
            }
        }
        if (!arrayList.isEmpty()) {
            for (int i = 0; i < arrayList.size(); i++) {
                str = str.replace((CharSequence) arrayList.get(i), "<ALIMT >" + ((String) arrayList.get(i)) + "</ALIMT>");
            }
        }
        return str;
    }
}
