package cg1;

import am1.d;
import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.etao.feimagesearch.history.AuctionItemVO;
import com.etao.feimagesearch.history.HistoryResult;
import java.util.LinkedHashMap;
import xf1.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends AsyncTask<Void, Void, Boolean> {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ AuctionItemVO b;

    public a(Activity activity, AuctionItemVO auctionItemVO) {
        this.a = activity;
        this.b = auctionItemVO;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0038  */
    @Override // android.os.AsyncTask
    public final Boolean doInBackground(Void[] voidArr) {
        HistoryResult historyResult;
        AuctionItemVO auctionItemVO = this.b;
        Activity activity = this.a;
        String string = activity.getApplicationContext().getSharedPreferences("IMAGE_SEARCH_APP", 0).getString("COMMON_".concat("history_data"), "");
        if (!TextUtils.isEmpty(string)) {
            try {
                historyResult = (HistoryResult) JSON.parseObject(string, HistoryResult.class);
            } catch (Exception unused) {
                historyResult = null;
            }
            if (historyResult == null) {
                historyResult = new HistoryResult();
                historyResult.resultData = new LinkedHashMap();
            }
            Long lValueOf = Long.valueOf(d.b.b());
            auctionItemVO.timeStr = lValueOf;
            historyResult.resultData.put(lValueOf, auctionItemVO);
            if (historyResult.resultData.size() > 50) {
                historyResult.removeItemByPosition(0);
            }
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getSharedPreferences("IMAGE_SEARCH_APP", 0).edit().putString("COMMON_".concat("history_data"), JSON.toJSONString(historyResult)).commit();
            JSON.toJSONString(historyResult);
            return true;
        }
        e.b("HistoryModel", "history not exist");
        historyResult = null;
        if (historyResult == null) {
            historyResult = new HistoryResult();
            historyResult.resultData = new LinkedHashMap();
        }
        Long lValueOf2 = Long.valueOf(d.b.b());
        auctionItemVO.timeStr = lValueOf2;
        historyResult.resultData.put(lValueOf2, auctionItemVO);
        if (historyResult.resultData.size() > 50) {
            historyResult.removeItemByPosition(0);
        }
        Context applicationContext2 = activity.getApplicationContext();
        applicationContext2.getSharedPreferences("IMAGE_SEARCH_APP", 0).edit().putString("COMMON_".concat("history_data"), JSON.toJSONString(historyResult)).commit();
        JSON.toJSONString(historyResult);
        return true;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Boolean bool) {
    }
}
