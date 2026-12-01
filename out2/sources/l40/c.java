package l40;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final c b = new c();
    public final ArrayList<e> a;

    public c() {
        new ArrayList();
        ArrayList<e> arrayList = new ArrayList<>();
        this.a = arrayList;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        arrayList.add(new e(baseInitApplication.getString(2131889277), 2131233109, baseInitApplication.getString(2131889276)));
        arrayList.add(new e(baseInitApplication.getString(2131889265), 2131232167, baseInitApplication.getString(2131889266)));
        arrayList.add(new e(baseInitApplication.getString(2131889274), 2131232402, baseInitApplication.getString(2131889275)));
        arrayList.add(new e(baseInitApplication.getString(2131889258), 2131232202, baseInitApplication.getString(2131889259)));
        arrayList.add(new e(baseInitApplication.getString(2131889255), 2131232417, baseInitApplication.getString(2131889256)));
        arrayList.add(new e(baseInitApplication.getString(2131889279), 2131232476, baseInitApplication.getString(2131889280)));
        arrayList.add(new e(baseInitApplication.getString(2131889267), 2131232374, baseInitApplication.getString(2131889268)));
        arrayList.add(new e(baseInitApplication.getString(2131889254), 2131233107, baseInitApplication.getString(2131889253)));
        arrayList.add(new e(baseInitApplication.getString(2131886264), 2131233108, baseInitApplication.getString(2131886263)));
    }

    public static c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-127031892") ? (c) iSurgeon.surgeon$dispatch("-127031892", new Object[0]) : b;
    }

    public final ArrayList<a.b> b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "80258395")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("80258395", new Object[]{this, context});
        }
        ArrayList<a.b> arrayList = new ArrayList<>();
        arrayList.add(new a.b(0, context.getString(2131889263)));
        ArrayList<e> arrayList2 = this.a;
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator<e> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(new a.b(1, it.next()));
            }
        }
        arrayList.add(new a.b(2, context.getString(2131889257)));
        arrayList.add(new a.b(4, Float.valueOf(12.0f)));
        arrayList.add(new a.b(0, context.getString(2131889262)));
        arrayList.add(new a.b(3, context.getString(2131889264)));
        return arrayList;
    }

    public final ArrayList<a.b> c(Context context, String str) {
        SpannableStringBuilder spannableStringBuilder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1789607916")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1789607916", new Object[]{this, context, str});
        }
        if (str == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "1972753201") ? (ArrayList) iSurgeon2.surgeon$dispatch("1972753201", new Object[]{this, context}) : b(context);
        }
        if (str.equals("KR")) {
            return b(context);
        }
        if (!str.equals("RU")) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon3, "1972753201") ? (ArrayList) iSurgeon3.surgeon$dispatch("1972753201", new Object[]{this, context}) : b(context);
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "806054655")) {
            return (ArrayList) iSurgeon4.surgeon$dispatch("806054655", new Object[]{this, context});
        }
        ArrayList<a.b> arrayList = new ArrayList<>();
        arrayList.add(new a.b(0, "Согласие с использованием приложения"));
        String[] strArr = {"Политике о персональных данных", "Пользовательского соглашения"};
        String[] strArr2 = {"https://sell.aliexpress.com/ru/__pc/bz78nPuHcW.htm", "https://sell.aliexpress.com/ru/__pc/Zj6CxW2d6V.htm"};
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-135062141")) {
            spannableStringBuilder = (SpannableStringBuilder) iSurgeon5.surgeon$dispatch("-135062141", new Object[]{"Home", "Используя этот сайт, Вы выражаете согласие на сбор и обработку Ваших персональных данных, в том числе с привлечением сторонних сервисов, с применением cookie-файлов и средств анализа поведения пользователей, согласно нашей {0}. Вы  принимаете условия нашего {1}", strArr, strArr2});
        } else {
            String str2 = MessageFormat.format("Используя этот сайт, Вы выражаете согласие на сбор и обработку Ваших персональных данных, в том числе с привлечением сторонних сервисов, с применением cookie-файлов и средств анализа поведения пользователей, согласно нашей {0}. Вы  принимаете условия нашего {1}", strArr);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str2);
            int i = 0;
            while (i < 2) {
                String str3 = strArr[i];
                String str4 = i < 2 ? strArr2[i] : null;
                if (str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    ClickableSpan bVar = InstrumentAPI.support(iSurgeon6, "-1879487982") ? (ClickableSpan) iSurgeon6.surgeon$dispatch("-1879487982", new Object[]{"Home", "Policy_Click", str4}) : new b(str4);
                    int iIndexOf = str2.indexOf(str3);
                    spannableStringBuilder2.setSpan(bVar, iIndexOf, str3.length() + iIndexOf, 34);
                }
                i++;
            }
            spannableStringBuilder = spannableStringBuilder2;
        }
        arrayList.add(new a.b(2, spannableStringBuilder));
        return arrayList;
    }
}
