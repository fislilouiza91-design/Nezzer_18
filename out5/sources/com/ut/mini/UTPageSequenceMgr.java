package com.ut.mini;

import com.alibaba.analytics.core.config.i;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.fastjson.JSON;
import com.taobao.message.ripple.constant.RippleMonitorConstants;
import fh.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ph.e;
import ph.l;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTPageSequenceMgr {
    private static final String SPM_SEQ = "spm_seq";
    private static final String TAG = "UTPageSequenceMgr";
    static final String UT_SEQ = "ut_seq";
    private static List<PageNode> mPageSequence = new ArrayList();
    private static int mSpmCount = 0;
    private static List<String> mSpmPageList = null;
    private static String CONFIG = "{\"spm_seq\":{\"count\":4,\"page\":[\"Page_Detail\",\"Page_MyTaobao\"]}}";
    private static String mConfig = null;
    private static boolean bInit = false;

    public static class PageNode {
        int pageId;
        String pageName;
        String spmUrl;

        private PageNode() {
            this.pageName = "";
            this.spmUrl = "-";
        }
    }

    private static boolean compare(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private static int findNodeIndex(int i, String str) {
        int i2 = -1;
        for (int size = mPageSequence.size() - 1; size >= 0; size--) {
            PageNode pageNode = mPageSequence.get(size);
            if (pageNode != null && i == pageNode.pageId) {
                if (i2 < 0) {
                    i2 = size;
                }
                if (compare(str, pageNode.pageName)) {
                    return size;
                }
            }
        }
        return i2;
    }

    private static List<String> getSpmSeq(int i) {
        ArrayList arrayList = new ArrayList();
        int size = mPageSequence.size();
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (size - 1) - i2;
            if (i3 < 0) {
                break;
            }
            PageNode pageNode = mPageSequence.get(i3);
            if (pageNode != null) {
                arrayList.add(pageNode.spmUrl);
            }
        }
        return arrayList;
    }

    public static void init() {
        if (bInit) {
            return;
        }
        bInit = true;
        e.f(TAG, new Object[]{"init"});
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.UTPageSequenceMgr.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UTPageSequenceMgr.updateConfig(l.a(a.a().a, UTPageSequenceMgr.UT_SEQ));
                } catch (Exception unused) {
                }
            }
        };
        oVarB.getClass();
        o.d(runnable);
        i.c().e(new i.b() { // from class: com.ut.mini.UTPageSequenceMgr.2
            public String getKey() {
                return UTPageSequenceMgr.UT_SEQ;
            }

            public void onChange(String str) {
                UTPageSequenceMgr.updateConfig(str);
            }
        });
    }

    private static void popNode(int i) {
        int size = mPageSequence.size();
        int i2 = size - 1;
        if (i > i2) {
            e.i(TAG, new Object[]{"popIndex", Integer.valueOf(i), "maxIndex", Integer.valueOf(i2)});
        } else {
            mPageSequence.subList(i + 1, size).clear();
        }
    }

    private static void printSpmSeq() {
        ArrayList arrayList = new ArrayList();
        int size = mPageSequence.size();
        for (int i = 0; i < size; i++) {
            PageNode pageNode = mPageSequence.get(i);
            if (pageNode != null) {
                arrayList.add(pageNode.pageName + ":" + pageNode.spmUrl);
            } else {
                arrayList.add("");
            }
        }
        e.f(TAG, new Object[]{"PageSequence", JSON.toJSONString(arrayList)});
    }

    public static synchronized void pushNode(Object obj, Map<String, String> map) {
        List<String> list;
        if (obj != null) {
            try {
                if (map != null) {
                    try {
                        int iHashCode = obj.hashCode();
                        String str = map.get(LogField.PAGE.toString());
                        boolean z = map.containsKey("ut_isbk") || map.containsKey("isbf");
                        String str2 = map.get("spm-url");
                        if (str2 == null) {
                            str2 = "-";
                        }
                        if (z) {
                            int iFindNodeIndex = findNodeIndex(iHashCode, str);
                            if (iFindNodeIndex >= 0) {
                                popNode(iFindNodeIndex);
                                PageNode pageNode = mPageSequence.get(iFindNodeIndex);
                                if (pageNode != null) {
                                    pageNode.pageName = str;
                                    pageNode.spmUrl = str2;
                                }
                            } else {
                                e.i(TAG, new Object[]{"Cannot find object", obj, "pageId", Integer.valueOf(iHashCode), "pageName", str});
                                PageNode pageNode2 = new PageNode();
                                pageNode2.pageId = iHashCode;
                                pageNode2.pageName = str;
                                pageNode2.spmUrl = str2;
                                mPageSequence.add(pageNode2);
                            }
                        } else {
                            PageNode pageNode3 = new PageNode();
                            pageNode3.pageId = iHashCode;
                            pageNode3.pageName = str;
                            pageNode3.spmUrl = str2;
                            mPageSequence.add(pageNode3);
                        }
                        if (mSpmCount > 0 && (list = mSpmPageList) != null && list.contains(str)) {
                            HashMap map2 = new HashMap();
                            map2.put(SPM_SEQ, getSpmSeq(mSpmCount));
                            map.put(UT_SEQ, JSON.toJSONString(map2));
                        }
                    } catch (Exception e) {
                        e.h(TAG, e, new Object[0]);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void updateConfig(String str) {
        Map map;
        if (str != null) {
            try {
                if (!str.equalsIgnoreCase(mConfig)) {
                }
            } catch (Throwable unused) {
                mSpmCount = 0;
                mSpmPageList = null;
            }
        }
        if (str != null || mConfig != null) {
            mConfig = str;
            l.b(a.a().a, UT_SEQ, mConfig);
            String str2 = mConfig;
            if (str2 != null) {
                try {
                    Map map2 = (Map) JSON.parseObject(str2, Map.class);
                    if (map2 != null && map2.size() > 0 && (map = (Map) map2.get(SPM_SEQ)) != null && map.size() > 0) {
                        mSpmCount = ((Integer) map.get(RippleMonitorConstants.MONITOR_MEASURE_DB_COST_COUNT)).intValue();
                        mSpmPageList = (List) map.get("page");
                    }
                } catch (Exception e) {
                    e.h(TAG, e, new Object[0]);
                }
            } else {
                mSpmCount = 0;
                mSpmPageList = null;
            }
        }
    }
}
