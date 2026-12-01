package com.taobao.message.opensdk.expression;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.opensdk.component.panel.model.ExpressionBar;
import com.taobao.message.opensdk.expression.beans.ExpressionInfo;
import com.taobao.message.opensdk.expression.beans.ExpressionTab;
import com.taobao.message.opensdk.expression.datas.IGetExpressionData;
import com.taobao.message.opensdk.expression.datas.LocalGetExpressionData;
import com.taobao.message.opensdk.expression.datas.RemoteGetExpressionData;
import com.taobao.phenix.intf.Phenix;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExpressionManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static ExpressionManager mInstance;
    private IGetExpressionData getExpressionData;
    private List<ExpressionTab> expressionTabs = new ArrayList();
    private boolean refreshEmojiList = true;
    private boolean hasInit = false;

    private ExpressionManager() {
    }

    public static ExpressionManager getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-438869077")) {
            return (ExpressionManager) iSurgeon.surgeon$dispatch("-438869077", new Object[0]);
        }
        if (mInstance == null) {
            synchronized (ExpressionManager.class) {
                mInstance = new ExpressionManager();
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initEmojiList(List<ExpressionTab> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1224155942")) {
            iSurgeon.surgeon$dispatch("-1224155942", new Object[]{this, list});
            return;
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.expressionTabs.size(); i++) {
            ExpressionTab expressionTab = this.expressionTabs.get(i);
            preLoadExpressionDrawable(expressionTab.getIcon());
            if (TextUtils.equals(expressionTab.getType(), "emoji")) {
                if (expressionTab.getList() == null) {
                    return;
                }
                for (int i2 = 0; i2 < expressionTab.getList().size(); i2++) {
                    ExpressionInfo expressionInfo = expressionTab.getList().get(i2);
                    if (!TextUtils.isEmpty(expressionInfo.getSmallImgUrl())) {
                        preLoadExpressionDrawable(expressionInfo.getSmallImgUrl());
                    }
                }
            }
        }
    }

    private void preLoadExpressionDrawable(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "452273608")) {
            iSurgeon.surgeon$dispatch("452273608", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Phenix.instance().load(str).releasableDrawable(true).fetch();
        }
    }

    public List<ExpressionBar> getBars(List<ExpressionTab> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1054345231")) {
            return (List) iSurgeon.surgeon$dispatch("1054345231", new Object[]{this, list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            ExpressionTab expressionTab = list.get(i);
            ExpressionBar expressionBar = new ExpressionBar();
            expressionBar.setIcon(expressionTab.getIcon());
            expressionBar.setIconRes(expressionTab.getLocalDrawableId());
            expressionBar.setPosition(i);
            expressionBar.setName(expressionTab.getName());
            if (i == 0) {
                expressionBar.setSelect(true);
            }
            if (TextUtils.equals("emoji", expressionTab.getType())) {
                expressionBar.setType(0);
            } else {
                expressionBar.setType(1);
            }
            arrayList.add(expressionBar);
        }
        return arrayList;
    }

    public List<ExpressionBar> getExpressionBars() {
        IGetExpressionData iGetExpressionData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2008572504")) {
            return (List) iSurgeon.surgeon$dispatch("2008572504", new Object[]{this});
        }
        List<ExpressionTab> list = this.expressionTabs;
        if ((list == null || list.isEmpty()) && (iGetExpressionData = this.getExpressionData) != null) {
            iGetExpressionData.getExpressionDatas(new IGetExpressionData.OnExpressionResult() { // from class: com.taobao.message.opensdk.expression.ExpressionManager.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.opensdk.expression.datas.IGetExpressionData.OnExpressionResult
                public void onDataResult(List<ExpressionTab> list2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1131101879")) {
                        iSurgeon2.surgeon$dispatch("-1131101879", new Object[]{this, list2});
                    } else if (list2 != null) {
                        if (ExpressionManager.this.expressionTabs != null && !ExpressionManager.this.expressionTabs.isEmpty()) {
                            ExpressionManager.this.expressionTabs.clear();
                        }
                        ExpressionManager.this.expressionTabs.addAll(list2);
                    }
                }
            });
        }
        return getBars(this.expressionTabs);
    }

    public List<ExpressionTab> getExpressionTabs() {
        IGetExpressionData iGetExpressionData;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1929517974")) {
            return (List) iSurgeon.surgeon$dispatch("1929517974", new Object[]{this});
        }
        List<ExpressionTab> list = this.expressionTabs;
        if ((list == null || list.isEmpty()) && (iGetExpressionData = this.getExpressionData) != null) {
            iGetExpressionData.getExpressionDatas(new IGetExpressionData.OnExpressionResult() { // from class: com.taobao.message.opensdk.expression.ExpressionManager.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.opensdk.expression.datas.IGetExpressionData.OnExpressionResult
                public void onDataResult(List<ExpressionTab> list2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2138373418")) {
                        iSurgeon2.surgeon$dispatch("2138373418", new Object[]{this, list2});
                        return;
                    }
                    if (list2 != null) {
                        if (ExpressionManager.this.expressionTabs != null && !ExpressionManager.this.expressionTabs.isEmpty()) {
                            ExpressionManager.this.expressionTabs.clear();
                        }
                        ExpressionManager.this.expressionTabs.addAll(list2);
                        if (ExpressionManager.this.refreshEmojiList) {
                            ExpressionManager.this.refreshEmojiList = false;
                            ExpressionManager expressionManager = ExpressionManager.this;
                            expressionManager.initEmojiList(expressionManager.expressionTabs);
                        }
                    }
                }
            });
        }
        return this.expressionTabs;
    }

    public void initExpressionTabs(boolean z, String str) {
        List<ExpressionTab> list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1514835639")) {
            iSurgeon.surgeon$dispatch("1514835639", new Object[]{this, Boolean.valueOf(z), str});
            return;
        }
        if (z) {
            this.getExpressionData = new LocalGetExpressionData(str);
        } else {
            this.getExpressionData = new RemoteGetExpressionData(str);
        }
        if (!this.hasInit || (list = this.expressionTabs) == null || list.isEmpty()) {
            this.getExpressionData.getExpressionDatas(new IGetExpressionData.OnExpressionResult() { // from class: com.taobao.message.opensdk.expression.ExpressionManager.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.opensdk.expression.datas.IGetExpressionData.OnExpressionResult
                public void onDataResult(List<ExpressionTab> list2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1112881419")) {
                        iSurgeon2.surgeon$dispatch("1112881419", new Object[]{this, list2});
                        return;
                    }
                    if (list2 != null) {
                        if (ExpressionManager.this.expressionTabs != null && !ExpressionManager.this.expressionTabs.isEmpty()) {
                            ExpressionManager.this.expressionTabs.clear();
                        }
                        ExpressionManager.this.expressionTabs.addAll(list2);
                        if (ExpressionManager.this.refreshEmojiList) {
                            ExpressionManager.this.refreshEmojiList = false;
                            ExpressionManager expressionManager = ExpressionManager.this;
                            expressionManager.initEmojiList(expressionManager.expressionTabs);
                        }
                    }
                    ExpressionManager.this.hasInit = true;
                }
            });
        }
    }
}
