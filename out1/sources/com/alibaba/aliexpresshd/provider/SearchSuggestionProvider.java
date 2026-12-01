package com.alibaba.aliexpresshd.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.appcompat.widget.k;
import com.alibaba.aliexpress.android.search.activate.bean.LocalSearchHistoryItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.exception.AeBusinessException;
import com.aliexpress.common.apibase.util.LanguageUtil;
import com.aliexpress.common.io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.io.net.akita.exception.AkServerStatusException;
import com.aliexpress.common.util.n;
import com.aliexpress.module.product.service.pojo.ProductDetail;
import com.aliexpress.module.search.pojo.AutoSuggestQueryResult;
import com.aliexpress.module.search.pojo.NSAutoSuggestQuery;
import com.aliexpress.service.utils.l;
import hf0.p;
import ib0.a;
import java.util.ArrayList;
import java.util.Iterator;
import ug0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SearchSuggestionProvider extends ContentProvider {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static String AUTHORITY = "com.alibaba.aliexpresshd.provider.SearchSuggestionProvider";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/products");
    public static final String DEFINITION_MIME_TYPE = "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.searchableproducts";
    public static final String QR_CODE_MIME_TYPE = "vnd.android.cursor.item/vnd.alibaba.aliexpresshd.qrcode";
    public static final String WORDS_MIME_TYPE = "vnd.android.cursor.dir/vnd.alibaba.aliexpresshd.searchableproducts";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UriMatcher f8633a;
    String TAG = "SearchSuggestionProvider";

    static {
        UriMatcher uriMatcher;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626052258")) {
            uriMatcher = (UriMatcher) iSurgeon.surgeon$dispatch("-1626052258", new Object[0]);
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
        f8633a = uriMatcher;
    }

    public final LocalSearchHistoryItem a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663863695")) {
            return (LocalSearchHistoryItem) iSurgeon.surgeon$dispatch("663863695", new Object[]{this, str});
        }
        LocalSearchHistoryItem localSearchHistoryItem = new LocalSearchHistoryItem();
        localSearchHistoryItem.keyWord = str;
        try {
            String[] strArrSplit = str.split("\\|-f-\\|");
            if (strArrSplit.length != 3) {
                localSearchHistoryItem.keyWord = str;
                return localSearchHistoryItem;
            }
            localSearchHistoryItem.keyWord = strArrSplit[0];
            localSearchHistoryItem.catId = strArrSplit[1];
            localSearchHistoryItem.catName = strArrSplit[2];
            return localSearchHistoryItem;
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            return localSearchHistoryItem;
        }
    }

    public final Cursor b(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "50503919")) {
            return (Cursor) iSurgeon.surgeon$dispatch("50503919", new Object[]{this, uri});
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2"});
        matrixCursor.addRow(new String[]{"1", "a", "word a."});
        return matrixCursor;
    }

    public final ProductDetail c(String str) {
        long j10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-185970055")) {
            return (ProductDetail) iSurgeon.surgeon$dispatch("-185970055", new Object[]{this, str});
        }
        if (str.length() != 9) {
            return null;
        }
        try {
            j10 = Long.parseLong(str);
        } catch (Exception unused) {
            j10 = -1;
        }
        if (j10 < 100000000 || j10 > 999999999) {
            return null;
        }
        try {
            ProductDetail productDetail = (ProductDetail) new p(str, j.f()).request();
            if (productDetail == null || productDetail.subject == null || productDetail.productId == null) {
                return null;
            }
            return productDetail;
        } catch (Exception e10) {
            l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-470333439")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-470333439", new Object[]{this, uri, str, strArr})).intValue();
        }
        if (f8633a.match(uri) != 2) {
            throw new UnsupportedOperationException();
        }
        a.c().B("CACHE_RECENTLY_SEARCH");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "892466952")) {
            return (String) iSurgeon.surgeon$dispatch("892466952", new Object[]{this, uri});
        }
        int iMatch = f8633a.match(uri);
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
        if (InstrumentAPI.support(iSurgeon, "-83858722")) {
            return (Uri) iSurgeon.surgeon$dispatch("-83858722", new Object[]{this, uri, contentValues});
        }
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1927167916")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1927167916", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1082524329")) {
            return (Cursor) iSurgeon.surgeon$dispatch("-1082524329", new Object[]{this, uri, strArr, str, strArr2, str2});
        }
        int iMatch = f8633a.match(uri);
        if (iMatch == 0) {
            if (strArr2 == null) {
                throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
            }
            String str3 = strArr2[0];
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1071266476")) {
                return (Cursor) iSurgeon2.surgeon$dispatch("-1071266476", new Object[]{this, str3});
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2"});
            matrixCursor.addRow(new String[]{"1", "a", "word a."});
            return matrixCursor;
        }
        if (iMatch == 1) {
            return b(uri);
        }
        if (iMatch != 2) {
            if (iMatch == 3) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1121647056")) {
                    return (Cursor) iSurgeon3.surgeon$dispatch("-1121647056", new Object[]{this, uri});
                }
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_shortcut_id", "suggest_intent_data_id"});
                matrixCursor2.addRow(new String[]{"1", "a", "word a.", "1", "1"});
                return matrixCursor2;
            }
            if (iMatch == 4) {
                return b(uri);
            }
            if (iMatch != 5) {
                throw new IllegalArgumentException(k.a(uri, "Unknown Uri: "));
            }
            if (strArr2 == null) {
                throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
            }
            String str4 = strArr2[0];
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-148857863")) {
                return (Cursor) iSurgeon4.surgeon$dispatch("-148857863", new Object[]{this, str4});
            }
            MatrixCursor matrixCursor3 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_icon_1", "suggest_intent_data", "suggest_flags"});
            if (str4 != null) {
                try {
                    int i11 = 1;
                    for (String str5 : a.c().h()) {
                        matrixCursor3.addRow(new Object[]{String.valueOf(i11), str5, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, str5, 1});
                        i11++;
                    }
                } catch (Exception e10) {
                    l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
                }
            }
            return matrixCursor3;
        }
        if (strArr2 == null) {
            throw new IllegalArgumentException(k.a(uri, "selectionArgs must be provided for the Uri: "));
        }
        String str6 = strArr2[0];
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-1720516893")) {
            return (Cursor) iSurgeon5.surgeon$dispatch("-1720516893", new Object[]{this, str6});
        }
        MatrixCursor matrixCursor4 = new MatrixCursor(new String[]{"_id", "suggest_text_1", "suggest_text_2", "suggest_icon_1", "suggest_intent_data", "suggest_flags", "suggest_content_type"});
        if (str6 != null) {
            try {
                if (str6.length() == 0) {
                    Iterator it = a.c().q(10, "CACHE_RECENTLY_SEARCH").iterator();
                    int i12 = 1;
                    while (it.hasNext()) {
                        LocalSearchHistoryItem localSearchHistoryItemA = a((String) it.next());
                        String strValueOf = String.valueOf(i12);
                        String str7 = localSearchHistoryItemA.keyWord;
                        String str8 = localSearchHistoryItemA.catName;
                        int i13 = ie.a.f14040a;
                        matrixCursor4.addRow(new Object[]{strValueOf, str7, str8, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemA), 1, 0});
                        i12++;
                    }
                } else {
                    ProductDetail productDetailC = c(str6);
                    if (productDetailC != null) {
                        matrixCursor4.addRow(new Object[]{String.valueOf(1), "Product ID: " + productDetailC.productId, productDetailC.subject, CodeInputView.EMPTY_TEXT, "{PRODUCT_ID}" + productDetailC.productId, 0, 0});
                        return matrixCursor4;
                    }
                    AutoSuggestQueryResult autoSuggestQueryResult = (AutoSuggestQueryResult) new NSAutoSuggestQuery(str6, LanguageUtil.getAppLanguage()).request();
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
                        Iterator it2 = n.c(getContext(), str6).iterator();
                        while (it2.hasNext()) {
                            LocalSearchHistoryItem localSearchHistoryItemA2 = a((String) it2.next());
                            String strValueOf3 = String.valueOf(i10);
                            String str10 = localSearchHistoryItemA2.keyWord;
                            String str11 = localSearchHistoryItemA2.catName;
                            int i15 = ie.a.f14040a;
                            matrixCursor4.addRow(new Object[]{strValueOf3, str10, str11, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemA2), 1, 0});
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
                                    int i17 = ie.a.f14040a;
                                    matrixCursor4.addRow(new Object[]{strValueOf5, str14, CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, JSON.toJSONString(autoSuggestItem), 1, Integer.valueOf(autoSuggestItem.type)});
                                    i10++;
                                }
                            }
                        }
                    } else {
                        Iterator it3 = n.c(getContext(), str6).iterator();
                        int i18 = 1;
                        while (it3.hasNext()) {
                            LocalSearchHistoryItem localSearchHistoryItemA3 = a((String) it3.next());
                            localSearchHistoryItemA3.catId = CodeInputView.EMPTY_TEXT;
                            localSearchHistoryItemA3.catName = CodeInputView.EMPTY_TEXT;
                            String strValueOf6 = String.valueOf(i18);
                            String str15 = localSearchHistoryItemA3.keyWord;
                            String str16 = localSearchHistoryItemA3.catName;
                            int i19 = ie.a.f14040a;
                            matrixCursor4.addRow(new Object[]{strValueOf6, str15, str16, CodeInputView.EMPTY_TEXT, JSON.toJSONString(localSearchHistoryItemA3), 1, 0});
                            i18++;
                        }
                    }
                }
            } catch (AkInvokeException e11) {
                l.d(CodeInputView.EMPTY_TEXT, e11, new Object[0]);
            } catch (AkServerStatusException e12) {
                l.d(CodeInputView.EMPTY_TEXT, e12, new Object[0]);
            } catch (AeBusinessException e13) {
                l.d(CodeInputView.EMPTY_TEXT, e13, new Object[0]);
            } catch (Exception e14) {
                l.d(CodeInputView.EMPTY_TEXT, e14, new Object[0]);
            }
        }
        return matrixCursor4;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "487138769")) {
            return ((Integer) iSurgeon.surgeon$dispatch("487138769", new Object[]{this, uri, contentValues, str, strArr})).intValue();
        }
        throw new UnsupportedOperationException();
    }
}
