package com.aliexpress.module.aiqa.business.pojo;

import com.aliexpress.module.aiqa.service.pojo.QATitleTip;
import com.aliexpress.module.aiqa.service.pojo.Question;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class QAWaitingAnswerResult {
    public int currentPage;
    public boolean hasNextPage;
    public int pageSize;
    public List<Question> questionList;
    public List<Question> recommendList;
    public QATitleTip tip;
    public String totalCount;
}
