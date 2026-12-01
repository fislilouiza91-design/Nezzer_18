package nc0;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.component.marketing.pojo.GetShareCouponResult;
import com.aliexpress.module.widget.service.R;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends Dialog {

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f62845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<GetShareCouponResult.resultData.ShareCouon> f62846b;

        public a(Context context, List<GetShareCouponResult.resultData.ShareCouon> list) {
            this.f62845a = context;
            this.f62846b = list;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.f62846b.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i12) {
            return this.f62846b.get(i12);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i12) {
            return i12;
        }

        @Override // android.widget.Adapter
        public final View getView(int i12, View view, ViewGroup viewGroup) {
            String str;
            Context context = this.f62845a;
            if (view == null) {
                view = View.inflate(context, 2131559701, null);
            }
            TextView textView = (TextView) view.findViewById(2131367596);
            List<GetShareCouponResult.resultData.ShareCouon> list = this.f62846b;
            textView.setText(list.get(i12).denomination);
            TextView textView2 = (TextView) view.findViewById(2131367279);
            try {
                str = MessageFormat.format(context.getString(2131888836), list.get(i12).minimumOrderAmount, list.get(i12).denomination);
            } catch (Exception unused) {
                str = "";
            }
            textView2.setText(str);
            TextView textView3 = (TextView) view.findViewById(2131368054);
            c cVar = c.this;
            Context context2 = cVar.getContext();
            String str2 = list.get(i12).consumeEffectivePeriod.begin;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            Date date = new Date();
            try {
                date = simpleDateFormat.parse(str2);
            } catch (Exception unused2) {
            }
            String strA = pm0.b.a(context2, date.getTime());
            Context context3 = cVar.getContext();
            String str3 = list.get(i12).consumeEffectivePeriod.end;
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
            Date date2 = new Date();
            try {
                date2 = simpleDateFormat2.parse(str3);
            } catch (Exception unused3) {
            }
            textView3.setText(strA + "  -  " + pm0.b.a(context3, date2.getTime()));
            RemoteImageView remoteImageView = (RemoteImageView) view.findViewById(R.id.iv_bg);
            if (list.get(i12).type.equals("platform_coupon")) {
                remoteImageView.setImageResource(2131234040);
            } else if (list.get(i12).type.equals("seller_coupon")) {
                remoteImageView.setImageResource(2131234044);
            }
            return view;
        }
    }
}
