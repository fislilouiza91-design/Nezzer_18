package com.alibaba.aliexpress.android.search.nav;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.appcompat.widget.k;
import com.alibaba.aliexpress.android.search.activate.bean.LocalSearchHistoryItem;
import com.alibaba.aliexpress.android.search.core.net.datasource.bean.SearchPageParams;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.search.pojo.AutoSuggestQueryResult;
import com.aliexpress.module.search.pojo.NSAutoSuggestQuery;
import com.aliexpress.module.search.pojo.NSTMallAutoSuggestQuery;
import i8.d;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SearchSuggestionProvider extends ContentProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static String AUTHORITY = "com.alibaba.aliexpress.android.search.nav.SearchSuggestionProvider";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/products");
    public static final String DEFINITION_MIME_TYPE = "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.searchableproducts";
    public static final String QR_CODE_MIME_TYPE = "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.qrcode";
    public static final String WORDS_MIME_TYPE = "vnd.android.cursor.dir/vnd.alibaba.aliexpresshd.searchableproducts";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UriMatcher f7348a;
    String TAG = "SearchSuggestionProvider";

    static {
        UriMatcher uriMatcher;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-628742619")) {
            uriMatcher = (UriMatcher) iSurgeon.surgeon$dispatch("-628742619", new Object[0]);
        } else {
            uriMatcher = new UriMatcher(-1);
            uriMatcher.addURI(AUTHORITY, "dictionary", 0);
            uriMatcher.addURI(AUTHORITY, "dictionary/#", 1);
            uriMatcher.addURI(AUTHORITY, "search_suggest_query", 2);
            uriMatcher.addURI(AUTHORITY, "search_suggest_query/*", 2);
            uriMatcher.addURI(AUTHORITY, "search_suggest_shortcut", 3);
            uriMatcher.addURI(AUTHORITY, "search_suggest_shortcut/*", 3);
            uriMatcher.addURI(AUTHORITY, "orderlist", 5);
        }
        f7348a = uriMatcher;
    }

    public final Cursor a(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1479502966")) {
            return (Cursor) iSurgeon.surgeon$dispatch("1479502966", new Object[]{this, uri});
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2"});
        matrixCursor.addRow(new String[]{"1", "a", "word a."});
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073820920")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2073820920", new Object[]{this, uri, str, strArr})).intValue();
        }
        if (f7348a.match(uri) != 2) {
            throw new UnsupportedOperationException();
        }
        ib0.a.c().B(d.c(null));
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-876477087")) {
            return (String) iSurgeon.surgeon$dispatch("-876477087", new Object[]{this, uri});
        }
        int iMatch = f7348a.match(uri);
        if (iMatch == 0) {
            return "vnd.android.cursor.dir/vnd.alibaba.aliexpresshd.searchableproducts";
        }
        if (iMatch == 1) {
            return "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.searchableproducts";
        }
        if (iMatch == 2) {
            return "vnd.android.cursor.dir/vnd.android.search.suggest";
        }
        if (iMatch == 3) {
            return "vnd.android.cursor.item/vnd.android.search.suggest";
        }
        if (iMatch == 4) {
            return "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.qrcode";
        }
        throw new IllegalArgumentException(k.a(uri, "Unknown URL "));
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1541064485")) {
            return (Uri) iSurgeon.surgeon$dispatch("1541064485", new Object[]{this, uri, contentValues});
        }
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281927387")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("281927387", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807049694")) {
            return (Cursor) iSurgeon.surgeon$dispatch("807049694", new Object[]{this, uri, strArr, str, strArr2, str2});
        }
        int iMatch = f7348a.match(uri);
        if (iMatch == 0) {
            if (strArr2 == null) {
                throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
            }
            String str3 = strArr2[0];
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "357732571")) {
                return (Cursor) iSurgeon2.surgeon$dispatch("357732571", new Object[]{this, str3});
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2"});
            matrixCursor.addRow(new String[]{"1", "a", "word a."});
            return matrixCursor;
        }
        if (iMatch == 1) {
            return a(uri);
        }
        if (iMatch != 2) {
            if (iMatch == 3) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1704109385")) {
                    return (Cursor) iSurgeon3.surgeon$dispatch("-1704109385", new Object[]{this, uri});
                }
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_shortcut_id", "suggest_intent_data_id"});
                matrixCursor2.addRow(new String[]{"1", "a", "word a.", "1", "1"});
                return matrixCursor2;
            }
            if (iMatch == 4) {
                return a(uri);
            }
            if (iMatch != 5) {
                throw new IllegalArgumentException(k.a(uri, "Unknown Uri: "));
            }
            if (strArr2 == null) {
                throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
            }
            String str4 = strArr2[0];
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1682637778")) {
                return (Cursor) iSurgeon4.surgeon$dispatch("1682637778", new Object[]{this, str4});
            }
            MatrixCursor matrixCursor3 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_icon_1", "suggest_intent_data", "suggest_flags"});
            if (str4 != null) {
                try {
                    int i11 = 1;
                    for (String str5 : ib0.a.c().h()) {
                        matrixCursor3.addRow(new Object[]{String.valueOf(i11), str5, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, str5, 1});
                        i11++;
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            return matrixCursor3;
        }
        if (strArr2 == null) {
            throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
        }
        String str6 = strArr2[0];
        String queryParameter = uri.getQueryParameter(SearchPageParams.KEY_ST);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1438618508")) {
            return (Cursor) iSurgeon5.surgeon$dispatch("-1438618508", new Object[]{this, str6, queryParameter});
        }
        MatrixCursor matrixCursor4 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_icon_1", "suggest_intent_data", "suggest_flags", "suggest_content_type"});
        if (str6 != null) {
            try {
                ProductDetail productDetail = null;
                if (str6.length() == 0) {
                    Iterator it = ib0.a.c().q(10, d.c(null)).iterator();
                    int i12 = 1;
                    while (it.hasNext()) {
                        LocalSearchHistoryItem localSearchHistoryItemB = d.b((String) it.next());
                        String strValueOf = String.valueOf(i12);
                        String str7 = localSearchHistoryItemB.keyWord;
                        String str8 = localSearchHistoryItemB.catName;
                        int i13 = ie.a.f14040a;
                        matrixCursor4.addRow(new Object[]{strValueOf, str7, str8, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemB), 1, 0});
                        i12++;
                    }
                } else {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-861323072")) {
                        productDetail = (ProductDetail) iSurgeon6.surgeon$dispatch("-861323072", new Object[]{this, str6});
                    } else if (str6.length() == 9) {
                        try {
                            Long.parseLong(str6);
                        } catch (Exception unused) {
                        }
                    }
                    if (productDetail != null) {
                        matrixCursor4.addRow(new Object[]{String.valueOf(1), "Product ID: " + productDetail.productId, productDetail.subject, CodeInputView.EMPTY_TEXT, "{PRODUCT_ID}" + productDetail.productId, 0, 0});
                    } else {
                        AutoSuggestQueryResult autoSuggestQueryResult = "russiaQuality".equals(queryParameter) ? (AutoSuggestQueryResult) new NSTMallAutoSuggestQuery(str6, LanguageUtil.getAppLanguage()).request() : (AutoSuggestQueryResult) new NSAutoSuggestQuery(str6, LanguageUtil.getAppLanguage()).request();
                        if (autoSuggestQueryResult != null) {
                            ArrayList<AutoSuggestQueryResult.AutoSuggestPromotionItem> arrayList = autoSuggestQueryResult.autoSuggestPromList;
                            if (arrayList != null) {
                                i10 = 1;
                                for (AutoSuggestQueryResult.AutoSuggestPromotionItem autoSuggestPromotionItem : arrayList) {
                                    if (autoSuggestPromotionItem != null && autoSuggestPromotionItem.keyWord != null) {
                                        String strValueOf2 = String.valueOf(i10);
                                        String str9 = autoSuggestPromotionItem.keyWord;
                                        int i14 = ie.a.f14040a;
                                        matrixCursor4.addRow(new Object[]{strValueOf2, str9, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, JSON.toJSONString(autoSuggestPromotionItem), 1, Integer.valueOf(autoSuggestPromotionItem.type)});
                                        i10++;
                                    }
                                }
                            } else {
                                i10 = 1;
                            }
                            Iterator it2 = d.i(str6).iterator();
                            while (it2.hasNext()) {
                                LocalSearchHistoryItem localSearchHistoryItemB2 = d.b((String) it2.next());
                                String strValueOf3 = String.valueOf(i10);
                                String str10 = localSearchHistoryItemB2.keyWord;
                                String str11 = localSearchHistoryItemB2.catName;
                                int i15 = ie.a.f14040a;
                                matrixCursor4.addRow(new Object[]{strValueOf3, str10, str11, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemB2), 1, 0});
                                i10++;
                            }
                            ArrayList<AutoSuggestQueryResult.AutoSuggestCatItem> arrayList2 = autoSuggestQueryResult.autoSuggestCatList;
                            if (arrayList2 != null) {
                                for (AutoSuggestQueryResult.AutoSuggestCatItem autoSuggestCatItem : arrayList2) {
                                    if (autoSuggestCatItem != null && autoSuggestCatItem.keyWord != null) {
                                        String strValueOf4 = String.valueOf(i10);
                                        String str12 = autoSuggestCatItem.keyWord;
                                        String str13 = autoSuggestCatItem.catName;
                                        int i16 = ie.a.f14040a;
                                        matrixCursor4.addRow(new Object[]{strValueOf4, str12, str13, CodeInputView.EMPTY_TEXT, JSON.toJSONString(autoSuggestCatItem), 1, Integer.valueOf(autoSuggestCatItem.type)});
                                        i10++;
                                    }
                                }
                            }
                            ArrayList<AutoSuggestQueryResult.AutoSuggestItem> arrayList3 = autoSuggestQueryResult.autoSuggestList;
                            if (arrayList3 != null) {
                                for (AutoSuggestQueryResult.AutoSuggestItem autoSuggestItem : arrayList3) {
                                    if (autoSuggestItem != null && autoSuggestItem.keyWord != null) {
                                        String strValueOf5 = String.valueOf(i10);
                                        String str14 = autoSuggestItem.keyWord;
                                        matrixCursor4.addRow(new Object[]{strValueOf5, str14, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, str14, 1, Integer.valueOf(autoSuggestItem.type)});
                                        i10++;
                                    }
                                }
                            }
                        } else {
                            Iterator it3 = d.i(str6).iterator();
                            int i17 = 1;
                            while (it3.hasNext()) {
                                LocalSearchHistoryItem localSearchHistoryItemB3 = d.b((String) it3.next());
                                localSearchHistoryItemB3.catId = CodeInputView.EMPTY_TEXT;
                                localSearchHistoryItemB3.catName = CodeInputView.EMPTY_TEXT;
                                String strValueOf6 = String.valueOf(i17);
                                String str15 = localSearchHistoryItemB3.keyWord;
                                String str16 = localSearchHistoryItemB3.catName;
                                int i18 = ie.a.f14040a;
                                matrixCursor4.addRow(new Object[]{strValueOf6, str15, str16, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemB3), 1, 0});
                                i17++;
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return matrixCursor4;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "110562282")) {
            return ((Integer) iSurgeon.surgeon$dispatch("110562282", new Object[]{this, uri, contentValues, str, strArr})).intValue();
        }
        throw new UnsupportedOperationException();
    }
}
