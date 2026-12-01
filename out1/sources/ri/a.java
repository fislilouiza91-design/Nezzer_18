package ri;

import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class a extends Dialog {
    public a(Context context, String str) {
        super(context, 2131952112);
        setContentView(2131559219);
        setCancelable(false);
        if (str == null || str.equals(CodeInputView.EMPTY_TEXT)) {
            return;
        }
        TextView textView = (TextView) findViewById(2131367556);
        textView.setText(str);
        textView.setVisibility(0);
    }
}
